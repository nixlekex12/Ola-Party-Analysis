package kotlin.io;

import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class d extends ByteArrayOutputStream {
    public d(int r1) {
        super(r1);
    }

    @NotNull
    public final byte[] a() {
        byte[] r0 = ((ByteArrayOutputStream) this).buf;
        Intrinsics.checkNotNullExpressionValue(r0, "buf");
        return r0;
    }
}
