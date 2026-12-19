package androidx.lifecycle;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
class SingleGeneratedAdapterObserver implements l {
    private final h a;

    SingleGeneratedAdapterObserver(h r1) {
        this.a = r1;
    }

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NonNull n r4, @NonNull Lifecycle.Event r5) {
        this.a.a(r4, r5, false, null);
        this.a.a(r4, r5, true, null);
    }
}
