package com.apm.insight.j;

import android.os.Handler;
import android.text.TextUtils;
import com.apm.insight.i;
import com.apm.insight.l.q;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {
    c(Handler r1, long r2, long r4) {
        super(r1, r2, r4);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (i.c().b() == false) goto L5;
        return;
    L5:
        String r0 = i.a().d();
        if (TextUtils.isEmpty(r0) == false) goto L8;
    L11:
        a(c());
        String r1 = "[DeviceIdTask] did is null, continue check.";
    L12:
        q.a(r1);
        return;
    L8:
        if ("0".equals(r0) == true) goto L11;
        i.c().a(r0);
        r1 = "[DeviceIdTask] did is " + r0;
        goto L12
    }
}
