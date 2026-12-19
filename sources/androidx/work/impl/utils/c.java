package androidx.work.impl.utils;

import android.app.ActivityManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ List a(ActivityManager r0, String r1, int r2, int r3) {
        return r0.getHistoricalProcessExitReasons(r1, r2, r3);
    }
}
