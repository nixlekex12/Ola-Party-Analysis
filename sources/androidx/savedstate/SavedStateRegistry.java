package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class SavedStateRegistry {
    private androidx.arch.core.internal.b<String, b> a;

    @Nullable
    private Bundle b;
    private boolean c;
    private Recreator.a d;
    boolean e;

    public interface a {
        void a(@NonNull androidx.savedstate.b r1);
    }

    public interface b {
        @NonNull
        Bundle a();
    }

    SavedStateRegistry() {
        this.a = new androidx.arch.core.internal.b();
        this.e = true;
    }

    @Nullable
    @MainThread
    public Bundle a(@NonNull String r4) {
        if (this.c == false) goto L12;
        Bundle r0 = this.b;
        if (r0 == null) goto L10;
        Bundle r1 = r0.getBundle(r4);
        this.b.remove(r4);
        if (this.b.isEmpty() == false) goto L9;
        this.b = null;
    L9:
        return r1;
    L10:
        return null;
    L12:
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    @MainThread
    void b(@NonNull Lifecycle r2, @Nullable Bundle r3) {
        if (this.c == true) goto L9;
        if (r3 == null) goto L6;
        this.b = r3.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
    L6:
        r2.a(new AnonymousClass1(this));
        this.c = true;
        return;
    L9:
        throw new IllegalStateException("SavedStateRegistry was already restored.");
    }

    @MainThread
    void c(@NonNull Bundle r5) {
        Bundle r0 = new Bundle();
        Bundle r1 = this.b;
        if (r1 == null) goto L5;
        r0.putAll(r1);
    L5:
        androidx.arch.core.internal.b<String, b>.d r2 = this.a.c();
    L7:
        if (r2.hasNext() == false) goto L9;
        Map.Entry r3 = r2.next();
        r0.putBundle((String) r3.getKey(), ((b) r3.getValue()).a());
        goto L7
    L9:
        r5.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", r0);
    }

    @MainThread
    public void d(@NonNull String r2, @NonNull b r3) {
        if (this.a.f(r2, r3) != null) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
    }

    @MainThread
    public void e(@NonNull Class<? extends a> r5) {
        if (this.e == false) goto L15;
        if (this.d != null) goto L16;
        this.d = new Recreator.a(this);
    L16:
        r5.getDeclaredConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L11
        this.d.b(r5.getName());
        return;
    L11:
        e = move-exception;
        throw new IllegalArgumentException("Class" + r5.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
    L15:
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }
}
