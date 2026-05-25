package ch.jalu.injector.testing.extension;

import ch.jalu.injector.Injector;
import ch.jalu.injector.InjectorBuilder;
import ch.jalu.injector.handlers.Handler;
import ch.jalu.injector.handlers.postconstruct.PostConstructMethodInvoker;
import ch.jalu.injector.testing.InjectDelayed;
import ch.jalu.injector.utils.ReflectionUtils;
import java.lang.reflect.Field;
import java.util.List;

/**
 * Statement for initializing {@link ch.jalu.injector.testing.InjectDelayed} fields. These fields are
 * constructed after {@link ch.jalu.injector.testing.BeforeInjecting} and before JUnit's &#064;Before.
 */
public class RunDelayedInjects {

    private Object target;

    public RunDelayedInjects(Object target) {
        this.target = target;
    }

    public void evaluate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Override this method to provide your own injector in the test runner, e.g. if your application uses
     * custom instantiation methods or annotation behavior.
     *
     * @return the injector used to set {@link ch.jalu.injector.testing.InjectDelayed} fields
     */
    protected Injector getInjector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
