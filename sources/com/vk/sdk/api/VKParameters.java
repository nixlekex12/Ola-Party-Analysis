package com.vk.sdk.api;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class VKParameters extends LinkedHashMap<String, Object> {
    private static final long serialVersionUID = -7183150344504033644L;

    public VKParameters() {
    }

    public VKParameters(Map<String, Object> r1) {
        super(r1);
    }

    public static VKParameters from(Object... r0) {
        return com.vk.sdk.util.c.i(r0);
    }
}
