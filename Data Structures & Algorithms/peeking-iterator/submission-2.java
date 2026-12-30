// Java Iterator interface reference:
// https://docs.oracle.com/javase/8/docs/api/java/util/Iterator.html

class PeekingIterator implements Iterator<Integer> {
    ArrayList<Integer> list = new ArrayList<>();
    int index = 0; 
    public PeekingIterator(Iterator<Integer> iterator) {
        // initialize any member here.
        while(iterator.hasNext()){
            list.add(iterator.next());
        } 
    }

    // Returns the next element in the iteration without advancing the iterator.
    public Integer peek() {
        return list.get(index); 
    }

    // hasNext() and next() should behave the same as in the Iterator interface.
    // Override them if needed.
    @Override
    public Integer next() {
        Integer value = list.get(index);
        index++; 
        return value; 
    }

    @Override
    public boolean hasNext() {
        if (index <= list.size() - 1){
            return true;
        }
        return false; 
    }
}
