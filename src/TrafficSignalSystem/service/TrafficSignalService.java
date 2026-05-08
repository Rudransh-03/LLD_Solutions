package TrafficSignalSystem.service;

import TrafficSignalSystem.util.SignalStatus;
import TrafficSignalSystem.entity.TrafficSignal;

import java.util.Map;

import static TrafficSignalSystem.util.SignalStatus.GREEN;
import static TrafficSignalSystem.util.SignalStatus.YELLOW;

public class TrafficSignalService {

    public void updateRedTimeForAllSignals(Map<String, TrafficSignal> roadVsTrafficSignal, String roadId) {
        // we just iterate over all the roads, filter out roadId and set sum f red as sum of oher signals' yellow + green
    }

    public void updateSignalDuration(Map<String, TrafficSignal> roadVsTrafficSignal, String roadId, SignalStatus status, long newDuration) {
        TrafficSignal signal = roadVsTrafficSignal.get(roadId);
        if(status.equals(YELLOW)) signal.setYellowDurationSeconds(newDuration);
        else if (status.equals(GREEN)) signal.setGreenDurationSeconds(newDuration);
        updateRedTimeForAllSignals(roadVsTrafficSignal, roadId);
    }

    public long getDurationBasedOnColor(SignalStatus signalColor, TrafficSignal signal) {
        if(signalColor.equals(YELLOW)) return signal.getYellowDurationSeconds();
        else if (signalColor.equals(GREEN)) return signal.getGreenDurationSeconds();
        return -1;
    }
}
