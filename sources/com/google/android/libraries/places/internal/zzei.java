package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzei {

    @Nullable
    private String description;

    @Nullable
    private Integer distanceMeters;

    @Nullable
    private zzb[] matchedSubstrings;

    @Nullable
    private String placeId;

    @Nullable
    private zza structuredFormatting;

    @Nullable
    private String[] types;

    class zza {

        @Nullable
        private String mainText;

        @Nullable
        private zzb[] mainTextMatchedSubstrings;

        @Nullable
        private String secondaryText;

        @Nullable
        private zzb[] secondaryTextMatchedSubstrings;

        zza() {
        }

        @Nullable
        final zzjq zza() {
            zzb[] r0 = this.mainTextMatchedSubstrings;
            if (r0 != null) goto L5;
            return null;
        L5:
            return zzjq.zzk(r0);
        }

        @Nullable
        final zzjq zzb() {
            zzb[] r0 = this.secondaryTextMatchedSubstrings;
            if (r0 != null) goto L5;
            return null;
        L5:
            return zzjq.zzk(r0);
        }

        @Nullable
        final String zzc() {
            return this.mainText;
        }

        @Nullable
        final String zzd() {
            return this.secondaryText;
        }
    }

    class zzb {

        @Nullable
        Integer length;

        @Nullable
        Integer offset;

        zzb() {
        }
    }

    zzei() {
    }

    @Nullable
    final zza zza() {
        return this.structuredFormatting;
    }

    @Nullable
    final zzjq zzb() {
        zzb[] r0 = this.matchedSubstrings;
        if (r0 != null) goto L5;
        return null;
    L5:
        return zzjq.zzk(r0);
    }

    @Nullable
    final zzjq zzc() {
        String[] r0 = this.types;
        if (r0 != null) goto L5;
        return null;
    L5:
        return zzjq.zzk(r0);
    }

    @Nullable
    final Integer zzd() {
        return this.distanceMeters;
    }

    @Nullable
    final String zze() {
        return this.description;
    }

    @Nullable
    final String zzf() {
        return this.placeId;
    }
}
