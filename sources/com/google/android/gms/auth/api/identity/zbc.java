package com.google.android.gms.auth.api.identity;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zbc implements Api.ApiOptions.Optional {
    private final String zba;

    public zbc(String r1) {
        this.zba = r1;
    }

    public final boolean equals(@Nullable Object r1) {
        return r1 instanceof zbc;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{zbc.class});
    }

    public final Bundle zba() {
        Bundle r0 = new Bundle();
        r0.putString("session_id", this.zba);
        return r0;
    }

    public final String zbb() {
        return this.zba;
    }
}
