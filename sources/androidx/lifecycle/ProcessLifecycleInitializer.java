package androidx.lifecycle;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements androidx.startup.b<n> {
    public ProcessLifecycleInitializer() {
    }

    @NonNull
    public n a(@NonNull Context r1) {
        k.a(r1);
        w.i(r1);
        return w.h();
    }

    @Override // androidx.startup.b
    @NonNull
    public /* bridge */ /* synthetic */ n create(@NonNull Context r1) {
        return a(r1);
    }

    @Override // androidx.startup.b
    @NonNull
    public List<Class<? extends androidx.startup.b<?>>> dependencies() {
        return Collections.emptyList();
    }
}
