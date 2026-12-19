package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatToggleButton extends ToggleButton {
    private final d a;
    private final t0 b;
    private i c;

    public AppCompatToggleButton(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.buttonStyleToggle);
    }

    public AppCompatToggleButton(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        c2.a(this, getContext());
        d r4 = new d(this);
        this.a = r4;
        r4.e(r2, r3);
        t0 r5 = new t0(this);
        this.b = r5;
        r5.m(r2, r3);
        getEmojiTextViewHelper().c(r2, r3);
    }

    @NonNull
    private i getEmojiTextViewHelper() {
        if (this.c != null) goto L6;
        this.c = new i(this);
    L6:
        return this.c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        d r0 = this.a;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        t0 r1 = this.b;
        if (r1 == null) goto L9;
        r1.b();
        return;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        d r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.c();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r2) {
        super.setAllCaps(r2);
        getEmojiTextViewHelper().d(r2);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(@Nullable Drawable r2) {
        super.setBackgroundDrawable(r2);
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int r2) {
        super.setBackgroundResource(r2);
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.g(r2);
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
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.i(r2);
        return;
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode r2) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }
}
