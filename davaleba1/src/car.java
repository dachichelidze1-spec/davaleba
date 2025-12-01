public class car {
   private int year;
    private  String model;
    private int carnumber;
    private  String marka;
    car(int year,String model,int carnumber,String marka){
        this.year=year;
        this.model=model;
        this.carnumber=carnumber;
        this.marka=marka;

    }
    public void printinfo(){
        System.out.println(year+model+carnumber+marka);
    }





}
