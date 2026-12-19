package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_SendRequest extends SendRequest {
    private final Encoding encoding;
    private final Event<?> event;
    private final Transformer<?, byte[]> transformer;
    private final TransportContext transportContext;
    private final String transportName;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.AutoValue_SendRequest$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends SendRequest.Builder {
        private Encoding encoding;
        private Event<?> event;
        private Transformer<?, byte[]> transformer;
        private TransportContext transportContext;
        private String transportName;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        public SendRequest build() {
            String r1 = "";
            if (this.transportContext != null) goto L6;
            r1 = " transportContext";
        L6:
            if (this.transportName != null) goto L9;
            r1 = r1 + " transportName";
        L9:
            if (this.event != null) goto L12;
            r1 = r1 + " event";
        L12:
            if (this.transformer != null) goto L15;
            r1 = r1 + " transformer";
        L15:
            if (this.encoding != null) goto L18;
            r1 = r1 + " encoding";
        L18:
            if (r1.isEmpty() == false) goto L22;
            return new AutoValue_SendRequest(this.transportContext, this.transportName, this.event, this.transformer, this.encoding, null);
        L22:
            throw new IllegalStateException("Missing required properties:" + r1);
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        SendRequest.Builder setEncoding(Encoding r2) {
            if (r2 == null) goto L6;
            this.encoding = r2;
            return this;
        L6:
            throw new NullPointerException("Null encoding");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        SendRequest.Builder setEvent(Event<?> r2) {
            if (r2 == null) goto L6;
            this.event = r2;
            return this;
        L6:
            throw new NullPointerException("Null event");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        SendRequest.Builder setTransformer(Transformer<?, byte[]> r2) {
            if (r2 == null) goto L6;
            this.transformer = r2;
            return this;
        L6:
            throw new NullPointerException("Null transformer");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        public SendRequest.Builder setTransportContext(TransportContext r2) {
            if (r2 == null) goto L6;
            this.transportContext = r2;
            return this;
        L6:
            throw new NullPointerException("Null transportContext");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        public SendRequest.Builder setTransportName(String r2) {
            if (r2 == null) goto L6;
            this.transportName = r2;
            return this;
        L6:
            throw new NullPointerException("Null transportName");
        }
    }

    private AutoValue_SendRequest(TransportContext r1, String r2, Event<?> r3, Transformer<?, byte[]> r4, Encoding r5) {
        this.transportContext = r1;
        this.transportName = r2;
        this.event = r3;
        this.transformer = r4;
        this.encoding = r5;
    }

    /* synthetic */ AutoValue_SendRequest(TransportContext r1, String r2, Event r3, Transformer r4, Encoding r5, AnonymousClass1 r6) {
        this(r1, r2, r3, r4, r5);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendRequest) == false) goto L20;
        SendRequest r6 = (SendRequest) r5;
        if (this.transportContext.equals(r6.getTransportContext()) == true) goto L10;
    L18:
        return false;
    L10:
        if (this.transportName.equals(r6.getTransportName()) == false) goto L18;
        if (this.event.equals(r6.getEvent()) == false) goto L18;
        if (this.transformer.equals(r6.getTransformer()) == false) goto L18;
        if (this.encoding.equals(r6.getEncoding()) == false) goto L18;
        return true;
    L20:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    public Encoding getEncoding() {
        return this.encoding;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    Event<?> getEvent() {
        return this.event;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    Transformer<?, byte[]> getTransformer() {
        return this.transformer;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    public TransportContext getTransportContext() {
        return this.transportContext;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    public String getTransportName() {
        return this.transportName;
    }

    public int hashCode() {
        return ((((((((this.transportContext.hashCode() ^ 1000003) * 1000003) ^ this.transportName.hashCode()) * 1000003) ^ this.event.hashCode()) * 1000003) ^ this.transformer.hashCode()) * 1000003) ^ this.encoding.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.transportContext + ", transportName=" + this.transportName + ", event=" + this.event + ", transformer=" + this.transformer + ", encoding=" + this.encoding + "}";
    }
}
