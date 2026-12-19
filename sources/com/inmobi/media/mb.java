package com.inmobi.media;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class mb implements g0<Boolean> {

    @NotNull
    public final AdQualityResult a;

    public mb(@NotNull AdQualityResult r2) {
        Intrinsics.checkNotNullParameter(r2, "result");
        this.a = r2;
    }

    @Override // com.inmobi.media.g0
    public Boolean a() {
        d0 r1 = c0.a.b();     // Catch: SQLiteException -> L8
        AdQualityResult r2 = this.a;     // Catch: SQLiteException -> L8
        r1.getClass();     // Catch: SQLiteException -> L8
        Intrinsics.checkNotNullParameter(r2, "result");     // Catch: SQLiteException -> L8
        Log.i("AdQualityDao", "queueing");     // Catch: SQLiteException -> L8
        r1.a(r2);     // Catch: SQLiteException -> L8
        d0.a r3 = r1.b;     // Catch: SQLiteException -> L8
        if (r3 == null) goto L7;
        Log.i("AdQualityDao", "sending callback - queued");     // Catch: SQLiteException -> L8
        r3.a();     // Catch: SQLiteException -> L8
    L7:
        boolean r0 = true;
    L11:
        return Boolean.valueOf(r0);
    L8:
        e = move-exception;
        h0.a("QueueProcess", "failed to queue the result", e);
        r0 = false;
        goto L11
    }
}
