class game{
    private String pname="kohili";
    private int phealth=90;
    private int plevel=5;
    public String getPname(){
        return pname;
    }
    public int getphealth(){
        return phealth;
    }
    public int getplevel(){
        return plevel;
    }
    public void setpname(String pname){
        this.pname=pname;

    }
    public void setplevel(int plevel){
        this.plevel=plevel;
    }
    public void setphealth(int phealth){
        this.phealth=phealth;
        if(phealth<=20){
             System.out.println("not eligable");
        }
        else{
            System.out.println("all the best");

        }
    }
}
public class encap1 {
    static void main(String[] args) {
        game obj=new game();
        System.out.println(obj.getPname());
        System.out.println(obj.getphealth());
        System.out.println(obj.getplevel());
        obj.setpname("chandu");
        obj.setphealth(80);
        obj.setplevel(4);
        System.out.println(obj.getPname());
        System.out.println(obj.getphealth());
        System.out.println(obj.getplevel());
    }
}
