package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.util.Pair;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.p9;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridHorizonModuleData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.room.api.rrec.GetModule4GhpReq;
import net.ihago.room.api.rrec.GetModule4GhpRes;
import net.ihago.room.api.rrec.GhpModuleType;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChannelSpecialDataCenter implements com.yy.framework.core.t, DefaultWindow.a, androidx.lifecycle.u<com.yy.appbase.service.home.b> {

    @NotNull
    public static final a j = null;

    @Nullable
    private static Boolean k;

    @Nullable
    private static Boolean l;

    @NotNull
    private static final kotlin.j<androidx.collection.e<ChannelSpecialDataCenter>> m = null;

    @Nullable
    private static Runnable n;

    @Nullable
    private static Runnable o;

    @NotNull
    private static final kotlin.j<List<WeakReference<LiveChannelSpecialView>>> p = null;

    @NotNull
    private static final kotlin.j<HashMap<String, Integer>> q = null;
    private final long a;

    @Nullable
    private List<ChannelSpecialItemData> b;

    @Nullable
    private x c;

    @Nullable
    private AModuleData d;
    private int f;
    private long g;

    @Nullable
    private Runnable h;

    @Nullable
    private PageType i;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a() {
            f();
        }

        public static /* synthetic */ void b() {
            i();
        }

        public static final /* synthetic */ androidx.collection.e c(a r0) {
            return r0.m();
        }

        private final void d() {
            int r0 = m().q();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L17;
            ChannelSpecialDataCenter r2 = m().r(r1);
            x r3 = ChannelSpecialDataCenter.s(r2);
            if (r3 == null) goto L7;
            LiveChannelSpecialView r4 = r3.b();
        L8:
            if (r4 == null) goto L16;
            if (r4.S3() == true) goto L16;
            r4.T3();
            x r5 = ChannelSpecialDataCenter.s(r2);
            if (r5 == null) goto L16;
            String r6 = r5.a();
            if (r6 == null) goto L16;
            r2.O(r6);
        L16:
            r1 = r1 + 1;
            goto L3
        L7:
            r4 = null;
            goto L8
        }

        private static final void f() {
            ChannelSpecialDataCenter.C(null);
        }

        private final void h(List<LiveChannelSpecialView> r10) {
            if (r10 != null) goto L5;
        L8:
            boolean r2 = true;
        L9:
            if (r2 == false) goto L12;
            d();
            return;
        L12:
            ArrayList r3 = new ArrayList();
            Iterator<T> r11 = r10.iterator();
        L13:
            String r5 = null;
            LiveChannelSpecialView r6 = null;
            r6 = null;
            r6 = null;
            r6 = null;
            r5 = null;
            if (r11.hasNext() == false) goto L34;
            LiveChannelSpecialView r4 = (LiveChannelSpecialView) r11.next();
            ChannelSpecialItemData r7 = r4.getData();
            if (r7 == null) goto L31;
            String r8 = r7.getSpecialCover();
            if (r8 != null) goto L20;
        L23:
            boolean r9 = true;
        L24:
            if (r9 == true) goto L31;
            if (r4.S3() == false) goto L31;
            a r12 = ChannelSpecialDataCenter.j;
            String r13 = r7.roomId;
            Intrinsics.checkNotNullExpressionValue(r13, "data.roomId");
            if (r12.s(r13, new int[]{3}) == true) goto L31;
            r6 = r4;
            goto L31
        L20:
            if (r8.length() == 0) goto L23;
            r9 = false;
        L31:
            if (r6 == null) goto L13;
            r3.add(r6);
            goto L13
        L34:
            if (r3.isEmpty() == true) goto L69;
            LiveChannelSpecialView r14 = (LiveChannelSpecialView) r3.get(com.yy.appbase.abtest.localab.g.i(r3.size()));
            ChannelSpecialItemData r0 = r14.getData();
            if (r0 == null) goto L67;
            ChannelSpecialDataCenter r15 = r0.getDataCenter();
            if (r15 == null) goto L43;
            x r16 = ChannelSpecialDataCenter.s(r15);
            if (r16 == null) goto L43;
            LiveChannelSpecialView r17 = r16.b();
        L44:
            if (r17 != null) goto L46;
        L55:
            ChannelSpecialDataCenter r1 = r0.getDataCenter();
            if (r1 == null) goto L58;
            String r18 = r0.roomId;
            Intrinsics.checkNotNullExpressionValue(r18, "data.roomId");
            r1.S(r14, r18);
        L58:
            if (r17 == null) goto L60;
            r17.T3();
        L60:
            r14.X3();
            return;
        L46:
            if (r3.contains(r17) == false) goto L55;
            if (r17.S3() == false) goto L55;
            r17.X3();
            StringBuilder r19 = new StringBuilder();
            r19.append("findViewAndUpdateSpecialCover use last: ");
            ChannelSpecialDataCenter r20 = r0.getDataCenter();
            if (r20 == null) goto L54;
            x r21 = ChannelSpecialDataCenter.s(r20);
            if (r21 == null) goto L54;
            r5 = r21.a();
        L54:
            r19.append(r5);
            com.yy.base.logger.m.b("ChannelSpecialDataCenter", r19.toString(), new Object[0]);
            return;
        L43:
            r17 = null;
            goto L44
        L67:
            return;
        L69:
            return;
        L5:
            if (r10.isEmpty() == true) goto L8;
            r2 = false;
            goto L9
        }

        private static final void i() {
            ChannelSpecialDataCenter.B(null);
            List<WeakReference<LiveChannelSpecialView>> r0 = ChannelSpecialDataCenter.j.n();
            ArrayList r1 = new ArrayList();
            Iterator<T> r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L8;
            LiveChannelSpecialView r3 = (LiveChannelSpecialView) ((WeakReference) r2.next()).get();
            if (r3 == null) goto L4;
            r1.add(r3);
            goto L4
        L8:
            ChannelSpecialDataCenter.j.h(r1);
        }

        private final com.yy.appbase.abtest.i k() {
            return com.yy.appbase.abtest.newab.a.f;
        }

        private final HashMap<String, Integer> l() {
            return (HashMap) ChannelSpecialDataCenter.r().getValue();
        }

        private final androidx.collection.e<ChannelSpecialDataCenter> m() {
            return (androidx.collection.e) ChannelSpecialDataCenter.t().getValue();
        }

        private final List<WeakReference<LiveChannelSpecialView>> n() {
            return (List) ChannelSpecialDataCenter.y().getValue();
        }

        private final void p(RecyclerView r7) {
            RecyclerView.m r0 = r7.getLayoutManager();
            if ((r0 instanceof LinearLayoutManager) == false) goto L22;
            LinearLayoutManager r1 = (LinearLayoutManager) r0;
            int r2 = r1.findFirstVisibleItemPosition();
            int r3 = r1.findLastVisibleItemPosition();
            ArrayList r4 = null;
            if (r2 > r3) goto L19;
            int r5 = r2;
        L7:
            RecyclerView.a0 r6 = r7.findViewHolderForAdapterPosition(r5);
            if ((r6 instanceof com.yy.hiyo.gamelist.home.adapter.module.horizon.c) == false) goto L11;
            p(((com.yy.hiyo.gamelist.home.adapter.module.horizon.c) r6).Q());
        L17:
            if (r5 == r3) goto L19;
            r5 = r5 + 1;
            goto L7
        L11:
            if ((r6 instanceof com.yy.hiyo.gamelist.home.adapter.item.room.a) == false) goto L17;
            View r8 = ((com.yy.hiyo.gamelist.home.adapter.item.room.a) r6).itemView;
            if ((r8 instanceof LiveChannelSpecialView) == false) goto L17;
            if (r4 != null) goto L16;
            r4 = new ArrayList((r3 - r2) + 1);
        L16:
            r4.add(r8);
        L19:
            h(r4);
            return;
        }

        private final boolean r(boolean r3) {
            if (r3 == false) goto L14;
            if (ChannelSpecialDataCenter.v() != null) goto L9;
            com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_GUIDE_BLACK_DEVICES_CONFIG);
            if ((r4 instanceof p9) == false) goto L9;
            ChannelSpecialDataCenter.A(Boolean.valueOf(((p9) r4).b(true)));
        L9:
            Boolean r5 = ChannelSpecialDataCenter.v();
            if (r5 != null) goto L12;
            return false;
        L12:
            return r5.booleanValue();
        L14:
            if (ChannelSpecialDataCenter.u() != null) goto L18;
            com.yy.appbase.unifyconfig.config.a r6 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_GUIDE_BLACK_DEVICES_CONFIG);
            if ((r6 instanceof p9) == false) goto L18;
            ChannelSpecialDataCenter.z(Boolean.valueOf(((p9) r6).b(false)));
        L18:
            Boolean r7 = ChannelSpecialDataCenter.u();
            if (r7 != null) goto L21;
            return false;
        L21:
            return r7.booleanValue();
        }

        public final void e(@NotNull RecyclerView r4) {
            Intrinsics.checkNotNullParameter(r4, "recyclerView");
            if (u() == true) goto L5;
            return;
        L5:
            StringBuilder r0 = new StringBuilder();
            r0.append("findItemAndUpdateSpecialCover scrollCoverTask is null: ");
            if (ChannelSpecialDataCenter.x() != null) goto L8;
            boolean r1 = true;
        L9:
            r0.append(r1);
            com.yy.base.logger.m.b("ChannelSpecialDataCenter", r0.toString(), new Object[0]);
            if (ChannelSpecialDataCenter.x() != null) goto L16;
            ChannelSpecialDataCenter.C(new g());
            Runnable r2 = ChannelSpecialDataCenter.x();
            if (r2 == null) goto L14;
            com.yy.base.taskexecutor.u.X(r2, 200);
        L14:
            p(r4);
            return;
        L16:
            return;
        L8:
            r1 = false;
            goto L9
        }

        public final void g(@NotNull LiveChannelSpecialView r4) {
            Intrinsics.checkNotNullParameter(r4, "view");
            if (u() == true) goto L5;
            return;
        L5:
            StringBuilder r0 = new StringBuilder();
            r0.append("findViewAndUpdateSpecialCover initCoverTask is null: ");
            if (ChannelSpecialDataCenter.w() != null) goto L8;
            boolean r1 = true;
        L9:
            r0.append(r1);
            com.yy.base.logger.m.b("ChannelSpecialDataCenter", r0.toString(), new Object[0]);
            if (ChannelSpecialDataCenter.w() != null) goto L14;
            n().clear();
            ChannelSpecialDataCenter.B(new h());
            Runnable r2 = ChannelSpecialDataCenter.w();
            if (r2 == null) goto L14;
            com.yy.base.taskexecutor.u.X(r2, 200);
        L14:
            n().add(new WeakReference(r4));
            return;
        L8:
            r1 = false;
            goto L9
        }

        @NotNull
        public final ChannelSpecialDataCenter j(long r2) {
            ChannelSpecialDataCenter r0 = m().i(r2);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new ChannelSpecialDataCenter(r2);
        }

        public final int o() {
            com.yy.appbase.abtest.i r0 = k();
            if (Intrinsics.c(r0, com.yy.appbase.abtest.newab.a.f) == false) goto L8;
            if (r(true) == false) goto L15;
        L12:
            return 0;
        L15:
            return 1;
        L8:
            if (Intrinsics.c(r0, com.yy.appbase.abtest.newab.a.g) == false) goto L12;
            if (r(false) == true) goto L12;
            return 2;
        }

        public final boolean q() {
            Iterator<Map.Entry<String, Integer>> r0 = l().entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L9;
            Map.Entry<String, Integer> r1 = r0.next();
            String r2 = r1.getKey();
            if (r1.getValue().intValue() != 2) goto L4;
            return true;
        L9:
            return false;
        }

        public final boolean s(@NotNull String r2, @NotNull int... r3) {
            Intrinsics.checkNotNullParameter(r2, "roomId");
            Intrinsics.checkNotNullParameter(r3, "states");
            Integer r4 = l().get(r2);
            if (r4 != null) goto L6;
            r4 = 0;
        L6:
            return kotlin.collections.j.z(r3, r4.intValue());
        }

        public final void t(@NotNull String r4, int r5, @NotNull int... r6) {
            Intrinsics.checkNotNullParameter(r4, "roomId");
            Intrinsics.checkNotNullParameter(r6, "ifState");
            Integer r0 = l().get(r4);
            boolean r1 = false;
            if (r0 != null) goto L5;
            r0 = 0;
        L5:
            int r2 = r0.intValue();
            if (r6.length != 0) goto L8;
            r1 = true;
        L8:
            if (r1 == false) goto L10;
        L11:
            if (r5 == 0) goto L13;
            Integer r7 = Integer.valueOf(r5);
            l().put(r4, r7);
            return;
        L13:
            l().remove(r4);
            return;
        L10:
            if (kotlin.collections.j.z(r6, r2) == true) goto L11;
        }

        public final boolean u() {
            if (o() == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetModule4GhpRes> {
        final /* synthetic */ com.yy.appbase.callback.b<List<RoomTabItem>> g;

        b(com.yy.appbase.callback.b<List<RoomTabItem>> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetModule4GhpRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            this.g.W8(r4, r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetModule4GhpRes) r1, r2, r4);
        }

        public void x(@NotNull GetModule4GhpRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            Intrinsics.checkNotNullParameter(r6, "msgTip");
            super.w(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L5;
            this.g.O1(r3.channels, new Object[0]);
            return;
        L5:
            this.g.W8((int) r4, r6, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<List<? extends RoomTabItem>> {
        final /* synthetic */ ChannelSpecialDataCenter a;

        c(ChannelSpecialDataCenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends RoomTabItem> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("ChannelSpecialDataCenter", "requestChannelList error: " + r2 + ", msg: " + r3, new Object[0]);
            ChannelSpecialDataCenter.D(this.a, null);
        }

        public void a(@Nullable List<RoomTabItem> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            StringBuilder r5 = new StringBuilder();
            r5.append("requestChannelList onSuccess: ");
            if (r3 == null) goto L5;
            Integer r0 = Integer.valueOf(r3.size());
        L6:
            r5.append(r0);
            r5.append(", tid: ");
            r5.append(this.a.J());
            com.yy.base.logger.m.b("ChannelSpecialDataCenter", r5.toString(), new Object[0]);
            ChannelSpecialDataCenter r6 = this.a;
            if (r3 == null) goto L12;
            List r1 = new ArrayList(kotlin.collections.r.w(r3, 10));
            Iterator<T> r7 = r3.iterator();
        L10:
            if (r7.hasNext() == false) goto L13;
            r1.add(ChannelSpecialDataCenter.E(r6, (RoomTabItem) r7.next()));
        L13:
            ChannelSpecialDataCenter.F(r6, r1);
            return;
        L12:
            r1 = kotlin.collections.r.m();
            goto L13
        L5:
            r0 = null;
            goto L6
        }
    }

    static {
        j = new a(null);
        m = kotlin.k.b(ChannelSpecialDataCenter$Companion$mDataCenterArray$2.INSTANCE);
        p = kotlin.k.b(ChannelSpecialDataCenter$Companion$sDelayShowList$2.INSTANCE);
        q = kotlin.k.b(ChannelSpecialDataCenter$Companion$mCoverStateMap$2.INSTANCE);
    }

    public ChannelSpecialDataCenter(long r4) {
        this.a = r4;
        z.i().p(v2.i, this);
        z.i().p(com.yy.framework.core.e.p, this);
        z.i().p(com.yy.appbase.notify.a.I, this);
        z.i().p(com.yy.appbase.notify.a.H, this);
        z.i().p(com.yy.framework.core.e.e, this);
        DefaultWindow.addGlobalMonitor(this);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.d(com.yy.appbase.service.home.a.class, new f(this));
    L5:
        a.c(j).m(r4, this);
    }

    public static final /* synthetic */ void A(Boolean r0) {
        k = r0;
    }

    public static final /* synthetic */ void B(Runnable r0) {
        o = r0;
    }

    public static final /* synthetic */ void C(Runnable r0) {
        n = r0;
    }

    public static final /* synthetic */ void D(ChannelSpecialDataCenter r0, Runnable r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ ChannelSpecialItemData E(ChannelSpecialDataCenter r0, RoomTabItem r1) {
        return r0.T(r1);
    }

    public static final /* synthetic */ void F(ChannelSpecialDataCenter r0, List r1) {
        r0.V(r1);
    }

    private final void G(int r6, long r7, com.yy.appbase.callback.b<List<RoomTabItem>> r9) {
        com.yy.location.e r0 = com.yy.location.d.f(true);
        double r1 = 0.0d;
        if (r0 == null) goto L5;
        r1 = r0.e();
        double r3 = r0.f();
    L6:
        com.yy.hiyo.proto.r.o().M(new GetModule4GhpReq.Builder().module_type(Integer.valueOf(r6)).latitude(Double.valueOf(r1)).longitude(Double.valueOf(r3)).limit(Long.valueOf(r7)).build(), new b(r9));
        return;
    L5:
        r3 = 0.0d;
        goto L6
    }

    private static final void K(ChannelSpecialDataCenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        x r2 = r1.c;
        if (r2 == null) goto L8;
        LiveChannelSpecialView r3 = r2.b();
        if (r3 == null) goto L9;
        r3.X3();
        return;
    L9:
        return;
    }

    private static final void L(ChannelSpecialDataCenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        x r2 = r1.c;
        if (r2 == null) goto L8;
        LiveChannelSpecialView r3 = r2.b();
        if (r3 == null) goto L9;
        r3.X3();
        return;
    L9:
        return;
    }

    private static final void M(ChannelSpecialDataCenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        x r2 = r1.c;
        if (r2 == null) goto L8;
        LiveChannelSpecialView r3 = r2.b();
        if (r3 == null) goto L9;
        r3.X3();
        return;
    L9:
        return;
    }

    private final void P() {
        com.yy.base.logger.m.l("ChannelSpecialDataCenter", "requestChannelList moduleType: " + this.f + ", limit: " + this.g, new Object[0]);
        if (this.f != GhpModuleType.GHP_MODULE_TYPE_NONE.getValue()) goto L5;
    L19:
        com.yy.base.logger.m.w("ChannelSpecialDataCenter", "requestChannel fail, param is wrong", new Object[0]);
        return;
    L5:
        if (this.g <= 0) goto L19;
        if (this.h != null) goto L14;
        Runnable r0 = new e(this);
        this.h = r0;
        com.yy.base.taskexecutor.u.X(r0, 3000);
        G(this.f, this.g, new c(this));     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("ChannelSpecialDataCenter", "requestChannelList error", e, new Object[0]);
        return;
    L14:
        com.yy.base.logger.m.l("ChannelSpecialDataCenter", "requestChannelList ignore, 刚刚请求过，不能频繁请求", new Object[0]);
        List<ChannelSpecialItemData> r1 = this.b;
        if (r1 != null) goto L17;
        r1 = kotlin.collections.r.m();
    L17:
        V(r1);
    }

    private final void Q(String r6) {
        if (r6 != null) goto L33;
    L10:
        boolean r1 = true;
    L11:
        if (r1 == false) goto L13;
    L12:
        P();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("ChannelSpecialDataCenter", "requestChannelList error", e, new Object[0]);
        return;
    L13:
        AModuleData r2 = this.d;     // Catch: Exception -> L8
        Object r3 = null;
        if (r2 == null) goto L16;
        List<AItemData> r4 = r2.itemList;     // Catch: Exception -> L8
    L18:
        if ((r4 instanceof List) == true) goto L21;
        r4 = null;
    L21:
        if (r4 == null) goto L29;
        Iterator<T> r5 = r4.iterator();     // Catch: Exception -> L8
    L24:
        if (r5.hasNext() == false) goto L28;
        Object r7 = r5.next();     // Catch: Exception -> L8
        if (Intrinsics.c(((ChannelSpecialItemData) r7).roomId, r6) == false) goto L24;
        r3 = r7;
    L28:
        r3 = (ChannelSpecialItemData) r3;     // Catch: Exception -> L8
    L29:
        if (r3 != null) goto L12;
        return;
    L16:
        r4 = null;
        goto L18
    L33:
        if (r6.length() == 0) goto L10;
        r1 = false;
        goto L11
    }

    private static final void R(ChannelSpecialDataCenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h = null;
    }

    private final ChannelSpecialItemData T(RoomTabItem r5) {
        ChannelSpecialItemData r0 = new ChannelSpecialItemData();
        r0.roomId = r5.id;
        r0.setTabId(this.a);
        boolean r3 = true;
        if (this.f != GhpModuleType.GHP_MODULE_TYPE_Live.getValue()) goto L5;
        r0.setLive(true);
    L5:
        Long r1 = r5.owner;
        Intrinsics.checkNotNullExpressionValue(r1, "sourceItem.owner");
        r0.ownerUid = r1.longValue();
        r0.setOwnerSex((int) r5.sex.longValue());
        r0.tagId = String.valueOf(r5.content_tag_id);
        r0.setTagContent(r5.content_tag_name);
        Integer r2 = r5.card_label_icon;
        Intrinsics.checkNotNullExpressionValue(r2, "sourceItem.card_label_icon");
        r0.setLabelId(r2.intValue());
        r0.setLabelContent(r5.card_label_msg);
        Long r4 = r5.player_num;
        Intrinsics.checkNotNullExpressionValue(r4, "sourceItem.player_num");
        r0.playNum = r4.longValue();
        r0.name = r5.name;
        if (r0.isLive() == false) goto L24;
        String r6 = r5.video_cover;
        if (r6 != null) goto L10;
    L13:
        boolean r7 = true;
    L14:
        if (r7 == true) goto L16;
        String r8 = r5.video_cover;
    L36:
        r0.avatar = r8;
        r0.pluginType = r5.plugin_type.intValue();
        Boolean r9 = r5.is_followed;
        Intrinsics.checkNotNullExpressionValue(r9, "sourceItem.is_followed");
        r0.isFollow = r9.booleanValue();
        r0.entranceIconText = r5.entrance_icon_msg;
        r0.entranceIconUrl = r5.entrance_icon_url;
        r0.moduleData = this.d;
        r0.contentId = r5.id;
        r0.setMiddleWare(r5.middleware_info);
        r0.setVideoCover(r5.cover_video);
        if (r0.isLive() == false) goto L39;
        r0.setDataCenter(this);
    L39:
        return r0;
    L16:
        String r10 = r5.anchor_avatar;
        if (r10 != null) goto L19;
    L22:
        if (r3 == false) goto L34;
    L35:
        r8 = r5.url;
    L34:
        r8 = r5.anchor_avatar;
        goto L36
    L19:
        if (r10.length() == 0) goto L22;
        r3 = false;
        goto L22
    L10:
        if (r6.length() == 0) goto L13;
        r7 = false;
        goto L14
    L24:
        String r11 = r5.anchor_avatar;
        if (r11 != null) goto L27;
    L30:
        if (r3 == true) goto L35;
        Boolean r12 = r5.pking;
        Intrinsics.checkNotNullExpressionValue(r12, "sourceItem.pking");
        if (r12.booleanValue() == false) goto L34;
    L27:
        if (r11.length() == 0) goto L30;
        r3 = false;
        goto L30
    }

    private final void V(List<ChannelSpecialItemData> r9) {
        int r0 = 0;
        if (r9 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L19;
        AModuleData r3 = this.d;
        if ((r3 instanceof GridHorizonModuleData) == false) goto L19;
        if (r9.size() >= this.g) goto L19;
        GridHorizonModuleData r4 = (GridHorizonModuleData) r3;
        r4.setColumn(Math.min((int) Math.ceil(((double) r9.size()) / ((double) r4.getRow())), r4.getColumn()));
        if (r4.getRow() != 2) goto L19;
        if (r9.size() > 1) goto L19;
        r4.setRow(1);
    L19:
        if (r9 == null) goto L27;
        Iterator<T> r1 = r9.iterator();
    L22:
        if (r1.hasNext() == false) goto L27;
        Object r5 = r1.next();
        int r6 = r0 + 1;
        if (r0 >= 0) goto L26;
        kotlin.collections.r.v();
    L26:
        ((ChannelSpecialItemData) r5).itemIndex = r6;
        r0 = r6;
    L27:
        this.b = r9;
        AModuleData r7 = this.d;
        if (r7 == null) goto L34;
        r7.replaceItemList(r9);
        r7.notifyItemDataChange();
        return;
    L34:
        return;
    L5:
        if (r9.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    public static /* synthetic */ void a(ChannelSpecialDataCenter r0) {
        R(r0);
    }

    public static /* synthetic */ void g(ChannelSpecialDataCenter r0, com.yy.appbase.service.home.a r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void j(ChannelSpecialDataCenter r0) {
        K(r0);
    }

    public static /* synthetic */ void k(ChannelSpecialDataCenter r0) {
        L(r0);
    }

    public static /* synthetic */ void m(ChannelSpecialDataCenter r0) {
        M(r0);
    }

    private static final void o(ChannelSpecialDataCenter r1, com.yy.appbase.service.home.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i = r2.Ta();
        r2.Kh().k(r1);
    }

    public static final /* synthetic */ kotlin.j r() {
        return q;
    }

    public static final /* synthetic */ x s(ChannelSpecialDataCenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ kotlin.j t() {
        return m;
    }

    public static final /* synthetic */ Boolean u() {
        return l;
    }

    public static final /* synthetic */ Boolean v() {
        return k;
    }

    public static final /* synthetic */ Runnable w() {
        return o;
    }

    public static final /* synthetic */ Runnable x() {
        return n;
    }

    public static final /* synthetic */ kotlin.j y() {
        return p;
    }

    public static final /* synthetic */ void z(Boolean r0) {
        l = r0;
    }

    @Nullable
    public final String H() {
        x r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a();
    }

    @Nullable
    public final LiveChannelSpecialView I() {
        x r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b();
    }

    public final long J() {
        return this.a;
    }

    public void N(@Nullable com.yy.appbase.service.home.b r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (this.i == r3.getType()) goto L20;
        PageType r4 = r3.getType();
        this.i = r4;
        PageType r0 = PageType.PLAY;
        if (r4 == r0) goto L12;
        x r5 = this.c;
        if (r5 == null) goto L21;
        LiveChannelSpecialView r6 = r5.b();
        if (r6 == null) goto L22;
        r6.T3();
        return;
    L22:
        return;
    L21:
        return;
    L12:
        if (r4 != r0) goto L24;
        x r7 = this.c;
        if (r7 == null) goto L25;
        LiveChannelSpecialView r8 = r7.b();
        if (r8 == null) goto L26;
        r8.X3();
        return;
    L26:
        return;
    L25:
        return;
    L24:
        return;
    }

    public final void O(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        x r0 = this.c;
        if (r0 == null) goto L5;
        String r1 = r0.a();
    L7:
        if (Intrinsics.c(r1, r3) == false) goto L10;
        this.c = null;
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void S(@NotNull LiveChannelSpecialView r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "roomId");
        x r0 = new x();
        r0.c(r3);
        r0.d(j.o());
        r0.e(new WeakReference(r2));
        this.c = r0;
    }

    public final void U(@NotNull AModuleData r3, int r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "moduleData");
        List<AItemData> r1 = null;
        if (this.f == r4) goto L10;
        AModuleData r0 = this.d;
        if (r0 == null) goto L10;
        if (r0 == null) goto L8;
        List<AItemData> r2 = r0.itemList;
    L9:
        r3.replaceItemList(r2);
        goto L10
    L8:
        r2 = null;
    L10:
        this.d = r3;
        this.f = r4;
        this.g = r5;
        if (r3 == null) goto L13;
        r1 = r3.itemList;
    L13:
        if (r1 != null) goto L15;
    L18:
        boolean r6 = true;
    L19:
        if (r6 == false) goto L22;
        P();
        return;
    L22:
        return;
    L15:
        if (r1.isEmpty() == true) goto L18;
        r6 = false;
        goto L19
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void b(AbstractWindow r1) {
        com.yy.framework.core.ui.q.c(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void c(AbstractWindow r1) {
        com.yy.framework.core.ui.q.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
        com.yy.framework.core.ui.q.g(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public void e(@Nullable DefaultWindow r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onShown window: ");
        String r1 = null;
        if (r5 == null) goto L5;
        String r2 = r5.getName();
    L6:
        r0.append(r2);
        com.yy.base.logger.m.b("ChannelSpecialDataCenter", r0.toString(), new Object[0]);
        if (r5 == null) goto L9;
        String r3 = r5.getName();
    L11:
        if (com.yy.appbase.constant.b.c(r3) == true) goto L17;
        x r6 = this.c;
        if (r6 == null) goto L29;
        LiveChannelSpecialView r7 = r6.b();
        if (r7 == null) goto L30;
        r7.T3();
        return;
    L30:
        return;
    L29:
        return;
    L17:
        if (r5 == null) goto L20;
        r1 = r5.getName();
    L20:
        if (com.yy.appbase.constant.b.c(r1) == true) goto L22;
        return;
    L22:
        if (this.i != PageType.PLAY) goto L33;
        x r8 = this.c;
        if (r8 == null) goto L34;
        LiveChannelSpecialView r9 = r8.b();
        if (r9 == null) goto L35;
        r9.X3();
        return;
    L35:
        return;
    L34:
        return;
    L33:
        return;
    L9:
        r3 = null;
        goto L11
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void f(DefaultWindow r1) {
        com.yy.framework.core.ui.q.f(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void h(AbstractWindow r1) {
        com.yy.framework.core.ui.q.e(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void i(AbstractWindow r1) {
        com.yy.framework.core.ui.q.h(this, r1);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void l(DefaultWindow r1) {
        com.yy.framework.core.ui.q.k(this, r1);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void n(DefaultWindow r1) {
        com.yy.framework.core.ui.q.d(this, r1);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r8) {
        List<AItemData> r0 = null;
        Long r1 = null;
        if (r8 == null) goto L5;
        Integer r2 = Integer.valueOf(r8.a);
    L6:
        int r3 = v2.i;
        boolean r4 = true;
        if (r2 != null) goto L10;
    L46:
        int r5 = com.yy.framework.core.e.p;
        if (r2 != null) goto L50;
    L63:
        int r6 = com.yy.appbase.notify.a.H;
        if (r2 != null) goto L67;
    L72:
        int r7 = com.yy.appbase.notify.a.I;
        if (r2 != null) goto L76;
    L80:
        int r9 = com.yy.framework.core.e.e;
        if (r2 != null) goto L84;
        return;
    L84:
        if (r2.intValue() == r9) goto L86;
        return;
    L86:
        if ((r8.b instanceof Boolean) == false) goto L98;
        Runnable r10 = new d(this);
    L71:
        com.yy.base.taskexecutor.u.W(r10);
        return;
    L98:
        return;
    L76:
        if (r2.intValue() != r7) goto L80;
        Object r11 = r8.b;
        if ((r11 instanceof String) == false) goto L96;
        j.t((String) r11, 0, new int[]{2});
        r10 = new com.yy.hiyo.gamelist.home.adapter.item.room.c(this);
        goto L71
    L96:
        return;
    L67:
        if (r2.intValue() != r6) goto L72;
        Object r12 = r8.b;
        if ((r12 instanceof String) == false) goto L94;
        j.t((String) r12, 2, new int[]{0, 1});
        r10 = new com.yy.hiyo.gamelist.home.adapter.item.room.b(this);
        goto L71
    L94:
        return;
    L50:
        if (r2.intValue() != r5) goto L63;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L91;
        AModuleData r13 = this.d;
        if (r13 == null) goto L56;
        r0 = r13.itemList;
    L56:
        if (r0 != null) goto L58;
    L61:
        if (r4 == false) goto L92;
        P();
        return;
    L92:
        return;
    L58:
        if (r0.isEmpty() == true) goto L61;
        r4 = false;
        goto L61
    L91:
        return;
    L10:
        if (r2.intValue() != r3) goto L46;
        Object r14 = r8.b;
        if ((r14 instanceof Pair) == false) goto L88;
        Pair r15 = (Pair) r14;
        Object r16 = r15.first;
        if ((r16 instanceof String) == false) goto L16;
        String r17 = (String) r16;
    L17:
        Object r18 = r15.second;
        if ((r18 instanceof Long) == false) goto L20;
        r1 = (Long) r18;
    L20:
        if (r1 == null) goto L22;
        long r19 = r1.longValue();
    L23:
        int r20 = (int) r19;
        com.yy.base.logger.m.l("ChannelSpecialDataCenter", "onNotify REQUEST_ENTER_CHANNEL_RESULT code: " + r20 + ", roomId: " + r17, new Object[0]);
        if (r17 != null) goto L26;
    L29:
        if (r4 == false) goto L32;
        return;
    L32:
        if (r20 != ECode.ONLINE_LIMIT.getValue()) goto L34;
    L45:
        Q(r17);
        return;
    L34:
        if (r20 == ECode.LOCKED.getValue()) goto L45;
        if (r20 == ECode.KICK_OFF_FROZE.getValue()) goto L45;
        if (r20 == ECode.CHANNEL_NOT_EXISTS.getValue()) goto L45;
        if (r20 == ECode.OWNER_NO_IN_ROOM.getValue()) goto L45;
        if (r20 == ECode.ONLY_ARROW_MEMBER_ENTER.getValue()) goto L45;
        if (r20 == ECode.BLACK_LIST_NOT_ALLOW.getValue()) goto L45;
        return;
    L26:
        if (r17.length() == 0) goto L29;
        r4 = false;
        goto L29
    L22:
        r19 = 0;
        goto L23
    L16:
        r17 = null;
        goto L17
    L88:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.service.home.b r1) {
        N(r1);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void p(DefaultWindow r1) {
        com.yy.framework.core.ui.q.b(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void q(AbstractWindow r1) {
        com.yy.framework.core.ui.q.j(this, r1);
    }
}
