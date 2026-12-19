package com.xiaomi.mipush.sdk;

import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: loaded from: classes4.dex */
public final enum y extends Enum<y> {
    public static final y a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final /* synthetic */ y[] f74a = null;
    public static final y b = null;
    public static final y c = null;
    public static final y d = null;
    public static final y e = null;
    public static final y f = null;

    static {
        y r0 = new y("HUAWEI", 0);
        a = r0;
        y r1 = new y("MEIZU", 1);
        b = r1;
        y r3 = new y(FirebaseMessaging.INSTANCE_ID_SCOPE, 2);
        c = r3;
        y r5 = new y("OPPO", 3);
        d = r5;
        y r7 = new y("VIVO", 4);
        e = r7;
        y r9 = new y("OTHER", 5);
        f = r9;
        f74a = new y[]{r0, r1, r3, r5, r7, r9};
    }

    private y(String r1, int r2) {
        super(r1, r2);
    }

    public static y valueOf(String r1) {
        return (y) Enum.valueOf(y.class, r1);
    }

    public static y[] values() {
        return (y[]) f74a.clone();
    }
}
