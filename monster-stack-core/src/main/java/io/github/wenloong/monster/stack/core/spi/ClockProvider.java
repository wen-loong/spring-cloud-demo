package io.github.wenloong.monster.stack.core.spi;

import java.time.Instant;

public interface ClockProvider {

    Instant now();
}
