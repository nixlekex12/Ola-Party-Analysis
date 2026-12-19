package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class IsOpenResponse {
    public IsOpenResponse() {
    }

    @RecentlyNonNull
    public static IsOpenResponse newInstance(@Nullable Boolean r1) {
        return new zzt(r1);
    }

    @RecentlyNullable
    public abstract Boolean isOpen();
}
