package io.github.wenloong.monster.stack.core.result;

import java.util.List;

public class PageResult<T> {

    private long page;

    private long size;

    private long total;

    private List<T> records;
}
