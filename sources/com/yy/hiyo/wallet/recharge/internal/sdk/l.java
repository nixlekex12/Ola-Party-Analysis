package com.yy.hiyo.wallet.recharge.internal.sdk;

import android.app.Activity;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.RechargeRiskTipsConfig;
import com.yy.framework.core.v;
import com.yy.hiyo.wallet.pay.o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class l {

    public static final class a implements com.yy.hiyo.wallet.pay.a {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.pay.a
        public void h0() {
            v.r().a(com.yy.appbase.a.b);
            l.a(this.a);
        }
    }

    public l() {
    }

    public static final /* synthetic */ void a(l r0) {
        r0.c();
    }

    private final void c() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.mixmodule.base.b.g;
        r0.arg1 = 7;
        r0.arg2 = 8;
        Bundle r1 = new Bundle();
        r1.putString("feedback_content", "");
        r0.setData(r1);
        v.r().v(r0);
    }

    public final void b(int r4, @NotNull Activity r5) {
        Intrinsics.checkNotNullParameter(r5, "activity");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RECHARGE_RISK_TIPS);
        if ((r0 instanceof RechargeRiskTipsConfig) == false) goto L10;
        RechargeRiskTipsConfig r1 = (RechargeRiskTipsConfig) r0;
        String r2 = r1.a(r4);
        String r6 = r1.b(r4);
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r6) == true) goto L12;
        Intrinsics.e(r2);
        Intrinsics.e(r6);
        new o(r5, r2, r6, new a(this)).show();
        return;
    L12:
        return;
    }
}
