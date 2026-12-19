package com.facebook.soloader;

import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class MinElf {

    private static class ElfError extends RuntimeException {
        ElfError(String r1) {
            super(r1);
        }
    }

    public static final enum ISA extends Enum<ISA> {
        private static final /* synthetic */ ISA[] $VALUES = null;
        public static final ISA AARCH64 = null;
        public static final ISA ARM = null;
        public static final ISA NOT_SO = null;
        public static final ISA OTHERS = null;
        public static final ISA X86 = null;
        public static final ISA X86_64 = null;
        private final String value;

        static {
            ISA r0 = new ISA("NOT_SO", 0, "not_so");
            NOT_SO = r0;
            ISA r1 = new ISA("X86", 1, "x86");
            X86 = r1;
            ISA r3 = new ISA("ARM", 2, "armeabi-v7a");
            ARM = r3;
            ISA r5 = new ISA("X86_64", 3, "x86_64");
            X86_64 = r5;
            ISA r7 = new ISA("AARCH64", 4, "arm64-v8a");
            AARCH64 = r7;
            ISA r9 = new ISA("OTHERS", 5, "others");
            OTHERS = r9;
            $VALUES = new ISA[]{r0, r1, r3, r5, r7, r9};
        }

        private ISA(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static ISA valueOf(String r1) {
            return (ISA) Enum.valueOf(ISA.class, r1);
        }

        public static ISA[] values() {
            return (ISA[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    public static String[] a(f r1) throws IOException {
        if ((r1 instanceof g) == false) goto L7;
        return c((g) r1);
    L7:
        return b(r1);
    }

    private static String[] b(f r35) throws IOException {
        ByteBuffer r1 = ByteBuffer.allocate(8);
        r1.order(ByteOrder.LITTLE_ENDIAN);
        long r4 = g(r35, r1, 0);
        if (r4 != 1179403647) goto L128;
        boolean r8 = true;
        if (h(r35, r1, 4) == 1) goto L9;
        r8 = false;
    L9:
        if (h(r35, r1, 5) != 2) goto L12;
        r1.order(ByteOrder.BIG_ENDIAN);
    L12:
        if (r8 == false) goto L14;
        long r15 = g(r35, r1, 28);
    L16:
        if (r8 == false) goto L18;
        long r5 = f(r35, r1, 44);
    L19:
        if (r8 == false) goto L21;
        long r2 = 42;
    L22:
        int r3 = f(r35, r1, r2);
        if (r5 != 65535) goto L31;
        if (r8 == false) goto L26;
        long r6 = g(r35, r1, 32);
    L27:
        if (r8 == false) goto L29;
        long r7 = r6 + 28;
    L30:
        r5 = g(r35, r1, r7);
        goto L31
    L29:
        r7 = r6 + 44;
        goto L30
    L26:
        r6 = d(r35, r1, 40);
    L31:
        long r13 = r15;
        long r11 = 0;
    L33:
        if (r11 >= r5) goto L40;
        if (g(r35, r1, r13 + 0) == 2) goto L36;
        r13 = r13 + ((long) r3);
        r11 = r11 + 1;
        goto L33
    L36:
        if (r8 == false) goto L38;
        long r9 = g(r35, r1, r13 + 4);
    L41:
        long r21 = 0;
        if (r9 == 0) goto L126;
        long r14 = r9;
        long r12 = 0;
        int r10 = 0;
    L44:
        boolean r29 = r8;
        if (r8 == false) goto L47;
        long r16 = g(r35, r1, r14 + r21);
    L49:
        if (r16 != 1) goto L55;
        long r31 = r9;
        if (r10 == Integer.MAX_VALUE) goto L54;
        r10 = r10 + 1;
    L61:
        long r17 = 16;
        if (r29 == false) goto L64;
        long r33 = 8;
    L65:
        r14 = r14 + r33;
        r21 = 0;
        if (r16 == 0) goto L68;
        r8 = r29;
        r9 = r31;
        goto L44
    L68:
        if (r12 == 0) goto L123;
        int r18 = 0;
    L71:
        if (r18 >= r5) goto L90;
        if (g(r35, r1, r15 + r21) != 1) goto L88;
        if (r29 == false) goto L76;
        long r19 = g(r35, r1, r15 + 8);
    L77:
        if (r29 == false) goto L79;
        long r20 = g(r35, r1, r15 + 20);
    L81:
        if (r19 > r12) goto L89;
        if (r12 >= (r20 + r19)) goto L89;
        if (r29 == false) goto L86;
        long r22 = g(r35, r1, r15 + 4);
    L87:
        long r23 = r22 + (r12 - r19);
    L91:
        long r24 = 0;
        if (r23 == 0) goto L121;
        String[] r25 = new String[r10];
        int r26 = 0;
    L94:
        long r110 = r31 + r24;
        if (r29 == false) goto L97;
        long r111 = g(r35, r1, r110);
    L99:
        if (r111 != 1) goto L110;
        if (r29 == false) goto L103;
        long r27 = g(r35, r1, r31 + 4);
    L104:
        r25[r26] = e(r35, r1, r27 + r23);
        if (r26 == Integer.MAX_VALUE) goto L108;
        r26 = r26 + 1;
        goto L110
    L108:
        throw new ElfError("malformed DT_NEEDED section");
    L103:
        r27 = d(r35, r1, r31 + 8);
    L110:
        if (r29 == false) goto L112;
        long r112 = 8;
    L113:
        r31 = r31 + r112;
        if (r111 == 0) goto L115;
        r24 = 0;
        goto L94
    L115:
        if (r26 != r10) goto L118;
        return r25;
    L118:
        throw new ElfError("malformed DT_NEEDED section");
    L112:
        r112 = 16;
        goto L113
    L97:
        r111 = d(r35, r1, r110);
        goto L99
    L121:
        throw new ElfError("did not find file offset of DT_STRTAB table");
    L86:
        r22 = d(r35, r1, r15 + 8);
    L89:
        r15 = r15 + ((long) r3);
        r18 = r18 + 1;
        r5 = r5;
        r17 = 16;
        r21 = 0;
        goto L71
    L79:
        r20 = d(r35, r1, r15 + 40);
        goto L81
    L76:
        r19 = d(r35, r1, r15 + r17);
        goto L77
    L88:
        r5 = r5;
        goto L89
    L90:
        r23 = 0;
        goto L91
    L123:
        throw new ElfError("Dynamic section string-table not found");
    L64:
        r33 = 16;
        goto L65
    L54:
        throw new ElfError("malformed DT_NEEDED section");
    L55:
        r31 = r9;
        if (r16 != 5) goto L61;
        if (r29 == false) goto L59;
        long r28 = g(r35, r1, r14 + 4);
    L60:
        r12 = r28;
        goto L61
    L59:
        r28 = d(r35, r1, r14 + 8);
        goto L60
    L47:
        r16 = d(r35, r1, r14 + r21);
        goto L49
    L126:
        throw new ElfError("ELF file does not contain dynamic linking information");
    L38:
        r9 = d(r35, r1, r13 + 8);
        goto L41
    L40:
        r9 = 0;
        goto L41
    L21:
        r2 = 54;
        goto L22
    L18:
        r5 = f(r35, r1, 56);
        goto L19
    L14:
        r15 = d(r35, r1, 32);
        goto L16
    L128:
        throw new ElfError("file is not ELF: 0x" + Long.toHexString(r4));
    }

    private static String[] c(g r4) throws IOException {
        int r0 = 0;
    L10:
        return b(r4);
    L5:
        e = move-exception;
        r0 = r0 + 1;
        if (r0 > 4) goto L9;
        Thread.interrupted();
        Log.e("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e);
        r4.a();
        goto L10
    L9:
        throw e;
    }

    private static long d(f r1, ByteBuffer r2, long r3) throws IOException {
        i(r1, r2, 8, r3);
        return r2.getLong();
    }

    private static String e(f r3, ByteBuffer r4, long r5) throws IOException {
        StringBuilder r0 = new StringBuilder();
    L3:
        long r1 = 1 + r5;
        short r6 = h(r3, r4, r5);
        if (r6 == 0) goto L7;
        r0.append((char) r6);
        r5 = r1;
        goto L3
    L7:
        return r0.toString();
    }

    private static int f(f r1, ByteBuffer r2, long r3) throws IOException {
        i(r1, r2, 2, r3);
        return r2.getShort() & 65535;
    }

    private static long g(f r1, ByteBuffer r2, long r3) throws IOException {
        i(r1, r2, 4, r3);
        return ((long) r2.getInt()) & 4294967295L;
    }

    private static short h(f r1, ByteBuffer r2, long r3) throws IOException {
        i(r1, r2, 1, r3);
        return (short) (r2.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    private static void i(f r3, ByteBuffer r4, int r5, long r6) throws IOException {
        r4.position(0);
        r4.limit(r5);
    L4:
        if (r4.remaining() <= 0) goto L10;
        int r7 = r3.f(r4, r6);
        if (r7 == (-1)) goto L10;
        r6 = r6 + ((long) r7);
    L10:
        if (r4.remaining() > 0) goto L14;
        r4.position(0);
        return;
    L14:
        throw new ElfError("ELF file truncated");
    }
}
