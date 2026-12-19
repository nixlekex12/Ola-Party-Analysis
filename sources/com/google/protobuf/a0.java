package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class a0 {
    private static final o EMPTY_REGISTRY = null;
    private ByteString delayedBytes;
    private o extensionRegistry;
    private volatile ByteString memoizedBytes;
    protected volatile m0 value;

    static {
        EMPTY_REGISTRY = o.getEmptyRegistry();
    }

    public a0() {
    }

    public a0(o r1, ByteString r2) {
        checkArguments(r1, r2);
        this.extensionRegistry = r1;
        this.delayedBytes = r2;
    }

    private static void checkArguments(o r0, ByteString r1) {
        if (r0 == null) goto L8;
        if (r1 == null) goto L6;
        return;
    L6:
        throw new NullPointerException("found null ByteString");
    L8:
        throw new NullPointerException("found null ExtensionRegistry");
    }

    public static a0 fromValue(m0 r1) {
        a0 r0 = new a0();
        r0.setValue(r1);
        return r0;
    }

    private static m0 mergeValueAndBytes(m0 r1, ByteString r2, o r3) {
        return r1.toBuilder().mergeFrom(r2, r3).build();
    L7:
        return r1;
    }

    public void clear() {
        this.delayedBytes = null;
        this.value = null;
        this.memoizedBytes = null;
    }

    public boolean containsDefaultInstance() {
        ByteString r0 = this.memoizedBytes;
        ByteString r1 = ByteString.EMPTY;
        if (r0 != r1) goto L5;
    L11:
        return true;
    L5:
        if (this.value != null) goto L10;
        ByteString r2 = this.delayedBytes;
        if (r2 == null) goto L11;
        if (r2 == r1) goto L11;
    L10:
        return false;
    }

    protected void ensureInitialized(m0 r4) {
        if (this.value == null) goto L5;
        return;
    L5:
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L7:
        if (this.value == null) goto L23;
        monitor-exit(this);     // Catch: Throwable -> L19
        return;
    L23:
    L16:
        this.value = r4;     // Catch: Throwable -> L19
        this.memoizedBytes = ByteString.EMPTY;     // Catch: Throwable -> L19
    L17:
        monitor-exit(this);     // Catch: Throwable -> L19
        return;
    L11:
        if (this.delayedBytes == null) goto L14;
        this.value = r4.getParserForType().parseFrom(this.delayedBytes, this.extensionRegistry);     // Catch: InvalidProtocolBufferException -> L16 Throwable -> L19
        ByteString r0 = this.delayedBytes;     // Catch: InvalidProtocolBufferException -> L16 Throwable -> L19
    L13:
        this.memoizedBytes = r0;     // Catch: InvalidProtocolBufferException -> L16 Throwable -> L19
    L14:
        this.value = r4;     // Catch: InvalidProtocolBufferException -> L16 Throwable -> L19
        r0 = ByteString.EMPTY;     // Catch: InvalidProtocolBufferException -> L16 Throwable -> L19
        goto L13
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof a0) == true) goto L9;
        return false;
    L9:
        a0 r4 = (a0) r3;
        m0 r0 = this.value;
        m0 r1 = r4.value;
        if (r0 != null) goto L14;
        if (r1 != null) goto L14;
        return toByteString().equals(r4.toByteString());
    L14:
        if (r0 == null) goto L18;
        if (r1 == null) goto L18;
        return r0.equals(r1);
    L18:
        if (r0 == null) goto L22;
        return r0.equals(r4.getValue(r0.getDefaultInstanceForType()));
    L22:
        return getValue(r1.getDefaultInstanceForType()).equals(r1);
    }

    public int getSerializedSize() {
        if (this.memoizedBytes != null) goto L5;
        ByteString r0 = this.delayedBytes;
        if (r0 == null) goto L11;
        return r0.size();
    L11:
        if (this.value != null) goto L13;
        return 0;
    L13:
        return this.value.getSerializedSize();
    L5:
        return this.memoizedBytes.size();
    }

    public m0 getValue(m0 r1) {
        ensureInitialized(r1);
        return this.value;
    }

    public int hashCode() {
        return 1;
    }

    public void merge(a0 r3) {
        if (r3.containsDefaultInstance() == false) goto L6;
        return;
    L6:
        if (containsDefaultInstance() == false) goto L10;
        set(r3);
        return;
    L10:
        if (this.extensionRegistry != null) goto L12;
        this.extensionRegistry = r3.extensionRegistry;
    L12:
        ByteString r0 = this.delayedBytes;
        if (r0 == null) goto L19;
        ByteString r1 = r3.delayedBytes;
        if (r1 == null) goto L19;
        this.delayedBytes = r0.concat(r1);
        return;
    L19:
        if (this.value != null) goto L25;
        if (r3.value == null) goto L25;
        setValue(mergeValueAndBytes(r3.value, this.delayedBytes, this.extensionRegistry));
        return;
    L25:
        if (this.value != null) goto L27;
    L30:
        setValue(this.value.toBuilder().mergeFrom(r3.value).build());
        return;
    L27:
        if (r3.value != null) goto L30;
        setValue(mergeValueAndBytes(this.value, r3.delayedBytes, r3.extensionRegistry));
    }

    public void mergeFrom(i r2, o r3) throws IOException {
        if (containsDefaultInstance() == false) goto L8;
        ByteString r4 = r2.readBytes();
    L5:
        setByteString(r4, r3);
        return;
    L8:
        if (this.extensionRegistry != null) goto L10;
        this.extensionRegistry = r3;
    L10:
        ByteString r0 = this.delayedBytes;
        if (r0 == null) goto L16;
        r4 = r0.concat(r2.readBytes());
        r3 = this.extensionRegistry;
        goto L5
    L16:
        setValue(this.value.toBuilder().mergeFrom(r2, r3).build());     // Catch: InvalidProtocolBufferException -> L15
        return;
    }

    public void set(a0 r2) {
        this.delayedBytes = r2.delayedBytes;
        this.value = r2.value;
        this.memoizedBytes = r2.memoizedBytes;
        o r3 = r2.extensionRegistry;
        if (r3 == null) goto L6;
        this.extensionRegistry = r3;
        return;
    }

    public void setByteString(ByteString r1, o r2) {
        checkArguments(r2, r1);
        this.delayedBytes = r1;
        this.extensionRegistry = r2;
        this.value = null;
        this.memoizedBytes = null;
    }

    public m0 setValue(m0 r3) {
        m0 r0 = this.value;
        this.delayedBytes = null;
        this.memoizedBytes = null;
        this.value = r3;
        return r0;
    }

    public ByteString toByteString() {
        if (this.memoizedBytes != null) goto L5;
        ByteString r0 = this.delayedBytes;
        if (r0 == null) goto L9;
        return r0;
    L9:
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L11:
        if (this.memoizedBytes == null) goto L16;
        ByteString r1 = this.memoizedBytes;     // Catch: Throwable -> L23
        monitor-exit(this);     // Catch: Throwable -> L23
        return r1;
    L16:
        if (this.value != null) goto L19;
        ByteString r2 = ByteString.EMPTY;     // Catch: Throwable -> L23
    L18:
        this.memoizedBytes = r2;     // Catch: Throwable -> L23
        ByteString r3 = this.memoizedBytes;     // Catch: Throwable -> L23
        monitor-exit(this);     // Catch: Throwable -> L23
        return r3;
    L19:
        r2 = this.value.toByteString();     // Catch: Throwable -> L23
        goto L18
    L5:
        return this.memoizedBytes;
    }

    void writeTo(Writer r2, int r3) throws IOException {
        if (this.memoizedBytes == null) goto L6;
        ByteString r0 = this.memoizedBytes;
    L5:
        r2.writeBytes(r3, r0);
        return;
    L6:
        r0 = this.delayedBytes;
        if (r0 != null) goto L5;
        if (this.value == null) goto L12;
        r2.writeMessage(r3, this.value);
        return;
    L12:
        r0 = ByteString.EMPTY;
        goto L5
    }
}
