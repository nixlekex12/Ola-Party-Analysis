package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class k extends t<Time> {
    public static final u a = null;
    private final DateFormat b;

    static {
        a = new AnonymousClass1();
    }

    public k() {
        this.b = new SimpleDateFormat("hh:mm:ss a");
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private synchronized void a2(com.bykv.vk.openvk.preload.a.d.c r2, Time r3) throws IOException {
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

    private synchronized Time b(com.bykv.vk.openvk.preload.a.d.a r4) throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (r4.f() != com.bykv.vk.openvk.preload.a.d.b.i) goto L18;
        r4.k();     // Catch: Throwable -> L15
        monitor-exit(this);
        return null;
    L18:
        Time r0 = new Time(this.b.parse(r4.i()).getTime());     // Catch: ParseException -> L12 Throwable -> L15
        monitor-exit(this);
        return r0;
    L12:
        e = move-exception;
        throw new r(e);     // Catch: Throwable -> L15
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final /* synthetic */ Time a(com.bykv.vk.openvk.preload.a.d.a r1) throws IOException {
        return b(r1);
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final /* bridge */ /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c r1, Time r2) throws IOException {
        a2(r1, r2);
    }
}
