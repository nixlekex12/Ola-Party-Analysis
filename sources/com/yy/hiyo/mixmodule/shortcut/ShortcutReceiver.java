package com.yy.hiyo.mixmodule.shortcut;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes8.dex */
public class ShortcutReceiver extends BroadcastReceiver {
    public ShortcutReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r2, Intent r3) {
        m.l("ShortcutReceiver", "onReceive intent: %s", new Object[]{r3});
    }
}
