package com.yy.hiyo.wallet.prop.gift.ui.luckygift;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.prop.gift.data.bean.f;
import com.yy.hiyo.wallet.prop.handler.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d implements a, c {
    private GiftHandlerParam a;
    private i b;
    private ViewGroup c;
    private b d;
    private List<f> f;
    private List<com.yy.hiyo.wallet.prop.gift.data.bean.e> g;

    public d(@NonNull ViewGroup r1, @NonNull i r2, @NonNull GiftHandlerParam r3) {
        this.c = r1;
        this.a = r3;
        this.b = r2;
        this.f = new ArrayList();
        this.g = new ArrayList();
        if (this.d != null) goto L6;
        e r4 = new e(this.c);
        this.d = r4;
        r4.setPresenter(this);
        return;
    }

    private void d() {
        this.f.clear();
        this.g.clear();
        b r0 = this.d;
        if (r0 == null) goto L6;
        r0.ua();
        this.d = null;
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.luckygift.a
    public void C6() {
        if (r.f(this.g) == true) goto L8;
        com.yy.base.featurelog.d.b("FTLuckyGift", "onWinBroadcastHide : last win broadcast is hidden, show next", new Object[0]);
        com.yy.hiyo.wallet.prop.gift.data.bean.e r0 = this.g.remove(0);
        if (r0 == null) goto L9;
        a(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.luckygift.c
    public void a(com.yy.hiyo.wallet.prop.gift.data.bean.e r5) {
        com.yy.base.featurelog.d.b("FTLuckyGift", "setLuckyGiftRoomWinInfo : info = %s", new Object[]{r5});
        if (r5 == null) goto L11;
        b r0 = this.d;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.Xb() == false) goto L9;
        this.g.add(r5);
        com.yy.base.featurelog.d.b("FTLuckyGift", "setLuckyGiftRoomWinInfo : win broadcast is showing, so cache info", new Object[0]);
        return;
    L9:
        this.d.J7(r5);
        com.yy.base.featurelog.d.b("FTLuckyGift", "setLuckyGiftRoomWinInfo : show win broadcast", new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.luckygift.c
    public void c(f r5) {
        com.yy.base.featurelog.d.b("FTLuckyGift", "setLuckyGiftCurrentWinInfo : info = %s", new Object[]{r5});
        if (r5 != null) goto L5;
        return;
    L5:
        if (this.d != null) goto L7;
        return;
    L7:
        if (r5.c() != com.yy.hiyo.wallet.prop.gift.data.a.b) goto L13;
        if (this.d.m4() == false) goto L11;
        this.f.add(r5);
        com.yy.base.featurelog.d.b("FTLuckyGift", "setLuckyGiftCurrentWinInfo : prize pool win is showing, so cache info", new Object[0]);
        return;
    L11:
        this.d.Q8(r5);
        com.yy.base.featurelog.d.b("FTLuckyGift", "setLuckyGiftCurrentWinInfo : show prize pool win", new Object[0]);
        return;
    L13:
        if (r5.c() != com.yy.hiyo.wallet.prop.gift.data.a.a) goto L20;
        this.d.Q8(r5);
        com.yy.base.featurelog.d.b("FTLuckyGift", "setLuckyGiftCurrentWinInfo : show win toast", new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.luckygift.a
    public void hc() {
        if (r.f(this.f) == true) goto L8;
        com.yy.base.featurelog.d.b("FTLuckyGift", "onPrizePoolWinHide : last prize pool win is hidden, show next", new Object[0]);
        f r0 = this.f.remove(0);
        if (r0 == null) goto L9;
        c(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.luckygift.c
    public void onDestroy() {
        com.yy.base.featurelog.d.b("FTLuckyGift", "onDestroy", new Object[0]);
        d();
    }
}
