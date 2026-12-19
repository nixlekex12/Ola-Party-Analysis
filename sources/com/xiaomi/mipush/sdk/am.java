package com.xiaomi.mipush.sdk;

/* JADX INFO: loaded from: classes4.dex */
public final enum am extends Enum<am> {
    public static final am a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final /* synthetic */ am[] f58a = null;
    public static final am b = null;
    public static final am c = null;
    public static final am d = null;
    public static final am e = null;
    public static final am f = null;

    static {
        am r0 = new am("DISABLE_PUSH", 0);
        a = r0;
        am r1 = new am("ENABLE_PUSH", 1);
        b = r1;
        am r3 = new am("UPLOAD_HUAWEI_TOKEN", 2);
        c = r3;
        am r5 = new am("UPLOAD_FCM_TOKEN", 3);
        d = r5;
        am r7 = new am("UPLOAD_COS_TOKEN", 4);
        e = r7;
        am r9 = new am("UPLOAD_FTOS_TOKEN", 5);
        f = r9;
        f58a = new am[]{r0, r1, r3, r5, r7, r9};
    }

    private am(String r1, int r2) {
        super(r1, r2);
    }

    public static am valueOf(String r1) {
        return (am) Enum.valueOf(am.class, r1);
    }

    public static am[] values() {
        return (am[]) f58a.clone();
    }
}
