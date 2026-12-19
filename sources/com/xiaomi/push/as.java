package com.xiaomi.push;

import android.util.Log;
import android.util.Pair;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
class as implements Runnable {
    final /* synthetic */ ar a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f107a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Throwable f108a;

    as(ar r1, String r2, Throwable r3) {
        this.a = r1;
        this.f107a = r2;
        this.f108a = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        ar.m274a().add(new Pair(String.format("%1$s %2$s %3$s ", new Object[]{ar.a().format(new Date()), ar.a(this.a), this.f107a}), this.f108a));
        if (ar.m274a().size() <= 20000) goto L21;
        int r0 = (ar.m274a().size() - 20000) + 50;
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L10;
        if (ar.m274a().size() <= 0) goto L9;
        ar.m274a().remove(0);     // Catch: IndexOutOfBoundsException -> L20
    L9:
        r1 = r1 + 1;
        goto L5
    L10:
        ar.m274a().add(new Pair(String.format("%1$s %2$s %3$s ", new Object[]{ar.a().format(new Date()), ar.a(this.a), "flush " + r0 + " lines logs."}), null));
    L21:
    L17:
        e = move-exception;
        Log.e(ar.a(this.a), "", e);
        return;
    L12:
        if (i.d() == true) goto L15;
        Log.w(ar.a(this.a), "SDCard is unavailable.");     // Catch: Exception -> L17
        return;
    L15:
        ar.m276a(this.a);     // Catch: Exception -> L17
    }
}
