package com.duowan.hiyo.soloshow.entershow;

import com.duowan.hiyo.soloshow.base.b;
import com.duowan.hiyo.soloshow.data.c;
import com.duowan.hiyo.soloshow.page.SoloShowMainPage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.soloshow.EnterShowType;
import com.yy.base.logger.m;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class EnterShowService implements com.duowan.hiyo.soloshow.entershow.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final Object a;

    @NotNull
    private final j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public EnterShowService() {
        this.a = new Object();
        this.b = k.b(EnterShowService$listenerMap$2.INSTANCE);
    }

    private final Map<String, com.duowan.hiyo.soloshow.base.a> b() {
        return (Map) this.b.getValue();
    }

    private final Map<String, c> f8() {
        return ((com.duowan.hiyo.soloshow.data.a) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.data.a.class)).f8();
    }

    @Override // com.duowan.hiyo.soloshow.entershow.a
    public void Q1(int r4, long r5, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "token");
        m.l("EnterShowService", "notifyEnterShowStatus type:" + r4 + " uid:" + r5 + " token:" + r7, new Object[0]);
        Object r0 = this.a;
        monitor-enter(r0);
        b r1 = new b(r4, r5, r7);     // Catch: Throwable -> L11
        LinkedHashMap r6 = new LinkedHashMap();     // Catch: Throwable -> L11
        r6.putAll(b());     // Catch: Throwable -> L11
        Iterator r8 = r6.entrySet().iterator();     // Catch: Throwable -> L11
    L6:
        if (r8.hasNext() == false) goto L8;
        ((com.duowan.hiyo.soloshow.base.a) ((Map.Entry) r8.next()).getValue()).a(r1);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r9 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(r0);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.duowan.hiyo.soloshow.entershow.a
    public void U0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        Object r0 = this.a;
        monitor-enter(r0);
        com.duowan.hiyo.soloshow.base.a r4 = b().remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.duowan.hiyo.soloshow.entershow.a
    public void j0(@NotNull String r3, @NotNull com.duowan.hiyo.soloshow.base.a r4) {
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        Intrinsics.checkNotNullParameter(r4, "listener");
        Object r0 = this.a;
        monitor-enter(r0);
        b().put(r3, r4);     // Catch: Throwable -> L7
        Unit r5 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.duowan.hiyo.soloshow.entershow.a
    public void y2(@NotNull String r4, @NotNull EnterShowType r5, long r6, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        Intrinsics.checkNotNullParameter(r5, "enterShowType");
        Intrinsics.checkNotNullParameter(r8, "token");
        m.l("EnterShowService", "playEnterShow sessionId:" + r4 + ", type:" + r5.getValue() + " uid:" + r6, new Object[0]);
        c r7 = f8().get(r4);
        if (r7 == null) goto L10;
        SoloShowMainPage r9 = r7.b();
        if (r9 == null) goto L11;
        com.duowan.hiyo.virtualscene.c r10 = r9.getMBehavior();
        if (r10 == null) goto L12;
        r10.g(r5, r6, r8);
        return;
    L12:
        return;
    L11:
        return;
    }
}
