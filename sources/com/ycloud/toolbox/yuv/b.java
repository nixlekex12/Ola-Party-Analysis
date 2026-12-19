package com.ycloud.toolbox.yuv;

import com.ycloud.ymrmodel.ImageBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class b extends ImageBuffer {
    public long a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public String f;

    public b() {
    }

    @Override // com.ycloud.ymrmodel.ImageBuffer
    public int imageSize() {
        return ((this.mWidth * this.mHeight) * 3) / 2;
    }
}
