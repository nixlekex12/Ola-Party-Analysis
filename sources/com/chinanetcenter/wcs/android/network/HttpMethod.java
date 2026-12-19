package com.chinanetcenter.wcs.android.network;

/* JADX INFO: loaded from: classes2.dex */
public final enum HttpMethod extends Enum<HttpMethod> {
    private static final /* synthetic */ HttpMethod[] $VALUES = null;
    public static final HttpMethod DELETE = null;
    public static final HttpMethod GET = null;
    public static final HttpMethod HEAD = null;
    public static final HttpMethod OPTIONS = null;
    public static final HttpMethod POST = null;
    public static final HttpMethod PUT = null;

    static {
        HttpMethod r0 = new HttpMethod("DELETE", 0);
        DELETE = r0;
        HttpMethod r1 = new HttpMethod("GET", 1);
        GET = r1;
        HttpMethod r3 = new HttpMethod("HEAD", 2);
        HEAD = r3;
        HttpMethod r5 = new HttpMethod("POST", 3);
        POST = r5;
        HttpMethod r7 = new HttpMethod("PUT", 4);
        PUT = r7;
        HttpMethod r9 = new HttpMethod("OPTIONS", 5);
        OPTIONS = r9;
        $VALUES = new HttpMethod[]{r0, r1, r3, r5, r7, r9};
    }

    private HttpMethod(String r1, int r2) {
        super(r1, r2);
    }

    public static HttpMethod valueOf(String r1) {
        return (HttpMethod) Enum.valueOf(HttpMethod.class, r1);
    }

    public static HttpMethod[] values() {
        return (HttpMethod[]) $VALUES.clone();
    }
}
