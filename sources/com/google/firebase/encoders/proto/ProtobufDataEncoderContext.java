package com.google.firebase.encoders.proto;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
final class ProtobufDataEncoderContext implements ObjectEncoderContext {
    private static final ObjectEncoder<Map.Entry<Object, Object>> DEFAULT_MAP_ENCODER = null;
    private static final FieldDescriptor MAP_KEY_DESC = null;
    private static final FieldDescriptor MAP_VALUE_DESC = null;
    private static final Charset UTF_8 = null;
    private final ObjectEncoder<Object> fallbackEncoder;
    private final Map<Class<?>, ObjectEncoder<?>> objectEncoders;
    private OutputStream output;
    private final ProtobufValueEncoderContext valueEncoderContext;
    private final Map<Class<?>, ValueEncoder<?>> valueEncoders;

    /* JADX INFO: renamed from: com.google.firebase.encoders.proto.ProtobufDataEncoderContext$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$encoders$proto$Protobuf$IntEncoding = null;

        static {
            int[] r0 = new int[Protobuf.IntEncoding.values().length];
            $SwitchMap$com$google$firebase$encoders$proto$Protobuf$IntEncoding = r0;
            r0[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$com$google$firebase$encoders$proto$Protobuf$IntEncoding[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$google$firebase$encoders$proto$Protobuf$IntEncoding[Protobuf.IntEncoding.FIXED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        UTF_8 = Charset.forName("UTF-8");
        MAP_KEY_DESC = FieldDescriptor.builder("key").withProperty(AtProtobuf.builder().tag(1).build()).build();
        MAP_VALUE_DESC = FieldDescriptor.builder("value").withProperty(AtProtobuf.builder().tag(2).build()).build();
        DEFAULT_MAP_ENCODER = new a();
    }

    ProtobufDataEncoderContext(OutputStream r2, Map<Class<?>, ObjectEncoder<?>> r3, Map<Class<?>, ValueEncoder<?>> r4, ObjectEncoder<Object> r5) {
        this.valueEncoderContext = new ProtobufValueEncoderContext(this);
        this.output = r2;
        this.objectEncoders = r3;
        this.valueEncoders = r4;
        this.fallbackEncoder = r5;
    }

    public static /* synthetic */ void a(Map.Entry r0, ObjectEncoderContext r1) {
        lambda$static$0(r0, r1);
    }

