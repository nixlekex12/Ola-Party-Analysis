package com.yy.hiyo.moduleloader;

import com.yy.game.main.moudle.gameinfo.data.GameInfoService;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.push.PushService;
import com.yy.socialplatform.SocialPlatformModuleLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends com.yy.hiyo.moduleloader.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final s c = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final s a() {
            return s.i();
        }
    }

    static {
        b = new a(null);
        c = new s();
    }

    private s() {
    }

    public static final /* synthetic */ s i() {
        return c;
    }

    private final synchronized com.yy.appbase.core.c j(String r9) {
        monitor-enter(this);
        com.yy.appbase.core.c r0 = null;
        Object[] r6 = new Object[3];     // Catch: Throwable -> L14
        r6[0] = r9;     // Catch: Throwable -> L14
        r6[1] = 1;     // Catch: Throwable -> L14
        if (com.yy.base.g.o == false) goto L7;
        int r7 = 1;
    L8:
        r6[2] = Integer.valueOf(r7);     // Catch: Throwable -> L14
        com.yy.base.logger.m.l("ModulesCreator", "initModuleLoader:%s, sync:%d, startupFinished:%d", r6);     // Catch: Throwable -> L14
        Object r4 = Class.forName(r9).newInstance();     // Catch: Throwable -> L14
        if ((r4 instanceof com.yy.appbase.core.c) == false) goto L12;
        r0 = (com.yy.appbase.core.c) r4;     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return r0;
    L7:
        r7 = 0;
    L14:
        th = move-exception;
        com.yy.base.logger.m.l("ModulesCreator", "load className:%s", new Object[]{th.toString(), r9});     // Catch: Throwable -> L18
        return null;
    L18:
        th = move-exception;
        throw th;
    }

    @NotNull
    public static final s k() {
        return b.a();
    }

    @Override // com.yy.hiyo.moduleloader.g
    @Nullable
    public com.yy.hiyo.push.base.c a() {
        return new PushService();
    }

    @Override // com.yy.hiyo.moduleloader.g
    @Nullable
    public com.yy.hiyo.game.kvomodule.b b(@Nullable GameInfoModuleData r2) {
        return new com.yy.game.main.moudle.gameinfo.data.f(r2);
    }

    @Override // com.yy.hiyo.moduleloader.g
    @Nullable
    public com.yy.appbase.core.c c() {
        com.yy.appbase.core.c r0 = j("com.yy.hiyo.search.SearchModuleLoader");
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new com.yy.hiyo.moduleloader.fakeModules.search.f();
    }

    @Override // com.yy.hiyo.moduleloader.g
    @Nullable
    public com.yy.hiyo.game.service.i d(@Nullable com.yy.framework.core.m r2) {
        return new GameInfoService(r2);
    }

    @Override // com.yy.hiyo.moduleloader.g
    @Nullable
    public com.yy.socialplatformbase.callback.o e() {
        return new SocialPlatformModuleLoader();
    }
}
