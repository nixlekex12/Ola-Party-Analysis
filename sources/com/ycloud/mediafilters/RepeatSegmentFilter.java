package com.ycloud.mediafilters;

import android.content.Context;
import android.opengl.GLES20;
import com.ycloud.gpuimagefilter.filter.c;
import com.ycloud.gpuimagefilter.param.r;
import com.ycloud.toolbox.gles.render.g;
import com.ycloud.toolbox.gles.utils.b;
import com.ycloud.toolbox.gles.utils.d;
import com.ycloud.toolbox.gles.utils.e;
import com.ycloud.toolbox.gles.utils.h;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class RepeatSegmentFilter extends c {
    private com.ycloud.gpuimagefilter.utils.c decodeVideoWrapper;
    private long mEndPtsMs;
    private e mFrameBuffer;
    private HashMap<Long, Integer> mFrameIndexMap;
    private g mGLTextureRenderer;
    private long mPrevPtsMs;
    private ArrayList<ByteBuffer> mSegmentFrames;
    private long mStartPtsMs;
    private String mVideoPath;

    public RepeatSegmentFilter() {
        this.mPrevPtsMs = -1;
    }

    private void decodeUntilTimeStamp(long r10) {
        long r0 = this.decodeVideoWrapper.l() / 1000;
        if (r0 <= r10) goto L7;
        this.decodeVideoWrapper.r(r10);
        r0 = this.decodeVideoWrapper.l() / 1000;
    L7:
        if (this.decodeVideoWrapper.l() == (-1)) goto L11;
        if (r0 >= r10) goto L16;
        this.decodeVideoWrapper.i();
        r0 = this.decodeVideoWrapper.l() / 1000;
        goto L7
    L16:
        return;
    }

    private void initFrameIndexMap() {
        com.ycloud.gpuimagefilter.utils.c r0 = this.decodeVideoWrapper;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.w.get() == false) goto L16;
        int r1 = 0;
        skipUntilTimeStamp(this.mStartPtsMs);
        this.decodeVideoWrapper.i();
        long r2 = this.decodeVideoWrapper.n.presentationTimeUs;
    L8:
        long r3 = r2 / 1000;
        if (r1 >= 90) goto L17;
        if (r3 <= 0) goto L18;
        this.mFrameIndexMap.put(Long.valueOf(r3), Integer.valueOf(r1));
        this.decodeVideoWrapper.i();
        this.mEndPtsMs = r3;
        r1 = r1 + 1;
        r2 = this.decodeVideoWrapper.n.presentationTimeUs;
        goto L8
    L18:
        return;
    L17:
        return;
    }

    private void initSegmentFrames() {
        com.ycloud.gpuimagefilter.utils.c r0 = this.decodeVideoWrapper;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.w.get() == false) goto L17;
        decodeUntilTimeStamp(this.mStartPtsMs);
        this.mGLTextureRenderer.d(36197);
        int r1 = 0;
        com.ycloud.gpuimagefilter.utils.c r2 = this.decodeVideoWrapper;
        e r3 = new e(r2.g, r2.h);
    L9:
        if (r1 >= 15) goto L18;
        com.ycloud.gpuimagefilter.utils.c r4 = this.decodeVideoWrapper;
        ByteBuffer r5 = ByteBuffer.allocateDirect((r4.g * r4.h) * 4);
        int r6 = this.decodeVideoWrapper.i();
        if (r6 == (-1)) goto L19;
        r3.a();
        g r7 = this.mGLTextureRenderer;
        FloatBuffer r8 = b.h;
        FloatBuffer r9 = b.j;
        float[] r11 = b.g;
        r7.h(r6, r8, 2, r9, 2, r11, r11, false);
        GLES20.glFinish();
        com.ycloud.gpuimagefilter.utils.c r10 = this.decodeVideoWrapper;
        GLES20.glReadPixels(0, 0, r10.g, r10.h, 6408, 5121, r5);
        r3.l();
        this.mSegmentFrames.add(r5);
        r1 = r1 + 1;
        goto L9
    L19:
        return;
    L18:
        return;
    }

    private boolean initVideoPlayer(String r7) {
        if (r7 != null) goto L5;
    L16:
        return false;
    L5:
        if (r7.isEmpty() == true) goto L16;
        this.mUseForPlayer = true;
        if (this.decodeVideoWrapper == null) goto L10;
        return true;
    L10:
        com.ycloud.toolbox.log.c.l("RepeatSegmentFilter", "initVideoPlayer videoPath:" + r7);
        com.ycloud.gpuimagefilter.utils.c r2 = new com.ycloud.gpuimagefilter.utils.c(this.mUseForPlayer);
        this.decodeVideoWrapper = r2;
        boolean r3 = r2.n(r7);
        boolean r4 = this.decodeVideoWrapper.m();
        this.decodeVideoWrapper.o();
        if (r3 == false) goto L15;
        if (r4 == false) goto L15;
        com.ycloud.toolbox.log.c.l("RepeatSegmentFilter", "initVideoPlayer success:" + r7);
        this.decodeVideoWrapper.w.set(true);
        return true;
    L15:
        com.ycloud.toolbox.log.c.e("RepeatSegmentFilter", "initVideoPlayer error:" + r7);
        this.decodeVideoWrapper.w.set(false);
        goto L16
    }

    private void skipUntilTimeStamp(long r8) {
        com.ycloud.gpuimagefilter.utils.c r0 = this.decodeVideoWrapper;
        long r1 = r0.n.presentationTimeUs / 1000;
        if (r1 <= r8) goto L7;
        r0.r(r8);
        r1 = this.decodeVideoWrapper.n.presentationTimeUs / 1000;
    L7:
        if (r1 == (-1)) goto L11;
        if (r1 >= r8) goto L16;
        this.decodeVideoWrapper.i();
        r1 = this.decodeVideoWrapper.n.presentationTimeUs / 1000;
        goto L7
    L16:
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        g r7 = new g();
        this.mGLTextureRenderer = r7;
        r7.d(36197);
        this.mSegmentFrames = new ArrayList();
        this.mFrameIndexMap = new HashMap(0);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r13, Object r14) {
        com.ycloud.gpuimagefilter.utils.c r15 = this.decodeVideoWrapper;
        if (r15 != null) goto L5;
    L37:
        deliverToDownStream(r13);
        return false;
    L5:
        if (r15.w.get() == false) goto L37;
        Integer r16 = this.mFrameIndexMap.get(Long.valueOf(r13.mTimestampMs));
        if (r16 != null) goto L24;
        long r1 = this.decodeVideoWrapper.n.presentationTimeUs / 1000;
        long r3 = r13.mTimestampMs;
        if (r3 == 0) goto L21;
        long r5 = this.mPrevPtsMs;
        if (r5 == (-1)) goto L21;
        if (r1 > r3) goto L21;
        long r2 = this.mEndPtsMs;
        if (r5 <= r2) goto L19;
    L22:
        int r17 = this.decodeVideoWrapper.i();
        g r4 = this.mGLTextureRenderer;
        int r6 = 36197;
    L28:
        r4.d(r6);
        int r7 = r17;
        e r18 = this.mFrameBuffer;
        if (r18 != null) goto L31;
    L34:
        this.mFrameBuffer = new e(r13.mWidth, r13.mHeight);
    L35:
        this.mFrameBuffer.a();
        g r8 = this.mGLTextureRenderer;
        FloatBuffer r9 = b.h;
        FloatBuffer r10 = b.j;
        float[] r11 = b.g;
        r8.h(r7, r9, 2, r10, 2, r11, r11, false);
        this.mFrameBuffer.l();
        r13.mTextureId = this.mFrameBuffer.g();
        deliverToDownStream(r13);
        this.mPrevPtsMs = r13.mTimestampMs;
        return true;
    L31:
        if (r13.mWidth != r18.h()) goto L34;
        if (r13.mHeight == this.mFrameBuffer.f()) goto L35;
    L19:
        if (r3 <= r2) goto L22;
        decodeUntilTimeStamp(this.mStartPtsMs + 1);
    L21:
        decodeUntilTimeStamp(r3);
        goto L22
    L24:
        if (((r16.intValue() / 15) % 2) != 1) goto L26;
        int r19 = 14 - (r16.intValue() % 15);
    L27:
        ByteBuffer r12 = this.mSegmentFrames.get(r19);
        com.ycloud.gpuimagefilter.utils.c r20 = this.decodeVideoWrapper;
        r17 = new h(r12, r20.g, r20.h, 6408, 5121).f();
        r4 = this.mGLTextureRenderer;
        r6 = 3553;
        goto L28
    L26:
        r19 = r16.intValue() % 15;
        goto L27
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        r r1 = (r) r0.next().getValue();
        this.mStartPtsMs = r1.a;
        this.mVideoPath = r1.b;
        goto L4
    L7:
        if (initVideoPlayer(this.mVideoPath) == true) goto L10;
        return;
    L10:
        if (this.mFrameBuffer != null) goto L12;
        com.ycloud.gpuimagefilter.utils.c r2 = this.decodeVideoWrapper;
        this.mFrameBuffer = new e(r2.g, r2.h);
    L12:
        initSegmentFrames();
        initFrameIndexMap();
    }
}
