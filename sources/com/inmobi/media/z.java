package com.inmobi.media;

import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends Lambda implements Function0<Unit> {
    public final /* synthetic */ b0 a;

    public z(b0 r1) {
        this.a = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public Unit invoke() {
        b0 r0 = this.a;
        r0.getClass();
        h0.a("AdQualityBeaconExecutor", "beacon handler execute");
        r0.b.set(true);
        c0 r1 = c0.a;
        int r3 = u1.b(r1.b(), null, null, null, null, null, null, 63, null);
        d0 r4 = r1.b();
        r4.getClass();
        Log.i("AdQualityDao", "peek");
        List r2 = u1.a(r4, null, null, null, null, null, Integer.valueOf(r3), 31, null);
        if (r2.isEmpty() == false) goto L5;
        r2 = kotlin.collections.r.m();
    L5:
        Iterator r5 = r2.iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        AdQualityResult r6 = (AdQualityResult) r5.next();
        if (r6 == null) goto L7;
        AdConfig r7 = r0.a;
        q6 r8 = new q6(r6, new ce(r7.getIncludeIdParams()), r7.getAdQuality());
        a0 r9 = new a0(r0, r6);
        Intrinsics.checkNotNullParameter(r9, "onBeaconHit");
        h0.a("JsonBeaconRequest", "hitBeacon");
        r8.f();
        cc.d r10 = new cc.d(r8.z.getMaxRetries(), r8.z.getRetryInterval(), 1.0d);
        Intrinsics.checkNotNullParameter(r10, "retryPolicy");
        r8.w = r10;
        r8.a(new p6(r9));
        goto L7
    L12:
        r0.c.set(true);
        return Unit.a;
    }
}
