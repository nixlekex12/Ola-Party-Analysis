package androidx.tracing;

import android.os.Trace;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
final class c {
    public static void a(@NonNull String r0) {
        Trace.beginSection(r0);
    }

    public static void b() {
        Trace.endSection();
    }
}
