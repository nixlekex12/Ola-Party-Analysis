package com.google.firebase.encoders.json;

import android.util.Base64;
import android.util.JsonWriter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class JsonValueObjectEncoderContext implements ObjectEncoderContext, ValueEncoderContext {
    private boolean active;
    private JsonValueObjectEncoderContext childContext;
    private final ObjectEncoder<Object> fallbackEncoder;
    private final boolean ignoreNullValues;
    private final JsonWriter jsonWriter;
    private final Map<Class<?>, ObjectEncoder<?>> objectEncoders;
    private final Map<Class<?>, ValueEncoder<?>> valueEncoders;

    private JsonValueObjectEncoderContext(JsonValueObjectEncoderContext r2) {
        this.active = true;
        this.jsonWriter = r2.jsonWriter;
        this.objectEncoders = r2.objectEncoders;
        this.valueEncoders = r2.valueEncoders;
        this.fallbackEncoder = r2.fallbackEncoder;
        this.ignoreNullValues = r2.ignoreNullValues;
    }

    JsonValueObjectEncoderContext(@NonNull Writer r2, @NonNull Map<Class<?>, ObjectEncoder<?>> r3, @NonNull Map<Class<?>, ValueEncoder<?>> r4, ObjectEncoder<Object> r5, boolean r6) {
        this.active = true;
        this.jsonWriter = new JsonWriter(r2);
        this.objectEncoders = r3;
        this.valueEncoders = r4;
        this.fallbackEncoder = r5;
        this.ignoreNullValues = r6;
    }

    private boolean cannotBeInline(Object r2) {
        if (r2 != null) goto L4;
    L15:
        return true;
    L4:
        if (r2.getClass().isArray() == true) goto L15;
        if ((r2 instanceof Collection) == true) goto L15;
        if ((r2 instanceof Date) == true) goto L15;
        if ((r2 instanceof Enum) == true) goto L15;
        if ((r2 instanceof Number) == true) goto L15;
        return false;
    }

    private JsonValueObjectEncoderContext internalAdd(@NonNull String r2, @Nullable Object r3) throws IOException, EncodingException {
        maybeUnNest();
        this.jsonWriter.name(r2);
        if (r3 != null) goto L7;
        this.jsonWriter.nullValue();
        return this;
    L7:
        return add(r3, false);
    }

    private JsonValueObjectEncoderContext internalAddIgnoreNullValues(@NonNull String r2, @Nullable Object r3) throws IOException, EncodingException {
        if (r3 != null) goto L4;
        return this;
    L4:
        maybeUnNest();
        this.jsonWriter.name(r2);
        return add(r3, false);
    }

    private void maybeUnNest() throws IOException {
        if (this.active == false) goto L9;
        JsonValueObjectEncoderContext r0 = this.childContext;
        if (r0 == null) goto L10;
        r0.maybeUnNest();
        this.childContext.active = false;
        this.childContext = null;
        this.jsonWriter.endObject();
        return;
    L10:
        return;
    L9:
        throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull FieldDescriptor r1, double r2) throws IOException {
        return add(r1.getName(), r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull FieldDescriptor r3, float r4) throws IOException {
        return add(r3.getName(), r4);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull FieldDescriptor r1, int r2) throws IOException {
        return add(r1.getName(), r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull FieldDescriptor r1, long r2) throws IOException {
        return add(r1.getName(), r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull FieldDescriptor r1, @Nullable Object r2) throws IOException {
        return add(r1.getName(), r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext add(@NonNull FieldDescriptor r1, boolean r2) throws IOException {
        return add(r1.getName(), r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(@NonNull String r1, double r2) throws IOException {
        return add(r1, r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(@NonNull String r1, int r2) throws IOException {
        return add(r1, r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(@NonNull String r1, long r2) throws IOException {
        return add(r1, r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(@NonNull String r1, @Nullable Object r2) throws IOException {
        return add(r1, r2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(@NonNull String r1, boolean r2) throws IOException {
        return add(r1, r2);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ValueEncoderContext add(double r1) throws IOException {
        return add(r1);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ValueEncoderContext add(float r1) throws IOException {
        return add(r1);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ValueEncoderContext add(int r1) throws IOException {
        return add(r1);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ValueEncoderContext add(long r1) throws IOException {
        return add(r1);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ValueEncoderContext add(@Nullable String r1) throws IOException {
        return add(r1);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ValueEncoderContext add(boolean r1) throws IOException {
        return add(r1);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public /* bridge */ /* synthetic */ ValueEncoderContext add(@Nullable byte[] r1) throws IOException {
        return add(r1);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(double r2) throws IOException {
        maybeUnNest();
        this.jsonWriter.value(r2);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(float r4) throws IOException {
        maybeUnNest();
        this.jsonWriter.value(r4);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(int r4) throws IOException {
        maybeUnNest();
        this.jsonWriter.value(r4);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(long r2) throws IOException {
        maybeUnNest();
        this.jsonWriter.value(r2);
        return this;
    }

    @NonNull
    JsonValueObjectEncoderContext add(@Nullable Object r6, boolean r7) throws IOException {
        int r1 = 0;
        if (r7 == true) goto L5;
    L12:
        if (r6 != null) goto L16;
        this.jsonWriter.nullValue();
        return this;
    L16:
        if ((r6 instanceof Number) == false) goto L20;
        this.jsonWriter.value((Number) r6);
        return this;
    L20:
        if (r6.getClass().isArray() == false) goto L56;
        if ((r6 instanceof byte[]) == true) goto L24;
        this.jsonWriter.beginArray();
        if ((r6 instanceof int[]) == false) goto L31;
        int[] r8 = (int[]) r6;
        int r9 = r8.length;
    L28:
        if (r1 >= r9) goto L53;
        this.jsonWriter.value(r8[r1]);
        r1 = r1 + 1;
    L53:
        this.jsonWriter.endArray();
        return this;
    L31:
        if ((r6 instanceof long[]) == false) goto L36;
        long[] r10 = (long[]) r6;
        int r11 = r10.length;
    L33:
        if (r1 >= r11) goto L53;
        add(r10[r1]);
        r1 = r1 + 1;
        goto L33
    L36:
        if ((r6 instanceof double[]) == false) goto L41;
        double[] r12 = (double[]) r6;
        int r13 = r12.length;
    L38:
        if (r1 >= r13) goto L53;
        this.jsonWriter.value(r12[r1]);
        r1 = r1 + 1;
        goto L38
    L41:
        if ((r6 instanceof boolean[]) == false) goto L46;
        boolean[] r14 = (boolean[]) r6;
        int r15 = r14.length;
    L43:
        if (r1 >= r15) goto L53;
        this.jsonWriter.value(r14[r1]);
        r1 = r1 + 1;
        goto L43
    L46:
        if ((r6 instanceof Number[]) == false) goto L50;
        Number[] r16 = (Number[]) r6;
        int r17 = r16.length;
        int r0 = 0;
    L48:
        if (r0 >= r17) goto L53;
        add(r16[r0], false);
        r0 = r0 + 1;
        goto L48
    L50:
        Object[] r18 = (Object[]) r6;
        int r19 = r18.length;
        int r2 = 0;
    L51:
        if (r2 >= r19) goto L53;
        add(r18[r2], false);
        r2 = r2 + 1;
        goto L51
    L24:
        return add((byte[]) r6);
    L56:
        if ((r6 instanceof Collection) == false) goto L64;
        this.jsonWriter.beginArray();
        Iterator r20 = ((Collection) r6).iterator();
    L59:
        if (r20.hasNext() == false) goto L61;
        add(r20.next(), false);
        goto L59
    L61:
        this.jsonWriter.endArray();
        return this;
    L64:
        if ((r6 instanceof Map) == false) goto L76;
        this.jsonWriter.beginObject();
        Iterator r21 = ((Map) r6).entrySet().iterator();
    L67:
        if (r21.hasNext() == false) goto L74;
        Map.Entry r22 = (Map.Entry) r21.next();
        Object r3 = r22.getKey();
        add((String) r3, r22.getValue());     // Catch: ClassCastException -> L71
    L71:
        e = move-exception;
        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", new Object[]{r3, r3.getClass()}), e);
    L74:
        this.jsonWriter.endObject();
        return this;
    L76:
        ObjectEncoder<?> r4 = this.objectEncoders.get(r6.getClass());
        if (r4 != null) goto L79;
        ValueEncoder<?> r5 = this.valueEncoders.get(r6.getClass());
        if (r5 == null) goto L85;
        r5.encode(r6, this);
        return this;
    L85:
        if ((r6 instanceof Enum) == false) goto L89;
        add(((Enum) r6).name());
        return this;
    L89:
        return doEncode(this.fallbackEncoder, r6, r7);
    L79:
        return doEncode(r4, r6, r7);
    L5:
        if (cannotBeInline(r6) == false) goto L12;
        Object[] r23 = new Object[1];
        if (r6 != null) goto L9;
        Class<?> r24 = null;
    L10:
        r23[0] = r24;
        throw new EncodingException(String.format("%s cannot be encoded inline", r23));
    L9:
        r24 = r6.getClass();
        goto L10
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(@Nullable String r2) throws IOException {
        maybeUnNest();
        this.jsonWriter.value(r2);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(@NonNull String r2, double r3) throws IOException {
        maybeUnNest();
        this.jsonWriter.name(r2);
        return add(r3);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(@NonNull String r2, int r3) throws IOException {
        maybeUnNest();
        this.jsonWriter.name(r2);
        return add(r3);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(@NonNull String r2, long r3) throws IOException {
        maybeUnNest();
        this.jsonWriter.name(r2);
        return add(r3);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(@NonNull String r2, @Nullable Object r3) throws IOException {
        if (this.ignoreNullValues == false) goto L7;
        return internalAddIgnoreNullValues(r2, r3);
    L7:
        return internalAdd(r2, r3);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(@NonNull String r2, boolean r3) throws IOException {
        maybeUnNest();
        this.jsonWriter.name(r2);
        return add(r3);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(boolean r2) throws IOException {
        maybeUnNest();
        this.jsonWriter.value(r2);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public JsonValueObjectEncoderContext add(@Nullable byte[] r3) throws IOException {
        maybeUnNest();
        if (r3 != null) goto L5;
        this.jsonWriter.nullValue();
    L6:
        return this;
    L5:
        this.jsonWriter.value(Base64.encodeToString(r3, 2));
        goto L6
    }

    void close() throws IOException {
        maybeUnNest();
        this.jsonWriter.flush();
    }

    JsonValueObjectEncoderContext doEncode(ObjectEncoder<Object> r2, Object r3, boolean r4) throws IOException {
        if (r4 == true) goto L4;
        this.jsonWriter.beginObject();
    L4:
        r2.encode(r3, this);
        if (r4 == true) goto L7;
        this.jsonWriter.endObject();
    L7:
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext inline(@Nullable Object r2) throws IOException {
        return add(r2, true);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext nested(@NonNull FieldDescriptor r1) throws IOException {
        return nested(r1.getName());
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    public ObjectEncoderContext nested(@NonNull String r2) throws IOException {
        maybeUnNest();
        this.childContext = new JsonValueObjectEncoderContext(this);
        this.jsonWriter.name(r2);
        this.jsonWriter.beginObject();
        return this.childContext;
    }
}
