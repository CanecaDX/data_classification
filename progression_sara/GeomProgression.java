abstract class GeomProgression extends Progression{

    protected long base;

    public GeomProgression(){
        this(2);
    }

    public GeomProgression(long base){
        super();
        this.base = base;
        this.first = 1;
        this.curr = first;
    }

    protected long nextValue(){
        return curr = curr * base;
    }

    
}
