package com.yy.base.bridge;

import android.content.Context;
import androidx.annotation.Nullable;
import com.hgrouter.HgRouter;
import com.opensource.svgaplayer.SVGAParser;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.f0;
import com.yy.base.utils.x1;
import com.yy.yylite.commonbase.hiido.HiidoStatisInit;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes5.dex */
public final enum FrameworkBridge extends Enum<FrameworkBridge> {
    private static final /* synthetic */ FrameworkBridge[] $VALUES = null;
    public static final FrameworkBridge INSTANCE = null;
    private d externalConfig;

    class a implements com.yy.base.a.b {
        final /* synthetic */ FrameworkBridge a;

        a(FrameworkBridge r1) {
            this.a = r1;
        }

        @Override // com.yy.base.a.b
        public void a(String r1, String r2, Object... r3) {
            m.d(r1, r2, r3);
        }

        @Override // com.yy.base.a.b
        public void b(String r2, Throwable r3) {
            if (r3 == null) goto L4;
            String r4 = r3.getMessage();
        L5:
            m.w(r2, r4, new Object[0]);
            return;
        L4:
            r4 = null;
            goto L5
        }

        @Override // com.yy.base.a.b
        public void c(String r1, String r2, Object... r3) {
            m.d(r1, r2, r3);
        }

        @Override // com.yy.base.a.b
        public void d(String r1, String r2, Object... r3) {
        }

        @Override // com.yy.base.a.b
        public void d(String r1, Throwable r2) {
            m.e(r1, r2);
        }

        @Override // com.yy.base.a.b
        public void e(String r1, Throwable r2) {
            m.e(r1, r2);
        }

        @Override // com.yy.base.a.b
        public void i(String r1, String r2, Object... r3) {
            m.l(r1, r2, r3);
        }

        @Override // com.yy.base.a.b
        public void w(String r1, String r2, Object... r3) {
            m.w(r1, r2, r3);
        }
    }

    public interface b {
        c create(Context r1);
    }

    static {
        FrameworkBridge r0 = new FrameworkBridge("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new FrameworkBridge[]{r0};
    }

    private FrameworkBridge(String r1, int r2) {
        super(r1, r2);
    }

    private void setLogger() {
        com.yy.base.a.p(new a(this));
    }

    public static FrameworkBridge valueOf(String r1) {
        return (FrameworkBridge) Enum.valueOf(FrameworkBridge.class, r1);
    }

    public static FrameworkBridge[] values() {
        return (FrameworkBridge[]) $VALUES.clone();
    }

    public boolean canUseWebp() {
        if (com.yy.base.h.h(com.yy.base.g.b) == false) goto L15;
        if (x1.f != (-1)) goto L15;
        if (x1.C() == true) goto L9;
    L12:
        int r0 = 1;
    L13:
        x1.f = r0;
        goto L15
    L9:
        if (x1.x() == false) goto L12;
        r0 = 0;
    L15:
        if (x1.f != 1) goto L18;
        return true;
    L18:
        return false;
    }

    @Nullable
    public b getDialogLinkManagerCreator() {
        d r0 = this.externalConfig;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.e();
    }

    @Nullable
    public d getExternalConfig() {
        return this.externalConfig;
    }

    public ExecutorService getGraceExecutorService() {
        d r0 = this.externalConfig;
        if (r0 == null) goto L6;
        return r0.c();
    L6:
        return u.H();
    }

    @Nullable
    public c0 getServiceManager() {
        d r0 = this.externalConfig;
        if (r0 != null) goto L9;
        return null;
    L9:
        return r0.getServiceManager();
    L11:
        return null;
    }

    public void init(com.yy.base.bridge.a r3) {
        this.externalConfig = r3.b();
        setLogger();
        com.yy.base.memoryrecycle.a.b(new k());
        com.yy.base.utils.bridge.d.f(new l());
        com.yy.framework.bridge.b.d(new com.yy.base.bridge.b());
        com.yy.base.a.d = r3.c();
        com.yy.base.a.b = r3.a();
        com.yy.base.f.r(u.H());
        com.yy.base.f.q(u.C());
        SVGAParser.f.b((ThreadPoolExecutor) u.H());
        HiidoStatisInit.INSTANCE.init(this.externalConfig.d());
        f0.a.a(new e());
        if (com.yy.base.g.a == false) goto L5;
        HgRouter.r(this.externalConfig.f());
    L5:
        m.l("FrameworkBridge", "FrameworkBridge init", new Object[0]);
    }

    public Boolean repairSubSoNotFound() {
        d r0 = this.externalConfig;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L9:
        return Boolean.valueOf(r1);
    L5:
        if (r0.g() == false) goto L7;
        r1 = true;
        goto L9
    }
}
