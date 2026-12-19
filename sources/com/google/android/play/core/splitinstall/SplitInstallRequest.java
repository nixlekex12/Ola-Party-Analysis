package com.google.android.play.core.splitinstall;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class SplitInstallRequest {
    private final List zza;
    private final List zzb;

    public static class Builder {
        private final List zza;
        private final List zzb;

        private Builder() {
            this.zza = new ArrayList();
            this.zzb = new ArrayList();
        }

        /* synthetic */ Builder(zzai r1) {
            this.zza = new ArrayList();
            this.zzb = new ArrayList();
        }

        static /* bridge */ /* synthetic */ List zza(Builder r0) {
            return r0.zzb;
        }

        static /* bridge */ /* synthetic */ List zzb(Builder r0) {
            return r0.zza;
        }

        @NonNull
        public Builder addLanguage(@Nullable Locale r2) {
            this.zzb.add(r2);
            return this;
        }

        public Builder addModule(String r2) {
            this.zza.add(r2);
            return this;
        }

        @NonNull
        public SplitInstallRequest build() {
            return new SplitInstallRequest(this, null);
        }
    }

    /* synthetic */ SplitInstallRequest(Builder r2, zzaj r3) {
        this.zza = new ArrayList(Builder.zzb(r2));
        this.zzb = new ArrayList(Builder.zza(r2));
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    public List<Locale> getLanguages() {
        return this.zzb;
    }

    public List<String> getModuleNames() {
        return this.zza;
    }

    public String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", new Object[]{this.zza, this.zzb});
    }
}
