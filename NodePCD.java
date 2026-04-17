public class NodePCD extends Subject {

    private double actualTemp = 0;

    public NodePCD(double newTemp){

        setActualTemp(newTemp);
    }

    @Override
    public void addObserver(Observer o) {

        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {

        boolean remove = observers.remove(o);
        if(!remove)
            System.out.println("Observador não encontrado!");
        else
            System.out.println("Observador " + o.getName() + " removido com sucesso.");
    }

    @Override
    public void notifyObserver() {

        for(Observer o : observers){

            o.update(actualTemp);
        }
    }

    public void setActualTemp(double newTemp) {

        this.actualTemp = newTemp;
    }

    public double getActualTemp() {

        return this.actualTemp;
    }
}
