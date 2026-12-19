package com.yy.hiyo.amongus;

import android.animation.Animator;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYImageButton;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class AmongUsWindow extends LifecycleWindow2 {

    @NotNull
    public static final a v = null;

    @NotNull
    private final com.yy.hiyo.mvp.base.h f;

    @NotNull
    private final com.yy.hiyo.amongus.c g;

    @NotNull
    private com.yy.hiyo.amongus.c.b h;

    @NotNull
    private YYRelativeLayout i;

    @NotNull
    private YYSvgaImageView j;

    @NotNull
    private YYSvgaImageView k;

    @NotNull
    private YYSvgaImageView l;

    @NotNull
    private SVGAImageView m;

    @NotNull
    private YYTextView n;

    @NotNull
    private YYTextView o;

    @NotNull
    private YYButton p;

    @NotNull
    private YYButton q;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> r;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> s;

    @Nullable
    private com.yy.appbase.unifyconfig.config.m.a t;

    @Nullable
    private Animator u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ AmongUsWindow a;

        b(AmongUsWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L6;
            AmongUsWindow.Fc(this.a).JO();
            return;
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ AmongUsWindow a;

        c(AmongUsWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L6;
            AmongUsWindow.Fc(this.a).GO();
            return;
        }
    }

    public static final class d implements com.opensource.svgaplayer.e {
        private int a;
        final /* synthetic */ AmongUsWindow b;

        d(AmongUsWindow r1) {
            this.b = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
            if (this.a != 0) goto L5;
            com.yy.base.logger.m.l("AmongUsWindow", "load matching play once", new Object[0]);
            AmongUsWindow.Mc(this.b).q(Boolean.TRUE);
        L5:
            this.a++;
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class e implements h0 {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> a;

        e(com.yy.appbase.callback.b<Boolean> r1) {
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
            this.a.O1(Boolean.TRUE, new Object[0]);
        }
    }

    public static final class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ AmongUsWindow a;

        f(AmongUsWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            AmongUsWindow.Kc(this.a).A();
            Animator r3 = AmongUsWindow.Ic(this.a);
            if (r3 == null) goto L5;
            r3.setTarget(AmongUsWindow.Jc(this.a));
        L5:
            Animator r4 = AmongUsWindow.Ic(this.a);
            if (r4 == null) goto L9;
            r4.start();
            return;
        }
    }

    static {
        v = new a(null);
    }

    public AmongUsWindow(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.hiyo.amongus.c r3, @NotNull com.yy.hiyo.amongus.c.b r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "controller");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        super(r2, r3, "AmongUsWindow");
        this.f = r2;
        this.g = r3;
        this.h = r4;
        this.r = new com.yy.appbase.safelivedata.a();
        this.s = new com.yy.appbase.safelivedata.a();
        com.yy.hiyo.amongus.base.c.b(false);
        View.inflate(getContext(), R.layout.window_among_us, getBaseLayer());
        View r5 = findViewById(R.id.amongUsToolbar);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.amongUsToolbar)");
        this.i = (YYRelativeLayout) r5;
        View r6 = findViewById(R.id.svga_among_us);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.svga_among_us)");
        this.j = (YYSvgaImageView) r6;
        View r7 = findViewById(R.id.svga_among_us_matching);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.svga_among_us_matching)");
        this.k = (YYSvgaImageView) r7;
        View r8 = findViewById(R.id.svga_among_us_bg);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.svga_among_us_bg)");
        this.l = (YYSvgaImageView) r8;
        View r9 = findViewById(R.id.tvSubTitle);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.tvSubTitle)");
        this.n = (YYTextView) r9;
        View r10 = findViewById(R.id.tvMatching);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.tvMatching)");
        this.o = (YYTextView) r10;
        View r11 = findViewById(R.id.btn_random_match);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.btn_random_match)");
        this.p = (YYButton) r11;
        View r12 = findViewById(R.id.btn_friend_match);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.btn_friend_match)");
        this.q = (YYButton) r12;
        com.yy.appbase.unifyconfig.config.a r13 = UnifyConfig.INSTANCE.getConfigData(BssCode.AMONG_US_CONFIG);
        com.yy.appbase.unifyconfig.config.m.a r14 = null;
        if ((r13 instanceof com.yy.appbase.unifyconfig.config.m) == false) goto L5;
        com.yy.appbase.unifyconfig.config.m r15 = (com.yy.appbase.unifyconfig.config.m) r13;
    L6:
        if (r15 == null) goto L8;
        r14 = r15.a();
    L8:
        this.t = r14;
        View r16 = findViewById(R.id.svga_finger);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.svga_finger)");
        this.m = (SVGAImageView) r16;
        return;
    L5:
        r15 = null;
        goto L6
    }

    public static /* synthetic */ void Ac(AmongUsWindow r0, View r1) {
        Yc(r0, r1);
    }

    public static /* synthetic */ void Bc(AmongUsWindow r0, View r1) {
        ad(r0, r1);
    }

    public static /* synthetic */ void Cc(AmongUsWindow r0, View r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void Ec(AmongUsWindow r0, Boolean r1) {
        bd(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.amongus.c Fc(AmongUsWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ Animator Ic(AmongUsWindow r0) {
        return r0.u;
    }

    public static final /* synthetic */ YYButton Jc(AmongUsWindow r0) {
        return r0.p;
    }

    public static final /* synthetic */ SVGAImageView Kc(AmongUsWindow r0) {
        return r0.m;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a Mc(AmongUsWindow r0) {
        return r0.s;
    }

    private final LiveData<Boolean> Nc() {
        return this.r;
    }

    private final boolean Sc() {
        boolean r0 = d1.g("key_show_among_us_dialog" + com.yy.appbase.account.b.n(), false);
        com.yy.appbase.unifyconfig.config.m.a r2 = this.t;
        if (r2 == null) goto L5;
        Boolean r3 = Boolean.valueOf(r2.f());
    L6:
        com.yy.base.logger.m.l("AmongUsWindow", "needShowDialog hasShowed=" + r0 + " , showSwitch = " + r3, new Object[0]);
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L11;
        if (r0 == true) goto L12;
        return true;
    L12:
        return false;
    L11:
        return false;
    L5:
        r3 = null;
        goto L6
    }

    private final void Tc() {
        this.g.onBack();
    }

    private static final void Uc(AmongUsWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Tc();
        r0.g.getActivity().onBackPressed();
    }

    private static final void Vc(AmongUsWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.g.FO();
        com.yy.hiyo.amongus.base.b.b(com.yy.hiyo.amongus.base.b.a, "gang_up_match_question_click", null, 2, null);
        WebEnvSettings r4 = new WebEnvSettings();
        r4.url = UriProvider.m("tab.html");
        r4.isShowBackBtn = false;
        r4.isFullScreen = true;
        r4.disablePullRefresh = true;
        r4.usePageTitle = false;
        r4.webViewBackgroundColor = x0.b(R.color.transparent);
        r4.webWindowAnimator = false;
        r4.hideLastWindow = false;
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L8;
        com.yy.appbase.service.h0 r6 = (com.yy.appbase.service.h0) r5.U(com.yy.appbase.service.h0.class);
        if (r6 == null) goto L9;
        r6.loadUrl(r4);
        return;
    L9:
        return;
    }

    private static final void Yc(AmongUsWindow r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.g.FO();
        com.yy.hiyo.amongus.base.b.a.e("1");
        if (r3.Sc() == true) goto L5;
    L8:
        r3.g.JO();
    L9:
        r3.gd();
        d1.u("key_boolean_clicked_match_btn", true);
        return;
    L5:
        if (r3.h.b() == true) goto L8;
        r3.dd(new b(r3));
        d1.u("key_show_among_us_dialog" + com.yy.appbase.account.b.n(), true);
        goto L9
    }

    private static final void ad(AmongUsWindow r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.g.FO();
        com.yy.hiyo.amongus.base.b.b(com.yy.hiyo.amongus.base.b.a, "gang_up_friend_click", null, 2, null);
        if (r3.Sc() == true) goto L5;
    L8:
        r3.g.GO();
        return;
    L5:
        if (r3.h.b() == true) goto L8;
        r3.dd(new c(r3));
        d1.u("key_show_among_us_dialog" + com.yy.appbase.account.b.n(), true);
    }

    private static final void bd(AmongUsWindow r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.hd(com.yy.appbase.extension.a.a(r2));
        r1.cd();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if (r2.booleanValue() == false) goto L6;
        r1.gd();
        return;
    }

    private final void cd() {
        if (this.l.m() == true) goto L5;
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r2 = this.l;
        com.yy.hiyo.dyres.inner.d r3 = m.b;
        Intrinsics.checkNotNullExpressionValue(r3, "among_us_match_bg");
        r0.m(r2, r3, true);
    L5:
        this.s.q(Boolean.FALSE);
        if (Intrinsics.c(Nc().f(), Boolean.TRUE) == false) goto L11;
        YYSvgaImageView r1 = this.k;
        if (r1.getVisibility() == 0) goto L10;
        r1.setVisibility(0);
    L10:
        DyResLoader r4 = DyResLoader.a;
        YYSvgaImageView r5 = this.k;
        com.yy.hiyo.dyres.inner.d r6 = m.d;
        Intrinsics.checkNotNullExpressionValue(r6, "among_us_matching");
        r4.m(r5, r6, true);
        this.k.setCallback(new d(this));
        return;
    L11:
        YYSvgaImageView r7 = this.j;
        if (r7.getVisibility() == 0) goto L15;
        r7.setVisibility(0);
    L15:
        if (this.j.m() == true) goto L19;
        DyResLoader r8 = DyResLoader.a;
        YYSvgaImageView r9 = this.j;
        com.yy.hiyo.dyres.inner.d r10 = m.a;
        Intrinsics.checkNotNullExpressionValue(r10, "among_us_match_avatar");
        r8.m(r9, r10, true);
        return;
    }

    private final void dd(com.yy.appbase.callback.b<Boolean> r3) {
        i0 r4 = new i0.d().f(x0.k(R.string.dialog_ok)).g(x0.k(R.string.among_us_next_time)).j(x0.k(R.string.title_room_reminder)).e(x0.k(R.string.among_us_tip_download)).d(new e(r3)).a();
        new com.yy.framework.core.ui.dialog.frame.h(this.f.getContext()).x(r4);
    }

    private final void ed() {
        if (d1.g("key_boolean_clicked_match_btn", false) == false) goto L5;
        return;
    L5:
        if (this.u != null) goto L7;
        this.u = com.yy.base.ani.e.a(getContext(), R.animator.among_us_match_scale);
    L7:
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = this.m;
        com.yy.hiyo.dyres.inner.d r2 = m.c;
        Intrinsics.checkNotNullExpressionValue(r2, "among_us_match_finger");
        r0.k(r1, r2, new f(this));
    }

    private final void gd() {
        this.m.I();
        Animator r0 = this.u;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    private final void hd(boolean r5) {
        YYSvgaImageView r0 = this.j;
        if ((!r5) == false) goto L8;
        if (r0.getVisibility() == 0) goto L10;
        r0.setVisibility(0);
    L10:
        YYRelativeLayout r1 = this.i;
        if ((!r5) == false) goto L16;
        if (r1.getVisibility() == 0) goto L18;
        r1.setVisibility(0);
    L18:
        YYSvgaImageView r2 = this.j;
        if ((!r5) == false) goto L24;
        if (r2.getVisibility() == 0) goto L26;
        r2.setVisibility(0);
    L26:
        YYTextView r3 = this.n;
        if ((!r5) == false) goto L32;
        if (r3.getVisibility() == 0) goto L34;
        r3.setVisibility(0);
    L34:
        YYButton r4 = this.p;
        if ((!r5) == false) goto L40;
        if (r4.getVisibility() == 0) goto L42;
        r4.setVisibility(0);
    L42:
        YYButton r6 = this.q;
        if ((!r5) == false) goto L48;
        if (r6.getVisibility() == 0) goto L50;
        r6.setVisibility(0);
    L50:
        YYSvgaImageView r7 = this.k;
        int r8 = r7.getVisibility();
        if (r5 == false) goto L54;
        if (r8 == 0) goto L56;
        r7.setVisibility(0);
    L56:
        YYTextView r9 = this.o;
        if (r5 == false) goto L62;
        if (r9.getVisibility() == 0) goto L65;
        r9.setVisibility(0);
        return;
    L65:
        return;
    L62:
        if (r9.getVisibility() == 8) goto L67;
        r9.setVisibility(8);
        return;
    L67:
        return;
    L54:
        if (r8 == 8) goto L56;
        r7.setVisibility(8);
        goto L56
    L48:
        if (r6.getVisibility() == 8) goto L50;
        r6.setVisibility(8);
        goto L50
    L40:
        if (r4.getVisibility() == 8) goto L42;
        r4.setVisibility(8);
        goto L42
    L32:
        if (r3.getVisibility() == 8) goto L34;
        r3.setVisibility(8);
        goto L34
    L24:
        if (r2.getVisibility() == 8) goto L26;
        r2.setVisibility(8);
        goto L26
    L16:
        if (r1.getVisibility() == 8) goto L18;
        r1.setVisibility(8);
        goto L18
    L8:
        if (r0.getVisibility() == 8) goto L10;
        r0.setVisibility(8);
        goto L10
    }

    private final void stopAnim() {
        this.j.I();
        this.l.I();
    }

    public static /* synthetic */ void xc(AmongUsWindow r0, View r1) {
        Uc(r0, r1);
    }

    @NotNull
    public final LiveData<Boolean> Oc() {
        return this.s;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@Nullable KeyEvent r3) {
        if (r3 == null) goto L9;
        if (r3.getKeyCode() != 4) goto L9;
        if (r3.getAction() != 1) goto L9;
        Tc();
    L9:
        return super.dispatchKeyEvent(r3);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        return this.i;
    }

    @NotNull
    public final com.yy.hiyo.amongus.c.b getParam() {
        return this.h;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        YYImageButton r0 = (YYImageButton) findViewById(R.id.btn_back);
        YYImageButton r1 = (YYImageButton) findViewById(R.id.btn_help);
        r0.setOnClickListener(new h(this));
        r1.setOnClickListener(new i(this));
        this.p.setOnClickListener(new j(this));
        this.q.setOnClickListener(new k(this));
        Nc().j(this.f.G2(), new l(this));
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        super.onDestroy();
        gd();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        stopAnim();
        gd();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        cd();
        ed();
    }

    public final void setMatching(boolean r2) {
        this.r.q(Boolean.valueOf(r2));
    }

    public final void setParam(@NotNull com.yy.hiyo.amongus.c.b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }
}
