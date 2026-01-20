public class Fraction{
    private int numerator;
    private int denominator;
    
    public Fraction(){
        this.numerator=0;
        this.denominator=1;
    }
    
    public Fraction(int n, int d){
        this.numerator=n;
        this.setDenom(d);
    }
    
    public Fraction(String fraction){
        String [] numbers = fraction.split("/");
        int n=Integer.parseInt(numbers[0]);
        int d=Integer.parseInt(numbers[1]);
        
        this.numerator=n;
        this.setDenom(d);
    }
    
    public Fraction(Fraction f){
        this.numerator=f.numerator;
        this.denominator=f.denominator;
    }
    
    public String toString(){
        return numerator + "/" + denominator;
    }
    
    public int getNum(){
        return this.numerator;
    }
    
    public int getDenom(){
        return this.denominator;
    }
    
    public double toDouble(){
        return (double)numerator/denominator;
    }
    
    public void setNum(int n){
        this.numerator=n;
    }
    
    public void setDenom(int d){
        if(d!=0){
            this.denominator=d;
        } else {
            this.denominator=1;
            System.out.println("Error: Denominator can't be 0");
        }
    }
}