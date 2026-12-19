package androidx.work.impl.workers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class CombineContinuationsWorker extends Worker {
    public CombineContinuationsWorker(@NonNull Context r1, @NonNull WorkerParameters r2) {
        super(r1, r2);
    }

    @Override // androidx.work.Worker
    @NonNull
    public ListenableWorker.a doWork() {
        return ListenableWorker.a.d(getInputData());
    }
}
