package com.yy.appbase.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Message;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ReportAppealBean;

/* JADX INFO: loaded from: classes5.dex */
public class d implements com.yy.framework.core.ui.dialog.frame.f {
    Context a;
    private YYTextView b;
    private int c;
    private String d;
    private int f;
    private String g;
    private YYRelativeLayout h;
    private YYRelativeLayout i;
    private CheckBox j;
    private YYTextView k;
    private YYTextView l;
    private RadioGroup m;
    private boolean n;
    private int o;
    private Runnable p;
    private boolean q;
    private RadioButton r;
    private YYEditText s;
    private boolean t;
    private String u;

    class a implements TextWatcher {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r3) {
            String r4 = r3.toString();
            if (d.d(this.a) == true) goto L6;
            return;
        L6:
            if (TextUtils.isEmpty(r4) == false) goto L8;
            YYTextView r0 = d.f(this.a);
            boolean r1 = false;
        L9:
            r0.setEnabled(r1);
            if (r4.length() < d.g(this.a)) goto L13;
            d r5 = this.a;
            com.yy.base.utils.a0.b(r5.a, d.h(r5));
            return;
        L13:
            return;
        L8:
            r0 = d.f(this.a);
            r1 = true;
            goto L9
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
            com.yy.base.logger.m.o();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
            com.yy.base.logger.m.o();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ d b;

        b(d r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (d.i(this.b) == true) goto L6;
            d.j(this.b, true);
            d.k(this.b).setText(x0.k(R.string.title_appeal_description));
            d.l(this.b).setVisibility(8);
            d.m(this.b).setVisibility(0);
            d.f(this.b).setEnabled(false);
            d.f(this.b).setText(x0.k(R.string.btn_submit));
            return;
        L6:
            com.yy.base.utils.a0.b(r2.getContext(), r2);
            this.a.dismiss();
            d r3 = this.b;
            r3.u(d.n(r3));
        }
    }

