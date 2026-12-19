package com.yy.hiyo.channel.plugins.radio.paidlive;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.roomfloat.JumpType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.b1;
import com.yy.hiyo.channel.base.service.a1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRoomFloatPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.common.WeakCommonCallback;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.callback.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PaidLiveMsgNoticePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements t {

    public static final class a implements com.yy.appbase.callback.b<b1> {
        final /* synthetic */ Function1<Boolean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Boolean, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(b1 r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("PaidLiveMsgNoticePresenter", "hasPaidLivePermit onFail", new Object[0]);
            this.a.invoke(Boolean.FALSE);
        }

        public void a(@Nullable b1 r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            StringBuilder r6 = new StringBuilder();
            r6.append("hasPaidLivePermit onSuccess hasPermit ");
            if (r4 == null) goto L5;
            Boolean r0 = Boolean.valueOf(r4.d());
        L6:
            r6.append(r0);
            boolean r1 = false;
            m.l("PaidLiveMsgNoticePresenter", r6.toString(), new Object[0]);
            Function1<Boolean, Unit> r7 = this.a;
            if (r4 != null) goto L9;
        L11:
            r7.invoke(Boolean.valueOf(r1));
            return;
        L9:
            if (r4.d() != true) goto L11;
            r1 = true;
            goto L11
        L5:
            r0 = null;
            goto L6
        }
    }

    public static final class b implements com.yy.appbase.callback.b<b1> {
        final /* synthetic */ PaidLiveMsgNoticePresenter a;

        b(PaidLiveMsgNoticePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(b1 r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull b1 r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.l("PaidLiveMsgNoticePresenter", "requestConfig onSuccess: " + r3 + ", showPaidLiveConfigPanel", new Object[0]);
            ((IRadioModulePresenter) this.a.getPresenter(IRadioModulePresenter.class)).Gf(r3, 2);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ PaidLiveMsgNoticePresenter a;

        public c(PaidLiveMsgNoticePresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.l("PaidLiveMsgNoticePresenter", "sendInviteMsg", new Object[0]);
            com.yy.hiyo.channel.cbase.publicscreen.callback.g r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r1 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r1 == null) goto L6;
            r1.b8(r0.M());
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ PaidLiveMsgNoticePresenter a;

        public d(PaidLiveMsgNoticePresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isDestroyed() == true) goto L7;
            com.yy.appbase.roomfloat.a r1 = new com.yy.appbase.roomfloat.a(0, x0.k(R.string.paid_live_open_float_title), "", x0.k(R.string.paid_live_open_float_tips), com.yy.hiyo.channel.plugins.radio.a.d.f(), com.yy.base.env.a.a() + "web/url/" + Uri.encode(UriProvider.H0("float")) + "?usePageTitle=false&coverStyle=1&isFullScreen=true&disablePullRefresh=true&webWindowAnimator=false&hideLastWindow=false&backgroundColor=00ffffff&isShowBackBtn=false", "", JumpType.JUMP_URL, x0.k(R.string.paid_live_open_button), null, null, 0, 0, 0, 15872, null);
            r1.F(new e(this.a));
            BasePresenter r3 = this.a.getPresenter(IRoomFloatPresenter.class);
            Intrinsics.checkNotNullExpressionValue(r3, "getPresenter(IRoomFloatPresenter::class.java)");
            IRoomFloatPresenter.kf((IRoomFloatPresenter) r3, r1, false, 2, null);
            return;
        }
    }

    public static final class e implements com.yy.appbase.roomfloat.a.b {
        final /* synthetic */ PaidLiveMsgNoticePresenter a;

        e(PaidLiveMsgNoticePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.roomfloat.a.b
        public void c() {
            com.yy.appbase.roomfloat.a.b.C0761a.b(this);
        }

        @Override // com.yy.appbase.roomfloat.a.b
        public void d() {
            com.yy.appbase.roomfloat.a.b.C0761a.a(this);
            com.yy.hiyo.channel.cbase.channelhiido.d.a.a(this.a.e(), 1);
        }

        @Override // com.yy.appbase.roomfloat.a.b
        public void onShow() {
            com.yy.appbase.roomfloat.a.b.C0761a.c(this);
            com.yy.hiyo.channel.cbase.channelhiido.d.a.b(this.a.e(), 1);
        }
    }

    public PaidLiveMsgNoticePresenter() {
    }

    public static final /* synthetic */ void jf(PaidLiveMsgNoticePresenter r0, Function1 r1) {
        r0.qf(r1);
    }

    public static final /* synthetic */ boolean kf(PaidLiveMsgNoticePresenter r0) {
        return r0.rf();
    }

    public static final /* synthetic */ boolean lf(PaidLiveMsgNoticePresenter r0) {
        return r0.sf();
    }

    public static final /* synthetic */ void mf(PaidLiveMsgNoticePresenter r0) {
        r0.uf();
    }

    public static final /* synthetic */ void nf(PaidLiveMsgNoticePresenter r0) {
        r0.vf();
    }

    public static final /* synthetic */ void pf(PaidLiveMsgNoticePresenter r0) {
        r0.wf();
    }

    private final void qf(Function1<? super Boolean, Unit> r4) {
        ((a1) ServiceManagerProxy.getService(a1.class)).c7(e(), new a(r4));
    }

    private final boolean rf() {
        if (getChannel().R2().yf().getMode() == 14) goto L5;
    L7:
        return false;
    L5:
        if (getChannel().t().baseInfo.isLoopMicRoom() == false) goto L7;
        return true;
    }

    private final boolean sf() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().isVideoMode();
    }

    private final void tf() {
        m.l("PaidLiveMsgNoticePresenter", "openPaidLivePanel", new Object[0]);
        ((a1) ServiceManagerProxy.getService(a1.class)).c7(e(), WeakCommonCallback.d.a(this, new b(this)));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.yy.hiyo.mvp.base.callback.a, com.yy.hiyo.mvp.base.h] */
    private final void uf() {
        u.X(n.f(getMvpContext(), new c(this)), 2000);
    }

    private final void vf() {
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r1 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r1 == null) goto L6;
        r1.b8(r0.y(x0.k(R.string.paid_live_preview_public_screen_msg)));
        return;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.yy.hiyo.mvp.base.callback.a, com.yy.hiyo.mvp.base.h] */
    private final void wf() {
        u.X(n.f(getMvpContext(), new d(this)), 2000);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        z.i().p(com.yy.appbase.notify.a.e1, this);
        new OnPaidLiveChangedListener(r3, new AnonymousClass1(r3, this));
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.appbase.notify.a.e1) goto L6;
        tf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
