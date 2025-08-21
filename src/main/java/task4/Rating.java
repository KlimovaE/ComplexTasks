package task4;

public class Rating <T extends Number>{
    private T rating;

    public Rating(T rating) {
        if(rating == null) {
           throw new InvalidRatingException("Оценка не может быть null");
                   }

        if(rating.doubleValue() < 1 || rating.doubleValue() > 10) {
            throw new InvalidRatingException("Оценка должна быть в пределах от 1 до 10");
        }
        this.rating = rating;
    }

    public T getRating() {
        return rating;
    }
}
