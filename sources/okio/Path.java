package okio;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.io.path.p;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.internal._PathKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Path implements Comparable<Path> {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final String DIRECTORY_SEPARATOR = null;

    @NotNull
    private final ByteString bytes;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ Path get$default(Companion r0, File r1, boolean r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r2 = false;
        L6:
            return r0.get(r1, r2);
        }

        public static /* synthetic */ Path get$default(Companion r0, String r1, boolean r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r2 = false;
        L6:
            return r0.get(r1, r2);
        }

        public static /* synthetic */ Path get$default(Companion r0, java.nio.file.Path r1, boolean r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r2 = false;
        L6:
            return r0.get(r1, r2);
        }

        @JvmStatic
        @JvmName
        @NotNull
        @JvmOverloads
        public final Path get(@NotNull File r4) {
            Intrinsics.checkNotNullParameter(r4, "<this>");
            return get$default(this, r4, false, 1, null);
        }

        @JvmStatic
        @JvmName
        @NotNull
        @JvmOverloads
        public final Path get(@NotNull File r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            String r4 = r2.toString();
            Intrinsics.checkNotNullExpressionValue(r4, "toString()");
            return get(r4, r3);
        }

        @JvmStatic
        @JvmName
        @NotNull
        @JvmOverloads
        public final Path get(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "<this>");
            return get$default(this, r4, false, 1, null);
        }

        @JvmStatic
        @JvmName
        @NotNull
        @JvmOverloads
        public final Path get(@NotNull String r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            return _PathKt.commonToPath(r2, r3);
        }

        @JvmStatic
        @JvmName
        @IgnoreJRERequirement
        @NotNull
        @JvmOverloads
        public final Path get(@NotNull java.nio.file.Path r4) {
            Intrinsics.checkNotNullParameter(r4, "<this>");
            return get$default(this, r4, false, 1, null);
        }

        @JvmStatic
        @JvmName
        @IgnoreJRERequirement
        @NotNull
        @JvmOverloads
        public final Path get(@NotNull java.nio.file.Path r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            return get(r2.toString(), r3);
        }
    }

    static {
        Companion = new Companion(null);
        String r0 = File.separator;
        Intrinsics.checkNotNullExpressionValue(r0, "separator");
        DIRECTORY_SEPARATOR = r0;
    }

    public Path(@NotNull ByteString r2) {
        Intrinsics.checkNotNullParameter(r2, "bytes");
        this.bytes = r2;
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final Path get(@NotNull File r1) {
        return Companion.get(r1);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final Path get(@NotNull File r1, boolean r2) {
        return Companion.get(r1, r2);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final Path get(@NotNull String r1) {
        return Companion.get(r1);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final Path get(@NotNull String r1, boolean r2) {
        return Companion.get(r1, r2);
    }

    @JvmStatic
    @JvmName
    @IgnoreJRERequirement
    @NotNull
    @JvmOverloads
    public static final Path get(@NotNull java.nio.file.Path r1) {
        return Companion.get(r1);
    }

    @JvmStatic
    @JvmName
    @IgnoreJRERequirement
    @NotNull
    @JvmOverloads
    public static final Path get(@NotNull java.nio.file.Path r1, boolean r2) {
        return Companion.get(r1, r2);
    }

    public static /* synthetic */ Path resolve$default(Path r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return r0.resolve(r1, r2);
    }

    public static /* synthetic */ Path resolve$default(Path r0, ByteString r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return r0.resolve(r1, r2);
    }

    public static /* synthetic */ Path resolve$default(Path r0, Path r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return r0.resolve(r1, r2);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Path r1) {
        return compareTo2(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NotNull Path r2) {
        Intrinsics.checkNotNullParameter(r2, "other");
        return getBytes$okio().compareTo2(r2.getBytes$okio());
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof Path) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(((Path) r2).getBytes$okio(), getBytes$okio()) == false) goto L7;
        return true;
    }

    @NotNull
    public final ByteString getBytes$okio() {
        return this.bytes;
    }

    @Nullable
    public final Path getRoot() {
        int r0 = _PathKt.access$rootLength(this);
        if (r0 != (-1)) goto L6;
        return null;
    L6:
        return new Path(getBytes$okio().substring(0, r0));
    }

    @NotNull
    public final List<String> getSegments() {
        ArrayList r0 = new ArrayList();
        int r1 = _PathKt.access$rootLength(this);
        if (r1 != (-1)) goto L6;
        r1 = 0;
    L10:
        int r3 = getBytes$okio().size();
        int r4 = r1;
    L11:
        if (r1 >= r3) goto L19;
        if (getBytes$okio().getByte(r1) != ((byte) 47)) goto L15;
    L16:
        r0.add(getBytes$okio().substring(r4, r1));
        r4 = r1 + 1;
    L17:
        r1 = r1 + 1;
        goto L11
    L15:
        if (getBytes$okio().getByte(r1) != ((byte) 92)) goto L17;
    L19:
        if (r4 >= getBytes$okio().size()) goto L21;
        r0.add(getBytes$okio().substring(r4, getBytes$okio().size()));
    L21:
        ArrayList r2 = new ArrayList(r.w(r0, 10));
        Iterator r5 = r0.iterator();
    L23:
        if (r5.hasNext() == false) goto L25;
        r2.add(((ByteString) r5.next()).utf8());
        goto L23
    L25:
        return r2;
    L6:
        if (r1 >= getBytes$okio().size()) goto L10;
        if (getBytes$okio().getByte(r1) != ((byte) 92)) goto L10;
        r1 = r1 + 1;
        goto L10
    }

    @NotNull
    public final List<ByteString> getSegmentsBytes() {
        ArrayList r0 = new ArrayList();
        int r1 = _PathKt.access$rootLength(this);
        if (r1 != (-1)) goto L6;
        r1 = 0;
    L10:
        int r3 = getBytes$okio().size();
        int r4 = r1;
    L11:
        if (r1 >= r3) goto L19;
        if (getBytes$okio().getByte(r1) != ((byte) 47)) goto L15;
    L16:
        r0.add(getBytes$okio().substring(r4, r1));
        r4 = r1 + 1;
    L17:
        r1 = r1 + 1;
        goto L11
    L15:
        if (getBytes$okio().getByte(r1) != ((byte) 92)) goto L17;
    L19:
        if (r4 >= getBytes$okio().size()) goto L21;
        r0.add(getBytes$okio().substring(r4, getBytes$okio().size()));
    L21:
        return r0;
    L6:
        if (r1 >= getBytes$okio().size()) goto L10;
        if (getBytes$okio().getByte(r1) != ((byte) 92)) goto L10;
        r1 = r1 + 1;
        goto L10
    }

    public int hashCode() {
        return getBytes$okio().hashCode();
    }

    public final boolean isAbsolute() {
        if (_PathKt.access$rootLength(this) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isRelative() {
        if (_PathKt.access$rootLength(this) != (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isRoot() {
        if (_PathKt.access$rootLength(this) != getBytes$okio().size()) goto L5;
        return true;
    L5:
        return false;
    }

    @JvmName
    @NotNull
    public final String name() {
        return nameBytes().utf8();
    }

    @JvmName
    @NotNull
    public final ByteString nameBytes() {
        int r0 = _PathKt.access$getIndexOfLastSlash(this);
        if (r0 == (-1)) goto L6;
        return ByteString.substring$default(getBytes$okio(), r0 + 1, 0, 2, null);
    L6:
        if (volumeLetter() == null) goto L11;
        if (getBytes$okio().size() != 2) goto L11;
        return ByteString.EMPTY;
    L11:
        return getBytes$okio();
    }

    @NotNull
    public final Path normalized() {
        return Companion.get(toString(), true);
    }

    @JvmName
    @Nullable
    public final Path parent() {
        if (Intrinsics.c(getBytes$okio(), _PathKt.access$getDOT$p()) == false) goto L5;
        return null;
    L5:
        if (Intrinsics.c(getBytes$okio(), _PathKt.access$getSLASH$p()) == false) goto L7;
        return null;
    L7:
        if (Intrinsics.c(getBytes$okio(), _PathKt.access$getBACKSLASH$p()) == false) goto L9;
        return null;
    L9:
        if (_PathKt.access$lastSegmentIsDotDot(this) == true) goto L43;
        int r0 = _PathKt.access$getIndexOfLastSlash(this);
        if (r0 == 2) goto L14;
    L20:
        if (r0 != 1) goto L25;
        if (getBytes$okio().startsWith(_PathKt.access$getBACKSLASH$p()) == false) goto L25;
        return null;
    L25:
        if (r0 == (-1)) goto L27;
    L32:
        if (r0 == (-1)) goto L42;
        if (r0 != 0) goto L37;
        Path r1 = new Path(ByteString.substring$default(getBytes$okio(), 0, 1, 1, null));
    L41:
        return r1;
    L37:
        return new Path(ByteString.substring$default(getBytes$okio(), 0, r0, 1, null));
    L42:
        return new Path(_PathKt.access$getDOT$p());
    L27:
        if (volumeLetter() == null) goto L32;
        if (getBytes$okio().size() == 2) goto L46;
        r1 = new Path(ByteString.substring$default(getBytes$okio(), 0, 2, 1, null));
        goto L41
    L46:
        return null;
    L14:
        if (volumeLetter() == null) goto L20;
        if (getBytes$okio().size() == 3) goto L44;
        r1 = new Path(ByteString.substring$default(getBytes$okio(), 0, 3, 1, null));
        goto L41
    L44:
        return null;
    L43:
        return null;
    }

    @NotNull
    public final Path relativeTo(@NotNull Path r9) {
        Intrinsics.checkNotNullParameter(r9, "other");
        if (Intrinsics.c(getRoot(), r9.getRoot()) == false) goto L35;
        List<ByteString> r0 = getSegmentsBytes();
        List<ByteString> r2 = r9.getSegmentsBytes();
        int r3 = Math.min(r0.size(), r2.size());
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L9;
        if (Intrinsics.c(r0.get(r5), r2.get(r5)) == false) goto L9;
        r5 = r5 + 1;
    L9:
        boolean r6 = true;
        if (r5 != r3) goto L15;
        if (getBytes$okio().size() != r9.getBytes$okio().size()) goto L15;
        return Companion.get$default(Companion, ".", false, 1, null);
    L15:
        if (r2.subList(r5, r2.size()).indexOf(_PathKt.access$getDOT_DOT$p()) == (-1)) goto L18;
        r6 = false;
    L18:
        if (r6 == false) goto L33;
        Buffer r1 = new Buffer();
        ByteString r10 = _PathKt.access$getSlash(r9);
        if (r10 != null) goto L24;
        r10 = _PathKt.access$getSlash(this);
        if (r10 != null) goto L24;
        r10 = _PathKt.access$toSlash(DIRECTORY_SEPARATOR);
    L24:
        int r4 = r2.size();
        int r7 = r5;
    L25:
        if (r7 >= r4) goto L27;
        r1.write(_PathKt.access$getDOT_DOT$p());
        r1.write(r10);
        r7 = r7 + 1;
        goto L25
    L27:
        int r8 = r0.size();
    L28:
        if (r5 >= r8) goto L31;
        r1.write(r0.get(r5));
        r1.write(r10);
        r5 = r5 + 1;
        goto L28
    L31:
        return _PathKt.toPath(r1, false);
    L33:
        throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + r9).toString());
    L35:
        throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + r9).toString());
    }

    @JvmName
    @NotNull
    public final Path resolve(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "child");
        return _PathKt.commonResolve(this, _PathKt.toPath(new Buffer().writeUtf8(r2), false), false);
    }

    @NotNull
    public final Path resolve(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "child");
        return _PathKt.commonResolve(this, _PathKt.toPath(new Buffer().writeUtf8(r2), false), r3);
    }

    @JvmName
    @NotNull
    public final Path resolve(@NotNull ByteString r2) {
        Intrinsics.checkNotNullParameter(r2, "child");
        return _PathKt.commonResolve(this, _PathKt.toPath(new Buffer().write(r2), false), false);
    }

    @NotNull
    public final Path resolve(@NotNull ByteString r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "child");
        return _PathKt.commonResolve(this, _PathKt.toPath(new Buffer().write(r2), false), r3);
    }

    @JvmName
    @NotNull
    public final Path resolve(@NotNull Path r2) {
        Intrinsics.checkNotNullParameter(r2, "child");
        return _PathKt.commonResolve(this, r2, false);
    }

    @NotNull
    public final Path resolve(@NotNull Path r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "child");
        return _PathKt.commonResolve(this, r2, r3);
    }

    @NotNull
    public final File toFile() {
        return new File(toString());
    }

    @IgnoreJRERequirement
    @NotNull
    public final java.nio.file.Path toNioPath() {
        java.nio.file.Path r0 = p.a(toString(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(r0, "get(toString())");
        return r0;
    }

    @NotNull
    public String toString() {
        return getBytes$okio().utf8();
    }

    @JvmName
    @Nullable
    public final Character volumeLetter() {
        boolean r2 = false;
        if (ByteString.indexOf$default(getBytes$okio(), _PathKt.access$getSLASH$p(), 0, 2, null) == (-1)) goto L6;
        return null;
    L6:
        if (getBytes$okio().size() >= 2) goto L9;
        return null;
    L9:
        if (getBytes$okio().getByte(1) != ((byte) 58)) goto L29;
        char r0 = (char) getBytes$okio().getByte(0);
        if ('a' <= r0) goto L14;
    L16:
        boolean r3 = false;
    L17:
        if (r3 == true) goto L26;
        if ('A' <= r0) goto L21;
    L23:
        if (r2 == true) goto L26;
        return null;
    L21:
        if (r0 >= '[') goto L23;
        r2 = true;
    L26:
        return Character.valueOf(r0);
    L14:
        if (r0 >= '{') goto L16;
        r3 = true;
        goto L17
    L29:
        return null;
    }
}
