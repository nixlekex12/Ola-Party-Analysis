package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zaad {
    private final Map zaa;
    private final Map zab;

    public zaad() {
        this.zaa = Collections.synchronizedMap(new WeakHashMap());
        this.zab = Collections.synchronizedMap(new WeakHashMap());
    }

    static /* bridge */ /* synthetic */ Map zaa(zaad r0) {
        return r0.zaa;
    }

    static /* bridge */ /* synthetic */ Map zab(zaad r0) {
        return r0.zab;
    }

    private final void zah(boolean r5, Status r6) {
        Map r0 = this.zaa;
        monitor-enter(r0);
        HashMap r1 = new HashMap(this.zaa);     // Catch: Throwable -> L30
        monitor-exit(r0);     // Catch: Throwable -> L30
        Map r2 = this.zab;
        monitor-enter(r2);
        HashMap r3 = new HashMap(this.zab);     // Catch: Throwable -> L27
        monitor-exit(r2);     // Catch: Throwable -> L27
        Iterator r4 = r1.entrySet().iterator();
    L12:
        if (r4.hasNext() == false) goto L18;
        Map.Entry r7 = (Map.Entry) r4.next();
        if (r5 == true) goto L17;
        if (((Boolean) r7.getValue()).booleanValue() == false) goto L12;
    L17:
        ((BasePendingResult) r7.getKey()).forceFailureUnlessReady(r6);
        goto L12
    L18:
        Iterator r8 = r3.entrySet().iterator();
    L20:
        if (r8.hasNext() == false) goto L26;
        Map.Entry r9 = (Map.Entry) r8.next();
        if (r5 == true) goto L25;
        if (((Boolean) r9.getValue()).booleanValue() == false) goto L20;
    L25:
        ((TaskCompletionSource) r9.getKey()).trySetException(new ApiException(r6));
        goto L20
    L26:
        return;
    L27:
        th = move-exception;
        throw th;
    L30:
        th = move-exception;
        throw th;
    }

    final void zac(BasePendingResult r2, boolean r3) {
        this.zaa.put(r2, Boolean.valueOf(r3));
        r2.addStatusListener(new zaab(this, r2));
    }

    final void zad(TaskCompletionSource r2, boolean r3) {
        this.zab.put(r2, Boolean.valueOf(r3));
        r2.getTask().addOnCompleteListener(new zaac(this, r2));
    }

    final void zae(int r4, @Nullable String r5) {
        StringBuilder r0 = new StringBuilder("The connection to Google Play services was lost");
        if (r4 != 1) goto L7;
        String r6 = " due to service disconnection.";
    L5:
        r0.append(r6);
    L9:
        if (r5 == null) goto L11;
        r0.append(" Last reason for disconnect: ");
        r0.append(r5);
    L11:
        zah(true, new Status(20, r0.toString()));
        return;
    L7:
        if (r4 != 3) goto L9;
        r6 = " due to dead object exception.";
        goto L5
    }

    public final void zaf() {
        zah(false, GoogleApiManager.zaa);
    }

    final boolean zag() {
        if (this.zaa.isEmpty() == true) goto L5;
        return true;
    L5:
        if (this.zab.isEmpty() == false) goto L11;
        return false;
    L11:
        return true;
    }
}
