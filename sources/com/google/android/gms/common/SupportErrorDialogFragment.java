package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.c;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class SupportErrorDialogFragment extends c {
    private Dialog zaa;
    private DialogInterface.OnCancelListener zab;

    @Nullable
    private Dialog zac;

    public SupportErrorDialogFragment() {
    }

    @NonNull
    public static SupportErrorDialogFragment newInstance(@NonNull Dialog r1) {
        return newInstance(r1, null);
    }

    @NonNull
    public static SupportErrorDialogFragment newInstance(@NonNull Dialog r2, @Nullable DialogInterface.OnCancelListener r3) {
        SupportErrorDialogFragment r0 = new SupportErrorDialogFragment();
        Dialog r4 = (Dialog) Preconditions.checkNotNull(r2, "Cannot display null dialog");
        r4.setOnCancelListener(null);
        r4.setOnDismissListener(null);
        r0.zaa = r4;
        if (r3 == null) goto L5;
        r0.zab = r3;
    L5:
        return r0;
    }

    @Override // androidx.fragment.app.c, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface r2) {
        DialogInterface.OnCancelListener r0 = this.zab;
        if (r0 == null) goto L6;
        r0.onCancel(r2);
        return;
    }

    @Override // androidx.fragment.app.c
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle r2) {
        Dialog r3 = this.zaa;
        if (r3 != null) goto L9;
        setShowsDialog(false);
        if (this.zac != null) goto L8;
        this.zac = new AlertDialog.Builder((Context) Preconditions.checkNotNull(getContext())).create();
    L8:
        return this.zac;
    L9:
        return r3;
    }

    @Override // androidx.fragment.app.c
    public void show(@NonNull FragmentManager r1, @Nullable String r2) {
        super.show(r1, r2);
    }
}
