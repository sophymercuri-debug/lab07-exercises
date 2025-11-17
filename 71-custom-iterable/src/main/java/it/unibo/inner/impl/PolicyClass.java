package it.unibo.inner.impl;

import java.util.Iterator;
import java.util.function.Predicate;

import it.unibo.inner.api.IterableWithPolicy;

public class PolicyClass<T> implements IterableWithPolicy<T> {

    private final T[]elements;
   
    public PolicyClass(T[] elements){
        this.elements=elements;
    }
    public Iterator<T> iterator(){
        return new InnerIterator();
    }
    public void setIterationPolicy(Predicate<T> filter){
        
    }
   
    class InnerIterator implements Iterator<T>{
        private int indice=0;

        @Override
        public boolean hasNext(){
          return indice<elements.length;
        }
        @Override
        public T next(){
            return PolicyClass.this.elements[indice++];
        }

    }

}
