package com.yy.appbase.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes5.dex */
public class m0 implements com.yy.framework.core.ui.dialog.frame.f {
    private String a;
    private boolean b;
    private boolean c;
    private DialogInterface.OnDismissListener d;
    private DialogInterface.OnCancelListener f;
    private Dialog g;
    private int h;
    private String i;
    private TextView j;
    private SVGAImageView k;
    private ProgressBar l;
    private YYLinearLayout m;
    private long n;
    private Runnable o;
    private boolean p;
    private RuntimeException q;
    private float r;

    class a implements Runnable {
        final /* synthetic */ Dialog a;
        final /* synthetic */ m0 b;

        a(m0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Dialog r0 = this.a;
            if (r0 != null) goto L5;
        L9:
            m0.c(this.b, null);
            return;
        L5:
            if (r0.isShowing() == false) goto L9;
            if (m0.a(this.b) == null) goto L9;
            com.yy.base.logger.m.e("ProgressDialog 30秒还没有消失", m0.a(this.b));
            goto L9
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ m0 a;

        b(m0 r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r4) {
            com.yy.base.logger.m.c("ProgressDialog", "load svga fail:", r4, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r3) {
            if (m0.d(this.a) != null) goto L5;
        L9:
            com.yy.base.logger.m.l("ProgressDialog", "svga is null!", new Object[0]);
            return;
        L5:
            if (m0.e(this.a) == null) goto L9;
            if (m0.e(this.a).isShowing() == false) goto L9;
            com.yy.base.logger.m.l("ProgressDialog", "start svga!", new Object[0]);
            m0.d(this.a).A();
        }
    }

    class c implements View.OnAttachStateChangeListener {
        final /* synthetic */ m0 a;

        c(m0 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r3) {
            com.yy.base.logger.m.l("ProgressDialog", "onViewAttachedToWindow!", new Object[0]);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r3) {
            if (m0.d(this.a) == null) goto L6;
            m0.d(this.a).I();
            com.yy.base.logger.m.l("ProgressDialog", "onViewDetachedFromWindow!", new Object[0]);
            return;
        }
    }

    class d implements DialogInterface.OnDismissListener {
        final /* synthetic */ m0 a;

        d(m0 r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r3) {
            if (m0.b(this.a) == null) goto L6;
            com.yy.base.taskexecutor.u.Y(m0.b(this.a));
            m0.c(this.a, null);
        L6:
            if (m0.f(this.a) == null) goto L9;
            m0.f(this.a).onDismiss(r3);
            return;
        }
    }

    public m0() {
        this("", false, false, null, null);
    }

    public m0(String r7, boolean r8, boolean r9, DialogInterface.OnDismissListener r10) {
        this(r7, r8, r9, r10, null);
    }

    public m0(String r2, boolean r3, boolean r4, DialogInterface.OnDismissListener r5, DialogInterface.OnCancelListener r6) {
        this.p = true;
        this.r = -10.0f;
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
    }

    static /* synthetic */ RuntimeException a(m0 r0) {
        return r0.q;
    }

    static /* synthetic */ Runnable b(m0 r0) {
        return r0.o;
    }

    static /* synthetic */ Runnable c(m0 r0, Runnable r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ SVGAImageView d(m0 r0) {
        return r0.k;
    }

    static /* synthetic */ Dialog e(m0 r0) {
        return r0.g;
    }

    static /* synthetic */ DialogInterface.OnDismissListener f(m0 r0) {
        return r0.d;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public void g(DialogInterface.OnCancelListener r2) {
        this.f = r2;
        Dialog r0 = this.g;
        if (r0 == null) goto L6;
        r0.setOnCancelListener(r2);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.e;
    }

    public void h(boolean r1) {
        this.p = r1;
        Runnable r2 = this.o;
        if (r2 == null) goto L6;
        com.yy.base.taskexecutor.u.Z(r2);
        return;
    }

    public void i(float r1) {
        this.r = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.g = r4;
        if ((r4 instanceof com.yy.framework.core.ui.dialog.frame.YYDialog.b) == false) goto L8;
        ((com.yy.framework.core.ui.dialog.frame.YYDialog.b) r4).setDialogID(getId());
    L8:
        if (this.b == false) goto L10;
    L22:
        r4.setCancelable(this.b);
        r4.setCanceledOnTouchOutside(this.c);
        r4.setContentView(R.layout.layout_progress_dialog);
        this.j = (TextView) r4.findViewById(R.id.tv_tip);
        if (this.r == (-10.0f)) goto L25;
        r4.getWindow().setDimAmount(this.r);
    L25:
        this.l = (ProgressBar) r4.findViewById(R.id.loading_progress);
        this.m = (YYLinearLayout) r4.findViewById(R.id.loading_container_bg);
        this.k = (SVGAImageView) r4.findViewById(R.id.svga_loading);
        if (TextUtils.isEmpty(this.a) == true) goto L28;
        this.k.setVisibility(8);
        this.j.setVisibility(0);
        this.l.setVisibility(0);
        this.m.setBackgroundResource(R.drawable.bg_loading_have_text);
        this.j.setText(this.a);
    L30:
        if (com.yy.base.g.f == false) goto L33;
        DialogInterface.OnDismissListener r0 = new d(this);
    L32:
        r4.setOnDismissListener(r0);
    L36:
        DialogInterface.OnCancelListener r1 = this.f;
        if (r1 == null) goto L40;
        r4.setOnCancelListener(r1);
        return;
    L40:
        return;
    L33:
        r0 = this.d;
        if (r0 == null) goto L36;
    L28:
        this.k.setVisibility(0);
        this.j.setVisibility(8);
        this.l.setVisibility(8);
        this.m.setBackgroundToNull();
        com.yy.base.logger.m.l("ProgressDialog", "start load svga!", new Object[0]);
        com.yy.framework.core.ui.svga.i.l(this.k, "loading.svga", new b(this));
        this.k.addOnAttachStateChangeListener(new c(this));
        goto L30
    L10:
        if (TextUtils.isEmpty(this.a) == false) goto L22;
        if (com.yy.base.env.l.E() == false) goto L15;
        this.q = new RuntimeException("Debug包，监控dialog不能消失的情况");
    L15:
        if (com.yy.base.env.l.E() == false) goto L22;
        if (this.p == false) goto L22;
        this.n = System.currentTimeMillis();
        Runnable r2 = this.o;
        if (r2 == null) goto L21;
        com.yy.base.taskexecutor.u.Y(r2);
    L21:
        a r3 = new a(this, r4);
        this.o = r3;
        com.yy.base.taskexecutor.u.X(r3, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        goto L22
    }

    public void j(int r4) {
        Dialog r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == true) goto L7;
        return;
    L7:
        if (this.h <= 0) goto L14;
        TextView r1 = this.j;
        if (r1 == null) goto L15;
        r1.setText(this.i + ((r4 * 100) / this.h) + "%");
        return;
    L15:
        return;
    }
}
