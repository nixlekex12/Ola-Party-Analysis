package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.view.Surface;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
final class GifInfoHandle {
    private volatile long a;

    static {
        k.b();
    }

    GifInfoHandle() {
    }

    GifInfoHandle(AssetFileDescriptor r5) throws IOException {
        this.a = q(r5.getFileDescriptor(), r5.getStartOffset(), false);     // Catch: Throwable -> L6
        r5.close();     // Catch: IOException -> L9
        return;
    L17:
        return;
    L6:
        th = move-exception;
        r5.close();     // Catch: IOException -> L10
    L8:
        throw th;
    }

    GifInfoHandle(FileDescriptor r4) throws GifIOException {
        this.a = q(r4, 0, true);
    }

    GifInfoHandle(InputStream r3) throws GifIOException {
        if (r3.markSupported() == false) goto L7;
        this.a = openStream(r3);
        return;
    L7:
        throw new IllegalArgumentException("InputStream does not support marking");
    }

    GifInfoHandle(String r3) throws GifIOException {
        this.a = openFile(r3);
    }

    GifInfoHandle(ByteBuffer r3) throws GifIOException {
        this.a = openDirectByteBuffer(r3);
    }

    GifInfoHandle(byte[] r3) throws GifIOException {
        this.a = openByteArray(r3);
    }

    private static native void bindSurface(long r0, Surface r2, long[] r3);

    static native int createTempNativeFileDescriptor() throws GifIOException;

    static native int extractNativeFileDescriptor(FileDescriptor r0, boolean r1) throws GifIOException;

    private static native void free(long r0);

    private static native long getAllocationByteCount(long r0);

    private static native String getComment(long r0);

    private static native int getCurrentFrameIndex(long r0);

    private static native int getCurrentLoop(long r0);

    private static native int getCurrentPosition(long r0);

    private static native int getDuration(long r0);

    private static native int getFrameDuration(long r0, int r2);

    private static native int getHeight(long r0);

    private static native int getLoopCount(long r0);

    private static native long getMetadataByteCount(long r0);

    private static native int getNativeErrorCode(long r0);

    private static native int getNumberOfFrames(long r0);

    private static native long[] getSavedState(long r0);

    private static native long getSourceLength(long r0);

    private static native int getWidth(long r0);

    private static native void glTexImage2D(long r0, int r2, int r3);

    private static native void glTexSubImage2D(long r0, int r2, int r3);

    private static native void initTexImageDescriptor(long r0);

    private static native boolean isAnimationCompleted(long r0);

    private static native boolean isOpaque(long r0);

    @RequiresApi
    private static int k(FileDescriptor r1, boolean r2) throws GifIOException, ErrnoException {
        int r0 = createTempNativeFileDescriptor();     // Catch: Throwable -> L6
        Os.dup2(r1, r0);     // Catch: Throwable -> L6
        if (r2 == false) goto L5;
        Os.close(r1);
    L5:
        return r0;
    L6:
        th = move-exception;
        if (r2 == false) goto L9;
        Os.close(r1);
    L9:
        throw th;
    }

    static native long openByteArray(byte[] r0) throws GifIOException;

    static native long openDirectByteBuffer(ByteBuffer r0) throws GifIOException;

    static native long openFile(String r0) throws GifIOException;

    static native long openNativeFileDescriptor(int r0, long r1) throws GifIOException;

    static native long openStream(InputStream r0) throws GifIOException;

    private static native void postUnbindSurface(long r0);

    private static long q(FileDescriptor r2, long r3, boolean r5) throws GifIOException {
        if (Build.VERSION.SDK_INT > 27) goto L12;
        int r4 = extractNativeFileDescriptor(r2, r5);
    L11:
        return openNativeFileDescriptor(r4, r3);
    L12:
        r4 = k(r2, r5);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        throw new GifIOException(GifError.OPEN_FAILED.errorCode, e.getMessage());
    }

    static GifInfoHandle r(ContentResolver r2, Uri r3) throws IOException {
        if ("file".equals(r3.getScheme()) == true) goto L5;
        AssetFileDescriptor r4 = r2.openAssetFileDescriptor(r3, "r");
        if (r4 == null) goto L11;
        return new GifInfoHandle(r4);
    L11:
        throw new IOException("Could not open AssetFileDescriptor for " + r3);
    L5:
        return new GifInfoHandle(r3.getPath());
    }

