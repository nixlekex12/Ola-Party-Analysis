package com.ycloud.mediacodec;

import android.util.Log;
import com.ycloud.api.process.b;
import com.ycloud.mediacodec.engine.snapshot.FramesExtractorEngine;
import com.ycloud.toolbox.thread.a;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class VideoSnapshot {
    private static final String TAG = "VideoSnapshot";
    FramesExtractorEngine mEngine;
    b mMediaListener;
    String mOutputPath;
    String mSourcePath;

    public interface Listener {
        void onTranscodeCanceled();

        void onTranscodeCompleted();

        void onTranscodeFailed(Exception r1);

        void onTranscodeProgress(float r1);
    }

    static {
    }

    public VideoSnapshot(String r1, float r2) {
        this.mEngine = new FramesExtractorEngine();
    }

    static /* synthetic */ void access$000(VideoSnapshot r0) throws IOException {
        r0.transcodeVideo();
    }

    private void transcodeVideo() throws IOException {
        FileInputStream r2 = new FileInputStream(this.mSourcePath);     // Catch: IOException -> L17
        FileDescriptor r1 = r2.getFD();     // Catch: IOException -> L15
        this.mEngine.setProgressCallback(new AnonymousClass1(this));
        this.mEngine.setDataSource(r1);
        this.mEngine.transcodeVideo(this.mOutputPath);     // Catch: Exception -> L8
        this.mMediaListener.a();     // Catch: Exception -> L8
    L25:
        r2.close();     // Catch: IOException -> L12
        return;
    L12:
        e = move-exception;
        Log.e(TAG, "Can't close input stream: ", e);
        return;
    L8:
        e = move-exception;
        this.mMediaListener.onError(1, e.getMessage());
    L15:
        IOException e = e;
    L19:
        if (r2 != null) goto L33;
    L24:
        throw e;
    L33:
        r2.close();     // Catch: IOException -> L22
    L22:
        e = move-exception;
        Log.e(TAG, "Can't close input stream: ", e);
    L17:
        e = move-exception;
        r2 = null;
        e = e;
        goto L19
    }

    public void cancel() {
    }

    public void release() {
    }

    public void setMediaListener(b r1) {
        this.mMediaListener = r1;
    }

    public void setPath(String r1, String r2) {
        this.mSourcePath = r1;
        this.mOutputPath = r2;
    }

    public void transcode() {
        a.a(TAG).execute(new AnonymousClass2(this));
    }
}
