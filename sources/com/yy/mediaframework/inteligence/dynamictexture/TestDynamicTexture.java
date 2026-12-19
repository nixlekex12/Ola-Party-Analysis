package com.yy.mediaframework.inteligence.dynamictexture;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes9.dex */
public class TestDynamicTexture extends AbstractDynamicTexture {
    private Bitmap bitmap;
    private int frameCount;
    private int[] textureIds;
    private int textureIndex;

    public TestDynamicTexture(Context r5, int r6) {
        this.textureIds = new int[15];
        int r1 = 0;
    L3:
        int[] r2 = this.textureIds;
        if (r1 >= r2.length) goto L6;
        r2[r1] = -1;
        r1 = r1 + 1;
        goto L3
    L6:
        this.frameCount = 0;
        this.textureIndex = 0;
        BitmapFactory.Options r3 = new BitmapFactory.Options();
        r3.inScaled = false;
        this.bitmap = BitmapFactory.decodeResource(r5.getResources(), r6, r3);
    }

    @Override // com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture
    public int getDynamicTextureId() {
        return this.textureIds[this.textureIndex];
    }

    @Override // com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture
    public void onDoFrame() {
        int r0 = this.frameCount;
        this.frameCount = r0 + 1;
        int[] r1 = this.textureIds;
        int r2 = r0 % r1.length;
        this.textureIndex = r2;
        if (r1[r2] >= 0) goto L6;
        r1[r2] = createTexture(this.bitmap, 720, 1280, (r2 * 1.0f) / r1.length, 0.4f);
        return;
    }

    @Override // com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture
    public void onRelease() {
        int r0 = 0;
        this.frameCount = 0;
        this.textureIndex = 0;
    L3:
        int[] r1 = this.textureIds;
        if (r0 >= r1.length) goto L6;
        r1[r0] = -1;
        r0 = r0 + 1;
        goto L3
    }
}
