package com.yy.appbase.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class n0 implements com.yy.framework.core.ui.dialog.frame.f {
    private YYTextView a;
    private YYImageView b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;
    private YYTextView g;
    private YYTextView h;
    private String i;
    private int j;
    private String k;
    private boolean l;
    private i m;
    private h0 n;
    private h o;
    private int p;

    class a implements DialogInterface.OnDismissListener {
        final /* synthetic */ n0 a;

        a(n0 r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            if (n0.a(this.a) == false) goto L5;
            return;
        L5:
            if (n0.c(this.a) == null) goto L9;
            n0.c(this.a).a();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ n0 b;

        b(n0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            n0.b(this.b, true);
            if (n0.d(this.b) == null) goto L5;
            n0.d(this.b).a(n0.e(this.b));
        L5:
            this.a.dismiss();
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ n0 b;

        c(n0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ n0 b;

        d(n0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            if (n0.f(this.b) == null) goto L6;
            n0.f(this.b).onOk();
            return;
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ n0 b;

        e(n0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ n0 b;

        f(n0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            if (n0.f(this.b) == null) goto L6;
            n0.f(this.b).onOk();
            return;
        }
    }

    class g implements View.OnClickListener {
        final /* synthetic */ n0 a;

        g(n0 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (n0.c(this.a) == null) goto L6;
            n0.c(this.a).b();
            return;
        }
    }

    public interface h {
        void a(int r1);
    }

    public interface i {
        void a();

        void b();
    }

    public n0(int r2) {
        this.p = -1;
        this.j = r2;
    }

    public n0(int r2, String r3, h0 r4) {
        this.p = -1;
        this.j = r2;
        this.i = r3;
        this.n = r4;
    }

    static /* synthetic */ boolean a(n0 r0) {
        return r0.l;
    }

    static /* synthetic */ boolean b(n0 r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ i c(n0 r0) {
        return r0.m;
    }

    static /* synthetic */ h d(n0 r0) {
        return r0.o;
    }

    static /* synthetic */ int e(n0 r0) {
        return r0.p;
    }

    static /* synthetic */ h0 f(n0 r0) {
        return r0.n;
    }

    private void g(Window r7, Dialog r8) {
        String r0 = p1.p(x0.k(R.string.short_tips_feedback_banned_time), new Object[]{this.k});
        SpannableStringBuilder r1 = new SpannableStringBuilder(this.i);
        r1.setSpan(new ForegroundColorSpan(x0.b(R.color.color_1b1b1b)), 0, this.i.length(), 33);
        this.f = (YYTextView) r7.findViewById(R.id.tv_cancel);
        this.g = (YYTextView) r7.findViewById(R.id.tv_appeal);
        this.d = (YYTextView) r7.findViewById(R.id.action_sheet_text_new);
        this.f.setOnClickListener(new c(this, r8));
        this.g.setOnClickListener(new d(this, r8));
        r1.append(r0);
        this.d.setText(r1);
    }

    private void h(Window r2, Dialog r3) {
        this.f = (YYTextView) r2.findViewById(R.id.tv_cancel);
        this.g = (YYTextView) r2.findViewById(R.id.tv_appeal);
        this.d = (YYTextView) r2.findViewById(R.id.action_sheet_text_new);
        this.f.setOnClickListener(new e(this, r3));
        this.g.setOnClickListener(new f(this, r3));
        this.d.setText(this.i);
    }

    private void i(Window r3, Dialog r4) {
        this.a = (YYTextView) r3.findViewById(R.id.punish_context_tv);
        this.h = (YYTextView) r3.findViewById(R.id.tv_more_report);
        YYTextView r5 = (YYTextView) r3.findViewById(R.id.punish_ok_tv);
        this.c = r5;
        if (this.p == (-1)) goto L5;
        int r0 = 0;
    L6:
        r5.setVisibility(r0);
        String r6 = x0.k(R.string.btn_block_room);
        if (this.p != 2) goto L10;
        r6 = x0.k(R.string.btn_block_person);
    L10:
        if (r6.length() <= 20) goto L12;
        YYTextView r1 = this.c;
        float r2 = 12.0f;
    L13:
        r1.setTextSize(r2);
        this.c.setText(r6);
        this.a.setTextColor(x0.b(R.color.common_color_9));
        this.c.setOnClickListener(new b(this, r4));
        return;
    L12:
        r1 = this.c;
        r2 = 16.0f;
        goto L13
    L5:
        r0 = 8;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r5) {
        Window r0 = r5.getWindow();
        r5.setCancelable(true);
        r5.setCanceledOnTouchOutside(true);
        if (r0 != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(this.k) == true) goto L11;
        if (TextUtils.isEmpty(this.i) == true) goto L11;
        r0.setContentView(LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_login_punish_toast_window, null));
        g(r0, r5);
    L14:
        YYImageView r1 = (YYImageView) r0.findViewById(R.id.punish_img);
        this.b = r1;
        int r2 = this.j;
        if (r2 == 0) goto L17;
        r1.setImageResource(r2);
    L17:
        r5.setOnDismissListener(new a(this));
        return;
    L11:
        if (TextUtils.isEmpty(this.i) == true) goto L13;
        r0.setContentView(LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_login_punish_toast_window, null));
        h(r0, r5);
        goto L14
    L13:
        View r3 = LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_punish_toast_window, null);
        r0.setContentView(r3);
        r0.setGravity(80);
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        r4.width = w0.j(com.yy.base.g.b);
        r3.setLayoutParams(r4);
        i(r0, r5);
        goto L14
    }

    public void j(h r1) {
        this.o = r1;
    }

    public void k(int r1) {
        this.p = r1;
    }

    public void l(i r1) {
        this.m = r1;
    }

    public void m(String r2) {
        YYTextView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public void n() {
        YYTextView r0 = this.h;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        this.a.setVisibility(8);
        String r1 = x0.k(R.string.btn_more_report);
        SpannableString r2 = new SpannableString(r1);
        r2.setSpan(new UnderlineSpan(), 0, r1.length(), 0);
        this.h.setText(r2);
        this.h.setOnClickListener(new g(this));
        return;
    }
}
