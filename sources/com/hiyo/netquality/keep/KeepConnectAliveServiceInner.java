package com.hiyo.netquality.keep;

import android.content.Context;
import com.hiyo.grace.a0;
import com.hiyo.grace.c0;
import com.hiyo.grace.n0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class KeepConnectAliveServiceInner implements com.hiyo.netquality.keep.a, g {

    @NotNull
    private final String a;

    @Nullable
    private a0 b;

    @Nullable
    private f c;

    @NotNull
    private final kotlinx.atomicfu.a d;

    @NotNull
    private final j e;

    @NotNull
    private final ConcurrentHashMap<String, Long> f;

    @NotNull
    private final ConcurrentHashMap<String, c> g;

    @Nullable
    private NetworkChangeWatcher h;

    @NotNull
    private final a i;

    @Metadata
    public static final class a implements Runnable {
        final /* synthetic */ KeepConnectAliveServiceInner a;

        a(KeepConnectAliveServiceInner r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            KeepConnectConfig r0 = KeepConnectAliveServiceInner.t(this.a);
            if (r0.isEnable() == true) goto L14;
            a0 r1 = KeepConnectAliveServiceInner.p(this.a);
            if (r1 == null) goto L9;
            n0 r2 = r1.q();
            if (r2 == null) goto L9;
            r2.b(r1, this.a);
        L9:
            NetworkChangeWatcher r3 = KeepConnectAliveServiceInner.r(this.a);
            if (r3 == null) goto L25;
            r3.h(KeepConnectAliveServiceInner.q(this.a).appContext());
            return;
        L25:
            return;
        L14:
            if (r0.isEnableKeepAliveInBackground() == false) goto L16;
        L21:
            KeepConnectAliveServiceInner.y(this.a, r0, false, 2, null);
            c0 r4 = KeepConnectAliveServiceInner.q(this.a).queue();
            if (r4 == null) goto L27;
            r4.execute(r0.getCheckInterval(), this);
            return;
        L27:
            return;
        L16:
            if (KeepConnectAliveServiceInner.q(this.a).s() == false) goto L21;
            c0 r5 = KeepConnectAliveServiceInner.q(this.a).queue();
            if (r5 == null) goto L26;
            r5.execute(r0.getCheckInterval(), this);
            return;
        }
    }

    public KeepConnectAliveServiceInner() {
        this.a = "KeepConnectAliveService";
        this.d = kotlinx.atomicfu.b.a(false);
        this.e = k.b(new KeepConnectAliveServiceInner$mKeepConnectContext$2(this));
        this.f = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
        this.i = new a(this);
    }

    private final void A(String r4) {
        if (C(r4) == false) goto L6;
        this.f.put(r4, Long.valueOf(System.currentTimeMillis()));
        return;
    }

    private final void B(Context r2) {
        NetworkChangeWatcher r0 = new NetworkChangeWatcher();
        r0.e(r2);
        r0.g(this);
        this.h = r0;
    }

    private final boolean C(String r2) {
        if (this.f.get(r2) == null) goto L5;
        return true;
    L5:
        return false;
    }

    private final KeepConnectConfig D() {
        return z().q();
    }

    private static final void E(KeepConnectAliveServiceInner r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.x(r2.D(), true);
    }

    public static /* synthetic */ void o(KeepConnectAliveServiceInner r0) {
        E(r0);
    }

    public static final /* synthetic */ a0 p(KeepConnectAliveServiceInner r0) {
        return r0.b;
    }

    public static final /* synthetic */ KeepConnectAliveServiceInner$mKeepConnectContext$2.a q(KeepConnectAliveServiceInner r0) {
        return r0.z();
    }

    public static final /* synthetic */ NetworkChangeWatcher r(KeepConnectAliveServiceInner r0) {
        return r0.h;
    }

    public static final /* synthetic */ f s(KeepConnectAliveServiceInner r0) {
        return r0.c;
    }

    public static final /* synthetic */ KeepConnectConfig t(KeepConnectAliveServiceInner r0) {
        return r0.D();
    }

    private final void w() {
        a0 r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.d.a(false, true) == true) goto L7;
        return;
    L7:
        if (D().isEnable() == false) goto L14;
        List<c> r1 = D().getHostConfigItem();
        if (r1 == null) goto L11;
        v(r1);
    L11:
        B(z().appContext());
        c0 r2 = z().queue();
        if (r2 == null) goto L14;
        r2.execute(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, this.i);
    L14:
        n0 r3 = r0.q();
        if (r3 == null) goto L20;
        r3.f(r0, this);
        return;
    }

    private final void x(KeepConnectConfig r10, boolean r11) {
        long r0 = System.currentTimeMillis();
        Iterator<Map.Entry<String, Long>> r2 = this.f.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L12;
        Map.Entry<String, Long> r3 = r2.next();
        if ((r0 - r3.getValue().longValue()) >= r10.getConnectAliveTime()) goto L9;
        if (r11 == false) goto L4;
    L9:
        c r4 = this.g.get(r3.getKey());
        if (r4 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue(r4, "hostItem");
        new d(r4, z()).a();
        A(r4.a());
        goto L4
    }

    static /* synthetic */ void y(KeepConnectAliveServiceInner r0, KeepConnectConfig r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.x(r1, r2);
    }

    private final KeepConnectAliveServiceInner$mKeepConnectContext$2.a z() {
        return (KeepConnectAliveServiceInner$mKeepConnectContext$2.a) this.e.getValue();
    }

    @Override // com.hiyo.grace.b0
    public void a(@NotNull a0 r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (Intrinsics.c(this.b, r2) == true) goto L6;
        this.b = r2;
        w();
        return;
    }

    @Override // com.hiyo.grace.n0.a
    public void b(@NotNull a0 r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "host");
        A(r4);
    }

    @Override // com.hiyo.netquality.keep.g
    public void c(int r5) {
        z().i(this.a, "onNetworkChange type:" + r5 + " do PreConnect");
        if (r5 == (-1)) goto L8;
        c0 r6 = z().queue();
        if (r6 == null) goto L9;
        r6.execute(new b(this));
        return;
    L9:
        return;
    }

    @Override // com.hiyo.netquality.keep.a
    public void h(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "provider");
        this.c = r2;
    }

    @Override // com.hiyo.netquality.keep.a
    public void k() {
        this.f.clear();
        this.g.clear();
        List<c> r0 = D().getHostConfigItem();
        if (r0 == null) goto L6;
        v(r0);
        return;
    }

    @Override // com.hiyo.grace.n0.a
    public void m(@NotNull a0 r1, @NotNull String r2, @NotNull String r3, @NotNull Throwable r4, long r5) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "host");
        Intrinsics.checkNotNullParameter(r4, "e");
        A(r3);
    }

    public void u(@NotNull c r7) {
        Intrinsics.checkNotNullParameter(r7, "item");
        List<String> r0 = D().getHostConfigBlackList();
        if (r0 == null) goto L10;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        if (h.U(r7.a(), (String) r1.next(), false, 2, null) == false) goto L6;
        return;
    L10:
        z().i(this.a, "addKeepHost " + r7);
        this.f.put(r7.a(), 0L);
        this.g.put(r7.a(), r7);
    }

    public void v(@NotNull List<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "items");
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        u((c) r3.next());
        goto L4
    }
}
