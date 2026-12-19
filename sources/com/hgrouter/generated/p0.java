package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;

/* JADX INFO: loaded from: classes3.dex */
public class p0 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.p0$a$a, reason: collision with other inner class name */
        class C0455a implements com.hgrouter.lifecycle.f.a {
            C0455a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new com.yy.hiyo.emotion.d();
            }
        }

        static {
            a = new C0455a();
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
