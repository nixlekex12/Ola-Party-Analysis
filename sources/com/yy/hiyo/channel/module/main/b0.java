package com.yy.hiyo.channel.module.main;

import com.yy.hiyo.channel.cbase.AbsPlugin;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class b0 implements Runnable {

    @NotNull
    private final WeakHashMap<AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>>, Boolean> a;

    public b0(@NotNull WeakHashMap<AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>>, Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "pluginsRef");
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.yy.base.logger.m.l("CurPluginManager", "onFinalExit, run clear plugin size " + this.a.size(), new Object[0]);
        Set<AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>>> r0 = this.a.keySet();     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r0, "pluginsRef.keys");     // Catch: Exception -> L14
        Iterator<T> r1 = r0.iterator();     // Catch: Exception -> L14
    L5:
        if (r1.hasNext() == false) goto L12;
        com.yy.hiyo.channel.cbase.context.c r2 = ((AbsPlugin) r1.next()).r();     // Catch: Exception -> L14
        if ((r2 instanceof com.yy.hiyo.channel.cbase.context.c) == true) goto L10;
        r2 = null;
    L10:
        if (r2 == null) goto L5;
        r2.MC();     // Catch: Exception -> L14
        goto L5
    L12:
        this.a.clear();     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        com.yy.base.logger.m.c("CurPluginManager", "clearContextPresenter", e, new Object[0]);
    }
}
