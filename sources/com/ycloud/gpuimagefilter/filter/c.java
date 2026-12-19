package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.mediafilters.AbstractYYMediaFilter;
import com.ycloud.toolbox.video.VideoModeUtils;
import com.ycloud.ymrmodel.YYMediaSample;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class c extends AbstractYYMediaFilter implements com.ycloud.gpuimagefilter.utils.d<c> {
    protected com.ycloud.toolbox.gles.render.e mBaseMvpTextureRenderer;
    protected Map<Long, b> mCacheFilterMessagesInfo;
    protected Context mContext;
    protected boolean mFBOReuse;
    protected int mFilterId;
    protected com.ycloud.gpuimagefilter.utils.n mFilterInfo;
    protected WeakReference<com.ycloud.api.common.d> mFilterMessageCallbackRef;
    protected com.ycloud.toolbox.gles.utils.e[] mFrameBuffers;
    protected boolean mIsInit;
    private long mLastFilterMessagePts;
    protected int mOFContext;
    protected int mOPType;
    protected com.ycloud.toolbox.gles.utils.h mTexture;
    protected boolean mUseForPlayer;

    class a implements OrangeFilter.MessageCallbackListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.orangefilter.OrangeFilter.MessageCallbackListener
        public String onReceiveMessage(int r2, String r3) {
            this.a.doOFCallbackMsg(r2, r3);
            com.ycloud.api.common.d r4 = this.a.mFilterMessageCallbackRef.get();
            if (r4 == null) goto L5;
            r4.a(r3);
        L5:
            return r3;
        }
    }

    public static class b {
        public long a;
        public String b;
        public boolean c;

        public b(long r1, String r3) {
            this.a = r1;
            this.b = r3;
        }
    }

    public c() {
        this.mFrameBuffers = new com.ycloud.toolbox.gles.utils.e[2];
        this.mOFContext = -1;
        this.mFilterId = -1;
        this.mCacheFilterMessagesInfo = new HashMap();
        this.mLastFilterMessagePts = 0;
        this.mFilterMessageCallbackRef = new WeakReference(null);
    }

    protected void cacheFilterMessageInfo(Map<Long, String> r6) {
        this.mCacheFilterMessagesInfo.clear();
        Iterator<Map.Entry<Long, String>> r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Map.Entry<Long, String> r0 = r7.next();
        b r4 = new b(r0.getKey().longValue(), r0.getValue());
        this.mCacheFilterMessagesInfo.put(r0.getKey(), r4);
        goto L4
    }

    public void changeSize(int r4, int r5) {
        if (r4 == 0) goto L22;
        if (r5 != 0) goto L6;
        return;
    L6:
        if (this.mOutputWidth == r4) goto L8;
    L10:
        com.ycloud.toolbox.log.c.j(this, "sample.mTextureId log : BaseFilter change size: newWidth=" + r4 + " newHeight=" + r5 + "origWidth=" + this.mOutputWidth + " origHeight=" + this.mOutputHeight);
        this.mOutputWidth = r4;
        this.mOutputHeight = r5;
        if (isFBOReuse() == true) goto L26;
        com.ycloud.toolbox.gles.utils.h r6 = this.mTexture;
        if (r6 == null) goto L15;
        r6.d();
        this.mTexture = new com.ycloud.toolbox.gles.utils.h(this.mOutputWidth, this.mOutputHeight);
    L15:
        int r7 = 0;
    L17:
        if (r7 >= 2) goto L28;
        com.ycloud.toolbox.gles.utils.e r8 = this.mFrameBuffers[r7];
        if (r8 == null) goto L21;
        r8.d();
        this.mFrameBuffers[r7] = null;
    L21:
        this.mFrameBuffers[r7] = new com.ycloud.toolbox.gles.utils.e(this.mOutputWidth, this.mOutputHeight);
        r7 = r7 + 1;
        goto L17
    L28:
        return;
    L26:
        return;
    L8:
        if (this.mOutputHeight != r5) goto L10;
        return;
    }

    public void changeTextureTarget(int r2) {
        this.mBaseMvpTextureRenderer.d(r2);
    }

    public void clear() {
        if (this.mFBOReuse == true) goto L14;
        com.ycloud.toolbox.gles.utils.h r0 = this.mTexture;
        if (r0 == null) goto L7;
        r0.d();
        this.mTexture = null;
    L7:
        int r1 = 0;
    L9:
        if (r1 >= 2) goto L14;
        com.ycloud.toolbox.gles.utils.e r3 = this.mFrameBuffers[r1];
        if (r3 == null) goto L13;
        r3.d();
        this.mFrameBuffers[r1] = null;
    L13:
        r1 = r1 + 1;
    L14:
        com.ycloud.toolbox.gles.render.e r2 = this.mBaseMvpTextureRenderer;
        if (r2 == null) goto L17;
        r2.a();
        this.mBaseMvpTextureRenderer = null;
    L17:
        this.mIsInit = false;
        com.ycloud.toolbox.log.c.l("BaseFilter", "destroy");
        clearAction();
    }

    protected void clearAction() {
    }

    public void destroy() {
        clear();
        com.ycloud.gpuimagefilter.utils.n r0 = this.mFilterInfo;
        if (r0 == null) goto L9;
        TreeMap<Integer, com.ycloud.gpuimagefilter.param.c> r1 = r0.i;
        if (r1 == null) goto L7;
        r1.clear();
        this.mFilterInfo.i = null;
    L7:
        this.mFilterInfo = null;
    L9:
        if (this.mContext == null) goto L12;
        this.mContext = null;
        return;
    }

    protected void doOFCallbackMsg(int r1, String r2) {
    }

    protected void drawSquare(int r8, float[] r9, int r10, int r11, int r12, int r13) {
        this.mBaseMvpTextureRenderer.o(r8, r9, r10, r11, r12, r13);
    }

    protected void drawSquare(int r9, float[] r10, int r11, int r12, int r13, int r14, int r15) {
        this.mBaseMvpTextureRenderer.l(r11);
        this.mBaseMvpTextureRenderer.o(r9, r10, r12, r13, r14, r15);
    }

    protected void drawSquare(int r9, float[] r10, int r11, int r12, int r13, int r14, boolean r15) {
        this.mBaseMvpTextureRenderer.p(r9, r10, r11, r12, r13, r14, r15);
    }

    protected void drawTextureToFrameBuffer(YYMediaSample r10, int r11) {
        this.mFrameBuffers[0].a();
        this.mBaseMvpTextureRenderer.o(r11, com.ycloud.toolbox.gles.utils.b.g, r10.mWidth, r10.mHeight, this.mOutputWidth, this.mOutputHeight);
        r10.mTextureId = this.mFrameBuffers[0].g();
        r10.mFrameBufferId = this.mFrameBuffers[0].e();
        this.mFrameBuffers[0].l();
    }

    protected void drawToFrameBuffer(YYMediaSample r10) {
        this.mFrameBuffers[0].a();
        this.mBaseMvpTextureRenderer.o(this.mTexture.f(), com.ycloud.toolbox.gles.utils.b.g, r10.mWidth, r10.mHeight, this.mOutputWidth, this.mOutputHeight);
        r10.mTextureId = this.mFrameBuffers[0].g();
        r10.mFrameBufferId = this.mFrameBuffers[0].e();
        this.mFrameBuffers[0].l();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ycloud.gpuimagefilter.utils.d
    public c duplicate() {
        return null;
    }

    @Override // com.ycloud.gpuimagefilter.utils.d
    public /* bridge */ /* synthetic */ c duplicate() {
        return duplicate();
    }

    public com.ycloud.gpuimagefilter.utils.n getFilterInfo() {
        return this.mFilterInfo;
    }

    public String getFilterName() {
        return "BaseFilter";
    }

    public int getFrameDataRequestMark() {
        return 0;
    }

    protected int getTextureTarget() {
        return this.mBaseMvpTextureRenderer.b();
    }

    public void init(Context r4, int r5, int r6, boolean r7, int r8) {
        this.mContext = r4.getApplicationContext();
        this.mOutputWidth = r5;
        this.mOutputHeight = r6;
        this.mOFContext = r8;
        com.ycloud.toolbox.gles.render.e r9 = new com.ycloud.toolbox.gles.render.e();
        this.mBaseMvpTextureRenderer = r9;
        r9.m(VideoModeUtils.VideoMode.AspectFill);
        if (this.mFBOReuse == true) goto L8;
        this.mTexture = new com.ycloud.toolbox.gles.utils.h(this.mOutputWidth, this.mOutputHeight);
        int r10 = 0;
    L6:
        if (r10 >= 2) goto L8;
        this.mFrameBuffers[r10] = new com.ycloud.toolbox.gles.utils.e(this.mOutputWidth, this.mOutputHeight);
        r10 = r10 + 1;
    L8:
        if (r7 == false) goto L10;
        this.mBaseMvpTextureRenderer.d(36197);
    L10:
        this.mIsInit = true;
        com.ycloud.toolbox.log.c.l("BaseFilter", "init outputWidth=" + r5 + " outputHeight=" + r6 + " isExtTexture" + r7);
    }

    @Override // com.ycloud.gpuimagefilter.utils.d
    public boolean isDupable() {
        return false;
    }

    public boolean isFBOReuse() {
        return this.mFBOReuse;
    }

    public void pause() {
    }

    protected void processSendMessage(long r7) {
        if (r7 >= this.mLastFilterMessagePts) goto L8;
        Iterator<Map.Entry<Long, b>> r0 = this.mCacheFilterMessagesInfo.entrySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().getValue().c = false;
    L8:
        Iterator<Map.Entry<Long, b>> r1 = this.mCacheFilterMessagesInfo.entrySet().iterator();
    L10:
        if (r1.hasNext() == false) goto L16;
        Map.Entry<Long, b> r2 = r1.next();
        long r3 = r2.getKey().longValue();
        if (r7 < r3) goto L10;
        if (r2.getValue().c == true) goto L10;
        com.ycloud.toolbox.log.c.l("BaseFilter", "processSendMessage:" + r2.getValue().b + ", pts:" + r3);
        OrangeFilter.sendMessage(this.mOFContext, this.mFilterId, r2.getValue().b);
        r2.getValue().c = true;
        goto L10
    L16:
        this.mLastFilterMessagePts = r7;
    }

    protected void registerOFCallbackMsg() {
        int r0 = this.mFilterId;
        if (r0 == (-1)) goto L6;
        OrangeFilter.freeMessageCallbackListener(this.mOFContext, r0);
        OrangeFilter.setMessageCallbackListener(this.mOFContext, this.mFilterId, new a(this));
        return;
    }

    public void restart() {
        OrangeFilter.restartEffectAnimation(this.mOFContext, this.mFilterId);
    }

    protected void restoreAction() {
    }

    public void resume() {
    }

    public void setCacheFBO(com.ycloud.toolbox.gles.utils.e[] r2) {
        if (this.mFBOReuse == false) goto L6;
        this.mFrameBuffers = r2;
        return;
    }

    protected void setClearColor(float r2, float r3, float r4, float r5) {
        this.mBaseMvpTextureRenderer.c(r2, r3, r4, r5);
    }

    public void setFilterInfo(com.ycloud.gpuimagefilter.utils.n r6) {
        this.mFilterInfo = r6;
        if (r6 != null) goto L5;
    L24:
        com.ycloud.toolbox.log.c.e("BaseFilter", "setFilterInfo:filterInfo is valid!");
        return;
    L5:
        if (r6.i == null) goto L24;
        updateParams();
        if (this.mFilterInfo.i.isEmpty() == false) goto L10;
        return;
    L10:
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r7 = this.mFilterInfo.i.entrySet().iterator();
    L12:
        if (r7.hasNext() == false) goto L23;
        com.ycloud.gpuimagefilter.param.c r1 = r7.next().getValue();
        com.ycloud.toolbox.log.c.l("BaseFilter", "param type: " + r1.getClass().getSimpleName());
        if ((r1.mOPType & 8) <= 0) goto L12;
        Iterator<Map.Entry<String, Object>> r2 = r1.mPrivateConf.entrySet().iterator();
    L17:
        if (r2.hasNext() == false) goto L12;
        Map.Entry<String, Object> r3 = r2.next();
        if (r3.getKey().equalsIgnoreCase(com.ycloud.gpuimagefilter.utils.p.w) == false) goto L17;
        String r4 = (String) r3.getValue();
        int r5 = this.mFilterId;
        if (r5 <= 0) goto L17;
        OrangeFilter.sendMessage(this.mOFContext, r5, r4);
        goto L17
    }

    public void setFilterUIConf(Map<String, Object> r2) {
        setFilterUIConf(r2, this.mFilterId);
    }

    public void setFilterUIConf(Map<String, Object> r9, int r10) {
        OrangeFilter.OF_EffectInfo r0 = new OrangeFilter.OF_EffectInfo();
        int r1 = OrangeFilter.getEffectInfo(this.mOFContext, r10, r0);
        if (r1 == 0) goto L6;
        com.ycloud.toolbox.log.c.e(this, "setFilterUIConf.OrangeFilter.getEffectInfo error : " + r1 + " filterConfigId = " + r10);
        return;
    L6:
        if (r9 != null) goto L48;
        return;
    L48:
        Iterator<Map.Entry<String, Object>> r11 = r9.entrySet().iterator();     // Catch: Exception -> L45
    L9:
        if (r11.hasNext() == false) goto L58;
        Map.Entry<String, Object> r12 = r11.next();     // Catch: Exception -> L45
        String[] r2 = r12.getKey().split(":");     // Catch: Exception -> L45
        int r3 = r0.filterList[Integer.parseInt(r2[0])];     // Catch: Exception -> L45
        if (r3 <= 0) goto L13;
        OrangeFilter.OF_Param r4 = OrangeFilter.getFilterParamData(this.mOFContext, r3, r2[1]);     // Catch: Exception -> L45
        if (r4 == null) goto L9;
        int r5 = r4.getType();     // Catch: Exception -> L45
        if (r5 == 0) goto L35;
        if (r5 == 1) goto L26;
        if (r5 == 7) goto L23;
    L43:
        OrangeFilter.setFilterParamData(this.mOFContext, r3, r2[1], r4);     // Catch: Exception -> L45
        goto L9
    L23:
        if ((r12.getValue() instanceof String) == false) goto L43;
        ((OrangeFilter.OF_ParamString) r4).val = (String) r12.getValue();     // Catch: Exception -> L45
        goto L43
    L26:
        if ((r12.getValue() instanceof Double) == false) goto L29;
        ((OrangeFilter.OF_Parami) r4).val = (int) ((Double) r12.getValue()).doubleValue();     // Catch: Exception -> L45
        goto L43
    L29:
        if ((r12.getValue() instanceof Float) == false) goto L32;
        ((OrangeFilter.OF_Parami) r4).val = (int) ((Float) r12.getValue()).floatValue();     // Catch: Exception -> L45
        goto L43
    L32:
        if ((r12.getValue() instanceof Integer) == false) goto L43;
        ((OrangeFilter.OF_Parami) r4).val = ((Integer) r12.getValue()).intValue();     // Catch: Exception -> L45
        goto L43
    L35:
        if ((r12.getValue() instanceof Double) == false) goto L38;
        ((OrangeFilter.OF_Paramf) r4).val = (float) ((Double) r12.getValue()).doubleValue();     // Catch: Exception -> L45
        goto L43
    L38:
        if ((r12.getValue() instanceof Integer) == false) goto L41;
        ((OrangeFilter.OF_Paramf) r4).val = ((Integer) r12.getValue()).intValue();     // Catch: Exception -> L45
        goto L43
    L41:
        if ((r12.getValue() instanceof Float) == false) goto L43;
        ((OrangeFilter.OF_Paramf) r4).val = ((Float) r12.getValue()).floatValue();     // Catch: Exception -> L45
        goto L43
    L13:
        com.ycloud.toolbox.log.c.e(this, "setFilterUIConf error, filterid must > 0, but filterid=" + r3);     // Catch: Exception -> L45
        goto L9
    L58:
        return;
    L45:
        e = move-exception;
        com.ycloud.toolbox.log.c.l("BaseFilter", "setFilterUIConf cast: " + e.getMessage());
    }

    protected void setFlipY(boolean r2) {
        this.mBaseMvpTextureRenderer.j(r2);
    }

    public void setFrameBufferReuse(boolean r1) {
        this.mFBOReuse = r1;
    }

    public void setOutputTextures(com.ycloud.toolbox.gles.utils.h r3) {
        if (this.mFBOReuse == false) goto L8;
        if (r3 == null) goto L6;
        com.ycloud.toolbox.log.c.l("BaseFilter", "sample.mTextureId log : BaseFilter setOutputTextures " + r3.f());
    L6:
        this.mTexture = r3;
        return;
    }

    protected void setRotateAngle(float r2) {
        this.mBaseMvpTextureRenderer.l(r2);
    }

    public void setUseForPlayer(boolean r1) {
        this.mUseForPlayer = r1;
    }

    protected void swapTexture(YYMediaSample r3) {
        int r0 = r3.mTextureId;
        r3.mTextureId = this.mTexture.f();
        this.mTexture.h(r0);
    }

    protected void updateParams() {
    }
}
