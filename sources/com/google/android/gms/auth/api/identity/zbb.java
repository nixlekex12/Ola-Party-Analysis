package com.google.android.gms.auth.api.identity;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zbb {
    private String zba;

    private zbb() {
    }

    /* synthetic */ zbb(zba r1) {
    }

    public static final zbb zbc(zbc r1) {
        String r2 = r1.zbb();
        zbb r0 = new zbb();
        if (r2 == null) goto L5;
        r0.zba = Preconditions.checkNotEmpty(r2);
    L5:
        return r0;
    }

    public final zbb zba(@NonNull String r1) {
        this.zba = Preconditions.checkNotEmpty(r1);
        return this;
    }

    public final zbc zbb() {
        return new zbc(this.zba);
    }
}
