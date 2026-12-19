package com.applovin.exoplayer2.common.base;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class d extends Optional {
    private final Object a;

    d(Object r1) {
        this.a = r1;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Set asSet() {
        return Collections.singleton(this.a);
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public boolean equals(Object r2) {
        if ((r2 instanceof d) == true) goto L5;
        return false;
    L5:
        return this.a.equals(((d) r2).a);
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Object get() {
        return this.a;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public boolean isPresent() {
        return true;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Optional or(Optional r1) {
        Preconditions.checkNotNull(r1);
        return this;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Object or(Supplier r1) {
        Preconditions.checkNotNull(r1);
        return this.a;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Object or(Object r2) {
        Preconditions.checkNotNull(r2, "use Optional.orNull() instead of Optional.or(null)");
        return this.a;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Object orNull() {
        return this.a;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public String toString() {
        return "Optional.of(" + this.a + ")";
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Optional transform(Function r3) {
        return new d(Preconditions.checkNotNull(r3.apply(this.a), "the Function passed to Optional.transform() must not return null."));
    }
}
