package com.huawei.hms.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractDialog {
    public Activity a;
    public AlertDialog b;
    public Callback c;

    public interface Callback {
        void onCancel(AbstractDialog r1);

        void onDoWork(AbstractDialog r1);
    }

    public class a implements DialogInterface.OnClickListener {
        public final /* synthetic */ AbstractDialog a;

        public a(AbstractDialog r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            this.a.fireDoWork();
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ AbstractDialog a;

        public b(AbstractDialog r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            this.a.cancel();
        }
    }

    public class c implements DialogInterface.OnCancelListener {
        public final /* synthetic */ AbstractDialog a;

        public c(AbstractDialog r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            this.a.fireCancel();
        }
    }

    public class d implements DialogInterface.OnKeyListener {
        public final /* synthetic */ AbstractDialog a;

        public d(AbstractDialog r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface r1, int r2, KeyEvent r3) {
            if (4 == r2) goto L5;
            return false;
        L5:
            if (r3.getAction() != 1) goto L10;
            this.a.cancel();
            return true;
        L10:
            return false;
        }
    }

    public AbstractDialog() {
    }

    public static int a(Context r2) {
        if (r2 != null) goto L6;
        return 0;
    L6:
        return r2.getResources().getIdentifier("androidhwext:style/Theme.Emui", null, null);
    }

    public void cancel() {
        AlertDialog r0 = this.b;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    public void dismiss() {
        AlertDialog r0 = this.b;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    public void fireCancel() {
        Callback r0 = this.c;
        if (r0 == null) goto L6;
        r0.onCancel(this);
        return;
    }

    public void fireDoWork() {
        Callback r0 = this.c;
        if (r0 == null) goto L6;
        r0.onDoWork(this);
        return;
    }

    public Activity getActivity() {
        return this.a;
    }

    public int getDialogThemeId() {
        if (a(this.a) == 0) goto L6;
        return 0;
    L6:
        return 3;
    }

    public AlertDialog onCreateDialog(Activity r4) {
        AlertDialog.Builder r0 = new AlertDialog.Builder(getActivity(), getDialogThemeId());
        String r1 = onGetTitleString(r4);
        if (r1 == null) goto L5;
        r0.setTitle(r1);
    L5:
        String r2 = onGetMessageString(r4);
        if (r2 == null) goto L8;
        r0.setMessage(r2);
    L8:
        String r3 = onGetPositiveButtonString(r4);
        if (r3 == null) goto L11;
        r0.setPositiveButton(r3, new a(this));
    L11:
        String r5 = onGetNegativeButtonString(r4);
        if (r5 == null) goto L15;
        r0.setNegativeButton(r5, new b(this));
    L15:
        return r0.create();
    }

    public abstract String onGetMessageString(Context r1);

    public abstract String onGetNegativeButtonString(Context r1);

    public abstract String onGetPositiveButtonString(Context r1);

    public abstract String onGetTitleString(Context r1);

    public void setMessage(CharSequence r2) {
        AlertDialog r0 = this.b;
        if (r0 == null) goto L6;
        r0.setMessage(r2);
        return;
    }

    public void setTitle(CharSequence r2) {
        AlertDialog r0 = this.b;
        if (r0 == null) goto L6;
        r0.setTitle(r2);
        return;
    }

    public void show(Activity r1, Callback r2) {
        this.a = r1;
        this.c = r2;
        if (r1 != null) goto L5;
    L9:
        HMSLog.e("AbstractDialog", "In show, The activity is null or finishing.");
        return;
    L5:
        if (r1.isFinishing() == true) goto L9;
        AlertDialog r3 = onCreateDialog(this.a);
        this.b = r3;
        r3.setCanceledOnTouchOutside(false);
        this.b.setOnCancelListener(new c(this));
        this.b.setOnKeyListener(new d(this));
        this.b.show();
    }
}
