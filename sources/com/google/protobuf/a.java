package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0387a;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0387a<MessageType, BuilderType>> implements m0 {
    protected int memoizedHashCode;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0387a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0387a<MessageType, BuilderType>> implements m0.a {

        /* JADX INFO: renamed from: com.google.protobuf.a$a$a, reason: collision with other inner class name */
        static final class C0388a extends FilterInputStream {
            private int limit;

            C0388a(InputStream r1, int r2) {
                super(r1);
                this.limit = r2;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.limit);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.limit > 0) goto L6;
                return -1;
            L6:
                int r0 = super.read();
                if (r0 < 0) goto L9;
                this.limit--;
            L9:
                return r0;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] r2, int r3, int r4) throws IOException {
                int r0 = this.limit;
                if (r0 > 0) goto L6;
                return -1;
            L6:
                int r5 = super.read(r2, r3, Math.min(r4, r0));
                if (r5 < 0) goto L9;
                this.limit -= r5;
            L9:
                return r5;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long r3) throws IOException {
                int r4 = (int) super.skip(Math.min(r3, this.limit));
                if (r4 < 0) goto L6;
                this.limit -= r4;
            L6:
                return r4;
            }
        }

        public AbstractC0387a() {
        }

        @Deprecated
        protected static <T> void addAll(Iterable<T> r0, Collection<? super T> r1) {
            addAll(r0, (List) r1);
        }

        protected static <T> void addAll(Iterable<T> r3, List<? super T> r4) {
            x.checkNotNull(r3);
            if ((r3 instanceof c0) == false) goto L19;
            List<?> r5 = ((c0) r3).getUnderlyingElements();
            c0 r0 = (c0) r4;
            int r6 = r4.size();
            Iterator<?> r7 = r5.iterator();
        L6:
            if (r7.hasNext() == false) goto L32;
            Object r1 = r7.next();
            if (r1 == null) goto L9;
            if ((r1 instanceof ByteString) == true) goto L16;
            r0.add((String) r1);
            goto L6
        L16:
            r0.add((ByteString) r1);
            goto L6
        L9:
            String r8 = "Element at index " + (r0.size() - r6) + " is null.";
            int r2 = r0.size() - 1;
        L10:
            if (r2 < r6) goto L13;
            r0.remove(r2);
            r2 = r2 - 1;
            goto L10
        L13:
            throw new NullPointerException(r8);
        L32:
            return;
        L19:
            if ((r3 instanceof w0) == false) goto L21;
            r4.addAll((Collection) r3);
            return;
        L21:
            addAllCheckingNulls(r3, r4);
        }

        private static <T> void addAllCheckingNulls(Iterable<T> r3, List<? super T> r4) {
            if ((r4 instanceof ArrayList) == true) goto L5;
        L7:
            int r0 = r4.size();
            Iterator<T> r5 = r3.iterator();
        L9:
            if (r5.hasNext() == false) goto L18;
            T r1 = r5.next();
            if (r1 == null) goto L12;
            r4.add(r1);
            goto L9
        L12:
            String r6 = "Element at index " + (r4.size() - r0) + " is null.";
            int r2 = r4.size() - 1;
        L13:
            if (r2 < r0) goto L16;
            r4.remove(r2);
            r2 = r2 - 1;
            goto L13
        L16:
            throw new NullPointerException(r6);
        L18:
            return;
        L5:
            if ((r3 instanceof Collection) == false) goto L7;
            ((ArrayList) r4).ensureCapacity(r4.size() + ((Collection) r3).size());
            goto L7
        }

        private String getReadingExceptionMessage(String r3) {
            return "Reading " + getClass().getName() + " from a " + r3 + " threw an IOException (should never happen).";
        }

        protected static UninitializedMessageException newUninitializedMessageException(m0 r1) {
            return new UninitializedMessageException(r1);
        }

        @Override // com.google.protobuf.m0.a
        public abstract /* synthetic */ m0 build();

        @Override // com.google.protobuf.m0.a
        public abstract /* synthetic */ m0 buildPartial();

        @Override // com.google.protobuf.m0.a
        public abstract /* synthetic */ m0.a clear();

        @Override // com.google.protobuf.m0.a
        public abstract BuilderType clone();

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a clone() {
            return clone();
        }

        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ Object mo22clone() throws CloneNotSupportedException {
            return clone();
        }

        @Override // com.google.protobuf.m0.a, com.google.protobuf.n0
        public abstract /* synthetic */ m0 getDefaultInstanceForType();

        protected abstract BuilderType internalMergeFrom(MessageType r1);

        @Override // com.google.protobuf.m0.a, com.google.protobuf.n0
        public abstract /* synthetic */ boolean isInitialized();

        @Override // com.google.protobuf.m0.a
        public boolean mergeDelimitedFrom(InputStream r2) throws IOException {
            return mergeDelimitedFrom(r2, o.getEmptyRegistry());
        }

        @Override // com.google.protobuf.m0.a
        public boolean mergeDelimitedFrom(InputStream r3, o r4) throws IOException {
            int r0 = r3.read();
            if (r0 != (-1)) goto L6;
            return false;
        L6:
            mergeFrom(new C0388a(r3, i.readRawVarint32(r0, r3)), r4);
            return true;
        }

        @Override // com.google.protobuf.m0.a
        public BuilderType mergeFrom(ByteString r3) throws InvalidProtocolBufferException {
            i r4 = r3.newCodedInput();     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            mergeFrom(r4);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            r4.checkLastTagWas(0);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            return this;
        L7:
            e = move-exception;
            throw e;
        L4:
            e = move-exception;
            throw new RuntimeException(getReadingExceptionMessage("ByteString"), e);
        }

        @Override // com.google.protobuf.m0.a
        public BuilderType mergeFrom(ByteString r2, o r3) throws InvalidProtocolBufferException {
            i r4 = r2.newCodedInput();     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            mergeFrom(r4, r3);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            r4.checkLastTagWas(0);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            return this;
        L7:
            e = move-exception;
            throw e;
        L4:
            e = move-exception;
            throw new RuntimeException(getReadingExceptionMessage("ByteString"), e);
        }

        @Override // com.google.protobuf.m0.a
        public BuilderType mergeFrom(i r2) throws IOException {
            return (BuilderType) mergeFrom(r2, o.getEmptyRegistry());
        }

        @Override // com.google.protobuf.m0.a
        public abstract BuilderType mergeFrom(i r1, o r2) throws IOException;

        @Override // com.google.protobuf.m0.a
        public BuilderType mergeFrom(m0 r2) {
            if (getDefaultInstanceForType().getClass().isInstance(r2) == false) goto L7;
            return (BuilderType) internalMergeFrom((a) r2);
        L7:
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        @Override // com.google.protobuf.m0.a
        public BuilderType mergeFrom(InputStream r2) throws IOException {
            i r3 = i.newInstance(r2);
            mergeFrom(r3);
            r3.checkLastTagWas(0);
            return this;
        }

        @Override // com.google.protobuf.m0.a
        public BuilderType mergeFrom(InputStream r1, o r2) throws IOException {
            i r3 = i.newInstance(r1);
            mergeFrom(r3, r2);
            r3.checkLastTagWas(0);
            return this;
        }

        @Override // com.google.protobuf.m0.a
        public BuilderType mergeFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (BuilderType) mergeFrom(r3, 0, r3.length);
        }

        @Override // com.google.protobuf.m0.a
        public BuilderType mergeFrom(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException {
            i r4 = i.newInstance(r1, r2, r3);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            mergeFrom(r4);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            r4.checkLastTagWas(0);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            return this;
        L7:
            e = move-exception;
            throw e;
        L4:
            e = move-exception;
            throw new RuntimeException(getReadingExceptionMessage("byte array"), e);
        }

        @Override // com.google.protobuf.m0.a
        public BuilderType mergeFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
            i r5 = i.newInstance(r1, r2, r3);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            mergeFrom(r5, r4);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            r5.checkLastTagWas(0);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L7
            return this;
        L7:
            e = move-exception;
            throw e;
        L4:
            e = move-exception;
            throw new RuntimeException(getReadingExceptionMessage("byte array"), e);
        }

        @Override // com.google.protobuf.m0.a
        public BuilderType mergeFrom(byte[] r3, o r4) throws InvalidProtocolBufferException {
            return (BuilderType) mergeFrom(r3, 0, r3.length, r4);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(ByteString r1) throws InvalidProtocolBufferException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
            return mergeFrom(r1, r2);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(i r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(i r1, o r2) throws IOException {
            return mergeFrom(r1, r2);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(m0 r1) {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(InputStream r1) throws IOException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(InputStream r1, o r2) throws IOException {
            return mergeFrom(r1, r2);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(byte[] r1) throws InvalidProtocolBufferException {
            return mergeFrom(r1);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(byte[] r1, int r2, int r3) throws InvalidProtocolBufferException {
            return mergeFrom(r1, r2, r3);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(byte[] r1, int r2, int r3, o r4) throws InvalidProtocolBufferException {
            return mergeFrom(r1, r2, r3, r4);
        }

        @Override // com.google.protobuf.m0.a
        public /* bridge */ /* synthetic */ m0.a mergeFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
            return mergeFrom(r1, r2);
        }
    }

    public a() {
    }

    @Deprecated
    protected static <T> void addAll(Iterable<T> r0, Collection<? super T> r1) {
        AbstractC0387a.addAll(r0, (List) r1);
    }

    protected static <T> void addAll(Iterable<T> r0, List<? super T> r1) {
        AbstractC0387a.addAll(r0, r1);
    }

    protected static void checkByteStringIsUtf8(ByteString r1) throws IllegalArgumentException {
        if (r1.isValidUtf8() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Byte string is not UTF-8.");
    }

    private String getSerializingExceptionMessage(String r3) {
        return "Serializing " + getClass().getName() + " to a " + r3 + " threw an IOException (should never happen).";
    }

    @Override // com.google.protobuf.m0, com.google.protobuf.n0
    public abstract /* synthetic */ m0 getDefaultInstanceForType();

    int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.m0
    public abstract /* synthetic */ v0<? extends m0> getParserForType();

    @Override // com.google.protobuf.m0
    public abstract /* synthetic */ int getSerializedSize();

    int getSerializedSize(c1 r3) {
        int r0 = getMemoizedSerializedSize();
        if (r0 != (-1)) goto L6;
        int r1 = r3.getSerializedSize(this);
        setMemoizedSerializedSize(r1);
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.protobuf.m0, com.google.protobuf.n0
    public abstract /* synthetic */ boolean isInitialized();

    @Override // com.google.protobuf.m0
    public abstract /* synthetic */ m0.a newBuilderForType();

    UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    void setMemoizedSerializedSize(int r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.m0
    public abstract /* synthetic */ m0.a toBuilder();

    @Override // com.google.protobuf.m0
    public byte[] toByteArray() {
        byte[] r0 = new byte[getSerializedSize()];     // Catch: IOException -> L4
        CodedOutputStream r1 = CodedOutputStream.newInstance(r0);     // Catch: IOException -> L4
        writeTo(r1);     // Catch: IOException -> L4
        r1.checkNoSpaceLeft();     // Catch: IOException -> L4
        return r0;
    L4:
        e = move-exception;
        throw new RuntimeException(getSerializingExceptionMessage("byte array"), e);
    }

    @Override // com.google.protobuf.m0
    public ByteString toByteString() {
        ByteString.g r0 = ByteString.newCodedBuilder(getSerializedSize());     // Catch: IOException -> L4
        writeTo(r0.getCodedOutput());     // Catch: IOException -> L4
        return r0.build();
    L4:
        e = move-exception;
        throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e);
    }

    @Override // com.google.protobuf.m0
    public void writeDelimitedTo(OutputStream r3) throws IOException {
        int r0 = getSerializedSize();
        CodedOutputStream r4 = CodedOutputStream.newInstance(r3, CodedOutputStream.computePreferredBufferSize(CodedOutputStream.computeUInt32SizeNoTag(r0) + r0));
        r4.writeUInt32NoTag(r0);
        writeTo(r4);
        r4.flush();
    }

    @Override // com.google.protobuf.m0
    public abstract /* synthetic */ void writeTo(CodedOutputStream r1) throws IOException;

    @Override // com.google.protobuf.m0
    public void writeTo(OutputStream r2) throws IOException {
        CodedOutputStream r3 = CodedOutputStream.newInstance(r2, CodedOutputStream.computePreferredBufferSize(getSerializedSize()));
        writeTo(r3);
        r3.flush();
    }
}
