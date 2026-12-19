package okio;

import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class FileMetadata {

    @Nullable
    private final Long createdAtMillis;

    @NotNull
    private final Map<kotlin.reflect.c<?>, Object> extras;
    private final boolean isDirectory;
    private final boolean isRegularFile;

    @Nullable
    private final Long lastAccessedAtMillis;

    @Nullable
    private final Long lastModifiedAtMillis;

    @Nullable
    private final Long size;

    @Nullable
    private final Path symlinkTarget;

    public FileMetadata() {
        this(false, false, null, null, null, null, null, null, 255, null);
    }

    public FileMetadata(boolean r2, boolean r3, @Nullable Path r4, @Nullable Long r5, @Nullable Long r6, @Nullable Long r7, @Nullable Long r8, @NotNull Map<kotlin.reflect.c<?>, ? extends Object> r9) {
        Intrinsics.checkNotNullParameter(r9, "extras");
        this.isRegularFile = r2;
        this.isDirectory = r3;
        this.symlinkTarget = r4;
        this.size = r5;
        this.createdAtMillis = r6;
        this.lastModifiedAtMillis = r7;
        this.lastAccessedAtMillis = r8;
        this.extras = j0.v(r9);
    }

    public /* synthetic */ FileMetadata(boolean r10, boolean r11, Path r12, Long r13, Long r14, Long r15, Long r16, Map r17, int r18, DefaultConstructorMarker r19) {
        boolean r2 = false;
        if ((r18 & 1) == 0) goto L5;
        boolean r1 = false;
    L7:
        if ((r18 & 2) != 0) goto L10;
        r2 = r11;
    L10:
        Long r4 = null;
        if ((r18 & 4) == 0) goto L13;
        Path r3 = null;
    L15:
        if ((r18 & 8) == 0) goto L17;
        Long r5 = null;
    L19:
        if ((r18 & 16) == 0) goto L21;
        Long r6 = null;
    L23:
        if ((r18 & 32) == 0) goto L25;
        Long r7 = null;
    L27:
        if ((r18 & 64) != 0) goto L31;
        r4 = r16;
    L31:
        if ((r18 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        Map r0 = j0.h();
    L34:
        this(r1, r2, r3, r5, r6, r7, r4, r0);
        return;
    L33:
        r0 = r17;
        goto L34
    L25:
        r7 = r15;
        goto L27
    L21:
        r6 = r14;
        goto L23
    L17:
        r5 = r13;
        goto L19
    L13:
        r3 = r12;
        goto L15
    L5:
        r1 = r10;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FileMetadata copy$default(FileMetadata r9, boolean r10, boolean r11, Path r12, Long r13, Long r14, Long r15, Long r16, Map r17, int r18, Object r19) {
        if ((r18 & 1) == 0) goto L5;
        boolean r2 = r9.isRegularFile;
    L7:
        if ((r18 & 2) == 0) goto L9;
        boolean r3 = r9.isDirectory;
    L11:
        if ((r18 & 4) == 0) goto L13;
        Path r4 = r9.symlinkTarget;
    L15:
        if ((r18 & 8) == 0) goto L17;
        Long r5 = r9.size;
    L19:
        if ((r18 & 16) == 0) goto L21;
        Long r6 = r9.createdAtMillis;
    L23:
        if ((r18 & 32) == 0) goto L25;
        Long r7 = r9.lastModifiedAtMillis;
    L27:
        if ((r18 & 64) == 0) goto L29;
        Long r8 = r9.lastAccessedAtMillis;
    L31:
        if ((r18 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        Map r1 = r9.extras;
    L35:
        return r9.copy(r2, r3, r4, r5, r6, r7, r8, r1);
    L33:
        r1 = r17;
        goto L35
    L29:
        r8 = r16;
        goto L31
    L25:
        r7 = r15;
        goto L27
    L21:
        r6 = r14;
        goto L23
    L17:
        r5 = r13;
        goto L19
    L13:
        r4 = r12;
        goto L15
    L9:
        r3 = r11;
        goto L11
    L5:
        r2 = r10;
        goto L7
    }

    @NotNull
    public final FileMetadata copy(boolean r11, boolean r12, @Nullable Path r13, @Nullable Long r14, @Nullable Long r15, @Nullable Long r16, @Nullable Long r17, @NotNull Map<kotlin.reflect.c<?>, ? extends Object> r18) {
        Intrinsics.checkNotNullParameter(r18, "extras");
        return new FileMetadata(r11, r12, r13, r14, r15, r16, r17, r18);
    }

    @Nullable
    public final <T> T extra(@NotNull kotlin.reflect.c<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Object r0 = this.extras.get(r2);
        if (r0 != null) goto L7;
        return null;
    L7:
        return (T) kotlin.reflect.d.a(r2, r0);
    }

    @Nullable
    public final Long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    @NotNull
    public final Map<kotlin.reflect.c<?>, Object> getExtras() {
        return this.extras;
    }

    @Nullable
    public final Long getLastAccessedAtMillis() {
        return this.lastAccessedAtMillis;
    }

    @Nullable
    public final Long getLastModifiedAtMillis() {
        return this.lastModifiedAtMillis;
    }

    @Nullable
    public final Long getSize() {
        return this.size;
    }

    @Nullable
    public final Path getSymlinkTarget() {
        return this.symlinkTarget;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public final boolean isRegularFile() {
        return this.isRegularFile;
    }

    @NotNull
    public String toString() {
        ArrayList r0 = new ArrayList();
        if (this.isRegularFile == false) goto L6;
        r0.add("isRegularFile");
    L6:
        if (this.isDirectory == false) goto L9;
        r0.add("isDirectory");
    L9:
        if (this.size == null) goto L12;
        r0.add("byteCount=" + this.size);
    L12:
        if (this.createdAtMillis == null) goto L15;
        r0.add("createdAt=" + this.createdAtMillis);
    L15:
        if (this.lastModifiedAtMillis == null) goto L18;
        r0.add("lastModifiedAt=" + this.lastModifiedAtMillis);
    L18:
        if (this.lastAccessedAtMillis == null) goto L21;
        r0.add("lastAccessedAt=" + this.lastAccessedAtMillis);
    L21:
        if ((!this.extras.isEmpty()) == false) goto L24;
        r0.add("extras=" + this.extras);
    L24:
        return r.r0(r0, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }
}
