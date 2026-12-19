package org.twebrtc;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
public interface EglBase {
    public static final int[] CONFIG_PIXEL_BUFFER = null;
    public static final int[] CONFIG_PIXEL_RGBA_BUFFER = null;
    public static final int[] CONFIG_PLAIN = null;
    public static final int[] CONFIG_RECORDABLE = null;
    public static final int[] CONFIG_RGBA = null;
    public static final Object lock = null;

    public static class ConfigBuilder {
        public boolean hasAlphaChannel;
        public boolean isRecordable;
        public int openGlesVersion;
        public boolean supportsPixelBuffer;

        public ConfigBuilder() {
            this.openGlesVersion = 2;
        }

        public int[] createConfigAttributes() {
            ArrayList r0 = new ArrayList();
            r0.add(12324);
            r0.add(8);
            r0.add(12323);
            r0.add(8);
            r0.add(12322);
            r0.add(8);
            if (this.hasAlphaChannel == false) goto L5;
            r0.add(12321);
            r0.add(8);
        L5:
            int r1 = this.openGlesVersion;
            if (r1 == 2) goto L8;
            if (r1 == 3) goto L8;
        L14:
            if (this.supportsPixelBuffer == false) goto L17;
            r0.add(12339);
            r0.add(1);
        L17:
            if (this.isRecordable == false) goto L19;
            r0.add(12610);
            r0.add(1);
        L19:
            r0.add(12344);
            int[] r2 = new int[r0.size()];
            int r3 = 0;
        L21:
            if (r3 >= r0.size()) goto L23;
            r2[r3] = ((Integer) r0.get(r3)).intValue();
            r3 = r3 + 1;
            goto L21
        L23:
            return r2;
        L8:
            r0.add(12352);
            if (this.openGlesVersion != 3) goto L11;
            int r4 = 64;
        L12:
            r0.add(Integer.valueOf(r4));
            goto L14
        L11:
            r4 = 4;
            goto L12
        }

        public ConfigBuilder setHasAlphaChannel(boolean r1) {
            this.hasAlphaChannel = r1;
            return this;
        }

        public ConfigBuilder setIsRecordable(boolean r1) {
            this.isRecordable = r1;
            return this;
        }

        public ConfigBuilder setOpenGlesVersion(int r4) {
            if (r4 < 1) goto L9;
            if (r4 > 3) goto L9;
            this.openGlesVersion = r4;
            return this;
        L9:
            throw new IllegalArgumentException("OpenGL ES version " + r4 + " not supported");
        }

        public ConfigBuilder setSupportsPixelBuffer(boolean r1) {
            this.supportsPixelBuffer = r1;
            return this;
        }
    }

    public interface Context {
        long getNativeEglContext();
    }

    static {
        lock = new Object();
        CONFIG_PLAIN = g.a().createConfigAttributes();
        CONFIG_RGBA = g.a().setHasAlphaChannel(true).createConfigAttributes();
        CONFIG_PIXEL_BUFFER = g.a().setSupportsPixelBuffer(true).createConfigAttributes();
        CONFIG_PIXEL_RGBA_BUFFER = g.a().setHasAlphaChannel(true).setSupportsPixelBuffer(true).createConfigAttributes();
        CONFIG_RECORDABLE = g.a().setIsRecordable(true).createConfigAttributes();
    }

    void createDummyPbufferSurface();

    void createPbufferSurface(int r1, int r2);

    void createSurface(SurfaceTexture r1);

    void createSurface(Surface r1);

    void detachCurrent();

    Context getEglBaseContext();

    boolean hasSurface();

    void makeCurrent();

    void release();

    void releaseSurface();

    int surfaceHeight();

    int surfaceWidth();

    void swapBuffers();

    void swapBuffers(long r1);
}
