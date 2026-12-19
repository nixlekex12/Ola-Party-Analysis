package com.yy.hiyo.channel.plugins.bocai.data.bean;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import net.ihago.money.api.spinach.MemberResult;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    private long a;
    private int b;
    private int c;
    private int d;
    private String e;
    private int f;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.data.bean.a$a, reason: collision with other inner class name */
    class C1554a implements e<GiftItemInfo> {
        final /* synthetic */ a a;

        C1554a(a r1) {
            this.a = r1;
        }

        public void a(GiftItemInfo r2) {
            if (r2 == null) goto L5;
            this.a.h(r2.getStaticIcon());
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    public a() {
    }

    public static a a(MemberResult r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        a r0 = new a();
        r0.g(r4.amount.intValue());
        r0.i(r4.price.intValue());
        r0.j(r4.prop_id.intValue());
        r0.k(r4.uid.longValue());
        ((k) ServiceManagerProxy.d().U(k.class)).qM(GiftChannel.VOICE_GAME_ROOM_USED_CHANNEL.getChannel(), r4.prop_id.intValue(), new C1554a(r0));
        return r0;
    }

    public int b() {
        return this.c;
    }

    public String c() {
        return this.e;
    }

    public int d() {
        return this.f;
    }

    public int e() {
        return this.d;
    }

    public long f() {
        return this.a;
    }

    public void g(int r1) {
        this.c = r1;
    }

    public void h(String r1) {
        this.e = r1;
    }

    public void i(int r1) {
        this.d = r1;
    }

    public void j(int r1) {
        this.b = r1;
    }

    public void k(long r1) {
        this.a = r1;
    }

    public String toString() {
        return "GameResultInfo{uid=" + this.a + ", propId=" + this.b + ", amount=" + this.c + ", price=" + this.d + ", giftUrl='" + this.e + "'}";
    }
}
