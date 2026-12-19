package com.ycloud.toolbox.gles;

import com.ycloud.toolbox.gles.core.f;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    f a();

    void makeCurrent();

    void release();

    void setPresentationTime(long r1);

    boolean swapBuffers();
}
