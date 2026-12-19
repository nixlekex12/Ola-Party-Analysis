package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.GeneratedMessageLite.b;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends com.google.protobuf.a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap;
    private int memoizedSerializedSize;
    protected j1 unknownFields;

    public static final enum MethodToInvoke extends Enum<MethodToInvoke> {
        private static final /* synthetic */ MethodToInvoke[] $VALUES = null;
        public static final MethodToInvoke BUILD_MESSAGE_INFO = null;
        public static final MethodToInvoke GET_DEFAULT_INSTANCE = null;
        public static final MethodToInvoke GET_MEMOIZED_IS_INITIALIZED = null;
        public static final MethodToInvoke GET_PARSER = null;
        public static final MethodToInvoke NEW_BUILDER = null;
        public static final MethodToInvoke NEW_MUTABLE_INSTANCE = null;
        public static final MethodToInvoke SET_MEMOIZED_IS_INITIALIZED = null;

        private static /* synthetic */ MethodToInvoke[] $values() {
            return new MethodToInvoke[]{GET_MEMOIZED_IS_INITIALIZED, SET_MEMOIZED_IS_INITIALIZED, BUILD_MESSAGE_INFO, NEW_MUTABLE_INSTANCE, NEW_BUILDER, GET_DEFAULT_INSTANCE, GET_PARSER};
        }

        static {
            GET_MEMOIZED_IS_INITIALIZED = new MethodToInvoke("GET_MEMOIZED_IS_INITIALIZED", 0);
            SET_MEMOIZED_IS_INITIALIZED = new MethodToInvoke("SET_MEMOIZED_IS_INITIALIZED", 1);
            BUILD_MESSAGE_INFO = new MethodToInvoke("BUILD_MESSAGE_INFO", 2);
            NEW_MUTABLE_INSTANCE = new MethodToInvoke("NEW_MUTABLE_INSTANCE", 3);
            NEW_BUILDER = new MethodToInvoke("NEW_BUILDER", 4);
            GET_DEFAULT_INSTANCE = new MethodToInvoke("GET_DEFAULT_INSTANCE", 5);
            GET_PARSER = new MethodToInvoke("GET_PARSER", 6);
            $VALUES = $values();
        }

        private MethodToInvoke(String r1, int r2) {
            super(r1, r2);
        }

        public static MethodToInvoke valueOf(String r1) {
            return (MethodToInvoke) Enum.valueOf(MethodToInvoke.class, r1);
        }

        public static MethodToInvoke[] values() {
            return (MethodToInvoke[]) $VALUES.clone();
        }
    }

    protected static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final byte[] asBytes;
        private final Class<?> messageClass;
        private final String messageClassName;

        SerializedForm(m0 r2) {
            Class<?> r0 = r2.getClass();
            this.messageClass = r0;
            this.messageClassName = r0.getName();
            this.asBytes = r2.toByteArray();
        }

        public static SerializedForm of(m0 r1) {
            return new SerializedForm(r1);
        }

        @Deprecated
        private Object readResolveFallback() throws ObjectStreamException {
            Field r0 = resolveMessageClass().getDeclaredField("defaultInstance");     // Catch: InvalidProtocolBufferException -> L4 IllegalAccessException -> L7 SecurityException -> L10 NoSuchFieldException -> L13 ClassNotFoundException -> L16
            r0.setAccessible(true);     // Catch: InvalidProtocolBufferException -> L4 IllegalAccessException -> L7 SecurityException -> L10 NoSuchFieldException -> L13 ClassNotFoundException -> L16
            return ((m0) r0.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
        L4:
            e = move-exception;
            throw new RuntimeException("Unable to understand proto buffer", e);
        L16:
            e = move-exception;
            throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e);
        L7:
            e = move-exception;
            throw new RuntimeException("Unable to call parsePartialFrom", e);
        L13:
            e = move-exception;
            throw new RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e);
        L10:
            e = move-exception;
            throw new RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e);
        }

        private Class<?> resolveMessageClass() throws ClassNotFoundException {
            Class<?> r0 = this.messageClass;
            if (r0 == null) goto L6;
            return r0;
        L6:
            return Class.forName(this.messageClassName);
        }

        protected Object readResolve() throws ObjectStreamException {
            Field r0 = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");     // Catch: InvalidProtocolBufferException -> L4 IllegalAccessException -> L7 SecurityException -> L10 NoSuchFieldException -> L13 ClassNotFoundException -> L15
            r0.setAccessible(true);     // Catch: InvalidProtocolBufferException -> L4 IllegalAccessException -> L7 SecurityException -> L10 NoSuchFieldException -> L13 ClassNotFoundException -> L15
            return ((m0) r0.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
        L4:
            e = move-exception;
            throw new RuntimeException("Unable to understand proto buffer", e);
        L15:
            e = move-exception;
            throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e);
        L7:
            e = move-exception;
            throw new RuntimeException("Unable to call parsePartialFrom", e);
        L10:
            e = move-exception;
            throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e);
        L14:
            return readResolveFallback();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType = null;

        static {
            int[] r0 = new int[WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = r0;
            r0[WireFormat.JavaType.MESSAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.ENUM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static abstract class b<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends com.google.protobuf.a.AbstractC0387a<MessageType, BuilderType> {
        private final MessageType defaultInstance;
        protected MessageType instance;

        protected b(MessageType r2) {
            this.defaultInstance = r2;
            if (r2.isMutable() == true) goto L7;
            this.instance = (MessageType) newMutableInstance();
            return;
        L7:
            throw new IllegalArgumentException("Default instance must be immutable.");
        }

        private static <MessageType> void mergeFromInstance(MessageType r1, MessageType r2) {
            x0.getInstance().schemaFor(r1).mergeFrom(r1, r2);
        }

        private MessageType newMutableInstance() {
            return (MessageType) this.defaultInstance.newMutableInstance();
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public final MessageType build() {
            MessageType r0 = (MessageType) buildPartial();
            if (r0.isInitialized() == false) goto L6;
            return r0;
        L6:
            throw com.google.protobuf.a.AbstractC0387a.newUninitializedMessageException(r0);
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0 build() {
            return build();
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public MessageType buildPartial() {
            if (this.instance.isMutable() == false) goto L5;
            this.instance.makeImmutable();
            return this.instance;
        L5:
            return this.instance;
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0 buildPartial() {
            return buildPartial();
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public final BuilderType clear() {
            if (this.defaultInstance.isMutable() == true) goto L7;
            this.instance = (MessageType) newMutableInstance();
            return this;
        L7:
            throw new IllegalArgumentException("Default instance must be immutable.");
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a clear() {
            return clear();
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public BuilderType clone() {
            BuilderType r0 = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            r0.instance = (MessageType) buildPartial();
            return r0;
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.a.AbstractC0387a clone() {
            return clone();
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a clone() {
            return clone();
        }

        @Override // com.google.protobuf.a.AbstractC0387a
        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object mo22clone() throws CloneNotSupportedException {
            return clone();
        }

        protected final void copyOnWrite() {
            if (this.instance.isMutable() == true) goto L6;
            copyOnWriteInternal();
            return;
        }

        protected void copyOnWriteInternal() {
            MessageType r0 = (MessageType) newMutableInstance();
            mergeFromInstance(r0, this.instance);
            this.instance = r0;
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a, com.google.protobuf.n0
        public MessageType getDefaultInstanceForType() {
            return this.defaultInstance;
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a, com.google.protobuf.n0
        public /* bridge */ /* synthetic */ m0 getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        protected BuilderType internalMergeFrom(MessageType r1) {
            return (BuilderType) mergeFrom(r1);
        }

        @Override // com.google.protobuf.a.AbstractC0387a
        protected /* bridge */ /* synthetic */ com.google.protobuf.a.AbstractC0387a internalMergeFrom(com.google.protobuf.a r1) {
            return internalMergeFrom((GeneratedMessageLite) r1);
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a, com.google.protobuf.n0
        public final boolean isInitialized() {
            return GeneratedMessageLite.isInitialized(this.instance, false);
        }

        public BuilderType mergeFrom(MessageType r2) {
            if (getDefaultInstanceForType().equals(r2) == false) goto L5;
            return this;
        L5:
            copyOnWrite();
            mergeFromInstance(this.instance, r2);
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public BuilderType mergeFrom(i r3, o r4) throws IOException {
            copyOnWrite();
            x0.getInstance().schemaFor(this.instance).mergeFrom(this.instance, j.forCodedInput(r3), r4);     // Catch: RuntimeException -> L5
            return this;
        L5:
            e = move-exception;
            if ((e.getCause() instanceof IOException) == true) goto L9;
            throw e;
        L9:
            throw ((IOException) e.getCause());
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public BuilderType mergeFrom(byte[] r2, int r3, int r4) throws InvalidProtocolBufferException {
            return (BuilderType) mergeFrom(r2, r3, r4, o.getEmptyRegistry());
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public BuilderType mergeFrom(byte[] r9, int r10, int r11, o r12) throws InvalidProtocolBufferException {
            copyOnWrite();
            x0.getInstance().schemaFor(this.instance).mergeFrom(this.instance, r9, r10, r10 + r11, new com.google.protobuf.e.b(r12));     // Catch: IOException -> L5 IndexOutOfBoundsException -> L8 InvalidProtocolBufferException -> L10
            return this;
        L10:
            e = move-exception;
            throw e;
        L5:
            e = move-exception;
            throw new RuntimeException("Reading from byte array should not throw IOException.", e);
        L9:
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.a.AbstractC0387a mergeFrom(i r1, o r2) throws IOException {
            return mergeFrom(r1, r2);
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.a.AbstractC0387a mergeFrom(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException {
            return mergeFrom(r1, r2, r3);
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.a.AbstractC0387a mergeFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
            return mergeFrom(r1, r2, r3, r4);
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(i r1, o r2) throws IOException {
            return mergeFrom(r1, r2);
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException {
            return mergeFrom(r1, r2, r3);
        }

        @Override // com.google.protobuf.a.AbstractC0387a, com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
            return mergeFrom(r1, r2, r3, r4);
        }
    }

    protected static class c<T extends GeneratedMessageLite<T, ?>> extends com.google.protobuf.b<T> {
        private final T defaultInstance;

        public c(T r1) {
            this.defaultInstance = r1;
        }

        @Override // com.google.protobuf.b, com.google.protobuf.v0
        public T parsePartialFrom(i r2, o r3) throws InvalidProtocolBufferException {
            return (T) GeneratedMessageLite.parsePartialFrom(this.defaultInstance, r2, r3);
        }

        @Override // com.google.protobuf.b, com.google.protobuf.v0
        public T parsePartialFrom(byte[] r2, int r3, int r4, o r5) throws InvalidProtocolBufferException {
            return (T) GeneratedMessageLite.access$200(this.defaultInstance, r2, r3, r4, r5);
        }

        @Override // com.google.protobuf.b, com.google.protobuf.v0
        public /* bridge */ /* synthetic */ m0 parsePartialFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
            return parsePartialFrom(r1, r2, r3, r4);
        }

        @Override // com.google.protobuf.b, com.google.protobuf.v0
        public /* bridge */ /* synthetic */ Object parsePartialFrom(i r1, o r2) throws InvalidProtocolBufferException {
            return parsePartialFrom(r1, r2);
        }

        @Override // com.google.protobuf.b, com.google.protobuf.v0
        public /* bridge */ /* synthetic */ Object parsePartialFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
            return parsePartialFrom(r1, r2, r3, r4);
        }
    }

    public static abstract class d<MessageType extends d<MessageType, BuilderType>, BuilderType> extends GeneratedMessageLite<MessageType, BuilderType> implements e<MessageType, BuilderType> {
        protected t<f> extensions;

        protected class a {
            private final Iterator<Map.Entry<f, Object>> iter;
            private final boolean messageSetWireFormat;
            private Map.Entry<f, Object> next;
            final /* synthetic */ d this$0;

            private a(d r2, boolean r3) {
                this.this$0 = r2;
                Iterator r4 = r2.extensions.iterator();
                this.iter = r4;
                if (r4.hasNext() == false) goto L5;
                this.next = (Map.Entry) r4.next();
            L5:
                this.messageSetWireFormat = r3;
            }

            /* synthetic */ a(d r1, boolean r2, a r3) {
                this(r1, r2);
            }

            public void writeUntil(int r4, CodedOutputStream r5) throws IOException {
            L2:
                Map.Entry<f, Object> r0 = this.next;
                if (r0 == null) goto L19;
                if (r0.getKey().getNumber() >= r4) goto L24;
                f r1 = this.next.getKey();
                if (this.messageSetWireFormat == true) goto L9;
            L13:
                t.writeField(r1, this.next.getValue(), r5);
            L15:
                if (this.iter.hasNext() == false) goto L17;
                Map.Entry<f, Object> r2 = this.iter.next();
            L18:
                this.next = r2;
                goto L2
            L17:
                r2 = null;
                goto L18
            L9:
                if (r1.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L13;
                if (r1.isRepeated() == true) goto L13;
                r5.writeMessageSetExtension(r1.getNumber(), (m0) this.next.getValue());
                goto L15
            L24:
                return;
            }
        }

        public d() {
            this.extensions = t.emptySet();
        }

        private void eagerlyMergeMessageSetExtension(i r8, g<?, ?> r9, o r10, int r11) throws IOException {
            parseExtension(r8, r10, r9, WireFormat.makeTag(r11, 2), r11);
        }

        private void mergeMessageSetExtensionFromBytes(ByteString r3, o r4, g<?, ?> r5) throws IOException {
            m0 r0 = (m0) this.extensions.getField(r5.descriptor);
            if (r0 == null) goto L5;
            m0.a r1 = r0.toBuilder();
        L6:
            if (r1 != null) goto L8;
            r1 = r5.getMessageDefaultInstance().newBuilderForType();
        L8:
            r1.mergeFrom(r3, r4);
            m0 r6 = r1.build();
            ensureExtensionsAreMutable().setField(r5.descriptor, r5.singularToFieldSetType(r6));
            return;
        L5:
            r1 = null;
            goto L6
        }

        private <MessageType extends m0> void mergeMessageSetExtensionFromCodedStream(MessageType r7, i r8, o r9) throws IOException {
            int r1 = 0;
            ByteString r2 = null;
            g<?, ?> r3 = null;
        L3:
            int r4 = r8.readTag();
            if (r4 == 0) goto L19;
            if (r4 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) goto L8;
            if (r4 == WireFormat.MESSAGE_SET_MESSAGE_TAG) goto L13;
            if (r8.skipField(r4) == true) goto L3;
        L13:
            if (r1 == 0) goto L16;
            if (r3 == null) goto L16;
            eagerlyMergeMessageSetExtension(r8, r3, r9, r1);
            r2 = null;
        L16:
            r2 = r8.readBytes();
            goto L3
        L8:
            r1 = r8.readUInt32();
            if (r1 == 0) goto L3;
            r3 = r9.findLiteExtensionByNumber(r7, r1);
        L19:
            r8.checkLastTagWas(WireFormat.MESSAGE_SET_ITEM_END_TAG);
            if (r2 == null) goto L42;
            if (r1 == 0) goto L43;
            if (r3 == null) goto L24;
            mergeMessageSetExtensionFromBytes(r2, r9, r3);
            return;
        L24:
            mergeLengthDelimitedField(r1, r2);
            return;
        L43:
            return;
        }

        private boolean parseExtension(i r6, o r7, g<?, ?> r8, int r9, int r10) throws IOException {
            int r0 = WireFormat.getTagWireType(r9);
            if (r8 != null) goto L7;
        L4:
            boolean r1 = true;
        L5:
            boolean r3 = false;
        L16:
            if (r1 == true) goto L18;
            ensureExtensionsAreMutable();
            if (r3 == false) goto L33;
            int r11 = r6.pushLimit(r6.readRawVarint32());
            if (r8.descriptor.getLiteType() != WireFormat.FieldType.ENUM) goto L30;
        L24:
            if (r6.getBytesUntilLimit() <= 0) goto L32;
            int r12 = r6.readEnum();
            x.c r13 = r8.descriptor.getEnumType().findValueByNumber(r12);
            if (r13 == null) goto L27;
            this.extensions.addRepeatedField(r8.descriptor, r8.singularToFieldSetType(r13));
            goto L24
        L27:
            return true;
        L32:
            r6.popLimit(r11);
        L59:
            return true;
        L30:
            if (r6.getBytesUntilLimit() <= 0) goto L32;
            Object r14 = t.readPrimitiveField(r6, r8.descriptor.getLiteType(), false);
            this.extensions.addRepeatedField(r8.descriptor, r14);
            goto L30
        L33:
            int r15 = a.$SwitchMap$com$google$protobuf$WireFormat$JavaType[r8.descriptor.getLiteJavaType().ordinal()];
            if (r15 != 1) goto L36;
            m0.a r16 = null;
            if (r8.descriptor.isRepeated() == true) goto L48;
            m0 r17 = (m0) this.extensions.getField(r8.descriptor);
            if (r17 == null) goto L48;
            r16 = r17.toBuilder();
        L48:
            if (r16 != null) goto L51;
            r16 = r8.getMessageDefaultInstance().newBuilderForType();
        L51:
            if (r8.descriptor.getLiteType() != WireFormat.FieldType.GROUP) goto L53;
            r6.readGroup(r8.getNumber(), r16, r7);
        L54:
            Object r18 = r16.build();
        L56:
            if (r8.descriptor.isRepeated() == false) goto L58;
            this.extensions.addRepeatedField(r8.descriptor, r8.singularToFieldSetType(r18));
            goto L59
        L58:
            this.extensions.setField(r8.descriptor, r8.singularToFieldSetType(r18));
            goto L59
        L53:
            r6.readMessage(r16, r7);
            goto L54
        L36:
            if (r15 == 2) goto L38;
            r18 = t.readPrimitiveField(r6, r8.descriptor.getLiteType(), false);
            goto L56
        L38:
            int r19 = r6.readEnum();
            x.c r20 = r8.descriptor.getEnumType().findValueByNumber(r19);
            if (r20 != null) goto L42;
            mergeVarintField(r10, r19);
            return true;
        L42:
            r18 = r20;
            goto L56
        L18:
            return parseUnknownField(r9, r6);
        L7:
            if (r0 != t.getWireFormatForFieldType(r8.descriptor.getLiteType(), false)) goto L9;
            r1 = false;
            goto L5
        L9:
            f r4 = r8.descriptor;
            if (r4.isRepeated == false) goto L4;
            if (r4.type.isPackable() == false) goto L4;
            if (r0 != t.getWireFormatForFieldType(r8.descriptor.getLiteType(), true)) goto L4;
            r1 = false;
            r3 = true;
            goto L16
        }

        private void verifyExtensionContainingType(g<MessageType, ?> r2) {
            if (r2.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) goto L6;
            return;
        L6:
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }

        @CanIgnoreReturnValue
        t<f> ensureExtensionsAreMutable() {
            if (this.extensions.isImmutable() == false) goto L6;
            this.extensions = this.extensions.clone();
        L6:
            return this.extensions;
        }

        protected boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        protected int extensionsSerializedSize() {
            return this.extensions.getSerializedSize();
        }

        protected int extensionsSerializedSizeAsMessageSet() {
            return this.extensions.getMessageSetSerializedSize();
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.a, com.google.protobuf.m0, com.google.protobuf.n0
        public /* bridge */ /* synthetic */ m0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.google.protobuf.GeneratedMessageLite.e
        public final <Type> Type getExtension(m<MessageType, Type> r3) {
            g<MessageType, ?> r4 = GeneratedMessageLite.access$000(r3);
            verifyExtensionContainingType(r4);
            Object r0 = this.extensions.getField(r4.descriptor);
            if (r0 != null) goto L7;
            return r4.defaultValue;
        L7:
            return (Type) r4.fromFieldSetType(r0);
        }

        @Override // com.google.protobuf.GeneratedMessageLite.e
        public final <Type> Type getExtension(m<MessageType, List<Type>> r3, int r4) {
            g<MessageType, ?> r5 = GeneratedMessageLite.access$000(r3);
            verifyExtensionContainingType(r5);
            return (Type) r5.singularFromFieldSetType(this.extensions.getRepeatedField(r5.descriptor, r4));
        }

        @Override // com.google.protobuf.GeneratedMessageLite.e
        public final <Type> int getExtensionCount(m<MessageType, List<Type>> r2) {
            g<MessageType, ?> r3 = GeneratedMessageLite.access$000(r2);
            verifyExtensionContainingType(r3);
            return this.extensions.getRepeatedFieldCount(r3.descriptor);
        }

        @Override // com.google.protobuf.GeneratedMessageLite.e
        public final <Type> boolean hasExtension(m<MessageType, Type> r2) {
            g<MessageType, ?> r3 = GeneratedMessageLite.access$000(r2);
            verifyExtensionContainingType(r3);
            return this.extensions.hasField(r3.descriptor);
        }

        protected final void mergeExtensionFields(MessageType r2) {
            if (this.extensions.isImmutable() == false) goto L5;
            this.extensions = this.extensions.clone();
        L5:
            this.extensions.mergeFrom(r2.extensions);
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.a, com.google.protobuf.m0
        public /* bridge */ /* synthetic */ m0.a newBuilderForType() {
            return super.newBuilderForType();
        }

        protected d<MessageType, BuilderType>.a newExtensionWriter() {
            return new a(this, false, null);
        }

        protected d<MessageType, BuilderType>.a newMessageSetExtensionWriter() {
            return new a(this, true, null);
        }

        protected <MessageType extends m0> boolean parseUnknownField(MessageType r7, i r8, o r9, int r10) throws IOException {
            int r5 = WireFormat.getTagFieldNumber(r10);
            return parseExtension(r8, r9, r9.findLiteExtensionByNumber(r7, r5), r10, r5);
        }

        protected <MessageType extends m0> boolean parseUnknownFieldAsMessageSet(MessageType r3, i r4, o r5, int r6) throws IOException {
            if (r6 != WireFormat.MESSAGE_SET_ITEM_TAG) goto L7;
            mergeMessageSetExtensionFromCodedStream(r3, r4, r5);
            return true;
        L7:
            if (WireFormat.getTagWireType(r6) != 2) goto L11;
            return parseUnknownField(r3, r4, r5, r6);
        L11:
            return r4.skipField(r6);
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.a, com.google.protobuf.m0
        public /* bridge */ /* synthetic */ m0.a toBuilder() {
            return super.toBuilder();
        }
    }

    public interface e<MessageType extends d<MessageType, BuilderType>, BuilderType> extends n0 {
        @Override // com.google.protobuf.n0
        /* synthetic */ m0 getDefaultInstanceForType();

        <Type> Type getExtension(m<MessageType, Type> r1);

        <Type> Type getExtension(m<MessageType, List<Type>> r1, int r2);

        <Type> int getExtensionCount(m<MessageType, List<Type>> r1);

        <Type> boolean hasExtension(m<MessageType, Type> r1);

        @Override // com.google.protobuf.n0
        /* synthetic */ boolean isInitialized();
    }

    static final class f implements t.c<f> {
        final x.d<?> enumTypeMap;
        final boolean isPacked;
        final boolean isRepeated;
        final int number;
        final WireFormat.FieldType type;

        f(x.d<?> r1, int r2, WireFormat.FieldType r3, boolean r4, boolean r5) {
            this.enumTypeMap = r1;
            this.number = r2;
            this.type = r3;
            this.isRepeated = r4;
            this.isPacked = r5;
        }

        public int compareTo(f r2) {
            return this.number - r2.number;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r1) {
            return compareTo((f) r1);
        }

        @Override // com.google.protobuf.t.c
        public x.d<?> getEnumType() {
            return this.enumTypeMap;
        }

        @Override // com.google.protobuf.t.c
        public WireFormat.JavaType getLiteJavaType() {
            return this.type.getJavaType();
        }

        @Override // com.google.protobuf.t.c
        public WireFormat.FieldType getLiteType() {
            return this.type;
        }

        @Override // com.google.protobuf.t.c
        public int getNumber() {
            return this.number;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.t.c
        public m0.a internalMergeFrom(m0.a r1, m0 r2) {
            return ((b) r1).mergeFrom((GeneratedMessageLite) r2);
        }

        @Override // com.google.protobuf.t.c
        public boolean isPacked() {
            return this.isPacked;
        }

        @Override // com.google.protobuf.t.c
        public boolean isRepeated() {
            return this.isRepeated;
        }
    }

    public static class g<ContainingType extends m0, Type> extends m<ContainingType, Type> {
        final ContainingType containingTypeDefaultInstance;
        final Type defaultValue;
        final f descriptor;
        final m0 messageDefaultInstance;

        g(ContainingType r2, Type r3, m0 r4, f r5, Class r6) {
            if (r2 == null) goto L13;
            if (r5.getLiteType() != WireFormat.FieldType.MESSAGE) goto L10;
            if (r4 != null) goto L10;
            throw new IllegalArgumentException("Null messageDefaultInstance");
        L10:
            this.containingTypeDefaultInstance = r2;
            this.defaultValue = r3;
            this.messageDefaultInstance = r4;
            this.descriptor = r5;
            return;
        L13:
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }

        Object fromFieldSetType(Object r3) {
            if (this.descriptor.isRepeated() == false) goto L13;
            if (this.descriptor.getLiteJavaType() != WireFormat.JavaType.ENUM) goto L11;
            ArrayList r0 = new ArrayList();
            Iterator r4 = ((List) r3).iterator();
        L8:
            if (r4.hasNext() == false) goto L10;
            r0.add(singularFromFieldSetType(r4.next()));
            goto L8
        L10:
            return r0;
        L11:
            return r3;
        L13:
            return singularFromFieldSetType(r3);
        }

        public ContainingType getContainingTypeDefaultInstance() {
            return this.containingTypeDefaultInstance;
        }

        @Override // com.google.protobuf.m
        public Type getDefaultValue() {
            return this.defaultValue;
        }

        @Override // com.google.protobuf.m
        public WireFormat.FieldType getLiteType() {
            return this.descriptor.getLiteType();
        }

        @Override // com.google.protobuf.m
        public m0 getMessageDefaultInstance() {
            return this.messageDefaultInstance;
        }

        @Override // com.google.protobuf.m
        public int getNumber() {
            return this.descriptor.getNumber();
        }

        @Override // com.google.protobuf.m
        public boolean isRepeated() {
            return this.descriptor.isRepeated;
        }

        Object singularFromFieldSetType(Object r3) {
            if (this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM) goto L5;
            return r3;
        L5:
            return this.descriptor.enumTypeMap.findValueByNumber(((Integer) r3).intValue());
        }

        Object singularToFieldSetType(Object r3) {
            if (this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM) goto L5;
            return r3;
        L5:
            return Integer.valueOf(((x.c) r3).getNumber());
        }

        Object toFieldSetType(Object r3) {
            if (this.descriptor.isRepeated() == false) goto L13;
            if (this.descriptor.getLiteJavaType() != WireFormat.JavaType.ENUM) goto L11;
            ArrayList r0 = new ArrayList();
            Iterator r4 = ((List) r3).iterator();
        L8:
            if (r4.hasNext() == false) goto L10;
            r0.add(singularToFieldSetType(r4.next()));
            goto L8
        L10:
            return r0;
        L11:
            return r3;
        L13:
            return singularToFieldSetType(r3);
        }
    }

    static {
        defaultInstanceMap = new ConcurrentHashMap();
    }

    public GeneratedMessageLite() {
        this.memoizedSerializedSize = -1;
        this.unknownFields = j1.getDefaultInstance();
    }

    static /* synthetic */ g access$000(m r0) {
        return checkIsLite(r0);
    }

    static /* synthetic */ GeneratedMessageLite access$200(GeneratedMessageLite r0, byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
        return parsePartialFrom(r0, r1, r2, r3, r4);
    }

    private static <MessageType extends d<MessageType, BuilderType>, BuilderType, T> g<MessageType, T> checkIsLite(m<MessageType, T> r1) {
        if (r1.isLite() == false) goto L7;
        return (g) r1;
    L7:
        throw new IllegalArgumentException("Expected a lite extension.");
    }

    private static <T extends GeneratedMessageLite<T, ?>> T checkMessageInitialized(T r1) throws InvalidProtocolBufferException {
        if (r1 != null) goto L4;
    L8:
        return r1;
    L4:
        if (r1.isInitialized() == true) goto L8;
        throw r1.newUninitializedMessageException().asInvalidProtocolBufferException().setUnfinishedMessage(r1);
    }

    private int computeSerializedSize(c1<?> r1) {
        if (r1 != null) goto L6;
        return x0.getInstance().schemaFor(this).getSerializedSize(this);
    L6:
        return r1.getSerializedSize(this);
    }

    protected static x.a emptyBooleanList() {
        return com.google.protobuf.f.emptyList();
    }

    protected static x.b emptyDoubleList() {
        return l.emptyList();
    }

    protected static x.f emptyFloatList() {
        return u.emptyList();
    }

    protected static x.g emptyIntList() {
        return w.emptyList();
    }

    protected static x.h emptyLongList() {
        return e0.emptyList();
    }

    protected static <E> x.i<E> emptyProtobufList() {
        return y0.emptyList();
    }

    private final void ensureUnknownFieldsInitialized() {
        if (this.unknownFields != j1.getDefaultInstance()) goto L6;
        this.unknownFields = j1.newInstance();
        return;
    }

    static <T extends GeneratedMessageLite<?, ?>> T getDefaultInstance(Class<T> r3) {
        GeneratedMessageLite<?, ?> r0 = defaultInstanceMap.get(r3);
        if (r0 == null) goto L16;
    L9:
        if (r0 != null) goto L15;
        r0 = (T) ((GeneratedMessageLite) m1.allocateInstance(r3)).getDefaultInstanceForType();
        if (r0 == null) goto L14;
        defaultInstanceMap.put(r3, r0);
        goto L15
    L14:
        throw new IllegalStateException();
    L15:
        return (T) r0;
    L16:
        Class.forName(r3.getName(), true, r3.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r0 = defaultInstanceMap.get(r3);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    static Method getMethodOrDie(Class r3, String r4, Class... r5) {
        return r3.getMethod(r4, r5);
    L4:
        e = move-exception;
        throw new RuntimeException("Generated message class \"" + r3.getName() + "\" missing method \"" + r4 + "\".", e);
    }

    static Object invokeOrDie(Method r0, Object r1, Object... r2) {
        return r0.invoke(r1, r2);
    L15:
        e = move-exception;
        throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
    L4:
        e = move-exception;
        Throwable r3 = e.getCause();
        if ((r3 instanceof RuntimeException) == true) goto L14;
        if ((r3 instanceof Error) == false) goto L12;
        throw ((Error) r3);
    L12:
        throw new RuntimeException("Unexpected exception thrown by generated accessor method.", r3);
    L14:
        throw ((RuntimeException) r3);
    }

    protected static final <T extends GeneratedMessageLite<T, ?>> boolean isInitialized(T r2, boolean r3) {
        byte r0 = ((Byte) r2.dynamicMethod(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 != 0) goto L8;
        return false;
    L8:
        boolean r1 = x0.getInstance().schemaFor(r2).isInitialized(r2);
        if (r3 == false) goto L15;
        MethodToInvoke r4 = MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED;
        if (r1 == false) goto L13;
        Object r5 = r2;
    L14:
        r2.dynamicMethod(r4, r5);
        goto L15
    L13:
        r5 = null;
    L15:
        return r1;
    }

    protected static x.a mutableCopy(x.a r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.mutableCopyWithCapacity(r2);
    L5:
        r2 = r0 * 2;
        goto L7
    }

    protected static x.b mutableCopy(x.b r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.mutableCopyWithCapacity(r2);
    L5:
        r2 = r0 * 2;
        goto L7
    }

    protected static x.f mutableCopy(x.f r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.mutableCopyWithCapacity(r2);
    L5:
        r2 = r0 * 2;
        goto L7
    }

    protected static x.g mutableCopy(x.g r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.mutableCopyWithCapacity(r2);
    L5:
        r2 = r0 * 2;
        goto L7
    }

    protected static x.h mutableCopy(x.h r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.mutableCopyWithCapacity(r2);
    L5:
        r2 = r0 * 2;
        goto L7
    }

    protected static <E> x.i<E> mutableCopy(x.i<E> r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.mutableCopyWithCapacity(r2);
    L5:
        r2 = r0 * 2;
        goto L7
    }

    protected static Object newMessageInfo(m0 r1, String r2, Object[] r3) {
        return new a1(r1, r2, r3);
    }

    public static <ContainingType extends m0, Type> g<ContainingType, Type> newRepeatedGeneratedExtension(ContainingType r13, m0 r14, x.d<?> r15, int r16, WireFormat.FieldType r17, boolean r18, Class r19) {
        return new g(r13, Collections.emptyList(), r14, new f(r15, r16, r17, true, r18), r19);
    }

    public static <ContainingType extends m0, Type> g<ContainingType, Type> newSingularGeneratedExtension(ContainingType r8, Type r9, m0 r10, x.d<?> r11, int r12, WireFormat.FieldType r13, Class r14) {
        return new g(r8, r9, r10, new f(r11, r12, r13, false, false), r14);
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T parseDelimitedFrom(T r1, InputStream r2) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(r1, r2, o.getEmptyRegistry()));
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T parseDelimitedFrom(T r0, InputStream r1, o r2) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(r0, r1, r2));
    }

    public static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T r1, ByteString r2) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parseFrom(r1, r2, o.getEmptyRegistry()));
    }

    public static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T r0, ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(r0, r1, r2));
    }

    public static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T r1, i r2) throws InvalidProtocolBufferException {
        return (T) parseFrom(r1, r2, o.getEmptyRegistry());
    }

    public static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T r0, i r1, o r2) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(r0, r1, r2));
    }

    public static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T r1, InputStream r2) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(r1, i.newInstance(r2), o.getEmptyRegistry()));
    }

    public static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T r0, InputStream r1, o r2) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(r0, i.newInstance(r1), r2));
    }

    public static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T r1, ByteBuffer r2) throws InvalidProtocolBufferException {
        return (T) parseFrom(r1, r2, o.getEmptyRegistry());
    }

    public static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T r0, ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parseFrom(r0, i.newInstance(r1), r2));
    }

    public static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T r3, byte[] r4) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(r3, r4, 0, r4.length, o.getEmptyRegistry()));
    }

    public static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T r2, byte[] r3, o r4) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(r2, r3, 0, r3.length, r4));
    }

    private static <T extends GeneratedMessageLite<T, ?>> T parsePartialDelimitedFrom(T r2, InputStream r3, o r4) throws InvalidProtocolBufferException {
        int r0 = r3.read();     // Catch: IOException -> L13 InvalidProtocolBufferException -> L16
        if (r0 != (-1)) goto L6;
        return null;
    L6:
        i r5 = i.newInstance(new com.google.protobuf.a.AbstractC0387a.C0388a(r3, i.readRawVarint32(r0, r3)));
        T r6 = (T) parsePartialFrom(r2, r5, r4);
        r5.checkLastTagWas(0);     // Catch: InvalidProtocolBufferException -> L10
        return r6;
    L10:
        e = move-exception;
        throw e.setUnfinishedMessage(r6);
    L16:
        e = move-exception;
        if (e.getThrownFromInputStream() == true) goto L20;
        throw e;
    L20:
        throw new InvalidProtocolBufferException(e);
    L13:
        e = move-exception;
        throw new InvalidProtocolBufferException(e);
    }

    private static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T r0, ByteString r1, o r2) throws InvalidProtocolBufferException {
        i r3 = r1.newCodedInput();
        T r4 = (T) parsePartialFrom(r0, r3, r2);
        r3.checkLastTagWas(0);     // Catch: InvalidProtocolBufferException -> L5
        return r4;
    L5:
        e = move-exception;
        throw e.setUnfinishedMessage(r4);
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T r1, i r2) throws InvalidProtocolBufferException {
        return (T) parsePartialFrom(r1, r2, o.getEmptyRegistry());
    }

    static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T r1, i r2, o r3) throws InvalidProtocolBufferException {
        T r4 = (T) r1.newMutableInstance();
        c1 r0 = x0.getInstance().schemaFor(r4);     // Catch: RuntimeException -> L5 IOException -> L11 UninitializedMessageException -> L18 InvalidProtocolBufferException -> L21
        r0.mergeFrom(r4, j.forCodedInput(r2), r3);     // Catch: RuntimeException -> L5 IOException -> L11 UninitializedMessageException -> L18 InvalidProtocolBufferException -> L21
        r0.makeImmutable(r4);     // Catch: RuntimeException -> L5 IOException -> L11 UninitializedMessageException -> L18 InvalidProtocolBufferException -> L21
        return r4;
    L21:
        e = e;
        if (e.getThrownFromInputStream() == false) goto L26;
        e = new InvalidProtocolBufferException(e);
    L26:
        throw e.setUnfinishedMessage(r4);
    L18:
        e = move-exception;
        throw e.asInvalidProtocolBufferException().setUnfinishedMessage(r4);
    L11:
        e = move-exception;
        if ((e.getCause() instanceof InvalidProtocolBufferException) == false) goto L17;
        throw ((InvalidProtocolBufferException) e.getCause());
    L17:
        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(r4);
    L5:
        e = move-exception;
        if ((e.getCause() instanceof InvalidProtocolBufferException) == true) goto L9;
        throw e;
    L9:
        throw ((InvalidProtocolBufferException) e.getCause());
    }

    private static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T r7, byte[] r8, int r9, int r10, o r11) throws InvalidProtocolBufferException {
        T r12 = (T) r7.newMutableInstance();
        c1 r6 = x0.getInstance().schemaFor(r12);     // Catch: IndexOutOfBoundsException -> L5 IOException -> L7 UninitializedMessageException -> L14 InvalidProtocolBufferException -> L17
        r6.mergeFrom(r12, r8, r9, r9 + r10, new com.google.protobuf.e.b(r11));     // Catch: IndexOutOfBoundsException -> L5 IOException -> L7 UninitializedMessageException -> L14 InvalidProtocolBufferException -> L17
        r6.makeImmutable(r12);     // Catch: IndexOutOfBoundsException -> L5 IOException -> L7 UninitializedMessageException -> L14 InvalidProtocolBufferException -> L17
        return r12;
    L17:
        e = e;
        if (e.getThrownFromInputStream() == false) goto L22;
        e = new InvalidProtocolBufferException(e);
    L22:
        throw e.setUnfinishedMessage(r12);
    L14:
        e = move-exception;
        throw e.asInvalidProtocolBufferException().setUnfinishedMessage(r12);
    L7:
        e = move-exception;
        if ((e.getCause() instanceof InvalidProtocolBufferException) == false) goto L13;
        throw ((InvalidProtocolBufferException) e.getCause());
    L13:
        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(r12);
    L6:
        throw InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(r12);
    }

    protected static <T extends GeneratedMessageLite<?, ?>> void registerDefaultInstance(Class<T> r1, T r2) {
        r2.markImmutable();
        defaultInstanceMap.put(r1, r2);
    }

    Object buildMessageInfo() throws Exception {
        return dynamicMethod(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Integer.MAX_VALUE);
    }

    int computeHashCode() {
        return x0.getInstance().schemaFor(this).hashCode(this);
    }

    protected final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(MethodToInvoke.NEW_BUILDER);
    }

    protected final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType createBuilder(MessageType r2) {
        return (BuilderType) createBuilder().mergeFrom(r2);
    }

    protected Object dynamicMethod(MethodToInvoke r2) {
        return dynamicMethod(r2, null, null);
    }

    @CanIgnoreReturnValue
    protected Object dynamicMethod(MethodToInvoke r2, Object r3) {
        return dynamicMethod(r2, r3, null);
    }

    protected abstract Object dynamicMethod(MethodToInvoke r1, Object r2, Object r3);

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (getClass() == r4.getClass()) goto L12;
        return false;
    L12:
        return x0.getInstance().schemaFor(this).equals(this, (GeneratedMessageLite) r4);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.m0, com.google.protobuf.n0
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) dynamicMethod(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.m0, com.google.protobuf.n0
    public /* bridge */ /* synthetic */ m0 getDefaultInstanceForType() {
        return getDefaultInstanceForType();
    }

    int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    @Override // com.google.protobuf.a
    int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.m0
    public final v0<MessageType> getParserForType() {
        return (v0) dynamicMethod(MethodToInvoke.GET_PARSER);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.m0
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    @Override // com.google.protobuf.a
    int getSerializedSize(c1 r4) {
        if (isMutable() == false) goto L10;
        int r5 = computeSerializedSize(r4);
        if (r5 < 0) goto L8;
        return r5;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r5);
    L10:
        if (getMemoizedSerializedSize() != Integer.MAX_VALUE) goto L12;
        int r6 = computeSerializedSize(r4);
        setMemoizedSerializedSize(r6);
        return r6;
    L12:
        return getMemoizedSerializedSize();
    }

    public int hashCode() {
        if (isMutable() == false) goto L7;
        return computeHashCode();
    L7:
        if (hashCodeIsNotMemoized() == false) goto L10;
        setMemoizedHashCode(computeHashCode());
    L10:
        return getMemoizedHashCode();
    }

    boolean hashCodeIsNotMemoized() {
        if (getMemoizedHashCode() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.m0, com.google.protobuf.n0
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    boolean isMutable() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    protected void makeImmutable() {
        x0.getInstance().schemaFor(this).makeImmutable(this);
        markImmutable();
    }

    void markImmutable() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    protected void mergeLengthDelimitedField(int r2, ByteString r3) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.mergeLengthDelimitedField(r2, r3);
    }

    protected final void mergeUnknownFields(j1 r2) {
        this.unknownFields = j1.mutableCopyOf(this.unknownFields, r2);
    }

    protected void mergeVarintField(int r2, int r3) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.mergeVarintField(r2, r3);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.m0
    public final BuilderType newBuilderForType() {
        return (BuilderType) dynamicMethod(MethodToInvoke.NEW_BUILDER);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.m0
    public /* bridge */ /* synthetic */ m0.a newBuilderForType() {
        return newBuilderForType();
    }

    MessageType newMutableInstance() {
        return (MessageType) dynamicMethod(MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    protected boolean parseUnknownField(int r3, i r4) throws IOException {
        if (WireFormat.getTagWireType(r3) != 4) goto L6;
        return false;
    L6:
        ensureUnknownFieldsInitialized();
        return this.unknownFields.mergeFieldFrom(r3, r4);
    }

    void setMemoizedHashCode(int r1) {
        this.memoizedHashCode = r1;
    }

    @Override // com.google.protobuf.a
    void setMemoizedSerializedSize(int r4) {
        if (r4 < 0) goto L6;
        this.memoizedSerializedSize = (r4 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        return;
    L6:
        throw new IllegalStateException("serialized size must be non-negative, was " + r4);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.m0
    public final BuilderType toBuilder() {
        return (BuilderType) ((b) dynamicMethod(MethodToInvoke.NEW_BUILDER)).mergeFrom(this);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.m0
    public /* bridge */ /* synthetic */ m0.a toBuilder() {
        return toBuilder();
    }

    public String toString() {
        return "";
    }

    @Override // com.google.protobuf.a, com.google.protobuf.m0
    public void writeTo(CodedOutputStream r2) throws IOException {
        x0.getInstance().schemaFor(this).writeTo(this, k.forCodedOutput(r2));
    }
}