    class c implements CompoundButton.OnCheckedChangeListener {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton r1, boolean r2) {
            d.f(this.a).setEnabled(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.ui.dialog.d$d, reason: collision with other inner class name */
    class C0772d implements RadioGroup.OnCheckedChangeListener {
        final /* synthetic */ RadioButton a;
        final /* synthetic */ RadioButton b;
        final /* synthetic */ RadioButton c;
        final /* synthetic */ d d;

        C0772d(d r1, RadioButton r2, RadioButton r3, RadioButton r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup r2, int r3) {
            d.e(this.d, true);
            if (r3 != R.id.rb1) goto L7;
            d r4 = this.d;
            RadioButton r5 = this.a;
        L5:
            d.o(r4, r5);
        L13:
            if (p1.G(d.h(this.d).getEditableText().toString()) == false) goto L16;
            d.f(this.d).setEnabled(true);
            return;
        L16:
            return;
        L7:
            if (r3 != R.id.rb2) goto L10;
            r4 = this.d;
            r5 = this.b;
            goto L5
        L10:
            if (r3 != R.id.rb3) goto L13;
            r4 = this.d;
            r5 = this.c;
            goto L5
        }
    }

    public d(Context r2) {
        this.c = 120;
        this.f = -1;
        this.o = 6;
        this.a = r2;
    }

    public static /* synthetic */ void a(d r0) {
        r0.t();
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void c(Dialog r0, View r1) {
        r(r0, r1);
    }

    static /* synthetic */ boolean d(d r0) {
        return r0.q;
    }

    static /* synthetic */ boolean e(d r0, boolean r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ YYTextView f(d r0) {
        return r0.b;
    }

    static /* synthetic */ int g(d r0) {
        return r0.c;
    }

    static /* synthetic */ YYEditText h(d r0) {
        return r0.s;
    }

    static /* synthetic */ boolean i(d r0) {
        return r0.n;
    }

    static /* synthetic */ boolean j(d r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ YYTextView k(d r0) {
        return r0.k;
    }

    static /* synthetic */ YYRelativeLayout l(d r0) {
        return r0.h;
    }

    static /* synthetic */ YYRelativeLayout m(d r0) {
        return r0.i;
    }

    static /* synthetic */ ReportAppealBean n(d r0) {
        return r0.p();
    }

    static /* synthetic */ RadioButton o(d r0, RadioButton r1) {
        r0.r = r1;
        return r1;
    }

    private ReportAppealBean p() {
        ReportAppealBean r0 = new ReportAppealBean();
        r0.describe = q(this.s);
        int r1 = this.f;
        if (r1 == (-1)) goto L6;
    L9:
        r0.type = r1;
        r0.mRoomId = this.d;
        r0.serial = this.g;
        r0.token = this.u;
        r0.vip = this.t;
        return r0;
    L6:
        if (TextUtils.isEmpty(this.d) == false) goto L8;
        r1 = 1;
        goto L9
    L8:
        r1 = 2;
        goto L9
    }

    private String q(EditText r4) {
        Object[] r0 = new Object[2];
        RadioButton r1 = this.r;
        if (r1 == null) goto L5;
        CharSequence r2 = r1.getText();
    L6:
        r0[0] = r2;
        r0[1] = r4.getText().toString();
        return p1.p("%1$s|%2$s", r0);
    L5:
        r2 = "";
        goto L6
    }

    private static /* synthetic */ void r(Dialog r0, View r1) {
        r0.dismiss();
    }

    private static /* synthetic */ void s(Dialog r0, View r1) {
        r0.dismiss();
    }

    private /* synthetic */ void t() {
        com.yy.base.taskexecutor.u.Y(this.p);
        int r0 = this.o - 1;
        this.o = r0;
        if (r0 <= 0) goto L5;
        String r1 = x0.l(R.string.title_agree_rule, new Object[]{" (" + this.o + x0.k(R.string.title_seconds) + ")"});
        com.yy.base.taskexecutor.u.X(this.p, 1000);
    L6:
        SpannableStringBuilder r2 = new SpannableStringBuilder(r1);
        r2.setSpan(new z(1, w0.d(20.0f)), 0, r2.length(), 17);
        this.l.setText(r2);
        return;
    L5:
        r1 = x0.l(R.string.title_agree_rule, new Object[]{""});
        this.j.setEnabled(true);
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
    public void init(final Dialog r6) {
        Window r0 = r6.getWindow();
        r6.setCancelable(true);
        r6.setCanceledOnTouchOutside(true);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_appeal_dialog);
        r0.clearFlags(131072);
        r0.setSoftInputMode(4);
        this.s = (YYEditText) r0.findViewById(R.id.edit_appeal);
        YYTextView r1 = (YYTextView) r0.findViewById(R.id.tv_confirm);
        this.b = r1;
        r1.setText(x0.k(R.string.login_phone_window_next_btn));
        ((WebViewPage) r0.findViewById(R.id.webview)).lc("", UriProvider.T0("") + "&notitle=1");
        this.s.addTextChangedListener(new a(this));
        this.b.setOnClickListener(new b(this, r6));
        r0.findViewById(R.id.iv_close).setOnClickListener(new com.yy.appbase.ui.dialog.a(r6));
        r0.findViewById(R.id.tv_cancel).setOnClickListener(new com.yy.appbase.ui.dialog.b(r6));
        YYTextView r7 = (YYTextView) r0.findViewById(R.id.tv_title);
        this.k = r7;
        r7.setText(x0.k(R.string.title_hago_rules));
        this.h = (YYRelativeLayout) r0.findViewById(R.id.rl_p1);
        YYRelativeLayout r8 = (YYRelativeLayout) r0.findViewById(R.id.rl_p2);
        this.i = r8;
        r8.setVisibility(8);
        CheckBox r9 = (CheckBox) r0.findViewById(R.id.cb_check);
        this.j = r9;
        r9.setOnCheckedChangeListener(new c(this));
        this.j.setEnabled(false);
        this.l = (YYTextView) r0.findViewById(R.id.tv_agree);
        Runnable r10 = new com.yy.appbase.ui.dialog.c(this);
        this.p = r10;
        com.yy.base.taskexecutor.u.W(r10);
        this.m = (RadioGroup) r0.findViewById(R.id.rg);
        this.m.setOnCheckedChangeListener(new C0772d(this, (RadioButton) r0.findViewById(R.id.rb1), (RadioButton) r0.findViewById(R.id.rb2), (RadioButton) r0.findViewById(R.id.rb3)));
        this.b.setEnabled(false);
    }

    public void u(ReportAppealBean r2) {
        Message r0 = new Message();
        r0.obj = r2;
        r0.what = com.yy.framework.core.d.APPEAL_EVENT;
        com.yy.framework.core.v.r().v(r0);
    }

    public void v(String r1) {
        this.d = r1;
    }

    public void w(String r1) {
        this.g = r1;
    }

    public void x(String r1) {
        this.u = r1;
    }

    public void y(int r1) {
        this.f = r1;
    }

    public void z(boolean r1) {
        this.t = r1;
    }
}
