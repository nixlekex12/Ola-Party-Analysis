package com.yy.hiyo.channel.module.recommend.growth;

import android.net.Uri;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.growth.l;
import com.yy.appbase.recommend.bean.p;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabType;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.gangup.GetPopupInfoReq;
import net.ihago.base.api.gangup.GetPopupInfoRes;
import net.ihago.channel.srv.mgr.ECategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MlbbUserGuideExperiment extends AbsExperiment {

    @NotNull
    public static final a x = null;

    @Nullable
    private Uri l;
    private boolean m;
    private boolean n;

    @Nullable
    private Runnable o;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.growth.a p;
    private boolean q;

    @Nullable
    private Long r;

    @Nullable
    private Long s;

    @Nullable
    private Long t;

    @Nullable
    private Integer u;

    @Nullable
    private Boolean v;
    private long w;

    @GrowthExperimentCreator
    public static final class MlbbUserGuideExperimentCreator extends com.yy.appbase.growth.d {
        public MlbbUserGuideExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new MlbbUserGuideExperiment();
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

    public static final class b extends k<GetPopupInfoRes> {
        final /* synthetic */ MlbbUserGuideExperiment g;

        b(MlbbUserGuideExperiment r1) {
            this.g = r1;
            super("MlbbUserGuideExperiment");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPopupInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPopupInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetPopupInfoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L8;
            if (r2.room_info.__isDefaultInstance() == true) goto L8;
            com.yy.hiyo.channel.module.recommend.growth.a r4 = new com.yy.hiyo.channel.module.recommend.growth.a();
            r4.l(r2.room_info.room_id);
            r4.m(r2.room_info.room_name);
            Integer r6 = r2.room_info.cat_id;
            Intrinsics.checkNotNullExpressionValue(r6, "res.room_info.cat_id");
            r4.o(r6.intValue());
            r4.n((int) r2.room_info.show_player_num.longValue());
            r4.p(r2.room_info.game_id);
            r4.q(r2.room_info.invite_text);
            Long r7 = r2.room_info.room_owner.uid;
            Intrinsics.checkNotNullExpressionValue(r7, "res.room_info.room_owner.uid");
            r4.w(r7.longValue());
            r4.u(r2.room_info.room_owner.nick_name);
            r4.r(r2.room_info.room_owner.avatar);
            r4.s(r2.room_info.room_owner.birthday);
            r4.t(r2.room_info.room_owner.location);
            r4.v((int) r2.room_info.room_owner.sex.longValue());
            MlbbUserGuideExperiment r8 = this.g;
        L10:
            MlbbUserGuideExperiment.U(r8, r4);
            return;
        L8:
            if (this.g.D() == false) goto L11;
            r8 = this.g;
            r4 = MlbbUserGuideExperiment.V(r8);
            goto L10
        L11:
            m.w("MlbbUserGuideExperiment", "mlbb guide request fail, code: " + r3 + ", isDefault: " + r2.room_info.__isDefaultInstance(), new Object[0]);
        }
    }

    public static final class c implements MlbbUserGuideDialog.b {
        final /* synthetic */ MlbbUserGuideExperiment a;

        c(MlbbUserGuideExperiment r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.recommend.growth.MlbbUserGuideDialog.b
        public void onDismiss() {
            MlbbUserGuideExperiment.T(this.a);
        }
    }

    static {
        x = new a(null);
    }

    public MlbbUserGuideExperiment() {
        m("MlbbUserGuideExperiment");
        L();
    }

    public static /* synthetic */ void S(MlbbUserGuideExperiment r0) {
        j0(r0);
    }

    public static final /* synthetic */ void T(MlbbUserGuideExperiment r0) {
        r0.Y();
    }

    public static final /* synthetic */ void U(MlbbUserGuideExperiment r0, com.yy.hiyo.channel.module.recommend.growth.a r1) {
        r0.f0(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.recommend.growth.a V(MlbbUserGuideExperiment r0) {
        return r0.k0();
    }

    private final boolean W(boolean r5) {
        if (this.m == true) goto L5;
        m.w("MlbbUserGuideExperiment", "checkCanGuide false, not match mlbb new user", new Object[0]);
    L26:
        return false;
    L5:
        if (this.n == false) goto L22;
        if (B() == false) goto L13;
        if (r5 == false) goto L10;
    L11:
        return true;
    L10:
        if (this.q == true) goto L11;
    L13:
        if (this.q == false) goto L26;
        AbstractWindow r6 = s();
        if (r6 == null) goto L17;
        String r7 = r6.getName();
    L19:
        if (Intrinsics.c(r7, "ChannelWindow") == false) goto L26;
        Y();
        goto L26
    L17:
        r7 = null;
        goto L19
    L22:
        if (w() == true) goto L24;
        this.n = true;
        m.l("MlbbUserGuideExperiment", "checkCanguide false, guide begin prepare", new Object[0]);
        goto L26
    L24:
        m.w("MlbbUserGuideExperiment", "checkCanGuide false, guide not prepare", new Object[0]);
        goto L26
    }

    private final boolean X() {
        Uri r0 = this.l;
        if (r0 == null) goto L19;
        int r2 = ((i0) ServiceManagerProxy.getService(i0.class)).bC(r0);
        h5.v r3 = e().a().p();
        if (r2 != com.yy.appbase.yyuri.a.g0) goto L11;
        String r4 = r0.getQueryParameter(RemoteMessageConst.Notification.CHANNEL_ID);
        if (Intrinsics.c(r4, r3.c()) == true) goto L12;
        m.w("MlbbUserGuideExperiment", "checkMlbbNewUser false, channelId: " + r4 + " not match target: " + r3.c(), new Object[0]);
    L13:
        boolean r5 = false;
    L14:
        if (r5 == false) goto L19;
        String r1 = r0.getQueryParameter("extend");
        if (Intrinsics.c(r1, r3.e()) == false) goto L18;
        return true;
    L18:
        m.w("MlbbUserGuideExperiment", "checkMlbbNewUser false, extend: " + r1 + " not match target: " + r3.e(), new Object[0]);
    L12:
        r5 = true;
        goto L14
    L11:
        if (r2 != com.yy.appbase.yyuri.a.O0) goto L13;
    L19:
        return false;
    }

    private final void Y() {
        m.l("MlbbUserGuideExperiment", "disableMlbbUserGuide", new Object[0]);
        this.n = false;
        this.m = false;
        h r0 = t();
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    private final long Z() {
        if (this.s != null) goto L5;
        this.s = Long.valueOf(com.yy.appbase.account.a.a().getLong("mlbb_user_card_click_date", 0));
    L5:
        Long r0 = this.s;
        if (r0 != null) goto L8;
        return 0;
    L8:
        return r0.longValue();
    }

    private final int a0() {
        if (this.u != null) goto L5;
        this.u = Integer.valueOf(com.yy.appbase.account.a.a().getInt("mlbb_user_card_exposure_count", 0));
    L5:
        Integer r0 = this.u;
        if (r0 != null) goto L8;
        return 0;
    L8:
        return r0.intValue();
    }

    private final long b0() {
        if (this.t != null) goto L5;
        this.t = Long.valueOf(com.yy.appbase.account.a.a().getLong("mlbb_user_card_exposure_date", 0));
    L5:
        Long r0 = this.t;
        if (r0 != null) goto L8;
        return 0;
    L8:
        return r0.longValue();
    }

    private final long c0() {
        if (this.r != null) goto L5;
        this.r = Long.valueOf(com.yy.appbase.account.a.a().getLong("mlbb_user_card_invisible_begin", 0));
    L5:
        Long r0 = this.r;
        if (r0 != null) goto L8;
        return 0;
    L8:
        return r0.longValue();
    }

    private final boolean d0() {
        long r0 = System.currentTimeMillis();
        boolean r3 = false;
        if (this.v != null) goto L5;
    L10:
        long r4 = c0();
        h5.v r2 = e().a().p();
        m.l("MlbbUserGuideExperiment", "check mlbb card visible, invisibleBegin: " + r4, new Object[0]);
        if (r4 > 0) goto L21;
        int r5 = a0();
        long r11 = Z();
        if (r11 > 0) goto L15;
        int r6 = r2.a();
    L17:
        if (r5 >= r2.a()) goto L19;
    L24:
        r3 = true;
    L25:
        this.v = Boolean.valueOf(r3);
        this.w = r0;
        return r3;
    L19:
        if (r6 < r2.a()) goto L24;
        m.w("MlbbUserGuideExperiment", "mlbb card can not visible, exposureCount: " + r5 + ", passDays: " + r6 + ", noClickDays: " + r2.a(), new Object[0]);
        o0(System.currentTimeMillis());
        l0(0);
        n0(0);
        m0(0);
        goto L25
    L15:
        r6 = com.yy.base.utils.m.h(r11, r0);
        goto L17
    L21:
        int r7 = com.yy.base.utils.m.h(r4, r0);
        if (r7 <= r2.b()) goto L25;
        m.l("MlbbUserGuideExperiment", "mlbb card recovery visible, passDays: " + r7 + " > " + r2.b(), new Object[0]);
        o0(0);
        goto L24
    L5:
        if (s1.r(this.w, r0) == false) goto L10;
        Boolean r1 = this.v;
        if (r1 != null) goto L9;
        return false;
    L9:
        return r1.booleanValue();
    }

    private final void e0() {
        m.l("MlbbUserGuideExperiment", "handleGuideRequest", new Object[0]);
        GetPopupInfoReq r0 = new GetPopupInfoReq.Builder().build();
        r.o().M(r0, new b(this));
    }

    private final void f0(com.yy.hiyo.channel.module.recommend.growth.a r5) {
        if (g.f == false) goto L5;
        m.l("MlbbUserGuideExperiment", "handleGuideShow data: " + r5, new Object[0]);
    L5:
        this.p = r5;
        if (W(true) == false) goto L12;
        m.l("MlbbUserGuideExperiment", "show mlbb user guide dialog", new Object[0]);
        h r0 = t();
        if (r0 == null) goto L10;
        r0.x(new MlbbUserGuideDialog(q(), r5, new c(this)));
    L10:
        v.r().a(com.yy.hiyo.channel.module.recommend.base.b.d);
        return;
    }

    private final void g0() {
        l0(System.currentTimeMillis());
    }

    private final void h0() {
        long r0 = b0();
        long r2 = System.currentTimeMillis();
        if (s1.r(r0, r2) == false) goto L5;
        return;
    L5:
        if (r2 <= r0) goto L9;
        m0(a0() + 1);
        n0(r2);
        return;
    }

    private final void i0() {
        com.yy.hiyo.channel.module.recommend.growth.a r0 = this.p;
        if (r0 == null) goto L7;
        f0(r0);
        return;
    L7:
        if (W(false) == true) goto L9;
        return;
    L9:
        if (this.o == null) goto L12;
        m.l("MlbbUserGuideExperiment", "handlePageChanged ignore, guide task is waiting", new Object[0]);
        return;
    L12:
        this.o = new d(this);
        h5.v r1 = e().a().p();
        if (r1.d() <= 0) goto L15;
        m.l("MlbbUserGuideExperiment", "check can guide, wait " + r1.d() + " to request data", new Object[0]);
        u.X(this.o, r1.d());
        return;
    L15:
        Runnable r2 = this.o;
        if (r2 == null) goto L21;
        r2.run();
        return;
    }

    private static final void j0(MlbbUserGuideExperiment r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.o = null;
        r1.e0();
    }

    private final com.yy.hiyo.channel.module.recommend.growth.a k0() {
        com.yy.hiyo.channel.module.recommend.growth.a r0 = new com.yy.hiyo.channel.module.recommend.growth.a();
        r0.l("asdbdccd");
        r0.m("这是测试");
        r0.o(ECategory.ERadio.getValue());
        r0.n(99);
        r0.p("yangyangxiaochu");
        r0.q("Invite you to play together!");
        r0.w(106843906);
        r0.u("jokerk9999");
        r0.r("http://o-id.ihago.net/ikxd/6d51a3b7ba554a1a1d2dbe0a24e61f40.png");
        r0.s("1987-11-11");
        r0.t("广州");
        r0.v(1);
        return r0;
    }

    private final void l0(long r3) {
        this.s = Long.valueOf(r3);
        com.yy.appbase.account.a.a().putLong("mlbb_user_card_click_date", r3);
    }

    private final void m0(int r3) {
        this.u = Integer.valueOf(r3);
        com.yy.appbase.account.a.a().putInt("mlbb_user_card_exposure_count", r3);
    }

    private final void n0(long r3) {
        this.t = Long.valueOf(r3);
        com.yy.appbase.account.a.a().putLong("mlbb_user_card_exposure_date", r3);
    }

    private final void o0(long r3) {
        this.r = Long.valueOf(r3);
        com.yy.appbase.account.a.a().putLong("mlbb_user_card_invisible_begin", r3);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != l.l0) goto L8;
        Object r4 = r3.obj;
        if ((r4 instanceof Uri) == false) goto L25;
        this.l = (Uri) r4;
        this.m = X();
        return;
    L25:
        return;
    L8:
        if (r0 != l.n0) goto L19;
        Object r5 = r3.obj;
        if ((r5 instanceof p) == false) goto L27;
        p r6 = (p) r5;
        boolean r1 = true;
        if (r6.p() == 0) goto L14;
    L16:
        r1 = false;
    L17:
        this.q = r1;
        i0();
        return;
    L14:
        if (r6.q() != 1) goto L16;
    L27:
        return;
    L19:
        if (r0 != l.o0) goto L22;
        h0();
        return;
    L22:
        if (r0 != l.p0) goto L30;
        g0();
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        int r5 = r4.what;
        if (r5 != l.q0) goto L7;
        Boolean r6 = Boolean.valueOf(d0());
        m.l("MlbbUserGuideExperiment", "receive CHANNEL_MLBB_GANGUP_VISIBLE, return: " + r6.booleanValue(), new Object[0]);
        return r6;
    L7:
        if (r5 == l.r0) goto L9;
        return null;
    L9:
        return Boolean.valueOf(X());
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void H(@Nullable String r1, @Nullable String r2, @Nullable PlayTabType r3, @Nullable PlayTabType r4) {
        super.H(r1, r2, r3, r4);
        i0();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        Q();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r1, @Nullable String r2, @Nullable PageType r3, @Nullable PageType r4) {
        super.J(r1, r2, r3, r4);
        i0();
    }
}
