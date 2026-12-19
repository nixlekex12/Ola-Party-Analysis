package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SelfDoubleView extends YYFrameLayout {

    @NotNull
    private final String a;

    @Nullable
    private View b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;
    private int g;

    @Nullable
    private Runnable h;

    @Nullable
    private com.yy.hiyo.coins.gamecoins.interfaces.c i;
    private boolean j;
    private boolean k;

    public SelfDoubleView(@Nullable Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        this.a = "SelfDoubleView";
        LayoutInflater.from(r2).inflate(getLayoutId(), this);
        this.b = findViewById(R.id.ll_double);
        this.d = (YYTextView) findViewById(R.id.tv_double);
        this.c = (YYTextView) findViewById(R.id.tv_no_double);
        this.f = (YYTextView) findViewById(R.id.tv_countdown);
        YYTextView r4 = this.d;
        FontUtils.FontType r5 = FontUtils.FontType.WenYueXinQingNianTi;
        FontUtils.d(r4, FontUtils.b(r5));
        FontUtils.d(this.c, FontUtils.b(r5));
        FontUtils.d(this.f, FontUtils.b(r5));
        View r6 = this.b;
        if (r6 == null) goto L6;
        r6.setStateListAnimator(x0.j(R.animator.result_btn_selector));
    L6:
        YYTextView r7 = this.c;
        if (r7 == null) goto L10;
        r7.setStateListAnimator(x0.j(R.animator.result_btn_selector));
    L10:
        this.h = new t(this);
        View r8 = this.b;
        if (r8 == null) goto L13;
        r8.setOnClickListener(new u(this));
    L13:
        YYTextView r9 = this.c;
        if (r9 == null) goto L16;
        r9.setOnClickListener(new v(this));
    L16:
        qc(false, 0);
    }

    public static /* synthetic */ void gc(SelfDoubleView r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void hc(SelfDoubleView r0) {
        lc(r0);
    }

    public static /* synthetic */ void jc(SelfDoubleView r0, View r1) {
        pc(r0, r1);
    }

    private static final void lc(SelfDoubleView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.g < 0) goto L9;
        com.yy.base.logger.m.l(r4.a, "counting down", new Object[0]);
        YYTextView r0 = r4.f;
        if (r0 == null) goto L8;
        r0.setText(String.valueOf(r4.g));
    L8:
        r4.g--;
        com.yy.base.taskexecutor.u.Y(r4.h);
        com.yy.base.taskexecutor.u.X(r4.h, 1000);
        return;
    L9:
        com.yy.base.logger.m.l(r4.a, "counting down time out, no double", new Object[0]);
        com.yy.hiyo.coins.gamecoins.interfaces.c r5 = r4.i;
        if (r5 == null) goto L14;
        r5.c(false);
        return;
    }

    private static final void mc(SelfDoubleView r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.j == false) goto L10;
        com.yy.base.logger.m.l(r4.a, "on user click double", new Object[0]);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030225").p("function_id", "dou_but_click"));
        com.yy.hiyo.coins.gamecoins.interfaces.c r6 = r4.i;
        if (r6 == null) goto L7;
        r6.c(true);
    L7:
        r4.qc(false, 0);
        if (r4.k == false) goto L12;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030225").p("function_id", "dou_new_guide_click"));
        return;
    L12:
        return;
    L10:
        com.yy.base.logger.m.l(r4.a, "not invoke double!!!", new Object[0]);
    }

    private static final void pc(SelfDoubleView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.j == false) goto L8;
        com.yy.base.logger.m.l(r3.a, "on user click no double", new Object[0]);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030225").p("function_id", "no_dou_but_click"));
        com.yy.hiyo.coins.gamecoins.interfaces.c r5 = r3.i;
        if (r5 == null) goto L7;
        r5.c(false);
    L7:
        r3.qc(false, 0);
        return;
    L8:
        com.yy.base.logger.m.l(r3.a, "not invoke no double!!!", new Object[0]);
    }

    @Nullable
    public final com.yy.hiyo.coins.gamecoins.interfaces.c getCallback() {
        return this.i;
    }

    public final boolean getCanClick() {
        return this.j;
    }

    public final int getCountDownCurrent() {
        return this.g;
    }

    @Nullable
    public final Runnable getCountDownTask() {
        return this.h;
    }

    @Nullable
    public final View getDouble() {
        return this.b;
    }

    public final int getDoubleCountDownTime() {
        if (d1.g("key_gamecoins_double_show_guide", true) == false) goto L6;
        return 5;
    L6:
        return 3;
    }

    public final boolean getGuideDouble() {
        return this.k;
    }

    public abstract int getLayoutId();

    @Nullable
    public final YYTextView getNoDouble() {
        return this.c;
    }

    @NotNull
    public final String getTAG() {
        return this.a;
    }

    @Nullable
    public final YYTextView getTvCountDown() {
        return this.f;
    }

    @Nullable
    public final YYTextView getTvDouble() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void qc(boolean r4, int r5) {
        float r0 = 0.25f;
        if (r5 != 0) goto L5;
    L26:
        setAlpha(0.25f);
        YYTextView r6 = this.c;
        if (r6 == null) goto L30;
        r6.setVisibility(4);
    L30:
        View r7 = this.b;
        if (r7 == null) goto L34;
        r7.setVisibility(4);
    L34:
        this.j = false;
        this.g = 0;
        YYTextView r8 = this.f;
        if (r8 == null) goto L38;
        r8.setVisibility(4);
    L38:
        com.yy.base.taskexecutor.u.Y(this.h);
        return;
    L5:
        if (r5 != 1) goto L7;
        if (r4 == false) goto L13;
        r0 = 1.0f;
    L13:
        setAlpha(r0);
        this.j = r4;
        YYTextView r9 = this.c;
        if (r9 == null) goto L17;
        r9.setVisibility(0);
    L17:
        View r10 = this.b;
        if (r10 == null) goto L21;
        r10.setVisibility(0);
    L21:
        this.g = getDoubleCountDownTime();
        YYTextView r11 = this.f;
        if (r11 == null) goto L25;
        r11.setVisibility(0);
    L25:
        com.yy.base.taskexecutor.u.W(this.h);
        return;
    L7:
        if (r5 == 2) goto L26;
        if (r5 == 3) goto L26;
    }

    public final void setCallback(@Nullable com.yy.hiyo.coins.gamecoins.interfaces.c r1) {
        this.i = r1;
    }

    public final void setCanClick(boolean r1) {
        this.j = r1;
    }

    public final void setCountDownCurrent(int r1) {
        this.g = r1;
    }

    public final void setCountDownTask(@Nullable Runnable r1) {
        this.h = r1;
    }

    public final void setDouble(@Nullable View r1) {
        this.b = r1;
    }

    public final void setGameCoinDoubleCallback(@NotNull com.yy.hiyo.coins.gamecoins.interfaces.c r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.i = r2;
    }

    public final void setGuideDouble(boolean r1) {
        this.k = r1;
    }

    public final void setNoDouble(@Nullable YYTextView r1) {
        this.c = r1;
    }

    public final void setNoDoubleVisibility(int r2) {
        YYTextView r0 = this.c;
        if (r0 == null) goto L7;
        r0.setVisibility(r2);
        return;
    }

    public final void setTvCountDown(@Nullable YYTextView r1) {
        this.f = r1;
    }

    public final void setTvDouble(@Nullable YYTextView r1) {
        this.d = r1;
    }
}
