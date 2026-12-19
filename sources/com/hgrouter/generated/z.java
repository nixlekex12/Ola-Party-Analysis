package com.hgrouter.generated;

import android.content.Context;
import com.duowan.hiyo.soloshow.SoloShowModuleLoader;
import com.hgrouter.StartUpTiming;

/* JADX INFO: loaded from: classes3.dex */
public class z {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.z$a$a, reason: collision with other inner class name */
        class C0474a implements com.hgrouter.lifecycle.f.a {
            C0474a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new SoloShowModuleLoader();
            }
        }

        static {
            a = new C0474a();
        }
    }

    static {
        com.hgrouter.lifecycle.f.v(StartUpTiming.ON_APP_STARTUP, b());
    }

    public static void a(Context r0) {
    }

    public static com.hgrouter.lifecycle.f.a b() {
        return a.a;
    }
}
