package api;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import services.*;
import models.*;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 * REST API Server for Railway Management System
 */
public class RailwayServer {
    private static TrainService trainService;
    private static PassengerService passengerService;
    private static BookingService bookingService;

    public static void main(String[] args) throws IOException {
        trainService = new TrainService();
        passengerService = new PassengerService();
        bookingService = new BookingService(trainService, passengerService);

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // API endpoints
        server.createContext("/api/trains", new TrainHandler());
        server.createContext("/api/passengers", new PassengerHandler());
        server.createContext("/api/bookings", new BookingHandler());
        server.createContext("/api/search", new SearchHandler());

        server.setExecutor(null);
        server.start();
        System.out.println("Railway Server started at http://localhost:8080");
    }

    private static void sendResponse(HttpExchange exchange, int code, String response) throws IOException {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
        exchange.getResponseHeaders().add("Content-Type", "application/json");

        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(code, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }

    private static String readRequestBody(HttpExchange exchange) throws IOException {
        InputStream is = exchange.getRequestBody();
        return new String(is.readAllBytes(), StandardCharsets.UTF_8);
    }

    // Train API Handler
    static class TrainHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();

            if (method.equals("OPTIONS")) {
                sendResponse(exchange, 200, "");
                return;
            }

            String path = exchange.getRequestURI().getPath();
            String[] parts = path.split("/");

            try {
                switch (method) {
                    case "GET" -> handleGet(exchange, parts);
                    case "POST" -> handlePost(exchange);
                    case "PUT" -> handlePut(exchange, parts);
                    case "DELETE" -> handleDelete(exchange, parts);
                    default -> sendResponse(exchange, 405, "{\"error\":\"Method not allowed\"}");
                }
            } catch (Exception e) {
                sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }

        private void handleGet(HttpExchange exchange, String[] parts) throws IOException {
            if (parts.length > 3) {
                Train train = trainService.getTrainById(parts[3]);
                if (train != null) {
                    sendResponse(exchange, 200, trainToJson(train));
                } else {
                    sendResponse(exchange, 404, "{\"error\":\"Train not found\"}");
                }
            } else {
                sendResponse(exchange, 200, trainsToJson(trainService.getAllTrains()));
            }
        }

        private void handlePost(HttpExchange exchange) throws IOException {
            String body = readRequestBody(exchange);
            Train train = jsonToTrain(body, trainService.generateTrainId());
            trainService.addTrain(train);
            sendResponse(exchange, 201, trainToJson(train));
        }

        private void handlePut(HttpExchange exchange, String[] parts) throws IOException {
            if (parts.length > 3) {
                String body = readRequestBody(exchange);
                Train train = jsonToTrain(body, parts[3]);
                if (trainService.updateTrain(parts[3], train)) {
                    sendResponse(exchange, 200, trainToJson(train));
                } else {
                    sendResponse(exchange, 404, "{\"error\":\"Train not found\"}");
                }
            }
        }

        private void handleDelete(HttpExchange exchange, String[] parts) throws IOException {
            if (parts.length > 3 && trainService.deleteTrain(parts[3])) {
                sendResponse(exchange, 200, "{\"message\":\"Train deleted\"}");
            } else {
                sendResponse(exchange, 404, "{\"error\":\"Train not found\"}");
            }
        }
    }

    // Passenger API Handler
    static class PassengerHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();

            if (method.equals("OPTIONS")) {
                sendResponse(exchange, 200, "");
                return;
            }

            String path = exchange.getRequestURI().getPath();
            String[] parts = path.split("/");

            try {
                switch (method) {
                    case "GET" -> handleGet(exchange, parts);
                    case "POST" -> handlePost(exchange);
                    case "PUT" -> handlePut(exchange, parts);
                    case "DELETE" -> handleDelete(exchange, parts);
                    default -> sendResponse(exchange, 405, "{\"error\":\"Method not allowed\"}");
                }
            } catch (Exception e) {
                sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }

        private void handleGet(HttpExchange exchange, String[] parts) throws IOException {
            if (parts.length > 3) {
                Passenger p = passengerService.getPassengerById(parts[3]);
                if (p != null) {
                    sendResponse(exchange, 200, passengerToJson(p));
                } else {
                    sendResponse(exchange, 404, "{\"error\":\"Passenger not found\"}");
                }
            } else {
                sendResponse(exchange, 200, passengersToJson(passengerService.getAllPassengers()));
            }
        }

        private void handlePost(HttpExchange exchange) throws IOException {
            String body = readRequestBody(exchange);
            Passenger p = jsonToPassenger(body, passengerService.generatePassengerId());
            passengerService.registerPassenger(p);
            sendResponse(exchange, 201, passengerToJson(p));
        }

        private void handlePut(HttpExchange exchange, String[] parts) throws IOException {
            if (parts.length > 3) {
                String body = readRequestBody(exchange);
                Passenger p = jsonToPassenger(body, parts[3]);
                if (passengerService.updatePassenger(parts[3], p)) {
                    sendResponse(exchange, 200, passengerToJson(p));
                } else {
                    sendResponse(exchange, 404, "{\"error\":\"Passenger not found\"}");
                }
            }
        }

