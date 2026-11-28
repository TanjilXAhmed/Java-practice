
package problem1;
class Book {
    private String title;
    private int[] ratings;
    private int maxRatings;
    private int ratingsAdded;
    private int count=0;
    public Book(String title, int maxRatings){
        this.title=title;
        this.maxRatings=maxRatings;
    }
    public void addRating(int rating) {
        if (count > ratings.length) {
            ratings[count] = rating;
            count++;
        } else {
            System.out.println("Cannot add rating. Maximum ratings reached.");
        }
    }
    public double getAverageRating() {
        if (count == 0) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < ratings.length; i++) {
            sum = sum + ratings[i];
        }
        double average = (sum / ratings.length);
        return average;
    }
    public void showDetails(){
        System.out.println("Titles: "+title+" Average: "+getAverageRating());
    }
    public boolean isPopular(){
        if(getAverageRating()>=4)
          return true;
        else
            return false;
    }
}
