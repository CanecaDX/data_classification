abstract class FinProgression extends Progression {
    
    protected long prev;

    public FinProgression(){
        this(0,1);
    }

    public FinProgression(long v1, long v2){
        super();
        this.first = v1;
        this.prev = v2-v1;
    }

    protected long nextValue(){
        long temp = prev;
        prev = curr;
        curr = curr + temp;
        return curr;
    }
}
