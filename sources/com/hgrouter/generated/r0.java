package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;

/* JADX INFO: loaded from: classes3.dex */
public class r0 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.r0$a$a, reason: collision with other inner class name */
        class C0459a implements com.hgrouter.lifecycle.f.a {
            C0459a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new com.yy.hiyo.tools.revenue.h();
            }
        }

        static {
            a = new C0459a();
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
