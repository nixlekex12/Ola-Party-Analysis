package com.ycloud.gpuimagefilter.filter;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Message;
import com.orangefilter.OrangeFilter;
import com.ycloud.svplayer.MediaExtractor;
import com.ycloud.svplayer.MediaExtractorCompositor;
import com.ycloud.svplayer.TimeRange;
import com.ycloud.toolbox.video.VideoModeUtils;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class l extends m0 {
    private boolean A;
    private boolean B;
    private com.ycloud.gpuimagefilter.utils.x i;
    private List<com.ycloud.gpuimagefilter.param.z> j;
    private LinkedHashMap<String, TimeRange> k;
    private Object l;
    private MediaExtractorCompositor m;
    private Runnable n;
    private LinkedHashMap<String, com.ycloud.gpuimagefilter.utils.s> o;
    private LinkedHashMap<String, Integer> p;
    private int q;
    private int r;
    private int s;
    int t;
    int u;
    public float[] v;
    com.ycloud.toolbox.gles.render.c w;
    private OrangeFilter.OF_FrameData x;
    private boolean y;
    private ArrayList<RectF> z;

    class a implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ l b;

        a(l r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = l.w(this.b);
            monitor-enter(r0);
        L28:
            th = move-exception;
            throw th;
        L5:
            if (l.x(this.b) != null) goto L7;
        L26:
            monitor-exit(r0);     // Catch: Throwable -> L28
            return;
        L7:
            if (l.x(this.b).m() == true) goto L26;
            if (l.y(this.b) > 1) goto L17;
            l r1 = this.b;     // Catch: Throwable -> L28
            l.A(r1, l.x(r1).n(this.a, 0));     // Catch: Throwable -> L28
            long r2 = this.a;     // Catch: Throwable -> L28
        L13:
            if ((l.B(this.b).getSampleTime() - this.a) <= 100000) goto L15;
            r2 = r2 - 500000;     // Catch: Throwable -> L28
            l r3 = this.b;     // Catch: Throwable -> L28
            l.A(r3, l.x(r3).n(r2, 0));     // Catch: Throwable -> L28
            goto L13
        L15:
            l.z(this.b);     // Catch: Throwable -> L28
        L23:
            l.C(this.b, null);     // Catch: Throwable -> L28
            monitor-exit(r0);     // Catch: Throwable -> L28
            return;
        L17:
            if ((this.a - l.x(this.b).j.presentationTimeUs) <= 20000) goto L23;
            if (l.x(this.b).m() == true) goto L20;
            l r4 = this.b;     // Catch: Throwable -> L28
            l.A(r4, l.x(r4).a());     // Catch: Throwable -> L28
            goto L17
        L20:
            monitor-exit(r0);     // Catch: Throwable -> L28
        }
    }

    public l() {
        this.q = -1;
        this.r = -1;
        this.t = -1;
        this.u = -1;
    }

    static /* synthetic */ int A(l r0, int r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ MediaExtractorCompositor B(l r0) {
        return r0.m;
    }

    static /* synthetic */ Runnable C(l r0, Runnable r1) {
        r0.n = r1;
        return r1;
    }

    private float E(long r8, String r10) {
        if (r10 == null) goto L37;
        LinkedHashMap<String, TimeRange> r1 = this.f;
        if (r1 == null) goto L37;
        if (r1.get(r10) == null) goto L37;
        if (this.c < 1) goto L37;
        long r9 = r8 - (this.f.get(r10).mEndDts / 1000);
        if ((this.c - 1) < this.j.size()) goto L14;
        return -1.0f;
    L14:
        com.ycloud.gpuimagefilter.param.z r11 = this.j.get(this.c - 1);
        if (r11 != null) goto L18;
        com.ycloud.toolbox.log.c.e("SwitchSource", "GLTransitionsFilter computeTransitionPercent error transitionInfo  " + r11);
        return -1.0f;
    L18:
        float r12 = r11.b;
        if (r9 < 0) goto L31;
        if (r12 <= 0.0f) goto L31;
        float r2 = r9;
        if (r2 > r12) goto L31;
        this.B = true;
        float r3 = r2 / r12;
        double r13 = r3;
        if (r13 > 0.9d) goto L27;
        return r3;
    L27:
        if (r3 <= 1.0f) goto L29;
        return r3;
    L29:
        return Math.min(1.0f, Math.round((r13 + 0.02d) * 100.0d) / 100.0f);
    L31:
        if (r9 <= r12) goto L37;
        if (this.B == false) goto L37;
        if (this.i == null) goto L37;
        this.B = false;
        Q();
    L37:
        return -1.0f;
    }

    private int F(int r10, int r11, int r12, long r13, float r15) {
        if (r10 != (-1)) goto L5;
        String r14 = "GLTransitionsFilter convertOesTex error oesTextureId " + r10;
    L7:
        com.ycloud.toolbox.log.c.e("GLTransitionsFilter", r14);
        return -1;
    L5:
        if (this.i != null) goto L9;
        r14 = "GLTransitionsFilter convertOesTex error mTransitionVideoDecoder == null";
        goto L7
    L9:
        N();
        com.ycloud.toolbox.gles.utils.d.a("convertOesTex start");
        int r16 = this.c - 1;
        if (r16 >= 0) goto L12;
    L28:
        com.ycloud.gpuimagefilter.utils.x r17 = this.i;
        int r18 = r17.c;
        int r19 = r17.d;
        if (r17.m.h() == r18) goto L31;
    L32:
        this.i.m = new com.ycloud.toolbox.gles.utils.e(r18, r19);
        this.mFrameBuffers[0] = new com.ycloud.toolbox.gles.utils.e(r18, r19);
    L33:
        this.w.q(0.0f, 1.0f, 0.0f, 1.0f);
        int r6 = r18;
        int r7 = r19;
    L34:
        this.i.m.a();
        this.w.m(VideoModeUtils.VideoMode.ScacleToFill);
        com.ycloud.toolbox.gles.render.c r1 = this.w;
        com.ycloud.gpuimagefilter.utils.x r110 = this.i;
        r1.o(r10, r110.l, r110.c, r110.d, r6, r7);
        float[] r111 = com.ycloud.toolbox.gles.utils.b.g;
        float[] r112 = this.i.l;
        System.arraycopy(r111, 0, r112, 0, r112.length);
        this.i.m.l();
        com.ycloud.toolbox.gles.utils.d.a("convertOesTex end");
        return this.i.m.g();
    L31:
        if (this.i.m.f() == r19) goto L33;
    L12:
        if (this.z.get(r16) == null) goto L28;
        if (this.z.get(r16).right <= 0.0f) goto L28;
        if (this.z.get(r16).top <= 0.0f) goto L28;
        float r113 = this.z.get(r16).bottom;
        float r2 = this.z.get(r16).top;
        float r3 = this.z.get(r16).left;
        float r4 = this.z.get(r16).right;
        float r5 = 1.0f - r2;
        float r114 = 1.0f - r113;
        com.ycloud.gpuimagefilter.utils.x r8 = this.i;
        int r9 = (int) (r8.c * (r4 - r3));
        if (Math.abs((r12 / r11) - (((int) (r8.d * (r114 - r5))) / r9)) <= 0.01d) goto L22;
        int r115 = r16 + 1;
        if ((r115 + 1) >= (this.z.size() - 1)) goto L22;
        float r116 = this.z.get(r115).bottom;
        float r20 = this.z.get(r115).top;
        r3 = this.z.get(r115).left;
        r4 = this.z.get(r115).right;
        r5 = 1.0f - r20;
        r114 = 1.0f - r116;
    L22:
        this.w.q(r5, r114, r3, r4);
        if (this.i.m.h() == r11) goto L25;
    L26:
        this.i.m = new com.ycloud.toolbox.gles.utils.e(r11, r12);
        this.mFrameBuffers[0] = new com.ycloud.toolbox.gles.utils.e(r11, r12);
    L27:
        r6 = r11;
        r7 = r12;
        goto L34
    L25:
        if (this.i.m.f() == r12) goto L27;
        goto L26
    }

    private void G(String r8, YYMediaSample r9, int r10, float r11) {
        com.ycloud.gpuimagefilter.utils.s r1 = this.o.get(r8);
        if (r8 != null) goto L5;
    L17:
        com.ycloud.toolbox.log.c.e("SwitchSource", "GLTransitionsFilter drawGLTransitions input error ");
        return;
    L5:
        if (r8.isEmpty() == true) goto L17;
        if (r9 == null) goto L17;
        if (r1 == null) goto L17;
        this.mFrameBuffers[0].a();
        com.ycloud.toolbox.gles.utils.d.a("drawTransitions start percent " + r11 + " sample.mTextureId " + r9.mTextureId + " tex " + r10);
        GLES20.glBindFramebuffer(36160, this.mFrameBuffers[0].e());
        int r12 = r9.mEncodeWidth;
        if (r12 != 0) goto L12;
        r12 = r9.mWidth;
    L12:
        int r5 = r12;
        int r13 = r9.mEncodeHeight;
        if (r13 != 0) goto L15;
        r13 = r9.mHeight;
    L15:
        r1.k(r10, r9.mTextureId, r11, r5, r13);
        r9.mTextureId = this.mFrameBuffers[0].g();
        r9.mFrameBufferId = this.mFrameBuffers[0].e();
        com.ycloud.toolbox.gles.utils.d.a("drawTransitions end");
        this.mFrameBuffers[0].l();
    }

    private boolean L(String r7, LinkedHashMap<String, TimeRange> r8) {
        ArrayList<String> r0 = this.a;
        if (r0 != null) goto L5;
    L33:
        com.ycloud.toolbox.log.c.e("GLTransitionsFilter", "GLTransitionsFilter initDecodeVideoWrapper error:" + r7 + " mCurVideoIndex " + this.c + " mVideoPaths " + this.a + " mTimeRanges " + this.f);
        return false;
    L5:
        if (this.c >= (r0.size() - 1)) goto L33;
        if (this.c < 0) goto L33;
        if (this.f == null) goto L33;
        if (r7 == null) goto L33;
        com.ycloud.gpuimagefilter.utils.x r1 = this.i;
        if (r1 == null) goto L18;
        if (r7.equals(r1.f()) == false) goto L18;
        return false;
    L18:
        if (this.f.get(I(this.a.get(this.c))) != null) goto L20;
        return false;
    L20:
        this.i = new com.ycloud.gpuimagefilter.utils.x();
        M(r8);
        MediaExtractorCompositor r9 = this.m;
        if (r9 != null) goto L23;
    L25:
        boolean r10 = false;
    L26:
        boolean r2 = this.i.h();
        this.i.e(true);
        this.i.j();
        if (r10 == false) goto L31;
        if (r2 == false) goto L31;
        this.i.p.set(true);
        N();
        return true;
    L31:
        com.ycloud.toolbox.log.c.e("GLTransitionsFilter", "GLTransitionsFilter initDecodeVideoWrapper error:" + r7 + " extractorInit " + r10 + " videoDecoderInit " + r2);
        this.i.p.set(false);
        return false;
    L23:
        if (this.i.p(r9) == false) goto L25;
        r10 = true;
        goto L26
    }

    private void M(LinkedHashMap<String, TimeRange> r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.isEmpty() == true) goto L37;
        List<com.ycloud.gpuimagefilter.param.z> r0 = this.j;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.isEmpty() == true) goto L39;
        int r1 = 0;
        if (this.m != null) goto L14;
        MediaExtractorCompositor r2 = new MediaExtractorCompositor(0);
        this.m = r2;
        r2.updateClipRects(this.z);
    L14:
        if (r9.size() < 1) goto L28;
        com.ycloud.common.d.d().e();
        this.y = com.ycloud.api.config.h.K;
        com.ycloud.common.d.d().e();
        com.ycloud.api.config.h.K = true;
    L28:
        this.k = new LinkedHashMap();     // Catch: IOException -> L24
        Iterator<Map.Entry<String, TimeRange>> r10 = r9.entrySet().iterator();     // Catch: IOException -> L24
    L18:
        if (r10.hasNext() == false) goto L26;
        Map.Entry<String, TimeRange> r3 = r10.next();     // Catch: IOException -> L24
        if (r1 == (this.j.size() - 1)) goto L18;
        TimeRange r4 = new TimeRange();     // Catch: IOException -> L24
        r4.mStartDts = r3.getValue().mEndDts;     // Catch: IOException -> L24
        r4.mEndDts = r3.getValue().mEndDts + ((long) (this.j.get(r1).b * 1000));     // Catch: IOException -> L24
        this.k.put(r3.getKey(), r4);     // Catch: IOException -> L24
        O(this.a.get(r1), this.m);     // Catch: IOException -> L24
        this.m.setTimeRange(this.a.get(r1), r4);     // Catch: IOException -> L24
        r1 = r1 + 1;
    L26:
        this.m.makeCurrent(this.b);
        return;
    L24:
        e = move-exception;
        e.printStackTrace();
        goto L26
    L39:
        return;
    }

    private void N() {
        if (this.t != (-1)) goto L6;
        this.t = this.i.c;
    L6:
        if (this.u != (-1)) goto L9;
        this.u = this.i.d;
    L9:
        if (this.v != null) goto L12;
        this.v = this.i.l;
        return;
    }

    private MediaExtractor O(String r3, MediaExtractorCompositor r4) throws IOException {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.contain(r3) == true) goto L10;
        MediaExtractor r0 = new MediaExtractor(3);
        r0.setDataSource(r3);
        r4.addCompositorExtractor(r3, r0);
        return r0;
    L10:
        return null;
    }

    private void Q() {
        if (this.i != null) goto L6;
        return;
    L6:
        if (this.c > (this.k.size() - 1)) goto L9;
        I(this.a.get(this.c));
        this.s = 0;
        return;
    }

    private void R(int r4, int r5) {
        this.s = 0;
        if (r5 >= r4) goto L6;
        String r6 = I(this.a.get(r5));
        long r1 = this.f.get(r6).mEndDts + J(r5);
        this.i.o(false);
        U(r1);
        return;
    }

    private int S(String r5, String r6) {
        if (r6 != null) goto L5;
        return -1;
    L5:
        if (this.p == null) goto L20;
        int r1 = r6.lastIndexOf("/");
        if (r1 >= 0) goto L11;
        String r7 = "DecodedVideoFilter_backup param is invalid:" + r6 + ",just return!!!";
    L9:
        com.ycloud.toolbox.log.c.e("GLTransitionsFilter", r7);
        return -1;
    L11:
        String r2 = r6.substring(0, r1);
        if (this.p.containsKey(r5) == true) goto L17;
        int r8 = OrangeFilter.createEffectFromFile(this.mOFContext, r6, r2);
        if (r8 > 0) goto L16;
        r7 = "createEffectFromFile failed.just return";
        goto L9
    L16:
        this.p.put(r5, Integer.valueOf(r8));
        return r8;
    L17:
        OrangeFilter.updateEffectFromFile(this.mOFContext, this.p.get(r5).intValue(), r6, r2);
        return -1;
    L20:
        return -1;
    }

    private String T(long r9) {
        LinkedHashMap<String, TimeRange> r0 = this.f;
        if (r0 != null) goto L5;
    L22:
        return null;
    L5:
        if (r0.isEmpty() == true) goto L22;
        if (this.c != 0) goto L9;
    L11:
        Iterator<Map.Entry<String, TimeRange>> r1 = this.f.entrySet().iterator();
        int r2 = 0;
    L13:
        if (r1.hasNext() == false) goto L22;
        Map.Entry<String, TimeRange> r3 = r1.next();
        if (r9 < (r3.getValue().mEndDts / 1000)) goto L16;
        r2 = r2 + 1;
        goto L13
    L16:
        int r10 = this.c;
        if (r2 == r10) goto L19;
        R(r10, r2);
    L19:
        this.c = r2;
        return r3.getKey();
    L9:
        if (r9 != 0) goto L11;
        goto L11
    }

    private void U(long r3) {
        if (this.A == false) goto L5;
        return;
    L5:
        if (this.n != null) goto L10;
        this.n = new a(this, r3);
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(this.n, "\u200bcom.ycloud.gpuimagefilter.filter.GLTransitionsFilter", "com.ycloud.gpuimagefilter.filter.GLTransitionsFilter#seekAsync"), "\u200bcom.ycloud.gpuimagefilter.filter.GLTransitionsFilter").start();
        return;
    }

    static /* synthetic */ Object w(l r0) {
        return r0.l;
    }

    static /* synthetic */ com.ycloud.gpuimagefilter.utils.x x(l r0) {
        return r0.i;
    }

    static /* synthetic */ int y(l r0) {
        return r0.s;
    }

    static /* synthetic */ int z(l r1) {
        int r0 = r1.s + 1;
        r1.s = r0;
        return r0;
    }

    protected boolean D(List<com.ycloud.gpuimagefilter.param.z> r4) {
        if (r4 != null) goto L5;
    L19:
        com.ycloud.toolbox.log.c.e("GLTransitionsFilter", "GLTransitionsFilter checkTransitions transitionInfos null");
        return false;
    L5:
        if (r4.isEmpty() == true) goto L19;
        Iterator<com.ycloud.gpuimagefilter.param.z> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L18;
        com.ycloud.gpuimagefilter.param.z r1 = r5.next();
        String r2 = r1.a;
        if (r2 == null) goto L9;
        if (r2.isEmpty() == true) goto L9;
        if (r1.b <= 0) goto L9;
        return true;
    L18:
        return false;
    }

    protected void H(String r4, YYMediaSample r5, int r6, int r7) {
        if (r4 != null) goto L4;
    L20:
        com.ycloud.toolbox.log.c.e("SwitchSource", "GLTransitionsFilter drawOFTransitions input error ");
        return;
    L4:
        if (r4.isEmpty() == true) goto L20;
        if (r5 == null) goto L20;
        if (this.p.containsKey(r4) == false) goto L20;
        int[] r0 = {r6};
        int r8 = this.p.get(r4).intValue();
        OrangeFilter.seekEffectAnimation(this.mOFContext, r8, r7);
        if (this.x != null) goto L12;
        this.x = new OrangeFilter.OF_FrameData();
    L12:
        OrangeFilter.OF_FrameData r9 = this.x;
        r9.audioFrameData = r5.mAudioFrameData;
        r9.faceFrameDataArr = r5.mFaceFrameDataArr;
        r9.segmentFrameData = r5.mSegmentFrameData;
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, r9);
        int r10 = r5.mEncodeWidth;
        if (r10 != 0) goto L15;
        r10 = r5.mWidth;
    L15:
        int r11 = r5.mEncodeHeight;
        if (r11 != 0) goto L18;
        r11 = r5.mHeight;
    L18:
        OrangeFilter.applyFrame(this.mOFContext, r8, com.ycloud.gpuimagefilter.utils.b.l(r0, r5), com.ycloud.gpuimagefilter.utils.b.m(r10, r11, this.mTexture.f()));
        super.drawToFrameBuffer(r5);
    }

    public String I(String r2) {
        return r2.substring(r2.lastIndexOf("/"));
    }

    long J(int r6) {
        long r0 = 0;
        int r2 = 0;
    L3:
        if (r2 >= r6) goto L5;
        r0 = r0 + ((long) (this.j.get(r2).b * 1000));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    protected ArrayList<Integer> K() {
        List<com.ycloud.gpuimagefilter.param.z> r0 = this.j;
        if (r0 != null) goto L5;
    L12:
        com.ycloud.toolbox.log.c.e("GLTransitionsFilter", "GLTransitionsFilter getTransitionDurations mTransitionInfos null");
        return null;
    L5:
        if (r0.isEmpty() == true) goto L12;
        ArrayList<Integer> r1 = new ArrayList();
        Iterator<com.ycloud.gpuimagefilter.param.z> r2 = this.j.iterator();
    L9:
        if (r2.hasNext() == false) goto L11;
        r1.add(Integer.valueOf(r2.next().b * 1000));
        goto L9
    L11:
        return r1;
    }

    protected boolean P(int r3) {
        List<com.ycloud.gpuimagefilter.param.z> r0 = this.j;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.get(r3) == null) goto L13;
        String r4 = this.j.get(r3).a;
        if (this.o.get(r4) == null) goto L12;
        return true;
    L12:
        return false;
    L13:
        return false;
    }

    @Override // com.ycloud.gpuimagefilter.filter.m0, com.ycloud.gpuimagefilter.filter.c
    @TargetApi(16)
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        Object r0 = this.l;
        monitor-enter(r0);
        com.ycloud.gpuimagefilter.utils.x r1 = this.i;     // Catch: Throwable -> L38
        if (r1 == null) goto L7;
        r1.c();     // Catch: Throwable -> L38
        this.i = null;     // Catch: Throwable -> L38
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L38
        List<com.ycloud.gpuimagefilter.param.z> r2 = this.j;
        if (r2 == null) goto L11;
        r2.clear();
    L11:
        this.j = null;
        com.ycloud.toolbox.gles.render.c r3 = this.w;
        if (r3 == null) goto L14;
        r3.a();
        this.w = null;
    L14:
        LinkedHashMap<String, com.ycloud.gpuimagefilter.utils.s> r4 = this.o;
        if (r4 == null) goto L21;
        Iterator<com.ycloud.gpuimagefilter.utils.s> r5 = r4.values().iterator();
    L18:
        if (r5.hasNext() == false) goto L20;
        r5.next().c();
        goto L18
    L20:
        this.o.clear();
    L21:
        this.o = null;
        Iterator<Integer> r6 = this.p.values().iterator();
    L23:
        if (r6.hasNext() == false) goto L25;
        int r7 = r6.next().intValue();
        OrangeFilter.destroyEffect(this.mOFContext, r7);
        goto L23
    L25:
        LinkedHashMap<String, Integer> r8 = this.p;
        if (r8 == null) goto L28;
        r8.clear();
    L28:
        this.p = null;
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("GLTransitionsFilter", "GLTransitionsFilter destroy");
        if (this.n == null) goto L31;
        this.n = null;
    L31:
        com.ycloud.common.d.d().e();
        com.ycloud.api.config.h.K = this.y;
        LinkedHashMap<String, TimeRange> r9 = this.k;
        if (r9 == null) goto L35;
        r9.clear();
        this.k = null;
    L35:
        if (this.m == null) goto L45;
        this.m = null;
        return;
    L45:
        return;
    L38:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.gpuimagefilter.filter.m0, com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("GLTransitionsFilter init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.render.c r7 = new com.ycloud.toolbox.gles.render.c();
        this.w = r7;
        r7.d(36197);
        com.ycloud.toolbox.gles.utils.d.a("GLTransitionsFilter init end");
        this.o = new LinkedHashMap();
        this.p = new LinkedHashMap();
        this.l = new Object();
    }

    @Override // com.ycloud.gpuimagefilter.filter.m0, com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r19, Object r20) {
        List<com.ycloud.gpuimagefilter.param.z> r0 = this.j;
        if (r0 == null) goto L100;
        if (r0.isEmpty() == true) goto L100;
        p();
        if (r19.mEncodeWidth != 0) goto L10;
    L12:
        boolean r1 = false;
    L13:
        this.A = r1;
        T(r19.mTimestampMs);
        long r2 = r19.mTimestampMs * 1000;
        int r3 = this.c;
        if (r3 >= 0) goto L16;
    L25:
        String r4 = null;
        int r5 = this.c;
        int r11 = r5 - 1;
        if (r5 < 1) goto L28;
        r4 = I(this.a.get(r11));
    L28:
        String r12 = r4;
        float r13 = E(r19.mTimestampMs, r12);
        if (r13 >= 0.0f) goto L31;
    L76:
        com.ycloud.gpuimagefilter.utils.x r6 = this.i;
        if (r6 != null) goto L79;
    L97:
        deliverToDownStream(r19);
        return true;
    L79:
        if (r6.j == null) goto L97;
        if (this.f == null) goto L97;
        int r7 = this.c;
        if (r7 < 0) goto L97;
        if (this.m == null) goto L97;
        if (r2 == 0) goto L97;
        if (r7 > (this.k.size() - 1)) goto L97;
        ArrayList<String> r8 = this.a;
        if (r8 == null) goto L97;
        long r9 = this.i.j.presentationTimeUs;
        long r10 = this.f.get(I(r8.get(this.c))).mEndDts + J(this.c);
        long r14 = r10 - r9;
        if (r14 <= 20000) goto L95;
    L96:
        U(r10);
        this.i.q();
        goto L97
    L95:
        if (Math.abs(r14) <= 200000) goto L97;
    L31:
        if (r13 > 1.0d) goto L76;
        if (this.i == null) goto L97;
        long r15 = r2 - this.f.get(r12).mStartDts;
        MediaCodec.BufferInfo r16 = this.i.j;
        if (r16 == null) goto L53;
        long r17 = r16.presentationTimeUs;
        long r18 = r2 + J(r11);
        if (this.q != (-1)) goto L39;
    L45:
        int r21 = -1;
    L47:
        if (r18 <= r17) goto L52;
        r21 = this.i.b();
        if (r21 == (-1)) goto L52;
        this.i.q();
        r17 = this.i.j.presentationTimeUs;
    L52:
        long r22 = r18;
        int r23 = r21;
    L54:
        this.q = -1;
        if (r19.mShouldUpsideDown == false) goto L57;
        this.w.j(true);
    L57:
        int r24 = r19.mEncodeWidth;
        if (r24 != 0) goto L60;
        r24 = r19.mWidth;
    L60:
        int r25 = r24;
        int r26 = r19.mEncodeHeight;
        if (r26 != 0) goto L63;
        r26 = r19.mHeight;
    L63:
        long r110 = r22;
        int r27 = F(r23, r25, r26, r19.mTimestampMs, r13);
        if (r27 != (-1)) goto L66;
        r27 = this.r;
    L66:
        com.ycloud.gpuimagefilter.param.z r28 = this.j.get(r11);
        if (r27 == (-1)) goto L74;
        if (r28 == null) goto L74;
        if (P(r11) == false) goto L72;
        G(r28.a, r19, r27, r13);
    L73:
        this.r = r27;
        goto L97
    L72:
        H(r28.a, r19, r27, ((int) (r15 - this.k.get(r12).mStartDts)) / 1000);
    L74:
        com.ycloud.toolbox.log.c.e("SwitchSource", "GLTransitionsFilter drawTransitions invalid texture ! timeStamp " + String.valueOf(r110));
        return false;
    L39:
        if (Math.abs(r17 - r18) >= 200000) goto L45;
        r21 = this.q;
        if (r21 != (-1)) goto L43;
        r21 = this.i.b();
    L43:
        if (r21 == (-1)) goto L52;
        this.i.q();
        goto L52
    L53:
        r22 = r2;
        r23 = -1;
        goto L54
    L16:
        if (r3 > (this.j.size() - 1)) goto L25;
        if (this.j.get(this.c) == null) goto L25;
        if (this.j.get(this.c).a.isEmpty() == true) goto L24;
        if (this.j.get(this.c).b != 0) goto L25;
    L24:
        return super.processMediaSample(r19, r20);
    L10:
        if (r19.mEncodeHeight == 0) goto L12;
        r1 = true;
    L100:
        return super.processMediaSample(r19, r20);
    }

    @Override // com.ycloud.gpuimagefilter.filter.m0
    protected void q(Bundle r3) {
        super.q(r3);
        r3.putIntegerArrayList("TRANSITION_DURATIONS", K());
    }

    @Override // com.ycloud.gpuimagefilter.filter.m0
    protected boolean s(Message r1) {
        super.s(r1);
        return false;
    }

    @Override // com.ycloud.gpuimagefilter.filter.m0
    protected void t(LinkedHashMap<String, TimeRange> r3) {
        super.t(r3);
        if (this.c != (-1)) goto L5;
        this.c = 0;
        this.b = this.a.get(0);
    L5:
        L(this.a.get(this.c), r3);
    }

    @Override // com.ycloud.gpuimagefilter.filter.m0
    protected synchronized void u(com.ycloud.gpuimagefilter.param.s r7) {
        monitor-enter(this);
        super.u(r7);     // Catch: Throwable -> L39
        com.ycloud.gpuimagefilter.param.j r8 = (com.ycloud.gpuimagefilter.param.j) r7;     // Catch: Throwable -> L39
        if (r8 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        String r0 = r8.k;     // Catch: Throwable -> L39
        int r1 = 0;
        if (r0 != null) goto L10;
    L15:
        List<com.ycloud.gpuimagefilter.param.z> r2 = r8.i;     // Catch: Throwable -> L39
        if (r2 != null) goto L18;
    L20:
        ArrayList<RectF> r3 = r8.b;     // Catch: Throwable -> L39
        if (r3 == null) goto L26;
        this.z = r3;     // Catch: Throwable -> L39
        MediaExtractorCompositor r4 = this.m;     // Catch: Throwable -> L39
        if (r4 == null) goto L26;
        r4.updateClipRects(r3);     // Catch: Throwable -> L39
        this.m.updateClipSize(r8.h);     // Catch: Throwable -> L39
    L26:
        if (this.o != null) goto L28;
    L36:
        com.ycloud.toolbox.log.c.e("GLTransitionsFilter", "GLTransitionsFilter parseParam mTransitionInfos null");     // Catch: Throwable -> L39
    L37:
        monitor-exit(this);
        return;
    L28:
        if (r8.j.isEmpty() == true) goto L36;
        com.google.gson.h r9 = new com.google.gson.n().a(r8.j).e().q("gl_functions");     // Catch: Throwable -> L39
    L31:
        if (r1 >= r9.size()) goto L37;
        com.ycloud.gpuimagefilter.utils.s r5 = new com.ycloud.gpuimagefilter.utils.s();     // Catch: Throwable -> L39
        if (r9.m(r1).i() == true) goto L35;
        r5.j(r9.m(r1).g());     // Catch: Throwable -> L39
        this.o.put(r5.d(), r5);     // Catch: Throwable -> L39
    L35:
        r1 = r1 + 1;     // Catch: Throwable -> L39
        goto L31
    L18:
        if (D(r2) == false) goto L20;
        this.j = r8.i;     // Catch: Throwable -> L39
        goto L20
    L10:
        if (r0.isEmpty() == true) goto L15;
        com.google.gson.h r6 = new com.google.gson.n().a(r8.k).e().q("of_functions");     // Catch: Throwable -> L39
        int r10 = 0;
    L13:
        if (r10 >= r6.size()) goto L15;
        com.google.gson.m r11 = new com.google.gson.n().a(r6.m(r10).g()).e();     // Catch: Throwable -> L39
        S(r11.p("name").g(), r11.p("path").g());     // Catch: Throwable -> L39
        r10 = r10 + 1;     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;
    }
}
