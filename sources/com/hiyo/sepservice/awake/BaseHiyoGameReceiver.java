package com.hiyo.sepservice.awake;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.hiyo.gamebase.GameBaseThreadHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class BaseHiyoGameReceiver extends BroadcastReceiver {
    public BaseHiyoGameReceiver() {
    }

    public static /* synthetic */ void a() {
        b();
    }

    private static final void b() {
        Process.killProcess(Process.myPid());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context r3, @Nullable Intent r4) {
        if (r4 != null) goto L5;
        boolean r5 = false;
    L6:
        com.hiyo.gamebase.log.a.a("BaseProcessAwakeReceiver", Intrinsics.o("onReceive isForceStop:", Boolean.valueOf(r5)), new Object[0]);
        if (r5 == false) goto L10;
        GameBaseThreadHandler.a.c(new a());
        return;
    L10:
        return;
    L5:
        r5 = r4.getBooleanExtra("forceStop", false);
        goto L6
    }
}
