package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class k implements Runnable {
    private androidx.work.impl.j a;
    private String b;
    private WorkerParameters.a c;

    public k(androidx.work.impl.j r1, String r2, WorkerParameters.a r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.m().k(this.b, this.c);
    }
}
