const API_BASE = 'http://localhost:8080/api';

let trainsData = [];
let passengersData = [];
let bookingsData = [];

// Navigation
document.querySelectorAll('.nav-link').forEach(link => {
    link.addEventListener('click', (e) => {
        e.preventDefault();
        const page = link.dataset.page;
        showPage(page);
    });
});

function showPage(pageName) {
    document.querySelectorAll('.page').forEach(p => p.classList.remove('active'));
    document.querySelectorAll('.nav-link').forEach(l => l.classList.remove('active'));
    
    document.getElementById(pageName).classList.add('active');
    document.querySelector(`[data-page="${pageName}"]`).classList.add('active');
    
    switch(pageName) {
        case 'trains': loadTrains(); break;
        case 'passengers': loadPassengers(); break;
        case 'bookings': loadBookings(); break;
    }
}

// Toast Notifications
function showToast(message, type = 'success') {
    const toast = document.getElementById('toast');
    toast.textContent = message;
    toast.className = `toast show ${type}`;
    setTimeout(() => toast.classList.remove('show'), 3000);
}

// Modal Functions
function openModal(modalId) {
    document.getElementById(modalId).classList.add('active');
}

function closeModal(modalId) {
    document.getElementById(modalId).classList.remove('active');
}

// ==================== TRAINS ====================
async function loadTrains() {
    try {
        const response = await fetch(`${API_BASE}/trains`);
        trainsData = await response.json();
        renderTrainsTable();
    } catch (error) {
        showToast('Failed to load trains', 'error');
    }
}

function renderTrainsTable() {
    const tbody = document.querySelector('#trainsTable tbody');
    tbody.innerHTML = trainsData.map(train => `
        <tr>
            <td>${train.trainId}</td>
            <td>${train.trainName}</td>
            <td>${train.source}</td>
            <td>${train.destination}</td>
            <td>${train.departureTime}</td>
            <td>${train.arrivalTime}</td>
            <td>${train.availableSeats}/${train.totalSeats}</td>
            <td>₹${train.farePerSeat.toFixed(2)}</td>
            <td class="action-btns">
                <button class="btn btn-sm btn-primary" onclick="editTrain('${train.trainId}')">
                    <i class="fas fa-edit"></i>
                </button>
                <button class="btn btn-sm btn-danger" onclick="deleteTrain('${train.trainId}')">
                    <i class="fas fa-trash"></i>
                </button>
            </td>
        </tr>
    `).join('');
}

function openTrainModal(train = null) {
    document.getElementById('trainModalTitle').textContent = train ? 'Edit Train' : 'Add Train';
    document.getElementById('trainForm').reset();
    document.getElementById('trainId').value = train ? train.trainId : '';
    
    if (train) {
        document.getElementById('trainName').value = train.trainName;
        document.getElementById('source').value = train.source;
        document.getElementById('destination').value = train.destination;
        document.getElementById('departureTime').value = train.departureTime;
        document.getElementById('arrivalTime').value = train.arrivalTime;
        document.getElementById('totalSeats').value = train.totalSeats;
        document.getElementById('farePerSeat').value = train.farePerSeat;
    }
    
    openModal('trainModal');
}

function editTrain(trainId) {
    const train = trainsData.find(t => t.trainId === trainId);
    openTrainModal(train);
}

async function saveTrain(e) {
    e.preventDefault();
    
    const trainId = document.getElementById('trainId').value;
    const trainData = {
        trainName: document.getElementById('trainName').value,
        source: document.getElementById('source').value,
        destination: document.getElementById('destination').value,
        departureTime: document.getElementById('departureTime').value,
        arrivalTime: document.getElementById('arrivalTime').value,
        totalSeats: parseInt(document.getElementById('totalSeats').value),
        farePerSeat: parseFloat(document.getElementById('farePerSeat').value)
    };
    
    try {
        const url = trainId ? `${API_BASE}/trains/${trainId}` : `${API_BASE}/trains`;
        const method = trainId ? 'PUT' : 'POST';
        
        await fetch(url, {
            method,
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(trainData)
        });
        
        closeModal('trainModal');
        loadTrains();
        showToast(trainId ? 'Train updated!' : 'Train added!');
    } catch (error) {
        showToast('Failed to save train', 'error');
    }
}

async function deleteTrain(trainId) {
    if (!confirm('Are you sure you want to delete this train?')) return;
    
    try {
        await fetch(`${API_BASE}/trains/${trainId}`, { method: 'DELETE' });
        loadTrains();
        showToast('Train deleted!');
    } catch (error) {
        showToast('Failed to delete train', 'error');
    }
}

