package com.yy.hiyo.videorecord;

import android.view.TextureView;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public interface l {

    public interface a {
        void e(int r1, int r2);
    }

    public interface b {
        void a(int r1, int r2);
    }

    void a(File r1);

    void b(a r1);

    void c(b r1);

    TextureView getVideoView();

    void release();
}
