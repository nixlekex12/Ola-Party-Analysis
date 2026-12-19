package org.libjpegturbo.turbojpeg;

import android.util.Log;
import com.yy.hiyo.aab.aop.a;

/* JADX INFO: loaded from: classes12.dex */
final class TJLoader {
    TJLoader() {
    }

    static void load() {
        a.d("mfjpegturbo");     // Catch: UnsatisfiedLinkError -> L5
        Log.i("TJLoader", " loadLibrary mfjpegturbo success.");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        Log.e("TJLoader", " loadLibrary mfjpegturbo Exception: " + e.getMessage());
    }
}
