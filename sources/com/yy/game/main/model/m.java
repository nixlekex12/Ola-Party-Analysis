package com.yy.game.main.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class m {

    @SerializedName("catName")
    private String a;

    @SerializedName("gameIds")
    private List<String> b;

    @SerializedName("isOutter")
    private Boolean c;

    @SerializedName("catGameType")
    private int d;

    public int a() {
        return this.d;
    }

    public String b() {
        return this.a;
    }

    public List<String> c() {
        return this.b;
    }

    public Boolean d() {
        return Boolean.valueOf(Boolean.TRUE.equals(this.c));
    }
}
