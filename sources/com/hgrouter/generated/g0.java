package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.channel.plugins.multivideo.MultiVideoModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class g0 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.g0$a$a, reason: collision with other inner class name */
        class C0432a implements com.hgrouter.lifecycle.f.a {
            C0432a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new MultiVideoModuleLoader();
            }
        }

        static {
            a = new C0432a();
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
