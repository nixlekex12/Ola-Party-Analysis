package com.yy.hiyo.ktvtool.space;

import android.os.Message;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.service.r0;
import com.yy.hiyo.channel.base.service.t1;
import com.yy.hiyo.channel.cbase.module.ktv.base.j;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.mediaservice.x;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c implements j<c>, com.yy.hiyo.channel.cbase.module.ktv.base.c, KTV3dPanelView.a {

    @NotNull
    public static final a h = null;

    @NotNull
    private final e0 a;

    @NotNull
    private final KTV3dService b;
    private KTV3dPanelView c;

    @NotNull
    private final t<Boolean> d;

    @Nullable
    private KTVAudioSettingPanelView f;

    @NotNull
    private final KTVAudioSettingPanelView.b g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements KTVAudioSettingPanelView.b {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void a(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "view");
            m.l("KTV3dPanelPresenter", "clickPauseBtn", new Object[0]);
            if (c.h(this.a) == false) goto L7;
            c.d(this.a).q();
            KTVAudioSettingPanelView r0 = c.f(this.a);
            if (r0 == null) goto L11;
            r0.P3(false);
            return;
        L11:
            return;
        L7:
            c.d(this.a).o();
            KTVAudioSettingPanelView r5 = c.f(this.a);
            if (r5 == null) goto L13;
            r5.P3(true);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void b(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            m.l("KTV3dPanelPresenter", "clickSkipBtn", new Object[0]);
            c.d(this.a).r();
            KTVAudioSettingPanelView r4 = c.f(this.a);
            if (r4 == null) goto L6;
            r4.t7();
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void c(boolean r4) {
            m.l("KTV3dPanelPresenter", "onStartTrackingTouch touchVoice:" + r4, new Object[0]);
            com.yy.hiyo.ktvtool.base.report.a.a.p(c.d(this.a).k().getChannel().e(), c.d(this.a).k().getChannel().R2().yf().getPluginId(), r4);
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void clickBack() {
            m.l("KTV3dPanelPresenter", "clickBack", new Object[0]);
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void d(int r4) {
            m.l("KTV3dPanelPresenter", "effectItemSelect id:" + r4, new Object[0]);
            if (c.l(this.a) == false) goto L5;
            c.p(this.a, r4);
            com.yy.hiyo.ktvtool.base.report.a.a.g(c.d(this.a).k().getChannel().e(), c.d(this.a).k().getChannel().R2().yf().getPluginId(), String.valueOf(r4));
            return;
        L5:
            ToastUtils.l(g.b, R.string.title_ktv_audio_no_permission);
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void e() {
            c.m(this.a, 0);
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void f(boolean r4) {
            com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
            if (r0 == null) goto L5;
            r0.u(r4);
        L5:
            c.d(this.a).getData().setInEarMode(r4);
            com.yy.hiyo.ktvtool.base.report.a.a.i(c.d(this.a).k().getChannel().e(), c.d(this.a).k().getChannel().R2().yf().getPluginId(), r4);
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void g() {
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void h() {
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void i() {
            m.l("KTV3dPanelPresenter", "closed", new Object[0]);
            KTVAudioSettingPanelView r0 = c.f(this.a);
            if (r0 == null) goto L6;
            r0.t7();
            return;
        }
    }

    static {
        h = new a(null);
    }

    public c(@NotNull e0 r2, @NotNull KTV3dService r3) {
        Intrinsics.checkNotNullParameter(r2, "panelLayer");
        Intrinsics.checkNotNullParameter(r3, "ktv3dService");
        this.a = r2;
        this.b = r3;
        this.d = new t(Boolean.FALSE);
        this.g = new b(this);
    }

    private final boolean R() {
        return this.b.a().isSinger();
    }

    private final void T(int r5) {
        m.l("KTV3dPanelPresenter", "setSoundEffect effectId:" + r5, new Object[0]);
        if (r5 >= 0) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r0 = this.b.k();
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.e0 r1 = r0.getChannel();
        if (r1 == null) goto L10;
        String r2 = r1.e();
    L12:
        if (p1.G(r2) == false) goto L16;
        c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        x r4 = (x) r3.U(x.class);
        Intrinsics.e(r2);
        com.yy.mediaservice.room.a r6 = r4.SE(r2, false);
        if (r6 == null) goto L16;
        r6.setSoundEffect(r5);
    L16:
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r7 = this.b.k();
        if (r7 == null) goto L24;
        com.yy.hiyo.channel.base.service.e0 r8 = r7.getChannel();
        if (r8 == null) goto L25;
        t1 r9 = r8.f3();
        if (r9 == null) goto L26;
        r9.c6();
        return;
    L26:
        return;
    L25:
        return;
    L24:
        return;
    L10:
        r2 = null;
        goto L12
    }

    private final void X(int r3) {
        if (ServiceManagerProxy.getService(r0.class) == null) goto L5;
        ((r0) ServiceManagerProxy.getService(r0.class)).Sw(r3);
    L5:
        T(r3);
    }

    public static final /* synthetic */ KTV3dService d(c r0) {
        return r0.b;
    }

    private final boolean d0() {
        if (this.b.a().getStatus() != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public static final /* synthetic */ KTVAudioSettingPanelView f(c r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean h(c r0) {
        return r0.d0();
    }

    public static final /* synthetic */ boolean l(c r0) {
        return r0.R();
    }

    public static final /* synthetic */ void m(c r0, int r1) {
        r0.T(r1);
    }

    public static final /* synthetic */ void p(c r0, int r1) {
        r0.X(r1);
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void A() {
        this.b.u();
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void C() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.cbase.d.P;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void D() {
        this.b.getData().setExpand(true);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public void D3() {
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1 = this.b.k();
        Intrinsics.e(r1);
        FragmentActivity r2 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "ktv3dService.getChannelContext()!!.context");
        this.c = new KTV3dPanelView(r2, null, 2, null);
        P().setClickListener(this);
        P().jc(this.b);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public void D6() {
        this.d.q(Boolean.TRUE);
        P().onDestroy();
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void E(long r3) {
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r0 = this.b.k();
        if (r0 == null) goto L8;
        ProfileCardPresenter r1 = (ProfileCardPresenter) r0.getPresenter(ProfileCardPresenter.class);
        if (r1 == null) goto L9;
        r1.Af(r3, OpenProfileFrom.FROM_OTHER);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void I() {
        if (this.f != null) goto L5;
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1 = this.b.k();
        Intrinsics.e(r1);
        FragmentActivity r2 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "ktv3dService.getChannelContext()!!.context");
        KTVAudioSettingPanelView r0 = new KTVAudioSettingPanelView(r2, this.a);
        this.f = r0;
        Intrinsics.e(r0);
        r0.setBackgroundResource(R.drawable.shape_272735);
    L5:
        KTVAudioSettingPanelView r3 = this.f;
        Intrinsics.e(r3);
        r3.setOnSettingPanelListener(this.g);
        KTVAudioSettingPanelView r4 = this.f;
        Intrinsics.e(r4);
        r4.H3(false, R(), d0());
        KTVAudioSettingPanelView r5 = this.f;
        Intrinsics.e(r5);
        r5.setInEarMode(this.b.getData().isInEarMode());
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void J(boolean r6) {
        if (r6 == false) goto L16;
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r7 = this.b.k();
        if (r7 == null) goto L9;
        com.yy.hiyo.channel.base.service.e0 r8 = r7.getChannel();
        if (r8 == null) goto L9;
        String r9 = r8.e();
    L11:
        if (p1.G(r9) == false) goto L29;
        x r0 = (x) ServiceManagerProxy.getService(x.class);
        Intrinsics.e(r9);
        com.yy.mediaservice.room.a r10 = x.a.a(r0, r9, false, 2, null);
        if (r10 == null) goto L15;
        r10.f0(this.b.a().getUid(), 0);
    L15:
        this.b.getData().getCurSinging().setMuted(true);
        return;
    L29:
        return;
    L9:
        r9 = null;
        goto L11
    L16:
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r11 = this.b.k();
        if (r11 == null) goto L21;
        com.yy.hiyo.channel.base.service.e0 r12 = r11.getChannel();
        if (r12 == null) goto L21;
        String r13 = r12.e();
    L23:
        if (p1.G(r13) == false) goto L31;
        x r1 = (x) ServiceManagerProxy.getService(x.class);
        Intrinsics.e(r13);
        com.yy.mediaservice.room.a r14 = x.a.a(r1, r13, false, 2, null);
        if (r14 == null) goto L27;
        r14.f0(this.b.a().getUid(), 100);
    L27:
        this.b.getData().getCurSinging().setMuted(false);
        return;
    L31:
        return;
    L21:
        r13 = null;
        goto L23
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void K() {
        this.b.v();
    }

    @NotNull
    public final KTV3dPanelView P() {
        KTV3dPanelView r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("panelView");
        return null;
    }

    public final void Q() {
        if (Intrinsics.c(this.d.f(), Boolean.TRUE) == false) goto L5;
        return;
    L5:
        P().lc();
    }

    public final void U(@Nullable Function0<Unit> r3) {
        if (Intrinsics.c(this.d.f(), Boolean.TRUE) == false) goto L5;
        return;
    L5:
        P().uc(r3);
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void a() {
        this.b.getData().setExpand(false);
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    @NotNull
    public LiveData<Boolean> isDestroyData() {
        return this.d;
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void v() {
        this.b.p();
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void w() {
        this.b.B();
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void y() {
        this.b.b();
    }

    @Override // com.yy.hiyo.ktvtool.space.KTV3dPanelView.a
    public void z() {
        this.b.r();
    }
}
