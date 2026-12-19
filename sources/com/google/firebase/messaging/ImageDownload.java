package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
public class ImageDownload implements Closeable {

    @Nullable
    private volatile Future<?> future;

    @Nullable
    private Task<Bitmap> task;
    private final URL url;

    private ImageDownload(URL r1) {
        this.url = r1;
    }

    public static /* synthetic */ void a(ImageDownload r0, TaskCompletionSource r1) {
        r0.lambda$start$0(r1);
    }

    private byte[] blockingDownloadBytes() throws IOException {
        URLConnection r0 = this.url.openConnection();
        if (r0.getContentLength() > 1048576) goto L21;
        InputStream r1 = r0.getInputStream();
        byte[] r2 = ByteStreams.toByteArray(ByteStreams.limit(r1, 1048577));     // Catch: Throwable -> L13
        if (r1 == null) goto L8;
        r1.close();
    L8:
        Log.isLoggable("FirebaseMessaging", 2);
        if (r2.length > 1048576) goto L12;
        return r2;
    L12:
        throw new IOException("Image exceeds max size of 1048576");
    L13:
        th = move-exception;
        if (r1 != null) goto L24;
    L19:
        throw th;
    L24:
        r1.close();     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        th.addSuppressed(th);
        goto L19
    L21:
        throw new IOException("Content-Length exceeds max size of 1048576");
    }

    @Nullable
    public static ImageDownload create(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return null;
    L9:
        return new ImageDownload(new URL(r3));
    L7:
        Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + r3);
        return null;
    }

    private /* synthetic */ void lambda$start$0(TaskCompletionSource r2) {
        r2.setResult(blockingDownload());     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r2.setException(e);
    }

    public Bitmap blockingDownload() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4) == false) goto L5;
        Log.i("FirebaseMessaging", "Starting download of: " + this.url);
    L5:
        byte[] r1 = blockingDownloadBytes();
        Bitmap r2 = BitmapFactory.decodeByteArray(r1, 0, r1.length);
        if (r2 == null) goto L10;
        Log.isLoggable("FirebaseMessaging", 3);
        return r2;
    L10:
        throw new IOException("Failed to decode image: " + this.url);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.future.cancel(true);
    }

    public Task<Bitmap> getTask() {
        return (Task) Preconditions.checkNotNull(this.task);
    }

    public void start(ExecutorService r3) {
        final TaskCompletionSource r0 = new TaskCompletionSource();
        this.future = r3.submit(new u(this, r0));
        this.task = r0.getTask();
    }
}
