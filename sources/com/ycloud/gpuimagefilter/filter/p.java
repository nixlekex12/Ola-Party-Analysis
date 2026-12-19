package com.ycloud.gpuimagefilter.filter;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaPlayer;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.FloatBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class p extends com.ycloud.gpuimagefilter.filter.c {
    public String a;
    private String b;
    private MediaPlayer c;
    private boolean d;
    private OrangeFilter.OF_FrameData f;
    private int g;
    private int h;
    OrangeFilter.OF_Texture[] i;
    OrangeFilter.OF_Texture[] j;
    private c[] k;
    private com.ycloud.toolbox.gles.utils.e[] l;
    private FloatBuffer[] m;
    private int n;
    private com.ycloud.gpuimagefilter.utils.c o;
    private int p;
    private boolean q;
    private long r;
    private b s;
    private float[] t;
    private com.ycloud.toolbox.gles.render.g u;
    private MediaPlayer.OnPreparedListener v;

    class a implements MediaPlayer.OnPreparedListener {
        final /* synthetic */ p a;

        a(p r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer r1) {
            if (p.p(this.a) == null) goto L6;
            p.p(this.a).start();
            return;
        }
    }

    public interface b {
        void onPrepared();
    }

    public static class c {
        public int a;
        public int b;
        public int c;
        public int d;

        public c(int r1, int r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }
    }

    public p() {
        this.p = -1;
        this.t = new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        this.v = new a(this);
    }

    private boolean initVideoPlayer(String r6) {
        boolean r0 = true;
        this.mUseForPlayer = true;
        if (this.o == null) goto L5;
        return true;
    L5:
        com.ycloud.toolbox.log.c.l("MaskVideoFilter", "initVideoPlayer videoPath:" + r6);
        com.ycloud.gpuimagefilter.utils.c r1 = new com.ycloud.gpuimagefilter.utils.c(this.mUseForPlayer);
        this.o = r1;
        boolean r2 = r1.n(r6);
        boolean r3 = this.o.m();
        this.o.o();
        if (r2 == false) goto L11;
        if (r3 == false) goto L11;
        com.ycloud.toolbox.log.c.l("MaskVideoFilter", "initVideoPlayer success:" + r6);
        AtomicBoolean r7 = this.o.w;
    L9:
        r7.set(r0);
        return r0;
    L11:
        com.ycloud.toolbox.log.c.e("MaskVideoFilter", "initVideoPlayer error:" + r6);
        r7 = this.o.w;
        r0 = false;
        goto L9
    }

    static /* synthetic */ MediaPlayer p(p r0) {
        return r0.c;
    }

    private void q(int r8, c r9, int r10, int r11) {
        if (this.m != null) goto L5;
        this.m = new FloatBuffer[this.k.length];
    L5:
        float[] r0 = this.t;
        int r2 = r9.a;
        float r12 = r10;
        float r3 = r2 / r12;
        r0[0] = r3;
        int r4 = r9.b;
        float r13 = r11;
        float r5 = r4 / r13;
        r0[1] = r5;
        float r6 = (r2 + r9.c) / r12;
        r0[2] = r6;
        r0[3] = r5;
        r0[4] = r3;
        float r14 = (r4 + r9.d) / r13;
        r0[5] = r14;
        r0[6] = r6;
        r0[7] = r14;
        this.m[r8] = com.ycloud.toolbox.gles.utils.b.a(r0);
    }

    private void t(String r3) {
        this.q = false;
        com.ycloud.toolbox.log.c.l("MaskVideoFilter", "OpenMaskVideo:" + r3);
        if (TextUtils.isEmpty(this.a) == true) goto L5;
        initVideoPlayer(this.a);
    L5:
        restart();
    }

    private void u(String r17) {
        FileInputStream r8 = new FileInputStream(r17 + "/uiinfo.conf");     // Catch: Exception -> L38
        InputStreamReader r6 = new InputStreamReader(r8, "UTF-8");     // Catch: Exception -> L38
        BufferedReader r9 = new BufferedReader(r6);     // Catch: Exception -> L38
        StringBuilder r12 = new StringBuilder();     // Catch: Exception -> L25
    L6:
        String r13 = r9.readLine();     // Catch: Exception -> L25
        if (r13 == null) goto L9;
        r12.append(r13);     // Catch: Exception -> L25
        goto L6
    L9:
        JSONObject r14 = new JSONObject(r12.toString()).getJSONObject("videoConfig");     // Catch: Exception -> L25
        JSONObject r15 = r14.getJSONObject("mergedVideo");     // Catch: Exception -> L25
        JSONArray r2 = r15.getJSONObject("videoConfig").getJSONArray("rect");     // Catch: Exception -> L25
        this.n = r14.getInt("cameraIndex") - 1;     // Catch: Exception -> L25
        this.a = r17 + "/" + r15.getString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L25
        int r0 = r2.length();     // Catch: Exception -> L25
        if (this.n < 0) goto L12;
        int r7 = 1;
    L13:
        int r1 = r0 + r7;     // Catch: Exception -> L25
        this.k = new c[r1];     // Catch: Exception -> L25
        int r10 = 0;
    L14:
        if (r10 >= r1) goto L27;
        int r16 = this.n;     // Catch: Exception -> L25
    L17:
        if (r10 == r16) goto L22;
        if (r10 <= r16) goto L20;
        int r18 = r10 - 1;
    L21:
        JSONObject r19 = r2.getJSONObject(r18);     // Catch: Exception -> L25
        this.k[r10] = new c(r19.getInt("x"), r19.getInt("y"), r19.getInt("width"), r19.getInt("height"));     // Catch: Exception -> L25
    L23:
        com.ycloud.toolbox.log.c.l("MaskVideoFilter", "i:" + r10 + ", rect:(" + this.k[r10].a + "," + this.k[r10].b + "," + this.k[r10].c + "," + this.k[r10].d + ")");     // Catch: Exception -> L25
        r10 = r10 + 1;
        goto L14
    L20:
        r18 = r10;
        goto L21
    L22:
        JSONObject r11 = r2.getJSONObject(0);     // Catch: Exception -> L25
        r11.getInt("width");     // Catch: Exception -> L25
        r11.getInt("height");     // Catch: Exception -> L25
        this.k[r10] = new c(0, 0, this.mOutputWidth, this.mOutputHeight);     // Catch: Exception -> L25
    L27:
        c[] r3 = this.k;     // Catch: Exception -> L38
        if (r3.length > 0) goto L30;
    L36:
        r8.close();     // Catch: Exception -> L38
        r6.close();     // Catch: Exception -> L38
        r9.close();     // Catch: Exception -> L38
        return;
    L30:
        if (r3[0] == null) goto L36;
        this.i = new OrangeFilter.OF_Texture[r3.length];     // Catch: Exception -> L38
        int r110 = 0;
    L33:
        if (r110 >= this.k.length) goto L35;
        this.i[r110] = new OrangeFilter.OF_Texture();     // Catch: Exception -> L38
        r110 = r110 + 1;     // Catch: Exception -> L38
        goto L33
    L35:
        this.j = new OrangeFilter.OF_Texture[]{new OrangeFilter.OF_Texture()};     // Catch: Exception -> L38
        c r4 = this.k[0];     // Catch: Exception -> L38
        z(r4.c, r4.d);     // Catch: Exception -> L38
        goto L36
    L12:
        r7 = 0;
    L25:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("MaskVideoFilter", "parse filter config exception:" + e.getMessage());     // Catch: Exception -> L38
    L38:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("MaskVideoFilter", "parse filter config exception:" + e.getMessage());
    }

    private void w(long r3) {
        if (TextUtils.isEmpty(this.a) == true) goto L5;
        initVideoPlayer(this.a);
    L5:
        com.ycloud.gpuimagefilter.utils.c r0 = this.o;
        if (r0 == null) goto L8;
        r0.r(r3);
    L8:
        this.q = true;
        this.r = System.currentTimeMillis() - r3;
    }

    private void x() {
        this.q = false;
    }

    private void z(int r8, int r9) {
        if (r8 == this.g) goto L5;
    L6:
        setFrameBufferReuse(false);
        super.clear();
        init(this.mContext, r8, r9, false, this.mOFContext);
        setFrameBufferReuse(true);
        return;
    L5:
        if (r9 != this.h) goto L6;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void clearAction() {
        MediaPlayer r0 = this.c;
        if (r0 == null) goto L5;
        r0.stop();
        this.c.release();
        this.c = null;
    L5:
        this.q = false;
        com.ycloud.gpuimagefilter.utils.c r1 = this.o;
        if (r1 == null) goto L9;
        r1.j();
        this.o = null;
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    @TargetApi(16)
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        r();
        com.ycloud.toolbox.gles.render.g r1 = this.u;
        if (r1 == null) goto L5;
        r1.a();
        this.u = null;
    L5:
        int r2 = this.mFilterId;
        if (r2 == (-1)) goto L8;
        OrangeFilter.destroyEffect(this.mOFContext, r2);
        this.mFilterId = -1;
    L8:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("MaskVideoFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void doOFCallbackMsg(int r4, String r5) {
        JSONObject r0 = new JSONObject(r5);     // Catch: Exception -> L29
        int r6 = r0.getInt("id");     // Catch: Exception -> L29
        if (r6 != 1) goto L6;
        String r7 = r0.getString(com.ycloud.gpuimagefilter.utils.r.c);     // Catch: Exception -> L29
        int r1 = this.b.lastIndexOf("/");     // Catch: Exception -> L29
        if (r1 >= 0) goto L24;
        return;
    L24:
        String r8 = this.b.substring(0, r1) + "/" + r7;     // Catch: Exception -> L29
        if (this.c != null) goto L27;
        MediaPlayer r9 = new MediaPlayer();     // Catch: Exception -> L29
        this.c = r9;     // Catch: Exception -> L29
        r9.setOnPreparedListener(this.v);     // Catch: Exception -> L29
    L27:
        this.c.reset();     // Catch: Exception -> L29
        this.c.setDataSource(r8);     // Catch: Exception -> L29
        this.c.prepareAsync();     // Catch: Exception -> L29
        return;
    L6:
        if (r6 != 2) goto L8;
        w(0);     // Catch: Exception -> L29
        return;
    L8:
        if (r6 != 3) goto L10;
        x();     // Catch: Exception -> L29
        return;
    L10:
        if (r6 != 4) goto L33;
        int r10 = r0.getInt("timestamp");     // Catch: Exception -> L29
        if (r10 >= 0) goto L15;
        x();     // Catch: Exception -> L29
    L16:
        b r11 = this.s;     // Catch: Exception -> L29
        if (r11 == null) goto L34;
        r11.onPrepared();     // Catch: Exception -> L29
        return;
    L34:
        return;
    L15:
        w(r10);     // Catch: Exception -> L29
        goto L16
    L33:
        return;
    L29:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        this.g = r3;
        this.h = r4;
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("MaskVideoFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
        this.f = new OrangeFilter.OF_FrameData();
        com.ycloud.toolbox.gles.render.g r7 = new com.ycloud.toolbox.gles.render.g();
        this.u = r7;
        r7.d(36197);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r22, Object r23) {
        OrangeFilter.OF_FrameData r2 = this.f;
        OrangeFilter.OF_AudioFrameData r3 = r22.mAudioFrameData;
        r2.audioFrameData = r3;
        r3.microphoneVolume = r22.mRecordAudioVolume;
        if (r2.faceFrameDataArr == null) goto L6;
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, r2);
    L6:
        if (this.q == false) goto L23;
        long r6 = System.currentTimeMillis() - this.r;
        com.ycloud.gpuimagefilter.utils.c r4 = this.o;
        long r8 = r4.n.presentationTimeUs / 1000;
        int r12 = this.p;
        if (r6 <= (r4.j / 1000)) goto L11;
        boolean r5 = true;
    L20:
        this.p = r12;
        if (r12 == (-1)) goto L25;
        r22.mExtraTextureId = r12;
        com.ycloud.gpuimagefilter.utils.c r7 = this.o;
        r22.mExtraTextureWidth = r7.g;
        r22.mExtraTextureHeight = r7.h;
    L25:
        if (this.d == true) goto L27;
    L45:
        OrangeFilter.OF_Texture r9 = new OrangeFilter.OF_Texture();
        OrangeFilter.OF_Texture[] r10 = {r9};
        r9.format = 6408;
        r9.textureID = r22.mTextureId;
        r9.width = this.mOutputWidth;
        r9.height = this.mOutputHeight;
        r9.target = 3553;
    L46:
        OrangeFilter.OF_Texture r11 = this.j[0];
        r11.format = 6408;
        OrangeFilter.OF_Texture r13 = r10[0];
        r11.width = r13.width;
        r11.height = r13.height;
        r11.target = 3553;
        r11.textureID = this.mTexture.f();
        OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, r10, this.j);
        super.drawToFrameBuffer(r22);
        r22.mExtraTextureId = -1;
        r22.mWidth = this.mOutputWidth;
        r22.mHeight = this.mOutputHeight;
        deliverToDownStream(r22);
        if (r5 == false) goto L49;
        restart();
    L49:
        return true;
    L27:
        if (this.k == null) goto L45;
        if (this.l == null) goto L45;
        if (r22.mExtraTextureId == (-1)) goto L45;
        int r14 = r22.mExtraTextureWidth;
        if (r14 <= 0) goto L45;
        int r15 = r22.mExtraTextureHeight;
        if (r15 <= 0) goto L45;
        int r16 = 0;
    L37:
        c[] r17 = this.k;
        if (r16 >= r17.length) goto L44;
        if (this.n == r16) goto L42;
        OrangeFilter.OF_Texture r18 = this.i[r16];
        r18.format = 6408;
        c r19 = r17[r16];
        r18.width = r19.c;
        r18.height = r19.d;
        r18.target = 3553;
        this.l[r16].a();
        q(r16, this.k[r16], r14, r15);
        com.ycloud.toolbox.gles.render.g r110 = this.u;
        int r111 = r22.mExtraTextureId;
        FloatBuffer r112 = com.ycloud.toolbox.gles.utils.b.h;
        FloatBuffer r113 = this.m[r16];
        float[] r114 = com.ycloud.toolbox.gles.utils.b.g;
        r110.h(r111, r112, 2, r113, 2, r114, r114, false);
        this.l[r16].l();
        this.i[r16].textureID = this.l[r16].g();
    L43:
        r16 = r16 + 1;
        goto L37
    L42:
        OrangeFilter.OF_Texture r115 = this.i[r16];
        r115.format = 6408;
        r115.textureID = r22.mTextureId;
        r115.width = this.mOutputWidth;
        r115.height = this.mOutputHeight;
        r115.target = 3553;
        goto L43
    L44:
        r10 = this.i;
    L11:
        if (r6 < r8) goto L17;
        r12 = this.o.i();
        if (r12 == (-1)) goto L17;
        r8 = this.o.n.presentationTimeUs / 1000;
    L17:
        if (Math.abs(r6 - r8) <= 1000) goto L19;
        r12 = this.o.r(r6);
    L19:
        r5 = false;
        goto L20
    L23:
        r22.mExtraTextureId = -1;
        r22.mExtraTextureWidth = 0;
        r22.mExtraTextureHeight = 0;
        r5 = false;
        goto L25
    }

    public void r() {
        if (this.l == null) goto L11;
        int r0 = 0;
    L5:
        com.ycloud.toolbox.gles.utils.e[] r1 = this.l;
        if (r0 >= r1.length) goto L8;
        r1[r0].d();
        r0 = r0 + 1;
        goto L5
    L8:
        this.l = null;
        com.ycloud.toolbox.gles.utils.d.a("destroyConfigFrameBuffer end");
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void restart() {
        super.restart();
        this.q = false;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void restoreAction() {
        super.restoreAction();
        if (this.o == null) goto L5;
        return;
    L5:
        if (this.mFilterId == (-1)) goto L9;
        t(this.b);
        return;
    }

    public void s() {
        c[] r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length == 0) goto L28;
        int r1 = 0;
        c r2 = r0[0];
        if (r2 != null) goto L10;
        return;
    L10:
        int r3 = r2.c;
        int r4 = r2.d;
        com.ycloud.toolbox.gles.utils.e[] r5 = this.l;
        if (r5 == null) goto L20;
        com.ycloud.toolbox.gles.utils.e r6 = r5[0];
        if (r6 == null) goto L20;
        if (r6.h() == r3) goto L17;
    L19:
        r();
        goto L20
    L17:
        if (this.l[1].f() != r4) goto L19;
        return;
    L20:
        this.l = new com.ycloud.toolbox.gles.utils.e[this.k.length];
    L22:
        if (r1 >= this.k.length) goto L24;
        this.l[r1] = new com.ycloud.toolbox.gles.utils.e(r3, r4);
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
        if (r0.hasNext() == false) goto L17;
        com.ycloud.gpuimagefilter.param.l r1 = (com.ycloud.gpuimagefilter.param.l) r0.next().getValue();
        int r2 = r1.mOPType;
        this.mOPType = r2;
        if ((r2 & 16) <= 0) goto L9;
        this.mFilterMessageCallbackRef = r1.mFilterMessageCallbackRef;
    L9:
        if ((r2 & 1) <= 0) goto L12;
        y(r1);
    L12:
        if ((this.mOPType & 256) == 0) goto L15;
        v(r1.c);
    L15:
        if ((this.mOPType & 64) == 0) goto L4;
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, r1.b);
        goto L4
    }

    public void v(b r1) {
        this.s = r1;
    }

    public void y(com.ycloud.gpuimagefilter.param.l r5) {
        String r0 = r5.a;
        if (r0 == null) goto L16;
        this.b = r0;
        com.ycloud.toolbox.log.c.l("MaskVideoFilter", "updateParamPath mEffectPath:" + r5.a);
        int r1 = r5.a.lastIndexOf("/");
        if (r1 >= 0) goto L8;
        com.ycloud.toolbox.log.c.e("MaskVideoFilter", "MergedVideoFilter_backup param is invalid:" + r5.a + ",just return!!!");
        return;
    L8:
        String r2 = r5.a.substring(0, r1);
        u(r2);
        int r3 = this.mFilterId;
        if (r3 > 0) goto L14;
        int r6 = OrangeFilter.createEffectFromFile(this.mOFContext, r5.a, r2);
        this.mFilterId = r6;
        if (r6 > 0) goto L15;
        com.ycloud.toolbox.log.c.e("MaskVideoFilter", "createEffectFromFile failed.just return");
        this.d = false;
        return;
    L15:
        s();
        this.d = true;
        registerOFCallbackMsg();
        t(this.b);
        return;
    L14:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r3, r5.a, r2);
        goto L15
    L16:
        this.d = false;
    }
}
