package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r<T> {

    class a extends r<T> {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // com.google.gson.r
        public T read(com.google.gson.stream.a r3) throws IOException {
            if (r3.R() != JsonToken.NULL) goto L7;
            r3.C();
            return null;
        L7:
            return (T) this.a.read(r3);
        }

        @Override // com.google.gson.r
        public void write(com.google.gson.stream.b r2, T r3) throws IOException {
            if (r3 != null) goto L4;
            r2.p();
            return;
        L4:
            this.a.write(r2, r3);
        }
    }

    public r() {
    }

    public final T fromJson(Reader r2) throws IOException {
        return read(new com.google.gson.stream.a(r2));
    }

    public final T fromJson(String r2) throws IOException {
        return fromJson(new StringReader(r2));
    }

    public final T fromJsonTree(k r2) {
        return read(new com.google.gson.internal.bind.e(r2));
    L4:
        e = move-exception;
        throw new JsonIOException(e);
    }

    public final r<T> nullSafe() {
        return new a(this);
    }

    public abstract T read(com.google.gson.stream.a r1) throws IOException;

    public final String toJson(T r2) {
        StringWriter r0 = new StringWriter();
        toJson(r0, r2);     // Catch: IOException -> L6
        return r0.toString();
    L6:
        e = move-exception;
        throw new AssertionError(e);
    }

    public final void toJson(Writer r2, T r3) throws IOException {
        write(new com.google.gson.stream.b(r2), r3);
    }

    public final k toJsonTree(T r2) {
        com.google.gson.internal.bind.f r0 = new com.google.gson.internal.bind.f();     // Catch: IOException -> L4
        write(r0, r2);     // Catch: IOException -> L4
        return r0.d0();
    L4:
        e = move-exception;
        throw new JsonIOException(e);
    }

    public abstract void write(com.google.gson.stream.b r1, T r2) throws IOException;
}
