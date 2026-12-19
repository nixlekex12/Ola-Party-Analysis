package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.HgRouter;

/* JADX INFO: loaded from: classes3.dex */
public class h {

    class a implements com.hgrouter.lifecycle.flow.b {
        a() {
        }

        @Override // com.hgrouter.lifecycle.flow.b
        public String N7() {
            return "com.hgrouter.lifecycle.AppLifeCycleKt.onAppCreate();";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.hgrouter.lifecycle.g.a();
        }
    }

    class b implements com.hgrouter.lifecycle.flow.b {
        b() {
        }

        @Override // com.hgrouter.lifecycle.flow.b
        public String N7() {
            return "com.hgrouter.lifecycle.AppLifeCycleKt.onAppDestroy();";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.hgrouter.lifecycle.g.b();
        }
    }

    class c implements com.hgrouter.lifecycle.flow.b {
        c() {
        }

        @Override // com.hgrouter.lifecycle.flow.b
        public String N7() {
            return "com.hgrouter.lifecycle.AppLifeCycleKt.onAppStartup();";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.hgrouter.lifecycle.g.c();
        }
    }

    class d implements com.hgrouter.lifecycle.flow.b {
        d() {
        }

        @Override // com.hgrouter.lifecycle.flow.b
        public String N7() {
            return "com.hgrouter.lifecycle.AppLifeCycleKt.onAppStartupDelay10s();";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.hgrouter.lifecycle.g.d();
        }
    }

    class e implements com.hgrouter.lifecycle.flow.b {
        e() {
        }

        @Override // com.hgrouter.lifecycle.flow.b
        public String N7() {
            return "com.hgrouter.lifecycle.AppLifeCycleKt.onAppStartupDelay1s();";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.hgrouter.lifecycle.g.e();
        }
    }

    class f implements com.hgrouter.lifecycle.flow.b {
        f() {
        }

        @Override // com.hgrouter.lifecycle.flow.b
        public String N7() {
            return "com.hgrouter.lifecycle.AppLifeCycleKt.onAppStartupDelay3s();";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.hgrouter.lifecycle.g.f();
        }
    }

    class g implements com.hgrouter.lifecycle.flow.b {
        g() {
        }

        @Override // com.hgrouter.lifecycle.flow.b
        public String N7() {
            return "com.hgrouter.lifecycle.AppLifeCycleKt.onAppStartupDelay5s();";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.hgrouter.lifecycle.g.g();
        }
    }

    /* JADX INFO: renamed from: com.hgrouter.generated.h$h, reason: collision with other inner class name */
    class C0434h implements com.hgrouter.lifecycle.flow.b {
        C0434h() {
        }

        @Override // com.hgrouter.lifecycle.flow.b
        public String N7() {
            return "com.hgrouter.lifecycle.AppLifeCycleKt.onBeforeMainActivityCreate();";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.hgrouter.lifecycle.g.h();
        }
    }

    class i implements com.hgrouter.lifecycle.flow.b {
        i() {
        }

        @Override // com.hgrouter.lifecycle.flow.b
        public String N7() {
            return "com.hgrouter.lifecycle.AppLifeCycleKt.onMainActivityCreate();";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.hgrouter.lifecycle.g.i();
        }
    }

    public static void a(Context r5) {
        com.hgrouter.lifecycle.flow.a r6 = HgRouter.e();
        r6.b(new com.hgrouter.lifecycle.flow.e(false, "app_lifecycle_onAppCreate", "hgroute_app_created", new a()));
        r6.b(new com.hgrouter.lifecycle.flow.e(false, "app_lifecycle_onAppDestroy", "hgroute_app_destroyed", new b()));
        r6.b(new com.hgrouter.lifecycle.flow.e(false, "app_lifecycle_onAppStartup", "hgroute_app_startup", new c()));
        r6.b(new com.hgrouter.lifecycle.flow.e(false, "app_lifecycle_onAppStartupDelay10s", "hgroute_app_startup_delay_10s", new d()));
        r6.b(new com.hgrouter.lifecycle.flow.e(false, "app_lifecycle_onAppStartupDelay1s", "hgroute_app_startup_delay_1s", new e()));
        r6.b(new com.hgrouter.lifecycle.flow.e(false, "app_lifecycle_onAppStartupDelay3s", "hgroute_app_startup_delay_3s", new f()));
        r6.b(new com.hgrouter.lifecycle.flow.e(false, "app_lifecycle_onAppStartupDelay5s", "hgroute_app_startup_delay_5s", new g()));
        r6.b(new com.hgrouter.lifecycle.flow.e(false, "app_lifecycle_onBeforeMainActivityCreate", "hgroute_before_main_activity_create", new C0434h()));
        r6.b(new com.hgrouter.lifecycle.flow.e(false, "app_lifecycle_onMainActivityCreate", "hgroute_main_activity_created", new i()));
    }
}