        private void handleDelete(HttpExchange exchange, String[] parts) throws IOException {
            if (parts.length > 3 && passengerService.deletePassenger(parts[3])) {
                sendResponse(exchange, 200, "{\"message\":\"Passenger deleted\"}");
            } else {
                sendResponse(exchange, 404, "{\"error\":\"Passenger not found\"}");
            }
        }
    }

    // Booking API Handler
    static class BookingHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();

            if (method.equals("OPTIONS")) {
                sendResponse(exchange, 200, "");
                return;
            }

            String path = exchange.getRequestURI().getPath();
            String[] parts = path.split("/");

            try {
                switch (method) {
                    case "GET" -> handleGet(exchange, parts);
                    case "POST" -> handlePost(exchange);
                    case "DELETE" -> handleCancel(exchange, parts);
                    default -> sendResponse(exchange, 405, "{\"error\":\"Method not allowed\"}");
                }
            } catch (Exception e) {
                sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        }

        private void handleGet(HttpExchange exchange, String[] parts) throws IOException {
            if (parts.length > 3) {
                Booking b = bookingService.getBookingById(parts[3]);
                if (b != null) {
                    sendResponse(exchange, 200, bookingToJson(b));
                } else {
                    sendResponse(exchange, 404, "{\"error\":\"Booking not found\"}");
                }
            } else {
                sendResponse(exchange, 200, bookingsToJson(bookingService.getAllBookings()));
            }
        }

        private void handlePost(HttpExchange exchange) throws IOException {
            String body = readRequestBody(exchange);
            String passengerId = getJsonValue(body, "passengerId");
            String trainId = getJsonValue(body, "trainId");
            int seats = Integer.parseInt(getJsonValue(body, "numSeats"));

            Booking b = bookingService.createBooking(passengerId, trainId, seats);
            if (b != null) {
                sendResponse(exchange, 201, bookingToJson(b));
            } else {
                sendResponse(exchange, 400, "{\"error\":\"Booking failed. Check passenger/train/seats.\"}");
            }
        }

        private void handleCancel(HttpExchange exchange, String[] parts) throws IOException {
            if (parts.length > 3 && bookingService.cancelBooking(parts[3])) {
                sendResponse(exchange, 200, "{\"message\":\"Booking cancelled\"}");
            } else {
                sendResponse(exchange, 404, "{\"error\":\"Booking not found or already cancelled\"}");
            }
        }
    }

    // Search Handler
    static class SearchHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (exchange.getRequestMethod().equals("OPTIONS")) {
                sendResponse(exchange, 200, "");
                return;
            }

            String query = exchange.getRequestURI().getQuery();
            String source = "", destination = "";

            if (query != null) {
                for (String param : query.split("&")) {
                    String[] kv = param.split("=");
                    if (kv[0].equals("source")) source = kv[1];
                    if (kv[0].equals("destination")) destination = kv[1];
                }
            }

            ArrayList<Train> results = trainService.searchTrains(source, destination);
            sendResponse(exchange, 200, trainsToJson(results));
        }
    }

    // JSON Helper Methods
    private static String trainToJson(Train t) {
        return String.format(
            "{\"trainId\":\"%s\",\"trainName\":\"%s\",\"source\":\"%s\",\"destination\":\"%s\"," +
            "\"departureTime\":\"%s\",\"arrivalTime\":\"%s\",\"totalSeats\":%d,\"availableSeats\":%d,\"farePerSeat\":%.2f}",
            t.getTrainId(), t.getTrainName(), t.getSource(), t.getDestination(),
            t.getDepartureTime(), t.getArrivalTime(), t.getTotalSeats(), t.getAvailableSeats(), t.getFarePerSeat()
        );
    }

    private static String trainsToJson(ArrayList<Train> trains) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < trains.size(); i++) {
            sb.append(trainToJson(trains.get(i)));
            if (i < trains.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    private static Train jsonToTrain(String json, String id) {
        return new Train(
            id,
            getJsonValue(json, "trainName"),
            getJsonValue(json, "source"),
            getJsonValue(json, "destination"),
            getJsonValue(json, "departureTime"),
            getJsonValue(json, "arrivalTime"),
            Integer.parseInt(getJsonValue(json, "totalSeats")),
            Double.parseDouble(getJsonValue(json, "farePerSeat"))
        );
    }

    private static String passengerToJson(Passenger p) {
        return String.format(
            "{\"passengerId\":\"%s\",\"name\":\"%s\",\"age\":%d,\"phone\":\"%s\",\"email\":\"%s\"}",
            p.getPassengerId(), p.getName(), p.getAge(), p.getPhone(), p.getEmail()
        );
    }

    private static String passengersToJson(ArrayList<Passenger> passengers) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < passengers.size(); i++) {
            sb.append(passengerToJson(passengers.get(i)));
            if (i < passengers.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    private static Passenger jsonToPassenger(String json, String id) {
        return new Passenger(
            id,
            getJsonValue(json, "name"),
            Integer.parseInt(getJsonValue(json, "age")),
            getJsonValue(json, "phone"),
            getJsonValue(json, "email")
        );
    }

    private static String bookingToJson(Booking b) {
        return String.format(
            "{\"bookingId\":\"%s\",\"passengerId\":\"%s\",\"trainId\":\"%s\"," +
            "\"numSeats\":%d,\"totalFare\":%.2f,\"bookingDate\":\"%s\",\"status\":\"%s\"}",
            b.getBookingId(), b.getPassengerId(), b.getTrainId(),
            b.getNumSeats(), b.getTotalFare(), b.getBookingDate(), b.getStatus()
        );
    }

    private static String bookingsToJson(ArrayList<Booking> bookings) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < bookings.size(); i++) {
            sb.append(bookingToJson(bookings.get(i)));
            if (i < bookings.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    private static String getJsonValue(String json, String key) {
        String search = "\"" + key + "\":";
        int start = json.indexOf(search);
        if (start == -1) return "";
        start += search.length();
        
        if (json.charAt(start) == '"') {
            start++;
            int end = json.indexOf("\"", start);
            return json.substring(start, end);
        } else {
            int end = start;
            while (end < json.length() && json.charAt(end) != ',' && json.charAt(end) != '}') {
                end++;
            }
            return json.substring(start, end).trim();
        }
    }
}
