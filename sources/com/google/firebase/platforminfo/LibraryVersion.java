package com.google.firebase.platforminfo;

import com.google.auto.value.AutoValue;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
abstract class LibraryVersion {
    LibraryVersion() {
    }

    static LibraryVersion create(String r1, String r2) {
        return new AutoValue_LibraryVersion(r1, r2);
    }

    @Nonnull
    public abstract String getLibraryName();

    @Nonnull
    public abstract String getVersion();
}
