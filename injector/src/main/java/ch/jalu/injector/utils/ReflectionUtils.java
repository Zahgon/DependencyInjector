package ch.jalu.injector.utils;

import ch.jalu.injector.annotations.NoFieldScan;
import ch.jalu.injector.annotations.NoMethodScan;
import ch.jalu.injector.exceptions.InjectorException;
import ch.jalu.injector.exceptions.InjectorReflectionException;
import javax.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * Reflection methods.
 */
public final class ReflectionUtils {

    private ReflectionUtils() {
    }

    /**
     * Gets the value of the given field in the given instance.
     *
     * @param field the field to retrieve
     * @param instance the instance to retrieve it from ({@code null} for static fields)
     * @return the field's value
     */
    public static Object getFieldValue(Field field, Object instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the given field on the given instance.
     *
     * @param field the field to set
     * @param instance the instance to set the field in ({@code null} for static fields)
     * @param value the value to set
     */
    public static void setField(Field field, Object instance, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Invokes the given method on the given instance with the provided parameters.
     *
     * @param method the method to invoke
     * @param instance the instance to invoke it from ({@code null} for static methods)
     * @param parameters the parameters to use
     * @return the returned value from the method invocation
     */
    public static Object invokeMethod(Method method, Object instance, Object... parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Invokes the given constructor with the provided parameters.
     *
     * @param constructor the constructor
     * @param parameters the parameters to invoke the constructor with
     * @param <T> the type the constructor belongs to
     * @return the instantiated object
     */
    public static <T> T newInstance(Constructor<T> constructor, Object... parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the generic subtype of the given type.
     *
     * @param genericType the type to get the generic type from
     * @return the generic type, or null if not applicable
     */
    @Nullable
    public static Class<?> getGenericType(@Nullable Type genericType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the type the collection (array, Iterable) consists of.
     *
     * @param mainType the main type
     * @param genericType the generic type if available
     * @return the type the array/Iterable consists of, or null if not applicable
     */
    @Nullable
    public static Class<?> getCollectionType(Class<?> mainType, @Nullable Type genericType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Attempts to convert the given {@code result} Set to the given collection type. If the given class
     * to match is an array, an array will be returned without any type checks. Otherwise, tries to satisfy
     * the field by returning a Set or a List instance. Throws an exception if no type could be used.
     *
     * @param rawType the collection type to match
     * @param result the result Set to potentially convert
     * @param <T> the set's type
     * @return result set as suitable collection type
     */
    public static <T> Object toSuitableCollectionType(Class<?> rawType, Set<T> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns all methods of a class if not annotated with {@link NoMethodScan}. Otherwise returns an empty array.
     *
     * @param clazz the class to process
     * @return the class's methods or empty array if methods should not be scanned
     */
    public static Method[] safeGetDeclaredMethods(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns all fields of a class if not annotated with {@link NoFieldScan}. Otherwise returns an empty array.
     *
     * @param clazz the class to process
     * @return the class's fields or empty array if fields should not be scanned
     */
    public static Field[] safeGetDeclaredFields(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
