package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class j extends t<Date> {
    public static final u a = null;
    private final DateFormat b;

    static {
        a = new AnonymousClass1();
    }

    public j() {
        this.b = new SimpleDateFormat("MMM d, yyyy");
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private synchronized void a2(com.bykv.vk.openvk.preload.a.d.c r2, Date r3) throws IOException {
        monitor-enter(this);
        if (r3 != null) goto L12;
        String r4 = null;
    L6:
        r2.b(r4);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        r4 = this.b.format(r3);     // Catch: Throwable -> L9
        goto L6
    }

    private synchronized Date b(com.bykv.vk.openvk.preload.a.d.a r3) throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (r3.f() != com.bykv.vk.openvk.preload.a.d.b.i) goto L18;
        r3.k();     // Catch: Throwable -> L15
        monitor-exit(this);
        return null;
    L18:
        Date r4 = new Date(this.b.parse(r3.i()).getTime());     // Catch: ParseException -> L12 Throwable -> L15
        monitor-exit(this);
        return r4;
    L12:
        e = move-exception;
        throw new r(e);     // Catch: Throwable -> L15
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final /* synthetic */ Date a(com.bykv.vk.openvk.preload.a.d.a r1) throws IOException {
        return b(r1);
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c r1, Date r2) throws IOException {
        a2(r1, r2);
    }
}
