package com.yy.hiyo.mixmodule.base.whatsappsticker.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class Sticker {

    @SerializedName("download_url")
    public String downloadUrl;

    @SerializedName("image_file")
    public String imageFile;

    public Sticker() {
    }

    public Sticker(String r1, String r2) {
        this.imageFile = r1;
        this.downloadUrl = r2;
    }

    public String toString() {
        return "Sticker{image_file='" + this.imageFile + "', download_url='" + this.downloadUrl + "'}";
    }
}
