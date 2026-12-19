package com.yy.hiyo.channel.plugins.radio.seat.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelCommonConfig;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;
import com.yy.hiyo.channel.base.widget.ScanAnimLayout;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class RadioVideoSeatView extends YYRelativeLayout implements com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    private final com.yy.base.event.kvo.helper.a A;
    private boolean B;
    private int C;
    private int D;
    private int E;
    private int F;
    private boolean G;

    @Nullable
    private Runnable H;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.fansclub.d I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private com.yy.hiyo.channel.plugins.radio.seat.view.c f956J;
    private boolean K;
    private ScanAnimLayout a;
    private NinePatchImageView b;
    private YYImageView c;
    private HeadFrameImageView d;
    private YYLinearLayout f;
    private YYTextView g;
    private YYImageView h;
    private HagoOfficialLabel i;

    @Nullable
    private String j;

    @Nullable
    private String k;
    private boolean l;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.seat.a m;
    private boolean n;
    private boolean o;

    @Nullable
    private ObjectAnimator p;

    @Nullable
    private ObjectAnimator q;

    @Nullable
    private RelationInfo r;

    @Nullable
    private RadioSeatPresenter.f s;

    @Nullable
    private com.yy.hiyo.channel.base.service.j t;

    @Nullable
    private String u;

    @Nullable
    private String v;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.seat.warpper.b w;
    private int x;
    private int y;
    private boolean z;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface RightButtonState {
    }

    public static final class a implements Animation.AnimationListener {
        final /* synthetic */ RadioVideoSeatView a;

        a(RadioVideoSeatView r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            NinePatchImageView r3 = RadioVideoSeatView.c0(this.a);
            if (r3 != null) goto L5;
            Intrinsics.x("mBgView");
            r3 = null;
        L5:
            r3.setAlpha(1.0f);
            RadioVideoSeatView r4 = this.a;
            r4.setBgViewUi(RadioVideoSeatView.b0(r4));
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    public static final class b extends com.yy.hiyo.channel.base.widget.i {
        final /* synthetic */ RadioVideoSeatView a;

        b(RadioVideoSeatView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void a() {
            RadioVideoSeatView.v0(this.a);
            com.yy.hiyo.channel.cbase.channelhiido.f.a.G();
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void onAnimationEnd() {
            RadioVideoSeatView.Z(this.a);
            RadioVideoSeatView r0 = this.a;
            RadioVideoSeatView.z0(r0, RadioVideoSeatView.f0(r0));
            RadioVideoSeatView.A0(this.a, false);
            if (TextUtils.isEmpty(RadioVideoSeatView.d0(this.a)) == true) goto L6;
            RadioVideoSeatView r1 = this.a;
            RadioVideoSeatView.p0(r1, RadioVideoSeatView.d0(r1));
            return;
        }
    }

    public static final class c implements TextWatcher {
        final /* synthetic */ RadioVideoSeatView a;

        c(RadioVideoSeatView r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (TextUtils.isEmpty(r3.toString()) == false) goto L6;
            return;
        L6:
            if (p1.k(RadioVideoSeatView.k0(this.a), r3.toString()) == true) goto L11;
            RadioVideoSeatView.u0(this.a, r3.toString());
            RadioVideoSeatView.x0(this.a);
            return;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public static final class d extends com.yy.hiyo.channel.base.widget.i {
        final /* synthetic */ RadioVideoSeatView a;

        d(RadioVideoSeatView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void a() {
        }

        @Override // com.yy.hiyo.channel.base.widget.e
        public void onAnimationEnd() {
            ScanAnimLayout r0 = RadioVideoSeatView.n0(this.a);
            if (r0 != null) goto L5;
            Intrinsics.x("scanAnimLayout");
            r0 = null;
        L5:
            r0.g0();
            com.yy.hiyo.channel.plugins.radio.fansclub.d r1 = RadioVideoSeatView.g0(this.a);
            if (r1 == null) goto L8;
            r1.i();
        L8:
            RadioVideoSeatView.r0(this.a, null);
        }
    }

    public static final class e implements Animation.AnimationListener {
        final /* synthetic */ RadioVideoSeatView a;

        e(RadioVideoSeatView r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@NotNull Animation r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            NinePatchImageView r4 = RadioVideoSeatView.c0(this.a);
            YYImageView r0 = null;
            if (r4 != null) goto L5;
            Intrinsics.x("mBgView");
            r4 = null;
        L5:
            r4.setBackgroundResource(R.drawable.bg_ff8800_gradual_ffdf00_20dp);
            YYImageView r5 = RadioVideoSeatView.j0(this.a);
            if (r5 != null) goto L8;
            Intrinsics.x("mRightIconIv");
        L9:
            r0.setImageResource(R.drawable.icon_top_video_follow_white);
            RadioVideoSeatView.A0(this.a, true);
            RadioVideoSeatView.p0(this.a, x0.k(R.string.channel_radio_video_guide_follow));
            return;
        L8:
            r0 = r5;
            goto L9
        }
    }

    public static final class f implements Animator.AnimatorListener {
        final /* synthetic */ RadioVideoSeatView a;

        f(RadioVideoSeatView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            if (RadioVideoSeatView.i0(this.a) == true) goto L9;
            RadioVideoSeatView.q0(this.a, false);
            RadioVideoSeatView.o0(this.a);
            ScanAnimLayout r3 = RadioVideoSeatView.n0(this.a);
            if (r3 != null) goto L7;
            Intrinsics.x("scanAnimLayout");
            r3 = null;
        L7:
            r3.g0();
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            RadioVideoSeatView.t0(this.a, false);
        }
    }

    public static final class g implements com.yy.appbase.service.callback.d {
        final /* synthetic */ RadioVideoSeatView a;

        g(RadioVideoSeatView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r5) {
            HagoOfficialLabel r0 = RadioVideoSeatView.h0(this.a);
            HagoOfficialLabel r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("mHagoOfficialLabel");
            r0 = null;
        L5:
            int r2 = r0.getVisibility();
            HagoOfficialLabel r3 = RadioVideoSeatView.h0(this.a);
            if (r3 != null) goto L8;
            Intrinsics.x("mHagoOfficialLabel");
            r3 = null;
        L8:
            if (r5 == false) goto L10;
            int r6 = 0;
        L11:
            r3.setVisibility(r6);
            HagoOfficialLabel r7 = RadioVideoSeatView.h0(this.a);
            if (r7 != null) goto L14;
            Intrinsics.x("mHagoOfficialLabel");
        L16:
            if (r2 == r1.getVisibility()) goto L19;
            RadioVideoSeatView.x0(this.a);
            return;
        L19:
            return;
        L14:
            r1 = r7;
            goto L16
        L10:
            r6 = 8;
            goto L11
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            HagoOfficialLabel r0 = RadioVideoSeatView.h0(this.a);
            if (r0 != null) goto L5;
            Intrinsics.x("mHagoOfficialLabel");
            r0 = null;
        L5:
            r0.setVisibility(8);
        }
    }

    public RadioVideoSeatView(@NotNull Context r2, @Nullable com.yy.hiyo.channel.plugins.radio.seat.warpper.b r3, @Nullable RadioSeatPresenter.f r4, @Nullable com.yy.hiyo.channel.base.service.j r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.l = true;
        this.x = -1;
        this.A = new com.yy.base.event.kvo.helper.a(this);
        this.C = CommonExtensionsKt.d(45).intValue();
        this.D = CommonExtensionsKt.d(27).intValue();
        this.E = CommonExtensionsKt.d(13).intValue();
        this.F = CommonExtensionsKt.d(15).intValue();
        this.w = r3;
        this.s = r4;
        this.t = r5;
        init();
    }

    public static final /* synthetic */ void A0(RadioVideoSeatView r0, boolean r1) {
        r0.w2(r1);
    }

    private final void B0() {
        F0();
        com.yy.hiyo.channel.plugins.radio.seat.a r0 = this.m;
        if (r0 == null) goto L12;
        RelationInfo r1 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).zE(r0.b());
        this.r = r1;
        if (r1 == null) goto L13;
        StringBuilder r2 = new StringBuilder();
        r2.append("bindKvoData：");
        com.yy.hiyo.channel.base.service.j r3 = this.t;
        if (r3 == null) goto L9;
        String r4 = r3.e();
    L10:
        r2.append(r4);
        com.yy.base.logger.m.b("RadioVideoSeatView", r2.toString(), new Object[0]);
        this.A.d(r1);
        this.B = true;
        return;
    L9:
        r4 = null;
        goto L10
    L13:
        return;
    }

    private final void C1(String r3) {
        this.v = "";
        YYTextView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mNickTv");
        r0 = null;
    L5:
        r0.setEllipsize(TextUtils.TruncateAt.END);
        setNickViewText(r3);
    }

    private final void E0() {
        com.yy.hiyo.channel.plugins.radio.seat.a r0 = this.m;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.c());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L14;
        com.yy.hiyo.channel.plugins.radio.seat.warpper.b r2 = this.w;
        if (r2 == null) goto L14;
        if (r2 == null) goto L16;
        r2.d();
        return;
    L16:
        return;
    L14:
        setRightButtonVisible(3);
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void F0() {
        StringBuilder r0 = new StringBuilder();
        r0.append("clearKvo：");
        com.yy.hiyo.channel.base.service.j r1 = this.t;
        if (r1 == null) goto L5;
        String r2 = r1.e();
    L6:
        r0.append(r2);
        com.yy.base.logger.m.b("RadioVideoSeatView", r0.toString(), new Object[0]);
        this.A.a();
        this.B = false;
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void G0() {
        StringBuilder r0 = new StringBuilder();
        r0.append("clickAvatar: ");
        RadioSeatPresenter.f r1 = this.s;
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.hashCode());
    L6:
        r0.append(r2);
        com.yy.base.logger.m.b("RadioVideoSeatView", r0.toString(), new Object[0]);
        com.yy.hiyo.channel.plugins.radio.seat.warpper.b r3 = this.w;
        if (r3 == null) goto L9;
        long r4 = r3.c();
    L11:
        if (r4 == com.yy.appbase.account.b.n()) goto L13;
    L18:
        RadioSeatPresenter.f r5 = this.s;
        if (r5 == null) goto L24;
        r5.a(r4);
        return;
    L24:
        return;
    L13:
        if (this.o == true) goto L18;
        RadioSeatPresenter.f r6 = this.s;
        if (r6 == null) goto L18;
        if (r6 == null) goto L22;
        r6.b(1);
        return;
    L22:
        return;
    L9:
        r4 = 0;
        goto L11
    L5:
        r2 = null;
        goto L6
    }

    private final void H0() {
        com.yy.hiyo.channel.plugins.radio.seat.warpper.b r0 = this.w;
        if (r0 == null) goto L5;
        long r1 = r0.c();
    L6:
        RelationInfo r2 = this.r;
        boolean r3 = true;
        if (r2 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        h1 r6 = null;
        if (this.n == false) goto L26;
        if (r4 == false) goto L26;
        this.n = false;
        if (isAttachToWindow() == false) goto L26;
        ObjectAnimator r5 = this.p;
        if (r5 == null) goto L21;
        if (r5 == null) goto L21;
        r5.end();
    L21:
        YYImageView r7 = this.c;
        if (r7 != null) goto L24;
        Intrinsics.x("mRightIconIv");
        r7 = null;
    L24:
        r7.setImageResource(R.drawable.icon_live_follow);
        w2(false);
        c2();
    L26:
        if (this.n == false) goto L28;
        return;
    L28:
        if (this.r == null) goto L65;
        ObjectAnimator r8 = this.q;
        if (r8 == null) goto L33;
        Intrinsics.e(r8);
        if (r8.isRunning() == false) goto L33;
        return;
    L33:
        RelationInfo r9 = this.r;
        if (r9 != null) goto L36;
    L38:
        boolean r10 = false;
    L39:
        if (r10 == false) goto L67;
        L0(7);
        LinkedHashMap r11 = new LinkedHashMap();
        r11.put("radio_model", "1");
        com.yy.hiyo.channel.base.service.j r12 = this.t;
        if (r12 == null) goto L46;
        EnterParam r13 = r12.v();
        if (r13 == null) goto L46;
        r6 = (h1) r13.getExtra("from_recommend_info", null);
    L46:
        if (r6 == null) goto L48;
        r11.put("token", r6.a());
    L60:
        com.yy.hiyo.channel.base.service.j r14 = this.t;
        if (r14 == null) goto L68;
        com.yy.hiyo.channel.base.hiido.b.h(r1, r14.e(), 7, r11);
        return;
    L68:
        return;
    L48:
        com.yy.hiyo.channel.base.service.j r15 = this.t;
        if (r15 == null) goto L55;
        EnterParam r16 = r15.v();
        if (r16 == null) goto L55;
        if (r1 != r16.matchedUid) goto L55;
    L56:
        if (r3 == false) goto L60;
        com.yy.hiyo.channel.plugins.radio.seat.warpper.b r17 = this.w;
        Intrinsics.e(r17);
        if (r.e(r17.f()) == true) goto L60;
        com.yy.hiyo.channel.plugins.radio.seat.warpper.b r18 = this.w;
        Intrinsics.e(r18);
        r11.put("token", r18.g());
        com.yy.hiyo.channel.plugins.radio.seat.warpper.b r19 = this.w;
        Intrinsics.e(r19);
        r11.put("post_id", r19.f());
        r11.put("send_post_uid", String.valueOf(r1));
        com.yy.hiyo.channel.plugins.radio.seat.warpper.b r20 = this.w;
        Intrinsics.e(r20);
        r11.put("post_pg_source", r20.b());
    L55:
        r3 = false;
        goto L56
    L67:
        return;
    L36:
        if (r9.isFollow() == true) goto L38;
        r10 = true;
        goto L39
    L65:
        return;
    L9:
        if (r2.isFollow() != true) goto L11;
        r4 = true;
        goto L12
    L5:
        r1 = 0;
        goto L6
    }

    private final void I0() {
        AlphaAnimation r0 = new AlphaAnimation(1.0f, 0.0f);
        r0.setFillAfter(false);
        r0.setDuration(250);
        r0.setAnimationListener(new a(this));
        NinePatchImageView r1 = this.b;
        if (r1 != null) goto L5;
        Intrinsics.x("mBgView");
        r1 = null;
    L5:
        r1.startAnimation(r0);
    }

    private final void J0() {
        t1();
        if (this.G == false) goto L5;
        return;
    L5:
        if (this.H != null) goto L7;
        this.H = new i(this);
    L7:
        u.X(this.H, 45000);
    }

    private static final void K0(RadioVideoSeatView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.G == true) goto L13;
        ScanAnimLayout r0 = r4.a;
        ScanAnimLayout r1 = null;
        if (r0 != null) goto L7;
        Intrinsics.x("scanAnimLayout");
        r0 = null;
    L7:
        r0.setOnAnimationListener(new b(r4));
        ScanAnimLayout r2 = r4.a;
        if (r2 != null) goto L10;
        Intrinsics.x("scanAnimLayout");
    L11:
        r1.setPaintColorFilter(new PorterDuffColorFilter(x0.b(R.color.white), PorterDuff.Mode.SRC_IN));
        r1.f0();
        r4.G = true;
        return;
    L10:
        r1 = r2;
        goto L11
    }

    private final void L0(int r8) {
        if (this.n == false) goto L5;
        return;
    L5:
        ScanAnimLayout r0 = this.a;
        YYImageView r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("scanAnimLayout");
        r0 = null;
    L8:
        r0.g0();
        t1();
        this.n = true;
        YYImageView r2 = this.c;
        if (r2 != null) goto L11;
        Intrinsics.x("mRightIconIv");
        r2 = null;
    L11:
        r2.setImageResource(R.drawable.icon_radio_following);
        w2(true);
        if (this.p != null) goto L21;
        YYImageView r3 = this.c;
        if (r3 != null) goto L16;
        Intrinsics.x("mRightIconIv");
    L17:
        ObjectAnimator r4 = com.yy.base.ani.g.b(r1, "rotation", new float[]{360.0f});
        this.p = r4;
        if (r4 == null) goto L21;
        r4.setRepeatCount(-1);
        goto L21
    L16:
        r1 = r3;
    L21:
        ObjectAnimator r5 = this.p;
        if (r5 == null) goto L25;
        r5.start();
    L25:
        if (this.r == null) goto L28;
        com.yy.hiyo.relation.base.a r6 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class);
        RelationInfo r7 = this.r;
        Intrinsics.e(r7);
        r6.Bd(r7.getUid(), com.yy.hiyo.relation.base.follow.c.a.b(String.valueOf(r8)), new RadioVideoSeatView$follow$1(this), new RadioVideoSeatView$follow$2(this));
        return;
    }

    private final void M0() {
        YYImageView r0 = this.c;
        YYTextView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mRightIconIv");
        r0 = null;
    L5:
        r0.setOnClickListener(new j(this));
        HeadFrameImageView r2 = this.d;
        if (r2 != null) goto L8;
        Intrinsics.x("mLogoIv");
        r2 = null;
    L8:
        r2.setOnClickListener(new k(this));
        YYTextView r3 = this.g;
        if (r3 != null) goto L11;
        Intrinsics.x("mNickTv");
        r3 = null;
    L11:
        r3.setOnClickListener(new l(this));
        YYTextView r4 = this.g;
        if (r4 != null) goto L14;
        Intrinsics.x("mNickTv");
    L15:
        r1.addTextChangedListener(new c(this));
        return;
    L14:
        r1 = r4;
        goto L15
    }

    private static final void N0(RadioVideoSeatView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.x != 2) goto L7;
        com.yy.hiyo.channel.plugins.radio.seat.warpper.b r3 = r1.w;
        if (r3 == null) goto L9;
        r3.e();
        return;
    L9:
        return;
    L7:
        r1.H0();
    }

    private static final void O0(RadioVideoSeatView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.G0();
    }

    private final void O1() {
        YYLinearLayout r0 = this.f;
        RelativeLayout.LayoutParams r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("llmNickTv");
        r0 = null;
    L5:
        r0.setMinimumWidth(0);
        YYImageView r1 = this.c;
        if (r1 != null) goto L8;
        Intrinsics.x("mRightIconIv");
        r1 = null;
    L8:
        ViewGroup.LayoutParams r4 = r1.getLayoutParams();
        if ((r4 instanceof RelativeLayout.LayoutParams) == false) goto L11;
        RelativeLayout.LayoutParams r5 = (RelativeLayout.LayoutParams) r4;
    L12:
        if (r5 == null) goto L14;
        r5.addRule(17, 0);
        r5.addRule(21);
        r1.setLayoutParams(r5);
    L14:
        YYLinearLayout r3 = this.f;
        if (r3 != null) goto L17;
        Intrinsics.x("llmNickTv");
        r3 = null;
    L17:
        ViewGroup.LayoutParams r6 = r3.getLayoutParams();
        if ((r6 instanceof RelativeLayout.LayoutParams) == false) goto L20;
        r2 = (RelativeLayout.LayoutParams) r6;
    L20:
        if (r2 == null) goto L23;
        r2.width = -2;
        r2.addRule(16, R.id.mRightIconIv);
        r3.setLayoutParams(r2);
        return;
    L23:
        return;
    L11:
        r5 = null;
        goto L12
    }

    private static final void P0(RadioVideoSeatView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ScanAnimLayout r2 = r0.a;
        if (r2 != null) goto L6;
        Intrinsics.x("scanAnimLayout");
        r2 = null;
    L6:
        if (r2.d0() == false) goto L8;
        r0.H0();
        return;
    L8:
        r0.G0();
    }

    private final void P1() {
        if (getVisibility() != 0) goto L5;
    L7:
        NinePatchImageView r0 = this.b;
        if (r0 != null) goto L10;
        Intrinsics.x("mBgView");
        r0 = null;
    L10:
        r0.setAlpha(1.0f);
        return;
    L5:
        if (this.l == false) goto L7;
        setVisibility(0);
        goto L7
    }

    public static /* synthetic */ void S(RadioVideoSeatView r0, View r1) {
        U1(r0, r1);
    }

    private final void S1(View r4) {
        com.yy.hiyo.channel.plugins.radio.fansclub.d r0 = this.I;
        if (r0 == null) goto L5;
        r0.i();
    L5:
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.yy.hiyo.channel.plugins.radio.fansclub.d r2 = new com.yy.hiyo.channel.plugins.radio.fansclub.d(r1, new n(this));
        this.I = r2;
        Intrinsics.e(r2);
        r2.j(r4, new o(this));
        com.yy.hiyo.channel.anchorfansclub.a.a.l();
    }

    public static /* synthetic */ void T(RadioVideoSeatView r0) {
        p2(r0);
    }

    public static /* synthetic */ void U(RadioVideoSeatView r0, View r1) {
        O0(r0, r1);
    }

    private final boolean U0() {
        YYImageView r0 = this.c;
        YYImageView r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("mRightIconIv");
        r0 = null;
    L6:
        if (r0.getVisibility() == 0) goto L15;
        YYImageView r2 = this.c;
        if (r2 != null) goto L10;
        Intrinsics.x("mRightIconIv");
    L12:
        if (r1.getVisibility() == 4) goto L15;
        return false;
    L10:
        r1 = r2;
    L15:
        return true;
    }

    private static final void U1(RadioVideoSeatView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.plugins.radio.fansclub.d r4 = r2.I;
        if (r4 == null) goto L5;
        r4.i();
    L5:
        RelationInfo r5 = r2.r;
        boolean r0 = true;
        if (r5 != null) goto L8;
    L10:
        r0 = false;
    L11:
        if (r0 == false) goto L13;
    L15:
        com.yy.hiyo.channel.plugins.radio.seat.warpper.b r6 = r2.w;
        if (r6 == null) goto L18;
        r6.e();
    L18:
        com.yy.hiyo.channel.anchorfansclub.a.a.e();
        return;
    L13:
        if (r2.n == true) goto L15;
        r2.H0();
        goto L15
    L8:
        if (r5.isFollow() != true) goto L10;
        goto L10
    }

    public static /* synthetic */ void V(RadioVideoSeatView r0) {
        K0(r0);
    }

    private final boolean V0(com.yy.hiyo.channel.plugins.radio.seat.a r8) {
        com.yy.hiyo.channel.plugins.radio.seat.a r0 = this.m;
        if (r0 != null) goto L5;
    L23:
        this.z = false;
        return false;
    L5:
        if (this.z == true) goto L23;
        if (r8 != null) goto L9;
    L22:
        return false;
    L9:
        if (r0 != null) goto L11;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == false) goto L22;
        String r9 = r8.a();
        com.yy.hiyo.channel.plugins.radio.seat.a r2 = this.m;
        if (r2 == null) goto L18;
        String r3 = r2.a();
    L20:
        if (p1.k(r9, r3) == false) goto L22;
        return true;
    L18:
        r3 = null;
        goto L20
    L11:
        if (r8.b() != r0.b()) goto L13;
        r1 = true;
        goto L14
    }

    public static /* synthetic */ void W(RadioVideoSeatView r0, View r1) {
        N0(r0, r1);
    }

    public static /* synthetic */ void X(RadioVideoSeatView r0) {
        Z1(r0);
    }

    public static /* synthetic */ void Y(RadioVideoSeatView r0, View r1) {
        P0(r0, r1);
    }

    public static final /* synthetic */ void Z(RadioVideoSeatView r0) {
        r0.I0();
    }

    private static final void Z1(RadioVideoSeatView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.I = null;
    }

    private final void a2() {
        AlphaAnimation r0 = new AlphaAnimation(0.0f, 1.0f);
        r0.setFillAfter(true);
        r0.setDuration(250);
        r0.setAnimationListener(new e(this));
        NinePatchImageView r1 = this.b;
        if (r1 != null) goto L5;
        Intrinsics.x("mBgView");
        r1 = null;
    L5:
        r1.startAnimation(r0);
    }

    public static final /* synthetic */ String b0(RadioVideoSeatView r0) {
        return r0.j;
    }

    public static final /* synthetic */ NinePatchImageView c0(RadioVideoSeatView r0) {
        return r0.b;
    }

    private final void c2() {
        if (this.q != null) goto L8;
        YYImageView r0 = this.c;
        if (r0 != null) goto L7;
        Intrinsics.x("mRightIconIv");
        r0 = null;
    L7:
        ObjectAnimator r1 = com.yy.base.ani.g.b(r0, "alpha", new float[]{1.0f, 0.0f});
        this.q = r1;
        Intrinsics.e(r1);
        r1.setDuration(700);
        ObjectAnimator r2 = this.q;
        Intrinsics.e(r2);
        r2.addListener(new f(this));
    L8:
        ObjectAnimator r3 = this.q;
        Intrinsics.e(r3);
        if (r3.isRunning() == true) goto L12;
        ObjectAnimator r4 = this.q;
        Intrinsics.e(r4);
        r4.start();
        return;
    }

    public static final /* synthetic */ String d0(RadioVideoSeatView r0) {
        return r0.u;
    }

    private final void e2(RelationInfo r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("updateFollowCallback isFollow: ");
        YYImageView r1 = null;
        if (r6 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r6.isFollow());
    L6:
        r0.append(com.yy.appbase.extension.a.a(r2));
        r0.append(" , attache: ");
        r0.append(isAttachToWindow());
        com.yy.base.logger.m.l("RadioVideoSeatView", r0.toString(), new Object[0]);
        this.n = false;
        if (r6 == null) goto L9;
        Boolean r7 = Boolean.valueOf(r6.isFollow());
    L11:
        if (com.yy.appbase.extension.a.a(r7) == false) goto L13;
        return;
    L13:
        if (isAttachToWindow() == false) goto L25;
        ObjectAnimator r8 = this.p;
        if (r8 == null) goto L18;
        if (r8 == null) goto L18;
        r8.end();
    L18:
        YYImageView r9 = this.c;
        if (r9 != null) goto L21;
        Intrinsics.x("mRightIconIv");
    L22:
        r1.setImageResource(R.drawable.icon_live_follow);
        w2(false);
        return;
    L21:
        r1 = r9;
        goto L22
    L25:
        return;
    L9:
        r7 = null;
        goto L11
    L5:
        r2 = null;
        goto L6
    }

    public static final /* synthetic */ int f0(RadioVideoSeatView r0) {
        return r0.x;
    }

    private final void f2(Boolean r3) {
        ObjectAnimator r0 = this.p;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        boolean r1 = false;
        w2(false);
        if (Intrinsics.c(r3, Boolean.TRUE) == true) goto L11;
        setFollowIconVisible(true);
        this.K = true;
        ObjectAnimator r4 = this.q;
        if (r4 == null) goto L10;
        r4.cancel();
    L10:
        J0();
        return;
    L11:
        ObjectAnimator r5 = this.q;
        if (r5 != null) goto L14;
    L16:
        if (r1 == false) goto L18;
        return;
    L18:
        if (this.n == true) goto L23;
        setRightButtonVisible(4);
        E0();
        return;
    L23:
        return;
    L14:
        if (r5.isRunning() != true) goto L16;
        r1 = true;
        goto L16
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.fansclub.d g0(RadioVideoSeatView r0) {
        return r0.I;
    }

    private final void g2(boolean r2, float r3) {
        if (U0() == false) goto L14;
        if (r2 == false) goto L7;
    L5:
        O1();
    L9:
        NinePatchImageView r4 = this.b;
        if (r4 != null) goto L12;
        Intrinsics.x("mBgView");
        r4 = null;
    L12:
        r4.post(new m(this));
        return;
    L7:
        if (Build.VERSION.SDK_INT <= 23) goto L5;
        setFollowViewEndOfNick(r3);
        goto L9
    }

    public static final /* synthetic */ HagoOfficialLabel h0(RadioVideoSeatView r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean i0(RadioVideoSeatView r0) {
        return r0.K;
    }

    private final void init() {
        this.n = false;
        this.o = false;
        View.inflate(getContext(), R.layout.layout_channel_radio_video_seat_v2, this);
        setLayoutParams(new RelativeLayout.LayoutParams(-2, x0.d(R.dimen.radio_top_bar_user_info_height)));
        setVisibility(4);
        View r1 = findViewById(R.id.scanAnimLayout);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.scanAnimLayout)");
        this.a = (ScanAnimLayout) r1;
        View r2 = findViewById(R.id.mBgView);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.mBgView)");
        NinePatchImageView r3 = (NinePatchImageView) r2;
        this.b = r3;
        HeadFrameImageView r4 = null;
        if (r3 != null) goto L5;
        Intrinsics.x("mBgView");
        r3 = null;
    L5:
        r3.setAlpha(0.0f);
        View r5 = findViewById(R.id.mRightIconIv);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.mRightIconIv)");
        this.c = (YYImageView) r5;
        View r6 = findViewById(R.id.mLogoIv);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.mLogoIv)");
        HeadFrameImageView r7 = (HeadFrameImageView) r6;
        this.d = r7;
        if (r7 != null) goto L8;
        Intrinsics.x("mLogoIv");
    L9:
        r4.setFrameGoneOrInvisible(4);
        View r0 = findViewById(R.id.mNickTv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.mNickTv)");
        this.g = (YYTextView) r0;
        View r8 = findViewById(R.id.llmNickTv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.llmNickTv)");
        this.f = (YYLinearLayout) r8;
        View r9 = findViewById(R.id.imgLock);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.imgLock)");
        this.h = (YYImageView) r9;
        View r10 = findViewById(R.id.hagoOfficialIv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.hagoOfficialIv)");
        this.i = (HagoOfficialLabel) r10;
        setBgViewUi(this.j);
        M0();
        return;
    L8:
        r4 = r7;
        goto L9
    }

    public static final /* synthetic */ YYImageView j0(RadioVideoSeatView r0) {
        return r0.c;
    }

    public static final /* synthetic */ String k0(RadioVideoSeatView r0) {
        return r0.v;
    }

    public static final /* synthetic */ RelationInfo m0(RadioVideoSeatView r0) {
        return r0.r;
    }

    public static final /* synthetic */ ScanAnimLayout n0(RadioVideoSeatView r0) {
        return r0.a;
    }

    public static final /* synthetic */ void o0(RadioVideoSeatView r0) {
        r0.t1();
    }

    public static final /* synthetic */ void p0(RadioVideoSeatView r0, String r1) {
        r0.C1(r1);
    }

    private static final void p2(RadioVideoSeatView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        NinePatchImageView r2 = r1.b;
        if (r2 != null) goto L5;
        Intrinsics.x("mBgView");
        r2 = null;
    L5:
        r2.setAlpha(1.0f);
    }

    public static final /* synthetic */ void q0(RadioVideoSeatView r0, boolean r1) {
        r0.setFollowIconVisible(r1);
    }

    private final void q2(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new g(this));
    }

    public static final /* synthetic */ void r0(RadioVideoSeatView r0, com.yy.hiyo.channel.plugins.radio.fansclub.d r1) {
        r0.I = r1;
    }

    private final void s2() {
        YYTextView r0 = this.g;
        YYTextView r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mNickTv");
        r0 = null;
    L5:
        TextPaint r1 = r0.getPaint();
        YYTextView r3 = this.g;
        if (r3 != null) goto L8;
        Intrinsics.x("mNickTv");
        r3 = null;
    L8:
        String r4 = r3.getText().toString();
        YYTextView r5 = this.g;
        if (r5 != null) goto L11;
        Intrinsics.x("mNickTv");
        r5 = null;
    L11:
        float r6 = Layout.getDesiredWidth(r4, 0, r5.getText().length(), r1) + this.F;
        int r7 = getRootViewMaxWidth();
        if (r7 > 0) goto L14;
        int r8 = w0.d(80.0f);
    L18:
        HagoOfficialLabel r9 = this.i;
        if (r9 != null) goto L22;
        Intrinsics.x("mHagoOfficialLabel");
        r9 = null;
    L22:
        if (r9.getVisibility() != 0) goto L24;
        boolean r10 = true;
    L25:
        if (r10 == false) goto L28;
        r8 = r8 - this.E;
    L28:
        if (r6 < r8) goto L36;
        YYTextView r11 = this.g;
        if (r11 != null) goto L33;
        Intrinsics.x("mNickTv");
        r11 = null;
    L33:
        if (r11.getText().length() < 7) goto L36;
        g2(true, r6);
    L37:
        P1();
        StringBuilder r12 = new StringBuilder();
        r12.append("nick: ");
        YYTextView r13 = this.g;
        if (r13 != null) goto L40;
        Intrinsics.x("mNickTv");
        r13 = null;
    L40:
        r12.append(r13.getText());
        r12.append(", nickLength: ");
        YYTextView r14 = this.g;
        if (r14 != null) goto L43;
        Intrinsics.x("mNickTv");
    L44:
        r12.append(r2.getText().length());
        r12.append(", measureWidth: ");
        r12.append(r6);
        r12.append(", nickMaxWidth: ");
        r12.append(r8);
        r12.append(", seatMaxWidth: ");
        r12.append(r7);
        com.yy.base.logger.m.b("RadioVideoSeatView", r12.toString(), new Object[0]);
        return;
    L43:
        r2 = r14;
    L36:
        g2(false, r6);
        goto L37
    L24:
        r10 = false;
        goto L25
    L14:
        if (U0() == false) goto L16;
        r8 = (r7 - this.C) - this.D;
        goto L18
    L16:
        r8 = r7 - this.C;
        goto L18
    }

    private final void setFollowIconVisible(boolean r1) {
        if (r1 == false) goto L4;
        setRightButtonVisible(1);
        return;
    L4:
        setRightButtonVisible(4);
        E0();
    }

    private final void setFollowViewEndOfNick(float r5) {
        YYLinearLayout r0 = this.f;
        RelativeLayout.LayoutParams r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("llmNickTv");
        r0 = null;
    L5:
        r0.setMinimumWidth((int) r5);
        YYLinearLayout r6 = this.f;
        if (r6 != null) goto L8;
        Intrinsics.x("llmNickTv");
        r6 = null;
    L8:
        ViewGroup.LayoutParams r1 = r6.getLayoutParams();
        if ((r1 instanceof RelativeLayout.LayoutParams) == false) goto L11;
        RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) r1;
    L13:
        if (r3 == null) goto L15;
        r3.width = -2;
        r3.addRule(16, 0);
        r6.setLayoutParams(r3);
    L15:
        YYImageView r7 = this.c;
        if (r7 != null) goto L18;
        Intrinsics.x("mRightIconIv");
        r7 = null;
    L18:
        ViewGroup.LayoutParams r4 = r7.getLayoutParams();
        if ((r4 instanceof RelativeLayout.LayoutParams) == false) goto L21;
        r2 = (RelativeLayout.LayoutParams) r4;
    L21:
        if (r2 == null) goto L24;
        r2.addRule(21, 0);
        r2.addRule(17, R.id.llmNickTv);
        r7.setLayoutParams(r2);
        return;
    L24:
        return;
    L11:
        r3 = null;
        goto L13
    }

    private final void setNickViewText(String r2) {
        YYTextView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mNickTv");
        r0 = null;
    L5:
        r0.setText(r2);
    }

    private final void setRightButtonVisible(int r10) {
        int r0 = this.x;
        if (r0 != r10) goto L5;
        return;
    L5:
        boolean r2 = true;
        if (r10 == 3) goto L8;
        boolean r4 = true;
    L9:
        RelativeLayout.LayoutParams r8 = null;
        NinePatchImageView r9 = null;
        RelativeLayout.LayoutParams r11 = null;
        if (r0 != (-1)) goto L12;
    L11:
        boolean r1 = true;
    L28:
        t2(r10);
        if (r10 == (-1)) goto L40;
        if (r10 == 3) goto L36;
        if (r10 == 4) goto L40;
        YYImageView r12 = this.c;
        if (r12 != null) goto L35;
        Intrinsics.x("mRightIconIv");
        r12 = null;
    L35:
        com.yy.weight.extensions.k.Y(r12);
    L45:
        if (r1 == true) goto L61;
        NinePatchImageView r3 = this.b;
        if (r3 != null) goto L50;
        Intrinsics.x("mBgView");
        r3 = null;
    L50:
        if (r3.getAlpha() == 1.0f) goto L53;
        r2 = false;
    L53:
        if (r2 == true) goto L98;
        NinePatchImageView r5 = this.b;
        if (r5 != null) goto L57;
        Intrinsics.x("mBgView");
    L58:
        r9.setAlpha(1.0f);
        return;
    L57:
        r9 = r5;
        goto L58
    L98:
        return;
    L61:
        if (r4 == false) goto L70;
        NinePatchImageView r6 = this.b;
        if (r6 != null) goto L65;
        Intrinsics.x("mBgView");
        r6 = null;
    L65:
        ViewGroup.LayoutParams r13 = r6.getLayoutParams();
        if ((r13 instanceof RelativeLayout.LayoutParams) == false) goto L68;
        r11 = (RelativeLayout.LayoutParams) r13;
    L68:
        if (r11 == null) goto L96;
        r11.addRule(19, R.id.mRightIconIv);
        r6.setLayoutParams(r11);
    L96:
        C1(this.u);
        return;
    L70:
        YYLinearLayout r7 = this.f;
        if (r7 != null) goto L73;
        Intrinsics.x("llmNickTv");
        r7 = null;
    L73:
        ViewGroup.LayoutParams r14 = r7.getLayoutParams();
        if ((r14 instanceof RelativeLayout.LayoutParams) == false) goto L76;
        RelativeLayout.LayoutParams r15 = (RelativeLayout.LayoutParams) r14;
    L77:
        if (r15 == null) goto L79;
        r15.width = -2;
        r15.addRule(16, 0);
        r7.setLayoutParams(r15);
    L79:
        NinePatchImageView r16 = this.b;
        if (r16 != null) goto L82;
        Intrinsics.x("mBgView");
        r16 = null;
    L82:
        ViewGroup.LayoutParams r17 = r16.getLayoutParams();
        if ((r17 instanceof RelativeLayout.LayoutParams) == false) goto L85;
        RelativeLayout.LayoutParams r18 = (RelativeLayout.LayoutParams) r17;
    L86:
        if (r18 == null) goto L88;
        r18.addRule(19, R.id.llmNickTv);
        r16.setLayoutParams(r18);
    L88:
        YYImageView r19 = this.c;
        if (r19 != null) goto L91;
        Intrinsics.x("mRightIconIv");
        r19 = null;
    L91:
        ViewGroup.LayoutParams r20 = r19.getLayoutParams();
        if ((r20 instanceof RelativeLayout.LayoutParams) == false) goto L94;
        r8 = (RelativeLayout.LayoutParams) r20;
    L94:
        if (r8 == null) goto L96;
        r8.addRule(17, 0);
        r8.addRule(21, 0);
        r19.setLayoutParams(r8);
        goto L96
    L85:
        r18 = null;
        goto L86
    L76:
        r15 = null;
        goto L77
    L36:
        YYImageView r110 = this.c;
        if (r110 != null) goto L39;
        Intrinsics.x("mRightIconIv");
        r110 = null;
    L39:
        com.yy.weight.extensions.k.E(r110);
    L40:
        YYImageView r111 = this.c;
        if (r111 != null) goto L43;
        Intrinsics.x("mRightIconIv");
        r111 = null;
    L43:
        com.yy.weight.extensions.k.J(r111);
        goto L45
    L12:
        YYImageView r21 = this.c;
        if (r21 != null) goto L16;
        Intrinsics.x("mRightIconIv");
        r21 = null;
    L16:
        if (r21.getVisibility() == 0) goto L24;
        YYImageView r22 = this.c;
        if (r22 != null) goto L21;
        Intrinsics.x("mRightIconIv");
        r22 = null;
    L21:
        if (r22.getVisibility() == 4) goto L24;
        boolean r23 = false;
    L25:
        if (r4 != r23) goto L11;
        r1 = false;
    L24:
        r23 = true;
        goto L25
    L8:
        r4 = false;
        goto L9
    }

    public static final /* synthetic */ void t0(RadioVideoSeatView r0, boolean r1) {
        r0.K = r1;
    }

    private final void t1() {
        if (this.G == true) goto L8;
        Runnable r0 = this.H;
        if (r0 == null) goto L9;
        u.Z(r0);
        this.H = null;
        return;
    L9:
        return;
    }

    private final void t2(int r4) {
        this.x = r4;
        YYImageView r1 = null;
        if (r4 != 1) goto L5;
        YYImageView r5 = this.c;
        if (r5 != null) goto L15;
        Intrinsics.x("mRightIconIv");
    L16:
        int r6 = R.drawable.icon_live_follow;
    L17:
        r1.setImageResource(r6);
        return;
    L15:
        r1 = r5;
        goto L16
    L5:
        if (r4 != 2) goto L19;
        YYImageView r7 = this.c;
        if (r7 != null) goto L10;
        Intrinsics.x("mRightIconIv");
    L11:
        r6 = R.drawable.icon_head_fans_entry;
        goto L17
    L10:
        r1 = r7;
        goto L11
    }

    public static final /* synthetic */ void u0(RadioVideoSeatView r0, String r1) {
        r0.v = r1;
    }

    public static final /* synthetic */ void v0(RadioVideoSeatView r0) {
        r0.a2();
    }

    public static final /* synthetic */ void w0(RadioVideoSeatView r0, RelationInfo r1) {
        r0.e2(r1);
    }

    private final void w2(boolean r5) {
        YYImageView r0 = null;
        if (r5 == false) goto L17;
        if (e0.i() == false) goto L11;
        YYImageView r6 = this.c;
        if (r6 != null) goto L9;
        Intrinsics.x("mRightIconIv");
    L10:
        r0.setPadding(w0.d(4.0f), w0.d(4.0f), 0, w0.d(4.0f));
        return;
    L9:
        r0 = r6;
        goto L10
    L11:
        YYImageView r7 = this.c;
        if (r7 != null) goto L14;
        Intrinsics.x("mRightIconIv");
    L15:
        r0.setPadding(0, w0.d(4.0f), w0.d(4.0f), w0.d(4.0f));
        return;
    L14:
        r0 = r7;
        goto L15
    L17:
        if (e0.i() == false) goto L23;
        YYImageView r8 = this.c;
        if (r8 != null) goto L21;
        Intrinsics.x("mRightIconIv");
    L22:
        r0.setPadding(w0.d(4.0f), 0, 0, 0);
        return;
    L21:
        r0 = r8;
        goto L22
    L23:
        YYImageView r9 = this.c;
        if (r9 != null) goto L26;
        Intrinsics.x("mRightIconIv");
    L27:
        r0.setPadding(0, 0, w0.d(4.0f), 0);
        return;
    L26:
        r0 = r9;
        goto L27
    }

    public static final /* synthetic */ void x0(RadioVideoSeatView r0) {
        r0.s2();
    }

    public static final /* synthetic */ void z0(RadioVideoSeatView r0, int r1) {
        r0.t2(r1);
    }

    public void H1(@Nullable String r6, long r7, int r9) {
        if (r6 != null) goto L4;
        return;
    L4:
        HeadFrameImageView r10 = this.d;
        HeadFrameImageView r0 = null;
        if (r10 != null) goto L8;
        Intrinsics.x("mLogoIv");
        r10 = null;
    L8:
        if (Intrinsics.c(r6, r10.getTag(R.id.lcrlp_logo)) == false) goto L10;
        return;
    L10:
        HeadFrameImageView r11 = this.d;
        if (r11 != null) goto L13;
        Intrinsics.x("mLogoIv");
        r11 = null;
    L13:
        com.yy.base.imageloader.g.s0(r11.getCircleImageView(), r6 + x1.s(75)).m();
        HeadFrameImageView r12 = this.d;
        if (r12 != null) goto L16;
        Intrinsics.x("mLogoIv");
        r12 = null;
    L16:
        r12.setTag(R.id.lcrlp_logo, r6);
        HeadFrameImageView r8 = this.d;
        if (r8 != null) goto L19;
        Intrinsics.x("mLogoIv");
        r8 = null;
    L19:
        com.yy.weight.press.c.c(r8.getCircleImageView(), 1.0f);
        P1();
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.G.getTest(), com.yy.appbase.abtest.newab.a.f) == false) goto L26;
        HeadFrameImageView r13 = this.d;
        if (r13 != null) goto L24;
        Intrinsics.x("mLogoIv");
    L25:
        r0.Ec(w0.d(31.0f), w0.d(0.5f));
        goto L26
    L24:
        r0 = r13;
    L26:
        q2(r7);
    }

    protected boolean Q0() {
        return false;
    }

    public final void Q1() {
        ScanAnimLayout r0 = this.a;
        ScanAnimLayout r2 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("scanAnimLayout");
        r0 = null;
    L6:
        if (r0.d0() == false) goto L8;
    L22:
        com.yy.base.logger.m.d("RadioVideoSeatView", "isScanAnimating, showFansClubGuide return", new Object[0]);
        return;
    L8:
        if (isAttachToWindow() == false) goto L22;
        NinePatchImageView r1 = this.b;
        if (r1 != null) goto L13;
        Intrinsics.x("mBgView");
        r1 = null;
    L13:
        S1(r1);
        ScanAnimLayout r3 = this.a;
        if (r3 != null) goto L16;
        Intrinsics.x("scanAnimLayout");
        r3 = null;
    L16:
        r3.setOnAnimationListener(new d(this));
        ScanAnimLayout r4 = this.a;
        if (r4 != null) goto L19;
        Intrinsics.x("scanAnimLayout");
    L20:
        r2.setPaintColorFilter(new PorterDuffColorFilter(x0.b(R.color.transparent), PorterDuff.Mode.SRC_IN));
        r2.f0();
        return;
    L19:
        r2 = r4;
        goto L20
    }

    public final void d2(@Nullable com.yy.hiyo.channel.plugins.radio.seat.warpper.b r1, @Nullable RadioSeatPresenter.f r2, @Nullable com.yy.hiyo.channel.base.service.j r3) {
        this.t = r3;
        this.w = r1;
        this.s = r2;
        boolean r4 = true;
        this.z = true;
        if (this.n == false) goto L5;
        return;
    L5:
        if (this.x == 2) goto L16;
        RelationInfo r5 = this.r;
        if (r5 != null) goto L9;
    L11:
        r4 = false;
    L12:
        if (r4 == false) goto L17;
        E0();
        return;
    L17:
        return;
    L9:
        if (r5.isFollow() != true) goto L11;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        com.yy.hiyo.channel.plugins.radio.seat.view.c r0 = this.f956J;
        if (r0 == null) goto L8;
        NinePatchImageView r2 = this.b;
        if (r2 != null) goto L7;
        Intrinsics.x("mBgView");
        r2 = null;
    L7:
        r0.d(r2);
    L8:
        this.f956J = null;
        setBgViewUi(null);
        r2(false);
        setNickViewText("...");
        setRightButtonVisible(4);
        HagoOfficialLabel r3 = this.i;
        if (r3 != null) goto L11;
        Intrinsics.x("mHagoOfficialLabel");
        r3 = null;
    L11:
        com.yy.weight.extensions.k.E(r3);
        HeadFrameImageView r4 = this.d;
        if (r4 != null) goto L14;
        Intrinsics.x("mLogoIv");
        r4 = null;
    L14:
        r4.setTag(R.id.lcrlp_logo, "");
        r4.setHeadFrame(null);
        com.yy.base.imageloader.g.s0(r4.getCircleImageView(), "").m();
        setRootLayoutVisible(false);
        this.m = null;
        this.n = false;
        this.o = false;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.G = false;
        this.u = null;
        this.v = null;
        this.w = null;
        this.z = false;
        com.yy.hiyo.channel.plugins.radio.fansclub.d r1 = this.I;
        if (r1 == null) goto L17;
        r1.i();
    L17:
        this.I = null;
    }

    @Nullable
    public final View getLogoView() {
        HeadFrameImageView r0 = this.d;
        if (r0 != null) goto L6;
        Intrinsics.x("mLogoIv");
        return null;
    L6:
        return r0;
    }

    protected int getRootViewMaxWidth() {
        if (this.y > 0) goto L16;
        if ((getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        View r1 = ((ViewGroup) r0).findViewById(R.id.ranking_ry_barrier);
        if (r1 == null) goto L11;
        this.y = r1.getWidth();
    L11:
        if (this.y >= 0) goto L14;
        this.y = 0;
    L14:
        return this.y;
    L16:
        return this.y;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public boolean n1() {
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.hiyo.channel.plugins.radio.seat.a r0 = this.m;
        if (r0 == null) goto L13;
        Intrinsics.e(r0);
        if (r0.c() == true) goto L14;
        B0();
        YYImageView r1 = this.c;
        if (r1 != null) goto L10;
        Intrinsics.x("mRightIconIv");
        r1 = null;
    L10:
        if (r1.getVisibility() != 0) goto L15;
        J0();
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator r0 = this.p;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.end();
        this.p = null;
    L5:
        F0();
        t1();
        com.yy.hiyo.channel.plugins.radio.fansclub.d r1 = this.I;
        if (r1 == null) goto L8;
        r1.i();
    L8:
        this.I = null;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        if (Q0() == false) goto L8;
        int r0 = getRootViewMaxWidth();
        if (r0 <= 0) goto L8;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r0, Integer.MIN_VALUE), r3);
        return;
    L8:
        super.onMeasure(r2, r3);
    }

    public final void r2(boolean r2) {
        YYImageView r0 = this.h;
        if (r0 != null) goto L5;
        Intrinsics.x("imgLock");
        r0 = null;
    L5:
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    public void setAvatarFrame(@Nullable String r5) {
        HeadFrameImageView r2 = null;
        if (TextUtils.isEmpty(r5) == false) goto L9;
        HeadFrameImageView r6 = this.d;
        if (r6 != null) goto L7;
        Intrinsics.x("mLogoIv");
        r6 = null;
    L7:
        r6.setHeadFrame(null);
        return;
    L9:
        if (r.k(r5, this.k) == true) goto L23;
        this.k = r5;
        HeadFrameImageView r0 = this.d;
        if (r0 != null) goto L13;
        Intrinsics.x("mLogoIv");
        r0 = null;
    L13:
        r0.setMaxSize(true);
        HeadFrameImageView r1 = this.d;
        if (r1 != null) goto L16;
        Intrinsics.x("mLogoIv");
        r1 = null;
    L16:
        r1.setFrameWidthAndHeight(w0.d(27.0f));
        HeadFrameImageView r3 = this.d;
        if (r3 != null) goto L19;
        Intrinsics.x("mLogoIv");
    L20:
        r2.setHeadFrame(r5);
        return;
    L19:
        r2 = r3;
        goto L20
    }

    public final void setBgViewUi(@Nullable String r7) {
        boolean r0 = TextUtils.isEmpty(r7);
        boolean r1 = true;
        int r2 = R.drawable.bg_4d000000_20dp;
        NinePatchImageView r3 = null;
        if (r0 == true) goto L27;
        this.j = r7;
        ChannelCommonConfig r4 = com.yy.hiyo.channel.base.bean.l.b.e();
        if (r4 == null) goto L12;
        Integer r5 = r4.getLiveTopBitmapConcat();
        if (r5 == null) goto L12;
        if (r5.intValue() != 0) goto L12;
    L13:
        if (r1 == false) goto L20;
        NinePatchImageView r8 = this.b;
        if (r8 != null) goto L17;
        Intrinsics.x("mBgView");
    L18:
        String r9 = this.j;
        Intrinsics.e(r9);
        r3.q(r9, R.drawable.bg_4d000000_20dp);
        return;
    L17:
        r3 = r8;
        goto L18
    L20:
        if (this.f956J != null) goto L22;
        this.f956J = new com.yy.hiyo.channel.plugins.radio.seat.view.c();
    L22:
        com.yy.hiyo.channel.plugins.radio.seat.view.c r6 = this.f956J;
        Intrinsics.e(r6);
        NinePatchImageView r10 = this.b;
        if (r10 != null) goto L25;
        Intrinsics.x("mBgView");
    L26:
        Intrinsics.e(r7);
        r6.e(r3, r7);
        return;
    L25:
        r3 = r10;
    L12:
        r1 = false;
        goto L13
    L27:
        ABConfig<com.yy.appbase.abtest.i> r11 = com.yy.appbase.abtest.newab.d.G;
        com.yy.base.logger.m.l("RadioVideoSeatView", "getBgView abValue:%s", new Object[]{r11.getTest()});
        if (Intrinsics.c(r11.getTest(), com.yy.appbase.abtest.newab.a.f) == true) goto L30;
    L32:
        NinePatchImageView r12 = this.b;
        if (r12 != null) goto L35;
        Intrinsics.x("mBgView");
    L36:
        r3.setBackgroundResource(r2);
        return;
    L35:
        r3 = r12;
        goto L36
    L30:
        if (n1() == false) goto L32;
        r2 = R.drawable.bg_4d000000_ffb802_17dp;
        goto L32
    }

    public final void setRightButtonVisibleFromWrapper(int r3) {
        RelationInfo r0 = this.r;
        if (r0 == null) goto L5;
        boolean r1 = r0.isFollow();
    L7:
        if (this.n == true) goto L12;
        if (r1 == false) goto L13;
        setRightButtonVisible(r3);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = false;
        goto L7
    }

    public final void setRootLayoutVisible(boolean r1) {
        this.l = r1;
        if (r1 == false) goto L5;
        com.yy.weight.extensions.k.Y(this);
        return;
    L5:
        com.yy.weight.extensions.k.E(this);
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void updateFollowStatus(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        this.r = (RelationInfo) r4.t();
        this.n = false;
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("updateFollowStatus isFollow: ");
        RelationInfo r1 = this.r;
        Boolean r2 = null;
        if (r1 == null) goto L8;
        Boolean r3 = Boolean.valueOf(r1.isFollow());
    L9:
        r0.append(r3);
        r0.append(" dismissRunning: ");
        ObjectAnimator r5 = this.q;
        if (r5 == null) goto L12;
        Boolean r6 = Boolean.valueOf(r5.isRunning());
    L13:
        r0.append(r6);
        r0.append(" following: ");
        r0.append(this.n);
        com.yy.base.logger.m.l("RadioVideoSeatView", r0.toString(), new Object[0]);
        RelationInfo r7 = this.r;
        if (r7 == null) goto L16;
        r2 = Boolean.valueOf(r7.isFollow());
    L16:
        f2(r2);
        return;
    L12:
        r6 = null;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    public final void x2(@Nullable com.yy.hiyo.channel.plugins.radio.seat.a r8, boolean r9) {
        Boolean r0 = null;
        if (r8 != null) goto L5;
    L8:
        StringBuilder r1 = new StringBuilder();
        r1.append("updateSeat, nick: ");
        if (r8 == null) goto L11;
        String r2 = r8.a();
    L12:
        r1.append(r2);
        com.yy.base.logger.m.b("RadioVideoSeatView", r1.toString(), new Object[0]);
        if (V0(r8) == false) goto L23;
        if (r8 == null) goto L17;
        r0 = Boolean.valueOf(r8.c());
    L17:
        if (com.yy.appbase.extension.a.a(r0) == false) goto L19;
        return;
    L19:
        if (this.B == true) goto L41;
        B0();
        return;
    L41:
        return;
    L23:
        if (this.G == true) goto L25;
        this.G = !n1();
    L25:
        this.m = r8;
        if (r8 != null) goto L28;
    L37:
        this.o = false;
        this.u = "";
        setNickViewText(x0.k(R.string.tips_channel_radio_owner_not_in));
    L38:
        setFollowIconVisible(false);
        F0();
        return;
    L28:
        if (r8.b() == 0) goto L37;
        this.o = true;
        if (Intrinsics.c(this.u, kotlin.text.h.f1(r8.a()).toString()) == true) goto L42;
        String r3 = kotlin.text.h.f1(r8.a()).toString();
        this.u = r3;
        setNickViewText(r3);
        if (r8.c() == true) goto L38;
        if (r9 == false) goto L43;
        B0();
        return;
    L43:
        return;
    L42:
        return;
    L11:
        r2 = null;
        goto L12
    L5:
        if (TextUtils.isEmpty(r8.a()) == false) goto L8;
        this.u = null;
    }
}
