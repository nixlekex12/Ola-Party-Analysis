package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements androidx.startup.b<p> {
    private static final String a = null;

    static {
        a = j.f("WrkMgrInitializer");
    }

    public WorkManagerInitializer() {
    }

    @NonNull
    public p a(@NonNull Context r5) {
        j.c().a(a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        p.e(r5, new a.b().a());
        return p.d(r5);
    }

    @Override // androidx.startup.b
    @NonNull
    public /* bridge */ /* synthetic */ p create(@NonNull Context r1) {
        return a(r1);
    }

    @Override // androidx.startup.b
    @NonNull
    public List<Class<? extends androidx.startup.b<?>>> dependencies() {
        return Collections.emptyList();
    }
}
