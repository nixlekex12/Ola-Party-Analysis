package com.metabolt.impl;

import com.metabolt.MetaBoltTypes;

/* JADX INFO: loaded from: classes4.dex */
public class MTBFaceShapeVideoData extends MetaBoltTypes.MTBFaceShapeData {
    public boolean isHorizontalFlip;
    public int rotation;
    public MetaBoltTypes.MTBVideoFrame videoFrame;

    public MTBFaceShapeVideoData(MetaBoltTypes.MTBVideoFrame r1, boolean r2, int r3) {
        this.videoFrame = r1;
        this.isHorizontalFlip = r2;
        this.rotation = r3;
    }
}
