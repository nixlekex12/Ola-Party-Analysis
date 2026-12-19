package com.yy.appbase.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes5.dex */
public class i0 implements com.yy.framework.core.ui.dialog.frame.f {
    private CharSequence a;
    private CharSequence b;
    private CharSequence c;
    private int d;
    private CharSequence f;
    private int g;
    private float h;
    private float i;
    private boolean j;
    private boolean k;
    private boolean l;
    boolean m;
    private h0 n;
    private DialogInterface.OnCancelListener o;
    private View.OnClickListener p;
    private View q;
    private int r;
    private Dialog s;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ i0 b;

        a(i0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            if (i0.a(this.b) == null) goto L6;
            i0.a(this.b).onOk();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ i0 b;

        b(i0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            if (i0.a(this.b) == null) goto L6;
            i0.a(this.b).onCancel();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ i0 b;

        c(i0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.dismiss();
            if (i0.b(this.b) == null) goto L6;
            i0.b(this.b).onClick(r2);
            return;
        }
    }

    public static class d {
        CharSequence a;
        CharSequence b;
        CharSequence c;
        int d;
        CharSequence e;
        int f;
        float g;
        float h;
        boolean i;
        boolean j;
        boolean k;
        boolean l;
        h0 m;
        View.OnClickListener n;
        DialogInterface.OnCancelListener o;
        int p;
        View q;

        public d() {
            this.g = -1.0f;
            this.h = -1.0f;
            this.i = true;
            this.k = true;
        }

        public i0 a() {
            return new i0(this);
        }

        public d b(DialogInterface.OnCancelListener r1) {
            this.o = r1;
            return this;
        }

        public d c(boolean r1) {
            this.i = r1;
            return this;
        }

        public d d(h0 r1) {
            this.m = r1;
            return this;
        }

        public d e(CharSequence r1) {
            this.b = r1;
            return this;
        }

        public d f(CharSequence r1) {
            this.c = r1;
            return this;
        }

        public d g(CharSequence r1) {
            this.e = r1;
            return this;
        }

        public d h(View r1) {
            this.q = r1;
            return this;
        }

        public d i(int r1) {
            this.p = r1;
            return this;
        }

        public d j(CharSequence r1) {
            this.a = r1;
            return this;
        }
    }

    public i0(d r2) {
        this.a = "";
        this.h = -1.0f;
        this.i = -1.0f;
        this.a = r2.a;
        this.b = r2.b;
        this.c = r2.c;
        this.d = r2.d;
        this.f = r2.e;
        this.g = r2.f;
        this.h = r2.g;
        this.i = r2.h;
        this.j = r2.i;
        this.k = r2.j;
        this.l = r2.k;
        this.n = r2.m;
        this.m = r2.l;
        this.p = r2.n;
        this.o = r2.o;
        this.q = r2.q;
        this.r = r2.p;
    }

    static /* synthetic */ h0 a(i0 r0) {
        return r0.n;
    }

    static /* synthetic */ View.OnClickListener b(i0 r0) {
        return r0.p;
    }

    public static d d() {
        return new d();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public void c() {
        Dialog r0 = this.s;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.b;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r7) {
        this.s = r7;
        r7.setCancelable(this.j);
        r7.setCanceledOnTouchOutside(this.k);
        Window r0 = r7.getWindow();
        r0.setContentView(R.layout.layout_title_ok_dialog);
        TextView r1 = (TextView) r0.findViewById(R.id.title);
        if (this.q == null) goto L5;
        YYLinearLayout r2 = (YYLinearLayout) r0.findViewById(R.id.linear_message);
        r2.removeAllViews();
        r2.addView(this.q);
    L18:
        if (TextUtils.isEmpty(this.a) == true) goto L24;
        r1.setVisibility(0);
        r1.setText(this.a);
        if (this.r != 0) goto L22;
        boolean r3 = true;
    L23:
        r1.setSingleLine(r3);
        goto L24
    L22:
        r3 = false;
    L24:
        TextView r4 = (TextView) r0.findViewById(R.id.btn_ok);
        int r5 = this.d;
        if (r5 == 0) goto L28;
        r4.setTextColor(r5);
    L28:
        if (TextUtils.isEmpty(this.c) == true) goto L30;
        r4.setText(this.c);
    L30:
        r4.setOnClickListener(new a(this, r7));
        TextView r6 = (TextView) r0.findViewById(R.id.btn_cancel);
        int r8 = this.g;
        if (r8 == 0) goto L34;
        r6.setTextColor(r8);
    L34:
        if (TextUtils.isEmpty(this.f) == true) goto L36;
        r6.setText(this.f);
    L36:
        r6.setOnClickListener(new b(this, r7));
        if (this.m == false) goto L39;
        RecycleImageView r9 = (RecycleImageView) r0.findViewById(R.id.close_icon);
        r9.setVisibility(0);
        r9.setOnClickListener(new c(this, r7));
    L39:
        r7.setOnCancelListener(this.o);
        return;
    L5:
        TextView r10 = (TextView) r0.findViewById(R.id.message);
        r10.setMovementMethod(LinkMovementMethod.getInstance());
        float r11 = this.h;
        if (r11 == (-1.0f)) goto L11;
        float r12 = this.i;
        if (r12 == (-1.0f)) goto L11;
        r10.setLineSpacing(r11, r12);
    L11:
        if (TextUtils.isEmpty(this.b) == true) goto L14;
        r10.setText(this.b);
    L14:
        if (this.l == false) goto L16;
        r10.setGravity(17);
        goto L18
    L16:
        r10.setGravity(8388611);
        r10.setTextAlignment(5);
        goto L18
    }
}
