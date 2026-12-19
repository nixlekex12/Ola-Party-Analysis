package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import androidx.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class zao implements Runnable {
    final /* synthetic */ zap zaa;
    private final zam zab;

    zao(zap r1, zam r2) {
        this.zaa = r1;
        this.zab = r2;
    }

    @Override // java.lang.Runnable
    @MainThread
    public final void run() {
        if (this.zaa.zaa == true) goto L5;
        return;
    L5:
        ConnectionResult r0 = this.zab.zab();
        if (r0.hasResolution() == false) goto L9;
        zap r1 = this.zaa;
        r1.mLifecycleFragment.startActivityForResult(GoogleApiActivity.zaa(r1.getActivity(), (PendingIntent) Preconditions.checkNotNull(r0.getResolution()), this.zab.zaa(), false), 1);
        return;
    L9:
        zap r2 = this.zaa;
        if (r2.zac.getErrorResolutionIntent(r2.getActivity(), r0.getErrorCode(), null) == null) goto L14;
        zap r3 = this.zaa;
        r3.zac.zag(r3.getActivity(), this.zaa.mLifecycleFragment, r0.getErrorCode(), 2, this.zaa);
        return;
    L14:
        if (r0.getErrorCode() != 18) goto L17;
        zap r4 = this.zaa;
        Dialog r5 = r4.zac.zab(r4.getActivity(), this.zaa);
        zap r6 = this.zaa;
        r6.zac.zac(r6.getActivity().getApplicationContext(), new zan(this, r5));
        return;
    L17:
        zap.zaf(this.zaa, r0, this.zab.zaa());
    }
}
