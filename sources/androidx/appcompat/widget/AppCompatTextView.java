package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.widget.TextViewCompat;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView implements androidx.core.widget.k0, androidx.core.widget.b {
    private final d mBackgroundTintHelper;

    @NonNull
    private i mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;

    @Nullable
    private Future<androidx.core.text.o> mPrecomputedTextFuture;
    private final l0 mTextClassifierHelper;
    private final t0 mTextHelper;

    public AppCompatTextView(@NonNull Context r2) {
        this(r2, null);
    }

    public AppCompatTextView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.textViewStyle);
    }

    public AppCompatTextView(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(e2.b(r1), r2, r3);
        this.mIsSetTypefaceProcessing = false;
        c2.a(this, getContext());
        d r4 = new d(this);
        this.mBackgroundTintHelper = r4;
        r4.e(r2, r3);
        t0 r5 = new t0(this);
        this.mTextHelper = r5;
        r5.m(r2, r3);
        r5.b();
        this.mTextClassifierHelper = new l0(this);
        getEmojiTextViewHelper().c(r2, r3);
    }

    private void consumeTextFutureAndSetBlocking() {
        Future<androidx.core.text.o> r0 = this.mPrecomputedTextFuture;
        if (r0 != null) goto L8;
        return;
    L8:
        this.mPrecomputedTextFuture = null;     // Catch: Throwable -> L7
        TextViewCompat.p(this, r0.get());     // Catch: Throwable -> L7
        return;
    }

    @NonNull
    private i getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper != null) goto L6;
        this.mEmojiTextViewHelper = new i(this);
    L6:
        return this.mEmojiTextViewHelper;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        d r0 = this.mBackgroundTintHelper;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        t0 r1 = this.mTextHelper;
        if (r1 == null) goto L9;
        r1.b();
        return;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMaxTextSize() {
        if (androidx.core.widget.b.W7 == true) goto L5;
        t0 r0 = this.mTextHelper;
        if (r0 != null) goto L9;
        return -1;
    L9:
        return r0.e();
    L5:
        return super.getAutoSizeMaxTextSize();
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMinTextSize() {
        if (androidx.core.widget.b.W7 == true) goto L5;
        t0 r0 = this.mTextHelper;
        if (r0 != null) goto L9;
        return -1;
    L9:
        return r0.f();
    L5:
        return super.getAutoSizeMinTextSize();
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeStepGranularity() {
        if (androidx.core.widget.b.W7 == true) goto L5;
        t0 r0 = this.mTextHelper;
        if (r0 != null) goto L9;
        return -1;
    L9:
        return r0.g();
    L5:
        return super.getAutoSizeStepGranularity();
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int[] getAutoSizeTextAvailableSizes() {
        if (androidx.core.widget.b.W7 == true) goto L5;
        t0 r0 = this.mTextHelper;
        if (r0 == null) goto L11;
        return r0.h();
    L11:
        return new int[0];
    L5:
        return super.getAutoSizeTextAvailableSizes();
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    @RestrictTo
    public int getAutoSizeTextType() {
        if (androidx.core.widget.b.W7 == true) goto L5;
        t0 r0 = this.mTextHelper;
        if (r0 != null) goto L11;
        return 0;
    L11:
        return r0.i();
    L5:
        if (super.getAutoSizeTextType() != 1) goto L13;
        return 1;
    L13:
        return 0;
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.s(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return TextViewCompat.b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return TextViewCompat.c(this);
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        d r0 = this.mBackgroundTintHelper;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.c();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d r0 = this.mBackgroundTintHelper;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        consumeTextFutureAndSetBlocking();
        return super.getText();
    }

    @Override // android.widget.TextView
    @NonNull
    @RequiresApi
    public TextClassifier getTextClassifier() {
        if (Build.VERSION.SDK_INT >= 28) goto L10;
        l0 r0 = this.mTextClassifierHelper;
        if (r0 == null) goto L10;
        return r0.a();
    L10:
        return super.getTextClassifier();
    }

    @NonNull
    public androidx.core.text.o.a getTextMetricsParamsCompat() {
        return TextViewCompat.g(this);
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().b();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo r3) {
        InputConnection r0 = super.onCreateInputConnection(r3);
        this.mTextHelper.r(this, r0, r3);
        return j.a(r0, r3, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean r7, int r8, int r9, int r10, int r11) {
        super.onLayout(r7, r8, r9, r10, r11);
        t0 r0 = this.mTextHelper;
        if (r0 == null) goto L6;
        r0.o(r7, r8, r9, r10, r11);
        return;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int r1, int r2) {
        consumeTextFutureAndSetBlocking();
        super.onMeasure(r1, r2);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        super.onTextChanged(r1, r2, r3, r4);
        t0 r5 = this.mTextHelper;
        if (r5 != null) goto L5;
        return;
    L5:
        if (androidx.core.widget.b.W7 == false) goto L7;
        return;
    L7:
        if (r5.l() == false) goto L12;
        this.mTextHelper.c();
        return;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r2) {
        super.setAllCaps(r2);
        getEmojiTextViewHelper().d(r2);
    }

    @Override // android.widget.TextView, androidx.core.widget.b
    @RestrictTo
    public void setAutoSizeTextTypeUniformWithConfiguration(int r2, int r3, int r4, int r5) throws IllegalArgumentException {
        if (androidx.core.widget.b.W7 == false) goto L5;
        super.setAutoSizeTextTypeUniformWithConfiguration(r2, r3, r4, r5);
        return;
    L5:
        t0 r0 = this.mTextHelper;
        if (r0 == null) goto L10;
        r0.t(r2, r3, r4, r5);
        return;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] r2, int r3) throws IllegalArgumentException {
        if (androidx.core.widget.b.W7 == false) goto L5;
        super.setAutoSizeTextTypeUniformWithPresetSizes(r2, r3);
        return;
    L5:
        t0 r0 = this.mTextHelper;
        if (r0 == null) goto L10;
        r0.u(r2, r3);
        return;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public void setAutoSizeTextTypeWithDefaults(int r2) {
        if (androidx.core.widget.b.W7 == false) goto L5;
        super.setAutoSizeTextTypeWithDefaults(r2);
        return;
    L5:
        t0 r0 = this.mTextHelper;
        if (r0 == null) goto L10;
        r0.v(r2);
        return;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable r2) {
        super.setBackgroundDrawable(r2);
        d r0 = this.mBackgroundTintHelper;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int r2) {
        super.setBackgroundResource(r2);
        d r0 = this.mBackgroundTintHelper;
        if (r0 == null) goto L6;
        r0.g(r2);
        return;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        super.setCompoundDrawables(r1, r2, r3, r4);
        t0 r5 = this.mTextHelper;
        if (r5 == null) goto L6;
        r5.p();
        return;
    }

    @Override // android.widget.TextView
    @RequiresApi
    public void setCompoundDrawablesRelative(@Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        super.setCompoundDrawablesRelative(r1, r2, r3, r4);
        t0 r5 = this.mTextHelper;
        if (r5 == null) goto L6;
        r5.p();
        return;
    }

    @Override // android.widget.TextView
    @RequiresApi
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int r3, int r4, int r5, int r6) {
        Context r0 = getContext();
        Drawable r1 = null;
        if (r3 == 0) goto L5;
        Drawable r7 = androidx.appcompat.content.res.a.b(r0, r3);
    L6:
        if (r4 == 0) goto L8;
        Drawable r8 = androidx.appcompat.content.res.a.b(r0, r4);
    L9:
        if (r5 == 0) goto L11;
        Drawable r9 = androidx.appcompat.content.res.a.b(r0, r5);
    L12:
        if (r6 == 0) goto L14;
        r1 = androidx.appcompat.content.res.a.b(r0, r6);
    L14:
        setCompoundDrawablesRelativeWithIntrinsicBounds(r7, r8, r9, r1);
        t0 r10 = this.mTextHelper;
        if (r10 == null) goto L18;
        r10.p();
        return;
    L18:
        return;
    L11:
        r9 = null;
        goto L12
    L8:
        r8 = null;
        goto L9
    L5:
        r7 = null;
        goto L6
    }

    @Override // android.widget.TextView
    @RequiresApi
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r2, r3, r4);
        t0 r5 = this.mTextHelper;
        if (r5 == null) goto L6;
        r5.p();
        return;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int r3, int r4, int r5, int r6) {
        Context r0 = getContext();
        Drawable r1 = null;
        if (r3 == 0) goto L5;
        Drawable r7 = androidx.appcompat.content.res.a.b(r0, r3);
    L6:
        if (r4 == 0) goto L8;
        Drawable r8 = androidx.appcompat.content.res.a.b(r0, r4);
    L9:
        if (r5 == 0) goto L11;
        Drawable r9 = androidx.appcompat.content.res.a.b(r0, r5);
    L12:
        if (r6 == 0) goto L14;
        r1 = androidx.appcompat.content.res.a.b(r0, r6);
    L14:
        setCompoundDrawablesWithIntrinsicBounds(r7, r8, r9, r1);
        t0 r10 = this.mTextHelper;
        if (r10 == null) goto L18;
        r10.p();
        return;
    L18:
        return;
    L11:
        r9 = null;
        goto L12
    L8:
        r8 = null;
        goto L9
    L5:
        r7 = null;
        goto L6
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        super.setCompoundDrawablesWithIntrinsicBounds(r1, r2, r3, r4);
        t0 r5 = this.mTextHelper;
        if (r5 == null) goto L6;
        r5.p();
        return;
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback r1) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.t(this, r1));
    }

    public void setEmojiCompatEnabled(boolean r2) {
        getEmojiTextViewHelper().e(r2);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] r2) {
        super.setFilters(getEmojiTextViewHelper().a(r2));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(@IntRange @Px int r3) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        super.setFirstBaselineToTopHeight(r3);
        return;
    L5:
        TextViewCompat.m(this, r3);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(@IntRange @Px int r3) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        super.setLastBaselineToBottomHeight(r3);
        return;
    L5:
        TextViewCompat.n(this, r3);
    }

    @Override // android.widget.TextView
    public void setLineHeight(@IntRange @Px int r1) {
        TextViewCompat.o(this, r1);
    }

    public void setPrecomputedText(@NonNull androidx.core.text.o r1) {
        TextViewCompat.p(this, r1);
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList r2) {
        d r0 = this.mBackgroundTintHelper;
        if (r0 == null) goto L6;
        r0.i(r2);
        return;
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode r2) {
        d r0 = this.mBackgroundTintHelper;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }

    @Override // androidx.core.widget.k0
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList r2) {
        this.mTextHelper.w(r2);
        this.mTextHelper.b();
    }

    @Override // androidx.core.widget.k0
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode r2) {
        this.mTextHelper.x(r2);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context r2, int r3) {
        super.setTextAppearance(r2, r3);
        t0 r0 = this.mTextHelper;
        if (r0 == null) goto L6;
        r0.q(r2, r3);
        return;
    }

    @Override // android.widget.TextView
    @RequiresApi
    public void setTextClassifier(@Nullable TextClassifier r3) {
        if (Build.VERSION.SDK_INT >= 28) goto L9;
        l0 r0 = this.mTextClassifierHelper;
        if (r0 == null) goto L9;
        r0.b(r3);
        return;
    L9:
        super.setTextClassifier(r3);
    }

    public void setTextFuture(@Nullable Future<androidx.core.text.o> r1) {
        this.mPrecomputedTextFuture = r1;
        if (r1 == null) goto L6;
        requestLayout();
        return;
    }

    public void setTextMetricsParamsCompat(@NonNull androidx.core.text.o.a r1) {
        TextViewCompat.r(this, r1);
    }

    @Override // android.widget.TextView
    public void setTextSize(int r2, float r3) {
        if (androidx.core.widget.b.W7 == false) goto L5;
        super.setTextSize(r2, r3);
        return;
    L5:
        t0 r0 = this.mTextHelper;
        if (r0 == null) goto L10;
        r0.A(r2, r3);
        return;
    }

    @Override // android.widget.TextView
    public void setTypeface(@Nullable Typeface r3, int r4) {
        if (this.mIsSetTypefaceProcessing == false) goto L5;
        return;
    L5:
        Typeface r0 = null;
        if (r3 == null) goto L9;
        if (r4 <= 0) goto L9;
        r0 = androidx.core.graphics.i.a(getContext(), r3, r4);
    L9:
        this.mIsSetTypefaceProcessing = true;
        if (r0 == null) goto L19;
        r3 = r0;
    L19:
        super.setTypeface(r3, r4);     // Catch: Throwable -> L16
        this.mIsSetTypefaceProcessing = false;
        return;
    L16:
        th = move-exception;
        this.mIsSetTypefaceProcessing = false;
        throw th;
    }
}