// ==================== PASSENGERS ====================
async function loadPassengers() {
    try {
        const response = await fetch(`${API_BASE}/passengers`);
        passengersData = await response.json();
        renderPassengersTable();
    } catch (error) {
        showToast('Failed to load passengers', 'error');
    }
}

function renderPassengersTable() {
    const tbody = document.querySelector('#passengersTable tbody');
    tbody.innerHTML = passengersData.map(p => `
        <tr>
            <td>${p.passengerId}</td>
            <td>${p.name}</td>
            <td>${p.age}</td>
            <td>${p.phone}</td>
            <td>${p.email}</td>
            <td class="action-btns">
                <button class="btn btn-sm btn-primary" onclick="editPassenger('${p.passengerId}')">
                    <i class="fas fa-edit"></i>
                </button>
                <button class="btn btn-sm btn-danger" onclick="deletePassenger('${p.passengerId}')">
                    <i class="fas fa-trash"></i>
                </button>
            </td>
        </tr>
    `).join('');
}

function openPassengerModal(passenger = null) {
    document.getElementById('passengerModalTitle').textContent = passenger ? 'Edit Passenger' : 'Register Passenger';
    document.getElementById('passengerForm').reset();
    document.getElementById('passengerId').value = passenger ? passenger.passengerId : '';
    
    if (passenger) {
        document.getElementById('passengerName').value = passenger.name;
        document.getElementById('passengerAge').value = passenger.age;
        document.getElementById('passengerPhone').value = passenger.phone;
        document.getElementById('passengerEmail').value = passenger.email;
    }
    
    openModal('passengerModal');
}

function editPassenger(passengerId) {
    const passenger = passengersData.find(p => p.passengerId === passengerId);
    openPassengerModal(passenger);
}

async function savePassenger(e) {
    e.preventDefault();
    
    const passengerId = document.getElementById('passengerId').value;
    const passengerData = {
        name: document.getElementById('passengerName').value,
        age: parseInt(document.getElementById('passengerAge').value),
        phone: document.getElementById('passengerPhone').value,
        email: document.getElementById('passengerEmail').value
    };
    
    try {
        const url = passengerId ? `${API_BASE}/passengers/${passengerId}` : `${API_BASE}/passengers`;
        const method = passengerId ? 'PUT' : 'POST';
        
        await fetch(url, {
            method,
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(passengerData)
        });
        
        closeModal('passengerModal');
        loadPassengers();
        showToast(passengerId ? 'Passenger updated!' : 'Passenger registered!');
    } catch (error) {
        showToast('Failed to save passenger', 'error');
    }
}

async function deletePassenger(passengerId) {
    if (!confirm('Are you sure you want to delete this passenger?')) return;
    
    try {
        await fetch(`${API_BASE}/passengers/${passengerId}`, { method: 'DELETE' });
        loadPassengers();
        showToast('Passenger deleted!');
    } catch (error) {
        showToast('Failed to delete passenger', 'error');
    }
}

// ==================== BOOKINGS ====================
async function loadBookings() {
    try {
        const [bookingsRes, trainsRes, passengersRes] = await Promise.all([
            fetch(`${API_BASE}/bookings`),
            fetch(`${API_BASE}/trains`),
            fetch(`${API_BASE}/passengers`)
        ]);
        
        bookingsData = await bookingsRes.json();
        trainsData = await trainsRes.json();
        passengersData = await passengersRes.json();
        
        renderBookingsTable();
    } catch (error) {
        showToast('Failed to load bookings', 'error');
    }
}

function renderBookingsTable() {
    const tbody = document.querySelector('#bookingsTable tbody');
    tbody.innerHTML = bookingsData.map(b => {
        const passenger = passengersData.find(p => p.passengerId === b.passengerId);
        const train = trainsData.find(t => t.trainId === b.trainId);
        return `
            <tr>
                <td>${b.bookingId}</td>
                <td>${passenger ? passenger.name : b.passengerId}</td>
                <td>${train ? train.trainName : b.trainId}</td>
                <td>${b.numSeats}</td>
                <td>₹${b.totalFare.toFixed(2)}</td>
                <td>${b.bookingDate}</td>
                <td><span class="status ${b.status.toLowerCase()}">${b.status}</span></td>
                <td class="action-btns">
                    ${b.status === 'CONFIRMED' ? `
                        <button class="btn btn-sm btn-danger" onclick="cancelBooking('${b.bookingId}')">
                            <i class="fas fa-times"></i> Cancel
                        </button>
                    ` : ''}
                </td>
            </tr>
        `;
    }).join('');
}

