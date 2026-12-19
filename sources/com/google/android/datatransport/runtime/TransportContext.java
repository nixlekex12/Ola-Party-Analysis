package com.google.android.datatransport.runtime;

import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.datatransport.Priority;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class TransportContext {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract TransportContext build();

        public abstract Builder setBackendName(String r1);

        public abstract Builder setExtras(@Nullable byte[] r1);

        @RestrictTo
        public abstract Builder setPriority(Priority r1);
    }

    public TransportContext() {
    }

    public static Builder builder() {
        return new AutoValue_TransportContext.Builder().setPriority(Priority.DEFAULT);
    }

    public abstract String getBackendName();

    @Nullable
    public abstract byte[] getExtras();

    @RestrictTo
    public abstract Priority getPriority();

    public boolean shouldUploadClientHealthMetrics() {
        if (getExtras() == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final String toString() {
        Object[] r0 = new Object[3];
        r0[0] = getBackendName();
        r0[1] = getPriority();
        if (getExtras() != null) goto L5;
        String r1 = "";
    L6:
        r0[2] = r1;
        return String.format("TransportContext(%s, %s, %s)", r0);
    L5:
        r1 = Base64.encodeToString(getExtras(), 2);
        goto L6
    }

    @RestrictTo
    public TransportContext withPriority(Priority r3) {
        return builder().setBackendName(getBackendName()).setPriority(r3).setExtras(getExtras()).build();
    }
}
