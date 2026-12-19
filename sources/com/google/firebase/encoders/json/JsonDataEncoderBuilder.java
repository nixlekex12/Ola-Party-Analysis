package com.google.firebase.encoders.json;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class JsonDataEncoderBuilder implements EncoderConfig<JsonDataEncoderBuilder> {
    private static final ValueEncoder<Boolean> BOOLEAN_ENCODER = null;
    private static final ObjectEncoder<Object> DEFAULT_FALLBACK_ENCODER = null;
    private static final ValueEncoder<String> STRING_ENCODER = null;
    private static final TimestampEncoder TIMESTAMP_ENCODER = null;
    private ObjectEncoder<Object> fallbackEncoder;
    private boolean ignoreNullValues;
    private final Map<Class<?>, ObjectEncoder<?>> objectEncoders;
    private final Map<Class<?>, ValueEncoder<?>> valueEncoders;

    private static final class TimestampEncoder implements ValueEncoder<Date> {
        private static final DateFormat rfc339 = null;

        static {
            SimpleDateFormat r0 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            rfc339 = r0;
            r0.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private TimestampEncoder() {
        }

        /* synthetic */ TimestampEncoder(AnonymousClass1 r1) {
            this();
        }

        @Override // com.google.firebase.encoders.ValueEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(@NonNull Object r1, @NonNull ValueEncoderContext r2) throws IOException {
            encode((Date) r1, r2);
        }

        public void encode(@NonNull Date r2, @NonNull ValueEncoderContext r3) throws IOException {
            r3.add(rfc339.format(r2));
        }
    }

    static {
        DEFAULT_FALLBACK_ENCODER = new a();
        STRING_ENCODER = new b();
        BOOLEAN_ENCODER = new c();
        TIMESTAMP_ENCODER = new TimestampEncoder(null);
    }

    public JsonDataEncoderBuilder() {
        this.objectEncoders = new HashMap();
        this.valueEncoders = new HashMap();
        this.fallbackEncoder = DEFAULT_FALLBACK_ENCODER;
        this.ignoreNullValues = false;
        registerEncoder(String.class, STRING_ENCODER);
        registerEncoder(Boolean.class, BOOLEAN_ENCODER);
        registerEncoder(Date.class, TIMESTAMP_ENCODER);
    }

    public static /* synthetic */ void a(Object r0, ObjectEncoderContext r1) {
        lambda$static$0(r0, r1);
    }

    static /* synthetic */ Map access$100(JsonDataEncoderBuilder r0) {
        return r0.objectEncoders;
    }

    static /* synthetic */ Map access$200(JsonDataEncoderBuilder r0) {
        return r0.valueEncoders;
    }

    static /* synthetic */ ObjectEncoder access$300(JsonDataEncoderBuilder r0) {
        return r0.fallbackEncoder;
    }

    static /* synthetic */ boolean access$400(JsonDataEncoderBuilder r0) {
        return r0.ignoreNullValues;
    }

    public static /* synthetic */ void b(String r0, ValueEncoderContext r1) {
        lambda$static$1(r0, r1);
    }

    public static /* synthetic */ void c(Boolean r0, ValueEncoderContext r1) {
        lambda$static$2(r0, r1);
    }

    private static /* synthetic */ void lambda$static$0(Object r2, ObjectEncoderContext r3) throws IOException {
        throw new EncodingException("Couldn't find encoder for type " + r2.getClass().getCanonicalName());
    }

    private static /* synthetic */ void lambda$static$1(String r0, ValueEncoderContext r1) throws IOException {
        r1.add(r0);
    }

    private static /* synthetic */ void lambda$static$2(Boolean r0, ValueEncoderContext r1) throws IOException {
        r1.add(r0.booleanValue());
    }

    @NonNull
    public DataEncoder build() {
        return new AnonymousClass1(this);
    }

    @NonNull
    public JsonDataEncoderBuilder configureWith(@NonNull Configurator r1) {
        r1.configure(this);
        return this;
    }

    @NonNull
    public JsonDataEncoderBuilder ignoreNullValues(boolean r1) {
        this.ignoreNullValues = r1;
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
    public <T> JsonDataEncoderBuilder registerEncoder(@NonNull Class<T> r2, @NonNull ObjectEncoder<? super T> r3) {
        this.objectEncoders.put(r2, r3);
        this.valueEncoders.remove(r2);
        return this;
    }

    @Override // com.google.firebase.encoders.config.EncoderConfig
    @NonNull
    public <T> JsonDataEncoderBuilder registerEncoder(@NonNull Class<T> r2, @NonNull ValueEncoder<? super T> r3) {
        this.valueEncoders.put(r2, r3);
        this.objectEncoders.remove(r2);
        return this;
    }

    @NonNull
    public JsonDataEncoderBuilder registerFallbackEncoder(@NonNull ObjectEncoder<Object> r1) {
        this.fallbackEncoder = r1;
        return this;
    }
}
