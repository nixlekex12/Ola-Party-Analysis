package pl.droidsonroids.gif;

import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* JADX INFO: loaded from: classes12.dex */
class l implements TextureView.SurfaceTextureListener {
    private final GifTextureView.b a;

    l(GifTextureView.b r1) {
        this.a = r1;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r1, int r2, int r3) {
        Surface r4 = new Surface(r1);
        Canvas r5 = r4.lockCanvas(null);
        this.a.a(r5);
        r4.unlockCanvasAndPost(r5);
        r4.release();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r1) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r1) {
    }
}
