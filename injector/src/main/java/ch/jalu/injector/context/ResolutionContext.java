package ch.jalu.injector.context;

import ch.jalu.injector.Injector;
import ch.jalu.injector.exceptions.InjectorException;
import java.util.ArrayList;
import java.util.List;

/**
 * Resolution context: contains data about the object that is requested, such as identifying
 * information about the object to retrieve or construct and the context in which it is being
 * requested.
 */
public class ResolutionContext {

    private final Injector injector;

    private final ObjectIdentifier originalIdentifier;

    private ObjectIdentifier identifier;

    private List<ResolutionContext> parents = new ArrayList<>();

    /**
     * Creates a new resolution context with no predecessors.
     *
     * @param injector the injector
     * @param identifier the identifier of the object to create
     */
    public ResolutionContext(Injector injector, ObjectIdentifier identifier) {
        this.injector = injector;
        this.originalIdentifier = identifier;
        this.identifier = identifier;
    }

    /**
     * @return the injector
     */
    public Injector getInjector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectIdentifier getOriginalIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectIdentifier getIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ResolutionContext> getParents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the class to instantiate an object of.
     *
     * @param identifier class to use (child class of requested class)
     */
    public void setIdentifier(ObjectIdentifier identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a context for the given identifier with this context as parent.
     *
     * @param identifier the identifier to create a context for
     * @return the child context
     */
    public ResolutionContext createChildContext(ObjectIdentifier identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
