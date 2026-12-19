package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@WorkerThread
public interface zacs {
    void zae(ConnectionResult r1);

    void zaf(@Nullable IAccountAccessor r1, @Nullable Set r2);
}
