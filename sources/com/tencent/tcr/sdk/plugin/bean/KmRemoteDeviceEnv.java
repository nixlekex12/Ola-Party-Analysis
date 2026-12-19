package com.tencent.tcr.sdk.plugin.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class KmRemoteDeviceEnv implements ICheckable {

    @SerializedName("cpu_usage")
    public String cpu;

    @SerializedName("cursor_showing")
    public boolean cursorShowing;

    @SerializedName("gpu_usage")
    public String gpu;

    @SerializedName("screen_height")
    public int height;

    @SerializedName("screen_left")
    public int left;

    @SerializedName("millisecond")
    public long millisecond;

    @SerializedName("orientation")
    public int orientation;

    @SerializedName("screen_top")
    public int top;

    @SerializedName("screen_width")
    public int width;

    public KmRemoteDeviceEnv() {
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L9;
        return false;
    L9:
        if (getClass() == r7.getClass()) goto L11;
        return false;
    L11:
        KmRemoteDeviceEnv r8 = (KmRemoteDeviceEnv) r7;
        if (this.width == r8.width) goto L15;
        return false;
    L15:
        if (this.height == r8.height) goto L18;
        return false;
    L18:
        if (this.left == r8.left) goto L21;
        return false;
    L21:
        if (this.top == r8.top) goto L23;
        return false;
    L23:
        String r2 = this.cpu;
        if (r2 != null) goto L29;
        if (r8.cpu == null) goto L31;
        return false;
    L31:
        String r3 = this.gpu;
        if (r3 != null) goto L37;
        if (r8.gpu == null) goto L40;
        return false;
    L40:
        if (this.cursorShowing == r8.cursorShowing) goto L43;
        return false;
    L43:
        if (this.millisecond == r8.millisecond) goto L45;
        return false;
    L45:
        return true;
    L37:
        if (r3.equals(r8.gpu) == true) goto L40;
        return false;
    L29:
        if (r2.equals(r8.cpu) == true) goto L31;
        return false;
    }

    @Override // com.tencent.tcr.sdk.plugin.bean.ICheckable
    public boolean isValid() {
        if (this.width > 0) goto L5;
    L11:
        return false;
    L5:
        if (this.height <= 0) goto L11;
        if (TextUtils.isEmpty(this.cpu) == true) goto L11;
        if (TextUtils.isEmpty(this.gpu) == true) goto L11;
        return true;
    }

    public String toString() {
        return "KmPcEnv{width=" + this.width + ", height=" + this.height + ", left=" + this.left + ", top=" + this.top + ", cpu='" + this.cpu + "', gpu='" + this.gpu + "', cursorShowing=" + this.cursorShowing + ", millisecond=" + this.millisecond + ", orientation=" + this.orientation + '}';
    }
}
