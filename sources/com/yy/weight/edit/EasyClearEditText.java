package com.yy.weight.edit;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
public class EasyClearEditText extends YYEditText {
    private boolean f;
    private boolean g;
    private boolean h;
    private Drawable i;
    private int j;
    private c k;
    private TextWatcher l;
    private boolean m;

    class a implements c {
        a() {
        }

        @Override // com.yy.weight.edit.EasyClearEditText.c
        public void a(int r1, EasyClearEditText r2) {
            r2.setText("");
        }
    }

    class b implements TextWatcher {
        final /* synthetic */ EasyClearEditText a;

        b(EasyClearEditText r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r2) {
            EasyClearEditText.g(this.a, r2.length());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public interface c {
        void a(int r1, EasyClearEditText r2);
    }

    public EasyClearEditText(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.g = true;
        this.j = -1;
        l(r2);
    }

    public EasyClearEditText(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.g = true;
        this.j = -1;
        l(r2);
    }

    static /* bridge */ /* synthetic */ void g(EasyClearEditText r0, int r1) {
        r0.j(r1);
    }

    public static c getDefaultSmartIconClickListener() {
        return new a();
    }

    private void h() {
        if (isInEditMode() == true) goto L6;
        this.l = new b(this);
        return;
    }

    private void i(AttributeSet r7) {
        if (isInEditMode() == true) goto L30;
        TypedArray r8 = getContext().obtainStyledAttributes(r7, new int[]{R.attr.allowInteractive, R.attr.tag, R.attr.tipsIcon});
        int r0 = r8.getIndexCount();
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L23;
        int r3 = r8.getIndex(r2);
        if (r3 != 0) goto L10;
        this.g = r8.getBoolean(0, true);
    L22:
        r2 = r2 + 1;
        goto L5
    L10:
        if (r3 != 2) goto L16;
        int r4 = r8.getResourceId(2, 0);
        if (r4 <= 0) goto L14;
        Drawable r5 = r8.getResources().getDrawable(r4);
    L15:
        this.i = r5;
        goto L22
    L14:
        r5 = null;
        goto L15
    L16:
        if (r3 != 1) goto L22;
        int r6 = r8.getResourceId(1, 0);
        if (r6 <= 0) goto L20;
        int r9 = r8.getResources().getInteger(r6);
    L21:
        this.j = r9;
        goto L22
    L20:
        r9 = r8.getInt(1, -1);
        goto L21
    L23:
        r8.recycle();
        return;
    }

    private void j(int r2) {
        if (r2 > 0) goto L4;
    L6:
        if (r2 != 0) goto L10;
        k();
        return;
    L10:
        return;
    L4:
        if (this.h == true) goto L6;
        m();
    }

    private void k() {
        Drawable[] r0 = getCompoundDrawables();
        if (r0 != null) goto L5;
    L7:
        setCompoundDrawablesWithIntrinsicBounds(null, null, null, null);
        return;
    L5:
        if (r0.length != 4) goto L7;
        setCompoundDrawablesWithIntrinsicBounds(r0[0], r0[1], null, r0[3]);
    }

    private void l(AttributeSet r1) {
        h();
        i(r1);
    }

    private void m() {
        if (this.i == null) goto L11;
        this.h = true;
        Drawable[] r1 = getCompoundDrawables();
        if (r1 != null) goto L7;
    L9:
        setCompoundDrawablesWithIntrinsicBounds(null, null, this.i, null);
        return;
    L7:
        if (r1.length != 4) goto L9;
        setCompoundDrawablesWithIntrinsicBounds(r1[0], r1[1], this.i, r1[3]);
        return;
    }

    public Drawable getSmartIcon() {
        return this.i;
    }

    public c getSmartIconClickListener() {
        return this.k;
    }

    public int getSmartIconTag() {
        return this.j;
    }

    @Override // com.yy.base.memoryrecycle.views.YYEditText, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYEditText, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f == true) goto L6;
        this.f = true;
        addTextChangedListener(this.l);
        j(getEditableText().length());
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYEditText, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f == false) goto L6;
        this.f = false;
        removeTextChangedListener(this.l);
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent r4) {
        if (this.g == false) goto L22;
        if (this.h == false) goto L22;
        if (r4.getAction() != 1) goto L22;
        Drawable[] r0 = getCompoundDrawables();
        if (r0 == null) goto L30;
        if (r0.length != 4) goto L30;
        Drawable r1 = r0[2];
        if (r1 != null) goto L15;
        int r2 = 0;
    L17:
        if (r4.getRawX() < ((getRight() - r2) - getPaddingRight())) goto L30;
        c r3 = this.k;
        if (r3 == null) goto L30;
    L28:
        r3.a(this.j, this);
        goto L30
    L15:
        r2 = r1.getBounds().width();
    L30:
        return super.onTouchEvent(r4);
    L22:
        if (this.m == false) goto L30;
        if (this.k == null) goto L30;
        if (r4.getAction() != 1) goto L30;
        r3 = this.k;
        goto L28
    }

    public void setAllowInteractive(boolean r1) {
        this.g = r1;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int r2, int r3, int r4, int r5) {
        if (this.h == false) goto L6;
        if (r4 != 0) goto L6;
        this.h = false;
    L6:
        super.setCompoundDrawablesWithIntrinsicBounds(r2, r3, r4, r5);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable r2, Drawable r3, Drawable r4, Drawable r5) {
        if (this.h == false) goto L6;
        if (r4 != null) goto L6;
        this.h = false;
    L6:
        super.setCompoundDrawablesWithIntrinsicBounds(r2, r3, r4, r5);
    }

    public void setSelectAll(boolean r1) {
        this.m = r1;
    }

    public void setSmartIcon(int r2) {
        this.i = getResources().getDrawable(r2);
    }

    public void setSmartIcon(Drawable r1) {
        this.i = r1;
    }

    public void setSmartIconClickListener(c r1) {
        this.k = r1;
    }

    public void setSmartIconTag(int r1) {
        this.j = r1;
    }
}
