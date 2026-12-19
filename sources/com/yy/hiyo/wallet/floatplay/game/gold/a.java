package com.yy.hiyo.wallet.floatplay.game.gold;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.GameGoldChangeBean;
import com.yy.hiyo.wallet.base.gold.GameGoldBusiness;
import com.yy.hiyo.wallet.base.gold.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements com.yy.hiyo.wallet.base.gold.a {

    @NotNull
    private final b a;

    @NotNull
    private final com.yy.hiyo.wallet.base.gold.b b;

    public a(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        this.b = ((c) ServiceManagerProxy.getService(c.class)).A7(GameGoldBusiness.FLOAT_GAME, this);
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    @NotNull
    public ViewGroup a() {
        return this.a.a();
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    @Nullable
    public CocoViewBean b() {
        return this.a.b();
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    public void c(@NotNull GameGoldChangeBean r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.a.c(r2);
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    public boolean d() {
        return true;
    }

    public final void e() {
        ((c) ServiceManagerProxy.getService(c.class)).Jo(GameGoldBusiness.FLOAT_GAME);
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    @NotNull
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    @NotNull
    public String getGameId() {
        return this.a.getGameId();
    }

    @Override // com.yy.hiyo.wallet.base.gold.a
    @NotNull
    public String getRoomId() {
        return "";
    }
}
