package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.ktvtool.KTVToolModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class b0 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.b0$a$a, reason: collision with other inner class name */
        class C0417a implements com.hgrouter.lifecycle.f.a {
            C0417a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new KTVToolModuleLoader();
            }
        }

        static {
            a = new C0417a();
        }
    }

    static {
        com.hgrouter.lifecycle.f.v(StartUpTiming.ON_APP_STARTUP_DELAY3S, b());
    }

    public static void a(Context r0) {
    }

    public static com.hgrouter.lifecycle.f.a b() {
        return a.a;
    }
}
