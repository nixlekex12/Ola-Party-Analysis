package com.yy.hiyo.channel.plugins.radio.bottommore;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.c1;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.channelhiido.f;
import com.yy.hiyo.channel.component.common.WeakCommonCallback;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter;
import com.yy.mediaservice.x;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioBottomMorePresenter extends BottomMorePresenter implements t {

    @Nullable
    private h j;
    private boolean k;
    private boolean l;

    public static final class a implements com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> {
        final /* synthetic */ RadioBottomMorePresenter a;

        a(RadioBottomMorePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.cbase.module.radio.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            RadioBottomMorePresenter.vf(this.a, false);
        }

        public void a(@Nullable com.yy.hiyo.channel.cbase.module.radio.b r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (r8 == null) goto L74;
            RadioBottomMorePresenter r10 = this.a;
            x r0 = (x) ServiceManagerProxy.getService(x.class);
            if (r0 == null) goto L9;
            com.yy.mediaservice.room.a r1 = x.a.a(r0, r10.e(), false, 2, null);
            if (r1 == null) goto L9;
            Boolean r2 = Boolean.valueOf(r1.y());
        L11:
            if (r8.i() == true) goto L13;
        L56:
            com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.a r11 = RadioBottomMorePresenter.tf(r10);
            if (r11 == null) goto L59;
            r11.setRadioVideoView(0);
        L59:
            RadioBottomMorePresenter.Bf(r10, false, 1, null);
            RadioBottomMorePresenter.vf(r10, false);
        L61:
            if (RadioBottomMorePresenter.uf(r10) == true) goto L72;
            e0 r12 = r10.getChannel();
            if (r12 == null) goto L69;
            d1 r13 = r12.t3();
            if (r13 == null) goto L69;
            if (r13.N() == true) goto L69;
            boolean r14 = true;
        L70:
            if (r14 == false) goto L72;
            RadioBottomMorePresenter.Bf(r10, false, 1, null);
            RadioBottomMorePresenter.vf(r10, false);
        L69:
            r14 = false;
        L72:
            r10.lf();
            return;
        L13:
            if (com.yy.appbase.extension.a.a(r2) == false) goto L56;
            com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.a r3 = RadioBottomMorePresenter.tf(r10);
            if (r3 == null) goto L17;
            r3.setRadioVideoView(1);
        L17:
            boolean r4 = r10.getChannel().R2().yf().isVideoMode();
            m.l("RadioBottomMorePresenter", "displayVideoItemByConfig inVideoMode: %b, enablePk: %b", new Object[]{Boolean.valueOf(r4), Boolean.valueOf(r8.f())});
            if (r8.f() == false) goto L23;
            if (r4 == false) goto L23;
            if (((com.yy.hiyo.pk.base.video.a) ServiceManagerProxy.c().U(com.yy.hiyo.pk.base.video.a.class)).Ow() == false) goto L23;
            RadioBottomMorePresenter.wf(r10, true);
        L25:
            if (r8.j() == false) goto L32;
            com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.a r15 = RadioBottomMorePresenter.tf(r10);
            if (r4 == false) goto L30;
            if (r15 == null) goto L39;
            int r5 = R.string.btn_bottom_more_video_sing_close;
        L38:
            r15.setRadioVideoTxt(r5);
        L39:
            e0 r16 = r10.getChannel();
            if (r16 == null) goto L46;
            d1 r17 = r16.t3();
            if (r17 == null) goto L46;
            if (r17.N() != true) goto L46;
            boolean r18 = true;
        L47:
            if (r18 == false) goto L50;
        L48:
            boolean r19 = true;
        L55:
            RadioBottomMorePresenter.vf(r10, r19);
            f.a.Q0(r4);
            goto L61
        L50:
            if (RadioBottomMorePresenter.uf(r10) == true) goto L52;
        L54:
            r19 = false;
            goto L55
        L52:
            if (r10.getChannel().t().baseInfo.isGroupParty() == true) goto L54;
        L46:
            r18 = false;
            goto L47
        L30:
            if (r15 == null) goto L39;
            r5 = R.string.btn_bottom_more_video_sing_open;
            goto L38
        L32:
            r15 = RadioBottomMorePresenter.tf(r10);
            if (r4 == false) goto L36;
            if (r15 == null) goto L39;
            r5 = R.string.btn_bottom_more_video_close;
            goto L38
        L36:
            if (r15 == null) goto L39;
            r5 = R.string.btn_bottom_more_video_open;
        L23:
            RadioBottomMorePresenter.Bf(r10, false, 1, null);
        L9:
            r2 = null;
            goto L11
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ RadioBottomMorePresenter a;

        b(RadioBottomMorePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            RadioBottomMorePresenter.Ff(this.a, false, null, 2, null);
        }
    }

    public static final class c implements h0 {
        final /* synthetic */ RadioBottomMorePresenter a;

        c(RadioBottomMorePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            ((VideoPkPresenter) this.a.getPresenter(VideoPkPresenter.class)).ng(true, true);
        }
    }

    public static final class d implements com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> {
        final /* synthetic */ RadioBottomMorePresenter a;
        final /* synthetic */ boolean b;
        final /* synthetic */ c1 c;

        public static final class a implements com.yy.appbase.permission.helper.a {
            final /* synthetic */ RadioBottomMorePresenter a;
            final /* synthetic */ boolean b;
            final /* synthetic */ c1 c;

            a(RadioBottomMorePresenter r1, boolean r2, c1 r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.permission.helper.a
            public void a(@NotNull String[] r3) {
                Intrinsics.checkNotNullParameter(r3, "permission");
                m.l("RadioBottomMorePresenter", "onPermissionDenied", new Object[0]);
            }

            @Override // com.yy.appbase.permission.helper.a
            public void b(@NotNull String[] r3) {
                Intrinsics.checkNotNullParameter(r3, "permission");
                if (this.a.isDestroyed() == false) goto L5;
                return;
            L5:
                m.l("RadioBottomMorePresenter", "onPermissionGranted", new Object[0]);
                ((RadioPresenter) this.a.getPresenter(RadioPresenter.class)).ag(this.b, this.c);
            }
        }

        d(RadioBottomMorePresenter r1, boolean r2, c1 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.cbase.module.radio.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable com.yy.hiyo.channel.cbase.module.radio.b r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            if (r4 == null) goto L14;
            RadioBottomMorePresenter r6 = this.a;
            boolean r0 = this.b;
            c1 r1 = this.c;
            if (r4.g() == true) goto L9;
            WebEnvSettings r7 = new WebEnvSettings();
            r7.url = UriProvider.L0();
            c0 r8 = ServiceManagerProxy.d();
            Intrinsics.e(r8);
            ((com.yy.appbase.service.h0) r8.U(com.yy.appbase.service.h0.class)).loadUrl(r7);
            return;
        L9:
            if (e.q(((com.yy.hiyo.channel.cbase.context.c) r6.getMvpContext()).getContext()) == false) goto L11;
            ((RadioPresenter) r6.getPresenter(RadioPresenter.class)).ag(r0, r1);
            return;
        L11:
            e.D(((com.yy.hiyo.channel.cbase.context.c) r6.getMvpContext()).getContext(), new a(r6, r0, r1));
            return;
        }
    }

    public RadioBottomMorePresenter() {
        this.l = super.mf();
    }

    private final void Af(boolean r2) {
        com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.a r0 = nf();
        if (r0 == null) goto L6;
        r0.setVideoPkView(r2 ? 1 : 0);
        return;
    }

    static /* synthetic */ void Bf(RadioBottomMorePresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.Af(r1);
    }

    public static /* synthetic */ void Ff(RadioBottomMorePresenter r0, boolean r1, c1 r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.Ef(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.a tf(RadioBottomMorePresenter r0) {
        return r0.nf();
    }

    public static final /* synthetic */ boolean uf(RadioBottomMorePresenter r0) {
        return r0.C8();
    }

    public static final /* synthetic */ void vf(RadioBottomMorePresenter r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void wf(RadioBottomMorePresenter r0, boolean r1) {
        r0.Af(r1);
    }

    private final void xf() {
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Gf(WeakCommonCallback.d.a(this, new a(this)));
    }

    private final boolean yf() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(UserLinkMicPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).mf() == false) goto L7;
        return true;
    }

    private final boolean zf() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(VideoPkPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == false) goto L7;
        return true;
    }

    public final void Cf() {
        if (this.j != null) goto L5;
        this.j = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L5:
        f0 r0 = new f0.e().e(x0.k(R.string.tips_radio_video_close_dialog)).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new b(this)).a();
        h r1 = this.j;
        if (r1 == null) goto L9;
        r1.x(r0);
        return;
    }

    public final void Df() {
        if (this.j != null) goto L5;
        this.j = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L5:
        f0 r0 = new f0.e().e(x0.k(R.string.tips_radio_video_pk_close_dialog)).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new c(this)).a();
        h r1 = this.j;
        if (r1 == null) goto L9;
        r1.x(r0);
        return;
    }

    public final void Ef(boolean r4, @Nullable c1 r5) {
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Gf(WeakCommonCallback.d.a(this, new d(this, r4, r5)));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter, com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.b
    public void I7() {
        if (yf() == false) goto L6;
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.short_tips_is_linking);
        return;
    L6:
        j();
        if (getChannel().R2().yf().isVideoMode() == true) goto L10;
        Bf(this, false, 1, null);
    L10:
        if (zf() == false) goto L12;
        Df();
        return;
    L12:
        ((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).hg();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.a, this);
        z.i().p(com.yy.framework.core.e.e, this);
        xf();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter
    protected boolean mf() {
        return this.l;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.NOTIFICATION);
        int r0 = r7.a;
        if (r0 != com.yy.hiyo.channel.cbase.module.radio.c.a) goto L11;
        Object r8 = r7.b;
        if ((r8 instanceof Integer) == false) goto L18;
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.Int");
        if (((Integer) r8).intValue() != (-1)) goto L23;
        this.k = true;
        Ff(this, false, null, 2, null);
        return;
    L23:
        return;
    L18:
        return;
    L11:
        if (r0 != com.yy.framework.core.e.e) goto L20;
        Object r9 = r7.b;
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r9).booleanValue() == true) goto L15;
        return;
    L15:
        if (this.k == false) goto L22;
        Ff(this, true, null, 2, null);
        this.k = false;
        return;
    L22:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        z.i().t(com.yy.hiyo.channel.cbase.module.radio.c.a, this);
        z.i().t(com.yy.framework.core.e.e, this);
        super.onDestroy();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter, com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.b
    public void x6() {
        super.x6();
        j();
        if (getChannel().R2().yf().isVideoMode() == false) goto L5;
        Cf();
        f r0 = f.a;
        boolean r1 = false;
    L6:
        r0.P0(r1);
        return;
    L5:
        r1 = true;
        Ff(this, true, null, 2, null);
        r0 = f.a;
        goto L6
    }
}
