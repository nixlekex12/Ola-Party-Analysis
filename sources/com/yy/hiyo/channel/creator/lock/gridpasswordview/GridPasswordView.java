package com.yy.hiyo.channel.creator.lock.gridpasswordview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.creator.lock.gridpasswordview.imebugfixer.ImeDelBugFixedEditText;

/* JADX INFO: loaded from: classes7.dex */
public class GridPasswordView extends YYLinearLayout {
    private ColorStateList a;
    private int b;
    private int c;
    private int d;
    private int f;
    private Drawable g;
    private Drawable h;
    private int i;
    private String j;
    private int k;
    private boolean l;
    private String[] m;
    private TextView[] n;
    private ImeDelBugFixedEditText o;
    private f p;
    private PasswordTransformationMethod q;
    private View.OnClickListener r;
    private ImeDelBugFixedEditText.a s;
    private TextWatcher t;

    @Deprecated
    private View.OnKeyListener u;

    class a implements View.OnClickListener {
        final /* synthetic */ GridPasswordView a;

        a(GridPasswordView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (GridPasswordView.r(this.a) == false) goto L6;
            this.a.D();
            return;
        }
    }

    class b implements ImeDelBugFixedEditText.a {
        final /* synthetic */ GridPasswordView a;

        b(GridPasswordView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.lock.gridpasswordview.imebugfixer.ImeDelBugFixedEditText.a
        public void a() {
            int r0 = GridPasswordView.s(this.a).length - 1;
        L3:
            if (r0 < 0) goto L11;
            if (GridPasswordView.s(this.a)[r0] != null) goto L6;
            GridPasswordView.u(this.a)[r0].setText(null);
            r0 = r0 - 1;
            goto L3
        L6:
            GridPasswordView.s(this.a)[r0] = null;
            GridPasswordView.u(this.a)[r0].setText(null);
            GridPasswordView.z(this.a);
            return;
        }
    }

    class c implements TextWatcher {
        final /* synthetic */ GridPasswordView a;

        c(GridPasswordView r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r2, int r3, int r4, int r5) {
            if (r2 != null) goto L4;
            return;
        L4:
            String r6 = r2.toString();
            if (r6.length() != 1) goto L8;
            GridPasswordView.s(this.a)[0] = r6;
            GridPasswordView.z(this.a);
            return;
        L8:
            if (r6.length() != 2) goto L24;
            String r7 = r6.substring(1);
            int r8 = 0;
        L11:
            if (r8 >= GridPasswordView.s(this.a).length) goto L16;
            if (GridPasswordView.s(this.a)[r8] == null) goto L14;
            r8 = r8 + 1;
            goto L11
        L14:
            GridPasswordView.s(this.a)[r8] = r7;
            GridPasswordView.u(this.a)[r8].setText(r7);
            GridPasswordView.z(this.a);
        L16:
            GridPasswordView.A(this.a).removeTextChangedListener(this);
            GridPasswordView.A(this.a).setText(GridPasswordView.s(this.a)[0]);
            if (GridPasswordView.A(this.a).getText().length() < 1) goto L19;
            GridPasswordView.A(this.a).setSelection(1);
        L19:
            GridPasswordView.A(this.a).addTextChangedListener(this);
            return;
        }
    }

    class d implements View.OnKeyListener {
        final /* synthetic */ GridPasswordView a;

        d(GridPasswordView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View r1, int r2, KeyEvent r3) {
            if (r3.getAction() == 0) goto L5;
            return false;
        L5:
            if (r3.getKeyCode() != 67) goto L10;
            GridPasswordView.B(this.a).a();
            return true;
        L10:
            return false;
        }
    }

