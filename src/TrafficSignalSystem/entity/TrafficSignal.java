package TrafficSignalSystem.entity;

import TrafficSignalSystem.util.SignalStatus;

public class TrafficSignal {

    private String signalId;
    private SignalStatus status;
    private long redDurationSeconds;
    private long greenDurationSeconds;
    private long yellowDurationSeconds;

    public TrafficSignal(String signalId, SignalStatus status, long greenDurationSeconds, long yellowDurationSeconds) {
        this.signalId = signalId;
        this.status = status;
        this.greenDurationSeconds = greenDurationSeconds;
        this.yellowDurationSeconds = yellowDurationSeconds;
    }

    public String getSignalId() {
        return signalId;
    }

    public void setSignalId(String signalId) {
        this.signalId = signalId;
    }

    public SignalStatus getStatus() {
        return status;
    }

    public void setStatus(SignalStatus status) {
        this.status = status;
    }

    public long getRedDurationSeconds() {
        return redDurationSeconds;
    }

    public void setRedDurationSeconds(long redDurationSeconds) {
        this.redDurationSeconds = redDurationSeconds;
    }

    public long getGreenDurationSeconds() {
        return greenDurationSeconds;
    }

    public void setGreenDurationSeconds(long greenDurationSeconds) {
        this.greenDurationSeconds = greenDurationSeconds;
    }

    public long getYellowDurationSeconds() {
        return yellowDurationSeconds;
    }

    public void setYellowDurationSeconds(long yellowDurationSeconds) {
        this.yellowDurationSeconds = yellowDurationSeconds;
    }
}
