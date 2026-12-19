package okio.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.io.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.o;
import kotlin.text.CharsKt;
import kotlin.text.h;
import okio.BufferedSource;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.ZipFileSystem;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ZipKt {
    private static final int BIT_FLAG_ENCRYPTED = 1;
    private static final int BIT_FLAG_UNSUPPORTED_MASK = 1;
    private static final int CENTRAL_FILE_HEADER_SIGNATURE = 33639248;
    public static final int COMPRESSION_METHOD_DEFLATED = 8;
    public static final int COMPRESSION_METHOD_STORED = 0;
    private static final int END_OF_CENTRAL_DIRECTORY_SIGNATURE = 101010256;
    private static final int HEADER_ID_EXTENDED_TIMESTAMP = 21589;
    private static final int HEADER_ID_ZIP64_EXTENDED_INFO = 1;
    private static final int LOCAL_FILE_HEADER_SIGNATURE = 67324752;
    private static final long MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE = 4294967295L;
    private static final int ZIP64_EOCD_RECORD_SIGNATURE = 101075792;
    private static final int ZIP64_LOCATOR_SIGNATURE = 117853008;

    private static final Map<Path, ZipEntry> buildIndex(List<ZipEntry> r22) {
        Path r0 = Path.Companion.get$default(Path.Companion, "/", false, 1, null);
        Map<Path, ZipEntry> r1 = j0.m(new Pair[]{o.a(r0, new ZipEntry(r0, true, null, 0, 0, 0, 0, null, 0, 508, null))});
        Iterator r2 = r.J0(r22, new ZipKt$buildIndex$$inlined$sortedBy$1()).iterator();
    L4:
        if (r2.hasNext() == false) goto L14;
        ZipEntry r3 = (ZipEntry) r2.next();
        if (r1.put(r3.getCanonicalPath(), r3) != null) goto L4;
    L7:
        Path r4 = r3.getCanonicalPath().parent();
        if (r4 == null) goto L4;
        ZipEntry r5 = r1.get(r4);
        if (r5 != null) goto L12;
        ZipEntry r15 = new ZipEntry(r4, true, null, 0, 0, 0, 0, null, 0, 508, null);
        r1.put(r4, r15);
        r15.getChildren().add(r3.getCanonicalPath());
        r3 = r15;
        goto L7
    L12:
        r5.getChildren().add(r3.getCanonicalPath());
        goto L4
    L14:
        return r1;
    }

    private static final Long dosDateTimeToEpochMillis(int r8, int r9) {
        if (r9 != (-1)) goto L6;
        return null;
    L6:
        GregorianCalendar r7 = new GregorianCalendar();
        r7.set(14, 0);
        r7.set(((r8 >> 9) & 127) + 1980, ((r8 >> 5) & 15) - 1, r8 & 31, (r9 >> 11) & 31, (r9 >> 5) & 63, (r9 & 31) << 1);
        return Long.valueOf(r7.getTime().getTime());
    }

    private static final String getHex(int r2) {
        StringBuilder r0 = new StringBuilder();
        r0.append("0x");
        String r3 = Integer.toString(r2, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(r3, "toString(this, checkRadix(radix))");
        r0.append(r3);
        return r0.toString();
    }

    @NotNull
    public static final ZipFileSystem openZip(@NotNull Path r19, @NotNull FileSystem r20, @NotNull Function1<? super ZipEntry, Boolean> r21) throws IOException {
        Intrinsics.checkNotNullParameter(r19, "zipPath");
        Intrinsics.checkNotNullParameter(r20, "fileSystem");
        Intrinsics.checkNotNullParameter(r21, "predicate");
        FileHandle r3 = r20.openReadOnly(r19);
        long r4 = r3.size() - ((long) 22);     // Catch: Throwable -> L78
        long r6 = 0;
        if (r4 < 0) goto L77;
        long r8 = Math.max(r4 - 65536, 0);     // Catch: Throwable -> L78
    L6:
        BufferedSource r10 = Okio.buffer(r3.source(r4));     // Catch: Throwable -> L78
    L73:
        th = move-exception;
        r10.close();     // Catch: Throwable -> L78
        throw th;     // Catch: Throwable -> L78
    L8:
        if (r10.readIntLe() == END_OF_CENTRAL_DIRECTORY_SIGNATURE) goto L9;
        r10.close();     // Catch: Throwable -> L78
        r4 = r4 - 1;     // Catch: Throwable -> L78
        if (r4 >= r8) goto L6;
        throw new IOException("not a zip: end of central directory signature not found");     // Catch: Throwable -> L78
    L9:
        EocdRecord r9 = readEocdRecord(r10);     // Catch: Throwable -> L73
        String r11 = r10.readUtf8(r9.getCommentByteCount());     // Catch: Throwable -> L73
        r10.close();     // Catch: Throwable -> L78
        long r5 = r4 - ((long) 20);     // Catch: Throwable -> L78
        if (r5 <= 0) goto L45;
        BufferedSource r7 = Okio.buffer(r3.source(r5));     // Catch: Throwable -> L78
    L38:
        th = move-exception;
        throw th;     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        b.a(r7, th);     // Catch: Throwable -> L78
        throw th;     // Catch: Throwable -> L78
    L14:
        if (r7.readIntLe() != ZIP64_LOCATOR_SIGNATURE) goto L35;
        int r12 = r7.readIntLe();     // Catch: Throwable -> L38
        long r13 = r7.readLongLe();     // Catch: Throwable -> L38
        if (r7.readIntLe() != 1) goto L34;
        if (r12 != 0) goto L34;
        BufferedSource r14 = Okio.buffer(r3.source(r13));     // Catch: Throwable -> L38
        int r15 = r14.readIntLe();     // Catch: Throwable -> L26
        if (r15 != ZIP64_EOCD_RECORD_SIGNATURE) goto L25;
        r9 = readZip64EocdRecord(r14, r9);     // Catch: Throwable -> L26
        Unit r16 = Unit.a;     // Catch: Throwable -> L26
        b.a(r14, null);     // Catch: Throwable -> L38
        goto L35
    L25:
        throw new IOException("bad zip: expected " + getHex(ZIP64_EOCD_RECORD_SIGNATURE) + " but was " + getHex(r15));     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        b.a(r14, th);     // Catch: Throwable -> L38
        throw th;     // Catch: Throwable -> L38
    L34:
        throw new IOException("unsupported zip: spanned");     // Catch: Throwable -> L38
    L35:
        Unit r17 = Unit.a;     // Catch: Throwable -> L38
        b.a(r7, null);     // Catch: Throwable -> L78
    L45:
        ArrayList r18 = new ArrayList();     // Catch: Throwable -> L78
        BufferedSource r22 = Okio.buffer(r3.source(r9.getCentralDirectoryOffset()));     // Catch: Throwable -> L78
        long r110 = r9.getEntryCount();     // Catch: Throwable -> L61
    L48:
        if (r6 >= r110) goto L57;
        ZipEntry r111 = readEntry(r22);     // Catch: Throwable -> L61
        if (r111.getOffset() >= r9.getCentralDirectoryOffset()) goto L56;
        if (r21.invoke(r111).booleanValue() == false) goto L54;
        r18.add(r111);     // Catch: Throwable -> L61
    L54:
        r6 = r6 + 1;     // Catch: Throwable -> L61
        goto L48
    L56:
        throw new IOException("bad zip: local file header offset >= central directory offset");     // Catch: Throwable -> L61
    L57:
        Unit r2 = Unit.a;     // Catch: Throwable -> L61
        b.a(r22, null);     // Catch: Throwable -> L78
        ZipFileSystem r23 = new ZipFileSystem(r19, r20, buildIndex(r18), r11);     // Catch: Throwable -> L78
        b.a(r3, null);
        return r23;
    L61:
        th = move-exception;
        throw th;     // Catch: Throwable -> L64
    L64:
        th = move-exception;
        b.a(r22, th);     // Catch: Throwable -> L78
        throw th;     // Catch: Throwable -> L78
    L77:
        throw new IOException("not a zip: size=" + r3.size());     // Catch: Throwable -> L78
    L78:
        th = move-exception;
        throw th;     // Catch: Throwable -> L81
    L81:
        th = move-exception;
        b.a(r3, th);
        throw th;
    }

    public static /* synthetic */ ZipFileSystem openZip$default(Path r0, FileSystem r1, Function1 r2, int r3, Object r4) throws IOException {
        if ((r3 & 4) == 0) goto L6;
        r2 = AnonymousClass1.INSTANCE;
    L6:
        return openZip(r0, r1, r2);
    }

    @NotNull
    public static final ZipEntry readEntry(@NotNull final BufferedSource r26) throws IOException {
        Intrinsics.checkNotNullParameter(r26, "<this>");
        int r0 = r26.readIntLe();
        if (r0 != CENTRAL_FILE_HEADER_SIGNATURE) goto L32;
        r26.skip(4);
        int r1 = r26.readShortLe() & 65535;
        if ((r1 & 1) != 0) goto L30;
        int r12 = r26.readShortLe() & 65535;
        Long r13 = dosDateTimeToEpochMillis(r26.readShortLe() & 65535, r26.readShortLe() & 65535);
        long r9 = ((long) r26.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        final Ref$LongRef r11 = new Ref$LongRef();
        r11.element = ((long) r26.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        final Ref$LongRef r14 = new Ref$LongRef();
        r14.element = ((long) r26.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        int r2 = r26.readShortLe() & 65535;
        int r15 = r26.readShortLe() & 65535;
        int r7 = r26.readShortLe() & 65535;
        r26.skip(8);
        final Ref$LongRef r6 = new Ref$LongRef();
        r6.element = ((long) r26.readIntLe()) & MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE;
        String r3 = r26.readUtf8(r2);
        if (h.T(r3, 0, false, 2, null) == true) goto L28;
        if (r14.element != MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) goto L11;
        long r4 = ((long) 8) + 0;
    L13:
        if (r11.element != MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) goto L16;
        r4 = r4 + ((long) 8);
    L16:
        if (r6.element != MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE) goto L18;
        r4 = r4 + ((long) 8);
    L18:
        final long r16 = r4;
        final Ref$BooleanRef r5 = new Ref$BooleanRef();
        readExtra(r26, r15, new C40791(r5, r16, r14, r26, r11, r6));
        if (r16 <= 0) goto L26;
        if (r5.element == true) goto L26;
        throw new IOException("bad zip: zip64 extra required but absent");
    L26:
        return new ZipEntry(Path.Companion.get$default(Path.Companion, "/", false, 1, null).resolve(r3), h.y(r3, "/", false, 2, null), r26.readUtf8(r7), r9, r11.element, r14.element, r12, r13, r6.element);
    L11:
        r4 = 0;
        goto L13
    L28:
        throw new IOException("bad zip: filename contains 0x00");
    L30:
        throw new IOException("unsupported zip: general purpose bit flag=" + getHex(r1));
    L32:
        throw new IOException("bad zip: expected " + getHex(CENTRAL_FILE_HEADER_SIGNATURE) + " but was " + getHex(r0));
    }

    private static final EocdRecord readEocdRecord(BufferedSource r10) throws IOException {
        int r0 = r10.readShortLe() & 65535;
        int r2 = r10.readShortLe() & 65535;
        long r5 = r10.readShortLe() & 65535;
        if (r5 != (r10.readShortLe() & 65535)) goto L9;
        if (r0 != 0) goto L9;
        if (r2 != 0) goto L9;
        r10.skip(4);
        return new EocdRecord(r5, MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE & ((long) r10.readIntLe()), r10.readShortLe() & 65535);
    L9:
        throw new IOException("unsupported zip: spanned");
    }

    private static final void readExtra(BufferedSource r10, int r11, Function2<? super Integer, ? super Long, Unit> r12) {
        long r0 = r11;
    L4:
        if (r0 == 0) goto L20;
        if (r0 < 4) goto L19;
        int r13 = r10.readShortLe() & 65535;
        long r4 = ((long) r10.readShortLe()) & 65535;
        long r1 = r0 - ((long) 4);
        if (r1 < r4) goto L17;
        r10.require(r4);
        long r6 = r10.getBuffer().size();
        r12.invoke(Integer.valueOf(r13), Long.valueOf(r4));
        long r8 = (r10.getBuffer().size() + r4) - r6;
        if (r8 < 0) goto L15;
        if (r8 <= 0) goto L13;
        r10.getBuffer().skip(r8);
    L13:
        r0 = r1 - r4;
        goto L4
    L15:
        throw new IOException("unsupported zip: too many bytes processed for " + r13);
    L17:
        throw new IOException("bad zip: truncated value in extra field");
    L19:
        throw new IOException("bad zip: truncated header in extra field");
    }

    @NotNull
    public static final FileMetadata readLocalHeader(@NotNull BufferedSource r1, @NotNull FileMetadata r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "basicMetadata");
        FileMetadata r3 = readOrSkipLocalHeader(r1, r2);
        Intrinsics.e(r3);
        return r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final FileMetadata readOrSkipLocalHeader(final BufferedSource r17, FileMetadata r18) {
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        if (r18 == null) goto L5;
        T r3 = r18.getLastModifiedAtMillis();
    L6:
        r1.element = r3;
        final Ref$ObjectRef r4 = new Ref$ObjectRef();
        final Ref$ObjectRef r5 = new Ref$ObjectRef();
        int r6 = r17.readIntLe();
        if (r6 != LOCAL_FILE_HEADER_SIGNATURE) goto L19;
        r17.skip(2);
        int r7 = r17.readShortLe() & 65535;
        if ((r7 & 1) != 0) goto L17;
        r17.skip(18);
        long r8 = ((long) r17.readShortLe()) & 65535;
        int r9 = r17.readShortLe() & 65535;
        r17.skip(r8);
        if (r18 != null) goto L14;
        r17.skip(r9);
        return null;
    L14:
        readExtra(r17, r9, new C40801(r17, r1, r4, r5));
        return new FileMetadata(r18.isRegularFile(), r18.isDirectory(), null, r18.getSize(), (Long) r5.element, (Long) r1.element, (Long) r4.element, null, TJ.FLAG_FORCESSE3, null);
    L17:
        throw new IOException("unsupported zip: general purpose bit flag=" + getHex(r7));
    L19:
        throw new IOException("bad zip: expected " + getHex(LOCAL_FILE_HEADER_SIGNATURE) + " but was " + getHex(r6));
    L5:
        r3 = 0;
        goto L6
    }

    private static final EocdRecord readZip64EocdRecord(BufferedSource r8, EocdRecord r9) throws IOException {
        r8.skip(12);
        int r0 = r8.readIntLe();
        int r1 = r8.readIntLe();
        long r3 = r8.readLongLe();
        if (r3 != r8.readLongLe()) goto L9;
        if (r0 != 0) goto L9;
        if (r1 != 0) goto L9;
        r8.skip(8);
        return new EocdRecord(r3, r8.readLongLe(), r9.getCommentByteCount());
    L9:
        throw new IOException("unsupported zip: spanned");
    }

    public static final void skipLocalHeader(@NotNull BufferedSource r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        readOrSkipLocalHeader(r1, null);
    }
}
