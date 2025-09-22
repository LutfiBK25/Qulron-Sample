package com.qulron.qulron_yms_backend.dto;

import lombok.Data;

import java.util.List;

// This is not used anymore, we are using the OSRM service directly
@Data
public class RouteRequest {
    private List<Waypoint> waypoints;
    private String profile = "driving"; // default profile

    public RouteRequest() {}

    public RouteRequest(List<Waypoint> waypoints, String profile) {
        this.waypoints = waypoints;
        this.profile = profile;
    }

    public List<Waypoint> getWaypoints() {
        return waypoints;
    }

    public void setWaypoints(List<Waypoint> waypoints) {
        this.waypoints = waypoints;
    }

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    // Nested Waypoint class
    public static class Waypoint {
        private double lat;
        private double lng;

        public Waypoint() {}

        public Waypoint(double lat, double lng) {
            this.lat = lat;
            this.lng = lng;
        }

        public double getLat() {
            return lat;
        }

        public void setLat(double lat) {
            this.lat = lat;
        }

        public double getLng() {
            return lng;
        }

        public void setLng(double lng) {
            this.lng = lng;
        }

        @Override
        public String toString() {
            return "Waypoint{lat=" + lat + ", lng=" + lng + "}";
        }
    }

    @Override
    public String toString() {
        return "RouteRequest{waypoints=" + waypoints + ", profile='" + profile + "'}";
    }
}