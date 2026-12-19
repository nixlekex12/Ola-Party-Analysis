package com.yy.hiyo.module.matchgender;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class a implements f {
    private com.yy.hiyo.module.setting.main.b a;
    private YYTextView b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;
    private int g;

    /* JADX INFO: renamed from: com.yy.hiyo.module.matchgender.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC2121a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        ViewOnClickListenerC2121a(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        b(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            a.a(this.b, 0, this.a);
            this.a.dismiss();
            a.b(this.b, 0);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "all_click"));
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        c(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            a.a(this.b, 1, this.a);
            this.a.dismiss();
            a.b(this.b, 1);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "female_click"));
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        d(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            a.a(this.b, 2, this.a);
            this.a.dismiss();
            a.b(this.b, 2);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026523").p("function_id", "male_click"));
        }
    }

    public a(com.yy.hiyo.module.setting.main.b r1, int r2) {
        this.a = r1;
        this.g = r2;
    }

    static /* synthetic */ void a(a r0, int r1, Dialog r2) {
        r0.c(r1, r2);
    }

    static /* synthetic */ void b(a r0, int r1) {
        r0.d(r1);
    }

    private void c(int r1, Dialog r2) {
        if (r1 >= 0) goto L4;
        return;
    L4:
        if (r1 > 2) goto L9;
        this.g = r1;
        this.a.OO(r1);
        return;
    }

    private void d(int r4) {
        d1.w(com.yy.appbase.account.b.n() + "match_gender", r4);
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
    public void init(Dialog r3) {
        Window r0 = r3.getWindow();
        r3.setCancelable(true);
        r3.setCanceledOnTouchOutside(true);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_match_gender_pager);
        r0.setGravity(80);
        this.b = (YYTextView) r0.findViewById(R.id.ll_all);
        this.c = (YYTextView) r0.findViewById(R.id.ll_female);
        this.d = (YYTextView) r0.findViewById(R.id.ll_male);
        YYTextView r1 = (YYTextView) r0.findViewById(R.id.gender_select_cancle);
        this.f = r1;
        r1.setOnClickListener(new ViewOnClickListenerC2121a(this, r3));
        this.b.setOnClickListener(new b(this, r3));
        this.c.setOnClickListener(new c(this, r3));
        this.d.setOnClickListener(new d(this, r3));
        c(this.g, r3);
    }
}
