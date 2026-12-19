package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a0;
import androidx.lifecycle.f0;
import androidx.lifecycle.h0;
import androidx.lifecycle.i0;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: loaded from: classes.dex */
class w implements androidx.lifecycle.i, androidx.savedstate.b, i0 {
    private final Fragment a;
    private final h0 b;
    private f0.b c;
    private androidx.lifecycle.o d;
    private androidx.savedstate.a f;

    w(@NonNull Fragment r1, @NonNull h0 r2) {
        this.a = r1;
        this.b = r2;
    }

    void a(@NonNull Lifecycle.Event r2) {
        this.d.h(r2);
    }

    void b() {
        if (this.d != null) goto L6;
        this.d = new androidx.lifecycle.o(this);
        this.f = androidx.savedstate.a.a(this);
        return;
    }

    boolean c() {
        if (this.d == null) goto L5;
        return true;
    L5:
        return false;
    }

    void d(@Nullable Bundle r2) {
        this.f.c(r2);
    }

    void e(@NonNull Bundle r2) {
        this.f.d(r2);
    }

    void f(@NonNull Lifecycle.State r2) {
        this.d.o(r2);
    }

    @Override // androidx.lifecycle.i
    @NonNull
    public f0.b getDefaultViewModelProviderFactory() {
        f0.b r0 = this.a.getDefaultViewModelProviderFactory();
        if (r0.equals(this.a.mDefaultFactory) == true) goto L7;
        this.c = r0;
        return r0;
    L7:
        if (this.c != null) goto L17;
        Application r1 = null;
        Context r2 = this.a.requireContext().getApplicationContext();
    L10:
        if ((r2 instanceof ContextWrapper) == false) goto L15;
        if ((r2 instanceof Application) == true) goto L13;
        r2 = ((ContextWrapper) r2).getBaseContext();
        goto L10
    L13:
        r1 = (Application) r2;
    L15:
        this.c = new a0(r1, this, this.a.getArguments());
    L17:
        return this.c;
    }

    @Override // androidx.lifecycle.n
    @NonNull
    public Lifecycle getLifecycle() {
        b();
        return this.d;
    }

    @Override // androidx.savedstate.b
    @NonNull
    public SavedStateRegistry getSavedStateRegistry() {
        b();
        return this.f.b();
    }

    @Override // androidx.lifecycle.i0
    @NonNull
    public h0 getViewModelStore() {
        b();
        return this.b;
    }
}
