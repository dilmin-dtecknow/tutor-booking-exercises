public enum BookingStatus {
    PENDING,
    CONFIRMED,
    CANCELLED,
    COMPLETED;

    public boolean canTransitionTo(BookingStatus newStatus) {

        switch (this) {
            case PENDING:
                return newStatus == CONFIRMED || newStatus == CANCELLED;

            case CONFIRMED:
                return newStatus == COMPLETED || newStatus == CANCELLED;

            case CANCELLED:
                return false; // cannot change after cancel

            case COMPLETED:
                return false; // cannot change after complete

            default:
                return false;
        }
    }
}

