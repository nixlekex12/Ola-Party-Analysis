package com.yy.base.image.compress;

import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public interface h {
    void a(File r1);

    void b(CopyOnWriteArrayList<a> r1);

    void onError(Throwable r1);

    void onStart();
}
