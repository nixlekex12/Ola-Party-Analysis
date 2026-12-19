package com.google.gson;

import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: classes2.dex */
public final class n {
    @Deprecated
    public n() {
    }

    public static k b(com.google.gson.stream.a r6) throws JsonIOException, JsonSyntaxException {
        boolean r2 = r6.k();
        r6.c0(true);
        k r0 = com.google.gson.internal.i.a(r6);     // Catch: Throwable -> L6 OutOfMemoryError -> L8 StackOverflowError -> L11
        r6.c0(r2);
        return r0;
    L6:
        th = move-exception;
        r6.c0(r2);
        throw th;
    L8:
        e = move-exception;
        throw new JsonParseException("Failed parsing JSON source: " + r6 + " to Json", e);     // Catch: Throwable -> L6
    L11:
        e = move-exception;
        throw new JsonParseException("Failed parsing JSON source: " + r6 + " to Json", e);     // Catch: Throwable -> L6
    }

    public static k c(Reader r2) throws JsonIOException, JsonSyntaxException {
        com.google.gson.stream.a r0 = new com.google.gson.stream.a(r2);     // Catch: NumberFormatException -> L10 IOException -> L13 MalformedJsonException -> L16
        k r3 = b(r0);     // Catch: NumberFormatException -> L10 IOException -> L13 MalformedJsonException -> L16
        if (r3.i() == false) goto L5;
    L9:
        return r3;
    L5:
        if (r0.R() == JsonToken.END_DOCUMENT) goto L9;
        throw new JsonSyntaxException("Did not consume the entire document.");     // Catch: NumberFormatException -> L10 IOException -> L13 MalformedJsonException -> L16
    L16:
        e = move-exception;
        throw new JsonSyntaxException(e);
    L13:
        e = move-exception;
        throw new JsonIOException(e);
    L10:
        e = move-exception;
        throw new JsonSyntaxException(e);
    }

    public static k d(String r1) throws JsonSyntaxException {
        return c(new StringReader(r1));
    }

    @Deprecated
    public k a(String r1) throws JsonSyntaxException {
        return d(r1);
    }
}
