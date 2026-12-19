package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class RopeByteString extends ByteString {
    static final int[] minLengthByDepth = null;
    private static final long serialVersionUID = 1;
    private final ByteString left;
    private final int leftLength;
    private final ByteString right;
    private final int totalLength;
    private final int treeDepth;

    class a extends ByteString.c {
        ByteString.f current;
        final c pieces;
        final /* synthetic */ RopeByteString this$0;

        a(RopeByteString r3) {
            this.this$0 = r3;
            this.pieces = new c(r3, null);
            this.current = nextPiece();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.google.protobuf.ByteString$f] */
        private ByteString.f nextPiece() {
            if (this.pieces.hasNext() == true) goto L7;
            return null;
        L7:
            return this.pieces.next().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.current == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.protobuf.ByteString.c, com.google.protobuf.ByteString.f
        public byte nextByte() {
            ByteString.f r0 = this.current;
            if (r0 == null) goto L9;
            byte r1 = r0.nextByte();
            if (this.current.hasNext() == true) goto L7;
            this.current = nextPiece();
        L7:
            return r1;
        L9:
            throw new NoSuchElementException();
        }
    }

    private static class b {
        private final ArrayDeque<ByteString> prefixesStack;

        private b() {
            this.prefixesStack = new ArrayDeque();
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ ByteString access$100(b r0, ByteString r1, ByteString r2) {
            return r0.balance(r1, r2);
        }

        private ByteString balance(ByteString r3, ByteString r4) {
            doBalance(r3);
            doBalance(r4);
            ByteString r5 = this.prefixesStack.pop();
        L4:
            if (this.prefixesStack.isEmpty() == true) goto L6;
            r5 = new RopeByteString(this.prefixesStack.pop(), r5, null);
            goto L4
        L6:
            return r5;
        }

        private void doBalance(ByteString r4) {
            if (r4.isBalanced() == false) goto L6;
            insert(r4);
            return;
        L6:
            if ((r4 instanceof RopeByteString) == false) goto L10;
            RopeByteString r5 = (RopeByteString) r4;
            doBalance(RopeByteString.access$400(r5));
            doBalance(RopeByteString.access$500(r5));
            return;
        L10:
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + r4.getClass());
        }

        private int getDepthBinForLength(int r2) {
            int r3 = Arrays.binarySearch(RopeByteString.minLengthByDepth, r2);
            if (r3 < 0) goto L5;
            return r3;
        L5:
            return (-(r3 + 1)) - 1;
        }

        private void insert(ByteString r6) {
            int r0 = getDepthBinForLength(r6.size());
            int r1 = RopeByteString.minLength(r0 + 1);
            if (this.prefixesStack.isEmpty() == false) goto L5;
        L20:
            this.prefixesStack.push(r6);
            return;
        L5:
            if (this.prefixesStack.peek().size() >= r1) goto L20;
            int r2 = RopeByteString.minLength(r0);
            ByteString r3 = this.prefixesStack.pop();
        L8:
            a r4 = null;
            if (this.prefixesStack.isEmpty() == true) goto L13;
            if (this.prefixesStack.peek().size() >= r2) goto L13;
            r3 = new RopeByteString(this.prefixesStack.pop(), r3, r4);
        L13:
            RopeByteString r5 = new RopeByteString(r3, r6, r4);
        L15:
            if (this.prefixesStack.isEmpty() == true) goto L19;
            int r7 = RopeByteString.minLength(getDepthBinForLength(r5.size()) + 1);
            if (this.prefixesStack.peek().size() >= r7) goto L19;
            r5 = new RopeByteString(this.prefixesStack.pop(), r5, r4);
        L19:
            this.prefixesStack.push(r5);
        }
    }

    private static final class c implements Iterator<ByteString.LeafByteString> {
        private final ArrayDeque<RopeByteString> breadCrumbs;
        private ByteString.LeafByteString next;

        private c(ByteString r3) {
            if ((r3 instanceof RopeByteString) == false) goto L5;
            RopeByteString r4 = (RopeByteString) r3;
            ArrayDeque<RopeByteString> r0 = new ArrayDeque(r4.getTreeDepth());
            this.breadCrumbs = r0;
            r0.push(r4);
            ByteString.LeafByteString r5 = getLeafByLeft(RopeByteString.access$400(r4));
        L6:
            this.next = r5;
            return;
        L5:
            this.breadCrumbs = null;
            r5 = (ByteString.LeafByteString) r3;
            goto L6
        }

        /* synthetic */ c(ByteString r1, a r2) {
            this(r1);
        }

        private ByteString.LeafByteString getLeafByLeft(ByteString r2) {
        L3:
            if ((r2 instanceof RopeByteString) == false) goto L6;
            RopeByteString r3 = (RopeByteString) r2;
            this.breadCrumbs.push(r3);
            r2 = RopeByteString.access$400(r3);
            goto L3
        L6:
            return (ByteString.LeafByteString) r2;
        }

        private ByteString.LeafByteString getNextNonEmptyLeaf() {
        L2:
            ArrayDeque<RopeByteString> r0 = this.breadCrumbs;
            if (r0 == null) goto L10;
            if (r0.isEmpty() == true) goto L16;
            ByteString.LeafByteString r1 = getLeafByLeft(RopeByteString.access$500(this.breadCrumbs.pop()));
            if (r1.isEmpty() == true) goto L2;
            return r1;
        L16:
            return null;
        L10:
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.next == null) goto L5;
            return true;
        L5:
            return false;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public ByteString.LeafByteString next() {
            ByteString.LeafByteString r0 = this.next;
            if (r0 == null) goto L7;
            this.next = getNextNonEmptyLeaf();
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ ByteString.LeafByteString next() {
            return next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private class d extends InputStream {
        private ByteString.LeafByteString currentPiece;
        private int currentPieceIndex;
        private int currentPieceOffsetInRope;
        private int currentPieceSize;
        private int mark;
        private c pieceIterator;
        final /* synthetic */ RopeByteString this$0;

        public d(RopeByteString r1) {
            this.this$0 = r1;
            initialize();
        }

        private void advanceIfCurrentPieceFullyRead() {
            if (this.currentPiece == null) goto L12;
            int r0 = this.currentPieceIndex;
            int r1 = this.currentPieceSize;
            if (r0 != r1) goto L13;
            this.currentPieceOffsetInRope += r1;
            int r2 = 0;
            this.currentPieceIndex = 0;
            if (this.pieceIterator.hasNext() == false) goto L9;
            ByteString.LeafByteString r3 = this.pieceIterator.next();
            this.currentPiece = r3;
            r2 = r3.size();
        L10:
            this.currentPieceSize = r2;
            return;
        L9:
            this.currentPiece = null;
            goto L10
        L13:
            return;
        }

        private int availableInternal() {
            int r0 = this.currentPieceOffsetInRope + this.currentPieceIndex;
            return this.this$0.size() - r0;
        }

        private void initialize() {
            c r0 = new c(this.this$0, null);
            this.pieceIterator = r0;
            ByteString.LeafByteString r1 = r0.next();
            this.currentPiece = r1;
            this.currentPieceSize = r1.size();
            this.currentPieceIndex = 0;
            this.currentPieceOffsetInRope = 0;
        }

        private int readSkipInternal(byte[] r5, int r6, int r7) {
            int r0 = r7;
        L3:
            if (r0 <= 0) goto L12;
            advanceIfCurrentPieceFullyRead();
            if (this.currentPiece == null) goto L12;
            int r1 = Math.min(this.currentPieceSize - this.currentPieceIndex, r0);
            if (r5 == null) goto L10;
            this.currentPiece.copyTo(r5, this.currentPieceIndex, r6, r1);
            r6 = r6 + r1;
        L10:
            this.currentPieceIndex += r1;
            r0 = r0 - r1;
        L12:
            return r7 - r0;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return availableInternal();
        }

        @Override // java.io.InputStream
        public void mark(int r2) {
            this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            advanceIfCurrentPieceFullyRead();
            ByteString.LeafByteString r0 = this.currentPiece;
            if (r0 != null) goto L6;
            return -1;
        L6:
            int r1 = this.currentPieceIndex;
            this.currentPieceIndex = r1 + 1;
            return r0.byteAt(r1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        @Override // java.io.InputStream
        public int read(byte[] r2, int r3, int r4) {
            r2.getClass();
            if (r3 < 0) goto L15;
            if (r4 < 0) goto L15;
            if (r4 > (r2.length - r3)) goto L15;
            int r5 = readSkipInternal(r2, r3, r4);
            if (r5 != 0) goto L16;
            if (r4 <= 0) goto L11;
        L12:
            return -1;
        L11:
            if (availableInternal() == 0) goto L12;
            return r5;
        L16:
            return r5;
        L15:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            monitor-enter(this);
            initialize();     // Catch: Throwable -> L6
            readSkipInternal(null, 0, this.mark);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream
        public long skip(long r4) {
            if (r4 < 0) goto L10;
            if (r4 <= 2147483647L) goto L8;
            r4 = 2147483647L;
        L8:
            return readSkipInternal(null, 0, (int) r4);
        L10:
            throw new IndexOutOfBoundsException();
        }
    }

    static {
        minLengthByDepth = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    }

    private RopeByteString(ByteString r3, ByteString r4) {
        this.left = r3;
        this.right = r4;
        int r0 = r3.size();
        this.leftLength = r0;
        this.totalLength = r0 + r4.size();
        this.treeDepth = Math.max(r3.getTreeDepth(), r4.getTreeDepth()) + 1;
    }

    /* synthetic */ RopeByteString(ByteString r1, ByteString r2, a r3) {
        this(r1, r2);
    }

    static /* synthetic */ ByteString access$400(RopeByteString r0) {
        return r0.left;
    }

    static /* synthetic */ ByteString access$500(RopeByteString r0) {
        return r0.right;
    }

    static ByteString concatenate(ByteString r5, ByteString r6) {
        if (r6.size() != 0) goto L6;
        return r5;
    L6:
        if (r5.size() != 0) goto L8;
        return r6;
    L8:
        int r0 = r5.size() + r6.size();
        if (r0 >= 128) goto L13;
        return concatenateBytes(r5, r6);
    L13:
        if ((r5 instanceof RopeByteString) == false) goto L25;
        RopeByteString r2 = (RopeByteString) r5;
        if ((r2.right.size() + r6.size()) >= 128) goto L19;
        ByteString r7 = concatenateBytes(r2.right, r6);
        return new RopeByteString(r2.left, r7);
    L19:
        if (r2.left.getTreeDepth() <= r2.right.getTreeDepth()) goto L25;
        if (r2.getTreeDepth() <= r6.getTreeDepth()) goto L25;
        RopeByteString r8 = new RopeByteString(r2.right, r6);
        return new RopeByteString(r2.left, r8);
    L25:
        if (r0 < minLength(Math.max(r5.getTreeDepth(), r6.getTreeDepth()) + 1)) goto L29;
        return new RopeByteString(r5, r6);
    L29:
        return b.access$100(new b(null), r5, r6);
    }

    private static ByteString concatenateBytes(ByteString r4, ByteString r5) {
        int r0 = r4.size();
        int r1 = r5.size();
        byte[] r2 = new byte[r0 + r1];
        r4.copyTo(r2, 0, 0, r0);
        r5.copyTo(r2, 0, r0, r1);
        return ByteString.wrap(r2);
    }

    private boolean equalsFragments(ByteString r12) {
        a r1 = null;
        c r0 = new c(this, r1);
        ByteString.LeafByteString r2 = r0.next();
        c r3 = new c(r12, r1);
        ByteString.LeafByteString r13 = r3.next();
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L3:
        int r7 = r2.size() - r4;
        int r8 = r13.size() - r5;
        int r9 = Math.min(r7, r8);
        if (r4 != 0) goto L6;
        boolean r10 = r2.equalsRange(r13, r5, r9);
    L7:
        if (r10 == false) goto L8;
        r6 = r6 + r9;
        int r11 = this.totalLength;
        if (r6 >= r11) goto L11;
        if (r9 != r7) goto L18;
        r4 = 0;
        r2 = r0.next();
    L19:
        if (r9 == r8) goto L20;
        r5 = r5 + r9;
        goto L3
    L20:
        r13 = r3.next();
        r5 = 0;
        goto L3
    L18:
        r4 = r4 + r9;
        r2 = r2;
        goto L19
    L11:
        if (r6 != r11) goto L15;
        return true;
    L15:
        throw new IllegalStateException();
    L8:
        return false;
    L6:
        r10 = r13.equalsRange(r2, r4, r9);
        goto L7
    }

    static int minLength(int r2) {
        int[] r0 = minLengthByDepth;
        if (r2 < r0.length) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return r0[r2];
    }

    static RopeByteString newInstanceForTest(ByteString r1, ByteString r2) {
        return new RopeByteString(r1, r2);
    }

    private void readObject(ObjectInputStream r2) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList r0 = new ArrayList();
        c r1 = new c(this, null);
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(r1.next().asReadOnlyByteBuffer());
        goto L4
    L6:
        return r0;
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int r2) {
        ByteString.checkIndex(r2, this.totalLength);
        return internalByteAt(r2);
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer r2) {
        this.left.copyTo(r2);
        this.right.copyTo(r2);
    }

    @Override // com.google.protobuf.ByteString
    protected void copyToInternal(byte[] r3, int r4, int r5, int r6) {
        int r0 = r4 + r6;
        int r1 = this.leftLength;
        if (r0 > r1) goto L6;
        ByteString r2 = this.left;
    L5:
        r2.copyToInternal(r3, r4, r5, r6);
        return;
    L6:
        if (r4 < r1) goto L8;
        r2 = this.right;
        r4 = r4 - r1;
        goto L5
    L8:
        int r7 = r1 - r4;
        this.left.copyToInternal(r3, r4, r5, r7);
        this.right.copyToInternal(r3, 0, r5 + r7, r6 - r7);
    }

    @Override // com.google.protobuf.ByteString
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ByteString) == true) goto L8;
        return false;
    L8:
        ByteString r6 = (ByteString) r5;
        if (this.totalLength == r6.size()) goto L12;
        return false;
    L12:
        if (this.totalLength != 0) goto L14;
        return true;
    L14:
        int r0 = peekCachedHashCode();
        int r1 = r6.peekCachedHashCode();
        if (r0 == 0) goto L20;
        if (r1 == 0) goto L20;
        if (r0 == r1) goto L20;
        return false;
    L20:
        return equalsFragments(r6);
    }

    @Override // com.google.protobuf.ByteString
    protected int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.google.protobuf.ByteString
    byte internalByteAt(int r3) {
        int r0 = this.leftLength;
        if (r3 >= r0) goto L7;
        return this.left.internalByteAt(r3);
    L7:
        return this.right.internalByteAt(r3 - r0);
    }

    @Override // com.google.protobuf.ByteString
    protected boolean isBalanced() {
        if (this.totalLength < minLength(this.treeDepth)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        int r0 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString r1 = this.right;
        if (r1.partialIsValidUtf8(r0, 0, r1.size()) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a(this);
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: iterator, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ Iterator<Byte> iterator2() {
        return iterator();
    }

    @Override // com.google.protobuf.ByteString
    public i newCodedInput() {
        return i.newInstance(asReadOnlyByteBufferList(), true);
    }

    @Override // com.google.protobuf.ByteString
    public InputStream newInput() {
        return new d(this);
    }

    @Override // com.google.protobuf.ByteString
    protected int partialHash(int r3, int r4, int r5) {
        int r0 = r4 + r5;
        int r1 = this.leftLength;
        if (r0 <= r1) goto L5;
        if (r4 >= r1) goto L8;
        int r2 = r1 - r4;
        int r6 = this.left.partialHash(r3, r4, r2);
        return this.right.partialHash(r6, 0, r5 - r2);
    L8:
        return this.right.partialHash(r3, r4 - r1, r5);
    L5:
        return this.left.partialHash(r3, r4, r5);
    }

    @Override // com.google.protobuf.ByteString
    protected int partialIsValidUtf8(int r3, int r4, int r5) {
        int r0 = r4 + r5;
        int r1 = this.leftLength;
        if (r0 <= r1) goto L5;
        if (r4 >= r1) goto L8;
        int r2 = r1 - r4;
        int r6 = this.left.partialIsValidUtf8(r3, r4, r2);
        return this.right.partialIsValidUtf8(r6, 0, r5 - r2);
    L8:
        return this.right.partialIsValidUtf8(r3, r4 - r1, r5);
    L5:
        return this.left.partialIsValidUtf8(r3, r4, r5);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // com.google.protobuf.ByteString
    public ByteString substring(int r4, int r5) {
        int r0 = ByteString.checkRange(r4, r5, this.totalLength);
        if (r0 != 0) goto L7;
        return ByteString.EMPTY;
    L7:
        if (r0 != this.totalLength) goto L9;
        return this;
    L9:
        int r1 = this.leftLength;
        if (r5 <= r1) goto L12;
        if (r4 < r1) goto L17;
        return this.right.substring(r4 - r1, r5 - r1);
    L17:
        return new RopeByteString(this.left.substring(r4), this.right.substring(0, r5 - this.leftLength));
    L12:
        return this.left.substring(r4, r5);
    }

    @Override // com.google.protobuf.ByteString
    protected String toStringInternal(Charset r3) {
        return new String(toByteArray(), r3);
    }

    Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    void writeTo(h r2) throws IOException {
        this.left.writeTo(r2);
        this.right.writeTo(r2);
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(OutputStream r2) throws IOException {
        this.left.writeTo(r2);
        this.right.writeTo(r2);
    }

    @Override // com.google.protobuf.ByteString
    void writeToInternal(OutputStream r3, int r4, int r5) throws IOException {
        int r0 = r4 + r5;
        int r1 = this.leftLength;
        if (r0 > r1) goto L6;
        ByteString r2 = this.left;
    L5:
        r2.writeToInternal(r3, r4, r5);
        return;
    L6:
        if (r4 < r1) goto L8;
        r2 = this.right;
        r4 = r4 - r1;
        goto L5
    L8:
        int r6 = r1 - r4;
        this.left.writeToInternal(r3, r4, r6);
        this.right.writeToInternal(r3, 0, r5 - r6);
    }

    @Override // com.google.protobuf.ByteString
    void writeToReverse(h r2) throws IOException {
        this.right.writeToReverse(r2);
        this.left.writeToReverse(r2);
    }
}
