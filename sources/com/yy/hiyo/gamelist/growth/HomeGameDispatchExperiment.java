package com.yy.hiyo.gamelist.growth;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.GrowthExperimentController;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridHorizonModuleData;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.GetAutoRefreshTabGamesRes;
import net.ihago.rec.srv.home.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class HomeGameDispatchExperiment extends AbsExperiment {

    @NotNull
    public static final a w = null;

    @Nullable
    private GridHorizonModuleData l;

    @Nullable
    private com.yy.appbase.growth.m m;

    @NotNull
    private final Set<String> n;

    @NotNull
    private final List<String> o;
    private int p;
    private boolean q;
    private boolean r;
    private long s;

    @NotNull
    private Set<String> t;

    @NotNull
    private Set<String> u;

    @Nullable
    private String v;

    @GrowthExperimentCreator
    public static final class HomeGameDispatchExperimentCreator extends com.yy.appbase.growth.d {
        public HomeGameDispatchExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new HomeGameDispatchExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.k<GetAutoRefreshTabGamesRes> {
        final /* synthetic */ HomeGameDispatchExperiment g;

        b(HomeGameDispatchExperiment r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(GetAutoRefreshTabGamesRes r0) {
            z(r0);
        }

        private static final void z(GetAutoRefreshTabGamesRes r2) {
            Intrinsics.checkNotNullParameter(r2, "$res");
            List<Item> r3 = r2.Items;
            Intrinsics.checkNotNullExpressionValue(r3, "res.Items");
            ArrayList r0 = new ArrayList(r.w(r3, 10));
            Iterator<T> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            r0.add(((Item) r4.next()).ItemID);
            goto L4
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetAutoRefreshTabGamesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            com.yy.base.logger.m.d("HomeGameDispatchExperiment", "requestHomeGameDispatch reason: " + r3 + ", code: " + r4, new Object[0]);
            HomeGameDispatchExperiment.V(this.g, false);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetAutoRefreshTabGamesRes) r1, r2, r4);
        }

        public void y(@NotNull final GetAutoRefreshTabGamesRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            if (q(r5) == false) goto L17;
            HomeGameDispatchExperiment.U(this.g);
            GridHorizonModuleData r6 = HomeGameDispatchExperiment.T(this.g);
            if (r6 == null) goto L7;
            Long r8 = Long.valueOf(r6.tabId);
        L9:
            if (Intrinsics.c(r8, r4.TID) == false) goto L16;
            com.yy.appbase.growth.m r9 = HomeGameDispatchExperiment.S(this.g);
            if (r9 == null) goto L14;
            com.yy.hiyo.gamelist.growth.b r10 = new com.yy.hiyo.gamelist.growth.b();
            r10.c(HomeGameDispatchExperiment.T(this.g));
            r10.d(r4);
            r9.u(r10);
        L14:
            if (com.yy.base.g.f == false) goto L18;
            u.q(new com.yy.hiyo.gamelist.growth.a(r4));
        L18:
            HomeGameDispatchExperiment.V(this.g, false);
            return;
        L16:
            com.yy.base.logger.m.d("HomeGameDispatchExperiment", "requestHomeGameDispatch response ignore, tid: " + r4.TID + " not correct", new Object[0]);
            goto L18
        L7:
            r8 = null;
            goto L9
        L17:
            com.yy.base.logger.m.d("HomeGameDispatchExperiment", "requestHomeGameDispatch reason: " + r7 + ", code: " + r5, new Object[0]);
            goto L18
        }
    }

    static {
        w = new a(null);
    }

    public HomeGameDispatchExperiment() {
        this.n = new LinkedHashSet();
        this.o = new ArrayList();
        this.r = true;
        this.t = new LinkedHashSet();
        this.u = new LinkedHashSet();
        m("HomeGameDispatchExperiment");
    }

    public static final /* synthetic */ com.yy.appbase.growth.m S(HomeGameDispatchExperiment r0) {
        return r0.m;
    }

    public static final /* synthetic */ GridHorizonModuleData T(HomeGameDispatchExperiment r0) {
        return r0.l;
    }

    public static final /* synthetic */ void U(HomeGameDispatchExperiment r0) {
        r0.W();
    }

    public static final /* synthetic */ void V(HomeGameDispatchExperiment r0, boolean r1) {
        r0.q = r1;
    }

    private final void W() {
        if (this.s != 0) goto L31;
        this.s = com.yy.appbase.account.a.a().getLong("home_game_dispatch_time", 0);
        String r8 = com.yy.appbase.account.a.a().getString("home_game_dispatch_click", null);
        boolean r0 = true;
        if (r8 != null) goto L7;
    L10:
        boolean r5 = true;
    L12:
        if (r5 == true) goto L14;
        List r6 = kotlin.text.h.J0(r8, new String[]{","}, false, 0, 6, null);
        this.t.addAll(r6);
    L14:
        String r9 = com.yy.appbase.account.a.a().getString("home_game_exposure_last", null);
        if (r9 != null) goto L17;
    L20:
        boolean r7 = true;
    L21:
        if (r7 == true) goto L23;
        List r10 = kotlin.text.h.J0(r9, new String[]{","}, false, 0, 6, null);
        this.n.addAll(r10);
    L23:
        String r11 = com.yy.appbase.account.a.a().getString("home_game_origin_last", null);
        if (r11 != null) goto L26;
    L29:
        if (r0 == true) goto L31;
        List r1 = kotlin.text.h.J0(r11, new String[]{","}, false, 0, 6, null);
        this.u.addAll(r1);
        goto L31
    L26:
        if (r11.length() == 0) goto L29;
        r0 = false;
        goto L29
    L17:
        if (r9.length() == 0) goto L20;
        r7 = false;
        goto L21
    L7:
        if (r8.length() == 0) goto L10;
        r5 = false;
    L31:
        Calendar r2 = Calendar.getInstance();
        if (com.yy.base.utils.m.s(r2, this.s) == true) goto L34;
        this.s = r2.getTimeInMillis();
        com.yy.appbase.account.a.a().putLong("home_game_dispatch_time", this.s);
        this.t.clear();
        com.yy.appbase.account.a.a().putString("home_game_dispatch_click", "");
        this.n.clear();
        com.yy.appbase.account.a.a().putString("home_game_exposure_last", "");
    L34:
        this.p = 0;
        this.o.clear();
    }

    private final void X(boolean r8) {
        if (this.q == false) goto L5;
        return;
    L5:
        if (this.l != null) goto L8;
        return;
    L8:
        if (r8 == false) goto L10;
    L9:
        this.q = true;
    L19:
        if (this.q == false) goto L35;
        List<String> r3 = r.U0(this.n);
        List<String> r4 = r.U0(this.t);
        List<String> r5 = r.U0(this.u);
        GrowthExperimentController r0 = r();
        if (r0 == null) goto L27;
        GridHorizonModuleData r9 = this.l;
        if (r9 == null) goto L25;
        long r1 = r9.tabId;
    L26:
        r0.HO(r1, r3, r4, r5, new b(this));
        goto L27
    L25:
        r1 = 0;
    L27:
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "game_refresh");
        GridHorizonModuleData r2 = this.l;
        if (r2 == null) goto L31;
        String r6 = Long.valueOf(r2.tabId).toString();
        if (r6 == null) goto L31;
    L32:
        com.yy.yylite.commonbase.hiido.i.O(r10.p("number_module_id", r6));
        return;
    L31:
        r6 = "";
        goto L32
    L35:
        return;
    L10:
        h5.p r11 = e().a().m();
        if (this.o.size() >= r11.a()) goto L9;
        if (this.o.isEmpty() == false) goto L19;
        if (this.p < r11.b()) goto L19;
        goto L9
    }

    static /* synthetic */ void Y(HomeGameDispatchExperiment r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.X(r1);
    }

    private final void Z(Message r10) {
        Object r0 = r10.obj;
        String r2 = null;
        if ((r0 instanceof CommonGameCardItemData) == false) goto L5;
        CommonGameCardItemData r1 = (CommonGameCardItemData) r0;
    L7:
        if (r1 == null) goto L26;
        AModuleData r11 = r1.moduleData;
        if (r11 != null) goto L11;
    L22:
        StringBuilder r3 = new StringBuilder();
        r3.append("handleClick ignore, moduleData is not correct: ");
        if (r11 == null) goto L25;
        r2 = r11.getClass().getName();
    L25:
        r3.append(r2);
        com.yy.base.logger.m.b("HomeGameDispatchExperiment", r3.toString(), new Object[0]);
        return;
    L11:
        if (Intrinsics.c(r11, this.l) == false) goto L22;
        GridHorizonModuleData r4 = this.l;
        if (r4 != null) goto L15;
    L17:
        boolean r5 = false;
    L18:
        if (r5 == false) goto L22;
        if (this.o.contains(r1.getGid()) == true) goto L31;
        this.v = r1.getGid();
        return;
    L31:
        return;
    L15:
        if (r11.tabId != r4.tabId) goto L17;
        r5 = true;
        goto L18
    L26:
        StringBuilder r6 = new StringBuilder();
        r6.append("handleClick ignore, itemData is not correct: ");
        Object r12 = r10.obj;
        if (r12 == null) goto L29;
        r2 = r12.getClass().getName();
    L29:
        r6.append(r2);
        com.yy.base.logger.m.b("HomeGameDispatchExperiment", r6.toString(), new Object[0]);
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void a0(Message r19) {
        boolean r1 = this.r;
        boolean r2 = !r1;
        boolean r3 = !r1;
        if (r1 == true) goto L5;
        this.u.clear();
    L5:
        List<AItemData> r4 = null;
        if (r2 == true) goto L8;
        if (r3 == true) goto L8;
    L26:
        boolean r7 = false;
        boolean r8 = false;
    L27:
        if (r3 == false) goto L40;
        GridHorizonModuleData r5 = this.l;
        if (r5 == null) goto L31;
        r4 = r5.moreList;
    L31:
        if (r4 == null) goto L40;
        Iterator<AItemData> r6 = r4.iterator();
    L34:
        if (r6.hasNext() == false) goto L40;
        AItemData r9 = r6.next();
        if ((r9 instanceof AGameItemData) == false) goto L34;
        if (this.u.add(((AGameItemData) r9).getGid()) == false) goto L34;
        r8 = true;
    L40:
        if (r7 == false) goto L42;
        com.yy.appbase.account.a.a().putString("home_game_exposure_last", r.r0(this.n, ",", null, null, 0, null, null, 62, null));
    L42:
        if (r8 == false) goto L45;
        com.yy.appbase.account.a.a().putString("home_game_origin_last", r.r0(this.u, ",", null, null, 0, null, null, 62, null));
    L45:
        if (this.r == false) goto L64;
        this.r = false;
        X(true);
        return;
    L64:
        return;
    L8:
        GridHorizonModuleData r10 = this.l;
        if (r10 == null) goto L11;
        List<AItemData> r11 = r10.itemList;
    L12:
        if (r11 == null) goto L26;
        Iterator<AItemData> r12 = r11.iterator();
        r7 = false;
        r8 = false;
    L15:
        if (r12.hasNext() == false) goto L27;
        AItemData r13 = r12.next();
        if ((r13 instanceof AGameItemData) == false) goto L15;
        if (r2 == true) goto L20;
    L22:
        if (r3 == false) goto L15;
        if (this.u.add(((AGameItemData) r13).getGid()) == false) goto L15;
        r8 = true;
        goto L15
    L20:
        if (this.n.add(((AGameItemData) r13).getGid()) == false) goto L22;
        r7 = true;
        goto L22
    L11:
        r11 = null;
        goto L12
    }

    private final void b0(Message r7) {
        Object r0 = r7.obj;
        String r2 = null;
        Integer r3 = null;
        r3 = null;
        if ((r0 instanceof com.yy.appbase.growth.f) == false) goto L5;
        com.yy.appbase.growth.f r1 = (com.yy.appbase.growth.f) r0;
    L7:
        if (r1 == null) goto L26;
        Object r8 = r1.b();
        if ((r8 instanceof GridHorizonModuleData) == false) goto L11;
        GridHorizonModuleData r9 = (GridHorizonModuleData) r8;
    L12:
        this.l = r9;
        this.m = r1.a();
        StringBuilder r10 = new StringBuilder();
        r10.append("init title: ");
        GridHorizonModuleData r4 = this.l;
        if (r4 == null) goto L15;
        String r5 = r4.title;
    L16:
        r10.append(r5);
        r10.append(", tid: ");
        GridHorizonModuleData r6 = this.l;
        if (r6 == null) goto L19;
        Long r11 = Long.valueOf(r6.tabId);
    L20:
        r10.append(r11);
        r10.append(", itemList: ");
        GridHorizonModuleData r12 = this.l;
        if (r12 == null) goto L25;
        List<AItemData> r13 = r12.itemList;
        if (r13 == null) goto L25;
        r3 = Integer.valueOf(r13.size());
    L25:
        r10.append(r3);
        com.yy.base.logger.m.b("HomeGameDispatchExperiment", r10.toString(), new Object[0]);
        W();
        L();
        return;
    L19:
        r11 = null;
        goto L20
    L15:
        r5 = null;
        goto L16
    L11:
        r9 = null;
        goto L12
    L26:
        StringBuilder r14 = new StringBuilder();
        r14.append("handleInit ignore, moduleData is not correct: ");
        Object r15 = r7.obj;
        if (r15 == null) goto L29;
        r2 = r15.getClass().getName();
    L29:
        r14.append(r2);
        com.yy.base.logger.m.b("HomeGameDispatchExperiment", r14.toString(), new Object[0]);
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != com.yy.appbase.growth.l.X) goto L6;
        b0(r3);
        return;
    L6:
        if (r0 != com.yy.appbase.growth.l.Y) goto L9;
        Z(r3);
        return;
    L9:
        if (r0 != com.yy.appbase.growth.l.Z) goto L14;
        a0(r3);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        Q();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r12, @Nullable String r13, @Nullable PageType r14, @Nullable PageType r15) {
        super.J(r12, r13, r14, r15);
        if (com.yy.appbase.constant.b.c(r13) == false) goto L20;
        if (r15 != PageType.PLAY) goto L20;
        String r16 = this.v;
        this.v = null;
        if (r16 != null) goto L9;
    L12:
        boolean r17 = true;
    L13:
        if (r17 == true) goto L16;
        this.o.add(r16);
        this.t.remove(r16);
        this.t.add(r16);
        com.yy.appbase.account.a.a().putString("home_game_dispatch_click", r.r0(this.t, ",", null, null, 0, null, null, 62, null));
    L16:
        if (this.o.isEmpty() == false) goto L18;
        this.p++;
    L18:
        Y(this, false, 1, null);
        return;
    L9:
        if (r16.length() == 0) goto L12;
        r17 = false;
    L20:
        if (com.yy.appbase.constant.b.c(r12) == false) goto L38;
        PageType r18 = PageType.PLAY;
        if (r14 == r18) goto L24;
        return;
    L24:
        if (Intrinsics.c(r13, "Game") == false) goto L26;
    L34:
        if (r14 == r18) goto L40;
        this.v = null;
        return;
    L40:
        return;
    L26:
        if (Intrinsics.c(r13, "MatchGame") == true) goto L34;
        if (Intrinsics.c(r13, "TeamMatch") == true) goto L34;
        if (Intrinsics.c(r13, "GameResult") == true) goto L34;
        if (Intrinsics.c(r13, "GameCoinsWindow") == true) goto L34;
        this.v = null;
        goto L34
    }
}
