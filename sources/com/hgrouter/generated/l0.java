package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.teamup.list.TeamUpListModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class l0 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.l0$a$a, reason: collision with other inner class name */
        class C0447a implements com.hgrouter.lifecycle.f.a {
            C0447a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new TeamUpListModuleLoader();
            }
        }

        static {
            a = new C0447a();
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
