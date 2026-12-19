package com.yy.appbase.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class f0 implements com.yy.framework.core.ui.dialog.frame.f {
    private CharSequence a;
    private CharSequence b;
    private int c;
    private CharSequence d;
    private int f;
    private float g;
    private float h;
    private boolean i;
    private boolean j;
    private boolean k;
    boolean l;
    private h0 m;
    private DialogInterface.OnCancelListener n;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ f0 b;

        a(f0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            if (f0.a(this.b) == null) goto L6;
            f0.a(this.b).onOk();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ f0 b;

        b(f0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            if (f0.a(this.b) == null) goto L6;
            f0.a(this.b).onCancel();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ f0 b;

        c(f0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            if (f0.a(this.b) == null) goto L6;
            f0.a(this.b).onClose();
            return;
        }
    }

    class d implements DialogInterface.OnDismissListener {
        final /* synthetic */ f0 a;

        d(f0 r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            if (f0.a(this.a) == null) goto L6;
            f0.a(this.a).onDismiss();
            return;
        }
    }

    public static class e {
        CharSequence a;
        CharSequence b;
        int c;
        CharSequence d;
        int e;
        float f;
        float g;
        boolean h;
        boolean i;
        boolean j;
        boolean k;
        h0 l;

        public e() {
            this.f = -1.0f;
            this.g = -1.0f;
            this.j = true;
        }

        public f0 a() {
            return new f0(this);
        }

        public e b(int r1) {
            this.e = r1;
            return this;
        }

        public e c(boolean r1) {
            this.h = r1;
            return this;
        }

        public e d(h0 r1) {
            this.l = r1;
            return this;
        }

        public e e(CharSequence r1) {
            this.a = r1;
            return this;
        }

        public e f(CharSequence r1) {
            this.b = r1;
            return this;
        }

        public e g(boolean r1) {
            this.i = r1;
            return this;
        }

        public e h(CharSequence r1) {
            this.d = r1;
            return this;
        }

        public e i(boolean r1) {
            this.k = r1;
            return this;
        }
    }

    public f0(e r13) {
        this(r13.a, r13.b, r13.c, r13.d, r13.e, r13.f, r13.g, r13.h, r13.i, r13.j, r13.l);
        this.l = r13.k;
    }

    public f0(CharSequence r1, CharSequence r2, int r3, CharSequence r4, int r5, float r6, float r7, boolean r8, boolean r9, boolean r10, h0 r11) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.m = r11;
    }

    public f0(CharSequence r13, CharSequence r14, CharSequence r15, h0 r16) {
        this(r13, r14, 0, r15, 0, -1.0f, -1.0f, true, true, false, r16);
    }

    public f0(CharSequence r13, CharSequence r14, CharSequence r15, boolean r16, h0 r17) {
        this(r13, r14, 0, r15, 0, -1.0f, -1.0f, r16, r16, false, r17);
    }

    public f0(CharSequence r13, CharSequence r14, CharSequence r15, boolean r16, boolean r17, h0 r18) {
        this(r13, r14, 0, r15, 0, -1.0f, -1.0f, r16, r17, false, r18);
    }

    public f0(CharSequence r14, boolean r15, h0 r16) {
        this(r14, x0.k(R.string.dialog_btn_yes), 0, x0.k(R.string.dialog_btn_no), 0, -1.0f, -1.0f, r15, r15, false, r16);
    }

    static /* synthetic */ h0 a(f0 r0) {
        return r0.m;
    }

    public static e b() {
        return new e();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public void c(DialogInterface.OnCancelListener r1) {
        this.n = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.b;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r6) {
        r6.setCancelable(this.i);
        r6.setCanceledOnTouchOutside(this.j);
        Window r0 = r6.getWindow();
        r0.setContentView(R.layout.layout_ok_cancel_color_link_dialog);
        TextView r1 = (TextView) r0.findViewById(R.id.message);
        float r2 = this.g;
        if (r2 == (-1.0f)) goto L8;
        float r4 = this.h;
        if (r4 == (-1.0f)) goto L8;
        r1.setLineSpacing(r2, r4);
    L8:
        if (TextUtils.isEmpty(this.a) == true) goto L11;
        r1.setText(this.a);
    L11:
        if (this.k == false) goto L13;
        r1.setGravity(17);
    L14:
        TextView r3 = (TextView) r0.findViewById(R.id.btn_ok);
        int r5 = this.c;
        if (r5 == 0) goto L18;
        r3.setTextColor(r5);
    L18:
        if (TextUtils.isEmpty(this.b) == true) goto L20;
        r3.setText(this.b);
    L20:
        r3.setOnClickListener(new a(this, r6));
        TextView r7 = (TextView) r0.findViewById(R.id.btn_cancel);
        int r8 = this.f;
        if (r8 == 0) goto L24;
        r7.setTextColor(r8);
    L24:
        if (TextUtils.isEmpty(this.d) == true) goto L26;
        r7.setText(this.d);
    L26:
        r7.setOnClickListener(new b(this, r6));
        if (this.l == false) goto L29;
        RecycleImageView r9 = (RecycleImageView) r0.findViewById(R.id.close_icon);
        r9.setVisibility(0);
        r9.setOnClickListener(new c(this, r6));
    L29:
        r6.setOnDismissListener(new d(this));
        r6.setOnCancelListener(this.n);
        return;
    L13:
        r1.setGravity(8388611);
        r1.setTextAlignment(5);
        goto L14
    }
}