    static /* synthetic */ class e {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PasswordType.values().length];
            a = r0;
            r0[PasswordType.TEXT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[PasswordType.TEXTVISIBLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[PasswordType.TEXTWEB.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public interface f {
        void a(String r1);

        void b(String r1);
    }

    public GridPasswordView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.b = 16;
        this.l = true;
        this.r = new a(this);
        this.s = new b(this);
        this.t = new c(this);
        this.u = new d(this);
        H(r2, r3, 0);
    }

    public GridPasswordView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.b = 16;
        this.l = true;
        this.r = new a(this);
        this.s = new b(this);
        this.t = new c(this);
        this.u = new d(this);
        H(r2, r3, r4);
    }

    static /* synthetic */ ImeDelBugFixedEditText A(GridPasswordView r0) {
        return r0.o;
    }

    static /* synthetic */ ImeDelBugFixedEditText.a B(GridPasswordView r0) {
        return r0.s;
    }

    private GradientDrawable E() {
        GradientDrawable r0 = new GradientDrawable();
        r0.setColor(this.f);
        r0.setStroke(this.c, this.d);
        return r0;
    }

    private void F(Context r7) {
        LayoutInflater r8 = LayoutInflater.from(r7);
        r8.inflate(R.layout.gpv_gridpasswordview_channel, this);
        ImeDelBugFixedEditText r0 = (ImeDelBugFixedEditText) findViewById(R.id.inputView);
        this.o = r0;
        r0.setMaxEms(this.i);
        this.o.addTextChangedListener(this.t);
        this.o.setDelKeyEventListener(this.s);
        setCustomAttr(this.o);
        this.n[0] = this.o;
        int r1 = 1;
    L4:
        if (r1 >= this.i) goto L6;
        View r2 = r8.inflate(R.layout.gpv_divider_channel, null);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(this.c, -1);
        r2.setBackgroundDrawable(this.g);
        addView(r2, r3);
        TextView r4 = (TextView) r8.inflate(R.layout.gpv_textview_channel, null);
        setCustomAttr(r4);
        addView(r4, new LinearLayout.LayoutParams(x0.d(R.dimen.password_dialog_txt_size), -1));
        this.n[r1] = r4;
        r1 = r1 + 1;
        goto L4
    L6:
        setOnClickListener(this.r);
    }

    private void H(Context r1, AttributeSet r2, int r3) {
        J(r1, r2, r3);
        K(r1);
    }

    private void J(Context r4, AttributeSet r5, int r6) {
        TypedArray r7 = r4.obtainStyledAttributes(r5, new int[]{R.attr.gpvGridColor, R.attr.gpvLineColor, R.attr.gpvLineWidth, R.attr.gpvPasswordLength, R.attr.gpvPasswordTransformation, R.attr.gpvPasswordType, R.attr.gpvTextColor, R.attr.gpvTextSize}, r6, 0);
        ColorStateList r8 = r7.getColorStateList(6);
        this.a = r8;
        if (r8 != null) goto L5;
        this.a = ColorStateList.valueOf(getResources().getColor(android.R.color.primary_text_light));
    L5:
        int r9 = r7.getDimensionPixelSize(7, -1);
        if (r9 == (-1)) goto L8;
        this.b = w0.l(r9);
    L8:
        this.c = (int) r7.getDimension(2, w0.d(1.0f));
        this.d = r7.getColor(1, -1433892728);
        this.f = r7.getColor(0, -1);
        Drawable r10 = r7.getDrawable(1);
        this.g = r10;
        if (r10 != null) goto L11;
        this.g = new ColorDrawable(this.d);
    L11:
        this.h = E();
        this.i = r7.getInt(3, 6);
        String r11 = r7.getString(4);
        this.j = r11;
        if (TextUtils.isEmpty(r11) == false) goto L14;
        this.j = "●";
    L14:
        this.k = r7.getInt(5, 0);
        r7.recycle();
        int r12 = this.i;
        this.m = new String[r12];
        this.n = new TextView[r12];
    }

    private void K(Context r3) {
        setShowDividers(0);
        setOrientation(0);
        this.q = new com.yy.hiyo.channel.creator.lock.gridpasswordview.a(this.j);
        F(r3);
    }

    private void L() {
        if (this.p != null) goto L5;
        return;
    L5:
        String r0 = getPassWord();
        this.p.a(r0);
        if (r0.length() != this.i) goto L9;
        this.p.b(r0);
        return;
    }

    private boolean getPassWordVisibility() {
        if (this.n[0].getTransformationMethod() != null) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ boolean r(GridPasswordView r0) {
        return r0.l;
    }

    static /* synthetic */ String[] s(GridPasswordView r0) {
        return r0.m;
    }

    private void setCustomAttr(TextView r4) {
        ColorStateList r0 = this.a;
        if (r0 == null) goto L5;
        r4.setTextColor(r0);
    L5:
        r4.setTextSize(this.b);
        r4.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        int r1 = this.k;
        int r2 = 2;
        if (r1 == 1) goto L13;
        if (r1 != 2) goto L9;
        r2 = 145;
    L14:
        r4.setInputType(r2);
        r4.setTransformationMethod(this.q);
        return;
    L9:
        if (r1 != 3) goto L14;
        r2 = 225;
        goto L14
    L13:
        r2 = 129;
        goto L14
    }

    private void setError(String r2) {
        this.o.setError(r2);
    }

    static /* synthetic */ TextView[] u(GridPasswordView r0) {
        return r0.n;
    }

    static /* synthetic */ void z(GridPasswordView r0) {
        r0.L();
    }

    public void C() {
        int r0 = 0;
    L3:
        String[] r1 = this.m;
        if (r0 >= r1.length) goto L6;
        r1[r0] = null;
        this.n[r0].setText(null);
        r0 = r0 + 1;
        goto L3
    }

    public void D() {
        this.o.setFocusable(true);
        this.o.setFocusableInTouchMode(true);
        this.o.requestFocus();
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this.o, 1);
    }

    public void M() {
        setPasswordVisibility(!getPassWordVisibility());
    }

    public String getPassWord() {
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L3:
        String[] r2 = this.m;
        if (r1 >= r2.length) goto L10;
        String r3 = r2[r1];
        if (r3 == null) goto L8;
        r0.append(r3);
    L8:
        r1 = r1 + 1;
        goto L3
    L10:
        return r0.toString();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof Bundle) == false) goto L5;
        Bundle r4 = (Bundle) r3;
        this.m = r4.getStringArray("passwordArr");
        r3 = r4.getParcelable("instanceState");
        this.o.removeTextChangedListener(this.t);
        setPassword(getPassWord());
        this.o.addTextChangedListener(this.t);
    L5:
        super.onRestoreInstanceState(r3);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle r0 = new Bundle();
        r0.putParcelable("instanceState", super.onSaveInstanceState());
        r0.putStringArray("passwordArr", this.m);
        return r0;
    }

