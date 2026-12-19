package com.yy.mobile.framework.revenuesdk;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.mobile.framework.revenuesdk.baseapi.data.j;
import com.yy.mobile.framework.revenuesdk.gift.IGiftService;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
class c implements b, com.yy.mobile.framework.revenuesdk.baseapi.data.b, com.yy.mobile.framework.revenuesdk.baseapi.data.c {
    private final int a;

    @NonNull
    private final Context b;
    private int c;
    private String d;
    private String e;
    private String f;
    private String g;
    private IGiftService h;
    private IAppPayService i;

    @Nullable
    private com.yy.mobile.framework.revenuesdk.baseapi.reporter.b j;
    private final Map<String, Long> k;

    c(int r2, @NonNull Context r3) {
        this.k = new ConcurrentHashMap();
        this.a = r2;
        this.b = r3;
    }

    private void h(Context r16, String r17, String r18, boolean r19, d r20) {
        g.a r14 = g.a;
        this.h = (IGiftService) r14.a(IGiftService.class, this.a, this.c, this.d, this.e, r17, r18, r19, this, r16, this.j, r20);
        this.i = (IAppPayService) r14.a(IAppPayService.class, this.a, this.c, this.d, this.e, r17, r18, r19, this, r16, this.j, r20);
        if (this.h != null) goto L6;
        this.h = new com.yy.mobile.framework.revenuesdk.service.a();
    L6:
        if (this.i != null) goto L9;
        this.i = new com.yy.mobile.framework.revenuesdk.service.b();
        return;
    }

    private void j(String r8, int r9, int r10, String r11) {
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        String r1 = this.b.getPackageName();
        long r3 = 0;
        if (TextUtils.isEmpty(r8) == true) goto L10;
        Long r12 = this.k.remove(r8);
        if (r12 == null) goto L10;
        long r5 = r12.longValue();
    L11:
        HashMap r13 = new HashMap();
        if (TextUtils.isEmpty(r11) == true) goto L14;
        r13.put("host", Uri.parse(r11).getHost());
    L14:
        int r14 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b;
        String r2 = r1 + "/cmd/" + r9;
        if (r5 <= 0) goto L17;
        r3 = SystemClock.elapsedRealtime() - r5;
    L17:
        r0.a(r14, r2, r3, String.valueOf(r10), r13);
        return;
    L10:
        r5 = 0;
        goto L11
    }

    @Override // com.yy.mobile.framework.revenuesdk.b
    public String a() {
        return com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.l().j();
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.b
    public void b(int r4, com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r5) {
        int r0 = this.a;
        if (r0 == r4) goto L6;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.c("Revenue", "currentAppId = %d, ResponseData appId not match!", new Object[]{Integer.valueOf(r0)});
        return;
    L6:
        IGiftService r1 = this.h;
        if ((r1 instanceof com.yy.mobile.framework.revenuesdk.baseapi.data.b) == false) goto L9;
        ((com.yy.mobile.framework.revenuesdk.baseapi.data.b) r1).b(r4, r5);
    L9:
        IAppPayService r2 = this.i;
        if ((r2 instanceof com.yy.mobile.framework.revenuesdk.baseapi.data.b) == false) goto L17;
        ((com.yy.mobile.framework.revenuesdk.baseapi.data.b) r2).b(r4, r5);
    L17:
        j(r5.h, r5.d, r5.c, "");     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue", "onResponseData exception", e);
    }

    @Override // com.yy.mobile.framework.revenuesdk.b
    public IGiftService c() {
        return this.h;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.b
    public void d(int r5, String r6, int r7, @NonNull j r8) {
        j r0 = new j(r8.a() + 20000, "NetError:" + r8.b());
        r0.d(r8.c());
        IGiftService r9 = this.h;
        if ((r9 instanceof com.yy.mobile.framework.revenuesdk.baseapi.data.b) == false) goto L5;
        ((com.yy.mobile.framework.revenuesdk.baseapi.data.b) r9).d(r5, r6, r7, r0);
    L5:
        IAppPayService r10 = this.i;
        if ((r10 instanceof com.yy.mobile.framework.revenuesdk.baseapi.data.b) == false) goto L13;
        ((com.yy.mobile.framework.revenuesdk.baseapi.data.b) r10).d(r5, r6, r7, r0);
    L13:
        j(r6, r7, r0.a(), r0.c());     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue", "reportRequestError exception", e);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.c
    public void e(int r9, String r10, ArrayList<Integer> r11, Map<String, String> r12, byte[] r13) {
        d r14 = e.b(this.a);
        if (r14 != null) goto L5;
        return;
    L5:
        if (r14.x() != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r10) == true) goto L9;
        this.k.put(r10, Long.valueOf(SystemClock.elapsedRealtime()));
    L9:
        r14.x().e(this.a, r10, r11, r12, r13);
    }

    @Override // com.yy.mobile.framework.revenuesdk.b
    public IAppPayService f() {
        return this.i;
    }

    @Override // com.yy.mobile.framework.revenuesdk.b
    public void g(com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r2) {
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.l().i(r2);
    }

    public void i(d r8) {
        if (r8 == null) goto L6;
        this.c = r8.G();
        this.e = r8.t();
        this.f = r8.F();
        this.g = r8.y();
        this.j = r8.D().c();
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.m(r8.D(), this.e);
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.e(r8.C());
        this.d = r8.v();
        e.a(this.a, r8);
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c.v = String.valueOf(this.a);
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c.w = 2;
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c.x = Build.MANUFACTURER + "_" + Build.MODEL;
        StringBuilder r0 = new StringBuilder();
        r0.append("Android");
        r0.append(Build.VERSION.RELEASE);
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c.y = r0.toString();
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c.z = r8.v();
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c.x = "";
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.C2661a.a = Float.valueOf(r8.D().b());
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.C2661a.b = r8.D().a();
        h(r8.u(), this.f, this.g, r8.A(), r8);
        return;
    L6:
        throw new IllegalArgumentException("init Revenue config == null!");
    }

    @Override // com.yy.mobile.framework.revenuesdk.b
    public void onDeliverResult(boolean r2, int r3, com.yy.mobile.framework.revenuesdk.baseapi.deliver.a r4) {
        com.yy.mobile.framework.revenuesdk.payapi.trace.a.a.b(r4, r2, r3);
        IAppPayService r0 = this.i;
        if (r0 == null) goto L6;
        r0.onDeliverResult(r2, r3, r4);
        return;
    }
}
