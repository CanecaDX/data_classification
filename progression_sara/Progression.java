abstract class Progression {
 
    protected long first;
    protected long curr;

    public Progression() {
        this.first = 0;
        this.curr = 0;
    }

    protected long firstValue(){
        return curr = first;
    }

    protected long nextValue(){
        return curr++;
    }

    protected abstract void printProgression(int n);

}
