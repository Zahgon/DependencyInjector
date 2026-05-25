package ch.jalu.injector.handlers.instantiation;

import ch.jalu.injector.context.ObjectIdentifier;
import ch.jalu.injector.context.ResolutionContext;
import ch.jalu.injector.exceptions.InjectorException;
import ch.jalu.injector.handlers.Handler;
import ch.jalu.injector.utils.InjectorUtils;
import ch.jalu.injector.utils.ReflectionUtils;
import javax.annotation.Nullable;
import javax.inject.Provider;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static ch.jalu.injector.context.StandardResolutionType.SINGLETON;
import static ch.jalu.injector.utils.InjectorUtils.checkArgument;

/**
 * Default handler for {@link Provider} objects. Registers providers and classes and creates
 * {@link Resolution} objects for classes it can handle.
 */
public class ProviderHandler implements Handler {

    protected Map<Class<?>, ProviderBasedInstantiation<?>> providers = new HashMap<>();

    @Override
    public <T> void onProvider(Class<T> clazz, Provider<? extends T> provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, P extends Provider<? extends T>> void onProviderClass(Class<T> clazz, Class<P> providerClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Resolution<?> resolve(ResolutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private Resolution<?> handleProviderRequest(ResolutionContext context) {
        Class<?> genericType = ReflectionUtils.getGenericType(context.getIdentifier().getType());
        if (genericType == null) {
            throw new InjectorException("Injection of a provider was requested but no generic type was given");
        }
        ProviderBasedInstantiation<?> givenInstantiation = providers.get(genericType);
        if (givenInstantiation == null) {
            Provider<?> defaultProvider = () -> context.getInjector().newInstance(genericType);
            return new SimpleResolution<>(defaultProvider);
        }
        return givenInstantiation.createProviderResolution();
    }

    /**
     * Resolution that instantiates an object with a predefined Provider.
     *
     * @param <T> the object type
     */
    private interface ProviderBasedInstantiation<T> extends Resolution<T> {

        Resolution<Provider<? extends T>> createProviderResolution();
    }

    /**
     * Resolution of an object via a known provider.
     *
     * @param <T> the object type
     */
    private static final class InstantiationByProvider<T> implements ProviderBasedInstantiation<T> {

        private final Provider<? extends T> provider;

        InstantiationByProvider(Provider<? extends T> provider) {
            this.provider = provider;
        }

        @Override
        public List<ObjectIdentifier> getDependencies() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T instantiateWith(Object... values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isInstantiation() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Resolution<Provider<? extends T>> createProviderResolution() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Resolution of an object with a known provider class.
     *
     * @param <T> the object type
     */
    private static final class InstantiationByProviderClass<T> implements ProviderBasedInstantiation<T> {

        private final Class<? extends Provider<? extends T>> providerClass;

        InstantiationByProviderClass(Class<? extends Provider<? extends T>> providerClass) {
            this.providerClass = providerClass;
        }

        @Override
        public List<ObjectIdentifier> getDependencies() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public T instantiateWith(Object... values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isInstantiation() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Resolution<Provider<? extends T>> createProviderResolution() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
