package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import okio.internal.ResourceFileSystem;
import okio.internal.ZipKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final /* synthetic */ class Okio__JvmOkioKt {
    private static final Logger logger = null;

    static {
        logger = Logger.getLogger("okio.Okio");
    }

    public static final /* synthetic */ Logger access$getLogger$p() {
        return logger;
    }

    @NotNull
    public static final Sink appendingSink(@NotNull File r2) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return Okio.sink(new FileOutputStream(r2, true));
    }

    @NotNull
    public static final FileSystem asResourceFileSystem(@NotNull ClassLoader r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new ResourceFileSystem(r2, true);
    }

    @NotNull
    public static final CipherSink cipherSink(@NotNull Sink r1, @NotNull Cipher r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "cipher");
        return new CipherSink(Okio.buffer(r1), r2);
    }

    @NotNull
    public static final CipherSource cipherSource(@NotNull Source r1, @NotNull Cipher r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "cipher");
        return new CipherSource(Okio.buffer(r1), r2);
    }

    @NotNull
    public static final HashingSink hashingSink(@NotNull Sink r1, @NotNull MessageDigest r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "digest");
        return new HashingSink(r1, r2);
    }

    @NotNull
    public static final HashingSink hashingSink(@NotNull Sink r1, @NotNull Mac r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "mac");
        return new HashingSink(r1, r2);
    }

    @NotNull
    public static final HashingSource hashingSource(@NotNull Source r1, @NotNull MessageDigest r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "digest");
        return new HashingSource(r1, r2);
    }

    @NotNull
    public static final HashingSource hashingSource(@NotNull Source r1, @NotNull Mac r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "mac");
        return new HashingSource(r1, r2);
    }

    public static final boolean isAndroidGetsocknameError(@NotNull AssertionError r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (r4.getCause() == null) goto L11;
        String r5 = r4.getMessage();
        if (r5 == null) goto L7;
        boolean r6 = kotlin.text.h.U(r5, "getsockname failed", false, 2, null);
    L8:
        if (r6 == false) goto L12;
        return true;
    L12:
        return false;
    L7:
        r6 = false;
        goto L8
    L11:
        return false;
    }

    @NotNull
    public static final FileSystem openZip(@NotNull FileSystem r2, @NotNull Path r3) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "zipPath");
        return ZipKt.openZip$default(r3, r2, null, 4, null);
    }

    @JvmOverloads
    @NotNull
    public static final Sink sink(@NotNull File r3) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        return Okio.sink$default(r3, false, 1, null);
    }

    @JvmOverloads
    @NotNull
    public static final Sink sink(@NotNull File r1, boolean r2) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Okio.sink(new FileOutputStream(r1, r2));
    }

    @NotNull
    public static final Sink sink(@NotNull OutputStream r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new OutputStreamSink(r2, new Timeout());
    }

    @NotNull
    public static final Sink sink(@NotNull Socket r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        SocketAsyncTimeout r0 = new SocketAsyncTimeout(r3);
        OutputStream r4 = r3.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(r4, "getOutputStream()");
        return r0.sink(new OutputStreamSink(r4, r0));
    }

    @IgnoreJRERequirement
    @NotNull
    public static final Sink sink(@NotNull java.nio.file.Path r1, @NotNull OpenOption... r2) throws IOException {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "options");
        OutputStream r3 = l.a(r1, (OpenOption[]) Arrays.copyOf(r2, r2.length));
        Intrinsics.checkNotNullExpressionValue(r3, "newOutputStream(this, *options)");
        return Okio.sink(r3);
    }

    public static /* synthetic */ Sink sink$default(File r0, boolean r1, int r2, Object r3) throws FileNotFoundException {
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return Okio.sink(r0, r1);
    }

    @NotNull
    public static final Source source(@NotNull File r2) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new InputStreamSource(new FileInputStream(r2), Timeout.NONE);
    }

    @NotNull
    public static final Source source(@NotNull InputStream r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new InputStreamSource(r2, new Timeout());
    }

    @NotNull
    public static final Source source(@NotNull Socket r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        SocketAsyncTimeout r0 = new SocketAsyncTimeout(r3);
        InputStream r4 = r3.getInputStream();
        Intrinsics.checkNotNullExpressionValue(r4, "getInputStream()");
        return r0.source(new InputStreamSource(r4, r0));
    }

    @IgnoreJRERequirement
    @NotNull
    public static final Source source(@NotNull java.nio.file.Path r1, @NotNull OpenOption... r2) throws IOException {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "options");
        InputStream r3 = k.a(r1, (OpenOption[]) Arrays.copyOf(r2, r2.length));
        Intrinsics.checkNotNullExpressionValue(r3, "newInputStream(this, *options)");
        return Okio.source(r3);
    }
}
