package ch.jalu.injector.extras.handlers;

import ch.jalu.injector.context.ObjectIdentifier;
import ch.jalu.injector.context.ResolutionContext;
import ch.jalu.injector.context.ResolutionType;
import ch.jalu.injector.exceptions.InjectorException;
import ch.jalu.injector.extras.AllInstances;
import ch.jalu.injector.handlers.dependency.TypeSafeAnnotationHandler;
import ch.jalu.injector.handlers.instantiation.Resolution;
import ch.jalu.injector.utils.InjectorUtils;
import ch.jalu.injector.utils.ReflectionUtils;
import org.reflections.Reflections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Handler for {@link AllInstances}. Finds all subtypes of the given dependency,
 * instantiates them and assigns the collection to the given dependency.
 * <p>
 * Requires that you add the <a href="https://github.com/ronmamo/reflections">reflections project</a>
 * as dependency to be able to use this.
 */
public class AllInstancesAnnotationHandler extends TypeSafeAnnotationHandler<AllInstances> {

    private Reflections reflections;

    public AllInstancesAnnotationHandler(String rootPackage) {
        reflections = new Reflections(rootPackage);
    }

    @Override
    protected Class<AllInstances> getAnnotationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Resolution<?> resolveValueSafely(ResolutionContext context, AllInstances annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class AllInstancesInstantiation implements Resolution<Object> {

        private final Class<?> rawCollectionType;

        private final List<ObjectIdentifier> dependencies;

        AllInstancesInstantiation(Class<?> rawCollectionType, List<ObjectIdentifier> dependencies) {
            this.rawCollectionType = rawCollectionType;
            this.dependencies = dependencies;
        }

        @Override
        public List<ObjectIdentifier> getDependencies() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object instantiateWith(Object... values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isInstantiation() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
