package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.channel.plugins.micup.MicUpModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class a1 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.a1$a$a, reason: collision with other inner class name */
        class C0415a implements com.hgrouter.lifecycle.f.a {
            C0415a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new MicUpModuleLoader();
            }
        }

        static {
            a = new C0415a();
        }
    }

    static {
        com.hgrouter.lifecycle.f.v(StartUpTiming.ON_APP_STARTUP_DELAY1S, b());
    }

    public static void a(Context r0) {
    }

    public static com.hgrouter.lifecycle.f.a b() {
        return a.a;
    }
}
