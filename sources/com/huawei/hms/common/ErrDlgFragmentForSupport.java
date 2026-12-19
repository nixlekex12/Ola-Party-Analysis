package com.huawei.hms.common;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.os.Bundle;
import com.huawei.hms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class ErrDlgFragmentForSupport extends DialogFragment {
    private DialogInterface.OnCancelListener listener;
    private Dialog log;

    public ErrDlgFragmentForSupport() {
        this.log = null;
        this.listener = null;
    }

    public static ErrDlgFragmentForSupport newInstance(Dialog r1) {
        return newInstance(r1, null);
    }

    public static ErrDlgFragmentForSupport newInstance(Dialog r2, DialogInterface.OnCancelListener r3) {
        Preconditions.checkNotNull(r2, "Dialog cannot be null!");
        ErrDlgFragmentForSupport r0 = new ErrDlgFragmentForSupport();
        r0.log = r2;
        r2.setOnCancelListener(null);
        r0.log.setOnDismissListener(null);
        r0.listener = r3;
        return r0;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface r2) {
        DialogInterface.OnCancelListener r0 = this.listener;
        if (r0 == null) goto L6;
        r0.onCancel(r2);
        return;
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle r1) {
        if (this.log != null) goto L6;
        setShowsDialog(false);
    L6:
        return this.log;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager r2, String r3) {
        Preconditions.checkNotNull(r2, "FragmentManager cannot be null!");
        super.show(r2, r3);
    }
}
