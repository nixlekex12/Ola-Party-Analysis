package com.hiyo.engine.game;

import android.content.res.AssetManager;
import com.hiyo.gamebase.d;
import com.hiyo.gamebase.log.ILogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final HashMap<EngineType, d> b = null;

    @NotNull
    private static final List<EngineType> c = null;

    static {
        a = new a();
        b = new HashMap();
        c = new ArrayList();
    }

    private a() {
    }

    private final d a(EngineType r4) {
        if (r4 != EngineType.UNITY) goto L5;
        String r0 = "com.hiyo.unity3d.UnityModuleService";
    L23:
        Object r1 = Class.forName(r0).newInstance();     // Catch: Throwable -> L10
        if ((r1 instanceof d) == false) goto L21;
        return (d) r1;
    L21:
        throw new ModuleNotInitException("module load error, check " + r4.name() + " module init?");
    L11:
        if (r4 != EngineType.COCOS) goto L21;
        Result.a r2 = Result.Companion;     // Catch: Throwable -> L18
        Object r3 = Class.forName("com.hiyo.yyrtold.CocosModuleService").newInstance();     // Catch: Throwable -> L18
        if ((r3 instanceof d) == true) goto L15;
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L18
        goto L21
    L15:
        return (d) r3;
    L18:
        th = move-exception;
        Result.a r5 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        goto L21
    L5:
        r0 = "com.hiyo.yyrt.CocosModuleService";
        goto L23
    }

    @JvmStatic
    @NotNull
    public static final com.hiyo.gamebase.launcher.a b(@NotNull EngineType r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "engineType");
        return a.e(r1).createLauncher(r2);
    }

    @JvmStatic
    public static final void c(@NotNull ILogger r4) {
        Intrinsics.checkNotNullParameter(r4, "logger");
        com.hiyo.gamebase.log.a.a.i(r4);
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L5
        a.e(EngineType.UNITY).setLogger(r4);     // Catch: Throwable -> L5
        Object r1 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L5
    L8:
        if (Result.m829exceptionOrNullimpl(r1) == null) goto L18;
        com.hiyo.gamebase.log.a.c("GameEngineService", "Unity module init failure", new Object[0]);
    L18:
        a.e(EngineType.COCOS).setLogger(r4);     // Catch: Throwable -> L12
        Object r5 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L12
    L15:
        if (Result.m829exceptionOrNullimpl(r5) == null) goto L22;
        com.hiyo.gamebase.log.a.c("GameEngineService", "Cocos module init failure", new Object[0]);
        return;
    L22:
        return;
    L12:
        th = move-exception;
        Result.a r2 = Result.Companion;
        r5 = Result.m826constructorimpl(n.a(th));
    L5:
        th = move-exception;
        Result.a r3 = Result.Companion;
        r1 = Result.m826constructorimpl(n.a(th));
        goto L8
    }

    @JvmStatic
    public static final void d(@NotNull AssetManager r2) {
        Intrinsics.checkNotNullParameter(r2, "assets");
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L5
        a.e(EngineType.COCOS).initScriptVM(r2);     // Catch: Throwable -> L5
        Object r3 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L5
    L8:
        if (Result.m829exceptionOrNullimpl(r3) == null) goto L13;
        com.hiyo.gamebase.log.a.c("GameEngineService", "Cocos module init failure", new Object[0]);
        return;
    L13:
        return;
    L5:
        th = move-exception;
        Result.a r1 = Result.Companion;
        r3 = Result.m826constructorimpl(n.a(th));
        goto L8
    }

    private final synchronized d e(EngineType r4) {
        monitor-enter(this);
        HashMap<EngineType, d> r0 = b;     // Catch: Throwable -> L24
        d r1 = r0.get(r4);     // Catch: Throwable -> L24
        if (r1 == null) goto L6;
    L21:
        Intrinsics.e(r1);     // Catch: Throwable -> L24
        d r2 = r1;     // Catch: Throwable -> L24
        monitor-exit(this);
        return r2;
    L6:
        if (c.contains(r4) == true) goto L20;
        Result.a r3 = Result.Companion;     // Catch: Throwable -> L12
        d r5 = a.a(r4);     // Catch: Throwable -> L12
        r0.put(r4, r5);     // Catch: Throwable -> L12
        Object r6 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L10
        r1 = r5;
    L14:
        Throwable r7 = Result.m829exceptionOrNullimpl(r6);     // Catch: Throwable -> L24
        if (r7 == null) goto L21;
        c.add(r4);     // Catch: Throwable -> L24
        throw r7;     // Catch: Throwable -> L24
    L10:
        th = th;
        r1 = r5;
    L13:
        Result.a r8 = Result.Companion;     // Catch: Throwable -> L24
        r6 = Result.m826constructorimpl(n.a(th));     // Catch: Throwable -> L24
    L12:
        th = th;
        goto L13
    L20:
        throw new ModuleNotInitException("module load error, check " + r4.name() + " module init?");     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final void f(boolean r2) {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        a.e(EngineType.COCOS).setAutoLoadRuntimeSo(r2);     // Catch: Throwable -> L4
        Object r3 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L4
    L7:
        if (Result.m829exceptionOrNullimpl(r3) == null) goto L12;
        com.hiyo.gamebase.log.a.c("GameEngineService", "Cocos module init failure", new Object[0]);
        return;
    L12:
        return;
    L4:
        th = move-exception;
        Result.a r1 = Result.Companion;
        r3 = Result.m826constructorimpl(n.a(th));
        goto L7
    }
}
