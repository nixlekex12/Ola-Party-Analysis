package com.yy.hiyo.wallet.ad.config;

import androidx.annotation.Nullable;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.ad.AdConfigureManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private final Map<Integer, e> a;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.config.b$b, reason: collision with other inner class name */
    private static class C2446b {
        static b a;

        static {
            a = new b(null);
        }
    }

    private b() {
        this.a = new ConcurrentHashMap();
    }

    /* synthetic */ b(a r1) {
        this();
    }

    public static b d() {
        return C2446b.a;
    }

    public void a(int r2, int r3) {
        e r4 = c.a(r2, r3);
        if (r.f(r4.b()) == true) goto L6;
        this.a.put(Integer.valueOf(r2), r4);
        AdConfigureManager.INSTANCE.updateConfigBean();
        return;
    }

    @Nullable
    public e b(int r2) {
        if (r2 != 0) goto L6;
        return null;
    L6:
        return this.a.get(Integer.valueOf(r2));
    }

    public Map<Integer, e> c() {
        return this.a;
    }
}
