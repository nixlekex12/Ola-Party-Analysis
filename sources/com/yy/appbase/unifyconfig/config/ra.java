package com.yy.appbase.unifyconfig.config;

/* JADX INFO: loaded from: classes5.dex */
public class ra {
    public static final boolean a(String r3) {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return false;
    L5:
        return com.yy.base.utils.d1.o("env_scene_pressure_test").contains(":" + r3);
    }
}
