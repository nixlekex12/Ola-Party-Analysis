package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.j;
import androidx.work.k;
import androidx.work.p;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class DiagnosticsReceiver extends BroadcastReceiver {
    private static final String a = null;

    static {
        a = j.f("DiagnosticsRcvr");
    }

    public DiagnosticsReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context r5, @Nullable Intent r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        j.c().a(a, "Requesting diagnostics", new Throwable[0]);
        p.d(r5).b(k.d(DiagnosticsWorker.class));     // Catch: IllegalStateException -> L7
        return;
    L7:
        e = move-exception;
        j.c().b(a, "WorkManager is not initialized", new Throwable[]{e});
    }
}
