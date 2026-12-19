package org.twebrtc;

import android.content.Context;
import android.graphics.Matrix;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class e {
    public static VideoFrame.TextureBuffer a(TextureBufferImpl r2, boolean r3, int r4) {
        Matrix r0 = new Matrix();
        r0.preTranslate(0.5f, 0.5f);
        if (r3 == false) goto L5;
        r0.preScale(-1.0f, 1.0f);
    L5:
        r0.preRotate(r4);
        r0.preTranslate(-0.5f, -0.5f);
        return r2.applyTransformMatrix(r0, r2.getWidth(), r2.getHeight());
    }

    public static int b(Context r1) {
        int r2 = ((WindowManager) r1.getSystemService("window")).getDefaultDisplay().getRotation();
        if (r2 != 1) goto L5;
        return 90;
    L5:
        if (r2 != 2) goto L7;
        return 180;
    L7:
        if (r2 == 3) goto L10;
        return 0;
    L10:
        return 270;
    }
}
