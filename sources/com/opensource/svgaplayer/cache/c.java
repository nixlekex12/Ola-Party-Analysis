package com.opensource.svgaplayer.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class c extends b<a, f<?>> implements d {
    private d.a e;

    public c(long r1) {
        super(r1);
    }

    @Override // com.opensource.svgaplayer.cache.d
    public void c() {
        l(g() / 2);
    }

    @Override // com.opensource.svgaplayer.cache.d
    public void d(@NonNull d.a r1) {
        this.e = r1;
    }

    @Override // com.opensource.svgaplayer.cache.d
    @Nullable
    public /* bridge */ /* synthetic */ f e(@NonNull a r1, @Nullable f r2) {
        return (f) super.j(r1, r2);
    }

    @Override // com.opensource.svgaplayer.cache.d
    @Nullable
    public /* bridge */ /* synthetic */ f f(@NonNull a r1) {
        return (f) super.k(r1);
    }

    @Override // com.opensource.svgaplayer.cache.b
    protected /* bridge */ /* synthetic */ int h(@Nullable f<?> r1) {
        return m(r1);
    }

    @Override // com.opensource.svgaplayer.cache.b
    protected /* bridge */ /* synthetic */ void i(@NonNull a r1, @Nullable f<?> r2) {
        n(r1, r2);
    }

    protected int m(@Nullable f<?> r1) {
        if (r1 != null) goto L6;
        return super.h(null);
    L6:
        return r1.getSize();
    }

    protected void n(@NonNull a r1, @Nullable f<?> r2) {
        d.a r3 = this.e;
        if (r3 == null) goto L7;
        if (r2 == null) goto L8;
        r3.a(r2);
        return;
    L8:
        return;
    }
}
