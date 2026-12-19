package com.yy.base.memoryrecycle.views;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class HGTitleBar extends FrameLayout {

    @NotNull
    private final com.yy.memoryRecycleViews.databinding.a a;

    @Nullable
    private CharSequence b;

    @Nullable
    private Drawable c;

    @Nullable
    private Drawable d;
    private int f;

    @NotNull
    private Function0<Unit> g;

    @NotNull
    private Function0<Unit> h;

    @JvmOverloads
    public HGTitleBar(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        com.yy.memoryRecycleViews.databinding.a r0 = com.yy.memoryRecycleViews.databinding.a.b(LayoutInflater.from(r4), this);
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(LayoutInflater.from(context), this)");
        this.a = r0;
        this.f = 17;
        this.g = new HGTitleBar$onBackClick$1(this);
        this.h = HGTitleBar$onRightClick$1.INSTANCE;
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.centerTitle, R.attr.navIcon, R.attr.rightIcon, R.attr.titleGravity});
        Intrinsics.checkNotNullExpressionValue(r6, "context.obtainStyledAttr…, R.styleable.HGTitleBar)");
        setTitle(r6.getText(0));
        Drawable r7 = r6.getDrawable(1);
        if (r7 == null) goto L5;
        setNavIcon(r7);
    L5:
        Drawable r8 = r6.getDrawable(2);
        if (r8 == null) goto L8;
        setRightIcon(r8);
    L8:
        setTitleGravity(r6.getInt(3, 17));
        r6.recycle();
        r0.d.setText(this.b);
        r0.getRoot().setBackgroundColor(-1);
        setLayoutParams(new ViewGroup.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.hg_title_bar_height)));
        r0.b.setOnClickListener(new a(this));
    }

    public static /* synthetic */ void a(HGTitleBar r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(HGTitleBar r0, View r1) {
        c(r0, r1);
    }

    private static final void c(HGTitleBar r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g.invoke();
    }

    private static final void d(HGTitleBar r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h.invoke();
    }

    public static final /* synthetic */ void e(HGTitleBar r0) {
        r0.f();
    }

    private final void f() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 == null) goto L9;
        r1.dispatchKeyEvent(new KeyEvent(0, 4));
        r1.dispatchKeyEvent(new KeyEvent(1, 4));
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final Drawable getNavIcon() {
        return this.c;
    }

    @NotNull
    public final Function0<Unit> getOnBackClick() {
        return this.g;
    }

    @NotNull
    public final Function0<Unit> getOnRightClick() {
        return this.h;
    }

    @Nullable
    public final Drawable getRightIcon() {
        return this.d;
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.b;
    }

    public final int getTitleGravity() {
        return this.f;
    }

    public final void setNavIcon(@Nullable Drawable r2) {
        this.c = r2;
        this.a.b.setImageDrawable(r2);
    }

    public final void setOnBackClick(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void setOnRightClick(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void setRightIcon(@Nullable Drawable r3) {
        this.d = r3;
        YYImageView r0 = this.a.c;
        if (r3 != null) goto L5;
        int r1 = 8;
    L6:
        r0.setVisibility(r1);
        this.a.c.setImageDrawable(r3);
        this.a.b.setOnClickListener(new b(this));
        return;
    L5:
        r1 = 0;
        goto L6
    }

    public final void setTitle(@Nullable CharSequence r2) {
        this.b = r2;
        this.a.d.setText(r2);
    }

    public final void setTitleGravity(int r2) {
        this.f = r2;
        this.a.d.setGravity(r2);
    }
}
