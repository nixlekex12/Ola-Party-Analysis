package dagger.internal;

/* JADX INFO: loaded from: classes10.dex */
public final class a<T> implements c<T> {
    private javax.inject.a<T> a;

    public a() {
    }

    public void a(javax.inject.a<T> r2) {
        if (r2 == null) goto L10;
        if (this.a != null) goto L8;
        this.a = r2;
        return;
    L8:
        throw new IllegalStateException();
    L10:
        throw new IllegalArgumentException();
    }

    @Override // javax.inject.a
    public T get() {
        javax.inject.a<T> r0 = this.a;
        if (r0 == null) goto L7;
        return r0.get();
    L7:
        throw new IllegalStateException();
    }
}
