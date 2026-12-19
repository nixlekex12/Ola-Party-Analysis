package com.yy.hiyo.gamelist.home.adapter.item.ad;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.callback.c;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class b extends com.yy.hiyo.gamelist.home.adapter.item.b<AdItemData> {
    ViewGroup f;

    class a implements c {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ b b;

        a(b r1, ViewGroup r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void a() {
            if (this.b.w().adEntity == null) goto L6;
            this.b.w().notifyRowChange();
        L6:
            if (this.a == null) goto L9;
            this.b.w().adEntity = null;
            this.a.setVisibility(8);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(com.yy.socialplatformbase.data.a r2) {
            if (this.b.w().adEntity != null) goto L6;
            if (r2 == null) goto L6;
            this.b.w().notifyRowChange();
        L6:
            this.b.w().adEntity = r2;
            b r3 = this.b;
            b.I(r3, r3.w());
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r1, String r2) {
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    public b(View r2) {
        super(r2);
        this.f = (ViewGroup) r2.findViewById(R.id.home_ad_container);
    }

    static /* synthetic */ void I(b r0, AdItemData r1) {
        r0.L(r1);
    }

    private void K(ViewGroup r4) {
        ((h) ServiceManagerProxy.c().U(h.class)).s5(1, r4, new a(this, r4));
    }

    private void L(@Nullable AdItemData r2) {
        if (r2 != null) goto L4;
    L7:
        ViewGroup r3 = this.f;
        int r0 = 8;
    L8:
        r3.setVisibility(r0);
        return;
    L4:
        if (r2.adEntity == null) goto L7;
        r3 = this.f;
        r0 = 0;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void A(AItemData r1) {
        J((AdItemData) r1);
    }

    protected void J(AdItemData r1) {
        super.A(r1);
        L(r1);
        K(this.f);
    }
}
