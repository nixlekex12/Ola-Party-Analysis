package com.yy.hiyo.game.kvomodule;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    @SerializedName("game_show_size")
    public int a;

    @SerializedName("pk_game_size")
    public int b;

    @SerializedName("pk_play_count")
    public int c;

    @SerializedName("single_game_total_play_times")
    public long d;

    @SerializedName("enable_size")
    public int e;

    public a() {
    }

    public boolean a() {
        int r0 = this.a;
        if (r0 < 0) goto L12;
        int r1 = this.b;
        if (r1 < 0) goto L12;
        if (this.c < 0) goto L12;
        if (this.d < 0) goto L12;
        if (r0 < r1) goto L12;
        return true;
    L12:
        return false;
    }

    public String toString() {
        return "FavorGameData{gameSize=" + this.a + ", pkGameSize=" + this.b + ", pkPlayCount=" + this.c + ", singleGameTotalPlayTime=" + this.d + ", enableSize=" + this.e + '}';
    }
}
