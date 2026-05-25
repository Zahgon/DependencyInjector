package ch.jalu.injector;

import ch.jalu.injector.context.ObjectIdentifier;
import ch.jalu.injector.context.ResolutionContext;
import ch.jalu.injector.context.ResolutionType;
import ch.jalu.injector.context.StandardResolutionType;
import ch.jalu.injector.exceptions.InjectorException;
import ch.jalu.injector.handlers.Handler;
import ch.jalu.injector.handlers.instantiation.Resolution;
import ch.jalu.injector.utils.InjectorUtils;
import javax.annotation.Nullable;
import javax.inject.Provider;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static ch.jalu.injector.context.StandardResolutionType.REQUEST_SCOPED;
import static ch.jalu.injector.context.StandardResolutionType.REQUEST_SCOPED_IF_HAS_DEPENDENCIES;
import static ch.jalu.injector.context.StandardResolutionType.SINGLETON;
import static ch.jalu.injector.utils.InjectorUtils.checkNotNull;
import static ch.jalu.injector.utils.InjectorUtils.containsNullValue;
import static ch.jalu.injector.utils.InjectorUtils.firstNotNull;
import static ch.jalu.injector.utils.InjectorUtils.rethrowException;

/**
 * Implementation of {@link Injector}.
 */
public class InjectorImpl implements Injector {

    protected Map<Class<?>, Object> objects;

    protected InjectorConfig config;

    /**
     * Constructor.
     *
     * @param config injector configuration
     * @see InjectorBuilder
     */
    protected InjectorImpl(InjectorConfig config) {
        this.config = config;
        this.objects = new HashMap<>();
        this.objects.put(Injector.class, this);
    }

    @Override
    public <T> void register(Class<? super T> clazz, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void provide(Class<? extends Annotation> clazz, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getSingleton(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T newInstance(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getIfAvailable(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T createIfHasDependencies(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Collection<T> retrieveAllOfType(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> void registerProvider(Class<T> clazz, Provider<? extends T> provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, P extends Provider<? extends T>> void registerProvider(Class<T> clazz, Class<P> providerClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InjectorConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private <T> T resolve(ResolutionType resolutionType, Class<?> clazz) {
        return (T) resolveContext(new ResolutionContext(this, new ObjectIdentifier(resolutionType, clazz)));
    }

    /**
     * Returns the object as defined by the given context.
     *
     * @param context the context to resolve the object for
     * @return the resolved object, {@code null} if the context specifies it is optional and some criteria is not met
     */
    @Nullable
    protected Object resolveContext(ResolutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolves the dependencies as defined by the given resolution.
     * If a dependency is resolved to {@code null}, the process is aborted and the remaining dependencies
     * are not resolved.
     *
     * @param context the resolution context
     * @param resolution the resolution whose dependencies should be provided
     * @return array with the dependencies, in the same order as given by the resolution
     */
    protected Object[] resolveDependencies(ResolutionContext context, Resolution<?> resolution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called when a resolved dependency is null, this method may throw an exception in the cases when this
     * should not happen. If this method does not throw an exception, null is returned from {@link #resolveContext}.
     *
     * @param context the resolution context
     */
    protected void throwForUnexpectedNullDependency(ResolutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isContextChildOfOptionalRequest(ResolutionContext context) {
        return !context.getParents().isEmpty() && context.getParents().get(0).getIdentifier().getResolutionType() == REQUEST_SCOPED_IF_HAS_DEPENDENCIES;
    }

    /**
     * Calls the defined handlers and returns the first {@link Resolution} that is returned based on
     * the provided resolution context. Throws an exception if no handler returned a resolution.
     *
     * @param context the context to find the resolution for
     * @return the resolution
     */
    protected Resolution<?> findResolutionOrFail(ResolutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Invokes the handler's post construct method when appropriate. Returns the object as returned by the
     * handlers, which may be different from the provided one.
     *
     * @param instance the object that was resolved
     * @param context the resolution context
     * @param resolution the resolution used to get the object
     * @param <T> the object's type
     * @return the object to use (as post construct methods may change it)
     */
    protected <T> T runPostConstructHandlers(T instance, ResolutionContext context, Resolution<?> resolution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
