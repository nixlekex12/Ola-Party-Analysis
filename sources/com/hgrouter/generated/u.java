package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.channel.plugins.radio.lunmic.LoopMicModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class u {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.u$a$a, reason: collision with other inner class name */
        class C0464a implements com.hgrouter.lifecycle.f.a {
            C0464a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new LoopMicModuleLoader();
            }
        }

        static {
            a = new C0464a();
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
