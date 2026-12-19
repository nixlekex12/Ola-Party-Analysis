package okio;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Okio {
    @NotNull
    public static final Sink appendingSink(@NotNull File r0) throws FileNotFoundException {
        return Okio__JvmOkioKt.appendingSink(r0);
    }

    @NotNull
    public static final FileSystem asResourceFileSystem(@NotNull ClassLoader r0) {
        return Okio__JvmOkioKt.asResourceFileSystem(r0);
    }

    @JvmName
    @NotNull
    public static final Sink blackhole() {
        return Okio__OkioKt.blackhole();
    }

    @NotNull
    public static final BufferedSink buffer(@NotNull Sink r0) {
        return Okio__OkioKt.buffer(r0);
    }

    @NotNull
    public static final BufferedSource buffer(@NotNull Source r0) {
        return Okio__OkioKt.buffer(r0);
    }

    @NotNull
    public static final CipherSink cipherSink(@NotNull Sink r0, @NotNull Cipher r1) {
        return Okio__JvmOkioKt.cipherSink(r0, r1);
    }

    @NotNull
    public static final CipherSource cipherSource(@NotNull Source r0, @NotNull Cipher r1) {
        return Okio__JvmOkioKt.cipherSource(r0, r1);
    }

    @NotNull
    public static final HashingSink hashingSink(@NotNull Sink r0, @NotNull MessageDigest r1) {
        return Okio__JvmOkioKt.hashingSink(r0, r1);
    }

    @NotNull
    public static final HashingSink hashingSink(@NotNull Sink r0, @NotNull Mac r1) {
        return Okio__JvmOkioKt.hashingSink(r0, r1);
    }

    @NotNull
    public static final HashingSource hashingSource(@NotNull Source r0, @NotNull MessageDigest r1) {
        return Okio__JvmOkioKt.hashingSource(r0, r1);
    }

    @NotNull
    public static final HashingSource hashingSource(@NotNull Source r0, @NotNull Mac r1) {
        return Okio__JvmOkioKt.hashingSource(r0, r1);
    }

    public static final boolean isAndroidGetsocknameError(@NotNull AssertionError r0) {
        return Okio__JvmOkioKt.isAndroidGetsocknameError(r0);
    }

    @NotNull
    public static final FileSystem openZip(@NotNull FileSystem r0, @NotNull Path r1) throws IOException {
        return Okio__JvmOkioKt.openZip(r0, r1);
    }

    @JvmOverloads
    @NotNull
    public static final Sink sink(@NotNull File r0) throws FileNotFoundException {
        return Okio__JvmOkioKt.sink(r0);
    }

    @JvmOverloads
    @NotNull
    public static final Sink sink(@NotNull File r0, boolean r1) throws FileNotFoundException {
        return Okio__JvmOkioKt.sink(r0, r1);
    }

    @NotNull
    public static final Sink sink(@NotNull OutputStream r0) {
        return Okio__JvmOkioKt.sink(r0);
    }

    @NotNull
    public static final Sink sink(@NotNull Socket r0) throws IOException {
        return Okio__JvmOkioKt.sink(r0);
    }

    @IgnoreJRERequirement
    @NotNull
    public static final Sink sink(@NotNull java.nio.file.Path r0, @NotNull OpenOption... r1) throws IOException {
        return Okio__JvmOkioKt.sink(r0, r1);
    }

    public static /* synthetic */ Sink sink$default(File r0, boolean r1, int r2, Object r3) throws FileNotFoundException {
        return Okio__JvmOkioKt.sink$default(r0, r1, r2, r3);
    }

    @NotNull
    public static final Source source(@NotNull File r0) throws FileNotFoundException {
        return Okio__JvmOkioKt.source(r0);
    }

    @NotNull
    public static final Source source(@NotNull InputStream r0) {
        return Okio__JvmOkioKt.source(r0);
    }

    @NotNull
    public static final Source source(@NotNull Socket r0) throws IOException {
        return Okio__JvmOkioKt.source(r0);
    }

    @IgnoreJRERequirement
    @NotNull
    public static final Source source(@NotNull java.nio.file.Path r0, @NotNull OpenOption... r1) throws IOException {
        return Okio__JvmOkioKt.source(r0, r1);
    }

    public static final <T extends Closeable, R> R use(T r0, @NotNull Function1<? super T, ? extends R> r1) {
        return (R) Okio__OkioKt.use(r0, r1);
    }
}
