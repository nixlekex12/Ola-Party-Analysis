package androidx.savedstate;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final b a;
    private final SavedStateRegistry b;

    private a(b r1) {
        this.a = r1;
        this.b = new SavedStateRegistry();
    }

    @NonNull
    public static a a(@NonNull b r1) {
        return new a(r1);
    }

    @NonNull
    public SavedStateRegistry b() {
        return this.b;
    }

    @MainThread
    public void c(@Nullable Bundle r4) {
        Lifecycle r0 = this.a.getLifecycle();
        if (r0.b() != Lifecycle.State.INITIALIZED) goto L7;
        r0.a(new Recreator(this.a));
        this.b.b(r0, r4);
        return;
    L7:
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    @MainThread
    public void d(@NonNull Bundle r2) {
        this.b.c(r2);
    }
}
