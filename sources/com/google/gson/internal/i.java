package com.google.gson.internal;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.n;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    private static final class a extends Writer {
        private final Appendable a;
        private final C0385a b;

        /* JADX INFO: renamed from: com.google.gson.internal.i$a$a, reason: collision with other inner class name */
        static class C0385a implements CharSequence {
            char[] a;

            C0385a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int r2) {
                return this.a[r2];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int r3, int r4) {
                return new String(this.a, r3, r4 - r3);
            }
        }

        a(Appendable r2) {
            this.b = new C0385a();
            this.a = r2;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int r2) throws IOException {
            this.a.append((char) r2);
        }

        @Override // java.io.Writer
        public void write(char[] r2, int r3, int r4) throws IOException {
            C0385a r0 = this.b;
            r0.a = r2;
            this.a.append(r0, r3, r4 + r3);
        }
    }

    public static k a(com.google.gson.stream.a r2) throws JsonParseException {
        r2.R();     // Catch: NumberFormatException -> L8 IOException -> L11 MalformedJsonException -> L14 EOFException -> L17
        boolean r0 = false;
        return n.X.read(r2);
    L6:
        e = e;
    L19:
        if (r0 == false) goto L23;
        return l.a;
    L23:
        throw new JsonSyntaxException(e);
    L17:
        e = e;
        r0 = true;
    L14:
        e = move-exception;
        throw new JsonSyntaxException(e);
    L11:
        e = move-exception;
        throw new JsonIOException(e);
    L8:
        e = move-exception;
        throw new JsonSyntaxException(e);
    }

    public static void b(k r1, com.google.gson.stream.b r2) throws IOException {
        n.X.write(r2, r1);
    }

    public static Writer c(Appendable r1) {
        if ((r1 instanceof Writer) == false) goto L6;
        return (Writer) r1;
    L6:
        return new a(r1);
    }
}
