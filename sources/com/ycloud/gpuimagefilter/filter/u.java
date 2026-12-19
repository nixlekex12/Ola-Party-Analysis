package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class u extends c {
    private boolean a;
    OrangeFilter.OF_Texture[] b;
    OrangeFilter.OF_Texture[] c;

    public u() {
    }

    private boolean p(String r6) {
        if (r6 == null) goto L16;
        int r0 = r6.lastIndexOf("/");
        if (r0 >= 0) goto L8;
        String r7 = "OFStretchFilter param is invalid:" + r6 + ",just return!!!";
    L6:
        com.ycloud.toolbox.log.c.e("OFBlurFilter", r7);
        return false;
    L8:
        String r1 = r6.substring(0, r0);
        int r4 = this.mFilterId;
        if ((-1) != r4) goto L13;
        int r8 = OrangeFilter.createEffectFromFile(this.mOFContext, r6, r1);
        this.mFilterId = r8;
        if (r8 > 0) goto L17;
        r7 = "createEffectFromFile failed.just return";
        goto L6
    L17:
        return true;
    L13:
        OrangeFilter.updateEffectFromFile(this.mOFContext, r4, r6, r1);
        return true;
    L16:
        return true;
    }

    private void q(float r7) {
        if (r7 <= 0.0f) goto L10;
        int r0 = this.mOutputWidth;
        int r1 = this.mOutputHeight;
        if (r0 < r1) goto L7;
        this.mOutputHeight = (int) (r0 / r7);
    L8:
        super.clear();
        init(this.mContext, this.mOutputWidth, this.mOutputHeight, false, this.mOFContext);
        return;
    L7:
        this.mOutputWidth = (int) (r1 * r7);
        goto L8
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        int r0 = this.mFilterId;
        if (r0 == (-1)) goto L5;
        OrangeFilter.destroyEffect(this.mOFContext, r0);
        this.mFilterId = -1;
    L5:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("OFBlurFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "OFBlurFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        this.b = new OrangeFilter.OF_Texture[]{new OrangeFilter.OF_Texture()};
        this.c = new OrangeFilter.OF_Texture[]{new OrangeFilter.OF_Texture()};
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("OFBlurFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r4, Object r5) {
        if (this.a == false) goto L5;
        OrangeFilter.OF_Texture r6 = this.b[0];
        r6.format = 3553;
        r6.width = r4.mWidth;
        r6.height = r4.mHeight;
        r6.target = 3553;
        r6.textureID = r4.mTextureId;
        OrangeFilter.OF_Texture r7 = this.c[0];
        r7.format = 3553;
        r7.width = this.mOutputWidth;
        r7.height = this.mOutputHeight;
        r7.target = 3553;
        r7.textureID = this.mTexture.f();
        OrangeFilter.applyFrame(this.mOFContext, this.mFilterId, this.b, this.c);
        r4.mWidth = this.mOutputWidth;
        r4.mHeight = this.mOutputHeight;
        super.drawToFrameBuffer(r4);
    L5:
        deliverToDownStream(r4);
        return true;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    protected void updateParams() {
        Iterator<Map.Entry<Integer, com.ycloud.gpuimagefilter.param.c>> r0 = this.mFilterInfo.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        com.ycloud.gpuimagefilter.param.e r1 = (com.ycloud.gpuimagefilter.param.e) r0.next().getValue();
        if (p(r1.a) == false) goto L8;
        q(r1.b);
        boolean r2 = true;
    L9:
        this.a = r2;
        goto L4
    L8:
        r2 = false;
        goto L9
    }
}