async function openBookingModal() {
    try {
        const [trainsRes, passengersRes] = await Promise.all([
            fetch(`${API_BASE}/trains`),
            fetch(`${API_BASE}/passengers`)
        ]);
        
        trainsData = await trainsRes.json();
        passengersData = await passengersRes.json();
        
        const passengerSelect = document.getElementById('bookingPassenger');
        passengerSelect.innerHTML = '<option value="">Select Passenger</option>' +
            passengersData.map(p => `<option value="${p.passengerId}">${p.name} (${p.passengerId})</option>`).join('');
        
        const trainSelect = document.getElementById('bookingTrain');
        trainSelect.innerHTML = '<option value="">Select Train</option>' +
            trainsData.map(t => `<option value="${t.trainId}">${t.trainName} (${t.source} → ${t.destination})</option>`).join('');
        
        document.getElementById('bookingForm').reset();
        document.getElementById('trainInfo').innerHTML = '';
        openModal('bookingModal');
    } catch (error) {
        showToast('Failed to load data', 'error');
    }
}

function updateFareInfo() {
    const trainId = document.getElementById('bookingTrain').value;
    const seats = parseInt(document.getElementById('bookingSeats').value) || 0;
    
    const train = trainsData.find(t => t.trainId === trainId);
    if (train) {
        const totalFare = train.farePerSeat * seats;
        document.getElementById('bookingFare').value = `₹${totalFare.toFixed(2)}`;
        
        document.getElementById('trainInfo').innerHTML = `
            <p><strong>${train.trainName}</strong></p>
            <p>${train.source} → ${train.destination}</p>
            <p>Departure: ${train.departureTime} | Arrival: ${train.arrivalTime}</p>
            <p>Available Seats: <span style="color: #2ed573">${train.availableSeats}</span></p>
            <p>Fare per seat: ₹${train.farePerSeat}</p>
        `;
    }
}

async function createBooking(e) {
    e.preventDefault();
    
    const bookingData = {
        passengerId: document.getElementById('bookingPassenger').value,
        trainId: document.getElementById('bookingTrain').value,
        numSeats: parseInt(document.getElementById('bookingSeats').value)
    };
    
    try {
        const response = await fetch(`${API_BASE}/bookings`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(bookingData)
        });
        
        if (response.ok) {
            closeModal('bookingModal');
            loadBookings();
            showToast('Booking confirmed!');
        } else {
            const error = await response.json();
            showToast(error.error || 'Booking failed', 'error');
        }
    } catch (error) {
        showToast('Failed to create booking', 'error');
    }
}

async function cancelBooking(bookingId) {
    if (!confirm('Are you sure you want to cancel this booking?')) return;
    
    try {
        const response = await fetch(`${API_BASE}/bookings/${bookingId}`, { method: 'DELETE' });
        if (response.ok) {
            loadBookings();
            showToast('Booking cancelled!');
        } else {
            showToast('Failed to cancel booking', 'error');
        }
    } catch (error) {
        showToast('Failed to cancel booking', 'error');
    }
}

// ==================== SEARCH ====================
async function searchTrains() {
    const source = document.getElementById('searchSource').value.trim();
    const destination = document.getElementById('searchDestination').value.trim();
    
    if (!source || !destination) {
        showToast('Please enter both source and destination', 'error');
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE}/search?source=${encodeURIComponent(source)}&destination=${encodeURIComponent(destination)}`);
        const results = await response.json();
        
        const resultsDiv = document.getElementById('searchResults');
        
        if (results.length === 0) {
            resultsDiv.innerHTML = `
                <div class="search-result-card">
                    <p>No trains found for this route</p>
                </div>
            `;
            return;
        }
        
        resultsDiv.innerHTML = results.map(train => `
            <div class="search-result-card">
                <div class="train-route">
                    <div class="station">
                        <div class="city">${train.source}</div>
                        <div class="time">${train.departureTime}</div>
                    </div>
                    <div class="arrow">
                        <i class="fas fa-arrow-right"></i>
                    </div>
                    <div class="station">
                        <div class="city">${train.destination}</div>
                        <div class="time">${train.arrivalTime}</div>
                    </div>
                </div>
                <div class="train-details">
                    <div class="name">${train.trainName}</div>
                    <div class="fare">₹${train.farePerSeat.toFixed(2)}</div>
                    <div class="seats">${train.availableSeats} seats available</div>
                </div>
                <button class="btn btn-primary btn-sm" onclick="quickBook('${train.trainId}')">
                    <i class="fas fa-ticket-alt"></i> Book
                </button>
            </div>
        `).join('');
    } catch (error) {
        showToast('Search failed', 'error');
    }
}

async function quickBook(trainId) {
    await openBookingModal();
    document.getElementById('bookingTrain').value = trainId;
    updateFareInfo();
}

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    showPage('home');
});
