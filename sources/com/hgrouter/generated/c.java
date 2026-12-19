package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.virtualmetabolt.VirtualMetaBoltModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.c$a$a, reason: collision with other inner class name */
        class C0419a implements com.hgrouter.lifecycle.f.a {
            C0419a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new VirtualMetaBoltModuleLoader();
            }
        }

        static {
            a = new C0419a();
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
