package com.yy.game.module.jscallappmodule.model;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SingleGameBestScoreReq {

    @SerializedName("gameIds")
    public List<String> gameIds;

    public SingleGameBestScoreReq() {
    }
}