    private static ByteBuffer allocateBuffer(int r1) {
        return ByteBuffer.allocate(r1).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long determineSize(ObjectEncoder<T> r3, T r4) throws IOException {
        LengthCountingOutputStream r0 = new LengthCountingOutputStream();
        OutputStream r1 = this.output;     // Catch: Throwable -> L11
        this.output = r0;     // Catch: Throwable -> L11
        r3.encode(r4, this);     // Catch: Throwable -> L8
        this.output = r1;     // Catch: Throwable -> L11
        long r5 = r0.getLength();     // Catch: Throwable -> L11
        r0.close();
        return r5;
    L8:
        th = move-exception;
        this.output = r1;     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        r0.close();     // Catch: Throwable -> L14
    L16:
        throw th;
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    }

    private <T> ProtobufDataEncoderContext doEncode(ObjectEncoder<T> r5, FieldDescriptor r6, T r7, boolean r8) throws IOException {
        long r0 = determineSize(r5, r7);
        if (r8 == true) goto L5;
    L7:
        writeVarInt32((getTag(r6) << 3) | 2);
        writeVarInt64(r0);
        r5.encode(r7, this);
        return this;
    L5:
        if (r0 != 0) goto L7;
        return this;
    }

    private <T> ProtobufDataEncoderContext doEncode(ValueEncoder<T> r2, FieldDescriptor r3, T r4, boolean r5) throws IOException {
        this.valueEncoderContext.resetContext(r3, r5);
        r2.encode(r4, this.valueEncoderContext);
        return this;
    }

    private static Protobuf getProtobuf(FieldDescriptor r1) {
        Protobuf r2 = (Protobuf) r1.getProperty(Protobuf.class);
        if (r2 == null) goto L6;
        return r2;
    L6:
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static int getTag(FieldDescriptor r1) {
        Protobuf r2 = (Protobuf) r1.getProperty(Protobuf.class);
        if (r2 == null) goto L7;
        return r2.tag();
    L7:
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static /* synthetic */ void lambda$static$0(Map.Entry r2, ObjectEncoderContext r3) throws IOException {
        r3.add(MAP_KEY_DESC, r2.getKey());
        r3.add(MAP_VALUE_DESC, r2.getValue());
    }

    private void writeVarInt32(int r6) throws IOException {
    L2:
        long r0 = r6 & (-128);
        OutputStream r1 = this.output;
        if (r0 == 0) goto L5;
        r1.write((r6 & 127) | TJ.FLAG_FORCESSE3);
        r6 = r6 >>> 7;
        goto L2
    L5:
        r1.write(r6 & 127);
    }

    private void writeVarInt64(long r6) throws IOException {
    L2:
        long r0 = (-128) & r6;
        OutputStream r1 = this.output;
        if (r0 == 0) goto L5;
        r1.write((((int) r6) & 127) | TJ.FLAG_FORCESSE3);
        r6 = r6 >>> 7;
        goto L2
    L5:
        r1.write(((int) r6) & 127);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull FieldDescriptor r2, double r3) throws IOException {
        return add(r2, r3, true);
    }

    ObjectEncoderContext add(@NonNull FieldDescriptor r3, double r4, boolean r6) throws IOException {
        if (r6 == true) goto L4;
    L6:
        writeVarInt32((getTag(r3) << 3) | 1);
        this.output.write(allocateBuffer(8).putDouble(r4).array());
        return this;
    L4:
        if (r4 != 0.0d) goto L6;
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull FieldDescriptor r2, float r3) throws IOException {
        return add(r2, r3, true);
    }

    ObjectEncoderContext add(@NonNull FieldDescriptor r1, float r2, boolean r3) throws IOException {
        if (r3 == true) goto L4;
    L6:
        writeVarInt32((getTag(r1) << 3) | 5);
        this.output.write(allocateBuffer(4).putFloat(r2).array());
        return this;
    L4:
        if (r2 != 0.0f) goto L6;
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor r1, int r2) throws IOException {
        return add(r1, r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor r1, long r2) throws IOException {
        return add(r1, r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull FieldDescriptor r2, @Nullable Object r3) throws IOException {
        return add(r2, r3, true);
    }

    ObjectEncoderContext add(@NonNull FieldDescriptor r3, @Nullable Object r4, boolean r5) throws IOException {
        if (r4 != null) goto L5;
        return this;
    L5:
        if ((r4 instanceof CharSequence) == false) goto L14;
        CharSequence r6 = (CharSequence) r4;
        if (r5 == true) goto L9;
    L11:
        writeVarInt32((getTag(r3) << 3) | 2);
        byte[] r7 = r6.toString().getBytes(UTF_8);
        writeVarInt32(r7.length);
        this.output.write(r7);
        return this;
    L9:
        if (r6.length() != 0) goto L11;
        return this;
    L14:
        if ((r4 instanceof Collection) == false) goto L21;
        Iterator r8 = ((Collection) r4).iterator();
    L17:
        if (r8.hasNext() == false) goto L19;
        add(r3, r8.next(), false);
        goto L17
    L19:
        return this;
    L21:
        if ((r4 instanceof Map) == false) goto L28;
        Iterator r9 = ((Map) r4).entrySet().iterator();
    L24:
        if (r9.hasNext() == false) goto L26;
        Map.Entry r10 = (Map.Entry) r9.next();
        doEncode(DEFAULT_MAP_ENCODER, r3, r10, false);
        goto L24
    L26:
        return this;
    L28:
        if ((r4 instanceof Double) == false) goto L32;
        return add(r3, ((Double) r4).doubleValue(), r5);
    L32:
        if ((r4 instanceof Float) == false) goto L36;
        return add(r3, ((Float) r4).floatValue(), r5);
    L36:
        if ((r4 instanceof Number) == false) goto L40;
        return add(r3, ((Number) r4).longValue(), r5);
    L40:
        if ((r4 instanceof Boolean) == false) goto L44;
        return add(r3, ((Boolean) r4).booleanValue(), r5);
    L44:
        if ((r4 instanceof byte[]) == false) goto L52;
        byte[] r11 = (byte[]) r4;
        if (r5 == true) goto L48;
    L50:
        writeVarInt32((getTag(r3) << 3) | 2);
        writeVarInt32(r11.length);
        this.output.write(r11);
        return this;
    L48:
        if (r11.length != 0) goto L50;
        return this;
    L52:
        ObjectEncoder<?> r0 = this.objectEncoders.get(r4.getClass());
        if (r0 != null) goto L55;
        ValueEncoder<?> r1 = this.valueEncoders.get(r4.getClass());
        if (r1 == null) goto L61;
        return doEncode(r1, r3, r4, r5);
    L61:
        if ((r4 instanceof ProtoEnum) == false) goto L65;
        return add(r3, ((ProtoEnum) r4).getNumber());
    L65:
        if ((r4 instanceof Enum) == false) goto L69;
        return add(r3, ((Enum) r4).ordinal());
    L69:
        return doEncode(this.fallbackEncoder, r3, r4, r5);
    L55:
        return doEncode(r0, r3, r4, r5);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(@NonNull FieldDescriptor r1, boolean r2) throws IOException {
        return add(r1, r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull String r1, double r2) throws IOException {
        return add(FieldDescriptor.of(r1), r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull String r1, int r2) throws IOException {
        return add(FieldDescriptor.of(r1), r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull String r1, long r2) throws IOException {
        return add(FieldDescriptor.of(r1), r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull String r1, @Nullable Object r2) throws IOException {
        return add(FieldDescriptor.of(r1), r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull String r1, boolean r2) throws IOException {
        return add(FieldDescriptor.of(r1), r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ProtobufDataEncoderContext add(@NonNull FieldDescriptor r2, int r3) throws IOException {
        return add(r2, r3, true);
    }

    ProtobufDataEncoderContext add(@NonNull FieldDescriptor r3, int r4, boolean r5) throws IOException {
        if (r5 == false) goto L5;
        if (r4 != 0) goto L5;
        return this;
    L5:
        Protobuf r6 = getProtobuf(r3);
        int r7 = AnonymousClass1.$SwitchMap$com$google$firebase$encoders$proto$Protobuf$IntEncoding[r6.intEncoding().ordinal()];
        if (r7 != 1) goto L8;
        writeVarInt32(r6.tag() << 3);
        writeVarInt32(r4);
    L14:
        return this;
    L8:
        if (r7 == 2) goto L12;
        if (r7 != 3) goto L14;
        writeVarInt32((r6.tag() << 3) | 5);
        this.output.write(allocateBuffer(4).putInt(r4).array());
        goto L14
    L12:
        writeVarInt32(r6.tag() << 3);
        writeVarInt32((r4 << 1) ^ (r4 >> 31));
        goto L14
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ProtobufDataEncoderContext add(@NonNull FieldDescriptor r2, long r3) throws IOException {
        return add(r2, r3, true);
    }

    ProtobufDataEncoderContext add(@NonNull FieldDescriptor r4, long r5, boolean r7) throws IOException {
        if (r7 == true) goto L4;
    L6:
        Protobuf r6 = getProtobuf(r4);
        int r8 = AnonymousClass1.$SwitchMap$com$google$firebase$encoders$proto$Protobuf$IntEncoding[r6.intEncoding().ordinal()];
        if (r8 != 1) goto L9;
        writeVarInt32(r6.tag() << 3);
        writeVarInt64(r5);
    L15:
        return this;
    L9:
        if (r8 == 2) goto L13;
        if (r8 != 3) goto L15;
        writeVarInt32((r6.tag() << 3) | 1);
        this.output.write(allocateBuffer(8).putLong(r5).array());
        goto L15
    L13:
        writeVarInt32(r6.tag() << 3);
        long r9 = r5 >> 63;
        writeVarInt64(r9 ^ (r5 << 1));
        goto L15
    L4:
        if (r5 != 0) goto L6;
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ProtobufDataEncoderContext add(@NonNull FieldDescriptor r2, boolean r3) throws IOException {
        return add(r2, r3, true);
    }

    ProtobufDataEncoderContext add(@NonNull FieldDescriptor r1, boolean r2, boolean r3) throws IOException {
        return add(r1, r2 ? 1 : 0, r3);
    }

    ProtobufDataEncoderContext encode(@Nullable Object r4) throws IOException {
        if (r4 != null) goto L4;
        return this;
    L4:
        ObjectEncoder<?> r0 = this.objectEncoders.get(r4.getClass());
        if (r0 == null) goto L9;
        r0.encode(r4, this);
        return this;
    L9:
        throw new EncodingException("No encoder for " + r4.getClass());
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext inline(@Nullable Object r1) throws IOException {
        return encode(r1);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext nested(@NonNull FieldDescriptor r2) throws IOException {
        throw new EncodingException("nested() is not implemented for protobuf encoding.");
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext nested(@NonNull String r1) throws IOException {
        return nested(FieldDescriptor.of(r1));
    }
}
