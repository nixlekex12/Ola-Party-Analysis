package com.yy.weight;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public class YYPlaceHolderView extends View {

    @NotNull
    public static final a f = null;
    private boolean a;

    @Nullable
    private Function1<? super YYPlaceHolderView, ? extends View> b;

    @Nullable
    private View c;

    @Nullable
    private ViewGroup d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public YYPlaceHolderView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        if (isInEditMode() == true) goto L6;
        setWillNotDraw(true);
        return;
    }

    public YYPlaceHolderView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        if (isInEditMode() == true) goto L6;
        setWillNotDraw(true);
        return;
    }

    public YYPlaceHolderView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        if (isInEditMode() == true) goto L6;
        setWillNotDraw(true);
        return;
    }

    private final void b(Canvas r7) {
        String r0 = getContext().getResources().getResourceEntryName(getId());
        if (r0 != null) goto L5;
        r0 = "PlaceHolder";
    L5:
        TextPaint r1 = new TextPaint(1);
        r1.setColor(-16777216);
        r1.setTextSize(32.0f);
        r7.drawText(r0, (getMeasuredWidth() / 2.0f) - (r1.measureText(r0) / 2), getMeasuredHeight() / 2.0f, r1);
    }

    public static /* synthetic */ void e(YYPlaceHolderView r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        r0.d(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflate");
    }

    private final void g(View r5, View r6, ViewGroup r7) {
        if (Intrinsics.c(r5, r6) == false) goto L5;
        return;
    L5:
        this.d = r7;
        this.c = r6;
        r6.setId(getId());
        int r0 = r7.indexOfChild(r5);
        if (r5.getParent() == null) goto L17;
        if ((r5.getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r1 = r5.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r1).removeView(r5);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L17;
        throw e;
    L17:
        if (r6.getParent() != null) goto L19;
    L27:
        ViewGroup.LayoutParams r8 = getLayoutParams();
        if (r8 == null) goto L30;
        r7.addView(r6, r0, r8);
        return;
    L30:
        r7.addView(r6, r0);
        return;
    L19:
        if ((r6.getParent() instanceof ViewGroup) == false) goto L27;
        ViewParent r9 = r6.getParent();     // Catch: Exception -> L22
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L22
        ((ViewGroup) r9).removeView(r6);     // Catch: Exception -> L22
    L22:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L27;
        throw e;
    }

    @Deprecated
    public static /* synthetic */ void getViewCreator$annotations() {
    }

    public final void a() {
        View r0 = this.c;
        if (r0 != null) goto L5;
    L15:
        this.c = null;
        this.a = false;
        return;
    L5:
        if (r0.getParent() == null) goto L15;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    public final void c(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        this.a = true;
        View r0 = this.c;
        if (r0 == null) goto L6;
        ViewParent r1 = r0.getParent();
        if (r1 == null) goto L6;
    L10:
        if ((r1 instanceof ViewGroup) == false) goto L16;
        View r2 = this.c;
        View r3 = r2;
        if (r2 != null) goto L14;
        r3 = this;
    L14:
        g(r3, r4, (ViewGroup) r1);
        return;
    L16:
        if (com.yy.base.g.f == true) goto L21;
        if (SystemUtils.w() == true) goto L21;
        return;
    L21:
        throw new RuntimeException("没有 parent 无法把 " + r4 + " 添加到 view tree");
    L6:
        r1 = getParent();
        if (r1 != null) goto L10;
        r1 = this.d;
        goto L10
    }

    public final void d(boolean r3) {
        boolean r4 = this.a;
        if (r4 == false) goto L5;
        return;
    L5:
        Function1<? super YYPlaceHolderView, ? extends View> r0 = this.b;
        if (r0 != null) goto L9;
        if (r4 == true) goto L12;
        m.d("YYPlaceHolderView", "缺少 viewCreator", new Object[0]);
        return;
    L12:
        return;
    L9:
        if (r0 == null) goto L14;
        c(r0.invoke(this));
        return;
    }

    @Override // android.view.View
    protected void dispatchDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        if (isInEditMode() == false) goto L6;
        super.dispatchDraw(r2);
        return;
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        if (isInEditMode() == false) goto L6;
        super.draw(r2);
        return;
    }

    public final boolean f() {
        return this.a;
    }

    @Nullable
    public final View getContentView() {
        return this.c;
    }

    @Nullable
    public final Function1<YYPlaceHolderView, View> getViewCreator() {
        return this.b;
    }

    @Override // android.view.View
    public int getVisibility() {
        View r0 = this.c;
        if (r0 == null) goto L6;
        return r0.getVisibility();
    L6:
        return super.getVisibility();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        super.onDraw(r2);
        if (isInEditMode() == false) goto L6;
        b(r2);
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r4, int r5) {
        if (isInEditMode() == true) goto L5;
        setMeasuredDimension(0, 0);
        return;
    L5:
        if (View.MeasureSpec.getMode(r5) == 1073741824) goto L8;
        r5 = 0;
    L8:
        if (View.MeasureSpec.getMode(r4) == 1073741824) goto L10;
        r4 = 0;
    L10:
        super.onMeasure(r4, r5);
    }

    public final void setViewCreator(@Nullable Function1<? super YYPlaceHolderView, ? extends View> r1) {
        this.b = r1;
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
        View r0 = this.c;
        if (r0 == null) goto L7;
        if (r0 == null) goto L7;
        r0.setVisibility(r2);
    L7:
        super.setVisibility(r2);
    }

    @Override // android.view.View
    public void startAnimation(@Nullable Animation r2) {
        View r0 = this.c;
        if (r0 == null) goto L6;
        if (r0 == null) goto L8;
        r0.startAnimation(r2);
        return;
    L8:
        return;
    L6:
        super.startAnimation(r2);
    }
}
