package com.google.android.datatransport;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class Event<T> {
    public Event() {
    }

    public static <T> Event<T> ofData(int r2, T r3) {
        return new AutoValue_Event(Integer.valueOf(r2), r3, Priority.DEFAULT);
    }

    public static <T> Event<T> ofData(T r3) {
        return new AutoValue_Event(null, r3, Priority.DEFAULT);
    }

    public static <T> Event<T> ofTelemetry(int r2, T r3) {
        return new AutoValue_Event(Integer.valueOf(r2), r3, Priority.VERY_LOW);
    }

    public static <T> Event<T> ofTelemetry(T r3) {
        return new AutoValue_Event(null, r3, Priority.VERY_LOW);
    }

    public static <T> Event<T> ofUrgent(int r2, T r3) {
        return new AutoValue_Event(Integer.valueOf(r2), r3, Priority.HIGHEST);
    }

    public static <T> Event<T> ofUrgent(T r3) {
        return new AutoValue_Event(null, r3, Priority.HIGHEST);
    }

    @Nullable
    public abstract Integer getCode();

    public abstract T getPayload();

    public abstract Priority getPriority();
}
