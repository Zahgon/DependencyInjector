package ch.jalu.injector.handlers.dependency;

import ch.jalu.injector.Injector;
import ch.jalu.injector.context.ResolutionContext;
import ch.jalu.injector.exceptions.InjectorException;
import ch.jalu.injector.factory.SingletonStore;
import ch.jalu.injector.handlers.Handler;
import ch.jalu.injector.handlers.instantiation.Resolution;
import ch.jalu.injector.handlers.instantiation.SimpleResolution;
import ch.jalu.injector.utils.ReflectionUtils;
import java.util.Collection;

/**
 * Dependency handler that builds {@link SingletonStore} objects.
 */
public class SingletonStoreDependencyHandler implements Handler {

    @Override
    public Resolution<?> resolve(ResolutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class SingletonStoreImpl<P> implements SingletonStore<P> {

        private final Injector injector;

        private final Class<P> parentClass;

        SingletonStoreImpl(Class<P> parentClass, Injector injector) {
            this.parentClass = parentClass;
            this.injector = injector;
        }

        @Override
        public <C extends P> C getSingleton(Class<C> clazz) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Collection<P> retrieveAllOfType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <C extends P> Collection<C> retrieveAllOfType(Class<C> clazz) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
