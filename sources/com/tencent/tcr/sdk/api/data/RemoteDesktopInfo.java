package com.tencent.tcr.sdk.api.data;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class RemoteDesktopInfo {

    @Deprecated
    public int mAppWindowLeftOffset;

    @Deprecated
    public int mAppWindowTopOffset;
    public boolean mCursorShowing;

    @Deprecated
    public int mScreenHeight;

    @Deprecated
    public int mScreenWidth;

    public RemoteDesktopInfo(boolean r1, int r2, int r3, int r4, int r5) {
        this.mCursorShowing = r1;
        this.mAppWindowLeftOffset = r2;
        this.mAppWindowTopOffset = r3;
        this.mScreenWidth = r4;
        this.mScreenHeight = r5;
    }

    @NonNull
    public String toString() {
        return "RemoteDesktopInfo{mCursorShowing=" + this.mCursorShowing + ", mAppWindowLeftOffset=" + this.mAppWindowLeftOffset + ", mAppWindowTopOffset=" + this.mAppWindowTopOffset + ", mScreenWidth=" + this.mScreenWidth + ", mScreenHeight=" + this.mScreenHeight + '}';
    }
}
