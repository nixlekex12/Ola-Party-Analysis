package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zabs {
    private final ApiKey zaa;
    private final Feature zab;

    /* synthetic */ zabs(ApiKey r1, Feature r2, zabr r3) {
        this.zaa = r1;
        this.zab = r2;
    }

    static /* bridge */ /* synthetic */ Feature zaa(zabs r0) {
        return r0.zab;
    }

    static /* bridge */ /* synthetic */ ApiKey zab(zabs r0) {
        return r0.zaa;
    }

    public final boolean equals(@Nullable Object r4) {
        if (r4 != null) goto L5;
    L12:
        return false;
    L5:
        if ((r4 instanceof zabs) == false) goto L12;
        zabs r5 = (zabs) r4;
        if (Objects.equal(this.zaa, r5.zaa) == false) goto L12;
        if (Objects.equal(this.zab, r5.zab) == false) goto L12;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zaa, this.zab});
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("key", this.zaa).add("feature", this.zab).toString();
    }
}
