package com.yy.hiyo.component.publicscreen;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.pk.video.business.nation.PkNationPresenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public class SimpleMsgPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private long h;

    @Nullable
    private String i;

    @NotNull
    private final kotlin.j j;

    @Nullable
    private Runnable k;

    @NotNull
    private final com.yy.hiyo.mvp.base.j.a<com.yy.hiyo.channel.base.bean.q> l;

    public static final class a implements com.yy.hiyo.channel.base.service.video.a {
        final /* synthetic */ SimpleMsgPresenter a;
        final /* synthetic */ NotifyDataDefine.JoinNotify b;

        a(SimpleMsgPresenter r1, NotifyDataDefine.JoinNotify r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.video.a
        public void onResult(boolean r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "giftIcon");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            SimpleMsgPresenter.nf(this.a, this.b, r3, r4);
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.m0 {
        final /* synthetic */ SimpleMsgPresenter a;

        public static final class a implements com.yy.appbase.service.callback.t {
            final /* synthetic */ SimpleMsgPresenter a;

            a(SimpleMsgPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(@Nullable String r1, long r2) {
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(@NotNull List<UserInfoKS> r5) {
                Intrinsics.checkNotNullParameter(r5, "userInfoList");
                com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onUISuccess", new Object[0]);
                if (this.a.isDestroyed() == false) goto L6;
                return;
            L6:
                if ((!r5.isEmpty()) == false) goto L9;
                SimpleMsgPresenter.pf(this.a, r5.get(0));
                return;
            }
        }

        b(SimpleMsgPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.m0
        public void onError(int r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.m0
        public void onSuccess(int r7) {
            if (r7 == 1) goto L5;
            return;
        L5:
            if (this.a.isDestroyed() == false) goto L8;
            return;
        L8:
            if (this.a.getChannel().T2().W8() == false) goto L11;
            return;
        L11:
            if (this.a.getChannel().t3().S1() == false) goto L13;
            return;
        L13:
            UserInfoKS r8 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(this.a.getChannel().getOwnerUid());
            Intrinsics.checkNotNullExpressionValue(r8, "getService(IUserInfoServ…serInfo(channel.ownerUid)");
            if (r8.ver <= 0) goto L16;
            SimpleMsgPresenter.pf(this.a, r8);
            return;
        L16:
            ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(this.a.getChannel().getOwnerUid(), new a(this.a));
        }
    }

    public static final class c implements d1.f {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;
        final /* synthetic */ SimpleMsgPresenter e;

        c(String r1, String r2, long r3, long r5, SimpleMsgPresenter r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.e = r7;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r7, int r8) {
            String r0 = this.a;
            if (r0 == null) goto L5;
            StringBuilder r1 = new StringBuilder();
            r1.append('@');
            String r2 = this.b;
            Intrinsics.e(r2);
            r1.append(r2);
            String r3 = kotlin.text.h.L(r0, r1.toString(), "", false, 4, null);
        L6:
            PureTextMsg r9 = j.F(r7, r3, r8, this.c);
            com.yy.hiyo.channel.component.robot.e.a r10 = com.yy.hiyo.channel.component.robot.e.g;
            String r4 = "";
            if (r10.c() == false) goto L13;
            List<MsgSection> r5 = r9.getSections();
            com.yy.hiyo.component.publicscreen.msg.d.a r6 = com.yy.hiyo.component.publicscreen.msg.d.a;
            String r11 = this.b;
            if (r11 == null) goto L12;
            r4 = r11;
        L12:
            r5.add(0, r6.a(r4, this.d, r10.e()));
        L18:
            com.yy.hiyo.component.publicscreen.transform.k0.i(r9);
            if (((com.yy.hiyo.channel.cbase.context.c) this.e.getMvpContext()).isDestroy() == true) goto L22;
            PublicScreenPresenter r12 = (PublicScreenPresenter) this.e.getPresenter(PublicScreenPresenter.class);
            Intrinsics.checkNotNullExpressionValue(r9, "generateLocalPureTextMsg");
            r12.b8(r9);
            return;
        L22:
            return;
        L13:
            List<MsgSection> r13 = r9.getSections();
            com.yy.hiyo.component.publicscreen.msg.d.a r14 = com.yy.hiyo.component.publicscreen.msg.d.a;
            String r15 = this.b;
            if (r15 == null) goto L17;
            r4 = r15;
        L17:
            r13.add(0, r14.b(r4, this.d));
            goto L18
        L5:
            r3 = null;
            goto L6
        }
    }

    public SimpleMsgPresenter() {
        this.j = kotlin.k.b(SimpleMsgPresenter$mModel$2.INSTANCE);
        this.l = new t0(this);
    }

    private static final void Af(SimpleMsgPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.vf();
    }

    private static final void Cf(SimpleMsgPresenter r9) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (r9.isDestroyed() == true) goto L5;
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        r9.Df(r9.h, r9.i, r0.nick, com.yy.appbase.account.b.n());
    L5:
        r9.k = null;
    }

    private final void Df(long r11, String r13, String r14, long r15) {
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().t3().pa(r11, new c(r13, r14, r11, r15, this));
    }

    public static /* synthetic */ void jf(SimpleMsgPresenter r0) {
        Cf(r0);
    }

    public static /* synthetic */ void kf(SimpleMsgPresenter r0, com.yy.hiyo.channel.base.bean.q r1) {
        zf(r0, r1);
    }

    public static /* synthetic */ void lf(SimpleMsgPresenter r0, NotifyDataDefine.JoinNotify r1, Boolean r2) {
        uf(r0, r1, r2);
    }

    public static /* synthetic */ void mf(SimpleMsgPresenter r0) {
        Af(r0);
    }

    public static final /* synthetic */ void nf(SimpleMsgPresenter r0, NotifyDataDefine.JoinNotify r1, boolean r2, String r3) {
        r0.rf(r1, r2, r3);
    }

    public static final /* synthetic */ void pf(SimpleMsgPresenter r0, UserInfoKS r1) {
        r0.sf(r1);
    }

    private final void qf(NotifyDataDefine.JoinNotify r8) {
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        long r1 = r8.user;
        String r3 = r8.icon;
        Intrinsics.checkNotNullExpressionValue(r3, "join.icon");
        String r4 = r8.nick;
        Intrinsics.checkNotNullExpressionValue(r4, "join.nick");
        b8(r0.l0(r1, r3, r4));
        com.yy.hiyo.channel.base.hiido.c.a.g(2, r8.user, e(), cf());
    }

    private final void rf(NotifyDataDefine.JoinNotify r9, boolean r10, String r11) {
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        long r2 = r9.user;
        String r4 = r9.icon;
        Intrinsics.checkNotNullExpressionValue(r4, "join.icon");
        String r5 = r9.nick;
        Intrinsics.checkNotNullExpressionValue(r5, "join.nick");
        b8(r1.r(r2, r4, r5, r10, r11));
        com.yy.hiyo.channel.base.hiido.c r12 = com.yy.hiyo.channel.base.hiido.c.a;
        r12.k(r10, r9.user, e(), cf());
        r12.g(2, r9.user, e(), cf());
    }

    private final void sf(UserInfoKS r6) {
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        long r1 = getChannel().getOwnerUid();
        String r3 = r6.avatar;
        Intrinsics.checkNotNullExpressionValue(r3, "userInfo.avatar");
        String r7 = r6.nick;
        Intrinsics.checkNotNullExpressionValue(r7, "userInfo.nick");
        b8(r0.u(r1, r3, r7));
        com.yy.hiyo.channel.base.hiido.c.a.m(com.yy.appbase.account.b.n(), e(), cf());
    }

    private final void tf(final NotifyDataDefine.JoinNotify r3) {
        ((SeatPresenter) getPresenter(SeatPresenter.class)).Gf(new u0(this, r3));
    }

    private static final void uf(SimpleMsgPresenter r3, NotifyDataDefine.JoinNotify r4, Boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$join");
        if (r3.isDestroyed() == false) goto L6;
        return;
    L6:
        if (r3.B() != 1) goto L8;
        return;
    L8:
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        if (r5.booleanValue() == true) goto L11;
    L13:
        r3.qf(r4);
        return;
    L11:
        if (r3.B() == 14) goto L13;
        r3.getChannel().w3().P0(r4.user, new a(r3, r4));
    }

    private final void vf() {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "getIsNewUser", new Object[0]);
        if (getChannel().w3().d1() == true) goto L5;
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "getIsNewUser is not old user", new Object[0]);
        getChannel().w3().t2(new b(this));
        return;
    L5:
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "getIsNewUser is old user", new Object[0]);
        if (com.yy.base.g.f == false) goto L8;
        ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), "该用户是老用户", 0);
    L8:
        wf().Ge();
    }

    private final com.yy.hiyo.component.publicscreen.model.a wf() {
        return (com.yy.hiyo.component.publicscreen.model.a) this.j.getValue();
    }

    private final boolean xf() {
        return Intrinsics.c(getChannel().R2().yf().getPluginId(), "base");
    }

    private static final void zf(SimpleMsgPresenter r5, com.yy.hiyo.channel.base.bean.q r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.isDestroyed() == false) goto L6;
        return;
    L6:
        if (r6.b == com.yy.hiyo.channel.base.bean.q.b.e) goto L8;
        return;
    L8:
        if (r6.c.a.user != com.yy.appbase.account.b.n()) goto L11;
        return;
    L11:
        if (r6.c.a.newUserType == 1) goto L13;
        return;
    L13:
        if (r5.getChannel().w3().oc() == true) goto L18;
        NotifyDataDefine.JoinNotify r7 = r6.c.a;
        Intrinsics.checkNotNullExpressionValue(r7, "it.notify.join");
        r5.tf(r7);
        return;
    }

    public final void Bf() {
        if (yf() == true) goto L7;
        com.yy.hiyo.channel.utils.b.a.c();
        return;
    L7:
        if (this.h > 0) goto L11;
        if (TextUtils.isEmpty(this.i) == false) goto L11;
        return;
    L11:
        if (xf() == true) goto L15;
        com.yy.hiyo.channel.utils.b.a.c();
        Runnable r0 = new v0(this);
        this.k = r0;
        com.yy.base.taskexecutor.u.X(r0, PkNationPresenter.MAX_OVER_TIME);
        return;
    }

    public final void Ef(long r10, @Nullable String r12) {
        if (r10 > 0) goto L7;
        if (TextUtils.isEmpty(r12) == false) goto L7;
        return;
    L7:
        if (xf() == true) goto L11;
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        Df(r10, r12, r0.nick, com.yy.appbase.account.b.n());
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).lh();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60022478").p("function_id", "quick_say_show"));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        if (xf() == true) goto L9;
        com.yy.base.taskexecutor.u.W(new s0(this));
        return;
    }

    public final void Ff(long r1, @Nullable String r3) {
        this.h = r1;
        this.i = r3;
    }

    protected final void b8(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).b8(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        getChannel().k3(this.l);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Runnable r0 = this.k;
        if (r0 == null) goto L5;
        com.yy.base.taskexecutor.u.Z(r0);
    L5:
        this.k = null;
        getChannel().e3(this.l);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public boolean yf() {
        return getChannel().w3().p();
    }
}
