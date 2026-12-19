package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
abstract class SendRequest {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract SendRequest build();

        abstract Builder setEncoding(Encoding r1);

        abstract Builder setEvent(Event<?> r1);

        public <T> Builder setEvent(Event<T> r1, Encoding r2, Transformer<T, byte[]> r3) {
            setEvent(r1);
            setEncoding(r2);
            setTransformer(r3);
            return this;
        }

        abstract Builder setTransformer(Transformer<?, byte[]> r1);

        public abstract Builder setTransportContext(TransportContext r1);

        public abstract Builder setTransportName(String r1);
    }

    SendRequest() {
    }

    public static Builder builder() {
        return new AutoValue_SendRequest.Builder();
    }

    public abstract Encoding getEncoding();

    abstract Event<?> getEvent();

    public byte[] getPayload() {
        return getTransformer().apply(getEvent().getPayload());
    }

    abstract Transformer<?, byte[]> getTransformer();

    public abstract TransportContext getTransportContext();

    public abstract String getTransportName();
}
