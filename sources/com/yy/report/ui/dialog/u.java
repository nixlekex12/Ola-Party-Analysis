package com.yy.report.ui.dialog;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class u implements com.yy.framework.core.ui.dialog.frame.f {
    private com.yy.report.uicallback.a a;
    private YYTextView b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;
    private YYTextView g;
    private YYTextView h;
    private YYTextView i;
    private Drawable j;
    private Drawable k;
    private int l;
    private List<YYTextView> m;
    private int n;

    public u(com.yy.report.uicallback.a r3) {
        this.m = new ArrayList(3);
        this.n = 0;
        this.a = r3;
    }

    public static /* synthetic */ void a(u r0, View r1) {
        r0.p(r1);
    }

    public static /* synthetic */ void b(u r0, Dialog r1, View r2) {
        r0.j(r1, r2);
    }

    public static /* synthetic */ void c(u r0, View r1) {
        r0.m(r1);
    }

    public static /* synthetic */ void d(Dialog r0, View r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void e(u r0, View r1) {
        r0.n(r1);
    }

    public static /* synthetic */ void f(u r0, View r1) {
        r0.o(r1);
    }

    public static /* synthetic */ void g(u r0, View r1) {
        r0.l(r1);
    }

    private void h(YYTextView r2, int r3) {
        r2.setCompoundDrawablesRelativeWithIntrinsicBounds(r3, 0, 0, 0);
    }

    private int i() {
        int r0 = this.n;
        if (r0 != 0) goto L7;
        return 5;
    L7:
        if (r0 != 1) goto L11;
        return 83;
    L11:
        if (r0 != 2) goto L15;
        return 84;
    L15:
        if (r0 != 3) goto L19;
        return 60002;
    L19:
        if (r0 != 4) goto L21;
        return 3;
    L21:
        return r0;
    }

    private /* synthetic */ void j(Dialog r2, View r3) {
        this.a.Tz(i());
        r2.dismiss();
        com.yy.base.logger.m.l("ReportNewDialog", "mSubmit clicked", new Object[0]);
    }

    private static /* synthetic */ void k(Dialog r0, View r1) {
        r0.dismiss();
    }

    private /* synthetic */ void l(View r1) {
        q(0);
    }

    private /* synthetic */ void m(View r1) {
        q(1);
    }

    private /* synthetic */ void n(View r1) {
        q(2);
    }

    private /* synthetic */ void o(View r1) {
        q(3);
    }

    private /* synthetic */ void p(View r1) {
        q(4);
    }

    private void q(int r5) {
        if (r5 >= 0) goto L4;
        return;
    L4:
        if (r5 > 4) goto L14;
        Iterator<YYTextView> r0 = this.m.iterator();
    L8:
        if (r0.hasNext() == false) goto L10;
        YYTextView r1 = r0.next();
        r1.setCompoundDrawables(this.j, null, null, null);
        h(r1, R.drawable.report_radio_nor);
        goto L8
    L10:
        this.m.get(r5).setCompoundDrawables(this.k, null, null, null);
        h(this.m.get(r5), R.drawable.report_radio_pre);
        this.n = r5;
        com.yy.base.logger.m.l("ReportNewDialog", "select report type Index =%d", new Object[]{Integer.valueOf(r5)});
        return;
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
        Drawable r1 = x0.e(R.drawable.report_radio_nor);
        this.j = r1;
        r1.setBounds(0, 0, r1.getMinimumWidth(), this.j.getMinimumHeight());
        Drawable r2 = x0.e(R.drawable.report_radio_pre);
        this.k = r2;
        r2.setBounds(0, 0, r2.getMinimumWidth(), this.k.getMinimumHeight());
        r0.setContentView(R.layout.window_new_report_dialog);
        this.b = (YYTextView) r0.findViewById(R.id.report_chat_messages);
        this.c = (YYTextView) r0.findViewById(R.id.report_avatar);
        this.d = (YYTextView) r0.findViewById(R.id.report_album);
        this.f = (YYTextView) r0.findViewById(R.id.report_nickname_and_sign);
        this.g = (YYTextView) r0.findViewById(R.id.report_games);
        this.i = (YYTextView) r0.findViewById(R.id.report_new_cancel);
        YYTextView r3 = (YYTextView) r0.findViewById(R.id.report_new_submit);
        this.h = r3;
        r3.setOnClickListener(new n(this, r6));
        this.i.setOnClickListener(new o(r6));
        this.b.setOnClickListener(new p(this));
        this.c.setOnClickListener(new q(this));
        this.d.setOnClickListener(new r(this));
        this.f.setOnClickListener(new s(this));
        this.g.setOnClickListener(new t(this));
        this.m.add(this.b);
        this.m.add(this.c);
        this.m.add(this.d);
        this.m.add(this.f);
        this.m.add(this.g);
        q(this.l);
    }
}
