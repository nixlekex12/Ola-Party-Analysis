package com.ycloud.gpuimagefilter.filter;

import android.annotation.TargetApi;
import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.gpuimagefilter.param.DecodedVideoFilterParameter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class d extends c {
    private List<com.ycloud.gpuimagefilter.utils.c> a;
    OrangeFilter.OF_Texture[] b;
    OrangeFilter.OF_Texture[] c;
    private com.ycloud.toolbox.gles.render.g d;
    private boolean f;
    private OrangeFilter.OF_FrameData g;
    private int h;

    public d() {
    }

    private boolean p(DecodedVideoFilterParameter.VideoInfo r5) {
        com.ycloud.toolbox.log.c.l("DecodedVideosFilter", "initVideoPlayer videoPath:" + r5.videoPath);
        com.ycloud.gpuimagefilter.utils.c r0 = new com.ycloud.gpuimagefilter.utils.c(this.mUseForPlayer);
        r0.a = r5.startTime;
        r0.c = r5.loop;
        boolean r2 = r0.n(r5.videoPath);
        boolean r3 = r0.m();
        r0.o();
        if (r2 == false) goto L7;
        if (r3 == false) goto L7;
        com.ycloud.toolbox.log.c.l("DecodedVideosFilter", "initVideoPlayer success:" + r5.videoPath);
        r0.w.set(true);
        this.a.add(r0);
        return true;
    L7:
        com.ycloud.toolbox.log.c.e("DecodedVideosFilter", "initVideoPlayer error:" + r5.videoPath);
        r0.w.set(false);
        return false;
    }

    private boolean q(List<DecodedVideoFilterParameter.VideoInfo> r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        this.b = new OrangeFilter.OF_Texture[r6.size() + 1];
        int r1 = 0;
    L7:
        if (r1 >= (r6.size() + 1)) goto L9;
        this.b[r1] = new OrangeFilter.OF_Texture();
        r1 = r1 + 1;
        goto L7
    L9:
        this.c = new OrangeFilter.OF_Texture[]{new OrangeFilter.OF_Texture()};
        List<com.ycloud.gpuimagefilter.utils.c> r2 = this.a;
        if (r2 == null) goto L12;
        r2.clear();
    L12:
        Iterator<DecodedVideoFilterParameter.VideoInfo> r7 = r6.iterator();
    L14:
        if (r7.hasNext() == false) goto L18;
        if (p(r7.next()) == true) goto L14;
        return false;
    L18:
        return true;
    }

    private void r(DecodedVideoFilterParameter r5) {
        if (r5.mEffectPath == null) goto L16;
        com.ycloud.toolbox.log.c.l("DecodedVideosFilter", "updateParamPath mEffectPath:" + r5.mEffectPath);
        int r0 = r5.mEffectPath.lastIndexOf("/");
        if (r0 >= 0) goto L8;
        com.ycloud.toolbox.log.c.e("DecodedVideosFilter", "DecodedVideoFilter_backup param is invalid:" + r5.mEffectPath + ",just return!!!");
        return;
    L8:
        String r1 = r5.mEffectPath.substring(0, r0);
        int r3 = this.mFilterId;
        if (r3 > 0) goto L14;
        int r6 = OrangeFilter.createEffectFromFile(this.mOFContext, r5.mEffectPath, r1);
        this.mFilterId = r6;
        if (r6 > 0) goto L15;
        com.ycloud.toolbox.log.c.e("DecodedVideosFilter", "createEffectFromFile failed.just return");
        this.f = false;
        return;
    L15:
        registerOFCallbackMsg();
        this.f = true;
        return;
    L14:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r3, r5.mEffectPath, r1);
        goto L15
    L16:
        this.f = false;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    @TargetApi(16)
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        Iterator<com.ycloud.gpuimagefilter.utils.c> r1 = this.a.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next().j();
        goto L4
    L6:
        com.ycloud.toolbox.gles.render.g r2 = this.d;
        if (r2 == null) goto L9;
        r2.a();
    L9:
        int r3 = this.mFilterId;
        if (r3 == (-1)) goto L12;
        OrangeFilter.destroyEffect(this.mOFContext, r3);
        this.mFilterId = -1;
    L12:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("DecodedVideosFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("DecodedVideosFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
        this.a = new ArrayList();
        com.ycloud.toolbox.gles.render.g r7 = new com.ycloud.toolbox.gles.render.g();
        this.d = r7;
        r7.d(36197);
        this.g = new OrangeFilter.OF_FrameData();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r28, Object r29) {
        int r3 = 1;
        if (this.f == false) goto L58;
        processSendMessage(r28.mTimestampMs);
        OrangeFilter.OF_AudioFrameData r2 = r28.mAudioFrameData;
        if (r2 == null) goto L7;
        this.g.audioFrameData = r2;
        r2.microphoneVolume = r28.mRecordAudioVolume;
    L7:
        OrangeFilter.OF_FrameData r4 = this.g;
        if (r4.faceFrameDataArr == null) goto L10;
    L11:
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, r4);
    L12:
        boolean r5 = false;
        OrangeFilter.OF_Texture r6 = this.b[0];
        int r7 = 6408;
        r6.format = 6408;
        r6.width = r28.mWidth;
        r6.height = r28.mHeight;
        int r8 = 3553;
        r6.target = 3553;
        r6.textureID = r28.mTextureId;
        if (this.a.isEmpty() == false) goto L15;
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, (int) r28.mTimestampMs);
    L15:
        Iterator<com.ycloud.gpuimagefilter.utils.c> r9 = this.a.iterator();
        int r10 = 1;
    L17:
        if (r9.hasNext() == false) goto L57;
        com.ycloud.gpuimagefilter.utils.c r11 = r9.next();
        if (r28.mSyncDecoded == false) goto L21;
        r11.s(r5);
    L21:
        OrangeFilter.OF_Texture r12 = this.b[r10];
        r12.format = r7;
        int r13 = r11.g;
        r12.width = r13;
        int r14 = r11.h;
        r12.height = r14;
        r12.target = r8;
        int r15 = r11.k;
        if (r15 != 90) goto L24;
    L25:
        r12.width = r14;
        r12.height = r13;
    L27:
        if (r11.c == true) goto L36;
        long r16 = r28.mTimestampMs;
        if (r16 < r11.a) goto L33;
        if (r16 < r11.b) goto L36;
    L33:
        if (this.h != r3) goto L35;
        r12.textureID = r11.t.g();
    L53:
        r10 = r10 + 1;
        if (r28.mSyncDecoded == false) goto L56;
        r11.s(this.mUseForPlayer);
    L56:
        r3 = 1;
        r5 = false;
        r7 = 6408;
        r8 = 3553;
        goto L17
    L35:
        r12.textureID = -1;
    L36:
        long r17 = r11.j / 1000;
        long r18 = r11.a;
        long r19 = r28.mTimestampMs;
        long r20 = r19 - (r18 + (((r19 - r18) / r17) * r17));
        long r110 = r11.n.presentationTimeUs / 1000;
        if (r110 == 0) goto L39;
    L41:
        int r21 = -1;
    L43:
        if (Math.abs(r20 - r110) <= 1000) goto L47;
        r21 = r11.r(r20);
        r110 = r11.n.presentationTimeUs / 1000;
    L47:
        if (r20 <= r110) goto L50;
        r21 = r11.i();
        if (r21 == (-1)) goto L50;
        r110 = r11.n.presentationTimeUs / 1000;
    L50:
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, (int) r28.mTimestampMs);
        if (r21 == (-1)) goto L53;
        r11.t.a();
        com.ycloud.toolbox.gles.render.g r22 = this.d;
        FloatBuffer r23 = com.ycloud.toolbox.gles.utils.b.h;
        FloatBuffer r24 = com.ycloud.toolbox.gles.utils.b.k;
        float[] r25 = com.ycloud.toolbox.gles.utils.b.g;
        r22.h(r21, r23, 2, r24, 2, r25, r11.s, false);
        float[] r26 = r11.s;
        System.arraycopy(r25, 0, r26, 0, r26.length);
        r11.t.l();
        this.b[r10].textureID = r11.t.g();
        goto L53
    L39:
        if (r19 != 0) goto L41;
        r21 = r11.r(0);
        goto L43
    L24:
        if (r15 != 270) goto L27;
    L57:
        OrangeFilter.OF_Texture r27 = this.c[0];
        r27.format = 6408;
        r27.width = this.mOutputWidth;
        r27.height = this.mOutputHeight;
        r27.target = 3553;
        r27.textureID = this.mTexture.f();
        OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, this.b, this.c);
        r28.mWidth = this.mOutputWidth;
        r28.mHeight = this.mOutputHeight;
        super.drawToFrameBuffer(r28);
        goto L58
    L10:
        if (r4.audioFrameData == null) goto L12;
    L58:
        deliverToDownStream(r28);
        return true;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L39;
        DecodedVideoFilterParameter r1 = (DecodedVideoFilterParameter) r0.next().getValue();
        int r2 = r1.mOPType;
        this.mOPType = r2;
        if ((r2 & 16) <= 0) goto L9;
        this.mFilterMessageCallbackRef = r1.mFilterMessageCallbackRef;
    L9:
        if ((r2 & 1) <= 0) goto L12;
        r(r1);
    L12:
        if ((this.mOPType & 64) <= 0) goto L15;
        q(r1.mVideoInfoList);
    L15:
        if ((this.mOPType & 8) <= 0) goto L36;
        com.ycloud.facedetection.model.a r3 = r1.mDataDetectionPointInfo;
        if (r3 == null) goto L26;
        OrangeFilter.OF_FrameData r4 = this.g;
        r4.faceFrameDataArr = new OrangeFilter.OF_FaceFrameData[0];
        if (r3 == null) goto L26;
        OrangeFilter.OF_FrameData r5 = r3.a;
        if (r5 == null) goto L26;
        if (r3.d <= 0) goto L26;
        r4.faceFrameDataArr = r5.faceFrameDataArr;
    L26:
        if (r1.mFilterMessages.size() <= 0) goto L28;
        cacheFilterMessageInfo(r1.mFilterMessages);
    L28:
        Object r6 = r1.mPrivateConf.get("key_last_frame_mode");
        if (r6 == null) goto L31;
        this.h = ((Integer) r6).intValue();
    L31:
        Object r7 = r1.mPrivateConf.get("key_output_width");
        Object r8 = r1.mPrivateConf.get("key_output_height");
        if (r7 == null) goto L36;
        if (r8 == null) goto L36;
        changeSize(((Integer) r7).intValue(), ((Integer) r8).intValue());
    L36:
        if ((r1.mOPType & 2) <= 0) goto L38;
        setFilterUIConf(r1.mUIConf);
    L38:
        com.ycloud.toolbox.log.c.l("DecodedVideosFilter", "updateParams mOPType:" + this.mOPType);
        goto L4
    }
}
