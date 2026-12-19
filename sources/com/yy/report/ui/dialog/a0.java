package com.yy.report.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.live.party.R;

/* JADX INFO: loaded from: classes10.dex */
public class a0 implements com.yy.framework.core.ui.dialog.frame.f {
    private View a;
    private Runnable b;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a0 b;

        a(a0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.cancel();
        }
    }

    class b implements DialogInterface.OnCancelListener {
        final /* synthetic */ a0 a;

        b(a0 r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            if (a0.a(this.a) == null) goto L6;
            com.yy.base.taskexecutor.u.Y(a0.a(this.a));
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a0 b;

        c(a0 r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("ReportThanksDialog", "autoCancelRunnable runnable", new Object[0]);
            if (this.a.isShowing() == false) goto L6;
            com.yy.base.logger.m.l("ReportThanksDialog", "dialog isShowing cancel", new Object[0]);
            this.a.cancel();
            a0.b(this.b, null);
            return;
        }
    }

    public a0() {
    }

    static /* synthetic */ Runnable a(a0 r0) {
        return r0.b;
    }

    static /* synthetic */ Runnable b(a0 r0, Runnable r1) {
        r0.b = r1;
        return r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.j;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r3) {
        Window r0 = r3.getWindow();
        r3.setCancelable(true);
        r3.setCanceledOnTouchOutside(true);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.report_thanks_dialog);
        View r1 = r0.findViewById(R.id.report_thanks_ok);
        this.a = r1;
        r1.setOnClickListener(new a(this, r3));
        r3.setOnCancelListener(new b(this));
        if (this.b != null) goto L8;
        this.b = new c(this, r3);
    L8:
        com.yy.base.taskexecutor.u.X(this.b, 10000);
    }
}
