package com.yy.hiyo.channel.component.bottombar.v2.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.databinding.s1;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.pushsvc.BuildConfig;
import com.yy.weight.extensions.k;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerShake;
import net.ihago.money.api.appconfigcenter.ShakeContinueType;
import net.ihago.money.api.appconfigcenter.ShakeSvgaType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActivityImageLayout extends YYFrameLayout {

    @NotNull
    public static final b n = null;

    @NotNull
    private final s1 a;
    private int b;
    private long c;
    private long d;
    private long f;
    private int g;
    private int h;

    @Nullable
    private Function0<Unit> i;

    @Nullable
    private ActivityAction j;

    @NotNull
    private final h k;

    @NotNull
    private final g l;
    private boolean m;

    public static final class a implements com.opensource.svgaplayer.e {
        final /* synthetic */ ActivityImageLayout a;

        a(ActivityImageLayout r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
            if (ActivityImageLayout.uc(this.a) == ShakeContinueType.ShakeContinueSeconds.getValue()) goto L5;
            return;
        L5:
            if (ActivityImageLayout.wc(this.a) > ((int) ((System.currentTimeMillis() - ActivityImageLayout.Ac(this.a)) / ((long) 1000)))) goto L9;
            ActivityImageLayout.jc(this.a).b.I();
            ActivityImageLayout.jc(this.a).b.G(0, false);
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ActivityAction.PictureType.values().length];
            r0[ActivityAction.PictureType.SVGA.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[ActivityAction.PictureType.IMAGE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ ActivityImageLayout a;
        final /* synthetic */ ActivityAction b;
        final /* synthetic */ AnimatorSet c;

        d(ActivityImageLayout r1, ActivityAction r2, AnimatorSet r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            ActivityImageLayout.Fc(this.a, this.b);
            this.c.start();
        }
    }

    public static final class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ActivityImageLayout a;

        e(ActivityImageLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            ActivityImageLayout.Bc(this.a, System.currentTimeMillis());
            ActivityImageLayout r5 = this.a;
            ActivityAction r0 = ActivityImageLayout.lc(r5);
            if (r0 == null) goto L5;
            int r1 = r0.shakeContinueType;
        L6:
            ActivityImageLayout.Cc(r5, r1);
            ActivityImageLayout r6 = this.a;
            ActivityAction r2 = ActivityImageLayout.lc(r6);
            int r3 = 0;
            if (r2 == null) goto L9;
            int r7 = r2.shakeSeconds;
        L10:
            ActivityImageLayout.Ec(r6, r7);
            ActivityImageLayout r8 = this.a;
            int r9 = ActivityImageLayout.uc(r8);
            ActivityAction r10 = ActivityImageLayout.lc(this.a);
            if (r10 == null) goto L13;
            r3 = r10.shakeSvgaType;
        L13:
            ActivityImageLayout.gc(r8, r9, r3);
            return;
        L9:
            r7 = 0;
            goto L10
        L5:
            r1 = ShakeContinueType.ShakeContinueNone.getValue();
            goto L6
        }
    }

    public static final class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ActivityImageLayout a;

        f(ActivityImageLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            YYSvgaImageView r3 = ActivityImageLayout.jc(this.a).b;
            if (r3 == null) goto L7;
            r3.setVisibility(8);
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            YYSvgaImageView r0 = ActivityImageLayout.jc(this.a).b;
            if (r0 == null) goto L5;
            r0.setVideoItem(r2);
        L5:
            YYSvgaImageView r3 = ActivityImageLayout.jc(this.a).b;
            if (r3 == null) goto L9;
            r3.A();
            return;
        }
    }

    public static final class g implements Runnable {
        final /* synthetic */ ActivityImageLayout a;

        g(ActivityImageLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = System.currentTimeMillis() - ActivityImageLayout.pc(this.a);
            ActivityAction r2 = ActivityImageLayout.lc(this.a);
            if (r2 == null) goto L5;
            int r3 = r2.shakeStayRoomSeconds;
        L6:
            long r4 = r3;
            long r1 = r0 / ((long) 1000);
            ActivityImageLayout r5 = this.a;
            if (r4 >= r1) goto L9;
            ActivityImageLayout.Ic(r5);
            return;
        L9:
            r5.postDelayed(this, 10000);
            return;
        L5:
            r3 = 0;
            goto L6
        }
    }

    public static final class h implements Runnable {
        final /* synthetic */ ActivityImageLayout a;

        h(ActivityImageLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = System.currentTimeMillis() - ActivityImageLayout.xc(this.a);
            int r2 = ActivityImageLayout.mc(this.a) - ((int) (r0 / ((long) 1000)));
            ActivityImageLayout r1 = this.a;
            if (r2 <= 0) goto L5;
            String r3 = ActivityImageLayout.hc(r1, r2);
            ActivityImageLayout.jc(this.a).d.setText(r3);
            this.a.postDelayed(this, 1000);
            return;
        L5:
            r1.removeCallbacks(ActivityImageLayout.qc(r1));
            k.E(this.a);
            Function0<Unit> r4 = this.a.getMCountdownCompleteCallback();
            if (r4 == null) goto L10;
            r4.invoke();
            return;
        }
    }

    public static final class i implements com.yy.base.imageloader.g.d {
        final /* synthetic */ ActivityImageLayout a;
        final /* synthetic */ ActivityAction b;

        i(ActivityImageLayout r1, ActivityAction r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r2) {
            this.a.Mc(this.b);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class j implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ActivityImageLayout a;
        final /* synthetic */ ActivityAction b;

        j(ActivityImageLayout r1, ActivityAction r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            this.a.Mc(this.b);
        }
    }

    static {
        n = new b(null);
    }

    public ActivityImageLayout(@Nullable Context r2) {
        this(r2, null);
    }

    public ActivityImageLayout(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ActivityImageLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        s1 r7 = s1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.a = r7;
        this.g = ShakeContinueType.ShakeContinueNone.getValue();
        this.k = new h(this);
        this.l = new g(this);
        r7.b.setFillMode(SVGAImageView.FillMode.Forward);
        r7.b.setCallback(new a(this));
        r7.b.setName("Channel_Activity_Icon");
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = s1.b(r8, this);
        goto L7
    }

    public static final /* synthetic */ long Ac(ActivityImageLayout r2) {
        return r2.d;
    }

    public static final /* synthetic */ void Bc(ActivityImageLayout r0, long r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void Cc(ActivityImageLayout r0, int r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void Ec(ActivityImageLayout r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void Fc(ActivityImageLayout r0, ActivityAction r1) {
        r0.Uc(r1);
    }

    public static final /* synthetic */ void Ic(ActivityImageLayout r0) {
        r0.Vc();
    }

    private final boolean Jc(int r3) {
        String r4 = Oc(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        return !DateUtils.isToday(d1.n(r4, 0));
    }

    private final void Kc(int r7, int r8) {
        StringBuilder r0 = new StringBuilder();
        r0.append("shakeContinueType=");
        ActivityAction r2 = this.j;
        Integer r3 = null;
        if (r2 == null) goto L5;
        Integer r4 = Integer.valueOf(r2.shakeContinueType);
    L6:
        r0.append(r4);
        int r5 = 0;
        m.b("ActivityImageLayout", r0.toString(), new Object[0]);
        if (r7 != ShakeContinueType.ShakeContinueAlways.getValue()) goto L10;
        Vc();
        return;
    L10:
        if (r7 != ShakeContinueType.ShakeContinueSeconds.getValue()) goto L26;
        this.a.b.G(0, false);
        if (Jc(r8) == false) goto L27;
        StringBuilder r9 = new StringBuilder();
        r9.append("shakeContinueType=");
        ActivityAction r10 = this.j;
        if (r10 == null) goto L16;
        Integer r11 = Integer.valueOf(r10.shakeSeconds);
    L17:
        r9.append(r11);
        r9.append(", shakeStayRoomSeconds=");
        ActivityAction r12 = this.j;
        if (r12 == null) goto L20;
        r3 = Integer.valueOf(r12.shakeStayRoomSeconds);
    L20:
        r9.append(r3);
        m.b("ActivityImageLayout", r9.toString(), new Object[0]);
        removeCallbacks(this.l);
        post(this.l);
        ActivityAction r13 = this.j;
        if (r13 == null) goto L23;
        r5 = r13.shakeSvgaType;
    L23:
        d1.x(Oc(r5), System.currentTimeMillis());
        return;
    L16:
        r11 = null;
        goto L17
    L27:
        return;
    L26:
        return;
    L5:
        r4 = null;
        goto L6
    }

    private final String Nc(int r9) {
        String r0 = "";
        if (r9 < 86400) goto L6;
        return "";
    L6:
        if (r9 <= 3600) goto L8;
        int r1 = r9 / BuildConfig.VERSION_CODE;
        StringBuilder r6 = new StringBuilder();
        d0 r7 = d0.a;
        String r2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r1)}, 1));
        Intrinsics.checkNotNullExpressionValue(r2, "format(format, *args)");
        r6.append(r2);
        r6.append(':');
        r0 = r6.toString();
    L8:
        int r8 = (r9 % BuildConfig.VERSION_CODE) / 60;
        StringBuilder r10 = new StringBuilder();
        r10.append(r0);
        d0 r3 = d0.a;
        String r4 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r8)}, 1));
        Intrinsics.checkNotNullExpressionValue(r4, "format(format, *args)");
        r10.append(r4);
        r10.append(':');
        String r11 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r9 % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        r10.append(r11);
        return r10.toString();
    }

    private final String Oc(int r2) {
        if (r2 != ShakeSvgaType.ShakeSvga1.getValue()) goto L6;
        return "channel_bot_act_shake_time_first_charge";
    L6:
        if (r2 != ShakeSvgaType.ShakeSvga2.getValue()) goto L9;
        return "channel_bot_act_shake_time_limited_time";
    L9:
        if (r2 != ShakeSvgaType.ShakeSvga3.getValue()) goto L12;
        return "channel_bot_act_shake_time_month_card";
    L12:
        if (r2 != ShakeSvgaType.ShakeSvga5.getValue()) goto L14;
        return "channel_bot_act_shake_time_new_user_task";
    L14:
        return null;
    }

    private final void Sc(com.yy.hiyo.dyres.inner.d r4) {
        this.a.b.setVisibility(0);
        this.a.c.setVisibility(8);
        DyResLoader.a.k(this.a.b, r4, new e(this));
    }

    private final void Tc(String r3) {
        com.yy.framework.core.ui.svga.i.l(this.a.b, r3, new f(this));
    }

    private final void Uc(ActivityAction r9) {
        ActivityAction r0 = this.j;
        if (r0 == null) goto L30;
        if (r0 != null) goto L6;
    L8:
        boolean r1 = false;
    L9:
        if (r1 == true) goto L30;
        int r2 = r9.shakeSvgaType;
        if (r2 != ShakeSvgaType.ShakeSvga1.getValue()) goto L15;
        Object r3 = x2.Y;
    L21:
        j r4 = new j(this, r9);
        if ((r3 instanceof com.yy.hiyo.dyres.inner.d) == false) goto L25;
        DyResLoader r10 = DyResLoader.a;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        r10.j(r5, (com.yy.hiyo.dyres.inner.d) r3, r4);
        return;
    L25:
        if ((r3 instanceof String) == false) goto L55;
        String r6 = (String) r3;
        if (kotlin.text.h.y(r6, ".svga", false, 2, null) == false) goto L29;
        com.yy.framework.core.ui.svga.i.q(getContext(), r6, r4);
        return;
    L29:
        com.yy.base.imageloader.g.H(getContext(), r6, new i(this, r9));
        return;
    L55:
        return;
    L15:
        if (r2 != ShakeSvgaType.ShakeSvga2.getValue()) goto L18;
        r3 = x2.Z;
        goto L21
    L18:
        if (r2 != ShakeSvgaType.ShakeSvga3.getValue()) goto L20;
        r3 = x2.a0;
        goto L21
    L20:
        r3 = r9.iconUrl;
        goto L21
    L6:
        if (r9.id != r0.id) goto L8;
        r1 = true;
    L30:
        int r7 = r9.shakeSvgaType;
        if (r7 != ShakeSvgaType.ShakeSvga1.getValue()) goto L35;
        com.yy.hiyo.dyres.inner.d r11 = x2.Y;
        String r8 = "sv_bottom_toolbar_first_charge";
    L33:
        Intrinsics.checkNotNullExpressionValue(r11, r8);
        Sc(r11);
        return;
    L35:
        if (r7 != ShakeSvgaType.ShakeSvga2.getValue()) goto L38;
        r11 = x2.Z;
        r8 = "sv_bottom_toolbar_limited_time";
        goto L33
    L38:
        if (r7 != ShakeSvgaType.ShakeSvga3.getValue()) goto L41;
        r11 = x2.a0;
        r8 = "sv_bottom_toolbar_month_card";
        goto L33
    L41:
        if (r7 != ShakeSvgaType.ShakeSvga5.getValue()) goto L43;
        r11 = x2.X;
        r8 = "sv_bottom_new_user_task";
        goto L33
    L43:
        ActivityAction.PictureType r12 = r9.pictureType;
        if (r12 != null) goto L46;
        int r13 = -1;
    L48:
        if (r13 == 1) goto L52;
        if (r13 != 2) goto L60;
        this.a.b.setVisibility(8);
        this.a.c.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.a.c, CommonExtensionsKt.C(r9.iconUrl, 35, 0, false, 6, null));
        return;
    L60:
        return;
    L52:
        this.a.b.setVisibility(0);
        this.a.c.setVisibility(8);
        String r14 = r9.iconUrl;
        Intrinsics.checkNotNullExpressionValue(r14, "activityAction.iconUrl");
        Tc(r14);
        return;
    L46:
        r13 = c.a[r12.ordinal()];
        goto L48
    }

    private final void Vc() {
        m.l("ActivityImageLayout", "startSvgaAnimation", new Object[0]);
        this.d = System.currentTimeMillis();
        this.a.b.A();
    }

    public static final /* synthetic */ void gc(ActivityImageLayout r0, int r1, int r2) {
        r0.Kc(r1, r2);
    }

    public static final /* synthetic */ String hc(ActivityImageLayout r0, int r1) {
        return r0.Nc(r1);
    }

    public static final /* synthetic */ s1 jc(ActivityImageLayout r0) {
        return r0.a;
    }

    public static final /* synthetic */ ActivityAction lc(ActivityImageLayout r0) {
        return r0.j;
    }

    public static final /* synthetic */ int mc(ActivityImageLayout r0) {
        return r0.b;
    }

    public static final /* synthetic */ long pc(ActivityImageLayout r2) {
        return r2.f;
    }

    public static final /* synthetic */ g qc(ActivityImageLayout r0) {
        return r0.l;
    }

    public static final /* synthetic */ int uc(ActivityImageLayout r0) {
        return r0.g;
    }

    public static final /* synthetic */ int wc(ActivityImageLayout r0) {
        return r0.h;
    }

    public static final /* synthetic */ long xc(ActivityImageLayout r2) {
        return r2.c;
    }

    public final void F3(@Nullable RoomDynamicBannerShake r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append("notifyRoomDynamicBannerShake, notify: ");
        Drawable r1 = null;
        Integer r2 = null;
        if (r7 == null) goto L5;
        Integer r3 = r7.act_type;
    L6:
        r0.append(r3);
        int r4 = 0;
        m.l("ActivityImageLayout", r0.toString(), new Object[0]);
        if (r7 == null) goto L9;
        Integer r5 = r7.act_type;
    L10:
        ActivityAction r6 = this.j;
        if (r6 == null) goto L13;
        Integer r8 = Integer.valueOf(r6.originType);
    L14:
        boolean r9 = Intrinsics.c(r5, r8);
        boolean r10 = true;
        if (r9 == false) goto L72;
        YYSvgaImageView r11 = this.a.b;
        if (r11 == null) goto L19;
        Drawable r12 = r11.getDrawable();
    L20:
        if (r12 == null) goto L72;
        ActivityAction r13 = this.j;
        if (r13 == null) goto L25;
        Integer r14 = Integer.valueOf(r13.shakeSvgaType);
    L26:
        int r15 = ShakeSvgaType.ShakeSvga1.getValue();
        if (r14 != null) goto L30;
    L32:
        int r16 = ShakeSvgaType.ShakeSvga2.getValue();
        if (r14 != null) goto L36;
    L38:
        boolean r17 = false;
    L39:
        if (r17 == false) goto L41;
    L40:
        boolean r18 = true;
    L48:
        if (r18 == true) goto L57;
        int r19 = ShakeSvgaType.ShakeSvga5.getValue();
        if (r14 != null) goto L54;
    L56:
        r10 = false;
        goto L57
    L54:
        if (r14.intValue() != r19) goto L56;
    L57:
        if (r10 == false) goto L84;
        if (r7 == null) goto L60;
        Integer r20 = r7.shake_continue_type;
    L61:
        if (r20 != null) goto L63;
        int r21 = ShakeContinueType.ShakeContinueNone.getValue();
    L64:
        this.g = r21;
        if (r7 == null) goto L67;
        r2 = r7.shake_seconds;
    L67:
        if (r2 == null) goto L70;
        r4 = r2.intValue();
    L70:
        this.h = r4;
        Vc();
        return;
    L63:
        r21 = r20.intValue();
        goto L64
    L60:
        r20 = null;
        goto L61
    L84:
        return;
    L41:
        int r22 = ShakeSvgaType.ShakeSvga3.getValue();
        if (r14 != null) goto L45;
    L47:
        r18 = false;
        goto L48
    L45:
        if (r14.intValue() != r22) goto L47;
    L36:
        if (r14.intValue() != r16) goto L38;
    L31:
        r17 = true;
        goto L39
    L30:
        if (r14.intValue() != r15) goto L32;
    L25:
        r14 = null;
        goto L26
    L19:
        r12 = null;
    L72:
        StringBuilder r23 = new StringBuilder();
        r23.append("notifyRoomDynamicBannerShake fail, current act type: ");
        ActivityAction r24 = this.j;
        if (r24 == null) goto L75;
        Integer r25 = Integer.valueOf(r24.originType);
    L76:
        r23.append(r25);
        r23.append(", dynamic image view is null: ");
        YYSvgaImageView r26 = this.a.b;
        if (r26 == null) goto L79;
        r1 = r26.getDrawable();
    L79:
        if (r1 == null) goto L82;
        r10 = false;
    L82:
        r23.append(r10);
        m.w("ActivityImageLayout", r23.toString(), new Object[0]);
        return;
    L75:
        r25 = null;
        goto L76
    L13:
        r8 = null;
        goto L14
    L9:
        r5 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    public final void Mc(@NotNull ActivityAction r8) {
        Intrinsics.checkNotNullParameter(r8, "activityAction");
        ObjectAnimator r0 = com.yy.base.ani.g.a(this, View.SCALE_X, new float[]{1.0f, 0.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.a(this, View.SCALE_Y, new float[]{1.0f, 0.0f});
        AnimatorSet r3 = com.yy.base.ani.f.a();
        r3.setDuration(500);
        r3.play(r0).with(r2);
        com.yy.base.ani.a.c(r3, this, "");
        ObjectAnimator r4 = com.yy.base.ani.g.a(this, View.SCALE_X, new float[]{0.0f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.a(this, View.SCALE_Y, new float[]{0.0f, 1.0f});
        AnimatorSet r6 = com.yy.base.ani.f.a();
        r6.setDuration(500);
        r6.play(r4).with(r1);
        com.yy.base.ani.a.c(r6, this, "");
        r3.addListener(new d(this, r8, r6));
        r3.start();
    }

    @Nullable
    public final ActivityAction getData() {
        return this.j;
    }

    @Nullable
    public final Function0<Unit> getMCountdownCompleteCallback() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ActivityAction r0 = this.j;
        if (r0 == null) goto L6;
        setActivityAction(r0);
        onResume();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.k);
        removeCallbacks(this.l);
        onPause();
    }

    public final void onPause() {
        boolean r1 = false;
        if (this.a.b.m() == false) goto L5;
        this.a.b.J(false);
        r1 = true;
    L5:
        this.m = r1;
    }

    public final void onResume() {
        if (this.m == false) goto L6;
        this.a.b.A();
        this.m = false;
        return;
    }

    public final void setActivityAction(@Nullable ActivityAction r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        Uc(r8);
        ActivityAction r0 = this.j;
        boolean r1 = true;
        if (r0 == null) goto L14;
        if (r0 != null) goto L8;
    L10:
        boolean r2 = false;
    L11:
        if (r2 == false) goto L14;
        r1 = false;
        goto L14
    L8:
        if (r0.id != r8.id) goto L10;
        r2 = true;
    L14:
        this.j = r8;
        removeCallbacks(this.k);
        removeCallbacks(this.l);
        if (r8.countdownRemainSeconds <= 0) goto L20;
        YYTextView r3 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.mTvActivityCountdown");
        k.Y(r3);
        if (r1 == false) goto L19;
        this.b = r8.countdownRemainSeconds;
        this.c = System.currentTimeMillis();
    L19:
        post(this.k);
        return;
    L20:
        YYTextView r9 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.mTvActivityCountdown");
        k.E(r9);
    }

    public final void setMCountdownCompleteCallback(@Nullable Function0<Unit> r1) {
        this.i = r1;
    }
}
