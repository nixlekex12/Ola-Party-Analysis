package com.thunder.livesdk;

import android.graphics.Bitmap;
import com.thunder.livesdk.video.ThunderMultiVideoViewCoordinate;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderMultiVideoViewParam {
    public Bitmap mBgBitmap;

    @Deprecated
    public com.yy.videoplayer.videoview.a mBgPosition;
    public ThunderMultiVideoViewCoordinate mBgViewPosition;

    @Deprecated
    public ArrayList<com.yy.videoplayer.videoview.a> mVideoPositions;
    public ArrayList<ThunderMultiVideoViewCoordinate> mVideoViewPositions;
    public Object mView;
    public int mViewId;

    public ThunderMultiVideoViewParam() {
        this.mViewId = -1;
    }

    public ThunderMultiVideoViewParam(int r1, Object r2, Bitmap r3, ArrayList<ThunderMultiVideoViewCoordinate> r4, ThunderMultiVideoViewCoordinate r5) {
        this.mViewId = r1;
        this.mView = r2;
        this.mBgBitmap = r3;
        this.mVideoViewPositions = r4;
        this.mBgViewPosition = r5;
    }

    public ThunderMultiVideoViewParam(Bitmap r2, ArrayList<ThunderMultiVideoViewCoordinate> r3, ThunderMultiVideoViewCoordinate r4) {
        this.mViewId = -1;
        this.mBgBitmap = r2;
        this.mVideoViewPositions = r3;
        this.mBgViewPosition = r4;
    }

    @Deprecated
    public ThunderMultiVideoViewParam(ArrayList<com.yy.videoplayer.videoview.a> r2, com.yy.videoplayer.videoview.a r3, Bitmap r4) {
        this.mViewId = -1;
        this.mVideoPositions = r2;
        this.mBgPosition = r3;
        this.mBgBitmap = r4;
    }

    @Deprecated
    public ThunderMultiVideoViewParam(ArrayList<com.yy.videoplayer.videoview.a> r1, com.yy.videoplayer.videoview.a r2, Bitmap r3, int r4, Object r5) {
        this.mVideoPositions = r1;
        this.mBgPosition = r2;
        this.mBgBitmap = r3;
        this.mViewId = r4;
        this.mView = r5;
    }

    public String toString() {
        String r0 = "" + this.mViewId + "," + this.mView;
        StringBuilder r2 = new StringBuilder();
        r2.append(r0);
        r2.append(" bg:[");
        r2.append(this.mBgBitmap);
        r2.append(",");
        ThunderMultiVideoViewCoordinate r1 = this.mBgViewPosition;
        if (r1 != null) goto L5;
        String r3 = "null";
    L6:
        r2.append(r3);
        r2.append("],");
        String r4 = r2.toString();
        ArrayList<ThunderMultiVideoViewCoordinate> r5 = this.mVideoViewPositions;
        if (r5 != null) goto L9;
        return r4;
    L9:
        if (r5.size() == 0) goto L18;
        String r6 = r4 + "[";
        Iterator<ThunderMultiVideoViewCoordinate> r7 = this.mVideoViewPositions.iterator();
    L12:
        if (r7.hasNext() == false) goto L15;
        r6 = r6 + r7.next().toString() + ",";
        goto L12
    L15:
        return r6 + "]";
    L18:
        return r4;
    L5:
        r3 = r1.toString();
        goto L6
    }
}
