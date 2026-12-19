package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;
import android.text.TextUtils;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class y extends c {
    private OrangeFilter.OF_FrameData a;
    private boolean b;
    private String c;
    private String d;
    private String f;
    private String g;
    private boolean h;
    private boolean i;
    private int j;
    private MediaPlayer k;
    private int l;
    private com.ycloud.api.process.a m;
    private int n;
    private boolean o;
    private boolean p;
    private MediaPlayer.OnPreparedListener q;

    class a implements MediaPlayer.OnPreparedListener {
        final /* synthetic */ y a;

        a(y r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer r1) {
            if (y.p(this.a) == null) goto L6;
            y.p(this.a).start();
            return;
        }
    }

    public y() {
        this.j = -1;
        this.l = -1;
        this.n = -1;
        this.p = true;
        this.q = new a(this);
        setFrameBufferReuse(true);
    }

    static /* synthetic */ MediaPlayer p(y r0) {
        return r0.k;
    }

    private byte[] q(String r3, OrangeFilter.OF_FrameData r4) {
        Bitmap r5 = BitmapFactory.decodeFile(r3);
        int r0 = r5.getByteCount();
        r4.width = r5.getWidth();
        r4.height = r5.getHeight();
        r4.widthStep = r4.width * 4;
        ByteBuffer r6 = ByteBuffer.allocate(r0);
        r5.copyPixelsToBuffer(r6);
        return r6.array();
    }

    private void r(YYMediaSample r14) {
        OrangeFilter.OF_GestureFrameData[] r0 = r14.mGestureFrameDataArr;
        if (r0 != null) goto L5;
    L32:
        this.a.gestureFrameDataArr = null;
        return;
    L5:
        if (r0.length <= 0) goto L32;
        int r1 = 0;
        int r2 = 0;
    L7:
        OrangeFilter.OF_GestureFrameData[] r3 = r14.mGestureFrameDataArr;
        if (r1 >= r3.length) goto L18;
        int r4 = r3[r1].type;
        if (r4 == 37) goto L16;
        if (r4 == 39) goto L16;
        if (r4 == 47) goto L16;
        if (r4 == 45) goto L16;
        if (r4 == 41) goto L16;
        if (r4 == 38) goto L16;
    L17:
        r1 = r1 + 1;
    L16:
        r2 = r2 + 1;
        goto L17
    L18:
        if (r2 <= 0) goto L40;
        OrangeFilter.OF_GestureFrameData[] r5 = new OrangeFilter.OF_GestureFrameData[r2];
        this.a.gestureFrameDataArr = r5;
        int r6 = 0;
        int r7 = 0;
    L20:
        if (r6 >= r2) goto L41;
        this.a.gestureFrameDataArr[r6] = new OrangeFilter.OF_GestureFrameData();
        OrangeFilter.OF_GestureFrameData[] r8 = r14.mGestureFrameDataArr;
        int r11 = r8[r7].type;
        if (r11 == 37) goto L30;
        if (r11 == 39) goto L30;
        if (r11 == 47) goto L30;
        if (r11 == 45) goto L30;
        if (r11 == 41) goto L30;
        if (r11 == 38) goto L30;
        this.a.gestureFrameDataArr[r6].type = 0;
    L31:
        OrangeFilter.OF_GestureFrameData r12 = this.a.gestureFrameDataArr[r6];
        OrangeFilter.OF_GestureFrameData r9 = r8[r6];
        r12.x = r9.x;
        r12.y = r9.y;
        r12.width = r9.width;
        r12.height = r9.height;
        r6 = r6 + 1;
        r7 = r7 + 1;
    L30:
        this.a.gestureFrameDataArr[r6].type = r11;
        goto L31
    L41:
        return;
    }

    private void t() {
        if (this.h == false) goto L37;
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "updateFaceMesh begin");
        if (com.ycloud.toolbox.file.a.b(this.d) == true) goto L10;
        String r1 = "updateFaceMesh but mFaceMeshAvatarImagePath not exist";
    L7:
        com.ycloud.toolbox.log.c.l("OFEffectFilter", r1);
        return;
    L10:
        if (com.ycloud.toolbox.file.a.d(this.f) == true) goto L13;
        r1 = "updateFaceMesh but mFaceMeshAvatarModelPath not exist";
        goto L7
    L13:
        if (this.g != null) goto L16;
        r1 = "updateFaceMesh mFaceMeshAvatarOutFile is null";
        goto L7
    L16:
        if (this.l != (-1)) goto L20;
        int r2 = OrangeFilter.createAvatar(this.mOFContext, this.f, 2);
        this.l = r2;
        if (r2 != (-1)) goto L20;
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "updateFaceMesh but mFaceMeshAvatarId = -1");
    L20:
        OrangeFilter.OF_FrameData r3 = this.a;
        r3.imageData = q(this.d, r3);
        OrangeFilter.OF_FrameData r4 = this.a;
        r4.format = 3;
        r4.rotateType = 0;
        r4.isUseOFFace = true;
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, r4);
        OrangeFilter.reconstructAvatar(this.mOFContext, this.l, this.a, this.g);
        OrangeFilter.OF_EffectInfo r5 = new OrangeFilter.OF_EffectInfo();
        OrangeFilter.getEffectInfo(this.mOFContext, this.mFilterId, r5);
        int r6 = 0;
    L22:
        if (r6 >= r5.filterCount) goto L33;
        int r7 = r5.filterList[r6];
        if ("CustomLuaFilter".equals(OrangeFilter.getFilterType(this.mOFContext, r7)) == true) goto L25;
        r6 = r6 + 1;
        goto L22
    L25:
        OrangeFilter.OF_Param r8 = OrangeFilter.getFilterParamData(this.mOFContext, r7, "AvatarPath");
        if (r8 != null) goto L28;
        r8 = new OrangeFilter.OF_ParamString();
    L28:
        OrangeFilter.OF_ParamString r9 = (OrangeFilter.OF_ParamString) r8;
        String r10 = this.g;
        r9.val = r10;
        r9.defVal = r10;
        r9.name = "AvatarPath";
        OrangeFilter.setFilterParamData(this.mOFContext, r7, "AvatarPath", r8);
        if (this.m == null) goto L31;
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "OrangeFilter setFilterParamData AvatarPath, onRenderStart start.");
        this.m.a();
    L31:
        OrangeFilter.pauseEffectAnimation(this.mOFContext, this.mFilterId);
        this.i = true;
    L33:
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "updateFaceMesh end");
        this.h = false;
        return;
    }

    private void u(String r6) {
        if (r6 == null) goto L21;
        int r1 = r6.lastIndexOf("/");
        if (r1 >= 0) goto L8;
        com.ycloud.toolbox.log.c.e("OFEffectFilter", "EffectFilter param is invalid:" + r6 + ",just return!!!");
        return;
    L8:
        String r2 = r6.substring(0, r1);
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "ofeffectfilter effectDirectory = " + r6);
        int r4 = this.mFilterId;
        if ((-1) != r4) goto L11;
        this.mFilterId = OrangeFilter.createEffectFromFile(this.mOFContext, r6, r2);
    L13:
        if (this.mFilterId > 0) goto L16;
        com.ycloud.toolbox.log.c.e("OFEffectFilter", "createEffectFromFile failed,just return");
        this.b = false;
        return;
    L16:
        OrangeFilter.OF_EffectInfo r7 = new OrangeFilter.OF_EffectInfo();
        OrangeFilter.getEffectInfo(this.mOFContext, this.mFilterId, r7);
        if (r7.version < 4) goto L19;
        OrangeFilter.setEffectMirrorMode(this.mOFContext, this.mFilterId, 2);
    L20:
        registerOFCallbackMsg();
        this.b = true;
        return;
    L19:
        OrangeFilter.setEffectMirrorMode(this.mOFContext, this.mFilterId, 1);
        goto L20
    L11:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r4, r6, r2);
        goto L13
    L21:
        this.b = false;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void clearAction() {
        MediaPlayer r0 = this.k;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        int r0 = this.l;
        if (r0 == (-1)) goto L5;
        OrangeFilter.destroyAvatar(this.mOFContext, r0);
        this.l = -1;
    L5:
        int r1 = this.mFilterId;
        if (r1 == (-1)) goto L8;
        OrangeFilter.destroyEffect(this.mOFContext, r1);
        this.mFilterId = -1;
    L8:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void doOFCallbackMsg(int r6, String r7) {
        JSONObject r1 = new JSONObject(r7);     // Catch: Exception -> L13 JSONException -> L15
        int r2 = r1.getInt(com.ycloud.gpuimagefilter.utils.r.b);     // Catch: Exception -> L13 JSONException -> L15
        String r3 = r1.getString(com.ycloud.gpuimagefilter.utils.r.c);     // Catch: Exception -> L13 JSONException -> L15
        if (r2 != com.ycloud.gpuimagefilter.utils.r.a) goto L20;
        int r4 = this.c.lastIndexOf("/");     // Catch: Exception -> L13 JSONException -> L15
        if (r4 >= 0) goto L8;
        return;
    L8:
        String r8 = this.c.substring(0, r4) + "/" + r3;     // Catch: Exception -> L13 JSONException -> L15
        if (this.k != null) goto L11;
        MediaPlayer r5 = new MediaPlayer();     // Catch: Exception -> L13 JSONException -> L15
        this.k = r5;     // Catch: Exception -> L13 JSONException -> L15
        r5.setOnPreparedListener(this.q);     // Catch: Exception -> L13 JSONException -> L15
    L11:
        this.k.reset();     // Catch: Exception -> L13 JSONException -> L15
        this.k.setDataSource(r8);     // Catch: Exception -> L13 JSONException -> L15
        this.k.prepareAsync();     // Catch: Exception -> L13 JSONException -> L15
    L21:
        return;
    L20:
        return;
    L15:
        String r9 = "receive message parse failed:" + r7;
    L16:
        com.ycloud.toolbox.log.c.e("OFEffectFilter", r9);
        return;
    L13:
        e = move-exception;
        r9 = "receive message failed:" + e.getMessage();
        goto L16
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "OFEffectFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
        this.a = new OrangeFilter.OF_FrameData();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r8, Object r9) {
        com.ycloud.toolbox.gles.utils.d.a("EffectFilter process() begin");
        if (this.b == true) goto L5;
    L32:
        com.ycloud.toolbox.gles.utils.d.a("EffectFilter process() end");
        r8.mWidth = this.mOutputWidth;
        r8.mHeight = this.mOutputHeight;
        deliverToDownStream(r8);
        return true;
    L5:
        if (this.p == false) goto L32;
        r(r8);
        OrangeFilter.OF_FrameData r10 = this.a;
        OrangeFilter.OF_AudioFrameData r0 = r8.mAudioFrameData;
        r10.audioFrameData = r0;
        r0.microphoneVolume = r8.mRecordAudioVolume;
        r10.faceFrameDataArr = r8.mFaceFrameDataArr;
        r10.segmentFrameData = r8.mSegmentFrameData;
        t();
        if (this.l != (-1)) goto L10;
        OrangeFilter.prepareFrameData(this.mOFContext, this.mOutputWidth, this.mOutputHeight, this.a);
    L10:
        if (this.n != (-1)) goto L12;
        this.n = (int) (r8.mAndoridPtsNanos / 1000000);
    L12:
        long r3 = r8.mTimestampMs;
        if (r3 <= 0) goto L18;
        if (this.i == false) goto L18;
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, (int) r3);
    L22:
        int r11 = r8.mAvatarId;
        if (r11 == (-1)) goto L25;
        OrangeFilter.applyAvatar(this.mOFContext, r11, this.a);
    L25:
        OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, com.ycloud.gpuimagefilter.utils.b.k(r8), com.ycloud.gpuimagefilter.utils.b.m(this.mOutputWidth, this.mOutputHeight, this.mTexture.f()));
        if (r8.mDebugLog == false) goto L29;
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "sample.mTextureId log : OFEffectFilter applyFilter mTextureId = " + r8.mTextureId + " to " + this.mTexture.f() + " mOutputWidth = " + this.mOutputWidth + " mOutputHeight = " + this.mOutputHeight + " mOFContext = " + this.mOFContext + " mFilterId = " + this.mFilterId);
    L29:
        if (this.mFBOReuse == false) goto L31;
        super.swapTexture(r8);
        goto L32
    L31:
        super.drawToFrameBuffer(r8);
    L18:
        if (this.o == false) goto L22;
        int r12 = ((int) (r8.mAndoridPtsNanos / 1000000)) - this.n;
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, r12);
        HashMap<Integer, Integer> r1 = r8.mEffectFiltersTimestamp;
        if (r1 == null) goto L22;
        r1.put(Integer.valueOf(this.mFilterInfo.c), Integer.valueOf(r12));
        goto L22
    }

    public void s(com.ycloud.api.process.a r1) {
        this.m = r1;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L62;
        com.ycloud.gpuimagefilter.param.c r1 = r0.next().getValue();
        com.ycloud.gpuimagefilter.param.h r2 = (com.ycloud.gpuimagefilter.param.h) r1;
        int r3 = r2.c;
        int r4 = r2.d;
        int r5 = r2.e;
        boolean r6 = r2.f;
        if ((r1.mOPType & 16) <= 0) goto L8;
        this.mFilterMessageCallbackRef = r1.mFilterMessageCallbackRef;
    L8:
        String r7 = this.c;
        com.ycloud.gpuimagefilter.param.h r8 = (com.ycloud.gpuimagefilter.param.h) r1;
        String r9 = r8.a;
        if (r7 == r9) goto L11;
        this.c = r9;
        u(r9);
    L11:
        this.p = r8.g;
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "updateParams mEffectFilePath=" + this.c + " mIsUseEffect " + this.b);
        if (1 != r3) goto L25;
        if (this.j == r4) goto L25;
        if (this.mFilterId <= 0) goto L25;
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "updateParams surportSeeking=" + r3 + " mStartRecordFlag=" + this.j + " startRecordFlag=" + r4);
        this.j = r4;
        if (r5 <= 0) goto L20;
        com.ycloud.toolbox.log.c.l("OFEffectFilter", "seekEffectAnimation  " + r5);
        OrangeFilter.pauseEffectAnimation(this.mOFContext, this.mFilterId);
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, r5);
        r8.e = -1;
        goto L25
    L20:
        long r10 = r1.mStartPtsMs;
        if (r10 <= 0) goto L23;
        OrangeFilter.seekEffectAnimation(this.mOFContext, this.mFilterId, (int) r10);
        r1.mStartPtsMs = -1;
        goto L25
    L23:
        OrangeFilter.restartEffectAnimation(this.mOFContext, this.mFilterId);
    L25:
        if ((r1.mOPType & 8) <= 0) goto L57;
        this.d = null;
        this.f = null;
        this.g = null;
        Iterator<Map.Entry<String, Object>> r11 = r8.mPrivateConf.entrySet().iterator();
    L28:
        if (r11.hasNext() == false) goto L45;
        Map.Entry<String, Object> r12 = r11.next();
        if (r12.getKey().equalsIgnoreCase("key_face_mesh_avatar_imagepath") == false) goto L35;
        if ((r12.getValue() instanceof String) == false) goto L35;
        this.d = (String) r12.getValue();
    L35:
        if (r12.getKey().equalsIgnoreCase("key_face_mesh_avatar_modelpath") == false) goto L40;
        if ((r12.getValue() instanceof String) == false) goto L40;
        this.f = (String) r12.getValue();
    L40:
        if (r12.getKey().equalsIgnoreCase("key_face_mesh_avatar_outputfile") == false) goto L28;
        if ((r12.getValue() instanceof String) == false) goto L28;
        this.g = (String) r12.getValue();
        goto L28
    L45:
        if (r1.mFilterMessages.size() <= 0) goto L48;
        cacheFilterMessageInfo(r1.mFilterMessages);
    L48:
        if (TextUtils.isEmpty(this.d) == true) goto L50;
    L55:
        this.h = true;
        goto L57
    L50:
        if (TextUtils.isEmpty(this.f) == false) goto L55;
        if (TextUtils.isEmpty(this.g) == false) goto L55;
        this.h = false;
    L57:
        if ((r1.mOPType & 2) <= 0) goto L60;
        setFilterUIConf(r1.mUIConf);
    L60:
        if ((r1.mOPType & 512) <= 0) goto L4;
        this.o = r6;
        goto L4
    }
}
