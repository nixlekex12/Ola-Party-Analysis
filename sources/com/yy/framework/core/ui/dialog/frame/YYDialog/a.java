package com.yy.framework.core.ui.dialog.frame.YYDialog;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.utils.a0;

/* JADX INFO: loaded from: classes5.dex */
public class a extends AlertDialog {
    private DialogInterface.OnDismissListener a;
    private DialogInterface.OnCancelListener b;

    /* JADX INFO: renamed from: com.yy.framework.core.ui.dialog.frame.YYDialog.a$a, reason: collision with other inner class name */
    class DialogInterfaceOnCancelListenerC0856a implements DialogInterface.OnCancelListener {
        final /* synthetic */ DialogInterface.OnCancelListener a;
        final /* synthetic */ a b;

        DialogInterfaceOnCancelListenerC0856a(a r1, DialogInterface.OnCancelListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r2) {
            DialogInterface.OnCancelListener r0 = com.yy.framework.core.ui.dialog.frame.YYDialog.b.getGlobalListener();
            if (r0 == null) goto L5;
            r0.onCancel(r2);
        L5:
            DialogInterface.OnCancelListener r1 = this.a;
            if (r1 == null) goto L8;
            r1.onCancel(r2);
        L8:
            a.a(this.b, null);
        }
    }

    class b implements DialogInterface.OnDismissListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
        }
    }

    class c implements DialogInterface.OnCancelListener {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
        }
    }

    class d implements DialogInterface.OnDismissListener {
        final /* synthetic */ DialogInterface.OnDismissListener a;
        final /* synthetic */ a b;

        d(a r1, DialogInterface.OnDismissListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r2) {
            com.yy.framework.core.ui.dialog.frame.YYDialog.b.deleteShowDialog(this.b);
            if (com.yy.framework.core.ui.dialog.frame.YYDialog.b.getGlobalDismissListener() == null) goto L5;
            com.yy.framework.core.ui.dialog.frame.YYDialog.b.getGlobalDismissListener().onDismiss(r2);
        L5:
            DialogInterface.OnDismissListener r0 = this.a;
            if (r0 == null) goto L8;
            r0.onDismiss(r2);
        L8:
            a.b(this.b, null);
        }
    }

    public a(@NonNull Context r1) {
        super(r1);
        c();
    }

    public a(@NonNull Context r1, int r2) {
        super(r1, r2);
        c();
    }

    static /* bridge */ /* synthetic */ void a(a r0, DialogInterface.OnCancelListener r1) {
        r0.b = r1;
    }

    static /* bridge */ /* synthetic */ void b(a r0, DialogInterface.OnDismissListener r1) {
        r0.a = r1;
    }

    private void c() {
        if (getWindow() == null) goto L6;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setGravity(17);
        return;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View r0 = getCurrentFocus();
        if ((r0 instanceof EditText) == false) goto L5;
        a0.b(getContext(), r0);
    L5:
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(@Nullable DialogInterface.OnCancelListener r2) {
        this.b = r2;
        super.setOnCancelListener(new DialogInterfaceOnCancelListenerC0856a(this, r2));
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(@Nullable DialogInterface.OnDismissListener r2) {
        this.a = r2;
        super.setOnDismissListener(new d(this, r2));
    }

    @Override // android.app.Dialog
    public void show() {
        com.yy.framework.core.ui.dialog.frame.YYDialog.b.addShowDialog(this);
        if (this.a != null) goto L6;
        setOnDismissListener(new b(this));
    L6:
        if (this.b != null) goto L13;
        setOnCancelListener(new c(this));
    L13:
        super.show();     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        m.e("YYAlertDialog", e);
    }
}
