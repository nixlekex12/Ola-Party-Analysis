package com.duowan.hiyo.virtualscene.dfm;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.AabDfmConfig;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.IDFMService;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class VirtualDFMChecker {

    @NotNull
    public static final VirtualDFMChecker a = null;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function1 a;

        public a(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = com.yy.hiyo.aab.aop.a.a();
            k.w(VirtualDFMChecker.a, new VirtualDFMChecker$readCppLibPathFromFile$1$1(this.a, r0));
        }
    }

    static {
        a = new VirtualDFMChecker();
    }

    private VirtualDFMChecker() {
    }

    public static /* synthetic */ void a() {
        f();
    }

    public static final /* synthetic */ void b(VirtualDFMChecker r0, String r1, com.duowan.hiyo.virtualscene.dfm.a r2) {
        r0.d(r1, r2);
    }

    private final void d(String r5, com.duowan.hiyo.virtualscene.dfm.a r6) {
        if (p1.G(r5) == true) goto L5;
    L8:
        com.yy.hiyo.aab.a.c("VirtualDFMChecker", "check: all installed", new Object[0]);
        if (AabDfmConfig.a.d() == false) goto L11;
        com.yy.hiyo.aab.b.a.c();
    L11:
        r6.a().invoke(1);
        return;
    L5:
        if (w1.j0(r5) == true) goto L8;
        ToastUtils.q(g.b, x0.k(R.string.tips_error_status_touch), 1);
        r6.a().invoke(2);
        ((IDFMService) ServiceManagerProxy.getService(IDFMService.class)).iM(DFM.LIBIL2CPP);
        e();
        m.d("VirtualDFMChecker", "check: so not exist", new Object[0]);
    }

    private final void e() {
        u.q(new b());
    }

    private static final void f() {
        String r0 = x0.c().getApplicationInfo().nativeLibraryDir;     // Catch: Exception -> L16
        if (r0 == null) goto L15;
        File r1 = new File(r0);     // Catch: Exception -> L16
        if (r1.exists() == false) goto L26;
        Iterator r2 = kotlin.sequences.k.o(kotlin.io.g.p(r1, null, 1, null), VirtualDFMChecker$checkSoPathStatus$1$1$1.INSTANCE).iterator();     // Catch: Exception -> L16
    L8:
        if (r2.hasNext() == false) goto L28;
        if (Intrinsics.c(((File) r2.next()).getName(), "libil2cpp.so") == false) goto L8;
        com.yy.hiyo.aab.a.c("VirtualDFMChecker", "check: libil2cpp.so exist", new Object[0]);     // Catch: Exception -> L16
        if (p1.G(com.yy.hiyo.aab.aop.a.a()) == false) goto L8;
        com.yy.hiyo.aab.aop.a.e(null);     // Catch: Exception -> L16
    L28:
        return;
    L26:
        return;
    L15:
        return;
    }

    private final void h(Function1<? super String, Unit> r4) {
        if (u.O() == false) goto L5;
        u.S(new a(r4));
        return;
    L5:
        String r0 = com.yy.hiyo.aab.aop.a.a();
        k.w(a, new VirtualDFMChecker$readCppLibPathFromFile$1$1(r4, r0));
    }

    public static /* synthetic */ void j(VirtualDFMChecker r6, String r7, int r8, boolean r9, long r10, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        r10 = 0;
    L5:
        r6.i(r7, r8, r9, r10);
    }

    public final void c(@NotNull final com.duowan.hiyo.virtualscene.dfm.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (g() == false) goto L8;
        String r0 = com.yy.hiyo.aab.aop.a.b();
        if (p1.E(r0) == false) goto L7;
        h(new VirtualDFMChecker$check$1(r4));
    L9:
        e();
        return;
    L7:
        d(r0, r4);
        goto L9
    L8:
        com.yy.hiyo.aab.a.c("VirtualDFMChecker", "check: not all installed", new Object[0]);
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.a0;
        r1.obj = r4;
        v.r().v(r1);
        goto L9
    }

    public final boolean g() {
        boolean r0 = ((IDFMService) ServiceManagerProxy.getService(IDFMService.class)).Yl(DFM.LIBIL2CPP).isComplete();
        com.yy.hiyo.aab.a.c("VirtualDFMChecker", "isInstalled: " + r0, new Object[0]);
        return r0;
    }

    public final void i(@NotNull String r4, int r5, boolean r6, long r7) {
        Intrinsics.checkNotNullParameter(r4, "sceneId");
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "dfm_3d_stat");
        r0.f("ifield", r5);
        r0.f("ifieldtwo", r6 ? 1 : 0);
        r0.g("ifieldthree", r7);
        r0.h("sfield", r4);
        i.M(r0);
    }
}
