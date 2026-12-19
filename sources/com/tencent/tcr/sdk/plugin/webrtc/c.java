package com.tencent.tcr.sdk.plugin.webrtc;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import org.twebrtc.NativeLibraryLoader;

/* JADX INFO: loaded from: classes4.dex */
public class c implements NativeLibraryLoader {
    public final String a;

    public c(String r1) {
        this.a = r1;
    }

    @Override // org.twebrtc.NativeLibraryLoader
    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public boolean load(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L7;
        String r7 = "load() lib=null";
    L5:
        com.tencent.component.utils.d.b("LibLoader", r7);
        return false;
    L7:
        String r0 = this.a + "/lib" + r6 + ".so";
        com.tencent.component.utils.d.a("LibLoader", "Loading lib: " + r0);     // Catch: UnsatisfiedLinkError -> L11
        com.yy.hiyo.aab.aop.a.c(r0);     // Catch: UnsatisfiedLinkError -> L11
        return true;
    L11:
        e = move-exception;
        r7 = "Failed to load native library: " + r6 + " " + e;
        goto L5
    }
}
