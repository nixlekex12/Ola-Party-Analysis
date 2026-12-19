package com.applovin.impl;

import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class fi {

    private static class a {
        private final UUID a;
        private final int b;
        private final byte[] c;

        public a(UUID r1, int r2, byte[] r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        static /* synthetic */ UUID a(a r0) {
            return r0.a;
        }

        static /* synthetic */ int b(a r0) {
            return r0.b;
        }

        static /* synthetic */ byte[] c(a r0) {
            return r0.c;
        }
    }

    public static boolean a(byte[] r0) {
        if (b(r0) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public static byte[] a(UUID r1, byte[] r2) {
        return a(r1, null, r2);
    }

    public static byte[] a(UUID r5, UUID[] r6, byte[] r7) {
        int r0 = 0;
        if (r7 == null) goto L5;
        int r1 = r7.length;
    L6:
        int r2 = r1 + 32;
        if (r6 == null) goto L9;
        r2 = r2 + ((r6.length * 16) + 4);
    L9:
        ByteBuffer r3 = ByteBuffer.allocate(r2);
        r3.putInt(r2);
        r3.putInt(1886614376);
        if (r6 == null) goto L12;
        int r4 = 16777216;
    L13:
        r3.putInt(r4);
        r3.putLong(r5.getMostSignificantBits());
        r3.putLong(r5.getLeastSignificantBits());
        if (r6 == null) goto L18;
        r3.putInt(r6.length);
        int r8 = r6.length;
    L16:
        if (r0 >= r8) goto L18;
        UUID r9 = r6[r0];
        r3.putLong(r9.getMostSignificantBits());
        r3.putLong(r9.getLeastSignificantBits());
        r0 = r0 + 1;
    L18:
        if (r7 == null) goto L23;
        if (r7.length == 0) goto L23;
        r3.putInt(r7.length);
        r3.put(r7);
    L23:
        return r3.array();
    L12:
        r4 = 0;
        goto L13
    L5:
        r1 = 0;
        goto L6
    }

    public static byte[] a(byte[] r3, UUID r4) {
        a r5 = b(r3);
        if (r5 != null) goto L6;
        return null;
    L6:
        if (r4.equals(a.a(r5)) == true) goto L10;
        kc.d("PsshAtomUtil", "UUID mismatch. Expected: " + r4 + ", got: " + a.a(r5) + ".");
        return null;
    L10:
        return a.c(r5);
    }

    private static a b(byte[] r9) {
        yg r0 = new yg(r9);
        if (r0.e() >= 32) goto L5;
        return null;
    L5:
        r0.f(0);
        if (r0.j() == (r0.a() + 4)) goto L9;
        return null;
    L9:
        if (r0.j() == 1886614376) goto L11;
        return null;
    L11:
        int r2 = i1.c(r0.j());
        if (r2 <= 1) goto L15;
        kc.d("PsshAtomUtil", "Unsupported pssh version: " + r2);
        return null;
    L15:
        UUID r4 = new UUID(r0.s(), r0.s());
        if (r2 != 1) goto L18;
        r0.g(r0.A() * 16);
    L18:
        int r3 = r0.A();
        if (r3 == r0.a()) goto L21;
        return null;
    L21:
        byte[] r1 = new byte[r3];
        r0.a(r1, 0, r3);
        return new a(r4, r2, r1);
    }

    public static UUID c(byte[] r0) {
        a r1 = b(r0);
        if (r1 != null) goto L7;
        return null;
    L7:
        return a.a(r1);
    }

    public static int d(byte[] r0) {
        a r1 = b(r0);
        if (r1 != null) goto L7;
        return -1;
    L7:
        return a.b(r1);
    }
}
