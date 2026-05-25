package ch.jalu.injector.handlers.instantiation;

import ch.jalu.injector.context.ObjectIdentifier;
import ch.jalu.injector.utils.InjectorUtils;
import ch.jalu.injector.utils.ReflectionUtils;
import java.lang.annotation.Annotation;
import java.lang.ref.SoftReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import static ch.jalu.injector.context.StandardResolutionType.SINGLETON;

/**
 * The injector's default instantiation method; injects constructor and fields.
 *
 * @see StandardInjectionProvider
 */
public class StandardInjection<T> implements Resolution<T> {

    private final Constructor<T> constructor;

    private final List<Field> fields;

    private SoftReference<List<ObjectIdentifier>> dependencies;

    /**
     * Constructs a standard injection object.
     *
     * @param constructor the constructor to create objects with
     * @param fields the fields to inject after instantiation
     */
    public StandardInjection(Constructor<T> constructor, List<Field> fields) {
        this.constructor = constructor;
        this.fields = fields;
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

    private List<ObjectIdentifier> buildConstructorDependencies() {
        final Type[] parameters = constructor.getGenericParameterTypes();
        final Annotation[][] annotations = constructor.getParameterAnnotations();
        List<ObjectIdentifier> dependencies = new ArrayList<>(parameters.length);
        for (int i = 0; i < parameters.length; ++i) {
            dependencies.add(new ObjectIdentifier(SINGLETON, parameters[i], annotations[i]));
        }
        return dependencies;
    }

    private List<ObjectIdentifier> buildFieldDependencies() {
        return fields.stream().map(f -> new ObjectIdentifier(SINGLETON, f.getGenericType(), f.getAnnotations())).collect(Collectors.toList());
    }
}
