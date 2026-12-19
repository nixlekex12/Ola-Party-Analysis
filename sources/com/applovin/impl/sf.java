package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.base.Supplier;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class sf {

    private static class a extends e {
        transient Supplier g;

        a(Map r1, Supplier r2) {
            super(r1);
            this.g = (Supplier) Preconditions.checkNotNull(r2);
        }

        @Override // com.applovin.impl.h
        Map b() {
            return h();
        }

        @Override // com.applovin.impl.h
        Set c() {
            return i();
        }

        @Override // com.applovin.impl.f
        protected /* bridge */ /* synthetic */ Collection g() {
            return j();
        }

        protected List j() {
            return (List) this.g.get();
        }
    }

    public static ac a(Map r1, Supplier r2) {
        return new a(r1, r2);
    }

    static boolean a(pf r1, Object r2) {
        if (r2 != r1) goto L6;
        return true;
    L6:
        if ((r2 instanceof pf) == true) goto L8;
        return false;
    L8:
        return r1.a().equals(((pf) r2).a());
    }
}
