package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.r;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends r<Date> {
    public static final s b = null;
    private final List<DateFormat> a;

    class a implements s {
        a() {
        }

        @Override // com.google.gson.s
        public <T> r<T> create(com.google.gson.e r1, com.google.gson.reflect.a<T> r2) {
            if (r2.getRawType() == Date.class) goto L7;
            return null;
        L7:
            return new c();
        }
    }

    static {
        b = new a();
    }

    public c() {
        ArrayList r0 = new ArrayList();
        this.a = r0;
        Locale r1 = Locale.US;
        r0.add(DateFormat.getDateTimeInstance(2, 2, r1));
        if (Locale.getDefault().equals(r1) == true) goto L6;
        r0.add(DateFormat.getDateTimeInstance(2, 2));
    L6:
        if (com.google.gson.internal.d.e() == false) goto L9;
        r0.add(com.google.gson.internal.g.c(2, 2));
        return;
    }

    private synchronized Date a(String r3) {
        monitor-enter(this);
        Iterator<DateFormat> r0 = this.a.iterator();     // Catch: Throwable -> L16
    L5:
        if (r0.hasNext() == true) goto L22;
        Date r4 = com.google.gson.internal.bind.util.a.c(r3, new ParsePosition(0));     // Catch: ParseException -> L13 Throwable -> L16
        monitor-exit(this);
        return r4;
    L13:
        e = move-exception;
        throw new JsonSyntaxException(r3, e);     // Catch: Throwable -> L16
    L22:
        Date r5 = r0.next().parse(r3);     // Catch: ParseException -> L19 Throwable -> L16
        monitor-exit(this);
        return r5;
    L16:
        th = move-exception;
        throw th;
    }

    public Date b(com.google.gson.stream.a r3) throws IOException {
        if (r3.R() != JsonToken.NULL) goto L7;
        r3.C();
        return null;
    L7:
        return a(r3.O());
    }

    public synchronized void c(com.google.gson.stream.b r3, Date r4) throws IOException {
        monitor-enter(this);
        if (r4 != null) goto L7;
        r3.p();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L7:
        r3.a0(this.a.get(0).format(r4));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.gson.r
    public /* bridge */ /* synthetic */ Date read(com.google.gson.stream.a r1) throws IOException {
        return b(r1);
    }

    @Override // com.google.gson.r
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Date r2) throws IOException {
        c(r1, r2);
    }
}
