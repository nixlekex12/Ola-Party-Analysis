package com.yy.hiyo.tools.revenue.calculator.ui;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.TouchDelegate;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.l0;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.tools.revenue.calculator.CalculatorStyleManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends YYConstraintLayout implements com.yy.hiyo.channel.cbase.tools.c {
    private final int d;

    @Nullable
    private String f;

    @Nullable
    private com.yy.hiyo.channel.base.callback.b g;

    @Nullable
    private LinearLayout h;

    @Nullable
    private TextView i;

    @Nullable
    private RecycleImageView j;

    @Nullable
    private CalculatorAnimationView k;
    private final int l;
    private final int m;
    private int n;

    @Nullable
    private SeatItem o;
    private boolean p;

    public static final class a implements Animation.AnimationListener {
        final /* synthetic */ c a;
        final /* synthetic */ Ref$ObjectRef<String> b;

        a(c r1, Ref$ObjectRef<String> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            if (c.t3(this.a) == null) goto L9;
            TextView r3 = c.t3(this.a);
            if (r3 == null) goto L10;
            r3.setText(this.b.element);
            return;
        L10:
            return;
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

    public c(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.d = r3;
        this.f = "";
        this.m = 1;
        this.n = 1;
        if (r3 != 22) goto L5;
        int r4 = R.layout.layout_festival_calculator_view;
    L6:
        View.inflate(r2, r4, this);
        this.h = (LinearLayout) findViewById(R.id.ll_seat_count);
        this.j = (RecycleImageView) findViewById(R.id.tagImg);
        this.i = (TextView) findViewById(R.id.seat_number_view);
        this.k = (CalculatorAnimationView) findViewById(R.id.calculator_animation_view);
        LinearLayout r5 = this.h;
        Intrinsics.e(r5);
        u3(r5);
        return;
    L5:
        r4 = R.layout.layout_calculator_view;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v47, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.String] */
    private final void B3(SeatItem r15) {
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        long r1 = 0;
        if (r15 == null) goto L7;
        com.yy.hiyo.channel.base.bean.g r3 = r15.mCalculatorData;
        if (r3 == null) goto L7;
        long r4 = r3.a();
    L8:
        boolean r5 = true;
        ?? r6 = p1.t(r4, 1);
        r0.element = r6;
        if (TextUtils.isEmpty((CharSequence) r6) == false) goto L15;
        if (r15 == null) goto L14;
        com.yy.hiyo.channel.base.bean.g r7 = r15.mCalculatorData;
        if (r7 == null) goto L14;
        r1 = r7.a();
    L14:
        r0.element = String.valueOf(r1);
    L15:
        int r2 = this.n;
        if (r2 != this.m) goto L58;
        LinearLayout r8 = this.h;
        if (r8 == null) goto L50;
        if (r8 == null) goto L26;
        Intrinsics.e(r15);
        if (r15.mCalculatorData.b() != 1) goto L24;
        int r9 = 8;
    L25:
        r8.setVisibility(r9);
        goto L26
    L24:
        r9 = 0;
    L26:
        long r10 = r15.mCalculatorData.b();
        if (r10 != 4) goto L32;
        RecycleImageView r11 = this.j;
        if (r11 == null) goto L38;
        int r12 = R.drawable.icon_calculator_send_num;
    L31:
        r11.setBackgroundResource(r12);
    L38:
        com.yy.hiyo.channel.base.bean.g r13 = r15.mCalculatorData;
        if (r13 == null) goto L41;
        Boolean r14 = Boolean.valueOf(r13.i());
    L43:
        if (com.yy.appbase.extension.a.a(r14) == false) goto L47;
        LinearLayout r16 = this.h;
        if (r16 == null) goto L50;
        r16.setBackgroundResource(R.drawable.icon_calcu_bg);
        goto L50
    L47:
        LinearLayout r17 = this.h;
        if (r17 == null) goto L50;
        r17.setBackgroundResource(R.drawable.shape_seat_count_bg);
        goto L50
    L41:
        r14 = null;
        goto L43
    L32:
        r11 = this.j;
        if (r10 != 8) goto L36;
        if (r11 == null) goto L38;
        r12 = R.drawable.icon_calculator_float_game;
        goto L31
    L36:
        if (r11 == null) goto L38;
        r12 = R.drawable.rule_seat_count;
    L50:
        CalculatorAnimationView r18 = this.k;
        if (r18 == null) goto L54;
        r18.setVisibility(8);
    L54:
        CalculatorAnimationView r19 = this.k;
        if (r19 == null) goto L108;
        r19.Tc();
    L108:
        TextView r20 = this.i;
        if (r20 == null) goto L111;
        r20.clearAnimation();
    L111:
        LinearLayout r21 = this.h;
        if (r21 == null) goto L114;
        r21.clearAnimation();
    L114:
        FontUtils.d(this.i, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        if (r15 == null) goto L121;
        com.yy.hiyo.channel.base.bean.g r22 = r15.mCalculatorData;
        if (r22 == null) goto L121;
        if (r22.b() != 2) goto L121;
    L122:
        if (r5 == true) goto L124;
    L131:
        TextView r110 = this.i;
        if (r110 == null) goto L137;
        r110.setText((CharSequence) r0.element);
        return;
    L137:
        return;
    L124:
        if (r15.mCalculatorData.g() == false) goto L131;
        if (com.yy.base.g.t == false) goto L131;
        CalculatorAnimationView r23 = this.k;
        if (r23 == null) goto L130;
        r23.Jc(this.h, null, r15.mCalculatorData.a());
    L130:
        C3(this.i, new a(this, r0));
        return;
    L121:
        r5 = false;
        goto L122
    L58:
        if (r2 != this.l) goto L108;
        CalculatorAnimationView r24 = this.k;
        if (r24 == null) goto L71;
        if (r24 == null) goto L68;
        Intrinsics.e(r15);
        if (r15.mCalculatorData.b() != 1) goto L66;
        int r25 = 8;
    L67:
        r24.setVisibility(r25);
        goto L68
    L66:
        r25 = 0;
    L68:
        LinearLayout r26 = this.h;
        if (r26 == null) goto L71;
        r26.setBackgroundResource(R.drawable.shape_seat_count_bg);
    L71:
        LinearLayout r27 = this.h;
        if (r27 == null) goto L75;
        r27.setVisibility(8);
    L75:
        TextView r28 = this.i;
        if (r28 == null) goto L83;
        CalculatorAnimationView r29 = this.k;
        if (r29 == null) goto L83;
        if (r28 == null) goto L81;
        CharSequence r30 = r28.getText();
    L82:
        r29.setNumber(r30);
        goto L83
    L81:
        r30 = null;
    L83:
        CalculatorAnimationView r31 = this.k;
        if (r31 == null) goto L90;
        String r32 = (String) r0.element;
        if (r15 == null) goto L88;
        com.yy.hiyo.channel.base.bean.g r33 = r15.mCalculatorData;
    L89:
        r31.Fc(r32, r33);
        goto L90
    L88:
        r33 = null;
    L90:
        if (r15 == null) goto L96;
        com.yy.hiyo.channel.base.bean.g r34 = r15.mCalculatorData;
        if (r34 == null) goto L96;
        if (r34.b() != 2) goto L96;
        boolean r35 = true;
    L97:
        if (r35 == true) goto L99;
    L105:
        CalculatorAnimationView r36 = this.k;
        if (r36 == null) goto L108;
        r36.Sc((CharSequence) r0.element);
        goto L108
    L99:
        if (r15.mCalculatorData.g() == false) goto L105;
        if (com.yy.base.g.t == false) goto L105;
        CalculatorAnimationView r37 = this.k;
        if (r37 == null) goto L108;
        r37.Kc(r15.mCalculatorData.a(), (CharSequence) r0.element);
    L96:
        r35 = false;
    L7:
        r4 = 0;
        goto L8
    }

    private final void C3(View r4, Animation.AnimationListener r5) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getVisibility() != 8) goto L7;
        return;
    L7:
        TranslateAnimation r0 = new TranslateAnimation(0.0f, 0.0f, 0.0f, -w0.d(14.0f));
        r0.setDuration(180);
        r4.setAnimation(r0);
        r0.setAnimationListener(r5);
        r4.startAnimation(r0);
    }

    public static /* synthetic */ void r3(c r0, SeatItem r1, View r2) {
        z3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(View r0) {
        v3(r0);
    }

    public static final /* synthetic */ TextView t3(c r0) {
        return r0.i;
    }

    private final void u3(final View r3) {
        Object r0 = r3.getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.View");
        ((View) r0).post(new com.yy.hiyo.tools.revenue.calculator.ui.a(r3));
    }

    private static final void v3(View r4) {
        Intrinsics.checkNotNullParameter(r4, "$view");
        Rect r0 = new Rect();
        r4.setEnabled(true);
        r4.getHitRect(r0);
        r0.top = r4.getTop() + w0.d(150.0f);
        r0.bottom = r4.getBottom() + w0.d(150.0f);
        r0.left = r4.getLeft() + w0.d(150.0f);
        r0.right = r4.getRight() + w0.d(150.0f);
        TouchDelegate r1 = new TouchDelegate(r0, r4);
        if (View.class.isInstance(r4.getParent()) == false) goto L6;
        Object r5 = r4.getParent();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.View");
        ((View) r5).setTouchDelegate(r1);
        return;
    }

    private final void w3(SeatItem r6) {
        this.o = r6;
        if (r6.mCalculatorData.b() != 8) goto L5;
    L12:
        int r0 = this.m;
    L13:
        this.n = r0;
        y3(r6);
        B3(r6);
        return;
    L5:
        if (r6.mCalculatorData.b() == 4) goto L12;
        if (r6.mCalculatorData.h() == false) goto L12;
        if (this.p == true) goto L12;
        r0 = this.l;
        goto L13
    }

    private final void y3(final SeatItem r4) {
        LinearLayout r0 = this.h;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new b(this, r4));
    L5:
        CalculatorAnimationView r1 = this.k;
        if (r1 == null) goto L9;
        r1.Ec(this.f, r4, this.g);
        return;
    }

    private static final void z3(c r4, SeatItem r5, View r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$data");
        SeatTrack.INSTANCE.calculatorCharmClick(r4.f, String.valueOf(r5.uid), String.valueOf(r5.mCalculatorData.a()));
        com.yy.hiyo.channel.base.callback.b r7 = r4.g;
        if (r7 == null) goto L6;
        r7.T9(r5.uid, r5.userInfo.nick, r5.mCalculatorData);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    @Nullable
    public String A(int r2) {
        return CalculatorStyleManager.INSTANCE.getHatUrl(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void C0() {
        CalculatorAnimationView r0 = this.k;
        if (r0 == null) goto L6;
        r0.Ac();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void c(@NotNull l0 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if ((r2 instanceof SeatItem) == false) goto L6;
        w3((SeatItem) r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void destroy() {
        TextView r0 = this.i;
        if (r0 == null) goto L5;
        r0.clearAnimation();
    L5:
        LinearLayout r1 = this.h;
        if (r1 == null) goto L8;
        r1.clearAnimation();
    L8:
        CalculatorAnimationView r2 = this.k;
        if (r2 == null) goto L11;
        r2.Tc();
    L11:
        CalculatorAnimationView r3 = this.k;
        if (r3 == null) goto L14;
        r3.clearAnimation();
    L14:
        this.k = null;
    }

    public final int getPluginMode() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void setHatOpen(boolean r1) {
        this.p = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void setOnSeatItemListener(@Nullable com.yy.hiyo.channel.base.callback.b r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.c
    public void setRoomId(@Nullable String r1) {
        this.f = r1;
    }
}