    private static native long renderFrame(long r0, Bitmap r2);

    private static native boolean reset(long r0);

    private static native long restoreRemainder(long r0);

    private static native int restoreSavedState(long r0, long[] r2, Bitmap r3);

    private static native void saveRemainder(long r0);

    private static native void seekToFrame(long r0, int r2, Bitmap r3);

    private static native void seekToFrameGL(long r0, int r2);

    private static native void seekToTime(long r0, int r2, Bitmap r3);

    private static native void setLoopCount(long r0, char r2);

    private static native void setOptions(long r0, char r2, boolean r3);

    private static native void setSpeedFactor(long r0, float r2);

    private static native void startDecoderThread(long r0);

    private static native void stopDecoderThread(long r0);

    synchronized void A(@IntRange int r3, Bitmap r4) {
        monitor-enter(this);
        seekToTime(this.a, r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    void B(@IntRange int r3) {
        if (r3 < 0) goto L13;
        if (r3 > 65535) goto L13;
        monitor-enter(this);
        setLoopCount(this.a, (char) r3);     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new IllegalArgumentException("Loop count of range <0, 65535>");
    }

    void C(char r3, boolean r4) {
        setOptions(this.a, r3, r4);
    }

    void D(@FloatRange float r3) {
        if (r3 <= 0.0f) goto L17;
        if (Float.isNaN(r3) == true) goto L17;
        if (r3 >= 4.656613E-10f) goto L9;
        r3 = 4.656613E-10f;
    L9:
        monitor-enter(this);
        setSpeedFactor(this.a, r3);     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    L17:
        throw new IllegalArgumentException("Speed factor is not positive");
    }

    void a(Surface r3, long[] r4) {
        bindSurface(this.a, r3, r4);
    }

    synchronized long b() {
        monitor-enter(this);
        long r0 = getAllocationByteCount(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized int c() {
        monitor-enter(this);
        int r0 = getCurrentFrameIndex(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized int d() {
        monitor-enter(this);
        int r0 = getCurrentLoop(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized int e() {
        monitor-enter(this);
        int r0 = getCurrentPosition(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized int f() {
        monitor-enter(this);
        int r0 = getDuration(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    protected void finalize() throws Throwable {
        t();     // Catch: Throwable -> L5
        super.finalize();
        return;
    L5:
        th = move-exception;
        super.finalize();
        throw th;
    }

    synchronized int g() {
        monitor-enter(this);
        int r0 = getHeight(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized int h() {
        monitor-enter(this);
        int r0 = getLoopCount(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized long i() {
        monitor-enter(this);
        long r0 = getMetadataByteCount(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized int j() {
        monitor-enter(this);
        int r0 = getNativeErrorCode(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized int l() {
        monitor-enter(this);
        int r0 = getNumberOfFrames(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized long[] m() {
        monitor-enter(this);
        long[] r0 = getSavedState(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized int n() {
        monitor-enter(this);
        int r0 = getWidth(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean o() {
        monitor-enter(this);
        boolean r0 = isOpaque(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean p() {
        monitor-enter(this);
        if (this.a != 0) goto L7;
        boolean r0 = true;
    L8:
        monitor-exit(this);
        return r0;
    L7:
        r0 = false;
    L10:
        th = move-exception;
        throw th;
    }

    synchronized void s() {
        monitor-enter(this);
        postUnbindSurface(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void t() {
        monitor-enter(this);
        free(this.a);     // Catch: Throwable -> L6
        this.a = 0;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized long u(Bitmap r3) {
        monitor-enter(this);
        long r0 = renderFrame(this.a, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean v() {
        monitor-enter(this);
        boolean r0 = reset(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized long w() {
        monitor-enter(this);
        long r0 = restoreRemainder(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized int x(long[] r3, Bitmap r4) {
        monitor-enter(this);
        int r5 = restoreSavedState(this.a, r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void y() {
        monitor-enter(this);
        saveRemainder(this.a);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void z(@IntRange int r3, Bitmap r4) {
        monitor-enter(this);
        seekToFrame(this.a, r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
