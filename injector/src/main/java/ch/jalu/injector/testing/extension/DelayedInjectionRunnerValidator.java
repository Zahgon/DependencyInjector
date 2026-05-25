package ch.jalu.injector.testing.extension;

import org.mockito.InjectMocks;
import org.mockito.Mockito;
import static ch.jalu.injector.testing.extension.ExtensionUtils.getAnnotatedFields;

/**
 * Validates that {@link ch.jalu.injector.testing.DelayedInjectionRunner} is used as intended.
 */
public class DelayedInjectionRunnerValidator {

    private final Class<?> testClass;

    public DelayedInjectionRunnerValidator(Class<?> testClass) {
        this.testClass = testClass;
    }

    public void testFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
