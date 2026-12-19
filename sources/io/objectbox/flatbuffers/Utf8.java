package io.objectbox.flatbuffers;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Utf8 {
    private static Utf8 a;

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int r3, int r4) {
            super("Unpaired surrogate at index " + r3 + " of " + r4);
        }
    }

    static class a {
        static void a(byte r2, byte r3, byte r4, byte r5, char[] r6, int r7) throws IllegalArgumentException {
            if (f(r3) == true) goto L13;
            if ((((r2 << 28) + (r3 + 112)) >> 30) != 0) goto L13;
            if (f(r4) == true) goto L13;
            if (f(r5) == true) goto L13;
            int r8 = ((((r2 & 7) << 18) | (k(r3) << 12)) | (k(r4) << 6)) | k(r5);
            r6[r7] = e(r8);
            r6[r7 + 1] = j(r8);
            return;
        L13:
            throw new IllegalArgumentException("Invalid UTF-8");
        }

        static void b(byte r0, char[] r1, int r2) {
            r1[r2] = (char) r0;
        }

        static void c(byte r2, byte r3, byte r4, char[] r5, int r6) throws IllegalArgumentException {
            if (f(r3) == true) goto L15;
            if (r2 != (-32)) goto L8;
            if (r3 < (-96)) goto L15;
        L8:
            if (r2 != (-19)) goto L11;
            if (r3 >= (-96)) goto L15;
        L11:
            if (f(r4) == true) goto L15;
            r5[r6] = (char) ((((r2 & 15) << 12) | (k(r3) << 6)) | k(r4));
            return;
        L15:
            throw new IllegalArgumentException("Invalid UTF-8");
        }

        static void d(byte r1, byte r2, char[] r3, int r4) throws IllegalArgumentException {
            if (r1 < (-62)) goto L11;
            if (f(r2) == true) goto L9;
            r3[r4] = (char) (((r1 & 31) << 6) | k(r2));
            return;
        L9:
            throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
        L11:
            throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
        }

        private static char e(int r1) {
            return (char) ((r1 >>> 10) + okio.Utf8.HIGH_SURROGATE_HEADER);
        }

        private static boolean f(byte r1) {
            if (r1 <= (-65)) goto L5;
            return true;
        L5:
            return false;
        }

        static boolean g(byte r0) {
            if (r0 < 0) goto L4;
            return true;
        L4:
            return false;
        }

        static boolean h(byte r1) {
            if (r1 >= (-16)) goto L5;
            return true;
        L5:
            return false;
        }

        static boolean i(byte r1) {
            if (r1 >= (-32)) goto L5;
            return true;
        L5:
            return false;
        }

        private static char j(int r1) {
            return (char) ((r1 & 1023) + okio.Utf8.LOG_SURROGATE_HEADER);
        }

        private static int k(byte r0) {
            return r0 & okio.Utf8.REPLACEMENT_BYTE;
        }
    }

    static {
    }

    public Utf8() {
    }

    public static Utf8 c() {
        if (a != null) goto L6;
        a = new Utf8Safe();
    L6:
        return a;
    }

    public abstract void a(CharSequence r1, ByteBuffer r2);

    public abstract int b(CharSequence r1);
}
