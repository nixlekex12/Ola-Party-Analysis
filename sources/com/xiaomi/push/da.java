package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public final enum da extends Enum<da> {
    public static final da a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final /* synthetic */ da[] f284a = null;
    public static final da b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f285a;

    static {
        da r0 = new da("START", 0, 0);
        a = r0;
        da r1 = new da("BIND", 1, 1);
        b = r1;
        f284a = new da[]{r0, r1};
    }

    private da(String r1, int r2, int r3) {
        super(r1, r2);
        this.f285a = r3;
    }

    public static da valueOf(String r1) {
        return (da) Enum.valueOf(da.class, r1);
    }

    public static da[] values() {
        return (da[]) f284a.clone();
    }

    public int a() {
        return this.f285a;
    }
}
