package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.n;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class a implements n {
    private final Handler a;

    public a() {
        this.a = androidx.core.os.d.a(Looper.getMainLooper());
    }

    @Override // androidx.work.n
    public void a(long r2, @NonNull Runnable r4) {
        this.a.postDelayed(r4, r2);
    }

    @Override // androidx.work.n
    public void cancel(@NonNull Runnable r2) {
        this.a.removeCallbacks(r2);
    }
}
