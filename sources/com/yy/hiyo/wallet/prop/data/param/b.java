package com.yy.hiyo.wallet.prop.data.param;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    public final List<Integer> a;
    public final int b;
    public final int c;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.data.param.b$b, reason: collision with other inner class name */
    public static final class C2517b {
        public final List<Integer> a;
        private int b;
        private int c;

        private C2517b(List<Integer> r1) {
            this.a = r1;
        }

        /* synthetic */ C2517b(List r1, a r2) {
            this(r1);
        }

        static /* synthetic */ int a(C2517b r0) {
            return r0.b;
        }

        static /* synthetic */ int b(C2517b r0) {
            return r0.c;
        }

        public b c() {
            return new b(this, null);
        }

        public C2517b d(int r1) {
            this.b = r1;
            return this;
        }

        public C2517b e(int r1) {
            this.c = r1;
            return this;
        }
    }

    private b(C2517b r2) {
        this.a = r2.a;
        this.b = C2517b.a(r2);
        this.c = C2517b.b(r2);
    }

    /* synthetic */ b(C2517b r1, a r2) {
        this(r1);
    }

    public static C2517b a(List<Integer> r2) {
        return new C2517b(r2, null);
    }

    public String toString() {
        return "LoadGiftItemArgv{prodIdList=" + this.a + ", channelId=" + this.b + ", currencyType=" + this.c + '}';
    }
}
