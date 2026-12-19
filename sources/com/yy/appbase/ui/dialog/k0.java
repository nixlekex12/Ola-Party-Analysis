package com.yy.appbase.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class k0 implements com.yy.framework.core.ui.dialog.frame.f {
    private CharSequence a;
    private CharSequence b;
    private int c;
    private boolean d;
    private boolean f;
    private boolean g;
    private l0 h;
    private DialogInterface.OnCancelListener i;
    private boolean j;
    private boolean k;
    private String l;
    private String m;
    private TextView n;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ k0 b;

        a(k0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (k0.a(this.b) == false) goto L6;
            this.a.dismiss();
        L6:
            if (k0.b(this.b) == null) goto L9;
            k0.b(this.b).onOk();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ k0 b;

        b(k0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            k0.c(this.b).onCancel(this.a);
        }
    }

    public k0(CharSequence r10, l0 r11) {
        this(r10, "", 0, false, false, false, r11, true);
    }

    public k0(CharSequence r10, CharSequence r11, int r12, boolean r13, l0 r14) {
        this(r10, r11, r12, false, r13, r13, r14, true);
    }

    public k0(CharSequence r2, CharSequence r3, int r4, boolean r5, boolean r6, boolean r7, l0 r8, boolean r9) {
        this.k = true;
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.j = r9;
    }

    public k0(CharSequence r10, boolean r11, l0 r12) {
        this(r10, "", 0, false, r11, false, r12, true);
    }

    public k0(CharSequence r10, boolean r11, l0 r12, boolean r13) {
        this(r10, "", 0, false, r11, false, r12, r13);
    }

    public k0(CharSequence r10, boolean r11, boolean r12, l0 r13) {
        this(r10, "", 0, r11, r12, true, r13, true);
    }

    public k0(CharSequence r10, boolean r11, boolean r12, l0 r13, boolean r14) {
        this(r10, "", 0, r14, r11, r12, r13, true);
    }

    static /* synthetic */ boolean a(k0 r0) {
        return r0.j;
    }

    static /* synthetic */ l0 b(k0 r0) {
        return r0.h;
    }

    static /* synthetic */ DialogInterface.OnCancelListener c(k0 r0) {
        return r0.i;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public void d(DialogInterface.OnCancelListener r1) {
        this.i = r1;
    }

    public void e(String r1) {
        this.m = r1;
    }

    public void f(boolean r2) {
        this.k = r2;
        TextView r0 = this.n;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    public void g(String r1) {
        this.l = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.c;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r6) {
        r6.setCancelable(this.f);
        r6.setCanceledOnTouchOutside(this.g);
        r6.show();
        Window r0 = r6.getWindow();
        r0.setContentView(R.layout.layout_ok_dialog);
        TextView r1 = (TextView) r0.findViewById(R.id.title);
        TextView r2 = (TextView) r0.findViewById(R.id.message);
        if (this.d == false) goto L10;
        CharSequence r3 = this.a;
        if ((r3 instanceof String) == false) goto L10;
        if (TextUtils.isEmpty(r3) == true) goto L10;
        r2.setText(Html.fromHtml((String) this.a));
        r2.setMovementMethod(LinkMovementMethod.getInstance());
        com.yy.weight.span.e.a(r2);
    L12:
        TextView r4 = (TextView) r0.findViewById(R.id.btn_ok);
        int r5 = this.c;
        if (r5 == 0) goto L16;
        r4.setTextColor(r5);
    L16:
        if (p1.G(this.m) == false) goto L20;
        CharSequence r7 = this.m;
    L18:
        r4.setText(r7);
    L22:
        r4.setOnClickListener(new a(this, r6));
        DialogInterface.OnCancelListener r8 = this.i;
        if (r8 == null) goto L25;
        r6.setOnCancelListener(r8);
    L25:
        TextView r9 = (TextView) r6.findViewById(R.id.btn_cancel);
        this.n = r9;
        if (this.i == null) goto L28;
        r9.setOnClickListener(new b(this, r6));
    L28:
        int r10 = 0;
        if (p1.G(this.l) == false) goto L31;
        r1.setText(this.l);
        r1.setVisibility(0);
    L32:
        TextView r11 = this.n;
        if (this.k == true) goto L36;
        r10 = 8;
    L36:
        r11.setVisibility(r10);
        return;
    L31:
        r1.setText("");
        r1.setVisibility(8);
        goto L32
    L20:
        if (TextUtils.isEmpty(this.b) == true) goto L22;
        r7 = this.b;
    L10:
        if (TextUtils.isEmpty(this.a) == true) goto L12;
        r2.setText(this.a);
        goto L12
    }
}
