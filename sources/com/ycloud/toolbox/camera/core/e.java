package com.ycloud.toolbox.camera.core;

import android.graphics.SurfaceTexture;
import com.ycloud.api.config.TakePictureConfig;
import com.ycloud.api.config.TakePictureParam;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class e extends a {
    private int f;

    public e(int r1) {
        this.f = r1;
    }

    @Override // com.ycloud.toolbox.camera.core.a
    public b e() {
        int r0 = this.b.getValue();
        b r1 = this.a.get(Integer.valueOf(r0));
        if (r1 != null) goto L14;
        ConcurrentHashMap<Integer, b> r2 = this.a;
        monitor-enter(r2);
        r1 = this.a.get(Integer.valueOf(r0));     // Catch: Throwable -> L11
        if (r1 != null) goto L9;
        r1 = new f(this.d, this.b, this, this.f);     // Catch: Throwable -> L11
        this.a.put(Integer.valueOf(r0), r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r2);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L14:
        return r1;
    }

    @Override // com.ycloud.toolbox.camera.core.a
    public void s(TakePictureConfig r2) {
        e().v(r2);
    }

    @Override // com.ycloud.toolbox.camera.core.a
    public void v(SurfaceTexture r2) {
        e().x(r2);
    }

    @Override // com.ycloud.toolbox.camera.core.a
    public void z(TakePictureParam r2) {
        e().y(r2);
    }
}
