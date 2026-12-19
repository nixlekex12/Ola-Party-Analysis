package com.yy.hiyo.module.performancemonitor.perfcollect.global;

import com.yy.appbase.data.GlobalPerItemBean;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;

/* JADX INFO: loaded from: classes8.dex */
public class b extends com.yy.hiyo.module.performancemonitor.perfcollect.global.a implements com.yy.base.utils.json.c {
    private static final boolean c = false;
    private j b;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ b c;

        a(b r1, String r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            GlobalPerItemBean r0 = this.c.a.a(3, 0, 0, this.a, this.b);
            this.c.a.b(r0);
        }
    }

    static {
        c = com.yy.base.utils.g.e();
    }

    public b(f r2) {
        super(r2);
        this.b = u.n(true, false);
    }

    private void o(Runnable r4) {
        this.b.execute(r4, 0);
    }

    private boolean p(String r3) {
        boolean r0 = u.O();
        o(new a(this, r3, r0));
        boolean r4 = com.yy.base.g.a;
        return r0;
    }

    @Override // com.yy.base.utils.json.c
    public void c(String r7) {
        boolean r0 = p(r7);
        if (c == true) goto L5;
        return;
    L5:
        if (r0 == false) goto L7;
        m.d("PerfApm_DataParserMonitor", "isMainThread = %s %s", new Object[]{Boolean.TRUE, r7});
        return;
    L7:
        m.l("PerfApm_DataParserMonitor", "isMainThread = %s %s", new Object[]{Boolean.FALSE, r7});
    }

    public void q() {
        if (d1.g("global_data_parse_monitor", false) == true) goto L7;
        if (com.yy.base.utils.g.e() == true) goto L7;
    L9:
        b r0 = null;
    L10:
        com.yy.base.utils.json.a.n(r0);
        return;
    L7:
        if (this.a == null) goto L9;
        r0 = this;
        goto L10
    }

    public void r() {
        com.yy.base.utils.json.a.n(null);
    }
}
