package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.joyy.hiyo.setting.SettingModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class f1 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.f1$a$a, reason: collision with other inner class name */
        class C0430a implements com.hgrouter.lifecycle.f.a {
            C0430a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new SettingModuleLoader();
            }
        }

        static {
            a = new C0430a();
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
