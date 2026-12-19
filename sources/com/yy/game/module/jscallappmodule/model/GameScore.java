package com.yy.game.module.jscallappmodule.model;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GameScore {

    @SerializedName("gameId")
    public String gameId;

    @SerializedName("score")
    public int score;

    public GameScore() {
    }
}
