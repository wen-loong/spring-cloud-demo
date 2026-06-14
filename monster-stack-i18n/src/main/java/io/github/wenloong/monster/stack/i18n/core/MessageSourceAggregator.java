package io.github.wenloong.monster.stack.i18n.core;

import org.springframework.context.support.ResourceBundleMessageSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MessageSourceAggregator extends ResourceBundleMessageSource {

    public MessageSourceAggregator(List<MessageSourceContributor> contributors) {

        List<String> names = new ArrayList<>();

        for (MessageSourceContributor c : contributors) {
            if (c == null) continue;
            String[] arr = c.basenames();
            if (arr != null) {
                names.addAll(Arrays.asList(arr));
            }
        }

        // 默认 fallback
        names.add("i18n/messages");

        setBasenames(names.toArray(new String[0]));
        setDefaultEncoding("UTF-8");
        setFallbackToSystemLocale(false);
        setCacheSeconds(30);
    }
}
