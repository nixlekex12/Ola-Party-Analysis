package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.cactivity.ChannelActivityModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class y {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.y$a$a, reason: collision with other inner class name */
        class C0472a implements com.hgrouter.lifecycle.f.a {
            C0472a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new ChannelActivityModuleLoader();
            }
        }

        static {
            a = new C0472a();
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
