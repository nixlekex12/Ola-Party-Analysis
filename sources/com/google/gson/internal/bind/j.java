package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends r<Date> {
    public static final s b = null;
    private final DateFormat a;

    class a implements s {
        a() {
        }

        @Override // com.google.gson.s
        public <T> r<T> create(com.google.gson.e r1, com.google.gson.reflect.a<T> r2) {
            if (r2.getRawType() == Date.class) goto L7;
            return null;
        L7:
            return new j();
        }
    }

    static {
        b = new a();
    }

    public j() {
        this.a = new SimpleDateFormat("MMM d, yyyy");
    }

    public synchronized Date a(com.google.gson.stream.a r3) throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (r3.R() != JsonToken.NULL) goto L18;
        r3.C();     // Catch: Throwable -> L15
        monitor-exit(this);
        return null;
    L18:
        Date r4 = new Date(this.a.parse(r3.O()).getTime());     // Catch: ParseException -> L12 Throwable -> L15
        monitor-exit(this);
        return r4;
    L12:
        e = move-exception;
        throw new JsonSyntaxException(e);     // Catch: Throwable -> L15
    }

    public synchronized void b(com.google.gson.stream.b r2, Date r3) throws IOException {
        monitor-enter(this);
        if (r3 != null) goto L12;
        String r4 = null;
    L6:
        r2.a0(r4);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        r4 = this.a.format(r3);     // Catch: Throwable -> L9
        goto L6
    }

    @Override // com.google.gson.r
    public /* bridge */ /* synthetic */ Date read(com.google.gson.stream.a r1) throws IOException {
        return a(r1);
    }

    @Override // com.google.gson.r
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Date r2) throws IOException {
        b(r1, r2);
    }
}
