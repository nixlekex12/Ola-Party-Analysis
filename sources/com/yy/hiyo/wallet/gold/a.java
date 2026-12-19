package com.yy.hiyo.wallet.gold;

import com.yy.base.logger.m;
import com.yy.hiyo.game.base.GameGoldChangeBean;
import com.yy.hiyo.wallet.base.gold.GameGoldBusiness;
import com.yy.hiyo.wallet.base.gold.b;
import com.yy.hiyo.wallet.gold.goldpresent.c;
import com.yy.hiyo.wallet.gold.notify.d;
import com.yy.hiyo.wallet.gold.notify.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.gamecoin.ChangeCoinNotify;
import net.ihago.money.api.gamecoin.GiveCoinNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements b, e {

    @NotNull
    public static final C2480a e = null;

    @NotNull
    private final GameGoldBusiness a;

    @NotNull
    private final com.yy.hiyo.wallet.base.gold.a b;

    @NotNull
    private final d c;

    @NotNull
    private final c d;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.gold.a$a, reason: collision with other inner class name */
    public static final class C2480a {
        private C2480a() {
        }

        public /* synthetic */ C2480a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new C2480a(null);
    }

    public a(@NotNull GameGoldBusiness r2, @NotNull com.yy.hiyo.wallet.base.gold.a r3, @NotNull d r4) {
        Intrinsics.checkNotNullParameter(r2, "business");
        Intrinsics.checkNotNullParameter(r3, "behavior");
        Intrinsics.checkNotNullParameter(r4, "notify");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = new c(r3);
        r4.b(this);
    }

    @Override // com.yy.hiyo.wallet.gold.notify.e
    public void a(@NotNull ChangeCoinNotify r4) {
        Intrinsics.checkNotNullParameter(r4, "notify");
        m.l("GameGoldHandler", "onChangeCoin coin: %d, gameCoin: %d", new Object[]{r4.coin, r4.game_coin});
        GameGoldChangeBean r0 = new GameGoldChangeBean();
        Long r1 = r4.coin;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.coin");
        r0.setCoinChange(r1.longValue());
        Long r5 = r4.game_coin;
        Intrinsics.checkNotNullExpressionValue(r5, "notify.game_coin");
        r0.setCoinCount(r5.longValue());
        this.b.c(r0);
    }

    @Override // com.yy.hiyo.wallet.gold.notify.e
    public void b(@NotNull GiveCoinNotify r9) {
        Intrinsics.checkNotNullParameter(r9, "notify");
        m.l("GameGoldHandler", "give coin count:%d,times:%d", new Object[]{r9.coin, r9.times});
        Long r0 = r9.coin;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.coin");
        if (r0.longValue() <= 0) goto L11;
        Long r1 = r9.id;
        if (r1 != null) goto L8;
    L9:
        c r2 = this.d;
        Long r3 = r9.coin;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.coin");
        long r4 = r3.longValue();
        Long r10 = r9.id;
        Intrinsics.checkNotNullExpressionValue(r10, "notify.id");
        r2.k(r4, 1, r10.longValue());
        return;
    L8:
        if (r1.longValue() != 0) goto L9;
        return;
    }

    @Override // com.yy.hiyo.wallet.base.gold.b
    public void c() {
        this.d.j();
    }

    public final void d() {
        m.l("GameGoldHandler", "destroy", new Object[0]);
        this.c.a(this);
        this.d.f();
    }
}
