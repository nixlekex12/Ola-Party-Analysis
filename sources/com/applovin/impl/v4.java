package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class v4 extends zb {
    private com.applovin.impl.sdk.k f;
    private List g;
    private final AtomicBoolean h;
    private List i;

    public static final enum a extends Enum {
        public static final a a = null;
        public static final a b = null;
        private static final /* synthetic */ a[] c = null;

        static {
            a = new a("RECENT_ADS", 0);
            b = new a("COUNT", 1);
            c = a();
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) c.clone();
        }
    }

    public v4(Context r1) {
        super(r1);
        this.h = new AtomicBoolean();
        this.i = new ArrayList();
    }

    private List a(List r5) {
        ArrayList r0 = new ArrayList(r5.size());
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r0.add(new t6((u6) r6.next(), this.a));
        goto L4
    L6:
        return r0;
    }

    public void a(List r2, com.applovin.impl.sdk.k r3) {
        this.f = r3;
        this.g = r2;
        if ((this.a instanceof Activity) == true) goto L7;
        Activity r4 = r3.p0();
        if (r4 == null) goto L7;
        this.a = r4;
    L7:
        if (r2 != null) goto L9;
    L11:
        AppLovinSdkUtils.runOnUiThread(new d80(this));
        return;
    L9:
        if (this.h.compareAndSet(false, true) == false) goto L11;
        this.i = a(this.g);
        goto L11
    }

    @Override // com.applovin.impl.zb
    protected int b() {
        return a.b.ordinal();
    }

    @Override // com.applovin.impl.zb
    protected List c(int r1) {
        return this.i;
    }

    @Override // com.applovin.impl.zb
    protected int d(int r1) {
        return this.i.size();
    }

    public List d() {
        return this.g;
    }

    public com.applovin.impl.sdk.k e() {
        return this.f;
    }

    @Override // com.applovin.impl.zb
    protected yb e(int r2) {
        return new bj("RECENT ADS");
    }

    public boolean f() {
        if (this.i.size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void g() {
        this.h.compareAndSet(true, false);
    }

    public String toString() {
        return "CreativeDebuggerListAdapter{isInitialized=" + this.h.get() + "}";
    }
}
