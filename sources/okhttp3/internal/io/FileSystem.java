package okhttp3.internal.io;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;
import okio.Sink;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface FileSystem {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final FileSystem SYSTEM = null;

    @Metadata
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = null;

        @Metadata
        private static final class SystemFileSystem implements FileSystem {
            public SystemFileSystem() {
            }

            @Override // okhttp3.internal.io.FileSystem
            @NotNull
            public Sink appendingSink(@NotNull File r2) throws FileNotFoundException {
                Intrinsics.checkNotNullParameter(r2, "file");
                return Okio.appendingSink(r2);
            L5:
                r2.getParentFile().mkdirs();
                return Okio.appendingSink(r2);
            }

            @Override // okhttp3.internal.io.FileSystem
            public void delete(@NotNull File r3) throws IOException {
                Intrinsics.checkNotNullParameter(r3, "file");
                if (r3.delete() == false) goto L5;
                return;
            L5:
                if (r3.exists() == true) goto L8;
                return;
            L8:
                throw new IOException(Intrinsics.o("failed to delete ", r3));
            }

            @Override // okhttp3.internal.io.FileSystem
            public void deleteContents(@NotNull File r5) throws IOException {
                Intrinsics.checkNotNullParameter(r5, "directory");
                File[] r0 = r5.listFiles();
                if (r0 == null) goto L16;
                int r6 = 0;
                int r1 = r0.length;
            L5:
                if (r6 >= r1) goto L14;
                File r2 = r0[r6];
                r6 = r6 + 1;
                if (r2.isDirectory() == false) goto L10;
                Intrinsics.checkNotNullExpressionValue(r2, "file");
                deleteContents(r2);
            L10:
                if (r2.delete() == true) goto L5;
                throw new IOException(Intrinsics.o("failed to delete ", r2));
            L14:
                return;
            L16:
                throw new IOException(Intrinsics.o("not a readable directory: ", r5));
            }

            @Override // okhttp3.internal.io.FileSystem
            public boolean exists(@NotNull File r2) {
                Intrinsics.checkNotNullParameter(r2, "file");
                return r2.exists();
            }

            @Override // okhttp3.internal.io.FileSystem
            public void rename(@NotNull File r4, @NotNull File r5) throws IOException {
                Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
                Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.TO);
                delete(r5);
                if (r4.renameTo(r5) == false) goto L6;
                return;
            L6:
                throw new IOException("failed to rename " + r4 + " to " + r5);
            }

            @Override // okhttp3.internal.io.FileSystem
            @NotNull
            public Sink sink(@NotNull File r5) throws FileNotFoundException {
                Intrinsics.checkNotNullParameter(r5, "file");
                return Okio.sink$default(r5, false, 1, null);
            L5:
                r5.getParentFile().mkdirs();
                return Okio.sink$default(r5, false, 1, null);
            }

            @Override // okhttp3.internal.io.FileSystem
            public long size(@NotNull File r3) {
                Intrinsics.checkNotNullParameter(r3, "file");
                return r3.length();
            }

            @Override // okhttp3.internal.io.FileSystem
            @NotNull
            public Source source(@NotNull File r2) throws FileNotFoundException {
                Intrinsics.checkNotNullParameter(r2, "file");
                return Okio.source(r2);
            }

            @NotNull
            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        static {
            $$INSTANCE = new Companion();
        }

        private Companion() {
        }
    }

    static {
        Companion = Companion.$$INSTANCE;
        SYSTEM = new Companion.SystemFileSystem();
    }

    @NotNull
    Sink appendingSink(@NotNull File r1) throws FileNotFoundException;

    void delete(@NotNull File r1) throws IOException;

    void deleteContents(@NotNull File r1) throws IOException;

    boolean exists(@NotNull File r1);

    void rename(@NotNull File r1, @NotNull File r2) throws IOException;

    @NotNull
    Sink sink(@NotNull File r1) throws FileNotFoundException;

    long size(@NotNull File r1);

    @NotNull
    Source source(@NotNull File r1) throws FileNotFoundException;
}
