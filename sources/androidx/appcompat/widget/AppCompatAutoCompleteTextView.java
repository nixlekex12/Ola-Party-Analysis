package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.widget.TextViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatAutoCompleteTextView extends AutoCompleteTextView {
    private static final int[] TINT_ATTRS = null;

    @NonNull
    private final h mAppCompatEmojiEditTextHelper;
    private final d mBackgroundTintHelper;
    private final t0 mTextHelper;

    static {
        TINT_ATTRS = new int[]{R.attr.popupBackground};
    }

    public AppCompatAutoCompleteTextView(@NonNull Context r2) {
        this(r2, null);
    }

    public AppCompatAutoCompleteTextView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, com.live.party.R.attr.autoCompleteTextViewStyle);
    }

    public AppCompatAutoCompleteTextView(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(e2.b(r3), r4, r5);
        c2.a(this, getContext());
        h2 r6 = h2.v(getContext(), r4, TINT_ATTRS, r5, 0);
        if (r6.s(0) == false) goto L5;
        setDropDownBackgroundDrawable(r6.g(0));
    L5:
        r6.w();
        d r7 = new d(this);
        this.mBackgroundTintHelper = r7;
        r7.e(r4, r5);
        t0 r8 = new t0(this);
        this.mTextHelper = r8;
        r8.m(r4, r5);
        r8.b();
        h r9 = new h(this);
        this.mAppCompatEmojiEditTextHelper = r9;
        r9.d(r4, r5);
        initEmojiKeyListener(r9);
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

    void initEmojiKeyListener(h r4) {
        KeyListener r0 = getKeyListener();
        if (r4.b(r0) == false) goto L9;
        boolean r1 = super.isFocusable();
        int r2 = super.getInputType();
        KeyListener r5 = r4.a(r0);
        if (r5 != r0) goto L7;
        return;
    L7:
        super.setKeyListener(r5);
        super.setRawInputType(r2);
        super.setFocusable(r1);
        return;
    }

    public boolean isEmojiCompatEnabled() {
        return this.mAppCompatEmojiEditTextHelper.c();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo r3) {
        InputConnection r0 = j.a(super.onCreateInputConnection(r3), r3, this);
        return this.mAppCompatEmojiEditTextHelper.e(r0, r3);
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

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(@DrawableRes int r2) {
        setDropDownBackgroundDrawable(androidx.appcompat.content.res.a.b(getContext(), r2));
    }

    public void setEmojiCompatEnabled(boolean r2) {
        this.mAppCompatEmojiEditTextHelper.f(r2);
    }

    @Override // android.widget.TextView
    public void setKeyListener(@Nullable KeyListener r2) {
        super.setKeyListener(this.mAppCompatEmojiEditTextHelper.a(r2));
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

    @Override // android.widget.TextView
    public void setTextAppearance(Context r2, int r3) {
        super.setTextAppearance(r2, r3);
        t0 r0 = this.mTextHelper;
        if (r0 == null) goto L6;
        r0.q(r2, r3);
        return;
    }
}
