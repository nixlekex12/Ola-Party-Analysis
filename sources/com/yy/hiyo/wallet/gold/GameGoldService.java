package com.yy.hiyo.wallet.gold;

import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.gold.GameGoldBusiness;
import com.yy.hiyo.wallet.base.gold.b;
import com.yy.hiyo.wallet.base.gold.c;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class GameGoldService implements c {

    @NotNull
    public static final a c = null;

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public GameGoldService() {
        this.a = k.b(GameGoldService$allHandler$2.INSTANCE);
        this.b = k.b(GameGoldService$goldNotify$2.INSTANCE);
    }

    private final Map<GameGoldBusiness, b> b() {
        return (Map) this.a.getValue();
    }

    private final com.yy.hiyo.wallet.gold.notify.c c() {
        return (com.yy.hiyo.wallet.gold.notify.c) this.b.getValue();
    }

    @Override // com.yy.hiyo.wallet.base.gold.c
    @NotNull
    public b A7(@NotNull GameGoldBusiness r7, @NotNull com.yy.hiyo.wallet.base.gold.a r8) {
        Intrinsics.checkNotNullParameter(r7, "business");
        Intrinsics.checkNotNullParameter(r8, "behavior");
        b r0 = b().get(r7);
        if (r0 != null) goto L6;
        com.yy.hiyo.wallet.gold.a r1 = new com.yy.hiyo.wallet.gold.a(r7, r8, c());
        b().put(r7, r1);
        m.l("GameGoldService", "createHandler business: %s, behavior: %s", new Object[]{r7, r8});
        return r1;
    L6:
        if (Intrinsics.c(r8, r0) == true) goto L10;
        m.d("GameGoldService", "createHandler had create handler business: %s, behavior: %s", new Object[]{r7, r8});
        return r0;
    L10:
        return r0;
    }

    @Override // com.yy.hiyo.wallet.base.gold.c
    public void Jo(@NotNull GameGoldBusiness r4) {
        Intrinsics.checkNotNullParameter(r4, "business");
        b r0 = b().remove(r4);
        m.l("GameGoldService", "createHandler business: %s, handler: %s", new Object[]{r4, r0});
        if ((r0 instanceof com.yy.hiyo.wallet.gold.a) == false) goto L5;
        com.yy.hiyo.wallet.gold.a r1 = (com.yy.hiyo.wallet.gold.a) r0;
    L6:
        if (r1 == null) goto L9;
        r1.d();
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
