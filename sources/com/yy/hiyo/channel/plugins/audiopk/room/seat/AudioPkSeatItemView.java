package com.yy.hiyo.channel.plugins.audiopk.room.seat;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.speakwave.SeatSpeakWaveBean;
import com.yy.hiyo.channel.base.service.i1;
import com.yy.hiyo.channel.cbase.widget.seat.speakwave.SeatSpeakWaveContainer;
import com.yy.hiyo.channel.component.seat.SeatAnimationManager;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.TeamTheme;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class AudioPkSeatItemView extends YYConstraintLayout {

    @ColorInt
    private static final int A = 0;

    @NotNull
    public static final a v = null;
    private static final String w = null;
    private static final int x = 0;
    private static final int y = 0;

    @ColorInt
    private static final int z = 0;

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.databinding.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private View g;

    @Nullable
    private SeatAnimationManager h;

    @Nullable
    private com.yy.hiyo.channel.component.seat.b i;

    @NotNull
    private HashSet<Integer> j;

    @NotNull
    private HashSet<Integer> k;

    @Nullable
    private com.yy.hiyo.channel.cbase.tools.c l;
    private boolean m;

    @NotNull
    private final YYTextView n;

    @Nullable
    private String o;

    @Nullable
    private String p;

    @Nullable
    private SeatItem q;

    @Nullable
    private com.yy.hiyo.channel.component.seat.k.a r;
    private int s;

    @NotNull
    private final kotlin.j t;

    @NotNull
    private final kotlin.j u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ AudioPkSeatItemView a;
        final /* synthetic */ SeatItem b;

        b(AudioPkSeatItemView r1, SeatItem r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            AudioPkSeatItemView.B3(this.a, this.b);
            this.a.getAlphaAnimator().start();
        }
    }

    public static final class c implements j0 {
        private long a;
        final /* synthetic */ AudioPkSeatItemView b;

        c(long r1, AudioPkSeatItemView r3) {
            this.b = r3;
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@Nullable List<Integer> r6) {
            if (r6 != null) goto L7;
            com.yy.base.featurelog.d.b("FTHeadFrame", "SeatItemHolder getSingleHeadFrame list null", new Object[0]);
            return;
        L7:
            if (r6.isEmpty() == false) goto L11;
            com.yy.base.featurelog.d.b("FTHeadFrame", "SeatItemHolder getSingleHeadFrame list size 0", new Object[0]);
            return;
        L11:
            if (AudioPkSeatItemView.v3(this.b).b != null) goto L13;
            return;
        L13:
            if (com.yy.base.g.f == false) goto L15;
            com.yy.base.featurelog.d.b("FTHeadFrame", "SeatItemHolder getSingleHeadFrame uid:%s, headFrame:%s", new Object[]{Long.valueOf(this.a), r6.get(0)});
        L15:
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L20;
            t r1 = (t) r0.U(t.class);
            if (r1 == null) goto L20;
            t.a r7 = r1.W3(r6.get(0).intValue());
        L21:
            if (r7 != null) goto L23;
        L27:
            AudioPkSeatItemView.v3(this.b).b.setHeadFrame("");
            return;
        L23:
            if (p1.G(r7.a) == false) goto L27;
            if (r7.b == true) goto L27;
            AudioPkSeatItemView.v3(this.b).b.Fc(r7.a, 0.9f);
            return;
        L20:
            r7 = null;
            goto L21
        }
    }

    static {
        v = new a(null);
        w = x1.s(75);
        x = com.yy.base.utils.i.e("#ffc102");
        y = w0.d(15.0f);
        z = com.yy.base.utils.i.e("#28d5a5");
        A = com.yy.base.utils.i.e("#ffc102");
    }

    public AudioPkSeatItemView(@NotNull Context r5, @NotNull AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "attributeSet");
        super(r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.audiopk.databinding.j r9 = com.yy.hiyo.channel.plugins.audiopk.databinding.j.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r9;
        this.f = kotlin.k.b(new AudioPkSeatItemView$avatar$2(this));
        this.j = new HashSet();
        this.k = new HashSet();
        this.m = true;
        this.s = 99;
        r9.b.setOnClickListener(new com.yy.hiyo.channel.plugins.audiopk.room.seat.a(this));
        r9.b.setOnLongClickListener(new com.yy.hiyo.channel.plugins.audiopk.room.seat.b(this));
        View r0 = findViewById(R.id.ll_calculator);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.ll_calculator)");
        this.g = r0;
        YYTextView r1 = r9.l;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.seatIndex");
        this.n = r1;
        setClipChildren(false);
        setClipToPadding(false);
        r9.n.getWaveView().setDuration(2000);
        r9.n.getWaveView().setStyle(Paint.Style.FILL);
        r9.n.getWaveView().setMaxRadiusRate(1.4f);
        r9.n.getWaveView().setInterpolator(new androidx.interpolator.view.animation.c());
        r9.w.setLoops(1);
        r9.u.setLoops(0);
        r9.u.setCallback(new com.yy.hiyo.channel.plugins.audiopk.room.seat.c(this));
        boolean r10 = e0.i();
        YYTextView r11 = r9.o;
        if (r10 == false) goto L10;
        Drawable r2 = x0.e(R.drawable.bg_surrender_state);
        Intrinsics.checkNotNullExpressionValue(r2, "getDrawable(R.drawable.bg_surrender_state)");
        Drawable r12 = new com.yy.weight.drawable.c(r2);
    L11:
        r11.setBackground(r12);
        C3();
        this.h = new SeatAnimationManager(this, this.j, this.k);
        this.t = kotlin.k.b(new AudioPkSeatItemView$warningAnimator$2(this));
        this.u = kotlin.k.b(new AudioPkSeatItemView$alphaAnimator$2(this));
        return;
    L10:
        r12 = x0.e(R.drawable.bg_surrender_state);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r13 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r9 = com.yy.hiyo.channel.plugins.audiopk.databinding.j.b(r13, this);
        goto L7
    }

    public AudioPkSeatItemView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.audiopk.databinding.j r9 = com.yy.hiyo.channel.plugins.audiopk.databinding.j.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r9;
        this.f = kotlin.k.b(new AudioPkSeatItemView$avatar$2(this));
        this.j = new HashSet();
        this.k = new HashSet();
        this.m = true;
        this.s = 99;
        r9.b.setOnClickListener(new com.yy.hiyo.channel.plugins.audiopk.room.seat.a(this));
        r9.b.setOnLongClickListener(new com.yy.hiyo.channel.plugins.audiopk.room.seat.b(this));
        View r10 = findViewById(R.id.ll_calculator);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.ll_calculator)");
        this.g = r10;
        YYTextView r11 = r9.l;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.seatIndex");
        this.n = r11;
        setClipChildren(false);
        setClipToPadding(false);
        r9.n.getWaveView().setDuration(2000);
        r9.n.getWaveView().setStyle(Paint.Style.FILL);
        r9.n.getWaveView().setMaxRadiusRate(1.4f);
        r9.n.getWaveView().setInterpolator(new androidx.interpolator.view.animation.c());
        r9.w.setLoops(1);
        r9.u.setLoops(0);
        r9.u.setCallback(new com.yy.hiyo.channel.plugins.audiopk.room.seat.c(this));
        boolean r12 = e0.i();
        YYTextView r13 = r9.o;
        if (r12 == false) goto L10;
        Drawable r14 = x0.e(R.drawable.bg_surrender_state);
        Intrinsics.checkNotNullExpressionValue(r14, "getDrawable(R.drawable.bg_surrender_state)");
        Drawable r15 = new com.yy.weight.drawable.c(r14);
    L11:
        r13.setBackground(r15);
        C3();
        this.h = new SeatAnimationManager(this, this.j, this.k);
        this.t = kotlin.k.b(new AudioPkSeatItemView$warningAnimator$2(this));
        this.u = kotlin.k.b(new AudioPkSeatItemView$alphaAnimator$2(this));
        return;
    L10:
        r15 = x0.e(R.drawable.bg_surrender_state);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r16 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r9 = com.yy.hiyo.channel.plugins.audiopk.databinding.j.b(r16, this);
        goto L7
    }

    public static final /* synthetic */ void B3(AudioPkSeatItemView r0, SeatItem r1) {
        r0.setUpBackground(r1);
    }

    private final boolean M3(SeatItem r3) {
        if (r3.theme >= TeamTheme.TEAM_THEME_ICE.getValue()) goto L5;
    L7:
        return false;
    L5:
        if (r3.theme >= TeamTheme.TEAM_THEME_FIRE.getValue()) goto L7;
        return true;
    }

    private final boolean N3(SeatItem r8) {
        SeatItem r0 = this.q;
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.bean.g r1 = r0.mCalculatorData;
        if (r1 == null) goto L9;
        if (r8.mCalculatorData.a() != r1.a()) goto L9;
        boolean r9 = true;
    L10:
        if (r9 == true) goto L12;
        return true;
    L12:
        return false;
    L9:
        r9 = false;
        goto L10
    }

    private final boolean O3() {
        int r0 = this.s;
        if (r0 > 99) goto L5;
    L7:
        return false;
    L5:
        if (r0 >= 300) goto L7;
        return true;
    }

    private final boolean P3(SeatItem r4) {
        SeatItem r0 = this.q;
        if (r0 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r5 == true) goto L10;
        return true;
    L10:
        return false;
    L5:
        if (r4.level != r0.level) goto L7;
        r5 = true;
        goto L8
    }

    public static /* synthetic */ void T3(AudioPkSeatItemView r0, SeatItem r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.S3(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setData");
    }

    private final boolean V3(SeatItem r3) {
        if (r3 != null) goto L5;
        r3 = this.q;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (O3() == true) goto L9;
        return false;
    L9:
        if (r3.hasUser() == true) goto L11;
        return false;
    L11:
        if (r3.isFreezed() == false) goto L13;
        return false;
    L13:
        return true;
    }

    static /* synthetic */ boolean W3(AudioPkSeatItemView r0, SeatItem r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L7;
        r1 = null;
    L7:
        return r0.V3(r1);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldShowWeapon");
    }

    private final boolean X3(SeatItem r8) {
        SeatItem r0 = this.q;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r8.uid == r0.uid) goto L7;
        return true;
    L7:
        if (r8.statusFlag == r0.statusFlag) goto L9;
        return true;
    L9:
        if (r8.isSpeaking == r0.isSpeaking) goto L11;
        return true;
    L11:
        if (r8.theme == r0.theme) goto L13;
        return true;
    L13:
        if (r8.lost == r0.lost) goto L15;
        return true;
    L15:
        if (r8.level == r0.level) goto L17;
        return true;
    L17:
        if (r8.isEnemy == r0.isEnemy) goto L19;
        return true;
    L19:
        if (r8.warning == r0.warning) goto L21;
        return true;
    L21:
        if (r8.surrenderState == r0.surrenderState) goto L23;
        return true;
    L23:
        if (r8.mCalculatorData.a() == r0.mCalculatorData.a()) goto L25;
        return true;
    L25:
        if (Intrinsics.c(r8.userInfo.avatar, this.o) == true) goto L27;
        return true;
    L27:
        if (Intrinsics.c(r8.userInfo.nick, this.p) == true) goto L30;
        return true;
    L30:
        return false;
    }

    private final void Y3(SeatItem r3) {
        if (r3.hasUser() == true) goto L5;
    L10:
        RecycleImageView r4 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.micIcon");
        com.yy.weight.extensions.k.E(r4);
        return;
    L5:
        if (r3.isMicForbidden() == false) goto L8;
        RecycleImageView r5 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.micIcon");
        com.yy.weight.extensions.k.Y(r5);
        this.d.h.setImageResource(R.drawable.icon_voiceforbid);
        return;
    L8:
        if (r3.isMicOpen() == true) goto L10;
        this.d.h.setImageResource(R.drawable.icon_voiceoff);
        RecycleImageView r6 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.micIcon");
        com.yy.weight.extensions.k.Y(r6);
    }

    private final AnimatorSet getWarningAnimator() {
        Object r0 = this.t.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-warningAnimator>(...)");
        return (AnimatorSet) r0;
    }

    public static /* synthetic */ void r3(AudioPkSeatItemView r0, View r1) {
        t3(r0, r1);
    }

    public static /* synthetic */ boolean s3(AudioPkSeatItemView r0, View r1) {
        return u3(r0, r1);
    }

    private final void setHeadFrame(long r3) {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((t) r0.U(t.class)).at(r3, new c(r3, this));
    }

    private final void setSeatAnim(SeatItem r5) {
        if (r5.isFreezed() == false) goto L10;
        getWarningAnimator().cancel();
        YYView r0 = this.d.t;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.warningView");
        com.yy.weight.extensions.k.E(r0);
        YYLinearLayout r1 = this.d.s;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.warningTopView");
        com.yy.weight.extensions.k.E(r1);
        YYSvgaImageView r2 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.seatLoseAnim");
        com.yy.weight.extensions.k.Y(r2);
        SeatItem r3 = this.q;
        if (r3 == null) goto L9;
        Intrinsics.e(r3);
        if (r3.isFreezed() == true) goto L9;
        Q3(r5);
        return;
    L9:
        setUpBackground(r5);
        return;
    L10:
        YYSvgaImageView r4 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.seatLoseAnim");
        com.yy.weight.extensions.k.E(r4);
        if (r5.warning == true) goto L13;
    L17:
        getWarningAnimator().cancel();
        YYView r6 = this.d.t;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.warningView");
        com.yy.weight.extensions.k.E(r6);
        YYLinearLayout r7 = this.d.s;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.warningTopView");
        com.yy.weight.extensions.k.E(r7);
    L18:
        getAlphaAnimator().cancel();
        goto L9
    L13:
        if (O3() == false) goto L17;
        this.d.t.setBackgroundResource(R.drawable.audio_pk_seat_warning);
        YYView r8 = this.d.t;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.warningView");
        com.yy.weight.extensions.k.Y(r8);
        YYLinearLayout r9 = this.d.s;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.warningTopView");
        com.yy.weight.extensions.k.Y(r9);
        if (getWarningAnimator().isRunning() == true) goto L18;
        getWarningAnimator().start();
        goto L18
    }

    private final void setUpAvatar(SeatItem r6) {
        boolean r2 = true;
        int r3 = 0;
        if (r6.isFreezed() == false) goto L13;
        SeatItem r7 = this.q;
        if (r7 != null) goto L7;
    L9:
        r2 = false;
    L10:
        if (r2 == false) goto L44;
        HeadFrameImageView r8 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.avatar");
        com.yy.weight.extensions.k.E(r8);
        return;
    L44:
        return;
    L7:
        if (r7.isFreezed() != true) goto L9;
    L13:
        HeadFrameImageView r0 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatar");
        com.yy.weight.extensions.k.Y(r0);
        this.d.b.setAlpha(1.0f);
        this.d.b.setLeaveViewVisibility(false);
        if (r6.hasUser() == false) goto L27;
        if ((!p1.m(this.o, r6.userInfo.avatar)) == true) goto L18;
    L22:
        CircleImageView r1 = this.d.b.getCircleImageView();
        if (r6.isSpeaking == false) goto L25;
        r3 = z;
    L25:
        r1.setBorderColor(r3);
        return;
    L18:
        if (r6.userInfo.sex != ESexType.ESTFemale.getValue()) goto L20;
        int r4 = R.drawable.icon_avatar_default_female;
    L21:
        setHeadFrame(r6.uid);
        com.yy.base.imageloader.g.s0(this.d.b.getCircleImageView(), r6.userInfo.avatar + w).q(x0.e(r4)).h(r4).m();
        goto L22
    L20:
        r4 = R.drawable.icon_avatar_default_male;
        goto L21
    L27:
        if (M3(r6) == false) goto L36;
        if (r6.isLocked() == false) goto L32;
        int r9 = R.drawable.audio_pk_seat_lock_blue;
    L42:
        com.yy.base.imageloader.g.R(this.d.b.getCircleImageView(), "", r9);
        this.d.b.Fc("", 0.9f);
        this.d.b.getCircleImageView().setBorderColor(0);
        return;
    L32:
        if (r6.isEnemy == false) goto L34;
        r9 = R.drawable.audio_pk_seat_empty_blue;
        goto L42
    L34:
        r9 = R.drawable.audio_pk_seat_sitable_blue;
        goto L42
    L36:
        if (r6.isLocked() == false) goto L39;
        r9 = R.drawable.audio_pk_seat_lock_red;
        goto L42
    L39:
        if (r6.isEnemy == false) goto L41;
        r9 = R.drawable.audio_pk_seat_empty_red;
        goto L42
    L41:
        r9 = R.drawable.audio_pk_seat_sitable_red;
        goto L42
    }

    private final void setUpBackground(SeatItem r2) {
        boolean r0 = r2.isFreezed();
        boolean r3 = M3(r2);
        if (r0 == false) goto L7;
        if (r3 == false) goto L6;
        int r4 = R.drawable.audio_pk_lose_seat_blue;
    L10:
        setBackgroundResource(r4);
        return;
    L6:
        r4 = R.drawable.audio_pk_lose_seat_red;
        goto L10
    L7:
        if (r3 == false) goto L9;
        r4 = R.drawable.bg_seat_blue;
        goto L10
    L9:
        r4 = R.drawable.bg_seat_red;
        goto L10
    }

    private final void setUpIndexView(SeatItem r6) {
        int r2 = 1;
        int r3 = 0;
        if (r6.isFreezed() == false) goto L13;
        SeatItem r7 = this.q;
        if (r7 != null) goto L7;
    L9:
        r2 = 0;
    L10:
        if (r2 == 0) goto L25;
        YYTextView r8 = this.d.l;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.seatIndex");
        com.yy.weight.extensions.k.E(r8);
        return;
    L25:
        return;
    L7:
        if (r7.isFreezed() != true) goto L9;
    L13:
        YYTextView r0 = this.d.l;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.seatIndex");
        com.yy.weight.extensions.k.Y(r0);
        this.d.l.setAlpha(1.0f);
        if (r6.hasUser() == false) goto L22;
        this.d.b.setLeaveViewVisibility(false);
        this.d.l.setTextSize(10.0f);
        this.d.l.setBackgroundResource(R.drawable.room_seat_index);
        Drawable r1 = this.d.l.getBackground();
        if (r6.userInfo.sex != ESexType.ESTFemale.getValue()) goto L18;
        r2 = 0;
    L18:
        r1.setLevel(r2);
        ViewGroup.LayoutParams r4 = this.d.l.getLayoutParams();
        r4.width = CommonExtensionsKt.d(12).intValue();
        ViewGroup.LayoutParams r5 = this.d.l.getLayoutParams();
        r5.height = CommonExtensionsKt.d(12).intValue();
        CircleImageView r9 = this.d.b.getCircleImageView();
        if (r6.isSpeaking == false) goto L21;
        r3 = z;
    L21:
        r9.setBorderColor(r3);
    L23:
        setSeatIndex(r6);
        return;
    L22:
        this.d.l.setTextSize(12.0f);
        this.d.l.getLayoutParams().width = -2;
        this.d.l.getLayoutParams().height = -2;
        this.d.l.setBackgroundResource(0);
        goto L23
    }

    private final void setUpNickName(SeatItem r4) {
        boolean r1 = false;
        if (r4.isFreezed() == false) goto L13;
        SeatItem r5 = this.q;
        if (r5 != null) goto L7;
    L9:
        if (r1 == false) goto L20;
        YYTextView r6 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.nickName");
        com.yy.weight.extensions.k.E(r6);
        com.yy.weight.extensions.k.E(this.g);
        return;
    L20:
        return;
    L7:
        if (r5.isFreezed() != true) goto L9;
        r1 = true;
        goto L9
    L13:
        if (r4.hasUser() == false) goto L18;
        this.d.i.setVisibility(0);
        this.d.i.setAlpha(1.0f);
        this.d.i.setText(r4.userInfo.nick);
        this.g.setAlpha(1.0f);
        com.yy.hiyo.channel.cbase.tools.c r0 = this.l;
        if (r0 == null) goto L17;
        r0.c(r4);
    L17:
        com.yy.weight.extensions.k.Y(this.g);
        return;
    L18:
        this.d.i.setTextColor(-1);
        this.d.i.setVisibility(8);
        this.d.k.setVisibility(8);
        com.yy.weight.extensions.k.E(this.g);
    }

    private final void setUpSurrenderState(SeatItem r3) {
        int r4 = r3.surrenderState;
        if (r4 != 0) goto L5;
    L15:
        YYTextView r5 = this.d.o;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.surrenderState");
        com.yy.weight.extensions.k.E(r5);
        return;
    L5:
        if (r4 != 1) goto L7;
        YYTextView r6 = this.d.o;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.surrenderState");
        com.yy.weight.extensions.k.Y(r6);
        this.d.o.setText("🏳️" + x0.k(R.string.tips_surrender_agree));
        return;
    L7:
        if (r4 != 2) goto L9;
        YYTextView r7 = this.d.o;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.surrenderState");
        com.yy.weight.extensions.k.Y(r7);
        YYTextView r8 = this.d.o;
        int r0 = R.string.tips_surrender_deciding;
    L13:
        r8.setText(r0);
        return;
    L9:
        if (r4 != 3) goto L15;
        YYTextView r9 = this.d.o;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.surrenderState");
        com.yy.weight.extensions.k.Y(r9);
        r8 = this.d.o;
        r0 = R.string.tips_surrender_rejected;
        goto L13
    }

    private static final void t3(AudioPkSeatItemView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        SeatItem r2 = r0.q;
        if (r2 == null) goto L8;
        com.yy.hiyo.channel.component.seat.k.a r3 = r0.r;
        if (r3 == null) goto L9;
        r3.a1(r2);
        return;
    L9:
        return;
    }

    private static final boolean u3(AudioPkSeatItemView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        SeatItem r4 = r2.q;
        if (r4 != null) goto L5;
        return true;
    L5:
        if (r4.hasUser() == false) goto L12;
        int r0 = r2.D3(r4.index % 10);
        com.yy.hiyo.channel.component.seat.k.a r1 = r2.r;
        if (r1 == null) goto L13;
        r1.Sc(r4, r0, r2.d.b);
        return true;
    L13:
        return true;
    L12:
        return true;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.databinding.j v3(AudioPkSeatItemView r0) {
        return r0.d;
    }

    public static final /* synthetic */ View w3(AudioPkSeatItemView r0) {
        return r0.g;
    }

    public static final /* synthetic */ SeatItem y3(AudioPkSeatItemView r0) {
        return r0.q;
    }

    public static final /* synthetic */ boolean z3(AudioPkSeatItemView r0) {
        return r0.m;
    }

    protected void C3() {
        this.j.add(Integer.valueOf(R.id.speak_anim));
        this.j.add(Integer.valueOf(R.id.avatar));
        this.j.add(Integer.valueOf(R.id.hatCap));
        this.j.add(Integer.valueOf(R.id.micIcon));
        this.j.add(Integer.valueOf(R.id.ready_icon));
        this.k.add(Integer.valueOf(R.id.seat_index));
        this.k.add(Integer.valueOf(R.id.nick_name));
        this.k.add(Integer.valueOf(R.id.ll_calculator));
    }

    protected final int D3(int r1) {
        switch(r1) {
            case 3: goto L7;
            case 4: goto L6;
            case 5: goto L5;
            case 6: goto L4;
            case 7: goto L5;
            case 8: goto L4;
            default: goto L12;
        };
    L4:
        return 4;
    L5:
        return 3;
    L6:
        return 2;
    L7:
        return 1;
    L12:
        return r1;
    }

    @Nullable
    public String H3(int r2) {
        return SeatWeaponHelper.a.g(r2);
    }

    @Nullable
    public String J3(int r2, int r3, boolean r4) {
        return SeatWeaponHelper.a.h(r2, r3, r4);
    }

    public final void K3(boolean r4) {
        if (r4 == true) goto L16;
        YYSvgaImageView r5 = this.d.u;
        float r1 = 0.0f;
        if (e0.i() == false) goto L6;
        float r0 = 0.0f;
    L7:
        r5.setRotationY(r0);
        YYSvgaImageView r6 = this.d.w;
        if (e0.i() == true) goto L11;
        r1 = 180.0f;
    L11:
        r6.setRotationY(r1);
        this.d.v.setGuidelinePercent(0.8f);
        YYSvgaImageView r7 = this.d.u;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.weaponAnim");
        ViewGroup.LayoutParams r2 = r7.getLayoutParams();
        if (r2 == null) goto L15;
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
        r3.z = 0.35f;
        r7.setLayoutParams(r3);
        ViewGroup.LayoutParams r8 = this.d.w.getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r9 = (ConstraintLayout.LayoutParams) r8;
        r9.q = -1;
        r9.s = this.d.v.getId();
        return;
    L15:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L6:
        r0 = 180.0f;
        goto L7
    }

    public final void L3(@NotNull com.yy.hiyo.channel.component.seat.b r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.i = r3;
        View r0 = this.g;
        if ((r0 instanceof YYPlaceHolderView) == false) goto L6;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.weight.YYPlaceHolderView");
        this.l = r3.m3((YYPlaceHolderView) r0);
        return;
    }

    public final void Q3(@NotNull SeatItem r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        YYSvgaImageView r0 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.seatLoseAnim");
        com.yy.weight.extensions.k.Y(r0);
        if (this.d.m.m() == false) goto L5;
        return;
    L5:
        com.yy.base.ani.a.c(getAlphaAnimator(), this, "");
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.d.m;
        if (M3(r5) == false) goto L8;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.plugins.audiopk.b.D;
    L9:
        Intrinsics.checkNotNullExpressionValue(r3, "if (isBlueTheme(data)) D…lue else DR.lose_seat_red");
        r1.l(r2, r3, new b(this, r5), true);
        return;
    L8:
        r3 = com.yy.hiyo.channel.plugins.audiopk.b.E;
        goto L9
    }

    public final void R3(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "svgaUrl");
        SeatAnimationManager r0 = this.h;
        if (r0 == null) goto L6;
        r0.D(r2, r3);
        return;
    }

    public final void S3(@NotNull SeatItem r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r6, "seatItem");
        SeatItem r0 = this.q;
        boolean r1 = false;
        if (r0 == null) goto L5;
        com.yy.base.logger.m.b("FTAPkAudioPkSeatItemView", "oldData index " + r0.index + " level " + r0.level + "  lost " + r0.isFreezed() + " uid " + r0.uid + "  statusFlag " + Integer.toBinaryString((int) r0.statusFlag) + " warning " + r0.warning + " score " + r0.mCalculatorData.a() + " nick " + this.p, new Object[0]);
    L5:
        if (r7 == false) goto L7;
    L9:
        SeatAnimationManager r8 = this.h;
        if (r8 == null) goto L13;
        if (r8 == null) goto L13;
        r8.r(r6.uid, r6.index);
    L13:
        this.d.d.W(r6.uid);
        com.yy.hiyo.channel.component.seat.b r9 = this.i;
        if (r9 == null) goto L20;
        com.yy.hiyo.channel.base.service.j r10 = r9.getChannel();
        if (r10 == null) goto L20;
        i1 r11 = r10.A3();
        if (r11 == null) goto L20;
        SeatSpeakWaveBean r12 = r11.C3(r6.uid);
    L21:
        this.d.n.setData(r12);
        setSeatAnim(r6);
        setUpSurrenderState(r6);
        setUpNickName(r6);
        setUpAvatar(r6);
        setUpIndexView(r6);
        a4(r6);
        Y3(r6);
        if (V3(r6) == true) goto L24;
        c4(false, r6);
    L37:
        UserInfoKS r13 = r6.userInfo;
        this.o = r13.avatar;
        this.p = r13.nick;
        this.q = r6;
        return;
    L24:
        if (this.d.u.m() == false) goto L35;
        SeatItem r14 = this.q;
        if (r14 != null) goto L28;
    L30:
        if (r1 == false) goto L35;
        if (this.m == false) goto L37;
        if (N3(r6) == false) goto L37;
    L28:
        if (r6.level != r14.level) goto L30;
        r1 = true;
    L35:
        c4(true, r6);
    L20:
        r12 = null;
        goto L21
    L7:
        if (X3(r6) == true) goto L9;
    }

    public final void a4(@NotNull SeatItem r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        com.yy.base.logger.m.o();
        if (r3.isFreezed() == false) goto L6;
        SeatSpeakWaveContainer r4 = this.d.n;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.speakAnim");
        com.yy.weight.extensions.k.E(r4);
        this.d.n.getWaveView().p();
        return;
    L6:
        SeatSpeakWaveContainer r0 = this.d.n;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.speakAnim");
        com.yy.weight.extensions.k.Y(r0);
        if (r3.isSpeaking == true) goto L9;
        return;
    L9:
        if ((r3.index % 10) != 1) goto L11;
        int r5 = A;
    L12:
        this.d.n.getWaveView().setColor(r5);
        this.d.n.getWaveView().o();
        this.d.b.getCircleImageView().setBorderColor(r5);
        return;
    L11:
        r5 = z;
        goto L12
    }

    public final void c4(boolean r4, @Nullable SeatItem r5) {
        if (r4 == false) goto L18;
        if (r5 == null) goto L18;
        this.m = !N3(r5);
        if (P3(r5) == false) goto L8;
        com.yy.framework.core.ui.svga.i.m(this.d.w, H3(r5.theme), true);
    L8:
        String r6 = J3(r5.theme, r5.level, this.m);
        if (r6 != null) goto L11;
    L14:
        boolean r7 = true;
    L15:
        if (r7 == true) goto L18;
        YYSvgaImageView r8 = this.d.u;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.weaponAnim");
        com.yy.weight.extensions.k.Y(r8);
        com.yy.framework.core.ui.svga.i.m(this.d.u, r6, true);
        return;
    L11:
        if (r6.length() == 0) goto L14;
        r7 = false;
    L18:
        this.d.w.I();
        this.d.w.setImageDrawable(null);
        this.d.u.I();
        YYSvgaImageView r9 = this.d.u;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.weaponAnim");
        com.yy.weight.extensions.k.E(r9);
    }

    public final void destroy() {
        SeatAnimationManager r0 = this.h;
        if (r0 == null) goto L6;
        r0.s();
        return;
    }

    public final ValueAnimator getAlphaAnimator() {
        return (ValueAnimator) this.u.getValue();
    }

    @NotNull
    public final HeadFrameImageView getAvatar() {
        return (HeadFrameImageView) this.f.getValue();
    }

    @Nullable
    public final com.yy.hiyo.channel.component.seat.k.a getListener() {
        return this.r;
    }

    public final int getPkState() {
        return this.s;
    }

    @NotNull
    protected final YYTextView getSeatIndexTv() {
        return this.n;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.d.n.getWaveView().setInitialRadius((r1 * 0.763f) / 2);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r4) {
        super.onWindowVisibilityChanged(r4);
        SeatItem r0 = this.q;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r4 == 0) goto L7;
        getWarningAnimator().cancel();
        getAlphaAnimator().cancel();
        YYView r5 = this.d.t;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.warningView");
        com.yy.weight.extensions.k.E(r5);
        YYLinearLayout r6 = this.d.s;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.warningTopView");
        com.yy.weight.extensions.k.E(r6);
        this.d.n.getWaveView().p();
        this.d.m.I();
        this.d.u.I();
        YYSvgaImageView r7 = this.d.u;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.weaponAnim");
        com.yy.weight.extensions.k.E(r7);
        return;
    L7:
        if (r0.warning == false) goto L14;
        if (getWarningAnimator().isRunning() == true) goto L14;
        if (O3() == false) goto L14;
        YYView r8 = this.d.t;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.warningView");
        com.yy.weight.extensions.k.Y(r8);
        YYLinearLayout r9 = this.d.s;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.warningTopView");
        com.yy.weight.extensions.k.Y(r9);
        getWarningAnimator().start();
    L14:
        if (r0.hasUser() == true) goto L16;
        return;
    L16:
        if (W3(this, null, 1, null) == false) goto L22;
        SeatItem r10 = this.q;
        Intrinsics.e(r10);
        c4(true, r10);
        return;
    }

    public final void setListener(@Nullable com.yy.hiyo.channel.component.seat.k.a r1) {
        this.r = r1;
    }

    public final void setPkState(int r2) {
        this.s = r2;
        SeatItem r3 = this.q;
        if (r3 == null) goto L6;
        S3(r3, true);
        return;
    }

    protected void setSeatIndex(@NotNull SeatItem r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        if (r5.hasUser() == false) goto L5;
        YYTextView r0 = this.d.l;
        String r6 = String.valueOf(r5.index % 10);
    L6:
        r0.setText(r6);
        return;
    L5:
        r0 = this.d.l;
        r6 = x0.l(R.string.short_tips_seat_index, new Object[]{Integer.valueOf(r5.index % 10)});
        goto L6
    }
}
