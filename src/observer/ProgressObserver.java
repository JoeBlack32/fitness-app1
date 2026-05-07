package observer;

public interface ProgressObserver {
    void update(ProgressEvent event);
    String getObserverName();
}
