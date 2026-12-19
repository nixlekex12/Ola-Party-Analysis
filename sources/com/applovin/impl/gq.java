package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final enum gq extends Enum {
    public static final gq b = null;
    public static final gq c = null;
    public static final gq d = null;
    public static final gq f = null;
    public static final gq g = null;
    public static final gq h = null;
    public static final gq i = null;
    public static final gq j = null;
    public static final gq k = null;
    public static final gq l = null;
    public static final gq m = null;
    public static final gq n = null;
    public static final gq o = null;
    public static final gq p = null;
    public static final gq q = null;
    public static final gq r = null;
    private static final /* synthetic */ gq[] s = null;
    private final int a;

    static {
        b = new gq("UNSPECIFIED", 0, -1);
        c = new gq("RESOURCE_REJECTED", 1, 1);
        d = new gq("API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED", 2, 2);
        f = new gq("FAILED_TO_LOAD_RESOURCE", 3, 3);
        g = new gq("XML_PARSING", 4, 100);
        h = new gq("GENERAL_WRAPPER_ERROR", 5, 300);
        i = new gq("TIMED_OUT", 6, 301);
        j = new gq("WRAPPER_LIMIT_REACHED", 7, 302);
        k = new gq("NO_WRAPPER_RESPONSE", 8, 303);
        l = new gq("GENERAL_LINEAR_ERROR", 9, 400);
        m = new gq("NO_MEDIA_FILE_PROVIDED", 10, 401);
        n = new gq("MEDIA_FILE_TIMEOUT", 11, 402);
        o = new gq("MEDIA_FILE_ERROR", 12, 405);
        p = new gq("GENERAL_COMPANION_AD_ERROR", 13, 600);
        q = new gq("UNABLE_TO_FETCH_COMPANION_AD_RESOURCE", 14, 603);
        r = new gq("CAN_NOT_FIND_COMPANION_AD_RESOURCE", 15, 604);
        s = a();
    }

    private gq(String r1, int r2, int r3) {
        super(r1, r2);
        this.a = r3;
    }

    private static /* synthetic */ gq[] a() {
        return new gq[]{b, c, d, f, g, h, i, j, k, l, m, n, o, p, q, r};
    }

    public static gq valueOf(String r1) {
        return (gq) Enum.valueOf(gq.class, r1);
    }

    public static gq[] values() {
        return (gq[]) s.clone();
    }

    public int b() {
        return this.a;
    }
}
