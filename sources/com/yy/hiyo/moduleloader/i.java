package com.yy.hiyo.moduleloader;

import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.aab.DMFLaunchController;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.AabDfmConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r1;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.DFMInfo;
import com.yy.hiyo.aab.IDFMService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class i implements com.yy.hiyo.main.base.b, h {
    private long a;
    private HashMap<String, com.yy.appbase.core.c> b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private final IDFMService i;
    private com.yy.base.event.kvo.helper.a j;
    private m k;
    private List<com.yy.hiyo.main.base.a> l;
    private HashMap<DFM, Class> m;

    class a implements Runnable {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.moduleloader.wrapper.g.p();
        }
    }

    class b implements com.yy.framework.core.p {
        final /* synthetic */ com.yy.appbase.aab.b a;
        final /* synthetic */ int[] b;
        final /* synthetic */ i c;

        b(i r1, com.yy.appbase.aab.b r2, int[] r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.p
        public com.yy.framework.core.b a(com.yy.framework.core.m r4) {
            DMFLaunchController r5 = this.a.c(r4, this.b);
            if (i.b(this.c) != null) goto L5;
            i.c(this.c, new HashMap());
        L5:
            i.b(this.c).put(this.a.d(), r5.getClass());
            return r5;
        }
    }

    class c implements f {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.moduleloader.f
        public boolean a() {
            return i.e(this.a);
        }

        @Override // com.yy.hiyo.moduleloader.f
        public boolean b() {
            return i.d(this.a);
        }
    }

    public i(IDFMService r3) {
        this.b = new HashMap();
        this.c = false;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = false;
        this.l = new ArrayList(1);
        this.a = System.currentTimeMillis();
        this.i = r3;
        this.l.add(new e(this));
        m();
    }

    static /* synthetic */ HashMap b(i r0) {
        return r0.m;
    }

    static /* synthetic */ HashMap c(i r0, HashMap r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ boolean d(i r0) {
        return r0.h;
    }

    static /* synthetic */ boolean e(i r0) {
        return r0.c;
    }

    private com.yy.appbase.core.c f(com.yy.appbase.aab.b r13) {
        com.yy.base.logger.m.l("ModuleLoadersManager", "createDfRealModule dfmFakeModuleLoader: %s", new Object[]{r13.d()});
        com.yy.appbase.core.c r1 = r13.f();     // Catch: NoClassDefFoundError -> L5
    L7:
        com.yy.base.logger.m.l("ModuleLoadersManager", "createDfRealModule create success. df: %s", new Object[]{r13.d()});
        o(r13.d(), 1, true, "new success", "");
        return r1;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("ModuleLoadersManager", "createDfRealModule", e, new Object[0]);
        o(r13.d(), 1, false, e.getMessage(), e.getMessage());
        com.yy.hiyo.aab.b.a.c();
        r1 = p(r13);
        goto L7
    }

    private m g() {
        if (this.k != null) goto L6;
        this.k = new m(this, new c(this));
    L6:
        return this.k;
    }

    private synchronized void h(int r4) {
        monitor-enter(this);
        this.a = System.currentTimeMillis();     // Catch: Throwable -> L12
        Iterator<String> r0 = this.b.keySet().iterator();     // Catch: Throwable -> L12
    L5:
        if (r0.hasNext() == false) goto L10;
        String r1 = r0.next();     // Catch: Throwable -> L12
        com.yy.appbase.core.c r2 = this.b.get(r1);     // Catch: Throwable -> L12
        r2.handleTimeEvent(r4);     // Catch: Throwable -> L12
        if ((r2 instanceof com.yy.appbase.aab.b) == false) goto L5;
        r2.storeTimeEvent(r4);     // Catch: Throwable -> L12
        goto L5
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private String k(com.yy.appbase.aab.b r10, Throwable r11) {
        String r0 = r11.getMessage();
        if (TextUtils.isEmpty(r0) == false) goto L7;
        o(r10.d(), 3, false, "msg empty", r11.getClass().getName());
        return "";
    L7:
        if (r0.contains("ClassNotFoundException") == false) goto L10;
        return r0.substring(r0.indexOf("java.lang.ClassNotFoundException: ") + 34);
    L10:
        if (r0.contains("NoClassDefFoundError") == false) goto L17;
        int r12 = r0.indexOf("java.lang.NoClassDefFoundError: Failed resolution of: L");
        int r2 = r0.length();
        if (r0.endsWith(";") == false) goto L14;
        r2 = r0.length() - 1;
    L14:
        int r13 = r12 + 55;
    L23:
        return r0.substring(r13, r2).replace("/", ".");
    L17:
        if (r0.contains("Failed resolution of: L") == false) goto L24;
        int r14 = r0.indexOf("Failed resolution of: L");
        r2 = r0.length();
        if (r0.endsWith(";") == false) goto L21;
        r2 = r0.length() - 1;
    L21:
        r13 = r14 + 23;
        goto L23
    L24:
        return "";
    }

    private com.yy.appbase.core.c l(com.yy.appbase.aab.b r18, Throwable r19) {
        String r0 = r18.b();
        if (p1.E(r0) == false) goto L5;
        r0 = k(r18, r19);
    L5:
        String r4 = r0;
        if (TextUtils.isEmpty(r4) == false) goto L8;
        o(r18.d(), 3, false, "not found className. " + r19.getMessage(), r19.getClass().getName());
        r1.c(r19);
    L8:
        String r5 = "normal Class.forName(clsName)";
        com.yy.appbase.core.c r6 = null;
        Class<?> r8 = Class.forName(r4);     // Catch: ClassNotFoundException -> L11
        ClassNotFoundException e = null;
    L14:
        if (r8 != null) goto L20;
        r5 = "Class.forName(clsName, true, getClass().getClassLoader())";
        r8 = Class.forName(r4, true, getClass().getClassLoader());     // Catch: ClassNotFoundException -> L18
    L18:
        e = e;
        com.yy.base.logger.m.c("ModuleLoadersManager", "reflectCreateDfRealModule, Class.forName(clsName, true, getClass().getClassLoader())", r19, new Object[0]);
        o(r18.d(), 3, false, e.getMessage(), "Class.forName(clsName, true, getClass().getClassLoader())");
    L20:
        if (r8 != null) goto L26;
        r5 = "Class.forName(clsName, true, RuntimeContext.sApplicationContext.getClassLoader())";
        r8 = Class.forName(r4, true, com.yy.base.g.b.getClassLoader());     // Catch: ClassNotFoundException -> L24
    L24:
        e = e;
        com.yy.base.logger.m.c("ModuleLoadersManager", "reflectCreateDfRealModule, Class.forName(clsName, true, RuntimeContext.sApplicationContext.getClassLoader())", r19, new Object[0]);
        o(r18.d(), 3, false, e.getMessage(), "Class.forName(clsName, true, RuntimeContext.sApplicationContext.getClassLoader())");
    L26:
        if (r8 == null) goto L58;
    L33:
        if (r8 != null) goto L39;
        r5 = "RuntimeContext.sApplicationContext.getClassLoader().loadClass(clsName)";
        r8 = com.yy.base.g.b.getClassLoader().loadClass(r4);     // Catch: ClassNotFoundException -> L37
    L37:
        e = e;
        com.yy.base.logger.m.c("ModuleLoadersManager", "reflectCreateDfRealModule, RuntimeContext.sApplicationContext.getClassLoader().loadClass(clsName)", r19, new Object[0]);
        o(r18.d(), 3, false, e.getMessage(), "RuntimeContext.sApplicationContext.getClassLoader().loadClass(clsName)");
    L39:
        if (r8 != null) goto L45;
        r5 = "ClassLoader.getSystemClassLoader().loadClass(clsName)";
        r8 = ClassLoader.getSystemClassLoader().loadClass(r4);     // Catch: ClassNotFoundException -> L43
    L43:
        e = e;
        com.yy.base.logger.m.c("ModuleLoadersManager", "reflectCreateDfRealModule, ClassLoader.getSystemClassLoader().loadClass(clsName)", r19, new Object[0]);
        String r15 = "ClassLoader.getSystemClassLoader().loadClass(clsName)";
        o(r18.d(), 3, false, e.getMessage(), r15);
    L46:
        com.yy.base.logger.m.l("ModuleLoadersManager", "reflectCreateDfRealModule clsInstance: %s, scene: %s", new Object[]{r8, r15});
        if (r8 != null) goto L70;
        r1.c(e);
    L56:
        com.yy.base.logger.m.l("ModuleLoadersManager", "reflectCreateDfRealModule create success. df: %s, scene: %s", new Object[]{r18.d(), r15});
        o(r18.d(), 3, true, "", r15);
        return r6;
    L70:
        r6 = (com.yy.appbase.core.c) r8.newInstance();     // Catch: InstantiationException -> L50 Throwable -> L52
    L52:
        e = move-exception;
        throw new RuntimeException(e);
    L45:
        r15 = r5;
        goto L46
    L58:
        ClassLoader r10 = getClass().getClassLoader();     // Catch: ClassNotFoundException -> L31
        if (r10 == null) goto L33;
        r5 = "getClass().getClassLoader().loadClass(clsName)";
        r8 = r10.loadClass(r4);     // Catch: ClassNotFoundException -> L31
    L31:
        e = e;
        com.yy.base.logger.m.c("ModuleLoadersManager", "reflectCreateDfRealModule, " + r5, r19, new Object[0]);
        o(r18.d(), 3, false, e.getMessage(), r5);
    L11:
        e = move-exception;
        com.yy.base.logger.m.c("ModuleLoadersManager", "reflectCreateDfRealModule, normal Class.forName(clsName)", r19, new Object[0]);
        o(r18.d(), 3, false, e.getMessage(), "normal Class.forName(clsName)");
        e = e;
        r8 = null;
        goto L14
    }

    private void m() {
        DFM[] r0 = DFM.values();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L11;
        DFM r4 = r0[r3];
        DFMInfo r5 = this.i.Yl(r4);
        com.yy.base.logger.m.l("ModuleLoadersManager", "registerAabListener AabDFInfo: %s", new Object[]{r5});
        if (r5.isComplete() == true) goto L10;
        if (this.j != null) goto L9;
        this.j = new com.yy.base.event.kvo.helper.a(this);
    L9:
        this.j.e(r4.getModuleName(), r5);
    L10:
        r3 = r3 + 1;
        goto L3
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void n(DFMInfo r17) {
        Iterator<Map.Entry<String, com.yy.appbase.core.c>> r9 = this.b.entrySet().iterator();
        boolean r0 = false;
    L4:
        if (r9.hasNext() == false) goto L20;
        Map.Entry<String, com.yy.appbase.core.c> r1 = r9.next();
        com.yy.appbase.core.c r13 = r1.getValue();
        if ((r13 instanceof com.yy.appbase.aab.b) == false) goto L4;
        com.yy.appbase.aab.b r2 = (com.yy.appbase.aab.b) r13;
        if (r2.d() != r17.getDfm()) goto L4;
        String r14 = r1.getKey();
        com.yy.base.logger.m.l("ModuleLoadersManager", "found fake className: %s, module for %s", new Object[]{r14, r17});
        com.yy.appbase.core.c r3 = null;
        com.yy.base.logger.m.l("ModuleLoadersManager", "replaceModule create module for %s", new Object[]{r17});     // Catch: Exception -> L12
        r3 = f(r2);     // Catch: Exception -> L12
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).I(Collections.singletonList(this.m.get(r2.d())));     // Catch: Exception -> L12
        this.m.remove(r2.d());     // Catch: Exception -> L12
    L17:
        if (r3 == null) goto L19;
        com.yy.base.logger.m.l("ModuleLoadersManager", "replaceModule create module success info: %s", new Object[]{r17});
        this.b.put(r14, r3);
        r13.replayTimeEvent(r3);
    L19:
        r0 = true;
    L12:
        e = move-exception;
        com.yy.appbase.core.c r15 = r3;
        if (AabDfmConfig.a.b() == false) goto L16;
        r17.setState(DFMInfo.State.LOAD_MODULE_FAIL);
        com.yy.base.logger.m.c("ModuleLoadersManager", "replaceModule catch create module fail", e, new Object[0]);
        o(r17.getDfm(), 101, false, e.getMessage(), e.getClass().getName());
    L16:
        r3 = r15;
        goto L17
    L20:
        if (r0 == true) goto L32;
        com.yy.base.logger.m.l("ModuleLoadersManager", "no found fake module for %s", new Object[]{r17});
        return;
    }

    private void o(DFM r4, int r5, boolean r6, String r7, String r8) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "dfm_load_create_loader");
        r0.h("sfield", "create_module");
        r0.h("sfieldtwo", r4.getModuleName());
        r0.f("ifield", r5);
        r0.f("ifieldtwo", r6 ? 1 : 0);
        r0.h("sfieldthree", r7);
        r0.h("sfieldfour", r8);
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    private com.yy.appbase.core.c p(com.yy.appbase.aab.b r12) {
        com.yy.appbase.core.c r2 = r12.f();     // Catch: Throwable -> L5
    L7:
        com.yy.base.logger.m.l("ModuleLoadersManager", "retryCreateDfRealModule create success. df: %s", new Object[]{r12.d()});
        o(r12.d(), 2, true, "", null);
        return r2;
    L5:
        th = move-exception;
        com.yy.base.logger.m.c("ModuleLoadersManager", "retryCreateDfRealModule", th, new Object[0]);
        o(r12.d(), 2, false, th.getMessage(), th.getClass().getName());
        r2 = l(r12, th);
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.yy.appbase.core.c] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.yy.appbase.core.c] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // com.yy.hiyo.moduleloader.h
    public synchronized void a(String r12, com.yy.appbase.core.c r13) {
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L4:
        if (this.b != null) goto L6;
        this.b = new HashMap();     // Catch: Throwable -> L29
    L6:
        if (r13 != 0) goto L10;
        monitor-exit(this);
        return;
    L10:
        if (this.b.get(r12) == null) goto L14;
        com.yy.base.logger.m.l("ModuleLoadersManager", "hasLoaded:%s", new Object[]{r12});     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L14:
        boolean r0 = r13 instanceof com.yy.appbase.aab.b;     // Catch: Throwable -> L29
        ?? r14 = r13;
        if (r0 == false) goto L26;
        com.yy.appbase.aab.b r1 = (com.yy.appbase.aab.b) r13;     // Catch: Throwable -> L29
        String r3 = r1.d().getModuleName();     // Catch: Throwable -> L29
        DFMInfo r4 = this.i.Yl(r1.d());     // Catch: Throwable -> L29
        if (r4.isComplete() == true) goto L33;
        com.yy.base.logger.m.l("ModuleLoadersManager", " not install className: %s, aab: %s  register launch Controller", new Object[]{r12, r3});     // Catch: Throwable -> L29
        int[] r2 = r1.e();     // Catch: Throwable -> L29
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r2, null, r1.a(), new b(this, r1, r2));     // Catch: Throwable -> L29
        r14 = r13;
        goto L26
    L33:
        r13 = f(r1);     // Catch: Exception -> L21 Throwable -> L29
        com.yy.base.logger.m.l("ModuleLoadersManager", " had installed className: %s, aab: %s", new Object[]{r12, r3});     // Catch: Exception -> L21 Throwable -> L29
        r14 = r13;
    L21:
        e = move-exception;
        r14 = r13;
        if (AabDfmConfig.a.b() == false) goto L26;
        r4.setState(DFMInfo.State.LOAD_MODULE_FAIL);     // Catch: Throwable -> L29
        com.yy.base.logger.m.c("ModuleLoadersManager", "initModuleLoader catch create module fail", e, new Object[0]);     // Catch: Throwable -> L29
        o(r4.getDfm(), 100, false, e.getMessage(), e.getClass().getName());     // Catch: Throwable -> L29
        r14 = r13;
    L26:
        this.b.put(r12, (com.yy.appbase.core.c) r14);     // Catch: Throwable -> L29
        monitor-exit(this);
    }

    @Override // com.yy.hiyo.main.base.a
    public synchronized void afterEnvInit() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.c == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        com.yy.base.logger.m.l("ModuleLoadersManager", "afterEnvInit!距离上个事件  %d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - this.a)});     // Catch: Throwable -> L14
        Iterator<com.yy.hiyo.main.base.a> r0 = this.l.iterator();     // Catch: Throwable -> L14
    L9:
        if (r0.hasNext() == false) goto L11;
        r0.next().afterEnvInit();     // Catch: Throwable -> L14
        goto L9
    L11:
        h(com.yy.appbase.core.a.AFTER_ENV_INIT);     // Catch: Throwable -> L14
        this.c = true;     // Catch: Throwable -> L14
        com.yy.base.env.l.f889J = true;     // Catch: Throwable -> L14
        z.i().l(y.a(a0.c0));     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    @Override // com.yy.hiyo.main.base.b
    public synchronized void ensureKvoModuleRegister() {
        monitor-enter(this);
        h(com.yy.appbase.core.a.ENSURE_KVO_MODULE);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void i(int r2) {
        g().onMsgHanderNotFind(r2);
    }

    @Override // com.yy.hiyo.main.base.a
    public synchronized void initModuleAfterStartup() {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.d == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        com.yy.base.logger.m.l("ModuleLoadersManager", "initModuleAfterStartup!距离上个事件  %d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - this.a)});     // Catch: Throwable -> L18
        Iterator<com.yy.hiyo.main.base.a> r0 = this.l.iterator();     // Catch: Throwable -> L18
    L9:
        if (r0.hasNext() == false) goto L11;
        r0.next().initModuleAfterStartup();     // Catch: Throwable -> L18
        goto L9
    L11:
        h(com.yy.appbase.core.d.AFTER_STARTUP);     // Catch: Throwable -> L18
        this.d = true;     // Catch: Throwable -> L18
        if (e0.j() == false) goto L14;
    L15:
        u.q(new a(this));     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
        return;
    L14:
        if (com.yy.base.g.f == false) goto L16;
        goto L15
    }

    @Override // com.yy.hiyo.main.base.a
    public synchronized void initModuleAfterStartupFiveSecond() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.g == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        com.yy.base.logger.m.l("ModuleLoadersManager", "initModuleAfterStartupFiveSecond!距离上个事件  %d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - this.a)});     // Catch: Throwable -> L14
        Iterator<com.yy.hiyo.main.base.a> r0 = this.l.iterator();     // Catch: Throwable -> L14
    L9:
        if (r0.hasNext() == false) goto L11;
        r0.next().initModuleAfterStartupFiveSecond();     // Catch: Throwable -> L14
        goto L9
    L11:
        h(com.yy.appbase.core.b.AFTER_STARTUP_FIVE_SECOND);     // Catch: Throwable -> L14
        this.g = true;     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    @Override // com.yy.hiyo.main.base.a
    public synchronized void initModuleAfterStartupOneSecond() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.e == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        com.yy.base.logger.m.l("ModuleLoadersManager", "initModuleAfterStartupOneSecond!距离上个事件  %d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - this.a)});     // Catch: Throwable -> L14
        Iterator<com.yy.hiyo.main.base.a> r0 = this.l.iterator();     // Catch: Throwable -> L14
    L9:
        if (r0.hasNext() == false) goto L11;
        r0.next().initModuleAfterStartupOneSecond();     // Catch: Throwable -> L14
        goto L9
    L11:
        h(com.yy.appbase.core.e.AFTER_STARTUP_ONE_SECOND);     // Catch: Throwable -> L14
        this.e = true;     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    @Override // com.yy.hiyo.main.base.a
    public synchronized void initModuleAfterStartupTenSecond() {
        monitor-enter(this);
        com.yy.base.logger.m.l("ModuleLoadersManager", "initModuleAfterStartupTenSecond!距离上个事件  %d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - this.a)});     // Catch: Throwable -> L10
        Iterator<com.yy.hiyo.main.base.a> r0 = this.l.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().initModuleAfterStartupTenSecond();     // Catch: Throwable -> L10
        goto L5
    L7:
        h(com.yy.appbase.core.b.AFTER_STARTUP_TEN_SECOND);     // Catch: Throwable -> L10
        this.h = true;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.main.base.a
    public synchronized void initModuleAfterStartupThreeSecond() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.f == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        com.yy.base.logger.m.l("ModuleLoadersManager", "initModuleAfterStartupThreeSecond!距离上个事件  %d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - this.a)});     // Catch: Throwable -> L14
        Iterator<com.yy.hiyo.main.base.a> r0 = this.l.iterator();     // Catch: Throwable -> L14
    L9:
        if (r0.hasNext() == false) goto L11;
        r0.next().initModuleAfterStartupThreeSecond();     // Catch: Throwable -> L14
        goto L9
    L11:
        h(com.yy.appbase.core.b.AFTER_STARTUP_THREE_SECOND);     // Catch: Throwable -> L14
        this.f = true;     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    @Override // com.yy.hiyo.main.base.a
    public synchronized void initModuleDeforeStartup() {
        monitor-enter(this);
        Iterator<com.yy.hiyo.main.base.a> r0 = this.l.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().initModuleDeforeStartup();     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void j(Class r2) {
        g().onServiceNotFind(r2);
    }

    @Override // com.yy.hiyo.main.base.b
    public void onActivityResult(int r1, int r2, Intent r3) {
        com.yy.hiyo.moduleloader.wrapper.g.l(r1, r2, r3);
    }

    @KvoMethodAnnotation(name = "kvo_dfm_state", priority = 1, sourceClass = DFMInfo.class, thread = 1)
    void onDfmStatusChanged(com.yy.base.event.kvo.b r4) {
        DFMInfo r5 = (DFMInfo) r4.t();
        com.yy.base.logger.m.l("DFM", "kvo_dfm_state moduleloader onDFMStatusChanged info: %s", new Object[]{r5});
        if (r5.isComplete() == false) goto L6;
        n(r5);
        return;
    }

    @Override // com.yy.hiyo.main.base.b
    public void onMainActivityCreate(FragmentActivity r1) {
        com.yy.hiyo.moduleloader.wrapper.g.m(r1);
    }

    @Override // com.yy.hiyo.main.base.b
    public void onMainActivityCreated() {
        com.yy.hiyo.moduleloader.wrapper.g.n();
    }

    @Override // com.yy.hiyo.main.base.b
    public void onMainActivityDestroy() {
        com.yy.hiyo.moduleloader.wrapper.g.o();
    }
}
