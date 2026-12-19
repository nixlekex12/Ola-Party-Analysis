package com.google.android.datatransport;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_Event<T> extends Event<T> {
    private final Integer code;
    private final T payload;
    private final Priority priority;

    AutoValue_Event(@Nullable Integer r1, T r2, Priority r3) {
        this.code = r1;
        if (r2 == null) goto L11;
        this.payload = r2;
        if (r3 == null) goto L9;
        this.priority = r3;
        return;
    L9:
        throw new NullPointerException("Null priority");
    L11:
        throw new NullPointerException("Null payload");
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Event) == false) goto L21;
        Event r6 = (Event) r5;
        Integer r1 = this.code;
        if (r1 != null) goto L13;
        if (r6.getCode() == null) goto L15;
    L19:
        return false;
    L15:
        if (this.payload.equals(r6.getPayload()) == false) goto L19;
        if (this.priority.equals(r6.getPriority()) == false) goto L19;
        return true;
    L13:
        if (r1.equals(r6.getCode()) == false) goto L19;
    L21:
        return false;
    }

    @Override // com.google.android.datatransport.Event
    @Nullable
    public Integer getCode() {
        return this.code;
    }

    @Override // com.google.android.datatransport.Event
    public T getPayload() {
        return this.payload;
    }

    @Override // com.google.android.datatransport.Event
    public Priority getPriority() {
        return this.priority;
    }

    public int hashCode() {
        Integer r0 = this.code;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return ((((r1 ^ 1000003) * 1000003) ^ this.payload.hashCode()) * 1000003) ^ this.priority.hashCode();
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    public String toString() {
        return "Event{code=" + this.code + ", payload=" + this.payload + ", priority=" + this.priority + "}";
    }
}
