package com.google.android.gms.ads;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class AdView extends BaseAdView {
    public AdView(@NonNull Context r2) {
        super(r2, 0);
        Preconditions.checkNotNull(r2, "Context cannot be null");
    }

    public AdView(@NonNull Context r2, @NonNull AttributeSet r3) {
        super(r2, r3, 0);
    }

    public AdView(@NonNull Context r2, @NonNull AttributeSet r3, int r4) {
        super(r2, r3, r4, 0);
    }

    @NonNull
    public final VideoController zza() {
        return this.zza.zzf();
    }
}
