package com.apm.insight.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.runtime.p;

/* JADX INFO: loaded from: classes.dex */
public class a implements ICrashCallback {
    private static volatile a d;
    private volatile String a;
    private volatile b b;
    private volatile c c;
    private volatile boolean e;

    private a() {
    }

    public static a a() {
        if (d != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        d = new a();     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    public void a(CrashType r1, long r2, String r4) {
    }

    public void a(String r1) {
    }

    public void a(String r1, b r2, c r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        if (this.e == true) goto L6;
        this.e = true;
        p.b().a(new AnonymousClass1(this));
        return;
    }

    public void b() {
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(@NonNull CrashType r1, @Nullable String r2, @Nullable Thread r3) {
        r1.equals(CrashType.NATIVE);
    }
}
