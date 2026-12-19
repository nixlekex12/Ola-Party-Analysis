package kshark;

import java.io.File;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c implements b {

    @NotNull
    private final File a;

    @Metadata
    public static final class a implements w {
        final /* synthetic */ FileChannel a;

        a(FileChannel r1) {
            this.a = r1;
        }

        @Override // kshark.w
        public long P(@NotNull Buffer r8, long r9, long r11) {
            Intrinsics.checkNotNullParameter(r8, "sink");
            return this.a.transferTo(r9, r11, r8);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }
    }

    public c(@NotNull File r2) {
        Intrinsics.checkNotNullParameter(r2, "file");
        this.a = r2;
    }

    @Override // kshark.x
    @NotNull
    public w a() {
        return new a(new FileInputStream(this.a).getChannel());
    }

    @Override // kshark.b0
    @NotNull
    public BufferedSource b() {
        BufferedSource r0 = Okio.buffer(Okio.source(new FileInputStream(this.a)));
        Intrinsics.checkNotNullExpressionValue(r0, "buffer(Okio.source(file.inputStream()))");
        return r0;
    }
}
