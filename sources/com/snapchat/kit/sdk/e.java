package com.snapchat.kit.sdk;

import com.snapchat.kit.sdk.core.controller.LoginStateController;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private final javax.inject.a<d> a;
    private final javax.inject.a<LoginStateController> b;

    public static void a(SnapCFSActivity r0, LoginStateController r1) {
        r0.b = r1;
    }

    public static void a(SnapCFSActivity r0, d r1) {
        r0.a = r1;
    }

    public void a(SnapCFSActivity r2) {
        a(r2, this.a.get());
        a(r2, this.b.get());
    }

    public /* synthetic */ void injectMembers(Object r1) {
        a((SnapCFSActivity) r1);
    }
}
