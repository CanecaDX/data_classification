abstract class ArithProgression extends Progression {

    protected long inc;

    public ArithProgression(){
        this(1);
    }

    public ArithProgression(long inc){
        super();
        this.inc = inc;
    }

    protected long nextValue(){
        return curr = curr + inc;
    }




}
