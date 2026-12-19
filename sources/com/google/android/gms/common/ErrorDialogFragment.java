package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class ErrorDialogFragment extends DialogFragment {
    private Dialog zaa;
    private DialogInterface.OnCancelListener zab;

    @Nullable
    private Dialog zac;

    public ErrorDialogFragment() {
    }

    @NonNull
    public static ErrorDialogFragment newInstance(@NonNull Dialog r1) {
        return newInstance(r1, null);
    }

    @NonNull
    public static ErrorDialogFragment newInstance(@NonNull Dialog r2, @Nullable DialogInterface.OnCancelListener r3) {
        ErrorDialogFragment r0 = new ErrorDialogFragment();
        Dialog r4 = (Dialog) Preconditions.checkNotNull(r2, "Cannot display null dialog");
        r4.setOnCancelListener(null);
        r4.setOnDismissListener(null);
        r0.zaa = r4;
        if (r3 == null) goto L5;
        r0.zab = r3;
    L5:
        return r0;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface r2) {
        DialogInterface.OnCancelListener r0 = this.zab;
        if (r0 == null) goto L6;
        r0.onCancel(r2);
        return;
    }

    @Override // android.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle r2) {
        Dialog r3 = this.zaa;
        if (r3 != null) goto L9;
        setShowsDialog(false);
        if (this.zac != null) goto L8;
        this.zac = new AlertDialog.Builder((Context) Preconditions.checkNotNull(getActivity())).create();
    L8:
        return this.zac;
    L9:
        return r3;
    }

    @Override // android.app.DialogFragment
    public void show(@NonNull FragmentManager r1, @Nullable String r2) {
        super.show(r1, r2);
    }
}
