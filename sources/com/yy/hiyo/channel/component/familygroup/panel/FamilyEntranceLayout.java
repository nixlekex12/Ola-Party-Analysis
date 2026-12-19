package com.yy.hiyo.channel.component.familygroup.panel;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.panel.IPanelView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.service.f0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyFloatingButtonState;
import com.yy.hiyo.channel.component.familygroup.FamilyNoticeType;
import com.yy.hiyo.channel.component.familygroup.views.FamilyNoticeMsgView;
import com.yy.hiyo.channel.component.familygroup.views.MyFlipperView;
import com.yy.hiyo.channel.component.familygroup.views.x;
import com.yy.hiyo.channel.component.familyluckybag.widget.FamilyLuckyBagCountdownLayout;
import com.yy.hiyo.channel.component.familyluckybag.widget.FamilyLuckyBagFloatLayout;
import com.yy.hiyo.channel.databinding.w2;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.image.RoundConerImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyEntranceLayout extends YYRelativeLayout {

    @NotNull
    private static final a v = null;

    @NotNull
    private final w2 a;
    private final float b;

    @Nullable
    private com.yy.hiyo.channel.component.familygroup.b c;

    @Nullable
    private MyJoinChannelItem d;
    private long f;
    private int g;
    private boolean h;

    @Nullable
    private String i;

    @Nullable
    private String j;

    @NotNull
    private FamilyFloatingButtonState k;

    @NotNull
    private FamilyNoticeType l;

    @Nullable
    private com.yy.hiyo.channel.base.service.j m;

    @Nullable
    private IPublicScreenModulePresenter<?, ?> n;

    @Nullable
    private FamilyPanelPresenter o;
    private boolean p;

    @NotNull
    private final Runnable q;

    @NotNull
    private final Runnable r;

    @NotNull
    private final List<BaseImMsg> s;

    @NotNull
    private final Runnable t;
    private long u;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FamilyFloatingButtonState.values().length];
            r0[FamilyFloatingButtonState.None.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[FamilyFloatingButtonState.Normal.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[FamilyFloatingButtonState.AnnouncingKeyNotice.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[FamilyFloatingButtonState.GainingLuckyBag.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[FamilyFloatingButtonState.LuckyBagCountdown.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ FamilyEntranceLayout a;
        final /* synthetic */ BaseImMsg b;

        c(FamilyEntranceLayout r1, BaseImMsg r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r6) {
            Intrinsics.checkNotNullParameter(r6, "animation");
            com.yy.base.ani.g.b(FamilyEntranceLayout.Z(this.a).c, View.TRANSLATION_X.getName(), new float[]{FamilyEntranceLayout.i0(this.a), 0.0f}).start();
            IPublicScreenModulePresenter r7 = FamilyEntranceLayout.h0(this.a);
            if (r7 == null) goto L8;
            Context r0 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "context");
            View r8 = r7.mf(r0, FamilyEntranceLayout.Z(this.a).d, this.b);
            if (r8 == null) goto L8;
            FamilyEntranceLayout.Z(this.a).d.Bc(r8, true);
        L8:
            if ((!FamilyEntranceLayout.c0(this.a).isEmpty()) == false) goto L16;
            List r9 = kotlin.collections.r.U0(FamilyEntranceLayout.c0(this.a));
            FamilyEntranceLayout r1 = this.a;
            Iterator r10 = r9.iterator();
        L11:
            if (r10.hasNext() == false) goto L13;
            FamilyEntranceLayout.k0(r1, (BaseImMsg) r10.next(), false);
            goto L11
        L13:
            FamilyEntranceLayout.c0(this.a).clear();
            return;
        }
    }

    public static final class d implements x {
        final /* synthetic */ FamilyEntranceLayout a;

        d(FamilyEntranceLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.familygroup.views.x
        public void a(@Nullable View r3) {
            if (r3 == null) goto L4;
            Object r4 = r3.getTag();
        L6:
            if ((r4 instanceof com.yy.hiyo.channel.component.familygroup.views.a) == true) goto L9;
            com.yy.base.taskexecutor.u.Y(FamilyEntranceLayout.g0(this.a));
            com.yy.base.taskexecutor.u.X(FamilyEntranceLayout.g0(this.a), 2000);
            return;
        L9:
            return;
        L4:
            r4 = null;
            goto L6
        }
    }

    public static final class e implements Function0<Unit> {
        final /* synthetic */ FamilyEntranceLayout a;

        e(FamilyEntranceLayout r1) {
            this.a = r1;
        }

        public void a() {
            FamilyLuckyBagCountdownLayout r0 = FamilyEntranceLayout.Z(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.mLuckyBagCountdownLayoutHalf");
            com.yy.weight.extensions.k.E(r0);
            if (FamilyEntranceLayout.b0(this.a) != FamilyFloatingButtonState.LuckyBagCountdown) goto L10;
            FamilyEntranceLayout.j0(this.a, FamilyFloatingButtonState.None);
            YYRelativeLayout r1 = FamilyEntranceLayout.Z(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r1, "binding.mEntryView");
            com.yy.weight.extensions.k.Y(r1);
            c0 r2 = ServiceManagerProxy.d();
            if (r2 == null) goto L11;
            f0 r3 = (f0) r2.U(f0.class);
            if (r3 == null) goto L12;
            r3.ou();
            return;
        L12:
            return;
        L11:
            return;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.a;
        }
    }

    public static final class f extends com.yy.appbase.callback.f {
        final /* synthetic */ FamilyEntranceLayout a;

        f(FamilyEntranceLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r6) {
            Intrinsics.checkNotNullParameter(r6, "animation");
            Context r0 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "context");
            com.yy.hiyo.channel.component.familygroup.views.a r7 = new com.yy.hiyo.channel.component.familygroup.views.a(r0, FamilyEntranceLayout.Z(this.a).d, FamilyEntranceLayout.d0(this.a));
            MyFlipperView r1 = FamilyEntranceLayout.Z(this.a).d;
            if (r1 == null) goto L5;
            r1.Bc(r7.b(), true);
        L5:
            int r4 = 0;
            com.yy.base.ani.g.b(FamilyEntranceLayout.Z(this.a).c, View.TRANSLATION_X.getName(), new float[]{FamilyEntranceLayout.i0(this.a), 0.0f}).start();
            RoundConerImageView r8 = FamilyEntranceLayout.Z(this.a).h;
            if (r8 != null) goto L9;
            return;
        L9:
            if (FamilyEntranceLayout.f0(this.a) == true) goto L12;
            r4 = 8;
        L12:
            r8.setVisibility(r4);
        }
    }

    static {
        v = new a(null);
    }

    public FamilyEntranceLayout(@Nullable Context r2) {
        this(r2, null);
    }

    public FamilyEntranceLayout(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public FamilyEntranceLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        w2 r7 = w2.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…EntranceBinding::inflate)");
        this.a = r7;
        if (e0.f() == false) goto L10;
        float r8 = w0.d(150.0f);
    L11:
        this.b = r8;
        this.g = 1;
        this.k = FamilyFloatingButtonState.None;
        this.l = FamilyNoticeType.None;
        this.q = new com.yy.hiyo.channel.component.familygroup.panel.e(this);
        this.r = new com.yy.hiyo.channel.component.familygroup.panel.f(this);
        this.s = new ArrayList();
        this.t = new g(this);
        return;
    L10:
        r8 = -w0.d(150.0f);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = w2.b(r9, this);
        goto L7
    }

    private static final void A0(FamilyEntranceLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.t0(false);
        com.yy.hiyo.channel.component.familyluckybag.a.a.a("1");
    }

    private static final void B0(FamilyEntranceLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.r0(r0.l);
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.Z(r0.l);
        return;
    }

    private static final void F0(FamilyEntranceLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.s.isEmpty() == false) goto L5;
    L9:
        r2.s.clear();
        return;
    L5:
        if (r2.g == 2) goto L9;
        r2.a.d.removeAllViews();
        r2.J0(r2.s.remove(0), false);
    }

    private static final void G0(FamilyEntranceLayout r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r6.k.compareTo(FamilyFloatingButtonState.AnnouncingKeyNotice) < 0) goto L5;
        return;
    L5:
        FamilyLuckyBagCountdownLayout r0 = r6.a.f;
        if (r0 != null) goto L8;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == false) goto L16;
        return;
    L16:
        r6.p = false;
        ObjectAnimator r2 = com.yy.base.ani.g.b(r6.a.c, View.TRANSLATION_X.getName(), new float[]{0.0f, r6.b});
        r2.addListener(new f(r6));
        r2.start();
        return;
    L8:
        if (r0.getVisibility() != 0) goto L10;
        boolean r3 = true;
    L11:
        if (r3 != true) goto L13;
        r1 = true;
        goto L14
    L10:
        r3 = false;
        goto L11
    }

    private final void I0(long r8) {
        this.k = FamilyFloatingButtonState.Normal;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        View r9 = new com.yy.hiyo.channel.component.familygroup.views.p(r2, this.a.d, this.d, r8).b();
        if (r9 == null) goto L5;
        this.a.d.Bc(r9, true);
    L5:
        p0();
        com.yy.base.taskexecutor.u.Y(this.q);
        com.yy.base.taskexecutor.u.X(this.q, 2000);
    }

    private final void J0(BaseImMsg r11, boolean r12) {
        if (this.k.compareTo(FamilyFloatingButtonState.AnnouncingKeyNotice) < 0) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.familygroup.b r0 = this.c;
        if (r0 == null) goto L8;
        Boolean r1 = r0.Y();
    L9:
        com.yy.base.logger.m.l("ChannelFamilyFloatLayout", "updateMsgEntry openDoNotDisturb:" + r1, new Object[0]);
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L13;
        RoundConerImageView r13 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.mRedPoint");
        com.yy.weight.extensions.k.Y(r13);
        this.h = true;
        return;
    L13:
        long r3 = System.currentTimeMillis();
        if (this.p == false) goto L24;
        this.g = 3;
        RoundConerImageView r14 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.mRedPoint");
        com.yy.weight.extensions.k.E(r14);
        IPublicScreenModulePresenter<?, ?> r15 = this.n;
        if (r15 == null) goto L18;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        r15.mf(r2, this.a.d, r11);
    L18:
        IPublicScreenModulePresenter<?, ?> r16 = this.n;
        if (r16 == null) goto L30;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        View r17 = r16.mf(r4, this.a.d, r11);
        if (r17 == null) goto L31;
        this.a.d.Bc(r17, true);
        return;
    L31:
        return;
    L30:
        return;
    L24:
        if ((r3 - this.u) < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L26;
        this.g = 3;
        RoundConerImageView r18 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.mRedPoint");
        com.yy.weight.extensions.k.E(r18);
        this.u = r3;
        this.p = true;
        q0(r11);
        com.yy.base.taskexecutor.u.Y(this.q);
        return;
    L26:
        if (r12 == true) goto L28;
        return;
    L28:
        RoundConerImageView r19 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.mRedPoint");
        com.yy.weight.extensions.k.Y(r19);
        this.s.add(r11);
        com.yy.base.taskexecutor.u.Y(this.t);
        com.yy.base.taskexecutor.u.X(this.t, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL - (r3 - this.u));
        return;
    L8:
        r1 = null;
        goto L9
    }

    public static /* synthetic */ void S(FamilyEntranceLayout r0, View r1) {
        A0(r0, r1);
    }

    public static /* synthetic */ void T(FamilyEntranceLayout r0, View r1) {
        B0(r0, r1);
    }

    public static /* synthetic */ void U(FamilyEntranceLayout r0, View r1) {
        z0(r0, r1);
    }

    public static /* synthetic */ void V(FamilyEntranceLayout r0) {
        u0(r0);
    }

    public static /* synthetic */ void W(FamilyEntranceLayout r0) {
        G0(r0);
    }

    public static /* synthetic */ void X(FamilyEntranceLayout r0) {
        F0(r0);
    }

    public static /* synthetic */ void Y(FamilyEntranceLayout r0, View r1) {
        x0(r0, r1);
    }

    public static final /* synthetic */ w2 Z(FamilyEntranceLayout r0) {
        return r0.a;
    }

    public static final /* synthetic */ FamilyFloatingButtonState b0(FamilyEntranceLayout r0) {
        return r0.k;
    }

    public static final /* synthetic */ List c0(FamilyEntranceLayout r0) {
        return r0.s;
    }

    public static final /* synthetic */ MyJoinChannelItem d0(FamilyEntranceLayout r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean f0(FamilyEntranceLayout r0) {
        return r0.h;
    }

    public static final /* synthetic */ Runnable g0(FamilyEntranceLayout r0) {
        return r0.q;
    }

    public static final /* synthetic */ IPublicScreenModulePresenter h0(FamilyEntranceLayout r0) {
        return r0.n;
    }

    public static final /* synthetic */ float i0(FamilyEntranceLayout r0) {
        return r0.b;
    }

    public static final /* synthetic */ void j0(FamilyEntranceLayout r0, FamilyFloatingButtonState r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void k0(FamilyEntranceLayout r0, BaseImMsg r1, boolean r2) {
        r0.J0(r1, r2);
    }

    private final void m0() {
        if (E0() == false) goto L5;
        this.k = FamilyFloatingButtonState.None;
    L9:
        FamilyLuckyBagFloatLayout r0 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mLuckyBagLayoutHalf");
        com.yy.weight.extensions.k.E(r0);
        FamilyLuckyBagCountdownLayout r1 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mLuckyBagCountdownLayoutHalf");
        com.yy.weight.extensions.k.E(r1);
        return;
    L5:
        if (this.k != FamilyFloatingButtonState.AnnouncingKeyNotice) goto L7;
        YYRelativeLayout r2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mEntryView");
        com.yy.weight.extensions.k.E(r2);
        FamilyNoticeMsgView r3 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.noticeMsgView");
        com.yy.weight.extensions.k.Y(r3);
        goto L9
    L7:
        this.k = FamilyFloatingButtonState.Normal;
        YYRelativeLayout r4 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.mEntryView");
        com.yy.weight.extensions.k.Y(r4);
        FamilyNoticeMsgView r5 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.noticeMsgView");
        com.yy.weight.extensions.k.E(r5);
        goto L9
    }

    private final void n0() {
        MyFlipperView r0 = this.a.d;
        if (r0 == null) goto L6;
        r0.removeAllViews();
        return;
    }

    private final void p0() {
        com.yy.base.ani.g.a(this.a.c, View.TRANSLATION_X, new float[]{this.b, 0.0f}).start();
    }

    private final void q0(BaseImMsg r6) {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.a.c, View.TRANSLATION_X.getName(), new float[]{0.0f, this.b});
        r0.addListener(new c(this, r6));
        r0.start();
    }

    private final void r0(FamilyNoticeType r6) {
        this.g = 2;
        this.h = false;
        YYRelativeLayout r2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mEntryView");
        com.yy.weight.extensions.k.E(r2);
        FamilyNoticeMsgView r3 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.noticeMsgView");
        com.yy.weight.extensions.k.E(r3);
        FamilyLuckyBagFloatLayout r4 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.mLuckyBagLayoutHalf");
        com.yy.weight.extensions.k.E(r4);
        FamilyLuckyBagCountdownLayout r5 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mLuckyBagCountdownLayoutHalf");
        com.yy.weight.extensions.k.E(r5);
        this.a.f.v3();
        RoundConerImageView r7 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mRedPoint");
        com.yy.weight.extensions.k.E(r7);
        this.s.clear();
        this.f = System.currentTimeMillis();
        com.yy.base.taskexecutor.u.Y(this.t);
        n0();
        com.yy.hiyo.channel.component.familygroup.b r8 = this.c;
        if (r8 == null) goto L5;
        r8.g0(true, r6);
    L5:
        com.yy.hiyo.im.d r9 = (com.yy.hiyo.im.d) ServiceManagerProxy.getService(com.yy.hiyo.im.d.class);
        FamilyPanelPresenter r10 = this.o;
        Intrinsics.e(r10);
        com.yy.hiyo.im.s r11 = new com.yy.hiyo.im.s((com.yy.hiyo.channel.cbase.context.c) r10.getMvpContext());
        r11.e(IPanelView.Type.FAMILY);
        r11.d("3");
        r9.Tx(r11);
        FamilyFloatingButtonState r12 = this.k;
        int r13 = b.a[r12.ordinal()];
        if (r13 == 1) goto L16;
        if (r13 == 2) goto L16;
        if (r13 == 3) goto L16;
        if (r13 != 5) goto L17;
        com.yy.hiyo.channel.component.familygroup.b r14 = this.c;
        if (r14 == null) goto L17;
        r14.X();
    L17:
        com.yy.hiyo.channel.component.familygroup.b r15 = this.c;
        if (r15 == null) goto L20;
        r15.b0("channl_my_family_entry_click");
    L20:
        com.yy.hiyo.channel.component.familygroup.b r16 = this.c;
        if (r16 == null) goto L23;
        r16.b0("channl_family_common_show");
    L23:
        com.yy.base.logger.m.l("ChannelFamilyFloatLayout", "click expend", new Object[0]);
        return;
    L16:
        this.k = FamilyFloatingButtonState.None;
        goto L17
    }

    private static final void u0(FamilyEntranceLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.k = FamilyFloatingButtonState.Normal;
        FamilyNoticeMsgView r0 = r2.a.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.noticeMsgView");
        com.yy.weight.extensions.k.E(r0);
        YYRelativeLayout r3 = r2.a.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.mEntryView");
        com.yy.weight.extensions.k.Y(r3);
    }

    private final void w0() {
        MyFlipperView r0 = this.a.d;
        if (r0 == null) goto L5;
        r0.setAOnAnimListener(new d(this));
    L5:
        FamilyPanelPresenter r1 = this.o;
        boolean r2 = false;
        if (r1 == null) goto L14;
        com.yy.hiyo.channel.base.service.e0 r3 = r1.getChannel();
        if (r3 == null) goto L14;
        y r4 = r3.x();
        if (r4 == null) goto L14;
        if (r4.z0() == true) goto L14;
        r2 = true;
    L14:
        if (r2 == false) goto L16;
        this.a.b.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.panel.a(this));
    L16:
        this.a.g.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.panel.b(this));
        this.a.f.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.panel.c(this));
        this.a.f.setMCountdownCompleteCallback(new e(this));
        this.a.i.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.panel.d(this));
    }

    private static final void x0(FamilyEntranceLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.t0(true);
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.e0();
        return;
    }

    private static final void z0(FamilyEntranceLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.c;
        if (r2 == null) goto L5;
        r2.d0();
    L5:
        r0.t0(false);
        com.yy.hiyo.channel.component.familyluckybag.a.a.e("1");
    }

    public final boolean E0() {
        FamilyPanelPresenter r0 = this.o;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.Yf());
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    public final void H0() {
        this.k = FamilyFloatingButtonState.None;
        com.yy.base.taskexecutor.u.Y(this.t);
        com.yy.base.taskexecutor.u.Y(this.q);
        this.a.d.removeAllViews();
        this.a.d.Cc();
        this.s.clear();
        this.n = null;
        this.c = null;
    }

    public final void K0(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (E0() == false) goto L6;
        this.h = false;
        return;
    L6:
        this.h = true;
        J0(r2, true);
    }

    @Nullable
    public final com.yy.hiyo.channel.component.familygroup.b getMFamilyGroupCallback() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void o0(@NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "mSmallPluginSessionId");
        Intrinsics.checkNotNullParameter(r9, "pluginId");
        com.yy.base.logger.m.l("ChannelFamilyFloatLayout", "click mini", new Object[0]);
        if (this.g != 1) goto L5;
        return;
    L5:
        this.g = 1;
        this.h = false;
        FamilyFloatingButtonState r1 = this.k;
        int r2 = b.a[r1.ordinal()];
        if (r2 == 1) goto L18;
        if (r2 == 2) goto L18;
        if (r2 != 3) goto L11;
        View r3 = this.a.i;
        String r4 = "binding.noticeMsgView";
    L19:
        Intrinsics.checkNotNullExpressionValue(r3, r4);
        com.yy.weight.extensions.k.Y(r3);
    L20:
        RoundConerImageView r5 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mRedPoint");
        com.yy.weight.extensions.k.E(r5);
        com.yy.hiyo.channel.component.familygroup.b r6 = this.c;
        Map<String, String> r7 = null;
        if (r6 == null) goto L23;
        com.yy.hiyo.channel.component.familygroup.b.a.a(r6, false, null, 2, null);
    L23:
        com.yy.hiyo.channel.component.familygroup.b r0 = this.c;
        if (r0 == null) goto L28;
        Map<String, String> r10 = r0.a0();
        if (r10 == null) goto L28;
        r10.put("small_room_time", String.valueOf(System.currentTimeMillis() - this.f));
        r10.put("session_id", r8);
        r10.put("channel_room_gameid", r9);
        r7 = r10;
    L28:
        com.yy.hiyo.channel.component.familygroup.b r11 = this.c;
        if (r11 == null) goto L31;
        r11.f0("channl_family_common_retract_click", r7);
    L31:
        MyFlipperView r12 = this.a.d;
        Context r13 = getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "context");
        r12.Bc(new com.yy.hiyo.channel.component.familygroup.views.a(r13, this.a.d, this.d).b(), true);
        p0();
        return;
    L11:
        if (r2 != 4) goto L13;
        r3 = this.a.g;
        r4 = "binding.mLuckyBagLayoutHalf";
        goto L19
    L13:
        if (r2 != 5) goto L20;
        FamilyLuckyBagCountdownLayout r14 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.mLuckyBagCountdownLayoutHalf");
        com.yy.weight.extensions.k.Y(r14);
        this.a.f.y3();
        com.yy.hiyo.channel.component.familyluckybag.a.a.b("1");
    L18:
        r3 = this.a.b;
        r4 = "binding.mEntryView";
        goto L19
    }

    public final void setCurrentLuckyBagActivity(@Nullable com.yy.hiyo.channel.base.bean.family.b r5) {
        if (r5 != null) goto L4;
    L17:
        m0();
        return;
    L4:
        if (r5.e() == true) goto L17;
        int r0 = r5.c();
        if (r0 <= 0) goto L12;
        FamilyLuckyBagFloatLayout r6 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mLuckyBagLayoutHalf");
        com.yy.weight.extensions.k.E(r6);
        this.k = FamilyFloatingButtonState.LuckyBagCountdown;
        if (this.g == 2) goto L11;
        FamilyLuckyBagCountdownLayout r7 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mLuckyBagCountdownLayoutHalf");
        com.yy.weight.extensions.k.Y(r7);
        com.yy.hiyo.channel.component.familyluckybag.a.a.b("1");
    L11:
        this.a.f.z3(r0);
    L16:
        YYRelativeLayout r8 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.mEntryView");
        com.yy.weight.extensions.k.E(r8);
        FamilyNoticeMsgView r9 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.noticeMsgView");
        com.yy.weight.extensions.k.E(r9);
        com.yy.base.taskexecutor.u.Y(this.q);
        com.yy.base.taskexecutor.u.Y(this.r);
        return;
    L12:
        FamilyLuckyBagCountdownLayout r1 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mLuckyBagCountdownLayoutHalf");
        com.yy.weight.extensions.k.E(r1);
        this.a.f.B3();
        this.k = FamilyFloatingButtonState.GainingLuckyBag;
        if (this.g == 2) goto L15;
        FamilyLuckyBagFloatLayout r2 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mLuckyBagLayoutHalf");
        com.yy.weight.extensions.k.Y(r2);
    L15:
        FamilyLuckyBagFloatLayout r3 = this.a.g;
        StringBuilder r4 = new StringBuilder();
        r4.append(r5.f());
        r4.append('/');
        r4.append(r5.a());
        r3.setCurrentLuckyBagNum(r4.toString());
        goto L16
    }

    public final void setMFamilyGroupCallback(@Nullable com.yy.hiyo.channel.component.familygroup.b r1) {
        this.c = r1;
    }

    public final void setNoticeMsg(@NotNull FamilyNoticeType r4) {
        Intrinsics.checkNotNullParameter(r4, "noticeType");
        this.l = r4;
        if (this.g == 2) goto L11;
        FamilyFloatingButtonState r0 = this.k;
        FamilyFloatingButtonState r1 = FamilyFloatingButtonState.AnnouncingKeyNotice;
        if (r0.compareTo(r1) >= 0) goto L8;
        this.k = r1;
        YYRelativeLayout r2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mEntryView");
        com.yy.weight.extensions.k.E(r2);
        FamilyNoticeMsgView r3 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.noticeMsgView");
        com.yy.weight.extensions.k.Y(r3);
        com.yy.base.taskexecutor.u.Y(this.q);
        com.yy.base.taskexecutor.u.X(this.r, 60000);
    L8:
        if (r4 != FamilyNoticeType.FamilyParty) goto L10;
        this.a.i.s3();
        return;
    L10:
        this.a.i.r3();
        return;
    L11:
        this.k = FamilyFloatingButtonState.None;
    }

    public final void t0(boolean r1) {
        r0(FamilyNoticeType.None);
    }

    public final void v0(@NotNull com.yy.hiyo.channel.base.service.j r3, @Nullable EnterParam r4, @Nullable MyJoinChannelItem r5, @NotNull String r6, long r7, @NotNull IPublicScreenModulePresenter<?, ?> r9, @NotNull FamilyPanelPresenter r10) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r6, "pluginId");
        Intrinsics.checkNotNullParameter(r9, "presenter");
        Intrinsics.checkNotNullParameter(r10, "panelPresenter");
        this.m = r3;
        this.n = r9;
        this.d = r5;
        if (r7 <= 0) goto L6;
        this.h = true;
    L6:
        if (this.g != 1) goto L9;
        if (r7 <= 0) goto L9;
        RoundConerImageView r8 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.mRedPoint");
        com.yy.weight.extensions.k.Y(r8);
    L9:
        MyFlipperView r11 = this.a.d;
        r11.hc(r11.getContext(), R.anim.loop_view_flip_in);
        r11.getInAnimation().setDuration(300);
        r11.jc(r11.getContext(), R.anim.loop_view_flip_out);
        r11.getOutAnimation().setDuration(300);
        r11.setFlipInterval(1000);
        this.i = EnterParam.createJoinSession();
        this.o = r10;
        this.j = r6;
        w0();
        I0(r7);
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r10.getChannel().x().z0())) == false) goto L13;
        this.a.b.setAlpha(0.0f);
        return;
    }
}
