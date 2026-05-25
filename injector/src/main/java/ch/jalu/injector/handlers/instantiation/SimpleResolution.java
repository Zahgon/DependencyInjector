package ch.jalu.injector.handlers.instantiation;

import ch.jalu.injector.context.ObjectIdentifier;
import java.util.Collections;
import java.util.List;

/**
 * Simple object resolution: wraps an already existing object that should be used as an {@link Resolution}.
 */
public class SimpleResolution<T> implements Resolution<T> {

    private final T object;

    public SimpleResolution(T object) {
        this.object = object;
    }

    @Override
    public List<ObjectIdentifier> getDependencies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T instantiateWith(Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
