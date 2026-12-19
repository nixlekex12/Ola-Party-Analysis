package okhttp3.internal.http2;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.collections.r;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Hpack {

    @NotNull
    public static final Hpack INSTANCE = null;

    @NotNull
    private static final Map<ByteString, Integer> NAME_TO_FIRST_INDEX = null;

    @NotNull
    private static final Header[] STATIC_HEADER_TABLE = null;

    @Metadata
    public static final class Reader {

        @JvmField
        @NotNull
        public Header[] dynamicTable;

        @JvmField
        public int dynamicTableByteCount;

        @JvmField
        public int headerCount;

        @NotNull
        private final List<Header> headerList;
        private final int headerTableSizeSetting;
        private int maxDynamicTableByteCount;
        private int nextHeaderIndex;

        @NotNull
        private final BufferedSource source;

        @JvmOverloads
        public Reader(@NotNull Source r8, int r9) {
            Intrinsics.checkNotNullParameter(r8, "source");
            this(r8, r9, 0, 4, null);
        }

        @JvmOverloads
        public Reader(@NotNull Source r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "source");
            this.headerTableSizeSetting = r3;
            this.maxDynamicTableByteCount = r4;
            this.headerList = new ArrayList();
            this.source = Okio.buffer(r2);
            Header[] r5 = new Header[8];
            this.dynamicTable = r5;
            this.nextHeaderIndex = r5.length - 1;
        }

        public /* synthetic */ Reader(Source r1, int r2, int r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 4) == 0) goto L5;
            r3 = r2;
        L5:
            this(r1, r2, r3);
        }

        private final void adjustDynamicTableByteCount() {
            int r0 = this.maxDynamicTableByteCount;
            int r1 = this.dynamicTableByteCount;
            if (r0 >= r1) goto L8;
            if (r0 != 0) goto L6;
            clearDynamicTable();
            return;
        L6:
            evictToRecoverBytes(r1 - r0);
            return;
        }

        private final void clearDynamicTable() {
            j.q(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int dynamicTableIndex(int r2) {
            return (this.nextHeaderIndex + 1) + r2;
        }

        private final int evictToRecoverBytes(int r5) {
            int r0 = 0;
            if (r5 <= 0) goto L10;
            int r1 = this.dynamicTable.length;
        L5:
            r1 = r1 - 1;
            int r2 = this.nextHeaderIndex;
            if (r1 < r2) goto L9;
            if (r5 <= 0) goto L9;
            Header r3 = this.dynamicTable[r1];
            Intrinsics.e(r3);
            int r4 = r3.hpackSize;
            r5 = r5 - r4;
            this.dynamicTableByteCount -= r4;
            this.headerCount--;
            r0 = r0 + 1;
        L9:
            Header[] r6 = this.dynamicTable;
            System.arraycopy(r6, r2 + 1, r6, (r2 + 1) + r0, this.headerCount);
            this.nextHeaderIndex += r0;
        L10:
            return r0;
        }

        private final ByteString getName(int r4) throws IOException {
            if (isStaticHeader(r4) == false) goto L6;
            Header r5 = Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[r4];
        L11:
            return r5.name;
        L6:
            int r0 = dynamicTableIndex(r4 - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
            if (r0 < 0) goto L13;
            Header[] r1 = this.dynamicTable;
            if (r0 >= r1.length) goto L13;
            r5 = r1[r0];
            Intrinsics.e(r5);
        L13:
            throw new IOException(Intrinsics.o("Header index too large ", Integer.valueOf(r4 + 1)));
        }

        private final void insertIntoDynamicTable(int r6, Header r7) {
            this.headerList.add(r7);
            int r0 = r7.hpackSize;
            if (r6 == (-1)) goto L5;
            Header r2 = this.dynamicTable[dynamicTableIndex(r6)];
            Intrinsics.e(r2);
            r0 = r0 - r2.hpackSize;
        L5:
            int r3 = this.maxDynamicTableByteCount;
            if (r0 <= r3) goto L9;
            clearDynamicTable();
            return;
        L9:
            int r4 = evictToRecoverBytes((this.dynamicTableByteCount + r0) - r3);
            if (r6 != (-1)) goto L15;
            int r8 = this.headerCount + 1;
            Header[] r1 = this.dynamicTable;
            if (r8 <= r1.length) goto L14;
            Header[] r9 = new Header[r1.length * 2];
            System.arraycopy(r1, 0, r9, r1.length, r1.length);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.dynamicTable = r9;
        L14:
            int r10 = this.nextHeaderIndex;
            this.nextHeaderIndex = r10 - 1;
            this.dynamicTable[r10] = r7;
            this.headerCount++;
        L16:
            this.dynamicTableByteCount += r0;
            return;
        L15:
            this.dynamicTable[r6 + (dynamicTableIndex(r6) + r4)] = r7;
            goto L16
        }

        private final boolean isStaticHeader(int r3) {
            if (r3 >= 0) goto L5;
        L7:
            return false;
        L5:
            if (r3 > (Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length - 1)) goto L7;
            return true;
        }

        private final int readByte() throws IOException {
            return Util.and(this.source.readByte(), 255);
        }

        private final void readIndexedHeader(int r4) throws IOException {
            if (isStaticHeader(r4) == false) goto L5;
            Header r5 = Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[r4];
            this.headerList.add(r5);
            return;
        L5:
            int r0 = dynamicTableIndex(r4 - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
            if (r0 < 0) goto L12;
            Header[] r1 = this.dynamicTable;
            if (r0 >= r1.length) goto L12;
            List<Header> r6 = this.headerList;
            Header r2 = r1[r0];
            Intrinsics.e(r2);
            r6.add(r2);
            return;
        L12:
            throw new IOException(Intrinsics.o("Header index too large ", Integer.valueOf(r4 + 1)));
        }

        private final void readLiteralHeaderWithIncrementalIndexingIndexedName(int r3) throws IOException {
            insertIntoDynamicTable(-1, new Header(getName(r3), readByteString()));
        }

        private final void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
            insertIntoDynamicTable(-1, new Header(Hpack.INSTANCE.checkLowercase(readByteString()), readByteString()));
        }

        private final void readLiteralHeaderWithoutIndexingIndexedName(int r4) throws IOException {
            ByteString r5 = getName(r4);
            ByteString r0 = readByteString();
            this.headerList.add(new Header(r5, r0));
        }

        private final void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            ByteString r0 = Hpack.INSTANCE.checkLowercase(readByteString());
            ByteString r1 = readByteString();
            this.headerList.add(new Header(r0, r1));
        }

        @NotNull
        public final List<Header> getAndResetHeaderList() {
            List<Header> r0 = r.U0(this.headerList);
            this.headerList.clear();
            return r0;
        }

        public final int maxDynamicTableByteCount() {
            return this.maxDynamicTableByteCount;
        }

        @NotNull
        public final ByteString readByteString() throws IOException {
            int r0 = readByte();
            if ((r0 & TJ.FLAG_FORCESSE3) != 128) goto L5;
            boolean r1 = true;
        L6:
            long r2 = readInt(r0, 127);
            if (r1 == false) goto L10;
            Buffer r3 = new Buffer();
            Huffman.INSTANCE.decode(this.source, r2, r3);
            return r3.readByteString();
        L10:
            return this.source.readByteString(r2);
        L5:
            r1 = false;
            goto L6
        }

        public final void readHeaders() throws IOException {
        L3:
            if (this.source.exhausted() == true) goto L32;
            int r0 = Util.and(this.source.readByte(), 255);
            if (r0 == 128) goto L31;
            if ((r0 & TJ.FLAG_FORCESSE3) == 128) goto L8;
            if (r0 == 64) goto L11;
            if ((r0 & 64) == 64) goto L14;
            if ((r0 & 32) == 32) goto L17;
            if (r0 == 16) goto L29;
            if (r0 == 0) goto L29;
            readLiteralHeaderWithoutIndexingIndexedName(readInt(r0, 15) - 1);
        L29:
            readLiteralHeaderWithoutIndexingNewName();
            goto L3
        L17:
            int r1 = readInt(r0, 31);
            this.maxDynamicTableByteCount = r1;
            if (r1 < 0) goto L23;
            if (r1 > this.headerTableSizeSetting) goto L23;
            adjustDynamicTableByteCount();
        L23:
            throw new IOException(Intrinsics.o("Invalid dynamic table size update ", Integer.valueOf(this.maxDynamicTableByteCount)));
        L14:
            readLiteralHeaderWithIncrementalIndexingIndexedName(readInt(r0, 63) - 1);
            goto L3
        L11:
            readLiteralHeaderWithIncrementalIndexingNewName();
            goto L3
        L8:
            readIndexedHeader(readInt(r0, 127) - 1);
            goto L3
        L31:
            throw new IOException("index == 0");
        }

        public final int readInt(int r3, int r4) throws IOException {
            int r5 = r3 & r4;
            if (r5 >= r4) goto L5;
            return r5;
        L5:
            int r6 = 0;
        L6:
            int r0 = readByte();
            if ((r0 & TJ.FLAG_FORCESSE3) == 0) goto L10;
            r4 = r4 + ((r0 & 127) << r6);
            r6 = r6 + 7;
            goto L6
        L10:
            return r4 + (r0 << r6);
        }
    }

    @Metadata
    public static final class Writer {

        @JvmField
        @NotNull
        public Header[] dynamicTable;

        @JvmField
        public int dynamicTableByteCount;
        private boolean emitDynamicTableSizeUpdate;

        @JvmField
        public int headerCount;

        @JvmField
        public int headerTableSizeSetting;

        @JvmField
        public int maxDynamicTableByteCount;
        private int nextHeaderIndex;

        @NotNull
        private final Buffer out;
        private int smallestHeaderTableSizeSetting;
        private final boolean useCompression;

        @JvmOverloads
        public Writer(int r8, @NotNull Buffer r9) {
            Intrinsics.checkNotNullParameter(r9, "out");
            this(r8, false, r9, 2, null);
        }

        @JvmOverloads
        public Writer(int r2, boolean r3, @NotNull Buffer r4) {
            Intrinsics.checkNotNullParameter(r4, "out");
            this.headerTableSizeSetting = r2;
            this.useCompression = r3;
            this.out = r4;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.maxDynamicTableByteCount = r2;
            Header[] r5 = new Header[8];
            this.dynamicTable = r5;
            this.nextHeaderIndex = r5.length - 1;
        }

        public /* synthetic */ Writer(int r1, boolean r2, Buffer r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r1 = 4096;
        L6:
            if ((r4 & 2) == 0) goto L8;
            r2 = true;
        L8:
            this(r1, r2, r3);
        }

        @JvmOverloads
        public Writer(@NotNull Buffer r8) {
            Intrinsics.checkNotNullParameter(r8, "out");
            this(0, false, r8, 3, null);
        }

        private final void adjustDynamicTableByteCount() {
            int r0 = this.maxDynamicTableByteCount;
            int r1 = this.dynamicTableByteCount;
            if (r0 >= r1) goto L8;
            if (r0 != 0) goto L6;
            clearDynamicTable();
            return;
        L6:
            evictToRecoverBytes(r1 - r0);
            return;
        }

        private final void clearDynamicTable() {
            j.q(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int evictToRecoverBytes(int r5) {
            int r0 = 0;
            if (r5 <= 0) goto L10;
            int r1 = this.dynamicTable.length;
        L5:
            r1 = r1 - 1;
            int r2 = this.nextHeaderIndex;
            if (r1 < r2) goto L9;
            if (r5 <= 0) goto L9;
            Header r3 = this.dynamicTable[r1];
            Intrinsics.e(r3);
            r5 = r5 - r3.hpackSize;
            int r4 = this.dynamicTableByteCount;
            Header r6 = this.dynamicTable[r1];
            Intrinsics.e(r6);
            this.dynamicTableByteCount = r4 - r6.hpackSize;
            this.headerCount--;
            r0 = r0 + 1;
        L9:
            Header[] r7 = this.dynamicTable;
            System.arraycopy(r7, r2 + 1, r7, (r2 + 1) + r0, this.headerCount);
            Header[] r8 = this.dynamicTable;
            int r9 = this.nextHeaderIndex;
            Arrays.fill(r8, r9 + 1, (r9 + 1) + r0, null);
            this.nextHeaderIndex += r0;
        L10:
            return r0;
        }

        private final void insertIntoDynamicTable(Header r7) {
            int r0 = r7.hpackSize;
            int r1 = this.maxDynamicTableByteCount;
            if (r0 <= r1) goto L6;
            clearDynamicTable();
            return;
        L6:
            evictToRecoverBytes((this.dynamicTableByteCount + r0) - r1);
            int r2 = this.headerCount + 1;
            Header[] r3 = this.dynamicTable;
            if (r2 <= r3.length) goto L9;
            Header[] r4 = new Header[r3.length * 2];
            System.arraycopy(r3, 0, r4, r3.length, r3.length);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.dynamicTable = r4;
        L9:
            int r5 = this.nextHeaderIndex;
            this.nextHeaderIndex = r5 - 1;
            this.dynamicTable[r5] = r7;
            this.headerCount++;
            this.dynamicTableByteCount += r0;
        }

        public final void resizeHeaderTable(int r2) {
            this.headerTableSizeSetting = r2;
            int r3 = Math.min(r2, 16384);
            int r0 = this.maxDynamicTableByteCount;
            if (r0 != r3) goto L5;
            return;
        L5:
            if (r3 >= r0) goto L7;
            this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, r3);
        L7:
            this.emitDynamicTableSizeUpdate = true;
            this.maxDynamicTableByteCount = r3;
            adjustDynamicTableByteCount();
        }

        public final void writeByteString(@NotNull ByteString r5) throws IOException {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            if (this.useCompression == false) goto L7;
            Huffman r0 = Huffman.INSTANCE;
            if (r0.encodedLength(r5) >= r5.size()) goto L7;
            Buffer r2 = new Buffer();
            r0.encode(r5, r2);
            r5 = r2.readByteString();
            int r1 = r5.size();
            int r3 = TJ.FLAG_FORCESSE3;
        L8:
            writeInt(r1, 127, r3);
            this.out.write(r5);
            return;
        L7:
            r1 = r5.size();
            r3 = 0;
            goto L8
        }

        public final void writeHeaders(@NotNull List<Header> r15) throws IOException {
            Intrinsics.checkNotNullParameter(r15, "headerBlock");
            if (this.emitDynamicTableSizeUpdate == false) goto L8;
            int r0 = this.smallestHeaderTableSizeSetting;
            if (r0 >= this.maxDynamicTableByteCount) goto L7;
            writeInt(r0, 31, 32);
        L7:
            this.emitDynamicTableSizeUpdate = false;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            writeInt(this.maxDynamicTableByteCount, 31, 32);
        L8:
            int r1 = r15.size();
            int r2 = 0;
        L9:
            if (r2 >= r1) goto L52;
            int r3 = r2 + 1;
            Header r4 = r15.get(r2);
            ByteString r5 = r4.name.toAsciiLowercase();
            ByteString r6 = r4.value;
            Hpack r7 = Hpack.INSTANCE;
            Integer r8 = r7.getNAME_TO_FIRST_INDEX().get(r5);
            if (r8 == null) goto L26;
            int r9 = r8.intValue() + 1;
            if (2 <= r9) goto L15;
        L17:
            boolean r10 = false;
        L18:
            if (r10 == true) goto L20;
        L25:
            int r11 = r9;
        L27:
            r9 = -1;
        L28:
            if (r9 != (-1)) goto L39;
            int r12 = this.nextHeaderIndex + 1;
            int r13 = this.dynamicTable.length;
        L30:
            if (r12 >= r13) goto L39;
            int r14 = r12 + 1;
            Header r16 = this.dynamicTable[r12];
            Intrinsics.e(r16);
            if (Intrinsics.c(r16.name, r5) == false) goto L38;
            Header r17 = this.dynamicTable[r12];
            Intrinsics.e(r17);
            if (Intrinsics.c(r17.value, r6) == true) goto L35;
            if (r11 != (-1)) goto L38;
            r11 = Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length + (r12 - this.nextHeaderIndex);
            goto L38
        L35:
            r9 = Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length + (r12 - this.nextHeaderIndex);
        L38:
            r12 = r14;
        L39:
            if (r9 == (-1)) goto L42;
            writeInt(r9, 127, TJ.FLAG_FORCESSE3);
        L51:
            r2 = r3;
            goto L9
        L42:
            if (r11 != (-1)) goto L46;
            this.out.writeByte(64);
            writeByteString(r5);
        L44:
            writeByteString(r6);
            insertIntoDynamicTable(r4);
            goto L51
        L46:
            if (r5.startsWith(Header.PSEUDO_PREFIX) == true) goto L48;
        L50:
            writeInt(r11, 63, 64);
            goto L44
        L48:
            if (Intrinsics.c(Header.TARGET_AUTHORITY, r5) == true) goto L50;
            writeInt(r11, 15, 0);
            writeByteString(r6);
            goto L51
        L20:
            if (Intrinsics.c(r7.getSTATIC_HEADER_TABLE()[r9 - 1].value, r6) == false) goto L23;
            r11 = r9;
            goto L28
        L23:
            if (Intrinsics.c(r7.getSTATIC_HEADER_TABLE()[r9].value, r6) == false) goto L25;
            r9 = r9 + 1;
            r11 = r9;
            goto L28
        L15:
            if (r9 >= 8) goto L17;
            r10 = true;
            goto L18
        L26:
            r11 = -1;
            goto L27
        }

        public final void writeInt(int r2, int r3, int r4) {
            if (r2 >= r3) goto L6;
            Buffer r5 = this.out;
            int r6 = r2 | r4;
        L4:
            r5.writeByte(r6);
            return;
        L6:
            this.out.writeByte(r4 | r3);
            r6 = r2 - r3;
        L8:
            if (r6 < 128) goto L10;
            this.out.writeByte(128 | (r6 & 127));
            r6 = r6 >>> 7;
            goto L8
        L10:
            r5 = this.out;
            goto L4
        }
    }

    static {
        Hpack r0 = new Hpack();
        INSTANCE = r0;
        ByteString r3 = Header.TARGET_METHOD;
        ByteString r4 = Header.TARGET_PATH;
        ByteString r5 = Header.TARGET_SCHEME;
        ByteString r6 = Header.RESPONSE_STATUS;
        STATIC_HEADER_TABLE = new Header[]{new Header(Header.TARGET_AUTHORITY, ""), new Header(r3, "GET"), new Header(r3, "POST"), new Header(r4, "/"), new Header(r4, "/index.html"), new Header(r5, "http"), new Header(r5, "https"), new Header(r6, "200"), new Header(r6, "204"), new Header(r6, "206"), new Header(r6, "304"), new Header(r6, "400"), new Header(r6, "404"), new Header(r6, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header(RemoteMessageConst.FROM, ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        NAME_TO_FIRST_INDEX = r0.nameToFirstIndex();
    }

    private Hpack() {
    }

    private final Map<ByteString, Integer> nameToFirstIndex() {
        Header[] r1 = STATIC_HEADER_TABLE;
        LinkedHashMap r0 = new LinkedHashMap(r1.length);
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        int r4 = r3 + 1;
        Header[] r5 = STATIC_HEADER_TABLE;
        if (r0.containsKey(r5[r3].name) == true) goto L7;
        r0.put(r5[r3].name, Integer.valueOf(r3));
    L7:
        r3 = r4;
        goto L3
    L8:
        Map<ByteString, Integer> r6 = Collections.unmodifiableMap(r0);
        Intrinsics.checkNotNullExpressionValue(r6, "unmodifiableMap(result)");
        return r6;
    }

    @NotNull
    public final ByteString checkLowercase(@NotNull ByteString r6) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "name");
        int r0 = r6.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L14;
        int r3 = r2 + 1;
        byte r4 = r6.getByte(r2);
        if (65 <= r4) goto L7;
    L9:
        boolean r5 = false;
    L10:
        if (r5 == true) goto L13;
        r2 = r3;
        goto L3
    L13:
        throw new IOException(Intrinsics.o("PROTOCOL_ERROR response malformed: mixed case name: ", r6.utf8()));
    L7:
        if (r4 > 90) goto L9;
        r5 = true;
        goto L10
    L14:
        return r6;
    }

    @NotNull
    public final Map<ByteString, Integer> getNAME_TO_FIRST_INDEX() {
        return NAME_TO_FIRST_INDEX;
    }

    @NotNull
    public final Header[] getSTATIC_HEADER_TABLE() {
        return STATIC_HEADER_TABLE;
    }
}
