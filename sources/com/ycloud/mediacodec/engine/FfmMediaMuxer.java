package com.ycloud.mediacodec.engine;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.huawei.hms.framework.common.ContainerUtils;
import com.ycloud.api.common.f;
import com.ycloud.api.common.g;
import com.ycloud.mediacodec.IMediaMuxer;
import com.ycloud.toolbox.log.c;
import com.yy.hiyo.aab.aop.a;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class FfmMediaMuxer implements IMediaMuxer {
    private static String TAG = "FfmMediaMuxer";
    private long mMuxHandle;
    private String mPath;
    private String mfilename;
    private f mp4MuxOptions;

    static {
        g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L5
        a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
    L14:
        nativeClassInit();
        return;
    L5:
        e = move-exception;
        if (e.getMessage() != null) goto L9;
    L13:
        c.e(TAG, "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        goto L14
    L9:
        if (e.getMessage().isEmpty() == true) goto L13;
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L13;
        g.e(true);
        goto L13
    }

    public FfmMediaMuxer(String r1) throws IOException {
        this.mfilename = r1;
        nativeInitMuxer(r1.getBytes());
    }

    private native int nativeAddStream(byte[] r1);

    private static native void nativeClassInit();

    private native void nativeInitMuxer(byte[] r1);

    private native boolean nativeIsFailed();

    private native void nativeRelease();

    private native void nativeSetFragDuration(int r1);

    private native void nativeSetFragInterleave(int r1);

    private native void nativeSetFragmentMP4Mode(boolean r1);

    private native void nativeSetMeta(String r1);

    private native void nativeStart();

    private native void nativeStop();

    private native void nativeWriteSampleData(int r1, ByteBuffer r2, int r3, int r4, int r5, long r6, long r8);

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public int addTrack(MediaFormat r3) {
        String r4 = marshallMediaFormat(r3);
        c.j(this, "[ffmux] add track, marshall media fomart - " + r4);
        nativeSetMeta((com.ycloud.a.c().b() + "[MediaExportSession]") + "[sdkend]");
        return nativeAddStream(r4.getBytes());
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public boolean isFailed() {
        return nativeIsFailed();
    }

    public String marshallMediaFormat(MediaFormat r8) {
        StringBuilder r0 = new StringBuilder();
        if (r8.containsKey("mime") == false) goto L19;
        if (r8.getString("mime").startsWith("video") == false) goto L19;
        r0.append("media-type");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append("video");
        r0.append(":");
        r0.append("width");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r8.getInteger("width"));
        r0.append(":");
        r0.append("height");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r8.getInteger("height"));
        r0.append(":");
        if (r8.containsKey("frame-rate") == false) goto L10;
        r0.append("frame-rate");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r8.getInteger("frame-rate"));
        r0.append(":");
    L10:
        if (r8.containsKey("bitrate") == false) goto L13;
        r0.append("bitrate");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r8.getInteger("bitrate"));
        r0.append(":");
    L13:
        if (r8.containsKey("csd-0") == false) goto L16;
        ByteBuffer r2 = r8.getByteBuffer("csd-0");
        byte[] r3 = new byte[r2.remaining()];
        int r6 = r2.position();
        r2.get(r3);
        r2.position(r6);
        r0.append("csd-0");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(com.ycloud.toolbox.string.a.a(r3));
        r0.append(":");
    L16:
        if (r8.containsKey("csd-1") == false) goto L25;
        ByteBuffer r9 = r8.getByteBuffer("csd-1");
        byte[] r4 = new byte[r9.remaining()];
        int r5 = r9.position();
        r9.get(r4);
        r9.position(r5);
        r0.append("csd-1");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(com.ycloud.toolbox.string.a.a(r4));
    L23:
        r0.append(":");
    L25:
        return r0.toString();
    L19:
        if (r8.containsKey("mime") == false) goto L25;
        if (r8.getString("mime").startsWith("audio") == false) goto L25;
        r0.append("media-type");
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append("audio");
        goto L23
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public void release() {
        nativeRelease();
    }

    public void setLocation(float r1, float r2) {
    }

    public void setMP4MuxOptions(f r1) {
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public void setOrientationHint(int r1) {
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public void start() {
        nativeStart();
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public void stop() {
        c.j(this, "[ffmux] FFMediaMuxer stop!!");
        nativeStop();
    }

    @Override // com.ycloud.mediacodec.IMediaMuxer
    public void writeSampleData(int r14, ByteBuffer r15, MediaCodec.BufferInfo r16, long r17) {
        if ((r16.flags & 1) == 0) goto L5;
        int r8 = 1;
    L6:
        nativeWriteSampleData(r14, r15, r16.offset, r16.size, r8, r16.presentationTimeUs / 1000, r17);
        return;
    L5:
        r8 = 0;
        goto L6
    }
}
