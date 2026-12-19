package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.graphics.Bitmap;
import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public class o extends c {
    private Bitmap a;
    private com.ycloud.api.process.c b;
    private String c;
    private int d;

    public o() {
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        super.destroy();
        this.a = null;
        com.ycloud.toolbox.log.c.l("ImageViewFilter", "destroy");
        this.b = null;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r1, int r2, int r3, boolean r4, int r5) {
        super.init(r1, r2, r3, r4, r5);
    }

    public void p(int r1) {
        this.d = r1;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r5, Object r6) {
        com.ycloud.toolbox.gles.utils.d.a("SquareFilter processMediaSample start");
        if (this.b == null) goto L21;
        Bitmap r7 = this.a;
        if (r7 != null) goto L7;
    L9:
        Bitmap r8 = this.a;
        if (r8 != null) goto L12;
    L11:
        this.a = Bitmap.createBitmap(r5.mWidth, r5.mHeight, Bitmap.Config.ARGB_8888);
    L20:
        com.ycloud.toolbox.gles.utils.a.e(this.a, r5.mTextureId, r5.mWidth, r5.mHeight, r5.mPreMultiplyAlpha);
        com.ycloud.toolbox.gles.utils.d.a("processMediaSample SquareFilter end");
        this.b.a(this.a, this.c, this.d);
        goto L21
    L12:
        if (r8 == null) goto L20;
        if (r8.getHeight() != r5.mHeight) goto L18;
        if (this.a.getWidth() == r5.mWidth) goto L20;
    L18:
        if (this.a.isRecycled() == true) goto L11;
        this.a.recycle();
        goto L11
    L7:
        if (r7.isRecycled() == false) goto L9;
        return true;
    L21:
        return true;
    }

    public void q(String r1) {
        this.c = r1;
    }

    public void r(com.ycloud.api.process.c r1) {
        this.b = r1;
    }
}
