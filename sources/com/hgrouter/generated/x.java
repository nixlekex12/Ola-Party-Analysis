package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;

/* JADX INFO: loaded from: classes3.dex */
public class x {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.x$a$a, reason: collision with other inner class name */
        class C0470a implements com.hgrouter.lifecycle.f.a {
            C0470a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new com.yy.hiyo.component.publicscreen.p();
            }
        }

        static {
            a = new C0470a();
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
