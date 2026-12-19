package com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery;

import com.opensource.svgaplayer.z;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements com.yy.framework.core.ui.svga.a {
    final /* synthetic */ GameResultGalleryLayout a;

    b(GameResultGalleryLayout r1) {
        this.a = r1;
    }

    @Override // com.yy.framework.core.ui.svga.a
    public void onFailed(@Nullable Exception r1) {
    }

    @Override // com.yy.framework.core.ui.svga.a
    public void onFinished(@Nullable z r2) {
        this.a.getBinding().d.setVideoItem(r2);
        this.a.getBinding().d.A();
    }
}
