package com.tencent.tcr.sdk.plugin.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class SdkConfig {

    @SerializedName("software_decoding")
    public SoftwareDecoding softwareDecoding;

    public SdkConfig() {
    }

    @NonNull
    public String toString() {
        return "SdkConfig{+ softwareDecoding=" + this.softwareDecoding + '}';
    }
}
