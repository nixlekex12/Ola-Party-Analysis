package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.module.jscallappmodule.GameCallAppHandlerWrapper;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b1 extends GameCallAppHandlerWrapper {

    @NotNull
    public static final a c = null;

    @NotNull
    private final com.yy.hiyo.game.framework.core.base.b a;

    @NotNull
    private final com.yy.hiyo.game.service.bean.j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ b1 b;

        public b(String r1, b1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Map r0 = (Map) com.yy.base.utils.json.a.k(this.a, new c().getType());     // Catch: Exception -> L4
        L6:
            StatisContent r1 = new StatisContent();
            r1.h("act", "hagogamestartup");
            if (r0 == null) goto L12;
            Iterator r2 = r0.entrySet().iterator();
        L10:
            if (r2.hasNext() == false) goto L12;
            Map.Entry r3 = (Map.Entry) r2.next();
            r1.h((String) r3.getKey(), (String) r3.getValue());
        L12:
            r1.g("loadRuntime", this.b.b().c().c());
            r1.g("loadGame", this.b.b().c().i());
            r1.f("isDownload", this.b.a().gameHasDownload ? 1 : 0);
            com.yy.yylite.commonbase.hiido.i.M(r1);
            return;
        L4:
            e = move-exception;
            Map r4 = kotlin.collections.j0.h();
            com.yy.base.logger.m.d("ReportGameStartHandler", String.valueOf(e), new Object[0]);
            r0 = r4;
            goto L6
        }
    }

    public static final class c extends com.google.gson.reflect.a<Map<String, ? extends String>> {
        c() {
        }
    }

    static {
        c = new a(null);
    }

    public b1(@NotNull com.yy.hiyo.game.framework.core.base.b r2, @NotNull com.yy.hiyo.game.service.bean.j r3) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final com.yy.hiyo.game.service.bean.j a() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.game.framework.core.base.b b() {
        return this.a;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.GameCallAppHandlerWrapper
    public void callApp(@NotNull String r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r4, "reqJson");
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.base.logger.m.l("ReportGameStartHandler", "reqJson:" + r4, new Object[0]);
        if (com.yy.base.taskexecutor.u.O() == false) goto L17;
        com.yy.base.taskexecutor.u.S(new b(r4, this));
        return;
    L17:
        Map r6 = (Map) com.yy.base.utils.json.a.k(r4, new c().getType());     // Catch: Exception -> L7
    L9:
        StatisContent r7 = new StatisContent();
        r7.h("act", "hagogamestartup");
        if (r6 == null) goto L15;
        Iterator r8 = r6.entrySet().iterator();
    L13:
        if (r8.hasNext() == false) goto L15;
        Map.Entry r0 = (Map.Entry) r8.next();
        r7.h((String) r0.getKey(), (String) r0.getValue());
    L15:
        r7.g("loadRuntime", b().c().c());
        r7.g("loadGame", b().c().i());
        r7.f("isDownload", a().gameHasDownload ? 1 : 0);
        com.yy.yylite.commonbase.hiido.i.M(r7);
        return;
    L7:
        e = move-exception;
        Map r9 = kotlin.collections.j0.h();
        com.yy.base.logger.m.d("ReportGameStartHandler", String.valueOf(e), new Object[0]);
        r6 = r9;
        goto L9
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.reportGameStartPref";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "";
    }
}
