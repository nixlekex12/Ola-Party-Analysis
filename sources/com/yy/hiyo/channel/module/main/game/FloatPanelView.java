package com.yy.hiyo.channel.module.main.game;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.e0;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FloatPanelView extends YYFrameLayout {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.channel.databinding.k a;

    @Nullable
    private b b;
    private long c;
    private int d;

    @NotNull
    private final int[] f;

    @NotNull
    private final Rect g;

    @NotNull
    private final Rect h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            return d1.g("key_last_float_win_sound_state", false);
        }
    }

    public interface b {
        void W1();

        void X1(int r1);

        void Y1();

        void Z1(boolean r1);

        void a2();

        void b2();

        void c2(boolean r1);

        void onClose();

        void onDismiss();
    }

    static {
        i = new a(null);
    }

    @JvmOverloads
    public FloatPanelView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FloatPanelView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.k r8 = com.yy.hiyo.channel.databinding.k.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Cha…ontainerBinding::inflate)");
        this.a = r8;
        this.f = new int[2];
        this.g = new Rect();
        this.h = new Rect();
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setOnTouchListener(new com.yy.hiyo.channel.module.main.game.a(this));
        r8.b.h.setOnClickListener(new com.yy.hiyo.channel.module.main.game.b(this));
        r8.b.g.setOnClickListener(new c(this));
        r8.b.c.setOnClickListener(new d(this));
        r8.b.d.setOnClickListener(new e(this));
        r8.b.b.setOnClickListener(new f(this));
        r8.b.f.setOnClickListener(new g(this));
        r8.b.m.setOnClickListener(new h(this));
        r8.b.k.setOnClickListener(new i(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.databinding.k.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ FloatPanelView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void Ac(FloatPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.b;
        if (r2 == null) goto L6;
        r2.X1(r0.d);
        return;
    }

    private static final void Bc(FloatPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.b;
        if (r2 == null) goto L5;
        r2.a2();
    L5:
        b r3 = r0.b;
        if (r3 == null) goto L9;
        r3.onDismiss();
        return;
    }

    private static final void Cc(FloatPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.b;
        if (r2 == null) goto L6;
        r2.Y1();
        return;
    }

    private static final void Ec(FloatPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.b;
        if (r2 == null) goto L6;
        r2.W1();
        return;
    }

    private static final void Fc(FloatPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.b;
        if (r2 == null) goto L6;
        r2.onClose();
        return;
    }

    private static final void Ic(FloatPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.b;
        if (r2 == null) goto L6;
        r2.b2();
        return;
    }

    private static final void Jc(FloatPanelView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        b r3 = r1.b;
        if (r3 == null) goto L5;
        r3.Z1(!i.a());
    L5:
        r1.Nc();
    }

    private static final void Kc(FloatPanelView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (e0.f(r2.c) == false) goto L9;
        b r4 = r2.b;
        if (r4 == null) goto L13;
        boolean r5 = false;
    L7:
        r4.c2(r5);
        return;
    L13:
        return;
    L9:
        if (e0.d(r2.c) == false) goto L15;
        r4 = r2.b;
        if (r4 == null) goto L16;
        r5 = true;
        goto L7
    L16:
        return;
    }

    public static /* synthetic */ void gc(FloatPanelView r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void hc(FloatPanelView r0, View r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void jc(FloatPanelView r0, View r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void lc(FloatPanelView r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void mc(FloatPanelView r0, View r1) {
        Fc(r0, r1);
    }

    public static /* synthetic */ void pc(FloatPanelView r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ boolean qc(FloatPanelView r0, View r1, MotionEvent r2) {
        return xc(r0, r1, r2);
    }

    public static /* synthetic */ void uc(FloatPanelView r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void wc(FloatPanelView r0, View r1) {
        Jc(r0, r1);
    }

    private static final boolean xc(FloatPanelView r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r3 = r0.b;
        if (r3 == null) goto L7;
        r3.onDismiss();
        return true;
    L7:
        return true;
    }

    public final void Mc(@NotNull k r8) {
        Intrinsics.checkNotNullParameter(r8, "ballView");
        if ((r8.getLayoutParams() instanceof WindowManager.LayoutParams) == false) goto L10;
        ViewGroup.LayoutParams r0 = r8.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams r1 = (WindowManager.LayoutParams) r0;
        this.a.b.b().measure(View.MeasureSpec.makeMeasureSpec(w0.d(150), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        BubbleLinearLayout r2 = this.a.b.b();
        Intrinsics.checkNotNullExpressionValue(r2, "binding.panelView.root");
        ViewGroup.LayoutParams r3 = this.a.b.b().getLayoutParams();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) r3;
        int r5 = this.a.b.b().getMeasuredWidth();
        this.a.b.b().getMeasuredHeight();
        int r6 = a1.f().m();
        a1.f().e();
        int r7 = r1.x;
        int r9 = r1.y;
        if (((r8.getMeasuredWidth() / 2) + r7) < (r6 / 2)) goto L8;
        r7 = (r7 - r5) + r8.getWidth();
    L8:
        r4.setMarginStart(r7);
        r4.topMargin = r9 + r8.getMeasuredHeight();
        r2.setArrowDirection(BubbleStyle.ArrowDirection.Up);
        r2.s();
        return;
    }

    public final void Nc() {
        if (i.a() == false) goto L5;
        YYImageView r0 = this.a.b.j;
        int r1 = R.drawable.icon_float_no_voice;
    L6:
        r0.setImageResource(r1);
        return;
    L5:
        r0 = this.a.b.j;
        r1 = R.drawable.icon_float_voice;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setClickListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.b = r2;
    }

    public final void setLiveStatus(int r4) {
        this.d = r4;
        if (r4 != 1) goto L5;
        YYFrameLayout r5 = this.a.b.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.panelView.containerScreenLive");
        com.yy.weight.extensions.k.Y(r5);
        this.a.b.s.setText(x0.k(R.string.tips_float_win_panel_close_screen_live));
        int r6 = R.drawable.icon_share_screen_on;
    L9:
        Drawable r7 = x0.e(r6);
        this.a.b.s.setCompoundDrawablesRelativeWithIntrinsicBounds(r7, null, null, null);
        return;
    L5:
        if (r4 == 2) goto L7;
        YYFrameLayout r8 = this.a.b.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.panelView.containerScreenLive");
        com.yy.weight.extensions.k.E(r8);
        return;
    L7:
        YYFrameLayout r9 = this.a.b.h;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.panelView.containerScreenLive");
        com.yy.weight.extensions.k.Y(r9);
        this.a.b.s.setText(x0.k(R.string.tips_float_win_panel_open_screen_live));
        r6 = R.drawable.icon_share_screen_off;
        goto L9
    }

    public final void setMicStatus(long r8) {
        this.c = r8;
        YYFrameLayout r0 = this.a.b.k;
        int r1 = 8;
        if (r8 != (-1)) goto L5;
        int r9 = 8;
    L6:
        r0.setVisibility(r9);
        YYView r10 = this.a.b.i;
        if (this.c == (-1)) goto L10;
        r1 = 0;
    L10:
        r10.setVisibility(r1);
        long r11 = this.c;
        if (r11 != (-1)) goto L14;
        return;
    L14:
        if (e0.e(r11) == false) goto L18;
        RecycleImageView r12 = this.a.b.l;
        int r13 = R.drawable.icon_float_mic_mute;
    L16:
        com.yy.base.imageloader.g.P(r12, r13);
        return;
    L18:
        if (e0.f(this.c) == false) goto L21;
        r12 = this.a.b.l;
        r13 = R.drawable.icon_float_mic_open;
        goto L16
    L21:
        if (e0.d(this.c) == false) goto L24;
        r12 = this.a.b.l;
        r13 = R.drawable.icon_float_mic_close;
        goto L16
    L24:
        return;
    L5:
        r9 = 0;
        goto L6
    }

    public final void setPublicScreen(boolean r3) {
        YYFrameLayout r0 = this.a.b.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.panelView.containerPublicscreen");
        com.yy.weight.extensions.k.Y(r0);
        if (r3 == false) goto L5;
        this.a.b.r.setText(x0.k(R.string.tips_float_win_panel_close_publicscreen));
        int r4 = R.drawable.icon_receive_publicscreen_msg_on;
    L6:
        Drawable r5 = x0.e(r4);
        this.a.b.r.setCompoundDrawablesRelativeWithIntrinsicBounds(r5, null, null, null);
        return;
    L5:
        this.a.b.r.setText(x0.k(R.string.tips_float_win_panel_open_publicscreen));
        r4 = R.drawable.icon_receive_publicscreen_msg_off;
        goto L6
    }
}
