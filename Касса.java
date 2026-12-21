class NotEnoughSeatsException extends Exception {
    public NotEnoughSeatsException(String reason) {
        super(reason);
    }
}

class BookingDesk {
    private int available;

    public BookingDesk(int seats) {
        if (seats < 0) throw new IllegalArgumentException("Число мест не может быть отрицательным.");
        available = seats;
    }

    public int getFreeSeats() {
        return available;
    }

    public void reserve(int count) throws NotEnoughSeatsException {
        if (count < 1) throw new IllegalArgumentException("Бронировать можно от одного места.");
        if (count > available) {
            throw new NotEnoughSeatsException("Запрошено " + count + ", доступно " + available);
        }
        available -= count;
    }
}

public class Касса {
    static void attempt(BookingDesk desk, int requested) {
        try {
            desk.reserve(requested);
            System.out.println("Бронь подтверждена на " + requested + " мест.");
        } catch (NotEnoughSeatsException error) {
            System.out.println("Не хватает мест. " + error.getMessage());
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        } finally {
            System.out.println("Запрос обработан");
        }
        System.out.println("Свободно: " + desk.getFreeSeats());
    }

    public static void main(String[] args) {
        BookingDesk desk = new BookingDesk(5);
        int[] requests = {2, 10, -1, 3};
        for (int request : requests) attempt(desk, request);
    }
}
