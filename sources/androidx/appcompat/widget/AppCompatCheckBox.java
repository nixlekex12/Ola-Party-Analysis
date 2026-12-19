package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox {
    private i mAppCompatEmojiTextHelper;
    private final d mBackgroundTintHelper;
    private final f mCompoundButtonHelper;
    private final t0 mTextHelper;

    public AppCompatCheckBox(@NonNull Context r2) {
        this(r2, null);
    }

    public AppCompatCheckBox(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.checkboxStyle);
    }

    public AppCompatCheckBox(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(e2.b(r1), r2, r3);
        c2.a(this, getContext());
        f r4 = new f(this);
        this.mCompoundButtonHelper = r4;
        r4.e(r2, r3);
        d r5 = new d(this);
        this.mBackgroundTintHelper = r5;
        r5.e(r2, r3);
        t0 r6 = new t0(this);
        this.mTextHelper = r6;
        r6.m(r2, r3);
        getEmojiTextViewHelper().c(r2, r3);
    }

    @NonNull
    private i getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper != null) goto L6;
        this.mAppCompatEmojiTextHelper = new i(this);
    L6:
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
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

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int r0 = super.getCompoundPaddingLeft();
        f r1 = this.mCompoundButtonHelper;
        if (r1 != null) goto L5;
        return r0;
    L5:
        return r1.b(r0);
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
    public ColorStateList getSupportButtonTintList() {
        f r0 = this.mCompoundButtonHelper;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.c();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportButtonTintMode() {
        f r0 = this.mCompoundButtonHelper;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().b();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r2) {
        super.setAllCaps(r2);
        getEmojiTextViewHelper().d(r2);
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

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(@DrawableRes int r2) {
        setButtonDrawable(androidx.appcompat.content.res.a.b(getContext(), r2));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable r1) {
        super.setButtonDrawable(r1);
        f r2 = this.mCompoundButtonHelper;
        if (r2 == null) goto L6;
        r2.f();
        return;
    }

    public void setEmojiCompatEnabled(boolean r2) {
        getEmojiTextViewHelper().e(r2);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] r2) {
        super.setFilters(getEmojiTextViewHelper().a(r2));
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

    @RestrictTo
    public void setSupportButtonTintList(@Nullable ColorStateList r2) {
        f r0 = this.mCompoundButtonHelper;
        if (r0 == null) goto L6;
        r0.g(r2);
        return;
    }

    @RestrictTo
    public void setSupportButtonTintMode(@Nullable PorterDuff.Mode r2) {
        f r0 = this.mCompoundButtonHelper;
        if (r0 == null) goto L6;
        r0.h(r2);
        return;
    }
}
