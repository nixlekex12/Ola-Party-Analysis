package com.hiyo.grace;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final enum RequestMethod extends Enum<RequestMethod> {
    private static final /* synthetic */ RequestMethod[] $VALUES = null;
    public static final RequestMethod DELETE = null;
    public static final RequestMethod GET = null;
    public static final RequestMethod HEAD = null;
    public static final RequestMethod OPTIONS = null;
    public static final RequestMethod PATCH = null;
    public static final RequestMethod POST = null;
    public static final RequestMethod PUT = null;

    @NotNull
    private final String value;

    private static final /* synthetic */ RequestMethod[] $values() {
        return new RequestMethod[]{GET, POST, DELETE, PUT, HEAD, PATCH, OPTIONS};
    }

    static {
        GET = new RequestMethod("GET", 0, "GET");
        POST = new RequestMethod("POST", 1, "POST");
        DELETE = new RequestMethod("DELETE", 2, "DELETE");
        PUT = new RequestMethod("PUT", 3, "PUT");
        HEAD = new RequestMethod("HEAD", 4, "HEAD");
        PATCH = new RequestMethod("PATCH", 5, "PATCH");
        OPTIONS = new RequestMethod("OPTIONS", 6, "OPTIONS");
        $VALUES = $values();
    }

    private RequestMethod(String r1, int r2, String r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RequestMethod valueOf(String r1) {
        return (RequestMethod) Enum.valueOf(RequestMethod.class, r1);
    }

    public static RequestMethod[] values() {
        return (RequestMethod[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
