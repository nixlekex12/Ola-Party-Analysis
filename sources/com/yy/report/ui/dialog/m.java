package com.yy.report.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class m implements com.yy.framework.core.ui.dialog.frame.f {
    private com.yy.report.uicallback.a a;
    private Drawable b;
    private Drawable c;
    private List<YYTextView> d;
    private int f;
    private String[] g;
    private List<RecycleImageView> h;
    private List<RecycleImageView> i;
    private List<RecycleImageView> j;

    class a implements View.OnClickListener {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            m.c(this.a).jB(2);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.i(0);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ m a;

        c(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.i(1);
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ m a;

        d(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.i(2);
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ m a;

        e(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            m.c(this.a).kl(m.a(this.a), m.b(this.a));
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ m b;

        f(m r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.cancel();
        }
    }

    class g implements DialogInterface.OnCancelListener {
        final /* synthetic */ m a;

        g(m r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            m.c(this.a).onDialogCancel();
        }
    }

    class h implements View.OnClickListener {
        final /* synthetic */ m a;

        h(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            m.d(this.a, 0);
        }
    }

    class i implements View.OnClickListener {
        final /* synthetic */ m a;

        i(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            m.d(this.a, 1);
        }
    }

    class j implements View.OnClickListener {
        final /* synthetic */ m a;

        j(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            m.d(this.a, 2);
        }
    }

    class k implements View.OnClickListener {
        final /* synthetic */ m a;

        k(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            m.d(this.a, 3);
        }
    }

    class l implements View.OnClickListener {
        final /* synthetic */ m a;

        l(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            m.c(this.a).jB(0);
        }
    }

    /* JADX INFO: renamed from: com.yy.report.ui.dialog.m$m, reason: collision with other inner class name */
    class ViewOnClickListenerC2688m implements View.OnClickListener {
        final /* synthetic */ m a;

        ViewOnClickListenerC2688m(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            m.c(this.a).jB(1);
        }
    }

    public m(com.yy.report.uicallback.a r3) {
        this.d = new ArrayList(4);
        this.f = 0;
        this.g = new String[3];
        this.h = new ArrayList(3);
        this.i = new ArrayList(3);
        this.j = new ArrayList(3);
        this.a = r3;
    }

    static /* synthetic */ int a(m r0) {
        return r0.f();
    }

    static /* synthetic */ List b(m r0) {
        return r0.e();
    }

    static /* synthetic */ com.yy.report.uicallback.a c(m r0) {
        return r0.a;
    }

    static /* synthetic */ void d(m r0, int r1) {
        r0.j(r1);
    }

    private List<String> e() {
        ArrayList r0 = new ArrayList();
        String[] r1 = this.g;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        String r4 = r1[r3];
        if (com.yy.base.utils.r.e(r4) == true) goto L7;
        r0.add(r4);
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        return r0;
    }

    private int f() {
        return this.f;
    }

    private void g(Window r6) {
        Drawable r0 = x0.e(R.drawable.report_radio_nor);
        this.b = r0;
        r0.setBounds(0, 0, r0.getMinimumWidth(), this.b.getMinimumHeight());
        Drawable r1 = x0.e(R.drawable.report_radio_pre);
        this.c = r1;
        r1.setBounds(0, 0, r1.getMinimumWidth(), this.c.getMinimumHeight());
        YYTextView r2 = (YYTextView) r6.findViewById(R.id.report_reason0);
        r2.setOnClickListener(new h(this));
        this.d.add(r2);
        YYTextView r3 = (YYTextView) r6.findViewById(R.id.report_reason1);
        r3.setOnClickListener(new i(this));
        this.d.add(r3);
        YYTextView r4 = (YYTextView) r6.findViewById(R.id.report_reason2);
        r4.setOnClickListener(new j(this));
        this.d.add(r4);
        YYTextView r5 = (YYTextView) r6.findViewById(R.id.report_reason3);
        r5.setOnClickListener(new k(this));
        this.d.add(r5);
        r6.findViewById(R.id.report_img_0).setOnClickListener(new l(this));
        r6.findViewById(R.id.report_img_1).setOnClickListener(new ViewOnClickListenerC2688m(this));
        r6.findViewById(R.id.report_img_2).setOnClickListener(new a(this));
        r6.findViewById(R.id.report_del_img0).setOnClickListener(new b(this));
        r6.findViewById(R.id.report_del_img1).setOnClickListener(new c(this));
        r6.findViewById(R.id.report_del_img2).setOnClickListener(new d(this));
        this.h.add((RecycleImageView) r6.findViewById(R.id.report_preview_img0));
        this.h.add((RecycleImageView) r6.findViewById(R.id.report_preview_img1));
        this.h.add((RecycleImageView) r6.findViewById(R.id.report_preview_img2));
        this.i.add((RecycleImageView) r6.findViewById(R.id.report_preview_pg0));
        this.i.add((RecycleImageView) r6.findViewById(R.id.report_preview_pg1));
        this.i.add((RecycleImageView) r6.findViewById(R.id.report_preview_pg2));
        this.j.add((RecycleImageView) r6.findViewById(R.id.report_del_img0));
        this.j.add((RecycleImageView) r6.findViewById(R.id.report_del_img1));
        this.j.add((RecycleImageView) r6.findViewById(R.id.report_del_img2));
    }

    private void j(int r5) {
        if (r5 >= 0) goto L4;
        return;
    L4:
        if (r5 > 3) goto L14;
        Iterator<YYTextView> r0 = this.d.iterator();
    L8:
        if (r0.hasNext() == false) goto L10;
        r0.next().setCompoundDrawables(this.b, null, null, null);
        goto L8
    L10:
        this.d.get(r5).setCompoundDrawables(this.c, null, null, null);
        this.f = r5;
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.i;
    }

    public void h(int r2, String r3) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 > 2) goto L9;
        k(r2, r3);
        return;
    }

    public void i(int r3) {
        this.g[r3] = "";
        this.j.get(r3).setVisibility(4);
        this.h.get(r3).yb();
        this.i.get(r3).setVisibility(0);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        Window r0 = r4.getWindow();
        r4.setCancelable(true);
        r4.setCanceledOnTouchOutside(true);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.window_report_dialog);
        r0.findViewById(R.id.report_submit).setOnClickListener(new e(this));
        r0.findViewById(R.id.report_cancel).setOnClickListener(new f(this, r4));
        r4.setOnCancelListener(new g(this));
        g(r0);
    }

    public void k(int r3, String r4) {
        if (com.yy.base.utils.r.e(r4) == false) goto L5;
        return;
    L5:
        this.g[r3] = r4;
        this.i.get(r3).setVisibility(8);
        this.j.get(r3).setVisibility(0);
        com.yy.base.imageloader.g.Q(this.h.get(r3), r4);
    }
}
