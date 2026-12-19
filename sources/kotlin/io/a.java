package kotlin.io;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@JvmName
public final class a {
    public static final long a(@NotNull InputStream r5, @NotNull OutputStream r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "out");
        byte[] r8 = new byte[r7];
        int r0 = r5.read(r8);
        long r1 = 0;
    L3:
        if (r0 < 0) goto L5;
        r6.write(r8, 0, r0);
        r1 = r1 + ((long) r0);
        r0 = r5.read(r8);
        goto L3
    L5:
        return r1;
    }

    public static /* synthetic */ long b(InputStream r0, OutputStream r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = Segment.SIZE;
    L6:
        return a(r0, r1, r2);
    }

    @SinceKotlin
    @NotNull
    public static final byte[] c(@NotNull InputStream r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(Math.max(Segment.SIZE, r4.available()));
        b(r4, r0, 0, 2, null);
        byte[] r5 = r0.toByteArray();
        Intrinsics.checkNotNullExpressionValue(r5, "buffer.toByteArray()");
        return r5;
    }
}
