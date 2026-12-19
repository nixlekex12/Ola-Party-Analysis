package com.yy.hiyo.mixmodule.oss.ibigboss;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class OssSupportFormatBean {

    @SerializedName("ali")
    public ArrayList<String> mAliOssSupportFormat;

    @SerializedName("google")
    public ArrayList<String> mGoogleOssSupportFormat;

    public OssSupportFormatBean() {
        this.mAliOssSupportFormat = new ArrayList(0);
        this.mGoogleOssSupportFormat = new ArrayList(0);
    }
}
