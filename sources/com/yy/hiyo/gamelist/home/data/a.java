package com.yy.hiyo.gamelist.home.data;

import android.view.View;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements com.yy.hiyo.gamelist.base.bean.d {

    @SerializedName("gid")
    protected String a;

    @SerializedName("name")
    private String b;

    @SerializedName("desc")
    private String c;

    @SerializedName("iconUrl")
    private String d;

    @SerializedName("bannerImgUrl")
    private String f;

    @SerializedName("bannerImgColor")
    private String g;

    @SerializedName("fixing")
    private boolean h;

    @SerializedName("full")
    private boolean i;

    @SerializedName("offline")
    private boolean j;

    @SerializedName("grayEnable")
    private boolean k;

    @SerializedName("minSupportApp")
    private int l;

    @SerializedName("showForRandRoom")
    private boolean m;
    private int n;
    private int o;

    public a() {
        this.o = -1;
    }

    @Override // com.yy.hiyo.gamelist.base.bean.d
    public String getId() {
        return this.a;
    }

    @Override // com.yy.hiyo.gamelist.base.bean.d
    public int getItemType() {
        return this.n;
    }

    @Override // com.yy.hiyo.gamelist.base.bean.d
    public /* synthetic */ View getItemView() {
        return com.yy.hiyo.gamelist.base.bean.c.a(this);
    }
}
