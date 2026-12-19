package com.xiaomi.mipush.sdk;

/* JADX INFO: loaded from: classes4.dex */
public final enum c extends Enum<c> {
    public static final c a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final /* synthetic */ c[] f59a = null;
    public static final c b = null;
    public static final c c = null;
    public static final c d = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f60a;

    static {
        c r0 = new c("ASSEMBLE_PUSH_HUAWEI", 0, 1);
        a = r0;
        c r1 = new c("ASSEMBLE_PUSH_FCM", 1, 2);
        b = r1;
        c r4 = new c("ASSEMBLE_PUSH_COS", 2, 3);
        c = r4;
        c r6 = new c("ASSEMBLE_PUSH_FTOS", 3, 4);
        d = r6;
        f59a = new c[]{r0, r1, r4, r6};
    }

    private c(String r1, int r2, int r3) {
        super(r1, r2);
        this.f60a = r3;
    }

    public static c valueOf(String r1) {
        return (c) Enum.valueOf(c.class, r1);
    }

    public static c[] values() {
        return (c[]) f59a.clone();
    }
}
