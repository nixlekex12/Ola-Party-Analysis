package com.yy.hiyo.wallet.pay.question.ui;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes9.dex */
public class b extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    private int a;
    private Context b;
    private YYEditText c;
    private YYTextView d;
    private YYTextView f;
    private com.yy.hiyo.wallet.pay.question.a g;
    private View h;
    InputFilter i;

    class a implements InputFilter {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence r1, int r2, int r3, Spanned r4, int r5, int r6) {
            if (r1.toString().contentEquals("\n") == false) goto L6;
            return "";
        L6:
            return null;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.pay.question.ui.b$b, reason: collision with other inner class name */
    class C2498b implements TextWatcher {
        final /* synthetic */ b a;

        C2498b(b r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r1) {
            b.p(this.a);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            b.s(this.a).a(7, b.r(this.a));
        }
    }

    static {
    }

    public b(Context r2, com.yy.hiyo.wallet.pay.question.a r3) {
        super(r2, R.style.cTransparentDialog);
        this.a = 60;
        this.i = new a(this);
        this.b = r2;
        this.g = r3;
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        createView();
    }

    private void B() {
        String r0 = this.c.getText().toString();
        this.d.setText(r0.length() + "/" + this.a);
        v(r0);
        if (r.e(r0) == false) goto L5;
        int r1 = 0;
    L7:
        if (r1 < this.a) goto L9;
        YYTextView r2 = this.d;
        int r3 = R.color.color_ff4a6d;
    L10:
        r2.setTextColor(x0.b(r3));
        return;
    L9:
        r2 = this.d;
        r3 = R.color.color_bbbbbb;
        goto L10
    L5:
        r1 = r0.length();
        goto L7
    }

    private void createView() {
        View r0 = View.inflate(this.b, R.layout.window_question_text_edit, null);
        this.h = r0;
        setContentView(r0);
        Window r1 = getWindow();
        WindowManager.LayoutParams r2 = r1.getAttributes();
        r2.height = -2;
        r1.setGravity(80);
        r1.setAttributes(r2);
        getWindow().setWindowAnimations(R.style.DialogAnimation);
        YYEditText r3 = (YYEditText) findViewById(R.id.et_content);
        this.c = r3;
        r3.setBackgroundResource(R.drawable.bg_edit);
        this.f = (YYTextView) findViewById(R.id.submit);
        YYTextView r4 = (YYTextView) findViewById(R.id.tv_limit);
        this.d = r4;
        r4.setText("0/60");
        this.c.addTextChangedListener(new C2498b(this));
        this.f.setOnClickListener(new c(this));
        InputFilter.LengthFilter r5 = new InputFilter.LengthFilter(this.a);
        this.c.setFilters(new InputFilter[]{this.i, r5});
    }

    static /* synthetic */ void p(b r0) {
        r0.B();
    }

    static /* synthetic */ String r(b r0) {
        return r0.z();
    }

    static /* synthetic */ com.yy.hiyo.wallet.pay.question.a s(b r0) {
        return r0.g;
    }

    private void v(String r2) {
        if (r2.length() <= 0) goto L5;
        this.f.setEnabled(true);
        YYTextView r3 = this.f;
        int r0 = R.drawable.shape_ffc102_24;
    L6:
        r3.setBackgroundResource(r0);
        return;
    L5:
        this.f.setEnabled(false);
        r3 = this.f;
        r0 = R.drawable.shape_d3d3d3_3dp;
        goto L6
    }

    private String z() {
        return this.c.getText().toString();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.wallet.pay.question.a r0 = this.g;
        if (r0 == null) goto L6;
        r0.onDismiss();
        return;
    }
}
