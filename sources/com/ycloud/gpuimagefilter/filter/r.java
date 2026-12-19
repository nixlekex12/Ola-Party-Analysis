package com.ycloud.gpuimagefilter.filter;

import android.annotation.TargetApi;
import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class r extends c {
    private boolean a;
    private OrangeFilter.OF_FrameData b;
    private int c;
    private int d;
    private List<com.ycloud.gpuimagefilter.utils.c> f;
    private int g;
    private OrangeFilter.OF_Texture[] h;
    private OrangeFilter.OF_Texture[] i;
    private a[] j;
    private com.ycloud.toolbox.gles.utils.e[] k;
    private FloatBuffer[] l;
    private float[] m;
    private com.ycloud.toolbox.gles.render.g n;
    private com.ycloud.toolbox.gles.render.g o;

    public static class a {
        public int a;
        public int b;
        public int c;
        public int d;

        public a(int r1, int r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }
    }

    public r() {
        this.f = new ArrayList();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        this.n = null;
        this.o = null;
    }

    private void p(int r9, a r10, int r11, int r12) {
        if (this.l != null) goto L5;
        this.l = new FloatBuffer[this.j.length];
    L5:
        FloatBuffer[] r0 = this.l;
        if (r0[r9] != null) goto L9;
        float[] r1 = this.m;
        int r3 = r10.a;
        float r13 = r11;
        float r4 = r3 / r13;
        r1[0] = r4;
        int r5 = r10.b;
        float r14 = r12;
        float r6 = r5 / r14;
        r1[1] = r6;
        float r7 = (r3 + r10.c) / r13;
        r1[2] = r7;
        r1[3] = r6;
        r1[4] = r4;
        float r15 = (r5 + r10.d) / r14;
        r1[5] = r15;
        r1[6] = r7;
        r1[7] = r15;
        r0[r9] = com.ycloud.toolbox.gles.utils.b.a(r1);
        return;
    }

    private boolean s(com.ycloud.gpuimagefilter.param.m.c r5) {
        com.ycloud.toolbox.log.c.l("MergedVideoFilter", "initVideoPlayer videoPath:" + r5.a);
        com.ycloud.gpuimagefilter.utils.c r0 = new com.ycloud.gpuimagefilter.utils.c(this.mUseForPlayer);
        r0.a = r5.b;
        boolean r2 = r0.n(r5.a);
        boolean r3 = r0.m();
        r0.o();
        if (r2 == false) goto L7;
        if (r3 == false) goto L7;
        com.ycloud.toolbox.log.c.l("MergedVideoFilter", "initVideoPlayer success:" + r5.a);
        r0.w.set(true);
        this.f.add(r0);
        return true;
    L7:
        com.ycloud.toolbox.log.c.e("MergedVideoFilter", "initVideoPlayer error:" + r5.a);
        r0.w.set(false);
        return false;
    }

    private boolean t(List<com.ycloud.gpuimagefilter.param.m.c> r3) {
        if (r3 != null) goto L5;
        return true;
    L5:
        Iterator<com.ycloud.gpuimagefilter.param.m.c> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L12;
        if (s(r4.next()) == true) goto L7;
        return false;
    L12:
        return true;
    }

    private void u(String r14) {
        FileInputStream r3 = new FileInputStream(r14 + "/uiinfo.conf");     // Catch: Exception -> L28
        InputStreamReader r15 = new InputStreamReader(r3, "UTF-8");     // Catch: Exception -> L28
        BufferedReader r4 = new BufferedReader(r15);     // Catch: Exception -> L28
    L4:
        String r5 = r4.readLine();     // Catch: Exception -> L28
        int r6 = 0;
        if (r5 == null) goto L14;
        JSONArray r7 = new JSONObject(r5).getJSONObject("videoConfig").getJSONObject("mergedVideo").getJSONObject("videoConfig").getJSONArray("rect");     // Catch: Exception -> L12
        this.j = new a[r7.length()];     // Catch: Exception -> L12
    L9:
        if (r6 >= r7.length()) goto L4;
        JSONObject r8 = r7.getJSONObject(r6);     // Catch: Exception -> L12
        this.j[r6] = new a(r8.getInt("x"), r8.getInt("y"), r8.getInt("width"), r8.getInt("height"));     // Catch: Exception -> L12
        r6 = r6 + 1;
        goto L9
    L12:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("MergedVideoFilter", "parse filter config exception:" + e.getMessage());     // Catch: Exception -> L28
        goto L4
    L14:
        a[] r0 = this.j;     // Catch: Exception -> L28
        if (r0.length > 0) goto L17;
    L26:
        r3.close();     // Catch: Exception -> L28
        r15.close();     // Catch: Exception -> L28
        r4.close();     // Catch: Exception -> L28
        return;
    L17:
        if (r0[0] == null) goto L26;
        this.g = r0.length;     // Catch: Exception -> L28
        if (this.f.size() <= 0) goto L21;
        this.g += this.f.size();     // Catch: Exception -> L28
    L21:
        this.h = new OrangeFilter.OF_Texture[this.g];     // Catch: Exception -> L28
        int r1 = 0;
    L23:
        if (r1 >= this.g) goto L25;
        this.h[r1] = new OrangeFilter.OF_Texture();     // Catch: Exception -> L28
        r1 = r1 + 1;     // Catch: Exception -> L28
        goto L23
    L25:
        this.i = new OrangeFilter.OF_Texture[]{new OrangeFilter.OF_Texture()};     // Catch: Exception -> L28
        a r2 = this.j[0];     // Catch: Exception -> L28
        w(r2.c, r2.d);     // Catch: Exception -> L28
    L28:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("MergedVideoFilter", "parse filter config exception:" + e.getMessage());
    }

    private void v(com.ycloud.gpuimagefilter.param.m r5) {
        if (r5.a == null) goto L16;
        com.ycloud.toolbox.log.c.l("MergedVideoFilter", "updateParamPath mEffectPath:" + r5.a);
        int r0 = r5.a.lastIndexOf("/");
        if (r0 >= 0) goto L8;
        com.ycloud.toolbox.log.c.e("MergedVideoFilter", "MergedVideoFilter_backup param is invalid:" + r5.a + ",just return!!!");
        return;
    L8:
        String r1 = r5.a.substring(0, r0);
        u(r1);
        int r3 = this.mFilterId;
        if (r3 > 0) goto L14;
        int r6 = OrangeFilter.createEffectFromFile(this.mOFContext, r5.a, r1);
        this.mFilterId = r6;
        if (r6 > 0) goto L15;
        com.ycloud.toolbox.log.c.e("MergedVideoFilter", "createEffectFromFile failed.just return");
        this.a = false;
        return;
    L15:
        r();
        registerOFCallbackMsg();
        this.a = true;
        return;
    L14:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r3, r5.a, r1);
        goto L15
    L16:
        this.a = false;
    }

    private void w(int r8, int r9) {
        if (r8 == this.c) goto L5;
    L6:
        setFrameBufferReuse(false);
        super.clear();
        init(this.mContext, r8, r9, false, this.mOFContext);
        setFrameBufferReuse(true);
        return;
    L5:
        if (r9 != this.d) goto L6;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    @TargetApi(16)
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        q();
        Iterator<com.ycloud.gpuimagefilter.utils.c> r1 = this.f.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next().j();
        goto L4
    L6:
        com.ycloud.toolbox.gles.render.g r2 = this.n;
        if (r2 == null) goto L9;
        r2.a();
        this.n = null;
    L9:
        com.ycloud.toolbox.gles.render.g r3 = this.o;
        if (r3 == null) goto L12;
        r3.a();
        this.o = null;
    L12:
        int r4 = this.mFilterId;
        if (r4 == (-1)) goto L15;
        OrangeFilter.destroyEffect(this.mOFContext, r4);
        this.mFilterId = -1;
    L15:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("MergedVideoFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        this.c = r3;
        this.d = r4;
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("MergedVideoFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
        this.b = new OrangeFilter.OF_FrameData();
        this.n = new com.ycloud.toolbox.gles.render.g();
        com.ycloud.toolbox.gles.render.g r7 = new com.ycloud.toolbox.gles.render.g();
        this.o = r7;
        r7.d(36197);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r27, Object r28) {
        if (this.a == true) goto L5;
    L45:
        deliverToDownStream(r27);
        return true;
    L5:
        if (this.j == null) goto L45;
        if (this.k == null) goto L45;
        processSendMessage(r27.mTimestampMs);
        OrangeFilter.OF_AudioFrameData r2 = r27.mAudioFrameData;
        if (r2 == null) goto L11;
        this.b.audioFrameData = r2;
        r2.microphoneVolume = r27.mRecordAudioVolume;
    L11:
        OrangeFilter.OF_FrameData r3 = this.b;
        if (r3.faceFrameDataArr == null) goto L14;
    L15:
        OrangeFilter.prepareFrameData(this.mOFContext, this.c, this.d, r3);
    L16:
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, (int) r27.mTimestampMs);
        int r4 = r27.mWidth;
        int r5 = r27.mHeight;
        int r6 = 0;
    L17:
        a[] r7 = this.j;
        int r8 = 3553;
        int r9 = 6408;
        if (r6 >= r7.length) goto L20;
        OrangeFilter.OF_Texture r10 = this.h[r6];
        r10.format = 6408;
        a r11 = r7[r6];
        r10.width = r11.c;
        r10.height = r11.d;
        r10.target = 3553;
        this.k[r6].a();
        p(r6, this.j[r6], r4, r5);
        com.ycloud.toolbox.gles.render.g r12 = this.n;
        int r13 = r27.mTextureId;
        FloatBuffer r14 = com.ycloud.toolbox.gles.utils.b.h;
        FloatBuffer r15 = this.l[r6];
        float[] r16 = com.ycloud.toolbox.gles.utils.b.g;
        r12.h(r13, r14, 2, r15, 2, r16, r16, false);
        this.k[r6].l();
        this.h[r6].textureID = this.k[r6].g();
        r6 = r6 + 1;
        goto L17
    L20:
        Iterator<com.ycloud.gpuimagefilter.utils.c> r17 = this.f.iterator();
    L22:
        if (r17.hasNext() == false) goto L44;
        com.ycloud.gpuimagefilter.utils.c r18 = r17.next();
        if (r6 >= this.g) goto L43;
        OrangeFilter.OF_Texture r19 = this.h[r6];
        r19.format = r9;
        r19.width = r18.g;
        r19.height = r18.h;
        r19.target = r8;
        long r110 = r27.mTimestampMs;
        long r111 = r18.a;
        if (r110 >= r111) goto L28;
    L42:
        r19.textureID = -1;
        goto L43
    L28:
        if (r110 > r18.b) goto L42;
        long r112 = r110 - r111;
        long r113 = r18.n.presentationTimeUs / 1000;
        int r20 = -1;
    L32:
        if (r112 < r113) goto L37;
        r20 = r18.i();
        if (r20 == (-1)) goto L37;
        r113 = r18.n.presentationTimeUs / 1000;
    L37:
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, (int) r112);
        if (Math.abs(r112 - r113) <= 1000) goto L40;
        r20 = r18.r(r112);
    L40:
        if (r20 == (-1)) goto L43;
        r18.t.a();
        com.ycloud.toolbox.gles.render.g r21 = this.o;
        FloatBuffer r114 = com.ycloud.toolbox.gles.utils.b.h;
        FloatBuffer r22 = com.ycloud.toolbox.gles.utils.b.k;
        float[] r23 = com.ycloud.toolbox.gles.utils.b.g;
        r21.h(r20, r114, 2, r22, 2, r23, r18.s, false);
        float[] r24 = r18.s;
        System.arraycopy(r23, 0, r24, 0, r24.length);
        r18.t.l();
        this.h[r6].textureID = r18.t.g();
    L43:
        r6 = r6 + 1;
        r8 = 3553;
        r9 = 6408;
        goto L22
    L44:
        OrangeFilter.OF_Texture r25 = this.i[0];
        r25.format = 6408;
        r25.width = this.c;
        r25.height = this.d;
        r25.target = 3553;
        r25.textureID = this.mTexture.f();
        OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, this.h, this.i);
        int r26 = this.c;
        r27.mWidth = r26;
        int r29 = this.d;
        r27.mHeight = r29;
        r27.mEncodeWidth = r26;
        r27.mEncodeHeight = r29;
        super.drawToFrameBuffer(r27);
        goto L45
    L14:
        if (r3.audioFrameData == null) goto L16;
        goto L15
    }

    public void q() {
        if (this.k == null) goto L11;
        int r0 = 0;
    L5:
        com.ycloud.toolbox.gles.utils.e[] r1 = this.k;
        if (r0 >= r1.length) goto L8;
        r1[r0].d();
        r0 = r0 + 1;
        goto L5
    L8:
        this.k = null;
        com.ycloud.toolbox.gles.utils.d.a("destroyConfigFrameBuffer end");
        return;
    }

    public void r() {
        a[] r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length == 0) goto L28;
        int r1 = 0;
        a r2 = r0[0];
        if (r2 != null) goto L10;
        return;
    L10:
        int r3 = r2.c;
        int r4 = r2.d;
        com.ycloud.toolbox.gles.utils.e[] r5 = this.k;
        if (r5 == null) goto L20;
        com.ycloud.toolbox.gles.utils.e r6 = r5[0];
        if (r6 == null) goto L20;
        if (r6.h() == r3) goto L17;
    L19:
        q();
        goto L20
    L17:
        if (this.k[0].f() != r4) goto L19;
        return;
    L20:
        this.k = new com.ycloud.toolbox.gles.utils.e[this.j.length];
    L22:
        if (r1 >= this.j.length) goto L24;
        this.k[r1] = new com.ycloud.toolbox.gles.utils.e(r3, r4);
        r1 = r1 + 1;
        goto L22
    L24:
        com.ycloud.toolbox.gles.utils.d.a("initVideoConfigFrameBuffer end");
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L32;
        com.ycloud.gpuimagefilter.param.m r1 = (com.ycloud.gpuimagefilter.param.m) r0.next().getValue();
        int r2 = r1.mOPType;
        this.mOPType = r2;
        if ((r2 & 16) <= 0) goto L9;
        this.mFilterMessageCallbackRef = r1.mFilterMessageCallbackRef;
    L9:
        if ((r2 & 64) <= 0) goto L12;
        t(r1.b);
    L12:
        if ((this.mOPType & 1) <= 0) goto L15;
        v(r1);
    L15:
        if ((this.mOPType & 8) <= 0) goto L29;
        com.ycloud.facedetection.model.a r3 = r1.mDataDetectionPointInfo;
        if (r3 == null) goto L26;
        OrangeFilter.OF_FrameData r4 = this.b;
        r4.faceFrameDataArr = new OrangeFilter.OF_FaceFrameData[0];
        if (r3 == null) goto L26;
        OrangeFilter.OF_FrameData r5 = r3.a;
        if (r5 == null) goto L26;
        if (r3.d <= 0) goto L26;
        r4.faceFrameDataArr = r5.faceFrameDataArr;
    L26:
        if (r1.mFilterMessages.size() <= 0) goto L29;
        cacheFilterMessageInfo(r1.mFilterMessages);
    L29:
        if ((r1.mOPType & 2) <= 0) goto L31;
        setFilterUIConf(r1.mUIConf);
    L31:
        com.ycloud.toolbox.log.c.l("MergedVideoFilter", "updateParams mOPType:" + this.mOPType);
        goto L4
    }
}