    @Override // android.view.View
    public void setBackground(Drawable r1) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int r1) {
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.View
    public void setBackgroundDrawable(Drawable r1) {
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.View
    public void setBackgroundResource(int r1) {
    }

    public void setInputShowable(boolean r2) {
        this.l = r2;
        this.o.setFocusable(r2);
        this.o.setFocusableInTouchMode(this.l);
    }

    public void setItemBackground(Drawable r5) {
        TextView[] r0 = this.n;
        if (r0 == null) goto L7;
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L9;
        r0[r2].setBackgroundDrawable(r5);
        r2 = r2 + 1;
        goto L5
    L9:
        return;
    }

    public void setOnPasswordChangedListener(f r1) {
        this.p = r1;
    }

    public void setPassword(String r5) {
        C();
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        char[] r6 = r5.toCharArray();
        int r0 = 0;
    L7:
        if (r0 >= r6.length) goto L12;
        String[] r1 = this.m;
        if (r0 >= r1.length) goto L11;
        r1[r0] = r6[r0] + "";
        this.n[r0].setText(this.m[r0]);
    L11:
        r0 = r0 + 1;
        goto L7
    }

    public void setPasswordType(PasswordType r6) {
        boolean r0 = getPassWordVisibility();
        int r7 = e.a[r6.ordinal()];
        int r2 = 2;
        if (r7 == 1) goto L10;
        if (r7 != 2) goto L6;
        r2 = 145;
    L11:
        TextView[] r8 = this.n;
        int r1 = r8.length;
        int r3 = 0;
    L12:
        if (r3 >= r1) goto L14;
        r8[r3].setInputType(r2);
        r3 = r3 + 1;
        goto L12
    L14:
        setPasswordVisibility(r0);
        return;
    L6:
        if (r7 != 3) goto L11;
        r2 = 225;
        goto L11
    L10:
        r2 = 129;
        goto L11
    }

    public void setPasswordVisibility(boolean r6) {
        TextView[] r0 = this.n;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L12;
        TextView r3 = r0[r2];
        if (r6 == false) goto L7;
        PasswordTransformationMethod r4 = null;
    L8:
        r3.setTransformationMethod(r4);
        if ((r3 instanceof EditText) == false) goto L11;
        EditText r5 = (EditText) r3;
        r5.setSelection(r5.getText().length());
    L11:
        r2 = r2 + 1;
        goto L3
    L7:
        r4 = this.q;
        goto L8
    }
}
