package FplMarket.Controller;

public interface NaviController {
    /**
     * btn[|<].clicked()
     */
    void moveFirst();
    /**
     * btn[<<].clicked()
     */
    void movePrevious();
    /**
     * btn[>>].clicked()
     */
    void moveNext();
    /**
     * btn[>|].clicked()
     */
    void moveLast();
}