package org.cocos2dx.lib.lua;

import android.content.Context;
import android.graphics.Typeface;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.cocos2dx.lib.Cocos2dxUtils;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxTypefaces {
    private static final Map<String, Typeface> sTypefaceCache = null;

    static {
        sTypefaceCache = new HashMap();
    }

    public Cocos2dxTypefaces() {
    }

    public static synchronized Typeface get(Context r4, String r5) {
        monitor-enter(Cocos2dxTypefaces.class);
        Map<String, Typeface> r1 = sTypefaceCache;     // Catch: Throwable -> L19
        if (r1.containsKey(r5) == true) goto L16;
        Typeface r2 = null;
        if (r5.startsWith("@pack") == false) goto L12;
        File r6 = Cocos2dxUtils.newCacheFile(r4, Cocos2dxUtils.getFileNameFromPath(r5));     // Catch: Throwable -> L19
        if (Cocos2dxHelper.nativeUnzipLZ4File(r5, r6.getAbsolutePath()) == false) goto L15;
        r2 = Typeface.createFromFile(r6.getAbsolutePath());     // Catch: Throwable -> L19
    L15:
        r1.put(r5, r2);     // Catch: Throwable -> L19
        goto L16
    L12:
        if (r5.startsWith("/") == false) goto L14;
        r2 = Typeface.createFromFile(r5);     // Catch: Throwable -> L19
        goto L15
    L14:
        r2 = Typeface.createFromAsset(r4.getAssets(), r5);     // Catch: Throwable -> L19
    L16:
        Typeface r7 = r1.get(r5);     // Catch: Throwable -> L19
        monitor-exit(Cocos2dxTypefaces.class);
        return r7;
    L19:
        th = move-exception;
        throw th;
    }
}
