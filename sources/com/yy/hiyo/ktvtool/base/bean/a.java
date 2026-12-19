package com.yy.hiyo.ktvtool.base.bean;

import net.ihago.ktv.api.search.SuggestedRecord;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private SuggestedRecord a;
    private String b;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.base.bean.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C1982a {
    }

    public static final class b {
        private String a;
        private SuggestedRecord b;

        public b() {
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ SuggestedRecord b(b r0) {
            return r0.b;
        }

        public a c() {
            return new a(this, null);
        }

        public b d(String r1) {
            this.a = r1;
            return this;
        }

        public b e(SuggestedRecord r1) {
            this.b = r1;
            return this;
        }
    }

    private a(b r2) {
        this.b = b.a(r2);
        this.a = b.b(r2);
    }

    /* synthetic */ a(b r1, C1982a r2) {
        this(r1);
    }

    public String a() {
        return this.b;
    }

    public SuggestedRecord b() {
        return this.a;
    }
}
