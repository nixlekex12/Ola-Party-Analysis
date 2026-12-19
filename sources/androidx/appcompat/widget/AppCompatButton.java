package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.widget.TextViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button implements androidx.core.widget.b, androidx.core.widget.k0 {

    @NonNull
    private i mAppCompatEmojiTextHelper;
    private final d mBackgroundTintHelper;
    private final t0 mTextHelper;

    public AppCompatButton(@NonNull Context r2) {
        this(r2, null);
    }

    public AppCompatButton(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.buttonStyle);
    }

    public AppCompatButton(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(e2.b(r1), r2, r3);
        c2.a(this, getContext());
        d r4 = new d(this);
        this.mBackgroundTintHelper = r4;
        r4.e(r2, r3);
        t0 r5 = new t0(this);
        this.mTextHelper = r5;
        r5.m(r2, r3);
        r5.b();
        getEmojiTextViewHelper().c(r2, r3);
    }

    @NonNull
    private i getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper != null) goto L6;
        this.mAppCompatEmojiTextHelper = new i(this);
    L6:
        return this.mAppCompatEmojiTextHelper;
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

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().b();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent r2) {
        super.onInitializeAccessibilityEvent(r2);
        r2.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r2) {
        super.onInitializeAccessibilityNodeInfo(r2);
        r2.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean r7, int r8, int r9, int r10, int r11) {
        super.onLayout(r7, r8, r9, r10, r11);
        t0 r0 = this.mTextHelper;
        if (r0 == null) goto L6;
        r0.o(r7, r8, r9, r10, r11);
        return;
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

    public void setSupportAllCaps(boolean r2) {
        t0 r0 = this.mTextHelper;
        if (r0 == null) goto L6;
        r0.s(r2);
        return;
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
}
