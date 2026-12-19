package com.yy.hiyo.driftbottle.ui;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import biz.ESexType;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.callback.g;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.driftbottlebase.DriftData;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.matchlistbase.card.MatchAuthTime;
import com.yy.hiyo.matchlistbase.card.MatchType;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.hmmatch.PayType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DriftBottleWindow extends DefaultWindow {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.hiyo.driftbottle.b a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final DriftBottleEditView c;
    private boolean d;
    private int f;

    @NotNull
    private final com.yy.hiyo.driftbottle.databinding.c g;

    @Nullable
    private ObjectAnimator h;

    @Nullable
    private ObjectAnimator i;

    @Nullable
    private Runnable j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ DriftBottleWindow a;

        b(DriftBottleWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYLinearLayout r3 = DriftBottleWindow.xc(this.a).q;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.lySuccessToast");
            k.E(r3);
        }
    }

    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ DriftBottleWindow a;

        c(DriftBottleWindow r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(DriftBottleWindow r0) {
            b(r0);
        }

        private static final void b(DriftBottleWindow r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            DriftBottleWindow.wc(r1);
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            if (DriftBottleWindow.Ec(this.a) != null) goto L6;
            final DriftBottleWindow r4 = this.a;
            DriftBottleWindow.Kc(r4, new com.yy.hiyo.driftbottle.ui.c(r4));
            u.X(DriftBottleWindow.Ec(this.a), 2000);
            return;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYLinearLayout r3 = DriftBottleWindow.xc(this.a).q;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.lySuccessToast");
            k.Y(r3);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ DriftBottleWindow a;

        public d(DriftBottleWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DriftBottleWindow.Nc(this.a);
        }
    }

    public static final class e extends g {
        final /* synthetic */ DriftBottleWindow a;
        final /* synthetic */ Function0<Unit> b;

        e(DriftBottleWindow r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            DriftBottleWindow.Tc(this.a, false);
            DriftBottleWindow.Mc(this.a, false);
            this.b.invoke();
        }
    }

    public static final class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ DriftBottleWindow a;

        f(DriftBottleWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r4) {
            m.d("DriftBottleWindow", "startSendAnim error!", new Object[0]);
            DriftBottleWindow.Mc(this.a, false);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            if (r4 == null) goto L4;
            DriftBottleWindow r0 = this.a;
            String r1 = x0.k(R.string.drift_bottle_sending_tips);
            Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.drift_bottle_sending_tips)");
            DriftBottleWindow.Ic(r0, r1, r4);
            DriftBottleWindow.Tc(this.a, true);
            DriftBottleWindow.Mc(this.a, true);
            DriftBottleWindow.xc(this.a).n.A();
            return;
        L4:
            m.d("DriftBottleWindow", "startSendAnim error! svgaVideoEntity = null", new Object[0]);
            DriftBottleWindow.Mc(this.a, false);
        }
    }

    static {
        k = new a(null);
    }

    public DriftBottleWindow(@NotNull Context r5, @NotNull com.yy.hiyo.driftbottle.b r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "controller");
        super(r5, r6, "DriftBottleWindow");
        this.a = r6;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        this.f = ESexType.ESTUnknown.getValue();
        ViewGroup r7 = getBaseLayer();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.driftbottle.databinding.c r9 = com.yy.hiyo.driftbottle.databinding.c.c(r2, r7, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(baseLayer…leWindowBinding::inflate)");
        this.g = r9;
        DriftBottleEditView r10 = r9.c;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.driftBottleEditView");
        this.c = r10;
        initView();
        bd();
        Uc();
        u.X(new d(this), 500);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = com.yy.hiyo.driftbottle.databinding.c.c(r11, r7, true);
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.driftbottle.b Ac(DriftBottleWindow r0) {
        return r0.a;
    }

    public static final /* synthetic */ DriftBottleEditView Bc(DriftBottleWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ int Cc(DriftBottleWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ Runnable Ec(DriftBottleWindow r0) {
        return r0.j;
    }

    public static final /* synthetic */ void Fc(DriftBottleWindow r0) {
        r0.dd();
    }

    public static final /* synthetic */ void Ic(DriftBottleWindow r0, String r1, z r2) {
        r0.ed(r1, r2);
    }

    public static final /* synthetic */ void Jc(DriftBottleWindow r0, int r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void Kc(DriftBottleWindow r0, Runnable r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void Mc(DriftBottleWindow r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void Nc(DriftBottleWindow r0) {
        r0.gd();
    }

    public static final /* synthetic */ void Oc(DriftBottleWindow r0) {
        r0.hd();
    }

    public static final /* synthetic */ void Sc(DriftBottleWindow r0, String r1, Function0 r2) {
        r0.id(r1, r2);
    }

    public static final /* synthetic */ void Tc(DriftBottleWindow r0, boolean r1) {
        r0.od(r1);
    }

    private final void Uc() {
        this.b.d(((com.yy.hiyo.driftbottlebase.a) ServiceManagerProxy.getService(com.yy.hiyo.driftbottlebase.a.class)).getData());
        this.b.d(((com.yy.hiyo.matchlistbase.b) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.b.class)).getData().getDriftMatchCard().getAuthTime());
        com.yy.appbase.user.c.a.a(com.yy.appbase.account.b.n(), new DriftBottleWindow$bindData$1(this));
    }

    private final void Vc() {
        ObjectAnimator r0 = this.h;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isStarted());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L11;
        ObjectAnimator r2 = this.h;
        if (r2 == null) goto L11;
        r2.end();
    L11:
        ObjectAnimator r3 = this.i;
        if (r3 == null) goto L14;
        Boolean r4 = Boolean.valueOf(r3.isStarted());
    L16:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L20;
        ObjectAnimator r5 = this.i;
        if (r5 == null) goto L20;
        r5.end();
    L20:
        Runnable r6 = this.j;
        if (r6 == null) goto L23;
        u.Y(r6);
        this.j = null;
    L23:
        YYLinearLayout r7 = this.g.q;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.lySuccessToast");
        k.E(r7);
        return;
    L14:
        r4 = null;
        goto L16
    L5:
        r1 = null;
        goto L7
    }

    private final void Yc() {
        if (this.i != null) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.g.q, View.ALPHA, new float[]{1.0f, 0.0f}).setDuration(500);
        this.i = r0;
        Intrinsics.e(r0);
        r0.addListener(new b(this));
        com.yy.base.ani.a.c(this.i, this.g.q, "");
    L5:
        ObjectAnimator r1 = this.i;
        Intrinsics.e(r1);
        if (r1.isStarted() == true) goto L12;
        Runnable r2 = this.j;
        if (r2 == null) goto L10;
        u.Y(r2);
        this.j = null;
    L10:
        ObjectAnimator r3 = this.i;
        Intrinsics.e(r3);
        r3.start();
        return;
    }

    private final void ad() {
        EditText r0 = this.c.getEditText();
        a0.b(getContext(), r0);
    }

    private final void bd() {
        this.c.setOnSendClickListener(new com.yy.hiyo.driftbottle.ui.a(this));
        k.k(this.g.b, 0, new DriftBottleWindow$initListener$2(this), 1, null);
        k.k(this.g.h, 0, DriftBottleWindow$initListener$3.INSTANCE, 1, null);
        k.k(this.g.d, 0, new DriftBottleWindow$initListener$4(this), 1, null);
    }

    private static final void cd(final DriftBottleWindow r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        final String r5 = r3.c.getText();
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        ((com.yy.hiyo.driftbottlebase.a) ServiceManagerProxy.getService(com.yy.hiyo.driftbottlebase.a.class)).CJ(r5, r3.f, new DriftBottleWindow$initListener$1$1(r3, r5));
        int r6 = 0;
        MatchAuthTime r7 = ((com.yy.hiyo.matchlistbase.b) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.b.class)).getData().getDriftMatchCard().getAuthTime();
        if (r7.getFreeTime() == 0) goto L8;
    L10:
        com.yy.hiyo.driftbottle.c.a.d(r6);
        return;
    L8:
        if (r7.getPackageTimes() != 0) goto L10;
        r6 = 1;
        goto L10
    }

    private final void dd() {
        i0 r0 = (i0) ServiceManagerProxy.getService(i0.class);
        if (r0 == null) goto L6;
        r0.nO(UriProvider.w(MatchType.MATCH_TYPE_DRIFT.getType(), 7));
        return;
    }

    private final void ed(String r13, z r14) {
        SVGADynamicEntity r11 = new SVGADynamicEntity();
        com.yy.weight.extensions.b.f(r14, r11, r13, "text", null, 7.5f, "#CCFFFFFF", null, 0.0f, CrashConfig.DEFAULT_MAX_NO_OF_LINES, null);
        h r15 = new h(r14, r11);
        this.g.n.setImageDrawable(r15);
    }

    private final void gd() {
        EditText r0 = this.c.getEditText();
        r0.requestFocus();
        a0.g(getContext(), r0);
    }

    private final void hd() {
        if (this.h != null) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.g.q, View.ALPHA, new float[]{0.0f, 1.0f}).setDuration(500);
        Intrinsics.checkNotNullExpressionValue(r0, "ofFloat(binding.lySucces…        .setDuration(500)");
        r0.addListener(new c(this));
        this.h = r0;
        com.yy.base.ani.a.c(r0, this.g.q, "");
        r0.start();
    L5:
        ObjectAnimator r1 = this.h;
        Intrinsics.e(r1);
        if (r1.isStarted() == true) goto L8;
    L9:
        ObjectAnimator r2 = this.i;
        if (r2 == null) goto L12;
        Boolean r3 = Boolean.valueOf(r2.isStarted());
    L14:
        if (com.yy.appbase.extension.a.a(r3) == false) goto L18;
        ObjectAnimator r4 = this.i;
        if (r4 == null) goto L18;
        r4.end();
    L18:
        ObjectAnimator r5 = this.h;
        Intrinsics.e(r5);
        r5.start();
        return;
    L12:
        r3 = null;
        goto L14
    L8:
        if (this.j == null) goto L9;
    }

    private final void id(String r3, Function0<Unit> r4) {
        if (this.d == false) goto L5;
        return;
    L5:
        this.g.n.setCallback(new e(this, r4));
        DyResLoader r5 = DyResLoader.a;
        YYSvgaImageView r6 = this.g.n;
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.driftbottle.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "drift_bottle_send_anim");
        r5.k(r6, r0, new f(this));
    }

    private final void initView() {
        Context r0 = getContext();
        if ((r0 instanceof FragmentActivity) == false) goto L5;
        FragmentActivity r1 = (FragmentActivity) r0;
    L6:
        if (r1 == null) goto L10;
        Window r2 = r1.getWindow();
        if (r2 == null) goto L10;
        r2.setSoftInputMode(48);
    L10:
        this.c.setInputEditTextFocusable(true);
        YYTextView r3 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.driftBottleFreeTimeTv");
        k.H(r3);
        YYTextView r4 = this.g.l;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.driftBottlePacksTimeTv");
        k.H(r4);
        YYTextView r5 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.driftBottleHeaderReceiverNumTv");
        k.H(r5);
        DyResLoader r6 = DyResLoader.a;
        YYSvgaImageView r7 = this.g.m;
        com.yy.hiyo.dyres.inner.d r8 = com.yy.hiyo.driftbottle.a.a;
        Intrinsics.checkNotNullExpressionValue(r8, "drift_bottle_bg_anim3");
        r6.m(r7, r8, true);
        com.yy.hiyo.driftbottle.c.a.h();
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void kd() {
        MatchAuthTime r0 = ((com.yy.hiyo.matchlistbase.b) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.b.class)).getData().getDriftMatchCard().getAuthTime();
        this.g.g.setText(String.valueOf(r0.getFreeTime()));
        this.g.l.setText(String.valueOf(r0.getPackageTimes()));
    }

    private final void od(boolean r10) {
        if (this.d != r10) goto L6;
        return;
    L6:
        if (r10 == false) goto L8;
        ad();
        YYSvgaImageView r11 = this.g.n;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.driftBottlePageSendAnimV");
        k.Y(r11);
        YYSvgaImageView r12 = this.g.m;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.driftBottlePageBg");
        k.E(r12);
        RecycleImageView r13 = this.g.b;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.driftBottleBackIv");
        k.E(r13);
        DriftBottleEditView r14 = this.g.c;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.driftBottleEditView");
        k.E(r14);
        YYTextView r15 = this.g.p;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.driftBottleTitleTv");
        k.E(r15);
        RecycleImageView r16 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.driftBottleFilterIv");
        k.E(r16);
        YYConstraintLayout r17 = this.g.o;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.driftBottleSizeLy");
        k.E(r17);
        CircleImageView r18 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.driftBottleHeaderReceiverIv");
        k.E(r18);
        YYTextView r19 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.driftBottleHeaderReceiverNumTv");
        k.E(r19);
        return;
    L8:
        gd();
        YYSvgaImageView r110 = this.g.n;
        Intrinsics.checkNotNullExpressionValue(r110, "binding.driftBottlePageSendAnimV");
        k.E(r110);
        YYSvgaImageView r111 = this.g.m;
        Intrinsics.checkNotNullExpressionValue(r111, "binding.driftBottlePageBg");
        k.Y(r111);
        RecycleImageView r112 = this.g.b;
        Intrinsics.checkNotNullExpressionValue(r112, "binding.driftBottleBackIv");
        k.Y(r112);
        DriftBottleEditView r113 = this.g.c;
        Intrinsics.checkNotNullExpressionValue(r113, "binding.driftBottleEditView");
        k.Y(r113);
        YYTextView r114 = this.g.p;
        Intrinsics.checkNotNullExpressionValue(r114, "binding.driftBottleTitleTv");
        k.Y(r114);
        RecycleImageView r115 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r115, "binding.driftBottleFilterIv");
        k.Y(r115);
        YYConstraintLayout r116 = this.g.o;
        Intrinsics.checkNotNullExpressionValue(r116, "binding.driftBottleSizeLy");
        k.Y(r116);
        if ((!((com.yy.hiyo.driftbottlebase.a) ServiceManagerProxy.getService(com.yy.hiyo.driftbottlebase.a.class)).getData().getUnreadUidList().isEmpty()) == false) goto L13;
        CircleImageView r117 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r117, "binding.driftBottleHeaderReceiverIv");
        k.Y(r117);
        YYTextView r118 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r118, "binding.driftBottleHeaderReceiverNumTv");
        k.Y(r118);
        return;
    }

    private final void setSendType(boolean r4) {
        if (r4 == false) goto L5;
        this.g.f.setTextColor(x0.b(R.color.color_ffef16));
        this.g.k.setTextColor(x0.b(R.color.color_white));
        this.g.g.setTextColor(x0.b(R.color.color_ffef16));
        YYTextView r5 = this.g.l;
        int r0 = x0.b(R.color.color_white);
    L6:
        r5.setTextColor(r0);
        return;
    L5:
        this.g.f.setTextColor(x0.b(R.color.color_white));
        this.g.k.setTextColor(x0.b(R.color.color_ffef16));
        this.g.g.setTextColor(x0.b(R.color.color_white));
        r5 = this.g.l;
        r0 = x0.b(R.color.color_ffef16);
        goto L6
    }

    private final void setUnreadInfo(com.yy.base.event.kvo.list.a<Long> r5) {
        if (r.f(r5) == true) goto L13;
        CircleImageView r0 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.driftBottleHeaderReceiverIv");
        k.Y(r0);
        YYTextView r1 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.driftBottleHeaderReceiverNumTv");
        k.Y(r1);
        if (r5 == null) goto L9;
        Long r2 = (Long) kotlin.collections.r.t0(r5);
        if (r2 == null) goto L9;
        long r3 = r2.longValue();
        com.yy.appbase.user.c.a.a(r3, new DriftBottleWindow$setUnreadInfo$1$1(this));
    L9:
        if (r5 == null) goto L11;
        int r6 = r5.size();
    L12:
        this.g.i.setText(String.valueOf(r6));
        com.yy.hiyo.driftbottle.c.a.g(r6);
        return;
    L11:
        r6 = 1;
        goto L12
    L13:
        CircleImageView r7 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.driftBottleHeaderReceiverIv");
        k.E(r7);
        YYTextView r8 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.driftBottleHeaderReceiverNumTv");
        k.E(r8);
    }

    public static /* synthetic */ void uc(DriftBottleWindow r0, View r1) {
        cd(r0, r1);
    }

    public static final /* synthetic */ void wc(DriftBottleWindow r0) {
        r0.Yc();
    }

    public static final /* synthetic */ com.yy.hiyo.driftbottle.databinding.c xc(DriftBottleWindow r0) {
        return r0.g;
    }

    public final void destroy() {
        this.b.a();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isTransparent() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Vc();
        com.yy.appbase.tmp.a.a.a(true);
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_free_times", sourceClass = MatchAuthTime.class)
    public final void onFreeTimeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        kd();
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_package_times", sourceClass = MatchAuthTime.class)
    public final void onPackageTimeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        kd();
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_next_pay", sourceClass = MatchAuthTime.class)
    public final void onPayTypeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Integer r3 = (Integer) r2.o();
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.intValue() != PayType.EPT_FREE_TIMES.getValue()) goto L8;
        boolean r4 = true;
    L9:
        setSendType(r4);
        return;
    L8:
        r4 = false;
        goto L9
    }

    @KvoMethodAnnotation(name = "kvo_unread_uid_lists", sourceClass = DriftData.class)
    public final void onUnreadUidChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        setUnreadInfo((com.yy.base.event.kvo.list.a) r2.o());
    }
}
