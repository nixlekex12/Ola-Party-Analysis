package com.facebook;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.live.party.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@SuppressLint({"ResourceType"})
public abstract class k extends Button {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @Nullable
    private View.OnClickListener c;

    @Nullable
    private View.OnClickListener d;
    private boolean f;
    private int g;
    private int h;

    @Nullable
    private com.facebook.internal.c0 i;
    private final int j;

    protected k(@NotNull Context r2, @Nullable AttributeSet r3, int r4, int r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r6, "analyticsButtonCreatedEventName");
        Intrinsics.checkNotNullParameter(r7, "analyticsButtonTappedEventName");
        super(r2, r3, 0);
        if (r5 != 0) goto L5;
        r5 = getDefaultStyleResource();
    L5:
        if (r5 != 0) goto L7;
        r5 = R.style.com_facebook_button;
    L7:
        c(r2, r3, r4, r5);
        this.a = r6;
        this.b = r7;
        setClickable(true);
        setFocusable(true);
    }

    public static /* synthetic */ void a(k r0, View r1) {
        l(r0, r1);
    }

    private final void g(Context r4, AttributeSet r5, int r6, int r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L27;
        return;
    L27:
    L23:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (isInEditMode() == false) goto L8;
        return;
    L8:
        TypedArray r8 = r4.getTheme().obtainStyledAttributes(r5, new int[]{android.R.attr.background}, r6, r7);     // Catch: Throwable -> L23
        Intrinsics.checkNotNullExpressionValue(r8, "context.theme.obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes)");     // Catch: Throwable -> L23
    L20:
        th = move-exception;
        r8.recycle();     // Catch: Throwable -> L23
        throw th;     // Catch: Throwable -> L23
    L10:
        if (r8.hasValue(0) == false) goto L16;
        int r9 = r8.getResourceId(0, 0);     // Catch: Throwable -> L20
        if (r9 == 0) goto L14;
        setBackgroundResource(r9);     // Catch: Throwable -> L20
    L18:
        r8.recycle();     // Catch: Throwable -> L23
        return;
    L14:
        int r10 = r8.getColor(0, 0);     // Catch: Throwable -> L20
    L15:
        setBackgroundColor(r10);     // Catch: Throwable -> L20
        goto L18
    L16:
        r10 = ContextCompat.getColor(r4, R.color.com_facebook_blue);     // Catch: Throwable -> L20
        goto L15
    }

    @SuppressLint({"ResourceType"})
    private final void h(Context r8, AttributeSet r9, int r10, int r11) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
        TypedArray r12 = r8.getTheme().obtainStyledAttributes(r9, new int[]{android.R.attr.drawableLeft, android.R.attr.drawableTop, android.R.attr.drawableRight, android.R.attr.drawableBottom, android.R.attr.drawablePadding}, r10, r11);     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r12, "context.theme.obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes)");     // Catch: Throwable -> L13
        setCompoundDrawablesWithIntrinsicBounds(r12.getResourceId(0, 0), r12.getResourceId(1, 0), r12.getResourceId(2, 0), r12.getResourceId(3, 0));     // Catch: Throwable -> L10
        int r13 = r12.getDimensionPixelSize(4, 0);     // Catch: Throwable -> L10
        r12.recycle();     // Catch: Throwable -> L13
        setCompoundDrawablePadding(r13);     // Catch: Throwable -> L13
        return;
    L10:
        th = move-exception;
        r12.recycle();     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void i(Context r7, AttributeSet r8, int r9, int r10) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
        TypedArray r11 = r7.getTheme().obtainStyledAttributes(r8, new int[]{android.R.attr.paddingLeft, android.R.attr.paddingTop, android.R.attr.paddingRight, android.R.attr.paddingBottom}, r9, r10);     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r11, "context.theme.obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes)");     // Catch: Throwable -> L13
        setPadding(r11.getDimensionPixelSize(0, 0), r11.getDimensionPixelSize(1, 0), r11.getDimensionPixelSize(2, 0), r11.getDimensionPixelSize(3, 0));     // Catch: Throwable -> L10
        r11.recycle();     // Catch: Throwable -> L13
        return;
    L10:
        th = move-exception;
        r11.recycle();     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void j(Context r6, AttributeSet r7, int r8, int r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L27;
        return;
    L27:
        TypedArray r1 = r6.getTheme().obtainStyledAttributes(r7, new int[]{android.R.attr.textColor}, r8, r9);     // Catch: Throwable -> L24
        Intrinsics.checkNotNullExpressionValue(r1, "context.theme.obtainStyledAttributes(attrs, colorResources, defStyleAttr, defStyleRes)");     // Catch: Throwable -> L24
        setTextColor(r1.getColorStateList(0));     // Catch: Throwable -> L21
        r1.recycle();     // Catch: Throwable -> L24
        TypedArray r2 = r6.getTheme().obtainStyledAttributes(r7, new int[]{android.R.attr.gravity}, r8, r9);     // Catch: Throwable -> L24
        Intrinsics.checkNotNullExpressionValue(r2, "context.theme.obtainStyledAttributes(attrs, gravityResources, defStyleAttr, defStyleRes)");     // Catch: Throwable -> L24
        int r3 = r2.getInt(0, 17);     // Catch: Throwable -> L18
        r2.recycle();     // Catch: Throwable -> L24
        setGravity(r3);     // Catch: Throwable -> L24
        TypedArray r10 = r6.getTheme().obtainStyledAttributes(r7, new int[]{android.R.attr.textSize, android.R.attr.textStyle, android.R.attr.text}, r8, r9);     // Catch: Throwable -> L24
        Intrinsics.checkNotNullExpressionValue(r10, "context.theme.obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes)");     // Catch: Throwable -> L24
        setTextSize(0, r10.getDimensionPixelSize(0, 0));     // Catch: Throwable -> L15
        setTypeface(Typeface.create(getTypeface(), 1));     // Catch: Throwable -> L15
        String r11 = r10.getString(2);     // Catch: Throwable -> L15
        r10.recycle();     // Catch: Throwable -> L24
        setText(r11);     // Catch: Throwable -> L24
        return;
    L15:
        th = move-exception;
        r10.recycle();     // Catch: Throwable -> L24
        throw th;     // Catch: Throwable -> L24
    L18:
        th = move-exception;
        r2.recycle();     // Catch: Throwable -> L24
        throw th;     // Catch: Throwable -> L24
    L21:
        th = move-exception;
        r1.recycle();     // Catch: Throwable -> L24
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void k() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        super.setOnClickListener(new j(this));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void l(k r1, View r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L16;
        return;
    L16:
        Intrinsics.checkNotNullParameter(r1, "this$0");     // Catch: Throwable -> L13
        r1.e(r1.getContext());     // Catch: Throwable -> L13
        View.OnClickListener r0 = r1.d;     // Catch: Throwable -> L13
        if (r0 == null) goto L8;
        r0.onClick(r2);     // Catch: Throwable -> L13
        return;
    L8:
        View.OnClickListener r3 = r1.c;     // Catch: Throwable -> L13
        if (r3 == null) goto L18;
        r3.onClick(r2);     // Catch: Throwable -> L13
        return;
    L18:
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    protected void b(@Nullable View r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return;
    L13:
        View.OnClickListener r0 = this.c;     // Catch: Throwable -> L10
        if (r0 == null) goto L15;
        r0.onClick(r2);     // Catch: Throwable -> L10
        return;
    L15:
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    protected void c(@NotNull Context r2, @Nullable AttributeSet r3, int r4, int r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "context");     // Catch: Throwable -> L7
        g(r2, r3, r4, r5);     // Catch: Throwable -> L7
        h(r2, r3, r4, r5);     // Catch: Throwable -> L7
        i(r2, r3, r4, r5);     // Catch: Throwable -> L7
        j(r2, r3, r4, r5);     // Catch: Throwable -> L7
        k();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    protected void d(@Nullable Context r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        com.facebook.appevents.c0.b.a(r3, null).f(this.a);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    protected void e(@Nullable Context r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        com.facebook.appevents.c0.b.a(r3, null).f(this.b);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    protected int f(@Nullable String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L11;
        return 0;
    L11:
        return (int) Math.ceil(getPaint().measureText(r5));
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    }

    @NotNull
    protected Activity getActivity() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L20;
        return null;
    L20:
        Context r0 = getContext();     // Catch: Throwable -> L17
    L7:
        if ((r0 instanceof Activity) == true) goto L12;
        if ((r0 instanceof ContextWrapper) == false) goto L12;
        r0 = ((ContextWrapper) r0).getBaseContext();     // Catch: Throwable -> L17
    L12:
        if ((r0 instanceof Activity) == false) goto L16;
        return (Activity) r0;
    L16:
        throw new FacebookException("Unable to get Activity.");     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @NotNull
    protected final String getAnalyticsButtonCreatedEventName() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return this.a;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @NotNull
    protected final String getAnalyticsButtonTappedEventName() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return this.b;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @Nullable
    public final androidx.activity.result.c getAndroidxActivityResultRegistryOwner() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return null;
    L13:
        ComponentCallbacks2 r0 = getActivity();     // Catch: Throwable -> L10
        if ((r0 instanceof androidx.activity.result.c) == false) goto L15;
        return (androidx.activity.result.c) r0;
    L15:
        return null;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return 0;
    L13:
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    L6:
        if (this.f == false) goto L9;
        return this.g;
    L9:
        return super.getCompoundPaddingLeft();
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return 0;
    L13:
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    L6:
        if (this.f == false) goto L9;
        return this.h;
    L9:
        return super.getCompoundPaddingRight();
    }

    protected abstract int getDefaultRequestCode();

    protected int getDefaultStyleResource() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return 0;
    L10:
        return this.j;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    }

    @Nullable
    public final Fragment getFragment() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return null;
    L13:
        com.facebook.internal.c0 r0 = this.i;     // Catch: Throwable -> L10
        if (r0 == null) goto L15;
        return r0.c();
    L15:
        return null;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @Nullable
    public final android.app.Fragment getNativeFragment() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return null;
    L13:
        com.facebook.internal.c0 r0 = this.i;     // Catch: Throwable -> L10
        if (r0 == null) goto L15;
        return r0.b();
    L15:
        return null;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    public int getRequestCode() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return 0;
    L10:
        return getDefaultRequestCode();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L12;
        return;
    L12:
        super.onAttachedToWindow();     // Catch: Throwable -> L9
        if (isInEditMode() == true) goto L14;
        d(getContext());     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(@NotNull Canvas r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        Intrinsics.checkNotNullParameter(r7, "canvas");     // Catch: Throwable -> L13
        if ((getGravity() & 1) == 0) goto L8;
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        int r1 = getCompoundPaddingLeft();     // Catch: Throwable -> L13
        int r3 = getCompoundPaddingRight();     // Catch: Throwable -> L13
        int r4 = getCompoundDrawablePadding() + r1;     // Catch: Throwable -> L13
        int r5 = Math.min((((getWidth() - r4) - r3) - f(getText().toString())) / 2, (r1 - getPaddingLeft()) / 2);     // Catch: Throwable -> L13
        this.g = r1 - r5;     // Catch: Throwable -> L13
        this.h = r3 + r5;     // Catch: Throwable -> L13
        this.f = true;     // Catch: Throwable -> L13
    L11:
        super.onDraw(r7);     // Catch: Throwable -> L13
        this.f = false;     // Catch: Throwable -> L13
        return;
    L8:
        r0 = false;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void setFragment(@NotNull android.app.Fragment r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "fragment");     // Catch: Throwable -> L7
        this.i = new com.facebook.internal.c0(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void setFragment(@NotNull Fragment r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "fragment");     // Catch: Throwable -> L7
        this.i = new com.facebook.internal.c0(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    protected void setInternalOnClickListener(@Nullable View.OnClickListener r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        this.d = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        this.c = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
