package com.duowan.hiyo.virtualscene.gamevirtual.monitor;

import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.j;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final C0293a c = null;
    private static boolean d;

    @NotNull
    private final String a;
    private boolean b;

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.gamevirtual.monitor.a$a, reason: collision with other inner class name */
    public static final class C0293a {
        private C0293a() {
        }

        public /* synthetic */ C0293a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C0293a(null);
        d = true;
    }

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        this.a = r2;
    }

    public final void a(long r2, @NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "gameContext");
        if (this.b == false) goto L5;
        return;
    L5:
        b(5, r2, r4);
    }

    public final void b(int r5, long r6, @NotNull j r8) {
        Intrinsics.checkNotNullParameter(r8, "gameContext");
        GameInfo r0 = r8.getGameInfo();
        StatisContent r1 = new StatisContent();
        r1.h("act", "hagoperf");
        r1.h("perftype", "game_load_3d");
        r1.g("ifield", r6);
        r1.f("ifieldtwo", r8.gameHasDownload ? 1 : 0);
        r1.f("ifieldthree", r5);
        if (r0.isUnityGame() == false) goto L5;
        r1.f("ifieldfour", d ? 1 : 0);
        d = false;
        r1.f("ifieldfive", r8.getEngineProcessType());
    L5:
        r1.h("sfield", this.a);
        r1.h("sfieldtwo", r0.getModulerVer());
        i.M(r1);
        i.I("game_load_3d/" + this.a, r6, String.valueOf(r5));
        this.b = true;
    }
}
