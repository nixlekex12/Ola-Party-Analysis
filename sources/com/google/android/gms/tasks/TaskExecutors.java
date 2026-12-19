package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class TaskExecutors {

    @NonNull
    public static final Executor MAIN_THREAD = null;
    static final Executor zza = null;

    static {
        MAIN_THREAD = new zzu();
        zza = new zzt();
    }

    private TaskExecutors() {
    }
}
