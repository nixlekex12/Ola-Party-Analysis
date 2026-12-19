package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import kotlin.Metadata;
import kotlin.io.path.a0;
import kotlin.io.path.l0;
import kotlin.jvm.internal.Intrinsics;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@IgnoreJRERequirement
public final class NioSystemFileSystem extends JvmSystemFileSystem {
    public NioSystemFileSystem() {
    }

    private final Long zeroToNull(FileTime r6) {
        Long r7 = Long.valueOf(a.a(r6));
        if (r7.longValue() == 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L10;
        return null;
    L10:
        return r7;
    L5:
        r0 = false;
        goto L6
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public void atomicMove(@NotNull Path r4, @NotNull Path r5) {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "target");
        b.a(r4.toNioPath(), r5.toNioPath(), new CopyOption[]{StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING});     // Catch: UnsupportedOperationException -> L5 NoSuchFileException -> L7
        return;
    L7:
        e = move-exception;
        throw new FileNotFoundException(c.a(e));
    L6:
        throw new IOException("atomic move not supported");
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    public void createSymlink(@NotNull Path r2, @NotNull Path r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "target");
        d.a(r2.toNioPath(), r3.toNioPath(), new FileAttribute[0]);
    }

    @Override // okio.JvmSystemFileSystem, okio.FileSystem
    @Nullable
    public FileMetadata metadataOrNull(@NotNull Path r20) {
        Intrinsics.checkNotNullParameter(r20, "path");
        java.nio.file.Path r1 = r20.toNioPath();
        Long r2 = null;
        BasicFileAttributes r3 = a0.a(r1, BasicFileAttributes.class, new LinkOption[]{LinkOption.NOFOLLOW_LINKS});     // Catch: Throwable -> L25
        if (e.a(r3) == false) goto L7;
        java.nio.file.Path r4 = com.yy.base.fdutils.b.a(r1);
    L8:
        boolean r9 = f.a(r3);
        boolean r10 = l0.a(r3);
        if (r4 == null) goto L11;
        Path r11 = Path.Companion.get$default(Path.Companion, r4, false, 1, null);
    L12:
        Long r12 = Long.valueOf(g.a(r3));
        FileTime r5 = h.a(r3);
        if (r5 == null) goto L15;
        Long r13 = zeroToNull(r5);
    L16:
        FileTime r6 = i.a(r3);
        if (r6 == null) goto L19;
        Long r14 = zeroToNull(r6);
    L20:
        FileTime r7 = j.a(r3);
        if (r7 == null) goto L24;
        r2 = zeroToNull(r7);
    L24:
        return new FileMetadata(r9, r10, r11, r12, r13, r14, r2, null, TJ.FLAG_FORCESSE3, null);
    L19:
        r14 = null;
        goto L20
    L15:
        r13 = null;
        goto L16
    L11:
        r11 = null;
        goto L12
    L7:
        r4 = null;
    L25:
        return null;
    }

    @Override // okio.JvmSystemFileSystem
    @NotNull
    public String toString() {
        return "NioSystemFileSystem";
    }
}
