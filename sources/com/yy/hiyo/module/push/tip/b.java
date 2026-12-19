package com.yy.hiyo.module.push.tip;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.yy.base.g;
import com.yy.framework.core.k;
import com.yy.framework.core.m;

/* JADX INFO: loaded from: classes8.dex */
public class b extends k {
    private com.yy.hiyo.module.push.tip.a a;

    class a implements com.yy.hiyo.module.push.tip.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }
    }

    public b(m r1) {
        super(r1);
        this.a = new a(this);
    }

    private static void tO(Activity r4) {
        Intent r0 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");     // Catch: Exception -> L4
        r0.setData(Uri.fromParts("package", g.m, null));     // Catch: Exception -> L4
        r4.startActivity(r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("PushTipManager", "startAppSettingPage", e, new Object[0]);
    }

    public static void uO(Activity r0) {
        tO(r0);
    }
}
