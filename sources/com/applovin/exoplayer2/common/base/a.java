package com.applovin.exoplayer2.common.base;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class a extends Optional {
    static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    static Optional a() {
        return a;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Set asSet() {
        return Collections.emptySet();
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public boolean equals(Object r1) {
        if (r1 != this) goto L4;
        return true;
    L4:
        return false;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Object get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public int hashCode() {
        return 2040732332;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public boolean isPresent() {
        return false;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Optional or(Optional r1) {
        return (Optional) Preconditions.checkNotNull(r1);
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Object or(Supplier r2) {
        return Preconditions.checkNotNull(r2.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Object or(Object r2) {
        return Preconditions.checkNotNull(r2, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Object orNull() {
        return null;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public String toString() {
        return "Optional.absent()";
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Optional transform(Function r1) {
        Preconditions.checkNotNull(r1);
        return Optional.absent();
    }
}
