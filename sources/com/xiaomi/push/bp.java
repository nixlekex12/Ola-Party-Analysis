package com.xiaomi.push;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class bp extends bz {
    private bk a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bl f213a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Thread f214a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f215a;

    public bp(XMPushService r1, bu r2) {
        super(r1, r2);
    }

    private bi a(boolean r2) {
        bo r0 = new bo();
        if (r2 == false) goto L5;
        r0.a("1");
    L5:
        return r0;
    }

    static /* synthetic */ bk a(bp r0) {
        return r0.a;
    }

    private void h() {
        this.a = new bk(this.f243a.getInputStream(), this);     // Catch: Exception -> L4
        this.f213a = new bl(this.f243a.getOutputStream(), this);     // Catch: Exception -> L4
        bq r0 = new bq(this, "Blob Reader (" + this.b + ")");     // Catch: Exception -> L4
        this.f214a = r0;     // Catch: Exception -> L4
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.xiaomi.push.bp").start();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        throw new cd("Error to init reader and writer", e);
    }

    @Override // com.xiaomi.push.bz
    /* JADX INFO: renamed from: a */
    protected synchronized void mo402a() {
        monitor-enter(this);
        h();     // Catch: Throwable -> L6
        this.f213a.a();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.xiaomi.push.bz
    protected synchronized void a(int r3, Exception r4) {
        monitor-enter(this);
        bk r0 = this.a;     // Catch: Throwable -> L16
        if (r0 == null) goto L6;
        r0.b();     // Catch: Throwable -> L16
        this.a = null;     // Catch: Throwable -> L16
    L6:
        bl r1 = this.f213a;     // Catch: Throwable -> L16
        if (r1 != null) goto L21;
    L13:
        this.f215a = null;     // Catch: Throwable -> L16
        super.a(r3, r4);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L21:
        r1.b();     // Catch: Exception -> L10 Throwable -> L16
    L12:
        this.f213a = null;     // Catch: Throwable -> L16
        goto L13
    L10:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    void a(bi r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.m374a() == false) goto L8;
        com.xiaomi.channel.commonutils.logger.b.m189a("[Slim] RCV blob chid=" + r3.a() + "; id=" + r3.e() + "; errCode=" + r3.b() + "; err=" + r3.m378c());
    L8:
        if (r3.a() == 0) goto L10;
    L15:
        Iterator<bt.a> r0 = this.f232a.values().iterator();
    L17:
        if (r0.hasNext() == false) goto L19;
        r0.next().a(r3);
        goto L17
    L19:
        return;
    L10:
        if ("PING".equals(r3.m371a()) == false) goto L13;
        com.xiaomi.channel.commonutils.logger.b.m189a("[Slim] RCV ping id=" + r3.e());
        g();
        goto L15
    L13:
        if ("CLOSE".equals(r3.m371a()) == false) goto L15;
        c(13, null);
        goto L15
    }

    @Override // com.xiaomi.push.bt
    @Deprecated
    public void a(cj r2) {
        b(bi.a(r2, null));
    }

    @Override // com.xiaomi.push.bt
    public synchronized void a(com.xiaomi.push.service.az.b r2) {
        monitor-enter(this);
        bh.a(r2, c(), this);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.xiaomi.push.bt
    public synchronized void a(String r1, String r2) {
        monitor-enter(this);
        bh.a(r1, r2, this);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.xiaomi.push.bz
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected void mo384a(boolean r3) {
        if (this.f213a == null) goto L7;
        bi r4 = a(r3);
        com.xiaomi.channel.commonutils.logger.b.m189a("[Slim] SND ping id=" + r4.e());
        b(r4);
        f();
        return;
    L7:
        throw new cd("The BlobWriter is null.");
    }

    @Override // com.xiaomi.push.bz, com.xiaomi.push.bt
    public void a(bi[] r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        b(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    @Override // com.xiaomi.push.bt
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo385a() {
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized byte[] m386a() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f215a == null) goto L6;
    L8:
        byte[] r0 = this.f215a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L6:
        if (TextUtils.isEmpty(this.f229a) == true) goto L8;
        String r1 = com.xiaomi.push.service.bn.m663a();     // Catch: Throwable -> L11
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L11
        String r3 = this.f229a;     // Catch: Throwable -> L11
        r2.append(r3.substring(r3.length() / 2));     // Catch: Throwable -> L11
        r2.append(r1.substring(r1.length() / 2));     // Catch: Throwable -> L11
        String r4 = r2.toString();     // Catch: Throwable -> L11
        this.f215a = com.xiaomi.push.service.bh.a(this.f229a.getBytes(), r4.getBytes());     // Catch: Throwable -> L11
        goto L8
    }

    @Override // com.xiaomi.push.bt
    public void b(bi r12) {
        bl r0 = this.f213a;
        if (r0 == null) goto L17;
        int r1 = r0.a(r12);     // Catch: Exception -> L13
        this.d = SystemClock.elapsedRealtime();     // Catch: Exception -> L13
        String r4 = r12.f();     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r4) == true) goto L7;
        cx.a(this.f228a, r4, r1, false, true, System.currentTimeMillis());     // Catch: Exception -> L13
    L7:
        Iterator<bt.a> r2 = this.f235b.values().iterator();     // Catch: Exception -> L13
    L8:
        if (r2.hasNext() == false) goto L12;
        r2.next().a(r12);     // Catch: Exception -> L13
        goto L8
    L12:
        return;
    L13:
        e = move-exception;
        throw new cd(e);
    L17:
        throw new cd("the writer is null.");
    }

    void b(cj r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Iterator<bt.a> r0 = this.f232a.values().iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().a(r3);
        goto L6
    }
}
