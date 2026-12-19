package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.bigface.BigFaceModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.f$a$a, reason: collision with other inner class name */
        class C0428a implements com.hgrouter.lifecycle.f.a {
            C0428a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new BigFaceModuleLoader();
            }
        }

        static {
            a = new C0428a();
        }
    }

    static {
        com.hgrouter.lifecycle.f.v(StartUpTiming.ON_APP_STARTUP_DELAY5S, b());
    }

    public static void a(Context r0) {
    }

    public static com.hgrouter.lifecycle.f.a b() {
        return a.a;
    }
}
