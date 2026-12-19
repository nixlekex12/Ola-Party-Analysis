package com.bykv.vk.openvk.preload.a.b;

import com.bykv.vk.openvk.preload.a.b.a.n;
import com.bykv.vk.openvk.preload.a.m;
import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.r;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    static final class a extends Writer {
        private final Appendable a;
        private final C0189a b;

        /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.k$a$a, reason: collision with other inner class name */
        static class C0189a implements CharSequence {
            char[] a;

            C0189a() {
            }

            @Override // java.lang.CharSequence
            public final char charAt(int r2) {
                return this.a[r2];
            }

            @Override // java.lang.CharSequence
            public final int length() {
                return this.a.length;
            }

            @Override // java.lang.CharSequence
            public final CharSequence subSequence(int r3, int r4) {
                return new String(this.a, r3, r4 - r3);
            }
        }

        a(Appendable r2) {
            this.b = new C0189a();
            this.a = r2;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
        }

        @Override // java.io.Writer
        public final void write(int r2) throws IOException {
            this.a.append((char) r2);
        }

        @Override // java.io.Writer
        public final void write(char[] r2, int r3, int r4) throws IOException {
            C0189a r0 = this.b;
            r0.a = r2;
            this.a.append(r0, r3, r4 + r3);
        }
    }

    public static com.bykv.vk.openvk.preload.a.k a(com.bykv.vk.openvk.preload.a.d.a r2) throws o {
        r2.f();     // Catch: NumberFormatException -> L8 IOException -> L11 com.bykv.vk.openvk.preload.a.d.d -> L14 EOFException -> L17
        boolean r0 = false;
        return n.X.a(r2);
    L6:
        e = e;
    L19:
        if (r0 == false) goto L23;
        return m.a;
    L23:
        throw new r(e);
    L17:
        e = e;
        r0 = true;
    L14:
        e = move-exception;
        throw new r(e);
    L11:
        e = move-exception;
        throw new com.bykv.vk.openvk.preload.a.l(e);
    L8:
        e = move-exception;
        throw new r(e);
    }

    public static Writer a(Appendable r1) {
        if ((r1 instanceof Writer) == false) goto L7;
        return (Writer) r1;
    L7:
        return new a(r1);
    }

    public static void a(com.bykv.vk.openvk.preload.a.k r1, com.bykv.vk.openvk.preload.a.d.c r2) throws IOException {
        n.X.a(r2, r1);
    }
}
