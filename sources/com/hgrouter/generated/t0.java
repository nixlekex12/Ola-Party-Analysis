package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.match_game.MatchGameModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class t0 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.t0$a$a, reason: collision with other inner class name */
        class C0463a implements com.hgrouter.lifecycle.f.a {
            C0463a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new MatchGameModuleLoader();
            }
        }

        static {
            a = new C0463a();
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
