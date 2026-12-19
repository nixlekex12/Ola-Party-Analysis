package com.applovin.impl;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: classes.dex */
public abstract class d5 {

    class a implements OnSuccessListener {
        a() {
        }

        public void a(AppSetIdInfo r4) {
            if (r4 == null) goto L6;
            com.applovin.impl.sdk.n.a(new com.applovin.impl.sdk.n.c(r4.getId(), r4.getScope()));
            com.applovin.impl.sdk.l.a(new com.applovin.impl.sdk.l.b(r4.getId(), r4.getScope()));
            return;
        L6:
            throw new NullPointerException("info is marked non-null but is null");
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public /* bridge */ /* synthetic */ void onSuccess(Object r1) {
            a((AppSetIdInfo) r1);
        }
    }

    public static void a(final Context r3) {
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(new dw(r3), "\u200bcom.applovin.impl.d5", "com.applovin.impl.d5#a"), "\u200bcom.applovin.impl.d5").start();
    }

    private static /* synthetic */ void b(Context r1) {
        l0.a r0 = l0.b(r1);
        com.applovin.impl.sdk.n.a(r0);
        com.applovin.impl.sdk.l.a(r0);
        if (zp.a("com.google.android.gms.appset.AppSet") == true) goto L8;
        return;
    L8:
        AppSet.getClient(r1).getAppSetIdInfo().addOnSuccessListener(new a());     // Catch: Throwable -> L7
        return;
    }

    public static /* synthetic */ void c(Context r0) {
        b(r0);
    }
}
