package com.yy.hiyo.channel.plugins.radio;

import android.os.Message;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.c1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.debug.DebugPresenter;
import com.yy.hiyo.channel.component.music.musicplayer.MusicPlayerPresenter;
import com.yy.hiyo.channel.module.recommend.base.bean.f0;
import com.yy.hiyo.channel.plugins.radio.bottommore.RadioBottomMorePresenter;
import com.yy.hiyo.channel.plugins.radio.forecast.ForeCastPresenter;
import com.yy.hiyo.channel.plugins.radio.ktv.VideoLyricViewModel;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.radio.IRadioPluginPresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.carousel.Notify;
import net.ihago.channel.srv.carousel.ShowStartNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class RadioPresenter extends IRadioPluginPresenter implements com.yy.hiyo.channel.plugins.radio.c, com.yy.framework.core.t {

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.d l;

    @Nullable
    private com.yy.hiyo.proto.callback.f<Notify> m;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.ktv.base.h n;

    @Nullable
    private SceneAudioConfig o;

    @NotNull
    private final kotlin.j p;
    private boolean q;
    private boolean r;
    private int s;

    @NotNull
    private final CopyOnWriteArrayList<WeakReference<com.yy.hiyo.channel.plugins.radio.b>> t;

    @Nullable
    private com.yy.hiyo.channel.module.endpage.data.d u;

    @NotNull
    private final a v;

    public static final class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ RadioPresenter a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.RadioPresenter$a$a, reason: collision with other inner class name */
        public static final class C1625a implements com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> {
            final /* synthetic */ boolean a;
            final /* synthetic */ RadioPresenter b;

            C1625a(boolean r1, RadioPresenter r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.cbase.module.radio.b r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                com.yy.base.logger.m.d("RadioPresenter", "onPluginInfoChanged getRadioConfig error", new Object[0]);
            }

            public void a(@Nullable com.yy.hiyo.channel.cbase.module.radio.b r1, @NotNull Object... r2) {
                Intrinsics.checkNotNullParameter(r2, "ext");
                if (this.a == false) goto L5;
                this.b.Yf();
                return;
            L5:
                this.b.Cf();
            }
        }

        a(RadioPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@Nullable String r5, @Nullable ChannelPluginData r6) {
            Boolean r7 = null;
            if (r6 == null) goto L5;
            Boolean r0 = (Boolean) r6.getExt("is_ktv_open", Boolean.FALSE);
        L7:
            if (r0 != null) goto L9;
            boolean r1 = false;
        L10:
            com.yy.base.logger.m.l("RadioPresenter", "onPluginInfoChanged isKTVOpen=" + r1, new Object[0]);
            RadioPresenter r2 = this.a;
            r2.Gf(new C1625a(r1, r2));
            if (r6 == null) goto L14;
            r7 = Boolean.valueOf(r6.isVideoMode());
        L14:
            if (com.yy.appbase.extension.a.a(r7) == false) goto L17;
            this.a.If().T0(true);
            return;
        L17:
            return;
        L9:
            r1 = r0.booleanValue();
            goto L10
        L5:
            r0 = null;
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(@Nullable String r12, boolean r13) {
            com.yy.base.logger.m.l("RadioPresenter", "onVideoModeChanged isVideoMode: " + r13, new Object[0]);
            com.yy.hiyo.channel.cbase.channelhiido.f r2 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
            if (r13 == false) goto L5;
            String r3 = "1";
        L6:
            r2.S0(r3);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.s5(r13);
            c0 r4 = ServiceManagerProxy.d();
            GiftHandlerParam r5 = null;
            if (r4 == null) goto L11;
            com.yy.hiyo.wallet.base.k r6 = (com.yy.hiyo.wallet.base.k) r4.U(com.yy.hiyo.wallet.base.k.class);
            if (r6 == null) goto L11;
            com.yy.hiyo.wallet.base.revenue.prop.e r7 = r6.qm(r12);
        L13:
            if (((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).Eb(VideoPkPresenter.class) == false) goto L15;
            boolean r8 = ((VideoPkPresenter) this.a.getPresenter(VideoPkPresenter.class)).nf();
        L17:
            if (this.a.B() == 14) goto L19;
        L21:
            boolean r9 = false;
        L22:
            if (r9 == false) goto L24;
            String r10 = ((IRadioModulePresenter) this.a.getPresenter(IRadioModulePresenter.class)).Cf();
        L25:
            com.yy.base.logger.m.l("RadioPresenter", "onVideoModeChanged isInRadioCloudGame: " + r9 + ", radioCloudGameId: " + r10, new Object[0]);
            if (r7 == null) goto L28;
            r5 = r7.e();
        L28:
            GiftHandlerParam r11 = r5;
            if (r11 == null) goto L32;
            com.yy.hiyo.channel.gift.c r0 = com.yy.hiyo.channel.gift.c.a;
            String r14 = this.a.getChannel().R2().yf().getPluginId();
            Intrinsics.checkNotNullExpressionValue(r14, "channel.pluginService.curPluginData.pluginId");
            r11.setChannelId(r0.a(14, r14, r13, r8, r9, r10));
        L32:
            RadioPresenter r1 = this.a;
            if (r13 == false) goto L35;
            r1.Vf(1);
        L36:
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).Gh();
            RadioPresenter.wf(this.a).m(r13);
            return;
        L35:
            r1.Vf(0);
            goto L36
        L24:
            r10 = null;
            goto L25
        L19:
            if (((IRadioModulePresenter) this.a.getPresenter(IRadioModulePresenter.class)).uf() == false) goto L21;
            r9 = true;
            goto L22
        L15:
            r8 = false;
        L11:
            r7 = null;
            goto L13
        L5:
            r3 = "2";
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    public static final class b implements com.yy.hiyo.channel.plugins.radio.service.notify.c {
        final /* synthetic */ RadioPresenter a;

        b(RadioPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.service.notify.c
        public void bd(long r4) {
            if (this.a.isDestroyed() == true) goto L6;
            com.yy.base.logger.m.l("RadioPresenter", "showAutoShowRemind: " + r4, new Object[0]);
            ((ForeCastPresenter) this.a.getPresenter(ForeCastPresenter.class)).bd(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.service.notify.c
        public void ea(@NotNull ShowStartNotify r4, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            if (Intrinsics.c(this.a.e(), r4.cid) == true) goto L9;
            RadioPresenter.yf(this.a, r4, r5);
            com.yy.hiyo.channel.base.hiido.a r0 = com.yy.hiyo.channel.base.hiido.a.a;
            Intrinsics.e(r5);
            String r6 = r4.cid;
            Intrinsics.checkNotNullExpressionValue(r6, "notify.cid");
            r0.t("push_receive", r5, "2", r6);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.service.notify.c
        public void p4(long r4) {
            if (this.a.isDestroyed() == true) goto L6;
            com.yy.base.logger.m.l("RadioPresenter", "showStopShowRemind: " + r4, new Object[0]);
            ((ForeCastPresenter) this.a.getPresenter(ForeCastPresenter.class)).p4(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.service.notify.c
        public void ze(@NotNull String r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "cid");
            this.a.Bf(r2, r3);
        }
    }

    public static final class c implements com.yy.appbase.floatnotice.b {
        final /* synthetic */ String a;
        final /* synthetic */ ShowStartNotify b;

        c(String r1, ShowStartNotify r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.floatnotice.b
        public void BE(@NotNull com.yy.appbase.floatnotice.a r5) {
            Intrinsics.checkNotNullParameter(r5, "info");
            com.yy.hiyo.channel.base.hiido.a r6 = com.yy.hiyo.channel.base.hiido.a.a;
            String r0 = this.a;
            Intrinsics.e(r0);
            String r1 = this.b.cid;
            Intrinsics.checkNotNullExpressionValue(r1, "notify.cid");
            r6.t("push_show", r0, "2", r1);
        }

        @Override // com.yy.appbase.floatnotice.b
        public void Lx(@NotNull com.yy.appbase.floatnotice.a r2) {
            Intrinsics.checkNotNullParameter(r2, "info");
        }

        @Override // com.yy.appbase.floatnotice.b
        public void NC(@NotNull com.yy.appbase.floatnotice.a r5) {
            Intrinsics.checkNotNullParameter(r5, "info");
            Message r6 = Message.obtain();
            r6.what = com.yy.appbase.a.d.f;
            EnterParam r0 = EnterParam.obtain(this.b.cid, 40);
            r0.setExtra("needPushReport", Boolean.TRUE);
            r0.setExtra("pushId", this.a);
            r0.setExtra("pushState", "2");
            r6.obj = r0;
            com.yy.framework.core.v.r().v(r6);
            com.yy.hiyo.channel.base.hiido.a r7 = com.yy.hiyo.channel.base.hiido.a.a;
            String r1 = this.a;
            Intrinsics.e(r1);
            String r2 = this.b.cid;
            Intrinsics.checkNotNullExpressionValue(r2, "notify.cid");
            r7.t("push_click", r1, "2", r2);
        }

        @Override // com.yy.appbase.floatnotice.b
        public void Zr(@NotNull com.yy.appbase.floatnotice.a r2) {
            Intrinsics.checkNotNullParameter(r2, "info");
        }

        @Override // com.yy.appbase.floatnotice.b
        public void j6(@NotNull com.yy.appbase.floatnotice.a r2) {
            Intrinsics.checkNotNullParameter(r2, "info");
        }
    }

    public static final class d implements com.yy.hiyo.channel.cbase.module.ktv.base.g {
        final /* synthetic */ RadioPresenter a;

        public static final class a implements com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> {
            final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.ktv.base.k> a;

            a(com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.ktv.base.k> r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.cbase.module.radio.b r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                com.yy.base.logger.m.d("RadioPresenter", "mRadioKTVController getRadioConfig error", new Object[0]);
            }

            public void a(@Nullable com.yy.hiyo.channel.cbase.module.radio.b r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.ktv.base.k> r4 = this.a;
                if (r4 == null) goto L6;
                r4.O1(r2, new Object[0]);
                return;
            }
        }

        d(RadioPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public int B() {
            return 14;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void C() {
            com.yy.hiyo.channel.cbase.module.ktv.base.g.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void D(long r1) {
            com.yy.hiyo.channel.cbase.module.ktv.base.g.a.c(this, r1);
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void E() {
            this.a.Zf(false);
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void F(@Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.ktv.base.k> r3) {
            this.a.Gf(new a(r3));
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        @NotNull
        public YYFrameLayout G() {
            com.yy.hiyo.channel.cbase.c r0 = RadioPresenter.xf(this.a);
            Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
            return ((RadioPage) r0).h0();
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void H(long r1) {
            com.yy.hiyo.channel.cbase.module.ktv.base.g.a.b(this, r1);
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        @NotNull
        public e0 a() {
            e0 r0 = RadioPresenter.xf(this.a).r().getPanelLayer();
            Intrinsics.checkNotNullExpressionValue(r0, "page.getWindow().panelLayer");
            return r0;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.base.g
        public void q(boolean r1) {
            com.yy.hiyo.channel.cbase.module.ktv.base.g.a.d(this, r1);
        }
    }

    public RadioPresenter() {
        this.l = new com.yy.hiyo.channel.plugins.radio.d();
        this.p = kotlin.k.b(new RadioPresenter$mScreenSwipeHelper$2(this));
        this.s = -1;
        this.t = new CopyOnWriteArrayList();
        this.v = new a(this);
    }

    private final void Af() {
        boolean r0 = false;
        com.yy.base.logger.m.l("RadioPresenter", "addVideoEvent", new Object[0]);
        this.q = true;
        com.yy.hiyo.channel.cbase.channelhiido.f.a.l(getChannel());
        boolean r1 = getChannel().R2().yf().isVideoMode();
        getChannel().R2().Y2(this.v);
        Ff().m(r1);
        com.yy.hiyo.channel.base.service.plugin.a r2 = getChannel().R2();
        if (r2 == null) goto L7;
        ChannelPluginData r3 = r2.yf();
        if (r3 == null) goto L7;
        Boolean r4 = (Boolean) r3.getExt("is_ktv_open", Boolean.FALSE);
    L8:
        if (r4 == null) goto L11;
        r0 = r4.booleanValue();
    L11:
        if (r0 == false) goto L13;
        Yf();
    L13:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.s5(r1);
        return;
    L7:
        r4 = null;
        goto L8
    }

    private final com.yy.hiyo.channel.cbase.module.radio.screen.h Ff() {
        return (com.yy.hiyo.channel.cbase.module.radio.screen.h) this.p.getValue();
    }

    private final void Lf() {
        View r0 = If().p0();
        com.yy.hiyo.channel.cbase.module.radio.screen.h r1 = Ff();
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        View r4 = bf().o();
        RelativeLayout r5 = ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r5, "window.extLayer");
        r1.g(r2, r0, r4, r5, getChannel().x());
        if (ff() == true) goto L5;
    L10:
        If().I0(new u(this));
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == true) goto L10;
        com.yy.weight.extensions.k.Y(r0);
        goto L10
    L7:
        r3 = false;
        goto L8
    }

    private static final void Mf(RadioPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.isDestroyed() == false) goto L5;
        return;
    L5:
        ((RadioTopBarPresenter) r0.getPresenter(RadioTopBarPresenter.class)).Ig();
    }

    private final void Of() {
        boolean r0 = false;
        com.yy.base.logger.m.l("RadioPresenter", "onMiniClose", new Object[0]);
        this.q = true;
        this.r = false;
        com.yy.hiyo.channel.cbase.channelhiido.f.a.l(getChannel());
        boolean r1 = getChannel().R2().yf().isVideoMode();
        Ff().m(r1);
        com.yy.hiyo.channel.base.service.plugin.a r2 = getChannel().R2();
        if (r2 == null) goto L7;
        ChannelPluginData r3 = r2.yf();
        if (r3 == null) goto L7;
        Boolean r4 = (Boolean) r3.getExt("is_ktv_open", Boolean.FALSE);
    L8:
        if (r4 == null) goto L11;
        r0 = r4.booleanValue();
    L11:
        if (r0 == false) goto L13;
        Yf();
    L13:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.s5(r1);
        return;
    L7:
        r4 = null;
        goto L8
    }

    private final void Pf() {
        com.yy.base.logger.m.l("RadioPresenter", "onMiniOpen", new Object[0]);
        this.q = false;
        this.r = true;
    }

    private final void Qf() {
        com.yy.base.logger.m.l("RadioPresenter", "onVideoWatchQuit", new Object[0]);
    }

    private final void Xf(ShowStartNotify r10, String r11) {
        String r0 = r10.avatar;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.avatar");
        com.yy.appbase.floatnotice.c r1 = new com.yy.appbase.floatnotice.c(0, r0);
        String r2 = r10.Title;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.Title");
        com.yy.appbase.floatnotice.d r3 = new com.yy.appbase.floatnotice.d(r2);
        String r4 = r10.Content;
        Intrinsics.checkNotNullExpressionValue(r4, "notify.Content");
        com.yy.appbase.floatnotice.d r5 = new com.yy.appbase.floatnotice.d(r4);
        String r6 = x0.k(R.string.btn_enter);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.btn_enter)");
        com.yy.appbase.floatnotice.a r8 = new com.yy.appbase.floatnotice.a(r1, null, r3, r5, new com.yy.appbase.floatnotice.d(r6), 5000);
        String r7 = r10.cid;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.cid");
        r8.u("cid", r7);
        r8.y(new c(r11, r10));
        r8.h(new String[]{"ChannelWindow"});
        com.yy.framework.core.v.r().e(com.yy.hiyo.im.m.s, r8);
    }

    private final void bg() {
        com.yy.hiyo.proto.callback.f<Notify> r0 = this.m;
        if (r0 == null) goto L6;
        r.o().S(r0);
        return;
    }

    private final boolean d7() {
        return ((RadioNewPresenter) getPresenter(RadioNewPresenter.class)).d7();
    }

    public static /* synthetic */ void vf(RadioPresenter r0, View r1) {
        Mf(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.screen.h wf(RadioPresenter r0) {
        return r0.Ff();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.c xf(RadioPresenter r0) {
        return r0.bf();
    }

    public static final /* synthetic */ void yf(RadioPresenter r0, ShowStartNotify r1, String r2) {
        r0.Xf(r1, r2);
    }

    private final void zf() {
        d1 r0 = getChannel().t3();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L27;
        d1 r3 = getChannel().t3();
        if (r3 != null) goto L12;
    L14:
        r1 = false;
    L15:
        if (r1 == true) goto L29;
        ChannelDetailInfo r4 = getChannel().x().U5(null);
        if (r4 == null) goto L22;
        ChannelInfo r5 = r4.baseInfo;
        if (r5 == null) goto L22;
        long r6 = r5.ownerUid;
    L23:
        long r7 = r6;
        UserInfoKS r8 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r8, "getService(\n            …nfo(AccountUtil.getUid())");
        String r9 = x0.k(R.string.short_tips_enter_channel);
        PureTextMsg r10 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().j0(e(), r9, getChannel().t3().d4(), r7, r8);
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r11 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r11 == null) goto L28;
        r11.b8(r10);
        return;
    L28:
        return;
    L22:
        r6 = 0;
        goto L23
    L29:
        return;
    L12:
        if (r3.N() != true) goto L14;
    L27:
        return;
    L5:
        if (r0.S1() != true) goto L7;
        r2 = true;
        goto L8
    }

    protected void Bf(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        if (isDestroyed() == true) goto L6;
        com.yy.base.logger.m.l("RadioPresenter", "autoChangeRoom cid: " + r4, new Object[0]);
        ((ForeCastPresenter) getPresenter(ForeCastPresenter.class)).ze(r4, r5);
        return;
    }

    public final void Cf() {
        com.yy.hiyo.channel.cbase.module.ktv.base.h r0 = this.n;
        if (r0 == null) goto L12;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        this.n = null;
        SceneAudioConfig r1 = this.o;
        if (r1 == null) goto L13;
        t0 r2 = getChannel().D3();
        if (r2 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue(r2, "mediaService");
        t0.a.c(r2, r1, false, 2, null);
        return;
    L14:
        return;
    L13:
        return;
    }

    public int Df() {
        return this.s;
    }

    @Nullable
    protected final com.yy.hiyo.proto.callback.f<Notify> Ef() {
        return this.m;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r13, boolean r14) {
        Intrinsics.checkNotNullParameter(r13, "page");
        super.Fc(r13, r14);
        com.yy.base.logger.m.l("RadioPresenter", "onPageAttach,mMiniOpen:" + this.r + ' ', new Object[0]);
        if (r14 == true) goto L7;
        Lf();
        zf();
        If().Q0(d7(), this.s, getChannel().R2().yf().isVideoMode());
        if (com.yy.appbase.account.b.n() != getChannel().getOwnerUid()) goto L9;
        this.u = new com.yy.hiyo.channel.module.endpage.data.d(com.yy.hiyo.channel.cbase.utils.a.b(), 0, 0, 0, null, 16, null);
        getChannel().x().M0(this.u);
    L9:
        if (this.q == true) goto L18;
        Af();
        if (this.s >= 0) goto L13;
    L16:
        Vf(getChannel().R2().yf().isVideoMode() ? 1 : 0);
        return;
    L13:
        if (((VideoPresenter) getPresenter(VideoPresenter.class)).nf() == false) goto L15;
        return;
    L15:
        if (((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).bg() == false) goto L16;
        return;
    L18:
        return;
    L7:
        If().T0(true);
        goto L9
    }

    public void Gf(@Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> r2) {
        this.l.c(r2);
    }

    @Nullable
    public com.yy.hiyo.channel.cbase.module.ktv.base.h Hf() {
        return this.n;
    }

    @NotNull
    public RadioPage If() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        return (RadioPage) r0;
    }

    @NotNull
    public final View Jf() {
        return If().p0();
    }

    public final void Kf(@NotNull f0 r2) {
        Intrinsics.checkNotNullParameter(r2, "miniInfo");
        if (r2.c() == false) goto L8;
        if (this.q == false) goto L11;
        Pf();
        return;
    L11:
        return;
    L8:
        if (this.r == false) goto L13;
        Of();
        return;
    }

    protected void Nf() {
        if (getChannel().t3().N() == false) goto L6;
        BasePresenter r0 = getPresenter(RadioBottomMorePresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(RadioBottomMorePresenter::class.java)");
        RadioBottomMorePresenter.Ff((RadioBottomMorePresenter) r0, true, null, 2, null);
        return;
    }

    protected final void Rf(@NotNull com.yy.hiyo.channel.plugins.radio.service.notify.b r2) {
        Intrinsics.checkNotNullParameter(r2, "proxy");
        r2.d(new b(this));
    }

    protected void Sf() {
        com.yy.hiyo.channel.plugins.radio.service.notify.b r0 = new com.yy.hiyo.channel.plugins.radio.service.notify.b();
        Rf(r0);
        this.m = new com.yy.hiyo.channel.plugins.radio.service.notify.a(r0);
        r.o().B(this.m);
    }

    public final void Tf() {
        int r0 = com.yy.base.utils.d1.l("key_use_source_watch", -1);
        if (com.yy.base.utils.g.e() == false) goto L10;
        if (r0 != 0) goto L6;
        String r1 = "强制cdn";
    L11:
        String r2 = com.yy.base.utils.d1.p("key_live_video_codec", "");
        if (Intrinsics.c(r2, "h264") == false) goto L15;
        String r3 = "优先 h264";
    L18:
        ((DebugPresenter) getPresenter(DebugPresenter.class)).nf("prefer " + r1 + "  " + r3);
        return;
    L15:
        if (Intrinsics.c(r2, "h265") == false) goto L17;
        r3 = "优先 h265";
        goto L18
    L17:
        r3 = "";
        goto L18
    L6:
        if (r0 != 1) goto L10;
        r1 = "强制源流";
    L10:
        r1 = "cdn";
        goto L11
    }

    protected final void Uf(@Nullable com.yy.hiyo.proto.callback.f<Notify> r1) {
        this.m = r1;
    }

    public void Vf(int r11) {
        boolean r0 = true;
        com.yy.base.logger.m.l("RadioPresenter", "setVideoModel videoModel: %d", new Object[]{Integer.valueOf(r11)});
        if (this.s != r11) goto L5;
        return;
    L5:
        z.i().l(y.a(com.yy.hiyo.channel.cbase.module.radio.c.e));
        boolean r1 = d7();
        If().Q0(r1, r11, getChannel().R2().yf().isVideoMode());
        Iterator<T> r2 = this.t.iterator();
    L7:
        if (r2.hasNext() == false) goto L12;
        com.yy.hiyo.channel.plugins.radio.b r4 = (com.yy.hiyo.channel.plugins.radio.b) ((WeakReference) r2.next()).get();
        if (r4 == null) goto L7;
        r4.Da(r1, r11, getChannel().R2().yf().isVideoMode());
        goto L7
    L12:
        if (com.yy.appbase.account.b.n() != getChannel().getOwnerUid()) goto L27;
        com.yy.hiyo.channel.module.endpage.data.d r3 = this.u;
        if (r3 == null) goto L27;
        long r5 = com.yy.hiyo.channel.cbase.utils.a.b();
        long r6 = r3.a();
        if (1 <= r6) goto L18;
    L20:
        r0 = false;
    L21:
        if (r0 == false) goto L27;
        if (this.s != 0) goto L25;
        r3.h(r3.c() + ((int) ((r5 - r3.a()) / ((long) 1000))));
    L26:
        r3.i(r3.c() + r3.e());
        r3.f(r5);
        goto L27
    L25:
        r3.j(r3.e() + ((int) ((r5 - r3.a()) / ((long) 1000))));
        goto L26
    L18:
        if (r6 >= r5) goto L20;
    L27:
        this.s = r11;
    }

    public final void Wf(boolean r2) {
        Ff().k(r2);
    }

    public final void Yf() {
        if (this.n == null) goto L5;
        return;
    L5:
        c0 r0 = ServiceManagerProxy.c();
        if (r0 == null) goto L10;
        com.yy.hiyo.ktvtool.base.service.d r1 = (com.yy.hiyo.ktvtool.base.service.d) r0.U(com.yy.hiyo.ktvtool.base.service.d.class);
        if (r1 == null) goto L10;
        T r2 = getMvpContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext");
        com.yy.hiyo.channel.cbase.module.ktv.base.h r3 = r1.As((com.yy.hiyo.channel.cbase.context.c) r2, new d(this));
    L11:
        this.n = r3;
        if (r3 == null) goto L14;
        r3.c();
    L14:
        com.yy.hiyo.channel.cbase.module.ktv.base.h r4 = this.n;
        if (r4 == null) goto L17;
        r4.e(getChannel().R2().yf().isVideoMode());
    L17:
        ((MusicPlayerPresenter) getPresenter(MusicPlayerPresenter.class)).jg(false);
        ((VideoLyricViewModel) getViewModel(VideoLyricViewModel.class)).pf(getChannel().R2().yf().isVideoMode());
        t0 r5 = getChannel().D3();
        if (r5 == null) goto L20;
        SceneAudioConfig r6 = r5.pc();
    L21:
        this.o = r6;
        t0 r7 = getChannel().D3();
        if (r7 == null) goto L25;
        t0.a.c(r7, SceneAudioConfig.Companion.e(), false, 2, null);
        return;
    L25:
        return;
    L20:
        r6 = null;
    L10:
        r3 = null;
        goto L11
    }

    public void Zf(boolean r3) {
        this.l.d(e(), r3);
    }

    public void ag(boolean r3, @Nullable c1 r4) {
        this.l.e(e(), r3, r4);
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Cf();
    }

    public void cg() {
        If().c1();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    public final void dg(int r5) {
        boolean r0 = d7();
        Iterator<T> r1 = this.t.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        com.yy.hiyo.channel.plugins.radio.b r2 = (com.yy.hiyo.channel.plugins.radio.b) ((WeakReference) r1.next()).get();
        if (r2 == null) goto L4;
        r2.Q5(r0, r5, getChannel().R2().yf().isVideoMode());
        goto L4
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        com.yy.base.logger.m.l("RadioPlugin_" + getChannel().e(), "，RadioPresenter create!", new Object[0]);
        Sf();
        EnterParam r5 = getChannel().v();
        if (r5 == null) goto L5;
        Boolean r6 = (Boolean) r5.getExtra("auto_changed_live_room", Boolean.FALSE);
    L7:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L12;
        com.yy.base.logger.m.l("RadioPresenter", "isAutoChangedRoom", new Object[0]);
        Nf();
        EnterParam r7 = getChannel().v();
        if (r7 == null) goto L13;
        r7.setExtra("auto_changed_live_room", Boolean.FALSE);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r6 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.radio.c
    public void l5(@NotNull com.yy.hiyo.channel.plugins.radio.b r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        WeakReference<com.yy.hiyo.channel.plugins.radio.b> r0 = new WeakReference(r3);
        this.t.add(r0);
        if (r4 == false) goto L8;
        com.yy.hiyo.channel.plugins.radio.b r5 = r0.get();
        if (r5 == null) goto L9;
        r5.Da(d7(), this.s, getChannel().R2().yf().isVideoMode());
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        if (ff() == false) goto L5;
        Ff().c();
    L5:
        Ff().i(ff());
        super.onDestroy();
        bg();
        Qf();
        Cf();
        this.t.clear();
        getChannel().R2().k1(this.v);
        Ff().h();
        this.u = null;
        If().J();
        If().E0();
        If().I0(null);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.radio.IRadioPluginPresenter
    public void tf() {
        if (isInited() == true) goto L5;
        return;
    L5:
        if (isDestroyed() == false) goto L7;
        return;
    L7:
        ((ProxyPresenter) getPresenter(ProxyPresenter.class)).qf().j5(false);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.radio.IRadioPluginPresenter
    public boolean uf() {
        return Ff().f();
    }
}
