package com.yy.hiyo.channel.module.recommend;

import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class GlobalVHManager {

    @NotNull
    public static final GlobalVHManager a = null;

    static {
        a = new GlobalVHManager();
    }

    private GlobalVHManager() {
    }

    public final void a() {
        com.yy.appbase.common.vh.a r0 = com.yy.appbase.common.vh.a.a;
        r0.b("recommend", z.b(com.yy.appbase.recommend.bean.d.class), new com.yy.appbase.common.vh.b(GlobalVHManager$init$1.INSTANCE));
        r0.b("recommend", z.b(com.yy.appbase.recommend.bean.a.class), new com.yy.appbase.common.vh.b(GlobalVHManager$init$2.INSTANCE));
    }
}
