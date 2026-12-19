package org.cocos2dx.lib.common.gl;

/* JADX INFO: loaded from: classes12.dex */
public class SimpleEGLConfigChooser extends ComponentSizeChooser {
    public SimpleEGLConfigChooser(boolean r8) {
        if (r8 == false) goto L4;
        int r5 = 16;
    L5:
        super(8, 8, 8, 0, r5, 0);
        return;
    L4:
        r5 = 0;
        goto L5
    }
}
