package androidx.arch.core.executor;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ Handler a(Looper r0) {
        return Handler.createAsync(r0);
    }
}
