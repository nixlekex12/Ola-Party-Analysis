package com.squareup.wire.internal;

import android.util.Log;
import com.squareup.wire.EnumAdapter;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RuntimeMessageAdapter<M extends Message<M, B>, B extends Message.Builder<M, B>> extends ProtoAdapter<M> {
    public static final Companion Companion = null;
    private static final String REDACTED = "██";
    private final Class<B> builderType;

    @NotNull
    private final Map<Integer, FieldBinding<M, B>> fieldBindings;
    private final Class<M> messageType;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private final <M extends Message<M, B>, B extends Message.Builder<M, B>> Class<B> getBuilderType(Class<M> r4) {
            return (Class<B>) Class.forName(r4.getName() + "$Builder");
        L5:
            throw new IllegalArgumentException("No builder class found for message type " + r4.getName());
        }

        @JvmStatic
        @NotNull
        public final <M extends Message<M, B>, B extends Message.Builder<M, B>> RuntimeMessageAdapter<M, B> create(@NotNull Class<M> r11) {
            Intrinsics.g(r11, "messageType");
            Class<B> r0 = getBuilderType(r11);
            LinkedHashMap r1 = new LinkedHashMap();
            Field[] r2 = r11.getDeclaredFields();
            int r3 = r2.length;
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L8;
            Field r5 = r2[r4];
            WireField r6 = (WireField) r5.getAnnotation(WireField.class);
            if (r6 == null) goto L7;
            Integer r7 = Integer.valueOf(r6.tag());
            Intrinsics.d(r5, "messageField");
            r1.put(r7, new FieldBinding(r6, r5, r0));
        L7:
            r4 = r4 + 1;
            goto L3
        L8:
            Map r8 = Collections.unmodifiableMap(r1);
            Intrinsics.d(r8, "Collections.unmodifiableMap(fieldBindings)");
            return new RuntimeMessageAdapter(r11, r0, r8);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public RuntimeMessageAdapter(@NotNull Class<M> r3, @NotNull Class<B> r4, @NotNull Map<Integer, FieldBinding<M, B>> r5) {
        Intrinsics.g(r3, "messageType");
        Intrinsics.g(r4, "builderType");
        Intrinsics.g(r5, "fieldBindings");
        super(FieldEncoding.LENGTH_DELIMITED, a.c(r3));
        this.messageType = r3;
        this.builderType = r4;
        this.fieldBindings = r5;
    }

    @JvmStatic
    @NotNull
    public static final <M extends Message<M, B>, B extends Message.Builder<M, B>> RuntimeMessageAdapter<M, B> create(@NotNull Class<M> r1) {
        return Companion.create(r1);
    }

    private final void setDefaultInstanceFlag(Message<?, ?> r3, boolean r4) {
        Field r0 = r3.getClass().getDeclaredField("__isDefaultInstance");     // Catch: Exception -> L4
        Intrinsics.d(r0, "defaultInstanceField");     // Catch: Exception -> L4
        r0.setAccessible(true);     // Catch: Exception -> L4
        r0.set(r3, Boolean.valueOf(r4));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.wire.ProtoAdapter
    @NotNull
    public M decode(@NotNull ProtoReader r14) throws IOException {
        Intrinsics.g(r14, "reader");
        Message.Builder r0 = newBuilder();
        long r1 = r14.beginMessage();
        ArrayList r3 = new ArrayList();
        boolean r5 = true;
    L3:
        int r6 = r14.nextTag();
        if (r6 == (-1)) goto L5;
        FieldEncoding r7 = r14.peekFieldEncoding();
        if (r7 != null) goto L22;
        Intrinsics.r();
    L22:
        FieldBinding<M, B> r8 = this.fieldBindings.get(Integer.valueOf(r6));
        if (r8 != null) goto L24;
        r0.addUnknownField(r6, r7, r7.rawProtoAdapter().decode(r14));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L40
        goto L3
    L24:
        r5 = false;
        if (r8.isMap() == false) goto L28;
        ProtoAdapter<?> r9 = r8.adapter$wire_runtime();     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L40
    L44:
    L30:
        if ((r9 instanceof EnumAdapter) == false) goto L32;
        int r10 = r14.readVarint32();     // Catch: ProtocolException -> L37 ProtoAdapter.EnumConstantNotFoundException -> L40
        Object r11 = ((EnumAdapter) r9).decode(r10);     // Catch: ProtocolException -> L37 ProtoAdapter.EnumConstantNotFoundException -> L40
        r8.setEnumValue(r0, r10);     // Catch: ProtocolException -> L37 ProtoAdapter.EnumConstantNotFoundException -> L40
    L33:
        if (r11 == null) goto L35;
        r8.value$wire_runtime(r0, r11);     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L40
        boolean r12 = r11 instanceof Message;     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L40
    L36:
        r3.add(Integer.valueOf(r6));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L40
        goto L3
    L35:
        r8.defaultValue$wire_runtime(r0);     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L40
        goto L36
    L32:
        r11 = r9.decode(r14);     // Catch: ProtocolException -> L37 ProtoAdapter.EnumConstantNotFoundException -> L40
    L37:
        Log.e("RuntimeMessageAdapter", r8.getName() + " , tag = " + r6 + " , adapter ， fieldBinding.label " + r8.getLabel() + ".fieldEncoding =" + r9.getFieldEncoding$wire_runtime() + " , fieldEncoding = " + r7);     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L40
        r14.readUnknownField(r6);     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L40
        goto L3
    L28:
        r9 = r8.singleAdapter();     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L40
    L40:
        e = move-exception;
        r0.addUnknownField(r6, FieldEncoding.VARINT, Long.valueOf(e.value));
        goto L3
    L5:
        r14.endMessageAndGetUnknownFields(r1);
        Iterator<T> r15 = this.fieldBindings.values().iterator();
    L7:
        if (r15.hasNext() == false) goto L15;
        FieldBinding r2 = (FieldBinding) r15.next();
        if (r2.getReturnDefaultValue() == false) goto L7;
        if (r3.contains(Integer.valueOf(r2.getTag())) == true) goto L7;
        if (r2.getFromBuilder$wire_runtime(r0) != null) goto L7;
        r2.defaultValue$wire_runtime(r0);
        goto L7
    L15:
        M r16 = (M) r0.build();
        if (r5 == false) goto L18;
        setDefaultInstanceFlag(r16, true);
    L18:
        return r16;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object decode(ProtoReader r1) {
        return decode(r1);
    }

    public void encode(@NotNull ProtoWriter r6, @NotNull M r7) throws IOException {
        Intrinsics.g(r6, "writer");
        Intrinsics.g(r7, "value");
        Iterator<FieldBinding<M, B>> r0 = this.fieldBindings.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L19;
        FieldBinding<M, B> r1 = r0.next();
        Object r2 = r1.get(r7);
        if (r2 == null) goto L4;
        if (r1.isMap() == false) goto L10;
        ProtoAdapter<?> r3 = r1.adapter$wire_runtime();
    L12:
        if (r1.getLabel().isRepeated() == true) goto L18;
        if ((r3 instanceof EnumAdapter) == false) goto L18;
        int r4 = r1.getEnumValue(r7);
        if (r4 == (-1)) goto L4;
        ((EnumAdapter) r3).encodeWithTag(r6, r1.getTag(), Integer.valueOf(r4));
    L18:
        r1.adapter$wire_runtime().encodeWithTag(r6, r1.getTag(), r2);
        goto L4
    L10:
        r3 = r1.singleAdapter();
        goto L12
    L19:
        r6.writeBytes(r7.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, Object r2) {
        encode(r1, (Message) r2);
    }

    public int encodedSize(@NotNull M r7) {
        Intrinsics.g(r7, "value");
        int r0 = r7.getCachedSerializedSize$wire_runtime();
        if (r0 == 0) goto L5;
        return r0;
    L5:
        int r1 = 0;
        Iterator<FieldBinding<M, B>> r2 = this.fieldBindings.values().iterator();
    L7:
        if (r2.hasNext() == false) goto L23;
        FieldBinding<M, B> r3 = r2.next();
        Object r4 = r3.get(r7);
        if (r4 == null) goto L7;
        if (r3.isMap() == false) goto L13;
        ProtoAdapter<?> r5 = r3.adapter$wire_runtime();
    L15:
        if (r3.getLabel().isRepeated() == true) goto L21;
        if ((r5 instanceof EnumAdapter) == false) goto L21;
        int r6 = r3.getEnumValue(r7);
        if (r6 == (-1)) goto L7;
        int r8 = ((EnumAdapter) r5).encodedSizeWithTag(r3.getTag(), Integer.valueOf(r6));
    L22:
        r1 = r1 + r8;
    L21:
        r8 = r3.adapter$wire_runtime().encodedSizeWithTag(r3.getTag(), r4);
        goto L22
    L13:
        r5 = r3.singleAdapter();
        goto L15
    L23:
        int r9 = r1 + r7.unknownFields().size();
        r7.setCachedSerializedSize$wire_runtime(r9);
        return r9;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ int encodedSize(Object r1) {
        return encodedSize((Message) r1);
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof RuntimeMessageAdapter) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(((RuntimeMessageAdapter) r2).messageType, this.messageType) == false) goto L7;
        return true;
    }

    @NotNull
    public final Map<Integer, FieldBinding<M, B>> getFieldBindings() {
        return this.fieldBindings;
    }

    public int hashCode() {
        return this.messageType.hashCode();
    }

    @NotNull
    public final B newBuilder() {
        B r0 = this.builderType.newInstance();
        Intrinsics.d(r0, "builderType.newInstance()");
        return r0;
    }

    @NotNull
    public M redact(@NotNull M r6) {
        Intrinsics.g(r6, "value");
        Message.Builder r7 = r6.newBuilder();
        Iterator<FieldBinding<M, B>> r0 = this.fieldBindings.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L41;
        FieldBinding<M, B> r1 = r0.next();
        Class r3 = null;
        String r4 = null;
        r4 = null;
        if (r1.getRedacted() == true) goto L8;
    L16:
        c<?> r5 = r1.singleAdapter().getType();
        if (r5 == null) goto L19;
        r3 = a.b(r5);
    L19:
        boolean r2 = Message.class.isAssignableFrom(r3);
        if (r1.getRedacted() == true) goto L37;
        if (r2 == false) goto L25;
        if (r1.getLabel().isRepeated() == false) goto L37;
    L25:
        if (r2 == false) goto L4;
        if (r1.getLabel().isRepeated() == false) goto L4;
        Object r8 = r1.getFromBuilder$wire_runtime(r7);
        if (r8 == null) goto L36;
        List r9 = (List) r8;
        ProtoAdapter<?> r10 = r1.singleAdapter();
        if (r10 == null) goto L34;
        Object r11 = Internal.m34redactElements(r9, r10);
    L40:
        r1.set(r7, r11);
        goto L4
    L34:
        throw new TypeCastException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
    L36:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
    L37:
        Object r12 = r1.getFromBuilder$wire_runtime(r7);
        if (r12 == null) goto L4;
        r11 = r1.adapter$wire_runtime().redact(r12);
        goto L40
    L8:
        if (r1.getLabel() != WireField.Label.REQUIRED) goto L16;
        StringBuilder r13 = new StringBuilder();
        r13.append("Field '");
        r13.append(r1.getName());
        r13.append("' in ");
        c<?> r14 = getType();
        if (r14 == null) goto L14;
        Class r15 = a.b(r14);
        if (r15 == null) goto L14;
        r4 = r15.getName();
    L14:
        r13.append(r4);
        r13.append(" is required and ");
        r13.append("cannot be redacted.");
        throw new UnsupportedOperationException(r13.toString());
    L41:
        r7.clearUnknownFields();
        return (M) r7.build();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ Object redact(Object r1) {
        return redact((Message) r1);
    }

    @NotNull
    public String toString(@NotNull M r6) {
        Intrinsics.g(r6, "value");
        StringBuilder r0 = new StringBuilder();
        Iterator<FieldBinding<M, B>> r1 = this.fieldBindings.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L11;
        FieldBinding<M, B> r2 = r1.next();
        Object r3 = r2.get(r6);
        if (r3 == null) goto L4;
        r0.append(", ");
        r0.append(r2.getName());
        r0.append('=');
        if (r2.getRedacted() == false) goto L10;
        r3 = REDACTED;
    L10:
        r0.append(r3);
        goto L4
    L11:
        r0.replace(0, 2, this.messageType.getSimpleName() + '{');
        String r7 = r0.toString();
        Intrinsics.d(r7, "StringBuilder().apply(builderAction).toString()");
        return r7;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public /* bridge */ /* synthetic */ String toString(Object r1) {
        return toString((Message) r1);
    }
}
