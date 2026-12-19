package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.widget.TextViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView {
    private final e a;
    private final d b;
    private final t0 c;

    @NonNull
    private i d;

    public AppCompatCheckedTextView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.checkedTextViewStyle);
    }

    public AppCompatCheckedTextView(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(e2.b(r1), r2, r3);
        c2.a(this, getContext());
        t0 r4 = new t0(this);
        this.c = r4;
        r4.m(r2, r3);
        r4.b();
        d r5 = new d(this);
        this.b = r5;
        r5.e(r2, r3);
        e r6 = new e(this);
        this.a = r6;
        r6.d(r2, r3);
        getEmojiTextViewHelper().c(r2, r3);
    }

    @NonNull
    private i getEmojiTextViewHelper() {
        if (this.d != null) goto L6;
        this.d = new i(this);
    L6:
        return this.d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        t0 r0 = this.c;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        d r1 = this.b;
        if (r1 == null) goto L8;
        r1.b();
    L8:
        e r2 = this.a;
        if (r2 == null) goto L12;
        r2.a();
        return;
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.s(super.getCustomSelectionActionModeCallback());
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        d r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.c();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCheckMarkTintList() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        e r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.c();
    }

    @Override // android.widget.TextView, android.view.View
    @Nullable
    public InputConnection onCreateInputConnection(@NonNull EditorInfo r2) {
        return j.a(super.onCreateInputConnection(r2), r2, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean r2) {
        super.setAllCaps(r2);
        getEmojiTextViewHelper().d(r2);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable r2) {
        super.setBackgroundDrawable(r2);
        d r0 = this.b;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int r2) {
        super.setBackgroundResource(r2);
        d r0 = this.b;
        if (r0 == null) goto L6;
        r0.g(r2);
        return;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@DrawableRes int r2) {
        setCheckMarkDrawable(androidx.appcompat.content.res.a.b(getContext(), r2));
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@Nullable Drawable r1) {
        super.setCheckMarkDrawable(r1);
        e r2 = this.a;
        if (r2 == null) goto L6;
        r2.e();
        return;
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback r1) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.t(this, r1));
    }

    public void setEmojiCompatEnabled(boolean r2) {
        getEmojiTextViewHelper().e(r2);
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList r2) {
        d r0 = this.b;
        if (r0 == null) goto L6;
        r0.i(r2);
        return;
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode r2) {
        d r0 = this.b;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }

    @RestrictTo
    public void setSupportCheckMarkTintList(@Nullable ColorStateList r2) {
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    @RestrictTo
    public void setSupportCheckMarkTintMode(@Nullable PorterDuff.Mode r2) {
        e r0 = this.a;
        if (r0 == null) goto L6;
        r0.g(r2);
        return;
    }

    @Override // android.widget.TextView
    public void setTextAppearance(@NonNull Context r2, int r3) {
        super.setTextAppearance(r2, r3);
        t0 r0 = this.c;
        if (r0 == null) goto L6;
        r0.q(r2, r3);
        return;
    }
}
