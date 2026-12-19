package com.yy.hiyo.videorecord.video.common;

import android.content.Context;
import com.yy.transvod.player.PlayerOptions;
import com.yy.transvod.player.VodPlayer;

/* JADX INFO: loaded from: classes9.dex */
public class a extends VodPlayer {
    private boolean a;

    public a(Context r1, PlayerOptions r2) {
        super(r1, r2);
    }

    public boolean a() {
        return this.a;
    }

    @Override // com.yy.transvod.player.VodPlayer
    public void release() {
        super.release();
        this.a = true;
    }

    @Override // com.yy.transvod.player.VodPlayer
    public int start() {
        int r0 = super.start();
        this.a = false;
        return r0;
    }
}
