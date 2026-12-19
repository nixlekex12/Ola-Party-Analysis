package com.yy.pushsvc.locknotification;

import android.app.Activity;
import android.app.KeyguardManager;
import android.app.KeyguardManager$KeyguardDismissCallback;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ void a(KeyguardManager r0, Activity r1, KeyguardManager$KeyguardDismissCallback r2) {
        r0.requestDismissKeyguard(r1, r2);
    }
}
