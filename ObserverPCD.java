public class ObserverPCD implements Observer {

    private String oName = "XXX";

    public ObserverPCD(String name){

        setName(name);
    }

    public void setName(String newName) {

        this.oName = newName;
    }

    @Override
    public String getName() {

        return this.oName;
    }

    @Override
    public void update(double Data) {

        String obsName = this.oName;
        System.out.println("\t" + obsName + "\t\t\t\t\t<=>" + Data + "\n");
    }
}
