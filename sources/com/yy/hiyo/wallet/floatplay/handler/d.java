package com.yy.hiyo.wallet.floatplay.handler;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.FilterRunnable;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.IGameFliterInterface;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
final class d {

    @NotNull
    public static final a d = null;

    @NotNull
    private final e a;
    private int b;

    @NotNull
    private final b c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements IGameFliterInterface {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameFliterInterface
        public boolean filter(@Nullable FilterRunnable r5) {
            Object[] r0 = new Object[1];
            if (r5 != null) goto L5;
            Object r1 = "";
        L6:
            r0[0] = r1;
            m.l("FloatPlayGameFilter", "GameFilter filter!, gameInfo:%s", r0);
            if (d.a(this.a).W0() == false) goto L21;
            if (r5 == null) goto L10;
            GameInfo r2 = r5.gameInfo;
        L11:
            if (r2 == null) goto L21;
            if (r5.gameInfo.isPopupGame() == true) goto L21;
            if (r5.gameInfo.getGameMode() == 8) goto L21;
            if (r5.gameInfo.getGameMode() == 10) goto L21;
            if (r5.gameInfo.getGameMode() == 12) goto L21;
            d.a(this.a).a();
            goto L21
        L10:
            r2 = null;
        L21:
            return false;
        L5:
            r1 = r5.gameInfo;
            goto L6
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameFliterInterface
        public int getFilterPriority() {
            return 0;
        }
    }

    static {
        d = new a(null);
    }

    public d(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        this.c = new b(this);
    }

    public static final /* synthetic */ e a(d r0) {
        return r0.a;
    }

    public final void b() {
        m.l("FloatPlayGameFilter", "addGameFilter! hadAddFilter: %d", new Object[]{Integer.valueOf(this.b)});
        int r2 = this.b;
        if (r2 <= 0) goto L5;
        return;
    L5:
        this.b = r2 + 1;
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).p9(28, this.c);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).Ki(28, this.c);
    }

    public final void c() {
        m.l("FloatPlayGameFilter", "removeGameFilter!, hadAddFilter: %d", new Object[]{Integer.valueOf(this.b)});
        int r0 = this.b;
        if (r0 > 0) goto L5;
        return;
    L5:
        this.b = r0 - 1;
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).p9(28, this.c);
    }
}
