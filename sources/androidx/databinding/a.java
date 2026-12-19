package androidx.databinding;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class a implements j {
    private transient o mCallbacks;

    public a() {
    }

    @Override // androidx.databinding.j
    public void addOnPropertyChangedCallback(@NonNull j.a r2) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.mCallbacks != null) goto L6;
        this.mCallbacks = new o();     // Catch: Throwable -> L9
    L6:
        monitor-exit(this);     // Catch: Throwable -> L9
        this.mCallbacks.b(r2);
    }

    public void notifyChange() {
        monitor-enter(this);
        o r0 = this.mCallbacks;     // Catch: Throwable -> L10
        if (r0 != null) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L7:
        monitor-exit(this);     // Catch: Throwable -> L10
        r0.f(this, 0, null);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void notifyPropertyChanged(int r3) {
        monitor-enter(this);
        o r0 = this.mCallbacks;     // Catch: Throwable -> L10
        if (r0 != null) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L7:
        monitor-exit(this);     // Catch: Throwable -> L10
        r0.f(this, r3, null);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.j
    public void removeOnPropertyChangedCallback(@NonNull j.a r2) {
        monitor-enter(this);
        o r0 = this.mCallbacks;     // Catch: Throwable -> L10
        if (r0 != null) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L7:
        monitor-exit(this);     // Catch: Throwable -> L10
        r0.k(r2);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
