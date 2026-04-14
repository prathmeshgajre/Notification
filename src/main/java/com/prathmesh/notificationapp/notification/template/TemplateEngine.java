package com.prathmesh.notificationapp.notification.template;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class TemplateEngine {

    private static final Pattern PLACEHOLDER_PATTERN =
            Pattern.compile("\\{\\{(\\w+)\\}\\}");

    public String process(String templateBody, Map<String, String> params) {

        if (templateBody == null || templateBody.isBlank()) {
            throw new IllegalArgumentException("Template body cannot be empty");
        }

        if (params == null || params.isEmpty()) {
            return templateBody;
        }

        StringBuffer result = new StringBuffer();
        Matcher matcher = PLACEHOLDER_PATTERN.matcher(templateBody);

        while (matcher.find()) {
            String key   = matcher.group(1);
            String value = params.get(key);

            if (value == null) {
                throw new IllegalStateException(
                        "Missing value for placeholder: {{" + key + "}}. "
                                + "Provided keys: " + params.keySet());
            }
            matcher.appendReplacement(result, Matcher.quoteReplacement(value));
        }

        matcher.appendTail(result);
        return result.toString();
    }

}