package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatEditText extends EditText implements androidx.core.view.w0 {

    @NonNull
    private final h mAppCompatEmojiEditTextHelper;
    private final d mBackgroundTintHelper;
    private final androidx.core.widget.j0 mDefaultOnReceiveContentListener;
    private final l0 mTextClassifierHelper;
    private final t0 mTextHelper;

    public AppCompatEditText(@NonNull Context r2) {
        this(r2, null);
    }

    public AppCompatEditText(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.editTextStyle);
    }

    public AppCompatEditText(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(e2.b(r1), r2, r3);
        c2.a(this, getContext());
        d r4 = new d(this);
        this.mBackgroundTintHelper = r4;
        r4.e(r2, r3);
        t0 r5 = new t0(this);
        this.mTextHelper = r5;
        r5.m(r2, r3);
        r5.b();
        this.mTextClassifierHelper = new l0(this);
        this.mDefaultOnReceiveContentListener = new androidx.core.widget.j0();
        h r6 = new h(this);
        this.mAppCompatEmojiEditTextHelper = r6;
        r6.d(r2, r3);
        initEmojiKeyListener(r6);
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

    @Override // android.widget.EditText, android.widget.TextView
    @Nullable
    public Editable getText() {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return super.getText();
    L7:
        return super.getEditableText();
    }

    @Override // android.widget.EditText, android.widget.TextView
    @Nullable
    public /* bridge */ /* synthetic */ CharSequence getText() {
        return getText();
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
    @Nullable
    public InputConnection onCreateInputConnection(@NonNull EditorInfo r4) {
        InputConnection r0 = super.onCreateInputConnection(r4);
        this.mTextHelper.r(this, r0, r4);
        InputConnection r1 = j.a(r0, r4, this);
        if (r1 == null) goto L10;
        if (Build.VERSION.SDK_INT > 30) goto L10;
        String[] r2 = ViewCompat.J(this);
        if (r2 == null) goto L10;
        androidx.core.view.inputmethod.b.d(r4, r2);
        r1 = androidx.core.view.inputmethod.d.c(this, r1, r4);
    L10:
        return this.mAppCompatEmojiEditTextHelper.e(r1, r4);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent r2) {
        if (f0.a(this, r2) == false) goto L7;
        return true;
    L7:
        return super.onDragEvent(r2);
    }

    @Override // androidx.core.view.w0
    @Nullable
    public ContentInfoCompat onReceiveContent(@NonNull ContentInfoCompat r2) {
        return this.mDefaultOnReceiveContentListener.a(this, r2);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int r2) {
        if (f0.b(this, r2) == false) goto L7;
        return true;
    L7:
        return super.onTextContextMenuItem(r2);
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
}
