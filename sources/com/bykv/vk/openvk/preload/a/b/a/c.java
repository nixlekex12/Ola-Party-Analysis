package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c extends t<Date> {
    public static final u a = null;
    private final List<DateFormat> b;

    static {
        a = new AnonymousClass1();
    }

    public c() {
        ArrayList r0 = new ArrayList();
        this.b = r0;
        Locale r1 = Locale.US;
        r0.add(DateFormat.getDateTimeInstance(2, 2, r1));
        if (Locale.getDefault().equals(r1) == true) goto L6;
        r0.add(DateFormat.getDateTimeInstance(2, 2));
    L6:
        if (com.bykv.vk.openvk.preload.a.b.e.b() == false) goto L9;
        r0.add(com.bykv.vk.openvk.preload.a.b.j.a(2, 2));
        return;
    }

    private synchronized Date a(String r3) {
        monitor-enter(this);
        Iterator<DateFormat> r0 = this.b.iterator();     // Catch: Throwable -> L16
    L5:
        if (r0.hasNext() == true) goto L22;
        Date r4 = com.bykv.vk.openvk.preload.a.b.a.a.a.a(r3, new ParsePosition(0));     // Catch: ParseException -> L13 Throwable -> L16
        monitor-exit(this);
        return r4;
    L13:
        e = move-exception;
        throw new r(r3, e);     // Catch: Throwable -> L16
    L22:
        Date r5 = r0.next().parse(r3);     // Catch: ParseException -> L19 Throwable -> L16
        monitor-exit(this);
        return r5;
    L16:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private synchronized void a2(com.bykv.vk.openvk.preload.a.d.c r3, Date r4) throws IOException {
        monitor-enter(this);
        if (r4 != null) goto L7;
        r3.e();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L7:
        r3.b(this.b.get(0).format(r4));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final /* synthetic */ Date a(com.bykv.vk.openvk.preload.a.d.a r3) throws IOException {
        if (r3.f() != com.bykv.vk.openvk.preload.a.d.b.i) goto L7;
        r3.k();
        return null;
    L7:
        return a(r3.i());
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c r1, Date r2) throws IOException {
        a2(r1, r2);
    }
}
