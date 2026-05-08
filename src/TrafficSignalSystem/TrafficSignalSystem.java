package TrafficSignalSystem;

import TrafficSignalSystem.entity.Road;
import TrafficSignalSystem.entity.TrafficSignal;
import TrafficSignalSystem.service.TrafficSignalService;
import TrafficSignalSystem.util.EmergencyDeclarator;
import TrafficSignalSystem.util.SignalStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static TrafficSignalSystem.util.SignalStatus.*;

public class TrafficSignalSystem {

    private static final TrafficSignalService trafficSignalService = new TrafficSignalService();

    static Map<String, TrafficSignal> roadVsTrafficSignal = new HashMap<>();

    public static void main(String[] args) throws InterruptedException {

        List<Road> roads = new ArrayList<>();

        for (int i = 0; i <= 3; i++) {
            Road road = new Road(i + "");
            TrafficSignal signal = new TrafficSignal(i + "", RED, 5, 5);
            roadVsTrafficSignal.put(road.getRoadId(), signal);
            roads.add(road);
        }

        System.out.println("ih");

        int i = 0;

        while (true) {
            Road road = roads.get(i);
            TrafficSignal signal = roadVsTrafficSignal.get(road.getRoadId());
            doCountDown(YELLOW, road, signal);
            doCountDown(GREEN, road, signal);
            signal.setStatus(RED);
            i = (i+1) % roads.size();
        }
    }

    private static void doCountDown(SignalStatus signalColor, Road road, TrafficSignal signal) throws InterruptedException {
        long duration = trafficSignalService.getDurationBasedOnColor(signalColor, signal);
        signal.setStatus(signalColor);

        System.out.println("STARTING COUNTDOWN FOR: " + signalColor.name() + " for: " + duration + " seconds");

        while(duration-- > 0) {
            String emergencyRoadId = null;
            while(EmergencyDeclarator.isEmergency()) {
                System.out.println("EMERGENCY!!!!");
                emergencyRoadId = EmergencyDeclarator.getEmergencyRoad();
                signal.setStatus(RED);
                roadVsTrafficSignal.get(emergencyRoadId).setStatus(GREEN);
            }

            if(emergencyRoadId != null && !emergencyRoadId.equals(road.getRoadId())) {
                roadVsTrafficSignal.get(emergencyRoadId).setStatus(RED);
            }

            System.out.println(signalColor.name() + " countdown on road: " + road.getRoadId() + " remaining time: " + duration);
            Thread.sleep(1000);
        }
    }
}