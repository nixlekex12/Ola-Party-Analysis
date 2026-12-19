package androidx.lifecycle;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements l {
    private final Object a;
    private final b.a b;

    ReflectiveGenericLifecycleObserver(Object r2) {
        this.a = r2;
        this.b = b.c.c(r2.getClass());
    }

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NonNull n r3, @NonNull Lifecycle.Event r4) {
        this.b.a(r3, r4, this.a);
    }
}
