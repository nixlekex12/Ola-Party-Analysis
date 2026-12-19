package com.yy.im.module.room.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.im.databinding.s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FadeInTextView extends YYLinearLayout {

    @NotNull
    public static final a k = null;

    @Nullable
    private SpannableStringBuilder a;

    @Nullable
    private ValueAnimator b;
    private int c;
    private float d;
    private float f;
    private int g;

    @NotNull
    private final s h;

    @Nullable
    private com.yy.im.module.room.g i;

    @NotNull
    private final ValueAnimator.AnimatorUpdateListener j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public FadeInTextView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attr");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        s r7 = s.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…TextViewBinding::inflate)");
        this.h = r7;
        TypedArray r8 = getResources().obtainAttributes(r5, new int[]{R.attr.fade_in_char_duration, R.attr.fade_in_total_duration});
        if (r8.hasValue(0) == false) goto L11;
        this.d = r8.getFloat(0, 500.0f);
    L11:
        if (r8.hasValue(1) == false) goto L13;
        this.f = r8.getFloat(1, 500.0f);
    L13:
        r7.c.setVisibility(8);
        this.j = new f(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = s.b(r9, this);
        goto L7
    }

    private static final void A(FadeInTextView r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "animator");
        Object r0 = r4.getAnimatedValue();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Int");
        int r1 = ((Integer) r0).intValue();
        int r2 = 0;
        if (r4.getAnimatedFraction() < 1.0f) goto L11;
        SpannableStringBuilder r5 = r3.a;
        if (r5 == null) goto L7;
        r2 = r5.length();
    L7:
        r3.c = r2;
        r3.h.b.setText(r3.a);
        r3.hideLoading();
        com.yy.im.module.room.g r6 = r3.i;
        if (r6 == null) goto L21;
        r6.c();
        return;
    L21:
        return;
    L11:
        if (r1 == r3.c) goto L23;
        r3.c = r1;
        if (r1 <= 0) goto L24;
        SpannableStringBuilder r7 = r3.a;
        if (r7 == null) goto L17;
        int r8 = r7.length();
    L18:
        if (r1 >= r8) goto L25;
        SpannableStringBuilder r9 = new SpannableStringBuilder(r3.a, 0, r3.c);
        r3.h.b.setText(EmojiManager.INSTANCE.getExpressionString(r9.toString()));
        r3.hideLoading();
        return;
    L25:
        return;
    L17:
        r8 = 0;
        goto L18
    L24:
        return;
    }

    private final void hideLoading() {
        this.h.b.setVisibility(0);
        this.h.c.setVisibility(8);
    }

    public static /* synthetic */ void r(FadeInTextView r0, ValueAnimator r1) {
        A(r0, r1);
    }

    private final void z() {
        SpannableStringBuilder r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        ValueAnimator r2 = this.b;
        if (r2 == null) goto L14;
        r2.removeAllUpdateListeners();
    L14:
        ValueAnimator r3 = this.b;
        if (r3 == null) goto L17;
        r3.end();
    L17:
        SpannableStringBuilder r4 = this.a;
        if (r4 == null) goto L20;
        int r5 = r4.length();
    L21:
        ValueAnimator r6 = com.yy.base.ani.h.ofInt(new int[]{0, r5 - 1});
        this.b = r6;
        if (r6 == null) goto L32;
        float r7 = this.f;
        if (r7 <= 0.0f) goto L27;
    L26:
        long r8 = (long) r7;
    L31:
        r6.setDuration(r8);
        goto L32
    L27:
        float r9 = this.d;
        if (r9 <= 0.0f) goto L30;
        r7 = r9 * r5;
        goto L26
    L30:
        r8 = 1000;
    L32:
        ValueAnimator r10 = this.b;
        if (r10 == null) goto L36;
        r10.setInterpolator(new LinearInterpolator());
    L36:
        ValueAnimator r11 = this.b;
        if (r11 == null) goto L39;
        r11.addUpdateListener(this.j);
    L39:
        ValueAnimator r12 = this.b;
        if (r12 == null) goto L43;
        r12.start();
        return;
    L43:
        return;
    L20:
        r5 = 0;
        goto L21
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        int r6 = r5 - r3;
        if (r6 == this.g) goto L15;
        ValueAnimator r7 = this.b;
        boolean r8 = true;
        if (r7 != null) goto L7;
    L9:
        r8 = false;
    L10:
        if (r8 == false) goto L16;
        this.g = r6;
        com.yy.im.module.room.g r9 = this.i;
        if (r9 == null) goto L17;
        r9.a(r6);
        return;
    L17:
        return;
    L16:
        return;
    L7:
        if (r7.isRunning() != true) goto L9;
    }

    public final void s(int r2, @Nullable Object r3) {
        this.h.b.setTag(r2, r3);
    }

    public final void setAnimListener(@NotNull com.yy.im.module.room.g r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.i = r2;
    }

    public final void setAutoLinkMask(int r2) {
        this.h.b.setAutoLinkMask(r2);
    }

    public final void setLongClickListener(@NotNull View.OnLongClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.h.b.setOnLongClickListener(r2);
    }

    public final void setMovementMethod(@Nullable MovementMethod r2) {
        this.h.b.setMovementMethod(r2);
    }

    public final void showLoading() {
        this.h.b.setVisibility(8);
        this.h.c.setVisibility(0);
    }

    public final void u(@Nullable CharSequence r3, boolean r4) {
        boolean r0 = true;
        if (r4 == false) goto L19;
        if (r3 != null) goto L6;
    L9:
        boolean r5 = true;
    L10:
        if (r5 == true) goto L19;
        if (Intrinsics.c(r3, this.a) == true) goto L15;
        this.c = 0;
        this.a = new SpannableStringBuilder(r3);
        z();
        return;
    L15:
        if (this.c != r3.length()) goto L40;
        hideLoading();
        this.h.b.setText(r3);
        com.yy.im.module.room.g r6 = this.i;
        if (r6 == null) goto L41;
        r6.b();
        return;
    L41:
        return;
    L40:
        return;
    L6:
        if (r3.length() == 0) goto L9;
        r5 = false;
    L19:
        ValueAnimator r7 = this.b;
        if (r7 != null) goto L22;
    L24:
        r0 = false;
    L25:
        if (r0 == true) goto L27;
    L29:
        hideLoading();
        this.h.b.setText(r3);
        com.yy.im.module.room.g r8 = this.i;
        if (r8 == null) goto L32;
        r8.b();
    L32:
        ValueAnimator r9 = this.b;
        if (r9 == null) goto L35;
        r9.removeAllUpdateListeners();
    L35:
        ValueAnimator r10 = this.b;
        if (r10 == null) goto L43;
        r10.end();
        return;
    L43:
        return;
    L27:
        if (Intrinsics.c(r3, this.a) == false) goto L29;
        return;
    L22:
        if (r7.isRunning() != true) goto L24;
        goto L24
    }
}
