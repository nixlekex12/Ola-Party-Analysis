package com.yy.hiyo.tools.revenue.point;

import androidx.lifecycle.LiveData;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.matchpoint.GrabReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class LuckBagCollector implements c {

    @NotNull
    private static final a k = null;

    @NotNull
    private final PkLuckBag b;
    private final long c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;
    private final int f;
    private final int g;

    @Nullable
    private final Function2<PkLuckBag, GrabResult, Unit> h;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Map<String, List<GrabReward>>> i;

    @NotNull
    private final Map<String, List<GrabReward>> j;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ LuckBagCollector a;

        public b(LuckBagCollector r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.l("PkPoint.Model.LuckBagCollector", "collect results " + LuckBagCollector.b(this.a) + ", values " + r.r0(LuckBagCollector.b(this.a).values(), null, null, null, 0, null, null, 63, null), new Object[0]);
            this.a.g().q(LuckBagCollector.b(this.a));
        }
    }

    static {
        k = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LuckBagCollector(@NotNull PkLuckBag r2, long r3, @NotNull String r5, @NotNull String r6, int r7, int r8, @Nullable Function2<? super PkLuckBag, ? super GrabResult, Unit> r9) {
        Intrinsics.checkNotNullParameter(r2, "luckBag");
        Intrinsics.checkNotNullParameter(r5, "pkId");
        Intrinsics.checkNotNullParameter(r6, "cid");
        this.b = r2;
        this.c = r3;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = new com.yy.appbase.safelivedata.a();
        this.j = new LinkedHashMap();
    }

    public static final /* synthetic */ String a(LuckBagCollector r0) {
        return r0.e;
    }

    public static final /* synthetic */ Map b(LuckBagCollector r0) {
        return r0.j;
    }

    public static final /* synthetic */ Function2 c(LuckBagCollector r0) {
        return r0.h;
    }

    public static final /* synthetic */ long d(LuckBagCollector r2) {
        return r2.c;
    }

    public static final /* synthetic */ String e(LuckBagCollector r0) {
        return r0.d;
    }

    public static final /* synthetic */ int f(LuckBagCollector r0) {
        return r0.g;
    }

    @Override // com.yy.hiyo.tools.revenue.point.c
    @NotNull
    public PkLuckBag X0() {
        return this.b;
    }

    @Override // com.yy.hiyo.tools.revenue.point.c
    public /* bridge */ /* synthetic */ LiveData Y0() {
        return h();
    }

    @Override // com.yy.hiyo.tools.revenue.point.c
    public /* bridge */ /* synthetic */ LiveData Z0() {
        return g();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Map<String, List<GrabReward>>> g() {
        return this.i;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<GrabResult> h() {
        final com.yy.appbase.safelivedata.a<GrabResult> r0 = new com.yy.appbase.safelivedata.a();
        m.l("PkPoint.Model.LuckBagCollector", "grabLuckBag rainType " + this.g + ", pkId " + this.d + ", cid " + this.e, new Object[0]);
        final String r5 = "PkPoint.Model.LuckBagCollector.grabLuckBag";
        com.yy.hiyo.proto.r.o().I(this.e, new GrabReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).anchor_uid(Long.valueOf(this.c)).rain_type(Integer.valueOf(this.g)).pk_id(this.d).build(), new LuckBagCollector$grabLuckBag$1$1(r0, this, r5));
        return r0;
    }

    public final void i() {
        m.l("PkPoint.Model.LuckBagCollector", "start, " + this.f + " ms, luckBag " + X0() + ", pkId " + this.d, new Object[0]);
        u.X(new b(this), (long) this.f);
    }
}
