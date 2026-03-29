public class OutButtons {
    private boolean upRequested;
    private boolean downRequested;

    void pressUp() {
        upRequested = true;
    }

    void pressDown() {
        downRequested = true;
    }

    boolean isUpRequested() {
        return upRequested;
    }

    boolean isDownRequested() {
        return downRequested;
    }

    void resetUp() {
        upRequested = false;
    }

    void resetDown() {
        downRequested = false;
    }
}
