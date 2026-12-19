package com.yy.hiyo.module.coderate;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c implements f {
    private com.yy.hiyo.module.setting.main.b a;
    private YYTextView b;
    private YYTextView c;
    private YYTextView d;
    private Drawable f;
    private Drawable g;
    private List<YYTextView> h;
    private int i;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ c b;

        a(c r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            c.c(this.b, 0, this.a, false);
            this.a.dismiss();
        }
    }

    public c(com.yy.hiyo.module.setting.main.b r3, int r4) {
        this.h = new ArrayList(2);
        this.a = r3;
        this.i = r4;
    }

    public static /* synthetic */ void a(c r0, Dialog r1, View r2) {
        r0.f(r1, r2);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        e(r0, r1);
    }

    static /* synthetic */ void c(c r0, int r1, Dialog r2, boolean r3) {
        r0.g(r1, r2, r3);
    }

    private void d(YYTextView r2, int r3) {
        r2.setCompoundDrawablesRelativeWithIntrinsicBounds(r3, 0, 0, 0);
    }

    private static /* synthetic */ void e(Dialog r1, View r2) {
        r1.dismiss();
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "view_mode_pop").p("item", "3"));
    }

    private /* synthetic */ void f(Dialog r2, View r3) {
        g(1, r2, false);
        r2.dismiss();
    }

    private void g(int r4, Dialog r5, boolean r6) {
        if (r4 >= 0) goto L4;
        return;
    L4:
        if (r4 > 1) goto L17;
        Iterator<YYTextView> r7 = this.h.iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        YYTextView r0 = r7.next();
        r0.setCompoundDrawables(this.f, null, null, null);
        d(r0, R.drawable.report_radio_nor);
        goto L8
    L10:
        this.h.get(r4).setCompoundDrawables(this.g, null, null, null);
        d(this.h.get(r4), R.drawable.report_radio_pre);
        this.i = r4;
        if (r6 == true) goto L16;
        this.a.NO(r4);
        return;
    L16:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(final Dialog r7) {
        Window r0 = r7.getWindow();
        r7.setCancelable(true);
        r7.setCanceledOnTouchOutside(true);
        if (r0 != null) goto L5;
        return;
    L5:
        Drawable r2 = x0.e(R.drawable.report_radio_nor);
        this.f = r2;
        r2.setBounds(0, 0, r2.getMinimumWidth(), this.f.getMinimumHeight());
        Drawable r3 = x0.e(R.drawable.report_radio_pre);
        this.g = r3;
        r3.setBounds(0, 0, r3.getMinimumWidth(), this.g.getMinimumHeight());
        r0.setContentView(R.layout.layout_audience_code_rate_dialog);
        this.b = (YYTextView) r0.findViewById(R.id.llCodeRateStandard);
        this.c = (YYTextView) r0.findViewById(R.id.llCodeRateSave);
        YYTextView r1 = (YYTextView) r0.findViewById(R.id.gender_select_cancle);
        this.d = r1;
        r1.setOnClickListener(new com.yy.hiyo.module.coderate.a(r7));
        this.b.setOnClickListener(new a(this, r7));
        this.c.setOnClickListener(new b(this, r7));
        this.h.add(this.b);
        this.h.add(this.c);
        g(this.i, r7, true);
    }
}
