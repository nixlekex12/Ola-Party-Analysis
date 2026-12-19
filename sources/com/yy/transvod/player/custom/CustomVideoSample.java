package com.yy.transvod.player.custom;

import android.graphics.SurfaceTexture;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class CustomVideoSample {
    public int height;
    public SurfaceTexture surfaceTexture;
    public int surfaceTextureId;
    public ByteBuffer[] videoBuffer;
    public int videoBufferPlaneHeight;
    public int videoBufferPlaneWidth;
    public int videoBufferType;
    public float videoDisplayAspectRatio;
    public int videoRotateMode;
    public int width;

    public CustomVideoSample() {
    }

    public String toString() {
        return "{width=" + this.width + ", height=" + this.height + ", videoRotateMode=" + this.videoRotateMode + ", videoDisplayAspectRatio=" + this.videoDisplayAspectRatio + ", videoBufferType=" + this.videoBufferType + ", videoBuffer=" + Arrays.toString(this.videoBuffer) + ", videoBufferPlaneWidth=" + this.videoBufferPlaneWidth + ", videoBufferPlaneHeight=" + this.videoBufferPlaneHeight + ", surfaceTexture=" + this.surfaceTexture + ", surfaceTextureId=" + this.surfaceTextureId + '}';
    }
}
