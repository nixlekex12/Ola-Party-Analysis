package com.vk.sdk.dialogs;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(11)
public class e extends DialogFragment implements VKShareDialogDelegate.f {
    private VKShareDialogDelegate a;

    @SuppressLint({"ValidFragment"})
    e(d r4) {
        VKShareDialogDelegate r0 = new VKShareDialogDelegate(this);
        this.a = r0;
        r0.r(r4.c);
        this.a.v(r4.e);
        String r1 = r4.a;
        if (r1 == null) goto L7;
        String r2 = r4.b;
        if (r2 == null) goto L7;
        this.a.s(r1, r2);
    L7:
        this.a.w(r4.d);
        this.a.u(r4.f);
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface r2) {
        super.onCancel(r2);
        this.a.m(r2);
    }

    @Override // android.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle r2) {
        return this.a.n(r2);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle r2) {
        super.onSaveInstanceState(r2);
        this.a.o(r2);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    @SuppressLint({"NewApi"})
    public void onStart() {
        super.onStart();
        this.a.p();
    }
}
