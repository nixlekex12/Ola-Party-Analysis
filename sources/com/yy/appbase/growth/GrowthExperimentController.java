package com.yy.appbase.growth;

import android.os.Message;
import android.util.Pair;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.y;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.act.api.lowactive.EStrategy;
import net.ihago.act.api.lowactive.GetFloatLayerReq;
import net.ihago.act.api.lowactive.GetFloatLayerRsp;
import net.ihago.act.api.lowactive.ReportCloseEventReq;
import net.ihago.act.api.lowactive.ReportCloseEventRsp;
import net.ihago.act.api.lowactive.ReportCloseLayerReq;
import net.ihago.act.api.lowactive.ReportCloseLayerRsp;
import net.ihago.act.api.lowactive.ReportLoginReq;
import net.ihago.act.api.lowactive.ReportLoginRsp;
import net.ihago.act.api.lowactive.UserGroup;
import net.ihago.act.api.returnusers.GetAwardReq;
import net.ihago.act.api.returnusers.GetAwardRsp;
import net.ihago.rec.srv.home.GetAutoRefreshTabGamesReq;
import net.ihago.rec.srv.home.GetAutoRefreshTabGamesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GrowthExperimentController extends com.yy.framework.core.k implements o {

    @NotNull
    private final String a;

    @Nullable
    private Map<String, ? extends Pair<int[], int[]>> b;

    @NotNull
    private final kotlin.j c;

    public static final class a extends com.yy.hiyo.proto.callback.k<ReportCloseLayerRsp> {
        final /* synthetic */ GrowthExperimentController g;
        final /* synthetic */ UserGroup h;

        a(GrowthExperimentController r1, UserGroup r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportCloseLayerRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportCloseLayerRsp) r1, r2, r4);
        }

        public void x(@NotNull ReportCloseLayerRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
        }
    }

    public GrowthExperimentController(@NotNull com.yy.framework.core.m r3, @NotNull Map<String, ? extends Pair<int[], int[]>> r4) {
        Intrinsics.checkNotNullParameter(r3, "environment");
        Intrinsics.checkNotNullParameter(r4, "filterMap");
        super(r3);
        this.a = "GrowthExperimentController";
        this.c = kotlin.k.a(LazyThreadSafetyMode.NONE, GrowthExperimentController$mCreatorMap$2.INSTANCE);
        this.b = r4;
        if (com.yy.base.env.l.P == false) goto L13;
        c0 r5 = ServiceManagerProxy.d();     // Catch: Throwable -> L8
        if (r5 == null) goto L14;
        r5.a(o.class, new k(this));     // Catch: Throwable -> L8
        return;
    L14:
        return;
    L8:
        th = move-exception;
        com.yy.base.logger.m.c(this.a, "init setService error", th, new Object[0]);
        return;
    }

    private final HashMap<String, d> AO() {
        return (HashMap) this.c.getValue();
    }

    private final void BO() {
        com.yy.base.logger.m.l(this.a, "handleForLogout", new Object[0]);
        ArrayList r0 = new ArrayList();     // Catch: Exception -> L19
        Iterator<Map.Entry<String, d>> r2 = AO().entrySet().iterator();     // Catch: Exception -> L19
    L5:
        if (r2.hasNext() == false) goto L14;
        Map.Entry<String, d> r3 = r2.next();     // Catch: Exception -> L19
        String r4 = r3.getKey();     // Catch: Exception -> L19
        d r5 = r3.getValue();     // Catch: Exception -> L19
        if (r5.w() == false) goto L5;
        if (r5.u() == false) goto L13;
        AbsExperiment r6 = r5.r();     // Catch: Exception -> L19
        if (r6 == null) goto L13;
        r6.K();     // Catch: Exception -> L19
    L13:
        r5.z();     // Catch: Exception -> L19
        r0.add(r4);     // Catch: Exception -> L19
        goto L5
    L14:
        Iterator r1 = r0.iterator();     // Catch: Exception -> L19
    L15:
        if (r1.hasNext() == false) goto L29;
        String r7 = (String) r1.next();     // Catch: Exception -> L19
        AO().remove(r7);     // Catch: Exception -> L19
        goto L15
    L29:
        return;
    L19:
        com.yy.base.logger.m.d(this.a, "logout, clear experiment cache", new Object[0]);
    }

    private static final void CO(GrowthExperimentController r1, String r2, Message r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$name");
        d r4 = r1.yO(r2);
        if (r4 == null) goto L8;
        AbsExperiment r5 = r1.zO(r4);
        if (r5 == null) goto L9;
        r5.E(r3);
        return;
    L9:
        return;
    }

    private static final o DO(GrowthExperimentController r0, com.yy.framework.core.m r1, c0 r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        return r0;
    }

    private static final void EO(GrowthExperimentController r1, String r2, y r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$name");
        d r4 = r1.yO(r2);
        if (r4 == null) goto L8;
        AbsExperiment r5 = r1.zO(r4);
        if (r5 == null) goto L9;
        r5.G(r3);
        return;
    L9:
        return;
    }

    public static /* synthetic */ o tO(GrowthExperimentController r0, com.yy.framework.core.m r1, c0 r2) {
        return DO(r0, r1, r2);
    }

    public static /* synthetic */ o uO(GrowthExperimentController r0, com.yy.framework.core.m r1, c0 r2) {
        return xO(r0, r1, r2);
    }

    public static /* synthetic */ void vO(GrowthExperimentController r0, String r1, y r2) {
        EO(r0, r1, r2);
    }

    public static /* synthetic */ void wO(GrowthExperimentController r0, String r1, Message r2) {
        CO(r0, r1, r2);
    }

    private static final o xO(GrowthExperimentController r0, com.yy.framework.core.m r1, c0 r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        return r0;
    }

    private final d yO(String r7) {
        d r2 = AO().get(r7);     // Catch: Exception -> L14
        if (r2 != null) goto L11;
        Object r3 = Class.forName(r7, false, Thread.currentThread().getContextClassLoader()).newInstance();     // Catch: Exception -> L14
        if ((r3 instanceof d) == false) goto L8;
        r2 = (d) r3;     // Catch: Exception -> L14
    L9:
        if (r2 == null) goto L11;
        AO().put(r7, r2);     // Catch: Exception -> L14
        goto L11
    L8:
        r2 = null;
    L11:
        if (r2 != null) goto L13;
        com.yy.base.logger.m.w(this.a, "getCreator: " + r7 + " is null", new Object[0]);     // Catch: Exception -> L14
    L13:
        return r2;
    L14:
        e = move-exception;
        com.yy.base.logger.m.c(this.a, "getCreator error", e, new Object[0]);
        return null;
    }

    private final AbsExperiment zO(d r2) {
        AbsExperiment r3 = r2.r();
        if (r3 == null) goto L5;
        GrowthExperimentController r0 = r3.r();
    L7:
        if (Intrinsics.c(r0, this) == true) goto L10;
        if (r3 == null) goto L10;
        r3.N(this);
    L10:
        return r3;
    L5:
        r0 = null;
        goto L7
    }

    public void FO(@NotNull UserGroup r4) {
        Intrinsics.checkNotNullParameter(r4, "userGroup");
        ReportCloseLayerReq r0 = new ReportCloseLayerReq.Builder().group(r4).build();
        r.o().H(r0, new a(this, r4));
    }

    public void GO(@NotNull com.yy.hiyo.proto.callback.k<GetAwardRsp> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        GetAwardReq r0 = new GetAwardReq.Builder().build();
        r.o().H(r0, r3);
    }

    public void HO(long r2, @NotNull List<String> r4, @NotNull List<String> r5, @NotNull List<String> r6, @NotNull com.yy.hiyo.proto.callback.k<GetAutoRefreshTabGamesRes> r7) {
        Intrinsics.checkNotNullParameter(r4, "exposureList");
        Intrinsics.checkNotNullParameter(r5, "clickList");
        Intrinsics.checkNotNullParameter(r6, "originList");
        Intrinsics.checkNotNullParameter(r7, "callback");
        GetAutoRefreshTabGamesReq r3 = new GetAutoRefreshTabGamesReq.Builder().tid(Long.valueOf(r2)).clickedGids(r5).showedGids(r4).originGids(r6).build();
        r.o().H(r3, r7);
    }

    public void IO(@NotNull final com.yy.hiyo.proto.callback.k<GetFloatLayerRsp> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetFloatLayerReq r0 = new GetFloatLayerReq.Builder().build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.act.api.lowactive.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.act.api.lowactive.a) ((com.yy.hiyo.proto.l) r2)).a(r0).a().a(new GrowthExperimentController$requestNewUserPath$1(r4)).a(new GrowthExperimentController$requestNewUserPath$2(r4));
    }

    public void JO(@NotNull com.yy.hiyo.proto.callback.k<ReportLoginRsp> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        ReportLoginReq r0 = new ReportLoginReq.Builder().build();
        r.o().H(r0, r3);
    }

    public void KO(@NotNull com.yy.hiyo.proto.callback.k<net.ihago.act.api.returnusers.ReportLoginRsp> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        net.ihago.act.api.returnusers.ReportLoginReq r0 = new net.ihago.act.api.returnusers.ReportLoginReq.Builder().build();
        r.o().H(r0, r3);
    }

    @Override // com.yy.appbase.growth.o
    public void eN(long r2, @NotNull com.yy.hiyo.proto.callback.k<ReportCloseEventRsp> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        ReportCloseEventReq r3 = new ReportCloseEventReq.Builder().uid(Long.valueOf(r2)).strategy(EStrategy.EStrategy_Social).build();
        r.o().H(r3, r4);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable final Message r5) {
        String r0 = this.a;
        StringBuilder r1 = new StringBuilder();
        r1.append("handleMessage what: ");
        if (r5 == null) goto L5;
        Integer r2 = Integer.valueOf(r5.what);
    L6:
        r1.append(r2);
        com.yy.base.logger.m.b(r0, r1.toString(), new Object[0]);
        if (r5 != null) goto L9;
        return;
    L9:
        Map<String, ? extends Pair<int[], int[]>> r3 = this.b;
        if (r3 == null) goto L17;
        Iterator<Map.Entry<String, ? extends Pair<int[], int[]>>> r4 = r3.entrySet().iterator();
    L13:
        if (r4.hasNext() == false) goto L23;
        Map.Entry<String, ? extends Pair<int[], int[]>> r6 = r4.next();
        final String r7 = r6.getKey();
        Object r8 = r6.getValue().first;
        Intrinsics.checkNotNullExpressionValue(r8, "pair.first");
        if (kotlin.collections.j.z((int[]) r8, r5.what) == false) goto L13;
        u.W(new h(this, r7, r5));
        goto L13
    L23:
        return;
    L17:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@Nullable Message r7) {
        String r0 = this.a;
        StringBuilder r1 = new StringBuilder();
        r1.append("handleMessageSync what: ");
        if (r7 == null) goto L5;
        Integer r3 = Integer.valueOf(r7.what);
    L6:
        r1.append(r3);
        com.yy.base.logger.m.b(r0, r1.toString(), new Object[0]);
        if (r7 != null) goto L9;
        return null;
    L9:
        Map<String, ? extends Pair<int[], int[]>> r2 = this.b;
        if (r2 == null) goto L33;
        Iterator<Map.Entry<String, ? extends Pair<int[], int[]>>> r4 = r2.entrySet().iterator();
        Object r5 = null;
    L13:
        if (r4.hasNext() == false) goto L24;
        Map.Entry<String, ? extends Pair<int[], int[]>> r6 = r4.next();
        String r8 = r6.getKey();
        Object r9 = r6.getValue().first;
        Intrinsics.checkNotNullExpressionValue(r9, "pair.first");
        if (kotlin.collections.j.z((int[]) r9, r7.what) == false) goto L13;
        d r10 = yO(r8);
        if (r10 == null) goto L13;
        AbsExperiment r11 = zO(r10);
        if (r11 == null) goto L21;
        r5 = r11.F(r7);
    L22:
        if (r5 == null) goto L13;
    L21:
        r5 = null;
    L24:
        return r5;
    L33:
        return null;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable final y r5) {
        String r0 = this.a;
        StringBuilder r1 = new StringBuilder();
        r1.append("notify notification: ");
        if (r5 == null) goto L5;
        Integer r2 = Integer.valueOf(r5.a);
    L6:
        r1.append(r2);
        com.yy.base.logger.m.b(r0, r1.toString(), new Object[0]);
        if (r5 != null) goto L9;
        return;
    L9:
        int r3 = r5.a;
        if (r3 != com.yy.framework.core.e.g) goto L18;
        c0 r4 = ServiceManagerProxy.d();     // Catch: Throwable -> L15
        if (r4 == null) goto L20;
        r4.a(o.class, new i(this));     // Catch: Throwable -> L15
    L20:
        Map<String, ? extends Pair<int[], int[]>> r6 = this.b;
        if (r6 == null) goto L28;
        Iterator<Map.Entry<String, ? extends Pair<int[], int[]>>> r7 = r6.entrySet().iterator();
    L24:
        if (r7.hasNext() == false) goto L36;
        Map.Entry<String, ? extends Pair<int[], int[]>> r8 = r7.next();
        final String r9 = r8.getKey();
        Object r10 = r8.getValue().second;
        Intrinsics.checkNotNullExpressionValue(r10, "pair.second");
        if (kotlin.collections.j.z((int[]) r10, r5.a) == false) goto L24;
        u.W(new j(this, r9, r5));
        goto L24
    L36:
        return;
    L28:
        return;
    L15:
        th = move-exception;
        com.yy.base.logger.m.c(this.a, "receive N_SERVICE_INIT_FINISHED, setService error", th, new Object[0]);
        goto L20
    L18:
        if (r3 != com.yy.framework.core.e.r) goto L20;
        com.yy.base.logger.m.l(this.a, "receive logout notify", new Object[0]);
        BO();
        goto L20
    L5:
        r2 = null;
        goto L6
    }
}
