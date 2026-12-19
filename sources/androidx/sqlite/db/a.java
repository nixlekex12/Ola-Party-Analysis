package androidx.sqlite.db;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements m {
    private final String a;

    @Nullable
    private final Object[] b;

    public a(String r2) {
        this(r2, null);
    }

    public a(String r1, @Nullable Object[] r2) {
        this.a = r1;
        this.b = r2;
    }

    private static void c(l r2, int r3, Object r4) {
        if (r4 != null) goto L5;
        r2.t(r3);
        return;
    L5:
        if ((r4 instanceof byte[]) == false) goto L8;
        r2.q(r3, (byte[]) r4);
        return;
    L8:
        if ((r4 instanceof Float) == false) goto L12;
        double r0 = ((Float) r4).floatValue();
    L10:
        r2.x(r3, r0);
        return;
    L12:
        if ((r4 instanceof Double) == false) goto L15;
        r0 = ((Double) r4).doubleValue();
        goto L10
    L15:
        if ((r4 instanceof Long) == false) goto L19;
        long r1 = ((Long) r4).longValue();
    L17:
        r2.o(r3, r1);
        return;
    L19:
        if ((r4 instanceof Integer) == false) goto L23;
        int r5 = ((Integer) r4).intValue();
    L21:
        r1 = r5;
        goto L17
    L23:
        if ((r4 instanceof Short) == false) goto L26;
        r5 = ((Short) r4).shortValue();
        goto L21
    L26:
        if ((r4 instanceof Byte) == false) goto L29;
        r5 = ((Byte) r4).byteValue();
        goto L21
    L29:
        if ((r4 instanceof String) == false) goto L32;
        r2.l(r3, (String) r4);
        return;
    L32:
        if ((r4 instanceof Boolean) == false) goto L39;
        if (((Boolean) r4).booleanValue() == false) goto L36;
        r1 = 1;
        goto L17
    L36:
        r1 = 0;
        goto L17
    L39:
        throw new IllegalArgumentException("Cannot bind " + r4 + " at index " + r3 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }

    public static void d(l r3, Object[] r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r0 = r4.length;
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L7;
        Object r2 = r4[r1];
        r1 = r1 + 1;
        c(r3, r1, r2);
        goto L5
    }

    @Override // androidx.sqlite.db.m
    public String a() {
        return this.a;
    }

    @Override // androidx.sqlite.db.m
    public void b(l r2) {
        d(r2, this.b);
    }
}
