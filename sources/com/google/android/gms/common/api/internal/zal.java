package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import androidx.collection.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zal {
    private final a zaa;
    private final a zab;
    private final TaskCompletionSource zac;
    private int zad;
    private boolean zae;

    public zal(Iterable r4) {
        this.zab = new a();
        this.zac = new TaskCompletionSource();
        this.zae = false;
        this.zaa = new a();
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        HasApiKey r0 = (HasApiKey) r5.next();
        this.zaa.put(r0.getApiKey(), null);
        goto L4
    L6:
        this.zad = this.zaa.keySet().size();
    }

    public final Task zaa() {
        return this.zac.getTask();
    }

    public final Set zab() {
        return this.zaa.keySet();
    }

    public final void zac(ApiKey r2, ConnectionResult r3, @Nullable String r4) {
        this.zaa.put(r2, r3);
        this.zab.put(r2, r4);
        this.zad--;
        if (r3.isSuccess() == true) goto L6;
        this.zae = true;
    L6:
        if (this.zad == 0) goto L8;
        return;
    L8:
        if (this.zae == false) goto L11;
        this.zac.setException(new AvailabilityException(this.zaa));
        return;
    L11:
        this.zac.setResult(this.zab);
    }
}
