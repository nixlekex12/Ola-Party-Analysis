package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_TransportContext extends TransportContext {
    private final String backendName;
    private final byte[] extras;
    private final Priority priority;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.AutoValue_TransportContext$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends TransportContext.Builder {
        private String backendName;
        private byte[] extras;
        private Priority priority;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        public TransportContext build() {
            String r1 = "";
            if (this.backendName != null) goto L6;
            r1 = " backendName";
        L6:
            if (this.priority != null) goto L9;
            r1 = r1 + " priority";
        L9:
            if (r1.isEmpty() == false) goto L13;
            return new AutoValue_TransportContext(this.backendName, this.extras, this.priority, null);
        L13:
            throw new IllegalStateException("Missing required properties:" + r1);
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        public TransportContext.Builder setBackendName(String r2) {
            if (r2 == null) goto L6;
            this.backendName = r2;
            return this;
        L6:
            throw new NullPointerException("Null backendName");
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        public TransportContext.Builder setExtras(@Nullable byte[] r1) {
            this.extras = r1;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        public TransportContext.Builder setPriority(Priority r2) {
            if (r2 == null) goto L6;
            this.priority = r2;
            return this;
        L6:
            throw new NullPointerException("Null priority");
        }
    }

    private AutoValue_TransportContext(String r1, @Nullable byte[] r2, Priority r3) {
        this.backendName = r1;
        this.extras = r2;
        this.priority = r3;
    }

    /* synthetic */ AutoValue_TransportContext(String r1, byte[] r2, Priority r3, AnonymousClass1 r4) {
        this(r1, r2, r3);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TransportContext) == false) goto L20;
        TransportContext r6 = (TransportContext) r5;
        if (this.backendName.equals(r6.getBackendName()) == false) goto L18;
        byte[] r1 = this.extras;
        if ((r6 instanceof AutoValue_TransportContext) == false) goto L12;
        byte[] r3 = ((AutoValue_TransportContext) r6).extras;
    L14:
        if (Arrays.equals(r1, r3) == false) goto L18;
        if (this.priority.equals(r6.getPriority()) == false) goto L18;
        return true;
    L12:
        r3 = r6.getExtras();
    L18:
        return false;
    L20:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    public String getBackendName() {
        return this.backendName;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    @Nullable
    public byte[] getExtras() {
        return this.extras;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    @RestrictTo
    public Priority getPriority() {
        return this.priority;
    }

    public int hashCode() {
        return ((((this.backendName.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.extras)) * 1000003) ^ this.priority.hashCode();
    }
}
