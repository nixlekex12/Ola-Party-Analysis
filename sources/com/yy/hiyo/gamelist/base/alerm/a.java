package com.yy.hiyo.gamelist.base.alerm;

import android.app.AlarmManager;
import android.app.PendingIntent;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ void a(AlarmManager r0, int r1, long r2, PendingIntent r4) {
        r0.setExactAndAllowWhileIdle(r1, r2, r4);
    }
}
