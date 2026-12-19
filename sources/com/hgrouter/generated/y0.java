package com.hgrouter.generated;

import android.content.Context;
import com.hago.android.discover.DiscoverModuleLoader;
import com.hgrouter.StartUpTiming;

/* JADX INFO: loaded from: classes3.dex */
public class y0 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.y0$a$a, reason: collision with other inner class name */
        class C0473a implements com.hgrouter.lifecycle.f.a {
            C0473a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new DiscoverModuleLoader();
            }
        }

        static {
            a = new C0473a();
        }
    }

    static {
        com.hgrouter.lifecycle.f.v(StartUpTiming.ON_MAIN_ACTIVITY_CREATE, b());
    }

    public static void a(Context r0) {
    }

    public static com.hgrouter.lifecycle.f.a b() {
        return a.a;
    }
}
