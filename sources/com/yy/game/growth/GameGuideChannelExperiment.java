package com.yy.game.growth;

import android.os.Message;
import biz.CInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabType;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.s1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.lowactive.ERecommendRoomGroup;
import net.ihago.act.api.lowactive.GetRecommendChannelAfterGameReq;
import net.ihago.act.api.lowactive.GetRecommendChannelAfterGameRsp;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GameGuideChannelExperiment extends AbsExperiment {

    @NotNull
    public static final a m = null;
    private static long n;

    @Nullable
    private c l;

    @GrowthExperimentCreator
    public static final class GameGuideChannelExperimentCreator extends com.yy.appbase.growth.d {
        public GameGuideChannelExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new GameGuideChannelExperiment();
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
        protected void x() {
            GameGuideChannelExperiment.Y(-1);
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
            if ((r0 instanceof h5) == false) goto L5;
            h5 r1 = (h5) r0;
        L6:
            if (r1 != null) goto L9;
            r1 = new h5();
        L9:
            if (GameGuideChannelExperiment.U() != (-1)) goto L11;
            GameGuideChannelExperiment.Y(com.yy.appbase.account.a.a().getLong("key_game_guide_channel_start", 0));
        L11:
            long r2 = System.currentTimeMillis();
            Calendar r3 = Calendar.getInstance();
            r3.setTimeInMillis(GameGuideChannelExperiment.U());
            r3.add(5, r1.a().j().a());
            if (r2 >= r3.getTimeInMillis()) goto L15;
            return false;
        L15:
            return true;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetRecommendChannelAfterGameRsp> {
        final /* synthetic */ Function1<c, Unit> g;
        final /* synthetic */ GameGuideChannelExperiment h;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super c, Unit> r1, GameGuideChannelExperiment r2) {
            this.g = r1;
            this.h = r2;
        }

        public static /* synthetic */ void x(c r0) {
            z(r0);
        }

        private static final void z(c r1) {
            Intrinsics.checkNotNullParameter(r1, "$data");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetRecommendChannelAfterGameRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("GameGuideChannelExperiment", "GetRecommendChannelAfterGameReq error: " + r4 + ", msg: " + r3, new Object[0]);
            this.g.invoke(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetRecommendChannelAfterGameRsp) r1, r2, r4);
        }

        public void y(@NotNull GetRecommendChannelAfterGameRsp r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            StringBuilder r0 = new StringBuilder();
            r0.append("GetRecommendChannelAfterGameReq onResponse: ");
            r0.append(r6);
            r0.append(", msg: ");
            r0.append(r8);
            r0.append(", group:");
            ERecommendRoomGroup r9 = r5.group;
            if (r9 == null) goto L5;
            String r10 = r9.name();
        L6:
            r0.append(r10);
            String r11 = r0.toString();
            boolean r1 = false;
            com.yy.base.logger.m.d("GameGuideChannelExperiment", r11, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r6) == true) goto L9;
            this.g.invoke(null);
            return;
        L9:
            if (r5.group != ERecommendRoomGroup.kRRGNone) goto L11;
            this.g.invoke(GameGuideChannelExperiment.V(this.h));
            return;
        L11:
            final c r7 = new c();
            r7.j(r5.pic_url);
            RoomTabItem r12 = r5.room_info;
            if (r12 == null) goto L14;
            String r13 = r12.id;
        L15:
            r7.f(r13);
            RoomTabItem r14 = r5.room_info;
            if (r14 == null) goto L20;
            CInfo r15 = r14.cinfo;
            if (r15 == null) goto L20;
            String r16 = r15.password;
        L21:
            r7.g(r16);
            r7.i(r5.txt);
            r7.h(r5.color);
            String r17 = r7.e();
            if (r17 != null) goto L24;
        L27:
            boolean r18 = true;
        L28:
            if (r18 == true) goto L37;
            String r19 = r7.a();
            if (r19 != null) goto L32;
        L33:
            r1 = true;
        L34:
            if (r1 == true) goto L37;
            this.g.invoke(r7);
        L39:
            if (com.yy.base.g.f == false) goto L44;
            com.yy.base.taskexecutor.u.q(new e(r7));
            return;
        L44:
            return;
        L32:
            if (r19.length() != 0) goto L34;
        L37:
            this.g.invoke(null);
            goto L39
        L24:
            if (r17.length() == 0) goto L27;
            r18 = false;
        L20:
            r16 = null;
            goto L21
        L14:
            r13 = null;
            goto L15
        L5:
            r10 = null;
            goto L6
        }
    }

    static {
        m = new a(null);
        n = -1;
    }

    public GameGuideChannelExperiment() {
        m("GameGuideChannelExperiment");
    }

    public static /* synthetic */ void S(GamePlayInfoDBBean r0) {
        c0(r0);
    }

    public static final /* synthetic */ void T(GameGuideChannelExperiment r0) {
        r0.d0();
    }

    public static final /* synthetic */ long U() {
        return n;
    }

    public static final /* synthetic */ c V(GameGuideChannelExperiment r0) {
        return r0.e0();
    }

    public static final /* synthetic */ boolean W(GameGuideChannelExperiment r0) {
        return r0.z();
    }

    public static final /* synthetic */ void X(GameGuideChannelExperiment r0) {
        r0.L();
    }

    public static final /* synthetic */ void Y(long r0) {
        n = r0;
    }

    public static final /* synthetic */ void Z(GameGuideChannelExperiment r0, c r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void a0(GameGuideChannelExperiment r0, c r1) {
        r0.g0(r1);
    }

    private final void b0(Function1<? super c, Unit> r12) {
        int r0 = e().a().j().b();
        boolean r2 = false;
        if (r0 > 0) goto L5;
    L4:
        r2 = true;
    L28:
        if (r2 == true) goto L31;
        r12.invoke(null);
        return;
    L31:
        com.yy.hiyo.proto.r.o().M(new GetRecommendChannelAfterGameReq.Builder().build(), new b(r12, this));
        return;
    L5:
        com.yy.hiyo.game.kvomodule.b r4 = (com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
        if (r4 == null) goto L8;
        List<GamePlayInfoDBBean> r5 = r4.v();
    L9:
        if (r5 == null) goto L28;
        ArrayList r6 = new ArrayList(r4.v());
        final GamePlayInfoDBBean r7 = r4.N();
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        if (r7 != null) goto L16;
    L18:
        long r9 = System.currentTimeMillis();
        Iterator r10 = r6.iterator();
    L20:
        if (r10.hasNext() == false) goto L26;
        GamePlayInfoDBBean r11 = (GamePlayInfoDBBean) r10.next();
        if (Intrinsics.c(r11, r7) == true) goto L20;
        if (s1.r(r9, r11.g()) == false) goto L20;
        r8 = r8 + 1;
        goto L20
    L26:
        if (r8 < r0) goto L28;
    L16:
        if (com.yy.base.g.f == false) goto L18;
        com.yy.base.taskexecutor.u.q(new d(r7));
        goto L18
    L13:
        r8 = 1;
        goto L14
    L8:
        r5 = null;
        goto L9
    }

    private static final void c0(GamePlayInfoDBBean r0) {
    }

    private final void d0() {
        this.l = null;
        K();
    }

    private final c e0() {
        if (D() == false) goto L6;
        c r0 = new c();
        r0.j("http://o-id.ihago.net/blob/v1/ali/id/album/101633736_1614925138932.jpeg");
        r0.f("test");
        r0.g("");
        r0.i("This is Test");
        r0.h("#FFFFFF");
        return r0;
    L6:
        return null;
    }

    private final void f0(Message r1) {
        b0(new GameGuideChannelExperiment$handlePkGameResult$1(this));
    }

    private final void g0(c r6) {
        if (r6 == null) goto L6;
        AbstractWindow r0 = s();
        if (r0 == null) goto L6;
        n = System.currentTimeMillis();
        com.yy.appbase.account.a.a().putLong("key_game_guide_channel_start", n);
        new i(q()).g0(r0, r6);
    L6:
        d0();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what != com.yy.hiyo.game.a.g) goto L6;
        f0(r3);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void H(@Nullable String r1, @Nullable String r2, @Nullable PlayTabType r3, @Nullable PlayTabType r4) {
        super.H(r1, r2, r3, r4);
        if (z() == false) goto L6;
        Q();
        g0(this.l);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        n = -1;
        Q();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r1, @Nullable String r2, @Nullable PageType r3, @Nullable PageType r4) {
        super.J(r1, r2, r3, r4);
        if (z() == false) goto L6;
        Q();
        g0(this.l);
        return;
    }
}
