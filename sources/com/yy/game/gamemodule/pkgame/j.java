package com.yy.game.gamemodule.pkgame;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ PkGamePlayer a;

    public /* synthetic */ j(PkGamePlayer r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PkGamePlayer.FR(this.a);
    }
}
