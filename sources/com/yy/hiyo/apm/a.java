package com.yy.hiyo.apm;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.apm.basicPerf.memory.DiffRamInfo;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;
    private static final boolean b = false;

    /* JADX INFO: renamed from: com.yy.hiyo.apm.a$a, reason: collision with other inner class name */
    public static final class C1031a implements com.yy.hiyo.apm.basicPerf.d {
        C1031a() {
        }

        @Override // com.yy.hiyo.apm.basicPerf.d
        public void a(@NotNull String r5, float r6, @NotNull DiffRamInfo r7) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r7, "ramInfo");
            if (g.f == true) goto L6;
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.h("perftype", "basic_perf");
            r0.f("ifield", g.e);
            r0.g("ifieldtwo", r7.getConsumeMemKb());
            r0.g("ifieldthree", r7.getTotalMemKb());
            r0.h("sfield", r5);
            r0.f("sfieldtwo", (int) r6);
            i.M(r0);
            return;
        }
    }

    public static final class b implements com.yy.hiyo.apm.pagespeed.a {
        b() {
        }
    }

    static {
        a = new a();
        if (g.f == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        b = r0;
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        r0 = false;
        goto L9
    }

    private a() {
    }

    private final void a() {
        com.yy.hiyo.apm.basicPerf.c.a.f(new C1031a());
    }

    private final void b() {
        PageSpeedMonitor.a.f(new b());
    }

    @JvmStatic
    public static final void c() {
        a r0 = a;
        r0.a();
        r0.b();
    }
}
