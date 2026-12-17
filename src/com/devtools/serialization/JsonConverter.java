
package com.devtools.serialization;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

public class JsonConverter {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static String toJson(Object obj) throws JacksonException {

        return mapper.writeValueAsString(obj);

    }

    public static <T> T fromJson(String json, Class<T> type) throws JacksonException {
        return mapper.readValue(json, type);
    }

}