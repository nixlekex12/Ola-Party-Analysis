package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class CreationContext {
    public CreationContext() {
    }

    public static CreationContext create(Context r2, Clock r3, Clock r4) {
        return new AutoValue_CreationContext(r2, r3, r4, "cct");
    }

    public static CreationContext create(Context r1, Clock r2, Clock r3, String r4) {
        return new AutoValue_CreationContext(r1, r2, r3, r4);
    }

    public abstract Context getApplicationContext();

    @NonNull
    public abstract String getBackendName();

    public abstract Clock getMonotonicClock();

    public abstract Clock getWallClock();
}
