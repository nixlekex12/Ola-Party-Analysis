package androidx.activity.result;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<I> {
    public b() {
    }

    @NonNull
    public abstract androidx.activity.result.contract.a<I, ?> a();

    public void b(@SuppressLint({"UnknownNullness"}) I r2) {
        c(r2, null);
    }

    public abstract void c(@SuppressLint({"UnknownNullness"}) I r1, @Nullable f r2);

    @MainThread
    public abstract void d();
}
