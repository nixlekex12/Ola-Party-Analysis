package com.yy.hiyo.newhome.v5.navi;

import androidx.annotation.WorkerThread;
import com.opensource.svgaplayer.SVGAParser;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.w1;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.newhome.v5.NaviData;
import com.yy.hiyo.proto.r0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.srv.navigationbar.GetValidActivityReq;
import net.ihago.room.srv.navigationbar.GetValidActivityRes;
import net.ihago.room.srv.navigationbar.IconInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NaviServiceV5 extends com.yy.appbase.service.b implements com.yy.hiyo.newhome.v5.c {

    @NotNull
    private final HomeContext b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final Object f;

    @Nullable
    private GetValidActivityRes g;
    private boolean h;

    @SourceDebugExtension
    public static final class a implements SVGAParser.b {
        final /* synthetic */ IconInfo a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ NaviServiceV5 d;

        /* JADX INFO: renamed from: com.yy.hiyo.newhome.v5.navi.NaviServiceV5$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2205a implements Runnable {
            final /* synthetic */ IconInfo a;
            final /* synthetic */ NaviServiceV5 b;
            final /* synthetic */ int c;

            public RunnableC2205a(IconInfo r1, NaviServiceV5 r2, int r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m.w("NaviServiceV5", "downloadSvga retry, " + com.yy.hiyo.newhome.v5.navi.a.a(this.a), new Object[0]);
                NaviServiceV5.BO(this.b, this.a, this.c + 1);
            }
        }

        a(IconInfo r1, int r2, int r3, NaviServiceV5 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void a(@Nullable Throwable r1, @NotNull String r2) {
            SVGAParser.b.a.a(this, r1, r2);
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void b(@NotNull z r3) {
            Intrinsics.checkNotNullParameter(r3, "videoItem");
            m.l("NaviServiceV5", "downloadSvga onComplete: " + com.yy.hiyo.newhome.v5.navi.a.a(this.a), new Object[0]);
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void onError() {
            m.d("NaviServiceV5", "downloadSvga onError: retryCount " + this.b + ", " + com.yy.hiyo.newhome.v5.navi.a.a(this.a), new Object[0]);
            int r0 = this.b;
            if (r0 >= this.c) goto L5;
            IconInfo r3 = this.a;
            NaviServiceV5 r4 = this.d;
            com.yy.weight.extensions.a.C2724a r5 = com.yy.weight.extensions.a.C2724a.b;
            u.T(new RunnableC2205a(r3, r4, r0), ((long) (r0 + 1)) * 1000, r5.a());
            return;
        L5:
            NaviServiceV5.GO(this.d, true);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ NaviServiceV5 a;

        public b(NaviServiceV5 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NaviServiceV5.FO(this.a);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ NaviServiceV5 a;
        final /* synthetic */ IconInfo b;

        public c(NaviServiceV5 r1, IconInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NaviServiceV5 r0 = this.a;
            Intrinsics.checkNotNullExpressionValue(this.b, "iconInfo");
            NaviServiceV5.BO(r0, this.b, 0);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ NaviServiceV5 a;
        final /* synthetic */ long b;

        public d(NaviServiceV5 r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object r0 = NaviServiceV5.CO(this.a);
            monitor-enter(r0);
            NaviServiceV5 r1 = this.a;     // Catch: Throwable -> L7
            NaviServiceV5.HO(r1, NaviServiceV5.EO(r1));     // Catch: Throwable -> L7
            m.l("NaviServiceV5", "preload readFileSync " + (System.currentTimeMillis() - this.b) + " ms", new Object[0]);     // Catch: Throwable -> L7
            Unit r2 = Unit.a;     // Catch: Throwable -> L7
            monitor-exit(r0);
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ NaviServiceV5 a;
        final /* synthetic */ IconInfo b;

        public e(NaviServiceV5 r1, IconInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NaviServiceV5 r0 = this.a;
            Intrinsics.checkNotNullExpressionValue(this.b, "iconInfo");
            NaviServiceV5.BO(r0, this.b, 0);
        }
    }

    public NaviServiceV5(@NotNull HomeContext r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2.b());
        this.b = r2;
        this.c = k.b(NaviServiceV5$rpcService$2.INSTANCE);
        this.d = k.b(new NaviServiceV5$data$2(this));
        this.f = new Object();
    }

    public static final /* synthetic */ void BO(NaviServiceV5 r0, IconInfo r1, int r2) {
        r0.IO(r1, r2);
    }

    public static final /* synthetic */ Object CO(NaviServiceV5 r0) {
        return r0.f;
    }

    public static final /* synthetic */ GetValidActivityRes DO(NaviServiceV5 r0) {
        return r0.g;
    }

    public static final /* synthetic */ GetValidActivityRes EO(NaviServiceV5 r0) {
        return r0.MO();
    }

    public static final /* synthetic */ void FO(NaviServiceV5 r0) {
        r0.NO();
    }

    public static final /* synthetic */ void GO(NaviServiceV5 r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void HO(NaviServiceV5 r0, GetValidActivityRes r1) {
        r0.g = r1;
    }

    private final void IO(IconInfo r5, int r6) {
        m.l("NaviServiceV5", "downloadSvga: " + com.yy.hiyo.newhome.v5.navi.a.a(r5), new Object[0]);
        i.x(r5.svga_url, g.b).h(false).i(new a(r5, r6, 5, this)).d();
    }

    private final NaviData JO() {
        return (NaviData) this.d.getValue();
    }

    private final String KO() {
        return this.b.a().getAbsolutePath() + '/' + com.yy.appbase.account.b.n() + '_' + SystemUtils.f() + "_navi_v5.data";
    }

    private final net.ihago.room.srv.navigationbar.a LO() {
        return (net.ihago.room.srv.navigationbar.a) this.c.getValue();
    }

    private final GetValidActivityRes MO() {
        m.l("NaviServiceV5", "readFileSync", new Object[0]);     // Catch: Exception -> L7
        byte[] r1 = w1.q0(KO());     // Catch: Exception -> L7
        if (r1 == null) goto L13;
        return GetValidActivityRes.ADAPTER.decode(r1);
    L13:
        return null;
    L7:
        e = move-exception;
        m.e("NaviServiceV5", e);
        return null;
    }

    @WorkerThread
    private final void NO() {
        int r0 = 0;
        m.l("NaviServiceV5", "requestBossSync", new Object[0]);
        Object r1 = LO().a(new GetValidActivityReq()).e();
        m.l("NaviServiceV5", "requestBossSync result=" + r1, new Object[0]);
        if ((r1 instanceof r0) == false) goto L21;
        r0 r2 = (r0) r1;
        Object r3 = r2.f();
        Intrinsics.e(r3);
        Map<Integer, IconInfo> r4 = ((GetValidActivityRes) r3).icon_infos;
        if (r4 != null) goto L7;
        r4 = j0.h();
    L7:
        Collection<IconInfo> r5 = r4.values();
        ArrayList r6 = new ArrayList();
        Iterator<T> r7 = r5.iterator();
    L9:
        if (r7.hasNext() == false) goto L13;
        Object r8 = r7.next();
        if (CommonExtensionsKt.k(((IconInfo) r8).svga_url) == false) goto L9;
        r6.add(r8);
        goto L9
    L13:
        Iterator r9 = r6.iterator();
    L15:
        if (r9.hasNext() == false) goto L20;
        Object r10 = r9.next();
        int r11 = r0 + 1;
        if (r0 >= 0) goto L19;
        r.v();
    L19:
        com.yy.weight.extensions.a.C2724a r12 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new e(this, (IconInfo) r10), ((long) r11) * 1000, r12.a());
        r0 = r11;
        goto L15
    L20:
        Object r13 = r2.f();
        Intrinsics.e(r13);
        OO((GetValidActivityRes) r13);
        return;
    L21:
        m.d("NaviServiceV5", "requestBossSync fail", new Object[0]);
    }

    private final void OO(GetValidActivityRes r2) {
        w1.E0(r2.encode(), KO());     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("NaviServiceV5", e);
    }

    @Override // com.yy.hiyo.newhome.v5.c
    @NotNull
    public NaviData ns() {
        return JO();
    }

    public void preload() {
        m.l("NaviServiceV5", "preload", new Object[0]);
        long r0 = System.currentTimeMillis();
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new d(this, r0), 0, r2.a());
    }

    @Override // com.yy.appbase.service.b
    protected void yO() {
        super.yO();
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this), 20000, r0.a());
    }

    @Override // com.yy.appbase.service.b
    protected void zO(boolean r8) {
        super.zO(r8);
        if (r8 == true) goto L5;
        return;
    L5:
        if (this.h == false) goto L45;
        GetValidActivityRes r9 = this.g;
        Map<Integer, IconInfo> r0 = null;
        if (r9 == null) goto L9;
        Map<Integer, IconInfo> r10 = r9.icon_infos;
    L10:
        int r1 = 0;
        if (r10 != null) goto L13;
    L16:
        boolean r11 = true;
    L17:
        if (r11 == true) goto L46;
        m.l("NaviServiceV5", "onWebSocketConnectChanged retry", new Object[0]);
        this.h = false;
        GetValidActivityRes r12 = this.g;
        if (r12 == null) goto L21;
        r0 = r12.icon_infos;
    L21:
        if (r0 != null) goto L23;
        r0 = j0.h();
    L23:
        Collection<IconInfo> r13 = r0.values();
        ArrayList r2 = new ArrayList();
        Iterator<T> r14 = r13.iterator();
    L25:
        if (r14.hasNext() == false) goto L29;
        Object r3 = r14.next();
        if (CommonExtensionsKt.k(((IconInfo) r3).svga_url) == false) goto L25;
        r2.add(r3);
        goto L25
    L29:
        Iterator r15 = r2.iterator();
    L31:
        if (r15.hasNext() == false) goto L47;
        Object r4 = r15.next();
        int r5 = r1 + 1;
        if (r1 >= 0) goto L35;
        r.v();
    L35:
        com.yy.weight.extensions.a.C2724a r6 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(this, (IconInfo) r4), ((long) r5) * 1000, r6.a());
        r1 = r5;
        goto L31
    L47:
        return;
    L46:
        return;
    L13:
        if (r10.isEmpty() == true) goto L16;
        r11 = false;
        goto L17
    L9:
        r10 = null;
        goto L10
    }
}
