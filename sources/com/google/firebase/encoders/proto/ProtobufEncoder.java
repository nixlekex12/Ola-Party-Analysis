package com.google.firebase.encoders.proto;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ProtobufEncoder {
    private final ObjectEncoder<Object> fallbackEncoder;
    private final Map<Class<?>, ObjectEncoder<?>> objectEncoders;
    private final Map<Class<?>, ValueEncoder<?>> valueEncoders;

    public static final class Builder implements EncoderConfig<Builder> {
        private static final ObjectEncoder<Object> DEFAULT_FALLBACK_ENCODER = null;
        private ObjectEncoder<Object> fallbackEncoder;
        private final Map<Class<?>, ObjectEncoder<?>> objectEncoders;
        private final Map<Class<?>, ValueEncoder<?>> valueEncoders;

        static {
            DEFAULT_FALLBACK_ENCODER = new b();
        }

        public Builder() {
            this.objectEncoders = new HashMap();
            this.valueEncoders = new HashMap();
            this.fallbackEncoder = DEFAULT_FALLBACK_ENCODER;
        }

        public static /* synthetic */ void a(Object r0, ObjectEncoderContext r1) {
            lambda$static$0(r0, r1);
        }

        private static /* synthetic */ void lambda$static$0(Object r2, ObjectEncoderContext r3) throws IOException {
            throw new EncodingException("Couldn't find encoder for type " + r2.getClass().getCanonicalName());
        }

        public ProtobufEncoder build() {
            return new ProtobufEncoder(new HashMap(this.objectEncoders), new HashMap(this.valueEncoders), this.fallbackEncoder);
        }

        @NonNull
        public Builder configureWith(@NonNull Configurator r1) {
            r1.configure(this);
            return this;
        }

        @Override // com.google.firebase.encoders.config.EncoderConfig
        @NonNull
        public /* bridge */ /* synthetic */ EncoderConfig registerEncoder(@NonNull Class r1, @NonNull ObjectEncoder r2) {
            return registerEncoder(r1, r2);
        }

        @Override // com.google.firebase.encoders.config.EncoderConfig
        @NonNull
        public /* bridge */ /* synthetic */ EncoderConfig registerEncoder(@NonNull Class r1, @NonNull ValueEncoder r2) {
            return registerEncoder(r1, r2);
        }

        @Override // com.google.firebase.encoders.config.EncoderConfig
        @NonNull
        public <U> Builder registerEncoder(@NonNull Class<U> r2, @NonNull ObjectEncoder<? super U> r3) {
            this.objectEncoders.put(r2, r3);
            this.valueEncoders.remove(r2);
            return this;
        }

        @Override // com.google.firebase.encoders.config.EncoderConfig
        @NonNull
        public <U> Builder registerEncoder(@NonNull Class<U> r2, @NonNull ValueEncoder<? super U> r3) {
            this.valueEncoders.put(r2, r3);
            this.objectEncoders.remove(r2);
            return this;
        }

        @NonNull
        public Builder registerFallbackEncoder(@NonNull ObjectEncoder<Object> r1) {
            this.fallbackEncoder = r1;
            return this;
        }
    }

    ProtobufEncoder(Map<Class<?>, ObjectEncoder<?>> r1, Map<Class<?>, ValueEncoder<?>> r2, ObjectEncoder<Object> r3) {
        this.objectEncoders = r1;
        this.valueEncoders = r2;
        this.fallbackEncoder = r3;
    }

    public static Builder builder() {
        return new Builder();
    }

    public void encode(@NonNull Object r5, @NonNull OutputStream r6) throws IOException {
        new ProtobufDataEncoderContext(r6, this.objectEncoders, this.valueEncoders, this.fallbackEncoder).encode(r5);
    }

    @NonNull
    public byte[] encode(@NonNull Object r2) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        encode(r2, r0);     // Catch: IOException -> L6
    L5:
        return r0.toByteArray();
    }
}
