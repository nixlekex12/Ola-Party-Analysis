package androidx.activity;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private CopyOnWriteArrayList<a> mCancellables;
    private boolean mEnabled;

    public b(boolean r2) {
        this.mCancellables = new CopyOnWriteArrayList();
        this.mEnabled = r2;
    }

    void addCancellable(@NonNull a r2) {
        this.mCancellables.add(r2);
    }

    @MainThread
    public abstract void handleOnBackPressed();

    @MainThread
    public final boolean isEnabled() {
        return this.mEnabled;
    }

    @MainThread
    public final void remove() {
        Iterator<a> r0 = this.mCancellables.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().cancel();
        goto L4
    }

    void removeCancellable(@NonNull a r2) {
        this.mCancellables.remove(r2);
    }

    @MainThread
    public final void setEnabled(boolean r1) {
        this.mEnabled = r1;
    }
}
