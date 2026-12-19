package com.huawei.hms.push;

/* JADX INFO: loaded from: classes4.dex */
public final enum n extends Enum<n> {
    public static final n a = null;
    public static final n b = null;
    public static final n c = null;
    public static final n d = null;
    public static final /* synthetic */ n[] e = null;

    static {
        n r0 = new n("STYLE_DEFAULT", 0);
        a = r0;
        n r1 = new n("STYLE_BIGTEXT", 1);
        b = r1;
        n r3 = new n("STYLE_BIGPICTURE", 2);
        c = r3;
        n r5 = new n("STYLE_INBOX", 3);
        d = r5;
        e = new n[]{r0, r1, r3, r5};
    }

    public n(String r1, int r2) {
        super(r1, r2);
    }

    public static n valueOf(String r1) {
        return (n) Enum.valueOf(n.class, r1);
    }

    public static n[] values() {
        return (n[]) e.clone();
    }
}
