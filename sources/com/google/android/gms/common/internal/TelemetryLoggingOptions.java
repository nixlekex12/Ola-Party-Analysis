package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class TelemetryLoggingOptions implements Api.ApiOptions.Optional {

    @NonNull
    public static final TelemetryLoggingOptions zaa = null;

    @Nullable
    private final String zab;

    @KeepForSdk
    public static class Builder {

        @Nullable
        private String zaa;

        private Builder() {
        }

        /* synthetic */ Builder(zaac r1) {
        }

        @NonNull
        @KeepForSdk
        public TelemetryLoggingOptions build() {
            return new TelemetryLoggingOptions(this.zaa, null);
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder setApi(@Nullable String r1) {
            this.zaa = r1;
            return this;
        }
    }

    static {
        zaa = builder().build();
    }

    /* synthetic */ TelemetryLoggingOptions(String r1, zaad r2) {
        this.zab = r1;
    }

    @NonNull
    @KeepForSdk
    public static Builder builder() {
        return new Builder(null);
    }

    public final boolean equals(@Nullable Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof TelemetryLoggingOptions) == true) goto L10;
        return false;
    L10:
        return Objects.equal(this.zab, ((TelemetryLoggingOptions) r2).zab);
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zab});
    }

    @NonNull
    public final Bundle zaa() {
        Bundle r0 = new Bundle();
        String r1 = this.zab;
        if (r1 == null) goto L5;
        r0.putString("api", r1);
    L5:
        return r0;
    }
}
