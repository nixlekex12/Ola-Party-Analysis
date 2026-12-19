package com.yy.hiyo.videorecord.screenrecord;

import android.view.TextureView;
import com.yy.base.g;
import com.yy.hiyo.videorecord.l;
import com.yy.transvod.player.DataSource;
import com.yy.transvod.player.OnPlayerErrorListener;
import com.yy.transvod.player.OnPlayerStateUpdateListener;
import com.yy.transvod.player.PlayerOptions;
import com.yy.transvod.player.VodPlayer;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class a implements l, OnPlayerStateUpdateListener, OnPlayerErrorListener {
    private VodPlayer a;
    private l.b b;
    private l.a c;

    public a() {
        PlayerOptions r0 = new PlayerOptions();
        r0.videoCodec = 1;
        r0.audioCodec = 0;
        r0.videoSeekMode = 0;
        this.a = new VodPlayer(g.b, r0);
    }

    @Override // com.yy.hiyo.videorecord.l
    public void a(File r5) {
        this.a.setVolume(0);
        this.a.setDataSource(new DataSource(r5.getAbsolutePath(), 2));
        this.a.setOnPlayerErrorListener(this);
        this.a.setNumberOfLoops(-1);
        this.a.setDisplayMode(2);
        this.a.start();
        this.a.setVolume(0);
        this.a.setOnPlayerStateUpdateListener(this);
    }

    @Override // com.yy.hiyo.videorecord.l
    public void b(l.a r2) {
        this.c = r2;
        if (r2 != null) goto L6;
        this.a.setOnPlayerErrorListener(null);
        return;
    }

    @Override // com.yy.hiyo.videorecord.l
    public void c(l.b r2) {
        this.b = r2;
        if (r2 != null) goto L6;
        this.a.setOnPlayerStateUpdateListener(null);
        return;
    }

    @Override // com.yy.hiyo.videorecord.l
    public TextureView getVideoView() {
        return (TextureView) this.a.getPlayerView();
    }

    @Override // com.yy.transvod.player.OnPlayerErrorListener
    public void onPlayerError(VodPlayer r1, String r2, int r3, int r4) {
        l.a r5 = this.c;
        if (r5 == null) goto L6;
        r5.e(r3, r4);
        return;
    }

    @Override // com.yy.transvod.player.OnPlayerStateUpdateListener
    public void onPlayerStateUpdate(VodPlayer r2, int r3, int r4) {
        this.a.setVolume(0);
        l.b r5 = this.b;
        if (r5 == null) goto L6;
        r5.a(r3, r4);
        return;
    }

    @Override // com.yy.hiyo.videorecord.l
    public void release() {
        this.a.release();
    }
}
