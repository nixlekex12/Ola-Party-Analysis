package com.yy.hiyo.channel.module.endpage.utils;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final boolean b() {
        return true;
    }

    private final boolean f(ChannelPluginData r2) {
        if (Intrinsics.c(r2.getPluginId(), "radio") == true) goto L7;
        return false;
    L7:
        return b();
    }

    private final boolean g(ChannelPluginData r3) {
        if (Intrinsics.c(r3.getPluginId(), "radio") == false) goto L5;
        return true;
    L5:
        if (Intrinsics.c(r3.getPluginId(), "ktv") == false) goto L7;
        return true;
    L7:
        if (Intrinsics.c(r3.getPluginId(), "pickme") == false) goto L9;
        return true;
    L9:
        if (Intrinsics.c(r3.getPluginId(), "micup") == false) goto L11;
        return true;
    L11:
        if (Intrinsics.c(r3.getPluginId(), "chat") == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final boolean a() {
        return false;
    }

    public final boolean c(@Nullable ChannelPluginData r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        if (Intrinsics.c(r3.getPluginId(), "radio") == true) goto L7;
        return false;
    L7:
        if (a.a() == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final boolean d(@NotNull ChannelPluginData r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (CommonExtensionsKt.k(r2.getPluginId()) == false) goto L6;
        String r4 = r2.getPluginId();
        Intrinsics.checkNotNullExpressionValue(r4, "data.pluginId");
        return e(r4, r3);
    L6:
        return false;
    }

    public final boolean e(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "pluginId");
        if (Intrinsics.c(r4, "radio") == false) goto L6;
        return true;
    L6:
        if (r5 <= 60000) goto L8;
        return true;
    L8:
        return false;
    }

    public final boolean h(@NotNull ChannelPluginData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (f(r2) == true) goto L5;
    L7:
        return false;
    L5:
        if (g(r2) == false) goto L7;
        return true;
    }
}
