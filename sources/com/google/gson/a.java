package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class a extends r<Date> {
    private final Class<? extends Date> a;
    private final List<DateFormat> b;

    public a(Class<? extends Date> r3, int r4, int r5) {
        ArrayList r0 = new ArrayList();
        this.b = r0;
        this.a = c(r3);
        Locale r6 = Locale.US;
        r0.add(DateFormat.getDateTimeInstance(r4, r5, r6));
        if (Locale.getDefault().equals(r6) == true) goto L6;
        r0.add(DateFormat.getDateTimeInstance(r4, r5));
    L6:
        if (com.google.gson.internal.d.e() == false) goto L9;
        r0.add(com.google.gson.internal.g.c(r4, r5));
        return;
    }

    a(Class<? extends Date> r3, String r4) {
        ArrayList r0 = new ArrayList();
        this.b = r0;
        this.a = c(r3);
        Locale r1 = Locale.US;
        r0.add(new SimpleDateFormat(r4, r1));
        if (Locale.getDefault().equals(r1) == true) goto L6;
        r0.add(new SimpleDateFormat(r4));
        return;
    }

    private Date a(String r4) {
        List<DateFormat> r0 = this.b;
        monitor-enter(r0);
        Iterator<DateFormat> r1 = this.b.iterator();     // Catch: Throwable -> L17
    L6:
        if (r1.hasNext() == true) goto L23;
        Date r5 = com.google.gson.internal.bind.util.a.c(r4, new ParsePosition(0));     // Catch: ParseException -> L14 Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r5;
    L14:
        e = move-exception;
        throw new JsonSyntaxException(r4, e);     // Catch: Throwable -> L17
    L23:
        Date r6 = r1.next().parse(r4);     // Catch: ParseException -> L20 Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r6;
    L17:
        th = move-exception;
        throw th;
    }

    private static Class<? extends Date> c(Class<? extends Date> r3) {
        if (r3 != Date.class) goto L5;
    L11:
        return r3;
    L5:
        if (r3 == java.sql.Date.class) goto L11;
        if (r3 == Timestamp.class) goto L11;
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + r3);
    }

    public Date b(com.google.gson.stream.a r4) throws IOException {
        if (r4.R() != JsonToken.NULL) goto L6;
        r4.C();
        return null;
    L6:
        Date r5 = a(r4.O());
        Class<? extends Date> r0 = this.a;
        if (r0 != Date.class) goto L10;
        return r5;
    L10:
        if (r0 != Timestamp.class) goto L14;
        return new Timestamp(r5.getTime());
    L14:
        if (r0 != java.sql.Date.class) goto L18;
        return new java.sql.Date(r5.getTime());
    L18:
        throw new AssertionError();
    }

    public void d(com.google.gson.stream.b r4, Date r5) throws IOException {
        if (r5 != null) goto L5;
        r4.p();
        return;
    L5:
        List<DateFormat> r0 = this.b;
        monitor-enter(r0);
        r4.a0(this.b.get(0).format(r5));     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.gson.r
    public /* bridge */ /* synthetic */ Date read(com.google.gson.stream.a r1) throws IOException {
        return b(r1);
    }

    public String toString() {
        DateFormat r0 = this.b.get(0);
        if ((r0 instanceof SimpleDateFormat) == false) goto L7;
        StringBuilder r1 = new StringBuilder();
        r1.append("DefaultDateTypeAdapter(");
        String r2 = ((SimpleDateFormat) r0).toPattern();
    L5:
        r1.append(r2);
        r1.append(')');
        return r1.toString();
    L7:
        r1 = new StringBuilder();
        r1.append("DefaultDateTypeAdapter(");
        r2 = r0.getClass().getSimpleName();
        goto L5
    }

    @Override // com.google.gson.r
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.b r1, Date r2) throws IOException {
        d(r1, r2);
    }
}
