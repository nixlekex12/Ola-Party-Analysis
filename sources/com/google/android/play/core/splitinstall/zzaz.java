package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzaz extends zzbb {
    zzaz(zzbc r1, TaskCompletionSource r2) {
        super(r1, r2);
    }

    @Override // com.google.android.play.core.splitinstall.zzbb, com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzh(List r3) throws RemoteException {
        super.zzh(r3);
        ArrayList r0 = new ArrayList(r3.size());
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(SplitInstallSessionState.zzd((Bundle) r4.next()));
        goto L4
    L6:
        this.zza.trySetResult(r0);
    }
}
