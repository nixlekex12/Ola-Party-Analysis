package com.yy.hiyo.wallet.prop.gift.data.result;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.m;
import com.yy.hiyo.wallet.prop.gift.data.bean.c;
import com.yy.hiyo.wallet.prop.gift.data.bean.e;
import com.yy.hiyo.wallet.prop.gift.data.bean.f;
import com.yy.hiyo.wallet.prop.gift.data.bean.g;
import java.util.List;
import net.ihago.money.api.pay.FreeGiftConversionNotify;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private int a;
    private FreeGiftConversionNotify b;
    private List<GiftItemInfo> c;
    private List<com.yy.hiyo.wallet.base.revenue.gift.bean.a> d;
    private m e;
    private String f;
    private f g;
    private e h;
    private c i;
    private g j;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.data.result.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2519a {
    }

    public static final class b {
        private FreeGiftConversionNotify a;
        private List<GiftItemInfo> b;
        private List<com.yy.hiyo.wallet.base.revenue.gift.bean.a> c;
        private m d;
        private int e;
        private String f;
        private f g;
        private e h;
        private g i;
        private c j;

        private b() {
        }

        /* synthetic */ b(C2519a r1) {
            this();
        }

        static /* synthetic */ FreeGiftConversionNotify a(b r0) {
            return r0.a;
        }

        static /* synthetic */ List b(b r0) {
            return r0.b;
        }

        static /* synthetic */ List c(b r0) {
            return r0.c;
        }

        static /* synthetic */ m d(b r0) {
            return r0.d;
        }

        static /* synthetic */ int e(b r0) {
            return r0.e;
        }

        static /* synthetic */ String f(b r0) {
            return r0.f;
        }

        static /* synthetic */ f g(b r0) {
            return r0.g;
        }

        static /* synthetic */ e h(b r0) {
            return r0.h;
        }

        static /* synthetic */ g i(b r0) {
            return r0.i;
        }

        static /* synthetic */ c j(b r0) {
            return r0.j;
        }

        public b k(List<com.yy.hiyo.wallet.base.revenue.gift.bean.a> r1) {
            this.c = r1;
            return this;
        }

        public a l() {
            return new a(this);
        }

        public b m(List<GiftItemInfo> r1) {
            this.b = r1;
            return this;
        }

        public b n(e r1) {
            this.h = r1;
            return this;
        }

        public b o(f r1) {
            this.g = r1;
            return this;
        }

        public b p(c r1) {
            this.j = r1;
            return this;
        }

        public b q(g r1) {
            this.i = r1;
            return this;
        }

        public b r(FreeGiftConversionNotify r1) {
            this.a = r1;
            return this;
        }

        public b s(String r1) {
            this.f = r1;
            return this;
        }

        public b t(m r1) {
            this.d = r1;
            return this;
        }

        public b u(int r1) {
            this.e = r1;
            return this;
        }
    }

    public a(b r2) {
        this.b = b.a(r2);
        this.c = b.b(r2);
        this.d = b.c(r2);
        this.e = b.d(r2);
        this.a = b.e(r2);
        this.f = b.f(r2);
        this.g = b.g(r2);
        this.h = b.h(r2);
        this.j = b.i(r2);
        this.i = b.j(r2);
    }

    public static b k() {
        return new b(null);
    }

    public List<com.yy.hiyo.wallet.base.revenue.gift.bean.a> a() {
        return this.d;
    }

    public List<GiftItemInfo> b() {
        return this.c;
    }

    public e c() {
        return this.h;
    }

    public f d() {
        return this.g;
    }

    public c e() {
        return this.i;
    }

    public g f() {
        return this.j;
    }

    public FreeGiftConversionNotify g() {
        return this.b;
    }

    public String h() {
        return this.f;
    }

    public m i() {
        return this.e;
    }

    public int j() {
        return this.a;
    }
}
