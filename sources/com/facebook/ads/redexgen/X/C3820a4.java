package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3820a4<T> implements InterfaceC30062z<T> {
    public static byte[] A02;
    public static String[] A03;
    public int A00;
    public final Object[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        String[] r2 = A03;
        String r1 = r2[4];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L9;
        A03[5] = "P1E265Ge3cQ";
        r7[r8] = (byte) ((r3 ^ r6) ^ 106);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A02 = new byte[]{44, 1, 31, 8, 12, 9, 20, 77, 4, 3, 77, 25, 5, 8, 77, 29, 2, 2, 1, 76, 76, 112, 125, 56, 117, 121, 96, 56, 104, 119, 119, 116, 56, 107, 113, 98, 125, 56, 117, 109, 107, 108, 56, 122, 125, 56, 38, 56, 40};
    }

    static {
        A03 = new String[]{"pRcBA4OWefysSNzvRxIkpBVTVwfc3AVE", "RPn4qv0f1UarsEXGS1XogTnrbpEJEmnV", "xmsaI0t9E", "ZcBN", "DIlRoYRb", "oKMZSswBXiC", "UEhtJ1eDnORTZ2wzgc9obnj9WqOhgFHK", "4xQT2X5Ea9Pr"};
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.a4 != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    public C3820a4(int r4) {
        if (r4 <= 0) goto L7;
        this.A01 = new Object[r4];
        return;
    L7:
        throw new IllegalArgumentException(A00(20, 29, 114));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.a4 != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    private boolean A02(T r6) {
        int r4 = 0;
    L3:
        int i = this.A00;
        if (r4 >= i) goto L14;
        Object r3 = this.A01[r4];
        String[] r2 = A03;
        String r1 = r2[2];
        String r0 = r2[3];
        int r5 = r1.length();
        int i2 = r0.length();
        if (r5 == i2) goto L13;
        String[] r7 = A03;
        r7[4] = "IsiBXNP8";
        r7[7] = "yZIlFrLQCuaZ";
        if (r3 == r6) goto L9;
        r4 = r4 + 1;
        goto L3
    L9:
        return true;
    L13:
        throw new RuntimeException();
    L14:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.a4 != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC30062z
    public T A2b() {
        int r4 = this.A00;
        if (r4 <= 0) goto L6;
        int r2 = r4 - 1;
        Object[] r0 = this.A01;
        T r1 = (T) r0[r2];
        r0[r2] = null;
        this.A00 = r4 - 1;
        return r1;
    L6:
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.a4 != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC30062z
    public boolean AEY(T instance) {
        if (A02(instance) == true) goto L11;
        int r2 = this.A00;
        Object[] r1 = this.A01;
        if (r2 >= r1.length) goto L8;
        r1[r2] = instance;
        this.A00 = r2 + 1;
        return true;
    L8:
        return false;
    L11:
        throw new IllegalStateException(A00(0, 20, 7));
    }
}
