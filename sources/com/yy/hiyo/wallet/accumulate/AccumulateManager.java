package com.yy.hiyo.wallet.accumulate;

import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.webservice.WebEnvSettings;
import net.ihago.money.api.accumulate.AccRechargeNotify;
import net.ihago.money.api.accumulate.NewRewardNotify;
import net.ihago.money.api.accumulate.Uri;

/* JADX INFO: loaded from: classes9.dex */
public final enum AccumulateManager extends Enum<AccumulateManager> {
    private static final /* synthetic */ AccumulateManager[] $VALUES = null;
    public static final AccumulateManager INSTANCE = null;
    private f mAccRechargeNotify;

    class a implements f<AccRechargeNotify> {
        final /* synthetic */ AccumulateManager a;

        a(AccumulateManager r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull AccRechargeNotify r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            if (r5.getUriValue() != Uri.UriNewReward.getValue()) goto L15;
            m.l("AccumulateManager", "AccRechargeNotify", new Object[0]);
            NewRewardNotify r6 = r5.new_notify;
            if (r6 != null) goto L8;
            return;
        L8:
            if (r.f(r6.excluded_channels) == false) goto L10;
        L12:
            com.yy.hiyo.wallet.accumulate.a r7 = com.yy.hiyo.wallet.accumulate.a.a(r6);
            m.l("AccumulateManager", "AccRechargeNotify AccumulateRewardBean=%s", new Object[]{r7});
            this.a.openUrl(r7);
            return;
        L10:
            if (r6.excluded_channels.contains(com.yy.base.utils.a.d(g.b)) == false) goto L12;
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.money.api.accumulate";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((AccRechargeNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        AccumulateManager r0 = new AccumulateManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new AccumulateManager[]{r0};
    }

    private AccumulateManager(String r1, int r2) {
        super(r1, r2);
        this.mAccRechargeNotify = new a(this);
    }

    public static AccumulateManager valueOf(String r1) {
        return (AccumulateManager) Enum.valueOf(AccumulateManager.class, r1);
    }

    public static AccumulateManager[] values() {
        return (AccumulateManager[]) $VALUES.clone();
    }

    public void openUrl(com.yy.hiyo.wallet.accumulate.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (p1.E(r3.d) == false) goto L6;
        return;
    L6:
        if (ServiceManagerProxy.d() == null) goto L11;
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3.d;
        r0.isShowBackBtn = true;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 1275068416;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((h0) ServiceManagerProxy.d().U(h0.class)).loadUrl(r0);
        return;
    }

    public void registerAccRechargeListener() {
        com.yy.hiyo.proto.r.o().B(this.mAccRechargeNotify);
    }
}
