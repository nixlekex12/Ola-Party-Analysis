package com.huawei.hms.common;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.os.Bundle;
import com.huawei.hms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class ErrorDialogFragment extends DialogFragment {
    private DialogInterface.OnCancelListener myCancelLister;
    private Dialog myDialog;

    public ErrorDialogFragment() {
        this.myDialog = null;
        this.myCancelLister = null;
    }

    public static ErrorDialogFragment newInstance(Dialog r1) {
        return newInstance(r1, null);
    }

    public static ErrorDialogFragment newInstance(Dialog r2, DialogInterface.OnCancelListener r3) {
        Preconditions.checkNotNull(r2, "Dialog cannot be null!");
        ErrorDialogFragment r0 = new ErrorDialogFragment();
        r0.myDialog = r2;
        r2.setOnCancelListener(null);
        r0.myDialog.setOnDismissListener(null);
        if (r3 == null) goto L5;
        r0.myCancelLister = r3;
    L5:
        return r0;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface r2) {
        DialogInterface.OnCancelListener r0 = this.myCancelLister;
        if (r0 == null) goto L6;
        r0.onCancel(r2);
        return;
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle r1) {
        if (this.myDialog != null) goto L6;
        setShowsDialog(false);
    L6:
        return this.myDialog;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager r2, String r3) {
        Preconditions.checkNotNull(r2, "FragmentManager cannot be null!");
        super.show(r2, r3);
    }
}
