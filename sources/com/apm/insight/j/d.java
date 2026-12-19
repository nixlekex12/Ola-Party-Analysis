package com.apm.insight.j;

import android.content.Context;
import android.os.Handler;
import com.apm.insight.l.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    private List<a> a;

    private d(Handler r8, Context r9) {
        this.a = new ArrayList(3);
        if (com.apm.insight.l.a.b(r9) == false) goto L6;
        this.a.add(new c(r8, 0, 15000));
        return;
    }

    public static d a(Handler r1, Context r2) {
        return new d(r1, r2);
    }

    public void a() {
        q.a("[ScheduleTaskManager] execute, task size=" + this.a.size());
        Iterator<a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        r0.next().a();     // Catch: Throwable -> L8
        goto L4
    }
}
