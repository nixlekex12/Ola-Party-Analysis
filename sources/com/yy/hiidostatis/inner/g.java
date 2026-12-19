package com.yy.hiidostatis.inner;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.hiidostatis.api.HiidoSDK;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public final class g {
    private AtomicBoolean a;
    private AtomicLong b;
    private AtomicInteger c;

    public g() {
        this.a = new AtomicBoolean(false);
        this.b = new AtomicLong();
        this.c = new AtomicInteger(0);
    }

    @NonNull
    public String a() {
        if (HiidoSDK.f == false) goto L6;
        return "datatest.hiido.com";
    L6:
        boolean r0 = this.a.get();
        String r1 = HiidoSDK.j();
        if (r0 == false) goto L13;
        if (TextUtils.isEmpty(r1) == true) goto L13;
        com.yy.hiidostatis.inner.util.log.c.m(this, "selectedHost use backup: " + r1, new Object[0]);
        return r1;
    L13:
        return HiidoSDK.l();
    }

    public void b() {
        if (this.c.incrementAndGet() > 30) goto L5;
        return;
    L5:
        if ((System.currentTimeMillis() - this.b.get()) <= 5000) goto L9;
        this.b.set(System.currentTimeMillis());
        AtomicBoolean r0 = this.a;
        r0.set(!r0.get());
        return;
    }

    public void c() {
        if (this.c.decrementAndGet() >= 0) goto L6;
        this.c.set(0);
        return;
    }
}
