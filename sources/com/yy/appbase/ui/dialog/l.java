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

/* JADX INFO: loaded from: classes5.dex */
public class l implements com.yy.framework.core.ui.dialog.frame.f {
    private CharSequence a;
    private boolean b;
    private CharSequence c;
    private l0 d;
    private boolean f;
    private View.OnClickListener g;
    private DialogInterface.OnDismissListener h;
    private boolean i;
    private boolean j;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ l b;

        a(l r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            if (l.a(this.b) == null) goto L6;
            l.a(this.b).onOk();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ l b;

        b(l r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.dismiss();
            if (l.b(this.b) == null) goto L6;
            l.b(this.b).onClick(r2);
            return;
        }
    }

    public static final class c {
        private CharSequence a;
        private boolean b;
        private CharSequence c;
        private l0 d;
        private boolean e;
        private View.OnClickListener f;
        private DialogInterface.OnDismissListener g;
        private boolean h;
        private boolean i;

        private c() {
            this.h = true;
        }

        /* synthetic */ c(a r1) {
            this();
        }

        static /* synthetic */ CharSequence a(c r0) {
            return r0.a;
        }

        static /* synthetic */ boolean b(c r0) {
            return r0.b;
        }

        static /* synthetic */ CharSequence c(c r0) {
            return r0.c;
        }

        static /* synthetic */ l0 d(c r0) {
            return r0.d;
        }

        static /* synthetic */ boolean e(c r0) {
            return r0.e;
        }

        static /* synthetic */ View.OnClickListener f(c r0) {
            return r0.f;
        }

        static /* synthetic */ DialogInterface.OnDismissListener g(c r0) {
            return r0.g;
        }

        static /* synthetic */ boolean h(c r0) {
            return r0.h;
        }

        static /* synthetic */ boolean i(c r0) {
            return r0.i;
        }

        public l j() {
            return new l(this, null);
        }

        public c k(boolean r1) {
            this.h = r1;
            return this;
        }

        public c l(boolean r1) {
            this.i = r1;
            return this;
        }

        public c m(CharSequence r1) {
            this.c = r1;
            return this;
        }

        public c n(l0 r1) {
            this.d = r1;
            return this;
        }

        public c o(DialogInterface.OnDismissListener r1) {
            this.g = r1;
            return this;
        }

        public c p(CharSequence r1) {
            this.a = r1;
            return this;
        }

        public c q(boolean r1) {
            this.b = r1;
            return this;
        }

        public c r(boolean r1) {
            this.e = r1;
            return this;
        }
    }

    private l(c r2) {
        this.a = c.a(r2);
        this.b = c.b(r2);
        this.c = c.c(r2);
        this.d = c.d(r2);
        this.f = c.e(r2);
        this.g = c.f(r2);
        this.h = c.g(r2);
        this.i = c.h(r2);
        this.j = c.i(r2);
    }

    /* synthetic */ l(c r1, a r2) {
        this(r1);
    }

    static /* synthetic */ l0 a(l r0) {
        return r0.d;
    }

    static /* synthetic */ View.OnClickListener b(l r0) {
        return r0.g;
    }

    public static c c() {
        return new c(null);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.d;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        r4.setCancelable(this.i);
        r4.setCanceledOnTouchOutside(this.j);
        r4.show();
        r4.setOnDismissListener(this.h);
        Window r0 = r4.getWindow();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_confirm_dialog);
        TextView r1 = (TextView) r0.findViewById(R.id.message);
        if (TextUtils.isEmpty(this.a) == true) goto L8;
        r1.setText(this.a);
    L8:
        r1.setTextIsSelectable(this.b);
        r1.setMovementMethod(LinkMovementMethod.getInstance());
        TextView r2 = (TextView) r0.findViewById(R.id.btn_ok);
        if (TextUtils.isEmpty(this.c) == true) goto L11;
        r2.setText(this.c);
    L11:
        r2.setOnClickListener(new a(this, r4));
        if (this.f == false) goto L15;
        RecycleImageView r3 = (RecycleImageView) r0.findViewById(R.id.close_icon);
        r3.setVisibility(0);
        r3.setOnClickListener(new b(this, r4));
        return;
    }
}
