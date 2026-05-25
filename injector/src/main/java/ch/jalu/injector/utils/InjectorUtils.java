package ch.jalu.injector.utils;

import ch.jalu.injector.exceptions.InjectorException;
import javax.annotation.Nullable;
import java.lang.reflect.Modifier;

/**
 * Class with simple utility methods.
 */
public final class InjectorUtils {

    private InjectorUtils() {
    }

    public static void checkNotNull(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkNotNull(Object o, String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> void checkNoNullValues(T... arr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether the given array contains a null value or not.
     *
     * @param arr the array to process
     * @return true if at least one entry is null, false otherwise
     */
    public static boolean containsNullValue(Object... arr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void checkArgument(boolean expression, String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void rethrowException(Exception e) throws InjectorException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static <T> T firstNotNull(T obj1, T obj2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean canInstantiate(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
