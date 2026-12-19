package com.yy.hiyo.wallet.accumulate;

import net.ihago.money.api.accumulate.NewRewardNotify;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    public long a;
    public int b;
    public int c;
    public String d;

    public a() {
    }

    public static a a(NewRewardNotify r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        a r0 = new a();
        r0.a = r3.uid.longValue();
        r0.b = r3.reward_id.intValue();
        r0.c = r3.days.intValue();
        r0.d = r3.url;
        return r0;
    }

    public String toString() {
        return "AccumulateRewardBean=[uid=" + this.a + "，rewardId=" + this.b + "，days=" + this.c + "，url=" + this.d + "]";
    }
}
