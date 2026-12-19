package com.yy.videoplayer.view;

import com.yy.videoplayer.decoder.VideoConstant;
import com.yy.videoplayer.decoder.VideoSizeUtils;
import com.yy.videoplayer.render.YMFImageBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    public YMFImageBuffer a;
    public e b;
    public e c;
    public e d;
    public VideoSizeUtils.Size e;
    public VideoConstant.ScaleMode f;
    public VideoConstant.VideoViewMode g;
    public VideoConstant.MirrorMode h;
    public long i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;

    public d() {
        this.b = new e();
        this.c = new e();
        this.d = new e();
        this.e = new VideoSizeUtils.Size();
        this.f = VideoConstant.ScaleMode.AspectFit;
        this.g = VideoConstant.VideoViewMode.SingeMode;
        this.h = VideoConstant.MirrorMode.Disabled;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = false;
        this.o = false;
    }

    public String toString() {
        return ("" + this.g + ":") + this.i + "," + this.l + "," + this.m + ":" + this.c.toString();
    }
}
