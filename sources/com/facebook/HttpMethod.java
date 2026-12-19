package com.facebook;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum HttpMethod extends Enum<HttpMethod> {
    private static final /* synthetic */ HttpMethod[] $VALUES = null;
    public static final HttpMethod DELETE = null;
    public static final HttpMethod GET = null;
    public static final HttpMethod POST = null;

    private static final /* synthetic */ HttpMethod[] $values() {
        return new HttpMethod[]{GET, POST, DELETE};
    }

    static {
        GET = new HttpMethod("GET", 0);
        POST = new HttpMethod("POST", 1);
        DELETE = new HttpMethod("DELETE", 2);
        $VALUES = $values();
    }

    private HttpMethod(String r1, int r2) {
        super(r1, r2);
    }

    public static HttpMethod valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (HttpMethod) Enum.valueOf(HttpMethod.class, r1);
    }

    public static HttpMethod[] values() {
        HttpMethod[] r0 = $VALUES;
        return (HttpMethod[]) Arrays.copyOf(r0, r0.length);
    }
}
