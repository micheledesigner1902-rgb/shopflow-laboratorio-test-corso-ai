package support;

import java.time.Instant;
import java.util.concurrent.locks.LockSupport;
import java.util.function.Supplier;

public final class WaitUtils {

  private WaitUtils() {
  }

  public static void waitUntil(String description, Supplier<Boolean> condition) {
    Instant deadline = Instant.now().plusSeconds(5);
    while (Instant.now().isBefore(deadline)) {
      if (condition.get()) {
        return;
      }
      LockSupport.parkNanos(100_000_000L);
    }
    throw new AssertionError("Timeout in attesa di condizione: " + description);
  }
}
