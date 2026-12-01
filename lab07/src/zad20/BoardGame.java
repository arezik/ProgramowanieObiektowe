package zad20;

public class BoardGame extends LibraryItem implements Reservable {
    private static final int LOAN_DAYS = 14;
    private int minPlayers;
    private boolean reserved;

    public BoardGame(int id, String title, int minPlayers) {
        super(id, title);
        this.minPlayers = minPlayers;
    }

    public int getMinPlayers() {
        return minPlayers;
    }

    @Override
    public int getLoanDays() {
        return LOAN_DAYS;
    }

    @Override
    public void reserve() {
        this.reserved = true;
    }

    @Override
    public boolean isReserved() {
        return reserved;
    }
}
