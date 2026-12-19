package com.yy.hiyo.wallet.prop.crystal.guide;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import com.bumptech.glide.load.DataSource;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.base.service.guide.PropGuideData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.itemguide.GuideNotifyUri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PropGuidePresenter {

    @NotNull
    private final ViewGroup a;

    @NotNull
    private final GiftHandlerParam b;

    @Nullable
    private com.yy.hiyo.wallet.base.revenue.prop.c c;

    @Nullable
    private PropGuidePopView d;

    @Nullable
    private AnimatorSet e;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;
    private boolean i;
    private boolean j;

    @Nullable
    private Runnable k;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.c l;

    public final class a {

        @SerializedName("guideKey")
        @NotNull
        private String a;

        @SerializedName("expand")
        @Nullable
        private String b;
        final /* synthetic */ PropGuidePresenter c;

        public a(PropGuidePresenter r1) {
            this.c = r1;
            this.a = "propSendGift";
        }

        public final void a(@Nullable String r1) {
            this.b = r1;
        }
    }

    public static final class b implements com.yy.hiyo.channel.guide.composequeue.b {
        b() {
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public long a() {
            return 2000;
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r2) {
            Intrinsics.checkNotNullParameter(r2, "task");
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public void c() {
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        @NotNull
        public String getId() {
            return com.yy.hiyo.channel.guide.manager.c.a.e();
        }
    }

    public static final class c implements g.f {
        final /* synthetic */ PropGuidePresenter a;
        final /* synthetic */ RecycleImageView b;

        c(PropGuidePresenter r1, RecycleImageView r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            AnimatorSet r4 = PropGuidePresenter.c(this.a);
            if (r4 == null) goto L5;
            Boolean r5 = Boolean.valueOf(r4.isRunning());
        L7:
            if (com.yy.appbase.extension.a.a(r5) == false) goto L11;
            AnimatorSet r6 = PropGuidePresenter.c(this.a);
            if (r6 == null) goto L11;
            r6.end();
        L11:
            AnimatorSet r7 = PropGuidePresenter.c(this.a);
            if (r7 == null) goto L14;
            r7.start();
        L14:
            this.b.setVisibility(0);
            return;
        L5:
            r5 = null;
            goto L7
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            m.l("PropGuidePresenter", "showObtainAnim, load image failed:" + r3, new Object[0]);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ View a;

        d(View r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            ViewParent r4 = this.a.getParent();
            if (r4 == null) goto L5;
            ViewGroup r5 = (ViewGroup) r4;
            r5.removeView(this.a);
        L5:
            PropGuideData r6 = ((k) ServiceManagerProxy.c().U(k.class)).F6().a();
            com.yy.hiyo.wallet.base.service.guide.b r0 = r6.getGuideNotify();
            if (r0 == null) goto L9;
            r6.updateStep(r0.c(), 2);
            return;
        }
    }

    public static final class e implements com.yy.hiyo.wallet.prop.crystal.guide.b {
        final /* synthetic */ PropGuidePresenter a;
        final /* synthetic */ com.yy.hiyo.wallet.base.service.guide.b b;

        e(PropGuidePresenter r1, com.yy.hiyo.wallet.base.service.guide.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.wallet.prop.crystal.guide.b
        public void a(int r5, boolean r6) {
            int r0 = 0;
            if (r6 == true) goto L9;
            PropGuidePresenter.b(this.a).getBehavior().s();
            String r7 = PropGuidePresenter.b(this.a).getRoomId();
            int r1 = this.b.c();
            com.yy.hiyo.wallet.base.service.guide.a r2 = this.b.b();
            if (r2 == null) goto L7;
            boolean r3 = r2.g();
        L8:
            com.yy.hiyo.wallet.prop.gift.statis.a.c0(r7, "1", r1, r3);
            goto L9
        L7:
            r3 = false;
        L9:
            int r8 = this.b.c();
            if (r8 != GuideNotifyUri.UriGuidePropEntryTipsNotify.getValue()) goto L13;
            r0 = 2;
        L19:
            ((k) ServiceManagerProxy.c().U(k.class)).F6().a().updateStep(this.b.c(), r0);
            return;
        L13:
            if (r8 != GuideNotifyUri.UriGuideFirstReceiveNotify.getValue()) goto L16;
            r0 = 3;
            goto L19
        L16:
            if (r8 != GuideNotifyUri.UriGuideCrystalShareNotify.getValue()) goto L19;
            ((k) ServiceManagerProxy.c().U(k.class)).F6().a().nextNotify(this.b.c());
        }

        @Override // com.yy.hiyo.wallet.prop.crystal.guide.b
        public void onDismiss() {
            com.yy.hiyo.channel.guide.callback.c r0 = PropGuidePresenter.d(this.a);
            if (r0 == null) goto L5;
            r0.b();
        L5:
            PropGuidePresenter.f(this.a, null);
        }

        @Override // com.yy.hiyo.wallet.prop.crystal.guide.b
        public void onShow() {
            String r0 = PropGuidePresenter.b(this.a).getRoomId();
            int r1 = this.b.c();
            com.yy.hiyo.wallet.base.service.guide.a r2 = this.b.b();
            if (r2 == null) goto L5;
            boolean r3 = r2.g();
        L6:
            com.yy.hiyo.wallet.prop.gift.statis.a.d0(r0, "1", r1, r3);
            return;
        L5:
            r3 = false;
            goto L6
        }
    }

    public static final class f implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftItemInfo>> {
        final /* synthetic */ PropGuidePresenter a;
        final /* synthetic */ RecycleImageView b;
        final /* synthetic */ Ref$ObjectRef<String> c;

        f(PropGuidePresenter r1, RecycleImageView r2, Ref$ObjectRef<String> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.Object, java.lang.String] */
        public void a(@Nullable List<? extends GiftItemInfo> r3) {
            if (r3 == null) goto L6;
            GiftItemInfo r4 = (GiftItemInfo) r.j0(r3);
            if (r4 == null) goto L6;
            Ref$ObjectRef<String> r0 = this.c;
            ?? r5 = r4.getStaticIcon();
            Intrinsics.checkNotNullExpressionValue(r5, "it.staticIcon");
            r0.element = r5;
        L6:
            PropGuidePresenter.e(this.a, this.b, this.c.element);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public PropGuidePresenter(@NotNull ViewGroup r2, @NotNull GiftHandlerParam r3, @Nullable com.yy.hiyo.wallet.base.revenue.prop.c r4) {
        Intrinsics.checkNotNullParameter(r2, "layer");
        Intrinsics.checkNotNullParameter(r3, "handlerParam");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.f = kotlin.k.b(PropGuidePresenter$mIconWidth$2.INSTANCE);
        this.g = kotlin.k.b(PropGuidePresenter$mIconHeight$2.INSTANCE);
        com.yy.base.event.kvo.helper.a r5 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r5;
        r5.d(((k) ServiceManagerProxy.c().U(k.class)).F6().a());
        DyResLoader r6 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.wallet.base.a.c;
        Intrinsics.checkNotNullExpressionValue(r7, "prop_guide_finger");
        r6.c(r7, null);
        com.yy.hiyo.dyres.inner.d r8 = com.yy.hiyo.wallet.base.a.d;
        Intrinsics.checkNotNullExpressionValue(r8, "prop_left_guide_finger");
        r6.c(r8, null);
        g();
    }

    public static /* synthetic */ void a(PropGuidePresenter r0) {
        m(r0);
    }

    public static final /* synthetic */ GiftHandlerParam b(PropGuidePresenter r0) {
        return r0.b;
    }

    public static final /* synthetic */ AnimatorSet c(PropGuidePresenter r0) {
        return r0.e;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.guide.callback.c d(PropGuidePresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ void e(PropGuidePresenter r0, RecycleImageView r1, String r2) {
        r0.q(r1, r2);
    }

    public static final /* synthetic */ void f(PropGuidePresenter r0, com.yy.hiyo.channel.guide.callback.c r1) {
        r0.l = r1;
    }

    private final void g() {
        this.l = ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).e2(new b());
    }

    private final void h() {
        com.yy.hiyo.wallet.base.service.guide.b r0 = ((k) ServiceManagerProxy.c().U(k.class)).F6().a().getGuideNotify();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.i == true) goto L8;
        return;
    L8:
        if (this.j == false) goto L10;
        return;
    L10:
        if (p() == false) goto L13;
        l();
        return;
    L13:
        t();
        i(r0);
        this.i = false;
    }

    private final void i(com.yy.hiyo.wallet.base.service.guide.b r6) {
        int r0 = r6.c();
        GuideNotifyUri r1 = GuideNotifyUri.UriGuideFirstReceiveNotify;
        if (r0 != r1.getValue()) goto L12;
        if (r6.a() != 1) goto L12;
        com.yy.hiyo.wallet.base.revenue.gift.param.c r2 = this.b.getBehavior().getGiftButtonParam();
        if (r6.b() == null) goto L10;
        if (r2 == null) goto L10;
        com.yy.hiyo.wallet.base.service.guide.a r7 = r6.b();
        Intrinsics.e(r7);
        y(r7, r2);
        return;
    L10:
        ((k) ServiceManagerProxy.c().U(k.class)).F6().a().updateStep(r6.c(), 2);
        return;
    L12:
        if (r6.c() != GuideNotifyUri.UriGuidePropEntryTipsNotify.getValue()) goto L16;
        if (r6.a() != 1) goto L16;
    L21:
        x(r6);
        return;
    L16:
        if (r6.c() != r1.getValue()) goto L20;
        if (r6.a() == 2) goto L21;
    L20:
        if (r6.c() == GuideNotifyUri.UriGuideCrystalShareNotify.getValue()) goto L21;
    }

    private final void l() {
        Runnable r0 = this.k;
        if (r0 != null) goto L5;
        this.k = new com.yy.hiyo.wallet.prop.crystal.guide.e(this);
    L6:
        u.X(this.k, 2000);
        return;
    L5:
        u.Y(r0);
        goto L6
    }

    private static final void m(PropGuidePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h();
    }

    private final int n() {
        return ((Number) this.g.getValue()).intValue();
    }

    private final int o() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final boolean p() {
        boolean r0 = ((k) ServiceManagerProxy.c().U(k.class)).F6().a().isViewVisible();
        boolean r1 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.c().U(com.duowan.hiyo.dress.base.b.class)).Yc();
        if (r0 == false) goto L14;
        if (r1 == true) goto L14;
        if (this.b.getBehavior().O() == false) goto L14;
        com.yy.hiyo.channel.guide.callback.c r2 = this.l;
        if (r2 != null) goto L10;
    L12:
        boolean r3 = false;
    L13:
        if (r3 == true) goto L14;
        return false;
    L10:
        if (r2.a() != true) goto L12;
        r3 = true;
    L14:
        return true;
    }

    private final void q(RecycleImageView r7, String r8) {
        g.E(r7, r8, 150, 150, -1, new c(this, r7));
    }

    private final void t() {
        Runnable r0 = this.k;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        this.k = null;
    }

    private final void v(View r12, com.yy.hiyo.wallet.prop.crystal.guide.b r13) {
        m.l("PropGuidePresenter", "showPropSendGuide", new Object[0]);
        if (e0.f() == false) goto L5;
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.wallet.base.a.d;
    L6:
        com.yy.hiyo.dyres.inner.d r2 = r0;
        if (this.d != null) goto L9;
        Context r1 = r12.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "sendView.context");
        this.d = new PropGuidePopView(r1);
    L9:
        PropGuidePopView r3 = this.d;
        if (r3 == null) goto L13;
        com.yy.hiyo.wallet.prop.crystal.guide.a r4 = new com.yy.hiyo.wallet.prop.crystal.guide.a(r12, new com.yy.hiyo.highlight.shape.c(w0.d(3.0f), w0.d(3.0f), 0.0f, 4, null));
        com.yy.hiyo.wallet.prop.crystal.guide.f r5 = new com.yy.hiyo.wallet.prop.crystal.guide.f(0, w0.d(10), 0, 0, 13, null);
        Intrinsics.checkNotNullExpressionValue(r2, "fingerResource");
        r3.d(r2, r4, r5, 5000, true, r13);
        return;
    L13:
        return;
    L5:
        r0 = com.yy.hiyo.wallet.base.a.c;
        goto L6
    }

    private final void w(View r12, com.yy.hiyo.wallet.base.revenue.gift.param.c r13) {
        ObjectAnimator r0 = com.yy.base.ani.g.a(r12, View.SCALE_X, new float[]{0.0f, 1.2f});
        ObjectAnimator r2 = com.yy.base.ani.g.a(r12, View.SCALE_Y, new float[]{0.0f, 1.2f});
        AnimatorSet r3 = com.yy.base.ani.f.a();
        r3.setDuration(600);
        r3.play(r0).with(r2);
        r3.setInterpolator(new AccelerateInterpolator());
        com.yy.base.ani.a.c(r3, r12, "");
        ObjectAnimator r4 = com.yy.base.ani.g.a(r12, View.SCALE_X, new float[]{1.2f, 1.0f, 1.0f, 1.0f});
        ObjectAnimator r5 = com.yy.base.ani.g.a(r12, View.SCALE_Y, new float[]{1.2f, 1.0f, 1.0f, 1.0f});
        r4.setDuration(400);
        r5.setDuration(400);
        AnimatorSet r6 = com.yy.base.ani.f.a();
        r6.play(r4).with(r5).after(r3);
        r6.setInterpolator(new AccelerateDecelerateInterpolator());
        com.yy.base.ani.a.c(r6, r12, "");
        float r7 = r13.b() / o();
        float r8 = r13.a() / n();
        ObjectAnimator r9 = com.yy.base.ani.g.a(r12, View.SCALE_X, new float[]{1.0f, r7});
        ObjectAnimator r10 = com.yy.base.ani.g.a(r12, View.SCALE_Y, new float[]{1.0f, r8});
        int r11 = ((o() - r13.b()) / 2) + ((a1.f().j() - o()) / 2);
        int r14 = ((n() - r13.a()) / 2) + ((a1.f().i() - n()) / 2);
        int r15 = r13.c() - r11;
        int r16 = r13.d() - r14;
        ObjectAnimator r17 = com.yy.base.ani.g.a(r12, View.TRANSLATION_X, new float[]{0.0f, r15});
        ObjectAnimator r18 = com.yy.base.ani.g.a(r12, View.TRANSLATION_Y, new float[]{0.0f, r16});
        AnimatorSet r1 = com.yy.base.ani.f.a();
        r1.setDuration(1000);
        r1.play(r9).with(r10);
        com.yy.base.ani.a.c(r1, r12, "");
        r17.setDuration(1000);
        r18.setDuration(1000);
        AnimatorSet r19 = com.yy.base.ani.f.a();
        r19.play(r17).with(r18).with(r1).after(r6);
        this.e = r19;
        com.yy.base.ani.a.c(r19, r12, "");
        AnimatorSet r110 = this.e;
        if (r110 == null) goto L6;
        r110.addListener(new d(r12));
        return;
    }

    private final void x(com.yy.hiyo.wallet.base.service.guide.b r22) {
        if (p() == false) goto L6;
        this.i = true;
        l();
        return;
    L6:
        t();
        String r1 = x0.k(R.string.prop_guide_tips_entrance_crystal_prop);
        String r4 = null;
        if (r22.c() != GuideNotifyUri.UriGuideFirstReceiveNotify.getValue()) goto L16;
        r1 = x0.k(R.string.prop_guide_tips_receive_crystal_prop);
        com.yy.hiyo.wallet.base.service.guide.b r2 = ((k) ServiceManagerProxy.c().U(k.class)).F6().a().getGuideNotify();
        if (r2 == null) goto L16;
        com.yy.hiyo.wallet.base.service.guide.a r3 = r2.b();
        if (r3 == null) goto L16;
        if (TextUtils.isEmpty(r3.b()) == true) goto L15;
        r4 = r3.b();
    L15:
        String r6 = r1;
        String r7 = r3.e();
        String r8 = r4;
    L17:
        Context r5 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "layer.context");
        PropGuidePopView r9 = new PropGuidePopView(r5);
        View r10 = this.b.getBehavior().getGiftBox();
        if (r10 != null) goto L21;
        m.l("PropGuidePresenter", "sendBtn is null！", new Object[0]);
        return;
    L21:
        com.yy.hiyo.wallet.prop.crystal.guide.a r11 = new com.yy.hiyo.wallet.prop.crystal.guide.a(r10, new com.yy.hiyo.highlight.shape.a(CommonExtensionsKt.d(Float.valueOf(2.0f)).floatValue(), CommonExtensionsKt.d(Float.valueOf(8.0f)).floatValue()));
        if (e0.f() == false) goto L24;
        com.yy.hiyo.dyres.inner.d r12 = com.yy.hiyo.wallet.base.a.c;
    L25:
        com.yy.hiyo.dyres.inner.d r13 = r12;
        com.yy.hiyo.wallet.prop.crystal.guide.f r14 = new com.yy.hiyo.wallet.prop.crystal.guide.f(0, 0, CommonExtensionsKt.d(25).intValue(), 0, 11, null);
        e r15 = new e(this, r22);
        Intrinsics.checkNotNullExpressionValue(r6, "tipStr");
        Intrinsics.checkNotNullExpressionValue(r13, "finger");
        PropGuidePopView.g(r9, r6, r7, r8, r11, null, true, r13, 5000, false, r14, r22, r15, 272, null);
        return;
    L24:
        r12 = com.yy.hiyo.wallet.base.a.d;
    L16:
        r6 = r1;
        r7 = null;
        r8 = null;
        goto L17
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    private final void y(com.yy.hiyo.wallet.base.service.guide.a r6, com.yy.hiyo.wallet.base.revenue.gift.param.c r7) {
        if (p() == false) goto L6;
        this.i = true;
        l();
        return;
    L6:
        t();
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(o(), n());
        r0.gravity = 17;
        RecycleImageView r2 = new RecycleImageView(this.a.getContext());
        r2.setVisibility(4);
        this.a.addView(r2, r0);
        w(r2, r7);
        Ref$ObjectRef r8 = new Ref$ObjectRef();
        ?? r1 = r6.b();
        r8.element = r1;
        if (TextUtils.isEmpty((CharSequence) r1) == false) goto L9;
        ((k) ServiceManagerProxy.c().U(k.class)).Hz(GiftChannel.PARTY_3D_CHANNEL.getChannel(), r.r(new Integer[]{Integer.valueOf(r6.d())}), 1826, new f(this, r2, r8));
        return;
    L9:
        q(r2, (String) r8.element);
    }

    @KvoMethodAnnotation(name = "kvo_viewVisible", sourceClass = PropGuideData.class)
    public final void handlePropEntranceViewVisible(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (com.yy.appbase.extension.a.a((Boolean) r2.o()) == false) goto L6;
        h();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_guideNotify", sourceClass = PropGuideData.class)
    public final void handlePropGuideStepNotify(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.hiyo.wallet.base.service.guide.b r3 = (com.yy.hiyo.wallet.base.service.guide.b) r2.o();
        if (r3 == null) goto L6;
        i(r3);
        return;
    }

    public final void j() {
        this.c = null;
        this.j = true;
        this.h.a();
        t();
    }

    public final void k() {
        PropGuidePopView r0 = this.d;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        AnimatorSet r1 = this.e;
        if (r1 == null) goto L8;
        Boolean r2 = Boolean.valueOf(r1.isRunning());
    L10:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L15;
        AnimatorSet r3 = this.e;
        if (r3 == null) goto L16;
        r3.end();
        return;
    L16:
        return;
    L15:
        return;
    L8:
        r2 = null;
        goto L10
    }

    public final void r(int r4, long r5) {
        a r0 = new a(this);
        com.google.gson.m r1 = new com.google.gson.m();
        r1.n("propsId", Integer.valueOf(r4));
        r1.n("receiveUid", Long.valueOf(r5));
        r0.a(r1.toString());
        String r6 = com.yy.base.utils.json.a.o(r0);
        com.duowan.hiyo.virtualscene.base.d r7 = (com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.c().U(com.duowan.hiyo.virtualscene.base.d.class);
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.MessageBody.MSG);
        r7.yB(r6, AppNotifyGameDefine.NotifyPropGuideStep);
        com.yy.hiyo.wallet.prop.gift.statis.a.k();
    }

    public final void s() {
        if (d1.n("key_crystal_prop_guide", 0) == com.yy.appbase.account.b.n()) goto L5;
    L7:
        com.yy.hiyo.wallet.base.service.a r0 = ((k) ServiceManagerProxy.c().U(k.class)).F6();
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().getService…        .propGuideService");
        com.yy.hiyo.wallet.base.service.a.C2469a.a(r0, null, 1, null);
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L7;
    }

    public final int u(@NotNull View r33, @NotNull View r34, @Nullable View r35, @Nullable View r36, @NotNull com.yy.hiyo.wallet.prop.crystal.guide.b r37) {
        Intrinsics.checkNotNullParameter(r33, "sendView");
        Intrinsics.checkNotNullParameter(r34, "currencyView");
        Intrinsics.checkNotNullParameter(r37, "clickCallback");
        com.yy.hiyo.wallet.base.service.guide.b r17 = ((k) ServiceManagerProxy.c().U(k.class)).F6().a().getGuideNotify();
        boolean r5 = true;
        if (r17 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        if (r7 == true) goto L39;
        if (r17 != null) goto L11;
    L13:
        boolean r8 = false;
    L14:
        if (r8 == true) goto L39;
        if (r17 != null) goto L17;
    L19:
        boolean r9 = false;
    L20:
        if (r9 == true) goto L39;
        if (r17 != null) goto L23;
    L25:
        boolean r10 = false;
    L26:
        if (r10 == true) goto L39;
        if (r17 != null) goto L30;
    L32:
        r5 = false;
    L33:
        if (r5 == false) goto L37;
        v(r33, r37);
        return HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
    L37:
        return GuideNotifyUri.UriNone.getValue();
    L30:
        if (r17.c() != 10000) goto L32;
    L23:
        if (r17.c() != GuideNotifyUri.UriGuideReceivePropShareNotify.getValue()) goto L25;
        r10 = true;
        goto L26
    L17:
        if (r17.c() != GuideNotifyUri.UriGuideCrystalNotify.getValue()) goto L19;
        r9 = true;
        goto L20
    L11:
        if (r17.c() != GuideNotifyUri.UriGuideFirstReceiveNotify.getValue()) goto L13;
        r8 = true;
    L39:
        if (r17.c() != GuideNotifyUri.UriGuideCrystalNotify.getValue()) goto L41;
        boolean r11 = true;
    L42:
        int r12 = r17.c();
        GuideNotifyUri r13 = GuideNotifyUri.UriGuideReceivePropShareNotify;
        if (r12 == r13.getValue()) goto L45;
        if (r11 == false) goto L51;
        com.yy.hiyo.wallet.prop.crystal.guide.a r14 = new com.yy.hiyo.wallet.prop.crystal.guide.a(r34, new com.yy.hiyo.highlight.shape.c(w0.d(2.0f), w0.d(2.0f), w0.d(2.0f)));
    L54:
        if (this.d != null) goto L56;
        Context r1 = r33.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "sendView.context");
        this.d = new PropGuidePopView(r1);
    L56:
        ArrayList r2 = null;
        if (r17.c() == r13.getValue()) goto L66;
        if (r11 == true) goto L66;
        if (r35 != null) goto L61;
        if (r36 == null) goto L66;
    L61:
        r2 = new ArrayList();
        if (r35 == null) goto L64;
        r2.add(new com.yy.hiyo.wallet.prop.crystal.guide.a(r35, new com.yy.hiyo.highlight.shape.c(w0.d(4.0f), w0.d(4.0f), 0.0f, 4, null)));
    L64:
        if (r36 == null) goto L66;
        float r20 = r36.getMeasuredWidth() / 2;
        r2.add(new com.yy.hiyo.wallet.prop.crystal.guide.a(r36, new com.yy.hiyo.highlight.shape.c(r20, r20, 0.0f, 4, null)));
    L66:
        ArrayList r15 = r2;
        if (r11 == false) goto L72;
        int r3 = R.string.prop_guide_tips_rechagre_crystal;
    L69:
        String r4 = x0.k(r3);
    L70:
        String r6 = r4;
        if (r11 == true) goto L87;
        if (r17.c() == r13.getValue()) goto L87;
        if (e0.f() == true) goto L89;
    L88:
        com.yy.hiyo.dyres.inner.d r16 = com.yy.hiyo.wallet.base.a.d;
    L90:
        com.yy.hiyo.dyres.inner.d r18 = r16;
        if (r11 == false) goto L95;
        com.yy.hiyo.wallet.prop.crystal.guide.f r19 = new com.yy.hiyo.wallet.prop.crystal.guide.f(0, 0, 0, 0, 15, null);
    L93:
        com.yy.hiyo.wallet.prop.crystal.guide.f r110 = r19;
        PropGuidePopView r21 = this.d;
        if (r21 == null) goto L108;
        Intrinsics.checkNotNullExpressionValue(r6, "tip");
        if (r11 == false) goto L103;
    L105:
        boolean r22 = false;
    L106:
        Intrinsics.checkNotNullExpressionValue(r18, "fingerResource");
        PropGuidePopView.g(r21, r6, null, null, r14, r15, r22, r18, 5000, r11, r110, r17, r37, 6, null);
        goto L108
    L103:
        if (r17.c() == r13.getValue()) goto L105;
        r22 = true;
    L108:
        return r17.c();
    L95:
        if (r17.c() != r13.getValue()) goto L97;
        r19 = new com.yy.hiyo.wallet.prop.crystal.guide.f(0, 0, 0, w0.d(58), 7, null);
        goto L93
    L97:
        r19 = new com.yy.hiyo.wallet.prop.crystal.guide.f(0, 0, CommonExtensionsKt.d(58).intValue(), 0, 11, null);
    L89:
        r16 = com.yy.hiyo.wallet.base.a.c;
    L87:
        if (e0.f() == false) goto L89;
    L72:
        if (r17.c() != r13.getValue()) goto L78;
        com.yy.hiyo.wallet.base.service.guide.a r23 = r17.b();
        if (r23 == null) goto L77;
        r4 = r23.a();
        if (r4 != null) goto L70;
    L77:
        r4 = "";
        goto L70
    L78:
        r3 = R.string.prop_guide_tips_send_crystal_prop;
        goto L69
    L51:
        com.yy.hiyo.wallet.prop.crystal.guide.a r24 = new com.yy.hiyo.wallet.prop.crystal.guide.a(r33, new com.yy.hiyo.highlight.shape.c(w0.d(3.0f), w0.d(3.0f), 0.0f, 4, null));
    L52:
        r14 = r24;
        goto L54
    L45:
        if (r35 != null) goto L47;
        View r25 = r33;
    L48:
        r24 = new com.yy.hiyo.wallet.prop.crystal.guide.a(r25, new com.yy.hiyo.highlight.shape.c(w0.d(4.0f), w0.d(4.0f), 0.0f, 4, null));
        goto L52
    L47:
        r25 = r35;
        goto L48
    L41:
        r11 = false;
        goto L42
    L5:
        if (r17.c() != GuideNotifyUri.UriGuidePropEntryTipsNotify.getValue()) goto L7;
        r7 = true;
        goto L8
    }
}
