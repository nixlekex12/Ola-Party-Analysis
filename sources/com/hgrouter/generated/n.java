package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.game.moduleloader.GameModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class n {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.n$a$a, reason: collision with other inner class name */
        class C0451a implements com.hgrouter.lifecycle.f.a {
            C0451a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new GameModuleLoader();
            }
        }

        static {
            a = new C0451a();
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
