package com.yy.hiyo.tools.revenue.point;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.lifecycle.LiveData;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.PkPointLuckBagConfigInfo;
import com.yy.appbase.unifyconfig.config.z8;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class PkPointModel implements d {

    @NotNull
    private static final a l = null;
    private static boolean m;

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final long c;

    @NotNull
    private final Function0<Unit> d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<PkPointStatus> f;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Pair<PkLuckBag, c>> g;

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> h;

    @Nullable
    private Function2<? super PkLuckBag, ? super GrabResult, Unit> i;
    private boolean j;

    @NotNull
    private final PkPointNotify k;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ List a;

        public b(List r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            String r2 = (String) r0.next();
            g.f0(com.yy.base.g.b, CommonExtensionsKt.C(r2, 70, 70, false, 4, null));
            goto L4
        }
    }

    static {
        l = new a(null);
    }

    public PkPointModel(@NotNull String r3, @NotNull String r4, long r5, @NotNull Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "pkId");
        Intrinsics.checkNotNullParameter(r7, "onEnd");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r7;
        this.f = new com.yy.appbase.safelivedata.a();
        this.g = new com.yy.appbase.safelivedata.a();
        this.h = new com.yy.appbase.safelivedata.a();
        this.k = new PkPointNotify(r3, r4, new PkPointModel$notify$1(this), new PkPointModel$notify$2(this));
        h();
        l();
        m.l("PkPoint.Model", "init " + this + ", cid " + r3 + ", pkId " + r4 + ", owner " + r5 + ", cacheRewards.isEmpty " + com.yy.hiyo.tools.revenue.point.b.a().isEmpty(), new Object[0]);
        if (this.j == true) goto L6;
        this.j = true;
        k();
        return;
    }

    public static final /* synthetic */ LuckBagCollector a(PkPointModel r0, PkLuckBag r1) {
        return r0.i(r1);
    }

    public static final /* synthetic */ void b(PkPointModel r0) {
        r0.j();
    }

    private final LuckBagCollector i(PkLuckBag r13) {
        m.l("PkPoint.Model", "newLuckBagCollector " + r13, new Object[0]);
        return new LuckBagCollector(r13, this.c, this.b, this.a, r13.getDuration(), r13.getRainType(), c());
    }

    private final void j() {
        m.l("PkPoint.Model", "preloadDRSvga isSvgaLoaded " + m, new Object[0]);
        if (m == true) goto L6;
        m = true;
        DyResLoader r0 = DyResLoader.a;
        Context r1 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.tools.revenue.a.t;
        Intrinsics.checkNotNullExpressionValue(r3, "pk_point_box_miss_first");
        r0.j(r1, r3, null);
        Context r2 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r2, "sApplicationContext");
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.tools.revenue.a.m;
        Intrinsics.checkNotNullExpressionValue(r4, "pk_point_box");
        r0.j(r2, r4, null);
        Context r5 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r5, "sApplicationContext");
        com.yy.hiyo.dyres.inner.d r6 = com.yy.hiyo.tools.revenue.a.v;
        Intrinsics.checkNotNullExpressionValue(r6, "pk_point_miss");
        r0.j(r5, r6, null);
        return;
    }

    private final void k() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PK_POINT_LUCK_BAG);
        if ((r0 instanceof z8) == false) goto L5;
        z8 r1 = (z8) r0;
    L6:
        if (r1 == null) goto L15;
        PkPointLuckBagConfigInfo r2 = r1.b();
        if (r2 == null) goto L16;
        List<String> r3 = r2.getIcons();
        if (r3 == null) goto L17;
        m.l("PkPoint.Model", "preloadIcons " + r3, new Object[0]);
        if ((!r3.isEmpty()) == false) goto L18;
        u.T(new b(r3), 0, com.yy.weight.extensions.a.C2724a.b.a());
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void l() {
        m.l("PkPoint.Model", "updateStatus", new Object[0]);
    }

    @Override // com.yy.hiyo.tools.revenue.point.d
    public void E4(@Nullable Function2<? super PkLuckBag, ? super GrabResult, Unit> r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.tools.revenue.point.e
    public /* bridge */ /* synthetic */ LiveData X0() {
        return d();
    }

    @Override // com.yy.hiyo.tools.revenue.point.e
    public /* bridge */ /* synthetic */ LiveData a8() {
        return f();
    }

    @Nullable
    public Function2<PkLuckBag, GrabResult, Unit> c() {
        return this.i;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Pair<PkLuckBag, c>> d() {
        return this.g;
    }

    @NotNull
    public final Function0<Unit> e() {
        return this.d;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<String> f() {
        return this.h;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<PkPointStatus> g() {
        return this.f;
    }

    @Override // com.yy.hiyo.tools.revenue.point.e
    public /* bridge */ /* synthetic */ LiveData getStatus() {
        return g();
    }

    public void h() {
        this.k.j();
    }

    @Override // com.yy.hiyo.tools.revenue.point.d
    public void onDestroy() {
        m.l("PkPoint.Model", "onDestroy " + this, new Object[0]);
        g().q(PKNone.INSTANCE);
        d().q(new Pair(PkLuckBagNone.INSTANCE, c.a.a()));
        this.k.h();
        E4(null);
    }
}
