package com.ycloud.toolbox.camera;

import android.content.Context;
import com.ycloud.api.common.g;
import com.ycloud.common.d;
import com.ycloud.toolbox.camera.core.e;
import com.ycloud.toolbox.log.c;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static boolean a;

    static {
    }

    public static com.ycloud.toolbox.camera.core.a a() {
        if (b() == false) goto L5;
        a = true;
        com.ycloud.toolbox.camera.core.a r0 = new e(d.d().a());
        String r2 = "choose camera2..................";
    L6:
        c.l("[camera]", r2);
        return r0;
    L5:
        a = false;
        r0 = new com.ycloud.toolbox.camera.core.c();
        r2 = "choose camera1..................";
        goto L6
    }

    public static boolean b() {
        if (g.g() == false) goto L5;
        return true;
    L5:
        return false;
    }

    public static void c(Context r1) {
        if (b() == true) goto L5;
        return;
    L5:
        if (com.ycloud.toolbox.camera.utils.b.b(r1, d.d().a()) == true) goto L9;
        g.h(false);
        return;
    }
}
