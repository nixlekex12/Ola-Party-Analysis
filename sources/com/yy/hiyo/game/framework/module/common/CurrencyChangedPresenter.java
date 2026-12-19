package com.yy.hiyo.game.framework.module.common;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import com.yy.hiyo.game.framework.core.base.GameMvpContext;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.CurrencyInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class CurrencyChangedPresenter extends BaseGamePresenter {

    @NotNull
    private final a i;

    public static final class a implements com.yy.hiyo.wallet.base.revenue.pay.a {
        final /* synthetic */ CurrencyChangedPresenter a;

        a(CurrencyChangedPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.pay.a
        public void b(@NotNull List<? extends CurrencyInfo> r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "accountList");
            Intrinsics.checkNotNullParameter(r3, "originJson");
            this.a.Ye().a(r3, AppNotifyGameDefine.NotifyCurrencyChanged);
        }
    }

    public CurrencyChangedPresenter() {
        this.i = new a(this);
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter
    public void hf(@NotNull GameMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.hf(r2);
        ((m) ServiceManagerProxy.getService(m.class)).hp(this.i);
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((m) ServiceManagerProxy.getService(m.class)).ce(this.i);
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        hf((GameMvpContext) r1);
    }
}
