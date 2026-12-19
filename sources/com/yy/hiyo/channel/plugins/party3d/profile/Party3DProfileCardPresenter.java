package com.yy.hiyo.channel.plugins.party3d.profile;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3DProfileCardPresenter extends ProfileCardPresenter implements com.yy.hiyo.channel.component.profile.virtual.b {

    @NotNull
    public static final a k = null;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[OpenProfileFrom.values().length];
            r0[OpenProfileFrom.FROM_SEAT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[OpenProfileFrom.FROM_ONLINE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[OpenProfileFrom.FROM_PUBLICSCREEN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class c implements d1.b {
        final /* synthetic */ com.yy.hiyo.channel.component.profile.virtual.a a;
        final /* synthetic */ Party3DProfileCardPresenter b;

        c(com.yy.hiyo.channel.component.profile.virtual.a r1, Party3DProfileCardPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.b
        public void a(@Nullable com.yy.hiyo.channel.base.service.j r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            Party3DProfileCardPresenter.Ff(this.b).a();
            com.yy.hiyo.channel.component.profile.virtual.a r7 = this.a;
            if (r7 == null) goto L5;
            r7.a(false, -1);
        L5:
            com.yy.base.logger.m.d("Party3DProfileCardPresenter", "onBandUser onError errorCode" + r4 + " errorTips:" + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.b
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r4, long r5, long r7) {
            com.yy.hiyo.channel.component.profile.virtual.a r0 = this.a;
            if (r0 == null) goto L5;
            r0.a(true, r7);
        L5:
            Party3DProfileCardPresenter.Ff(this.b).a();
            com.yy.base.logger.m.l("Party3DProfileCardPresenter", "onBandUser onSuccess:uid:" + r5 + " banTime:" + r7, new Object[0]);
            com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mute_click").p("room_id", this.b.e());
            String r8 = null;
            if (r4 == null) goto L10;
            d1 r1 = r4.t3();
            if (r1 == null) goto L10;
            Integer r2 = Integer.valueOf(r1.d4());
        L11:
            com.yy.yylite.commonbase.hiido.a r9 = r6.p("user_role", String.valueOf(r2));
            if (r7 <= 0) goto L14;
            String r10 = "0";
        L15:
            com.yy.yylite.commonbase.hiido.a r11 = r9.p("mute_state", r10).p("source", "2");
            if (r4 == null) goto L22;
            com.yy.hiyo.channel.base.service.plugin.a r12 = r4.R2();
            if (r12 == null) goto L22;
            ChannelPluginData r13 = r12.yf();
            if (r13 == null) goto L22;
            r8 = r13.getPluginId();
        L22:
            com.yy.yylite.commonbase.hiido.i.O(r11.p("gid", r8));
            return;
        L14:
            r10 = "1";
        L10:
            r2 = null;
            goto L11
        }

        @Override // com.yy.hiyo.channel.base.service.d1.b
        public void c() {
            Party3DProfileCardPresenter.Ff(this.b).a();
            com.yy.hiyo.channel.component.profile.virtual.a r0 = this.a;
            if (r0 == null) goto L5;
            r0.a(false, -1);
        L5:
            com.yy.base.logger.m.d("Party3DProfileCardPresenter", "onBandUser onFailUnauthorized", new Object[0]);
        }
    }

    public static final class d implements z0 {
        final /* synthetic */ long a;
        final /* synthetic */ Party3DProfileCardPresenter b;

        d(long r1, Party3DProfileCardPresenter r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r5) {
            if (r5 != 1) goto L5;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext(), x0.k(R.string.tips_channel_notice_no_permit), 0);
        L5:
            com.yy.base.logger.m.d("Party3DProfileCardPresenter", "onMakeLeaveSeat fail reason = " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.base.logger.m.l("Party3DProfileCardPresenter", "onMakeLeaveSeat success uid = " + this.a, new Object[0]);
        }
    }

    static {
        k = new a(null);
    }

    public Party3DProfileCardPresenter() {
        this.i = kotlin.k.a(LazyThreadSafetyMode.NONE, Party3DProfileCardPresenter$mLoadingDialog$2.INSTANCE);
        this.j = kotlin.k.b(new Party3DProfileCardPresenter$loadDialogLinkManager$2(this));
    }

    public static /* synthetic */ void Df(long r0, Function2 r2, Long r3) {
        Kf(r0, r2, r3);
    }

    public static final /* synthetic */ String Ef(Party3DProfileCardPresenter r0, OpenProfileFrom r1) {
        return r0.Gf(r1);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h Ff(Party3DProfileCardPresenter r0) {
        return r0.Hf();
    }

    private final String Gf(OpenProfileFrom r2) {
        int r3 = b.a[r2.ordinal()];
        if (r3 != 1) goto L5;
        return "1";
    L5:
        if (r3 != 2) goto L7;
        return "2";
    L7:
        if (r3 == 3) goto L9;
        return "4";
    L9:
        return "3";
    }

    private final com.yy.framework.core.ui.dialog.frame.h Hf() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.j.getValue();
    }

    private final m0 If() {
        return (m0) this.i.getValue();
    }

    private final void Jf(final long r3, final Function2<? super Boolean, ? super String, Unit> r5) {
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).UN(r3, new m(r3, r5));
    }

    private static final void Kf(long r4, Function2 r6, Long r7) {
        Intrinsics.checkNotNullParameter(r6, "$callback");
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        boolean r8 = com.yy.appbase.extensions.f.h(r5);
        if (r7 != null) goto L6;
    L7:
        if (r8 == false) goto L9;
        Boolean r9 = Boolean.TRUE;
        String r10 = String.valueOf(r7);
    L10:
        r6.invoke(r9, r10);
        return;
    L9:
        r9 = Boolean.FALSE;
        r10 = "0";
        goto L10
    L6:
        if (r7.longValue() == 0) goto L9;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter
    public void Cf(final long r7, boolean r9, @NotNull final OpenProfileFrom r10, @Nullable Boolean r11, @Nullable String r12, @Nullable Long r13) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.FROM);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        T r14 = getMvpContext();
        Intrinsics.checkNotNullExpressionValue(r14, "mvpContext");
        com.yy.hiyo.channel.cbase.context.c r15 = (com.yy.hiyo.channel.cbase.context.c) r14;
        n r0 = new n();
        r0.a = r10;
        r0.b = r7;
        r0.d = B();
        r0.g = r9;
        r0.c = getChannel().e();
        r0.l = getChannel().v().entry;
        r0.p = getChannel().v().extra;
        r0.r = getChannel().T2().Fa(r7);
        r0.s = getChannel().T2().g6().isInOtherSeat(r7);
        r0.t = getChannel().T2().Eb(r7);
        r0.u = getChannel().T2().X1(r7);
        r0.j = getChannel().p3().y8(com.yy.appbase.account.b.n());
        r0.h = getChannel().p3().y8(r7);
        r0.o = getChannel().t3().H1(r7);
        r0.m = getChannel().t3().ig(r7);
        r0.n = getChannel().t3().N();
        r0.q = getChannel().x().U5(null).baseInfo.source;
        if (r13 == null) goto L8;
        long r1 = r13.longValue();
    L9:
        r0.f = r1;
        if (r12 != null) goto L12;
        r12 = "";
    L12:
        r0.e = r12;
        Party3DProfileCardManager r16 = new Party3DProfileCardManager(r15, r0);
        r16.y0(qf());
        r16.l1(this);
        r16.x0(this);
        r16.z0();
        final Ref$ObjectRef r2 = new Ref$ObjectRef();
        r2.element = "9";
        if (B() != 19) goto L15;
        r2.element = "2";
    L15:
        Jf(r7, new Party3DProfileCardPresenter$showProfileCard$3(this, r2, r7, r10));
        return;
    L8:
        r1 = 0;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void Nc(long r3, boolean r5) {
        super.Nc(r3, r5);
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "close_mic_click").p("room_id", e());
        e0 r6 = getChannel();
        String r0 = null;
        if (r6 == null) goto L7;
        d1 r7 = r6.t3();
        if (r7 == null) goto L7;
        Integer r8 = Integer.valueOf(r7.d4());
    L8:
        com.yy.yylite.commonbase.hiido.a r9 = r4.p("user_role", String.valueOf(r8));
        if (r5 == false) goto L11;
        String r10 = "1";
    L12:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("seat_state", r10).p("source", "2");
        e0 r12 = getChannel();
        if (r12 == null) goto L19;
        com.yy.hiyo.channel.base.service.plugin.a r13 = r12.R2();
        if (r13 == null) goto L19;
        ChannelPluginData r14 = r13.yf();
        if (r14 == null) goto L19;
        r0 = r14.getPluginId();
    L19:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("gid", r0));
        return;
    L11:
        r10 = "0";
    L7:
        r8 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.profile.virtual.b
    public void Y(long r3) {
        getChannel().T2().f2(r3, new d(r3, this));
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "leave_seat_click").p("room_id", e()).p("user_role", String.valueOf(getChannel().t3().d4()));
        com.yy.hiyo.channel.base.service.plugin.a r5 = getChannel().R2();
        if (r5 == null) goto L7;
        ChannelPluginData r6 = r5.yf();
        if (r6 == null) goto L7;
        String r7 = r6.getPluginId();
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("gid", r7));
        return;
    L7:
        r7 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.profile.virtual.b
    public void t4(long r7, boolean r9, @Nullable com.yy.hiyo.channel.component.profile.virtual.a r10) {
        if (r9 == false) goto L4;
        Message r11 = Message.obtain();
        r11.what = com.yy.appbase.a.d.Q;
        r11.obj = e();
        r11.getData().putString("ban_source", "2");
        r11.getData().putLong("ban_user_id", r7);
        v.r().v(r11);
        return;
    L4:
        Hf().a();
        Hf().x(If());
        d1 r0 = getChannel().t3();
        if (r0 == null) goto L9;
        r0.S2(r7, -1, new c(r10, this));
        return;
    }
}
