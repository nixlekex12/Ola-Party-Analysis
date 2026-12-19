package com.thunder.livesdk.system;

import android.content.Context;
import com.thunder.livesdk.helper.ThunderNative;
import com.thunder.livesdk.log.ThunderLog;

/* JADX INFO: loaded from: classes4.dex */
public class d implements a {
    private boolean a;

    public d(Context r1) {
    }

    @Override // com.thunder.livesdk.system.a
    public void a() {
        if (this.a == false) goto L5;
        ThunderNative.enterForeground();
        this.a = false;
    L5:
        ThunderLog.release("ysdk-Java", "APP background -> foreground, isAppOnBack:%b", new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // com.thunder.livesdk.system.a
    public void b() {
        if (this.a == true) goto L5;
        ThunderNative.enterBackground();
        this.a = true;
    L5:
        ThunderLog.release("ysdk-Java", "APP foreground -> background, isAppOnBack:%b", new Object[]{Boolean.valueOf(this.a)});
    }

    public void c() {
        c.c(this);
    }

    public void d() {
        c.b(this);
    }
}
