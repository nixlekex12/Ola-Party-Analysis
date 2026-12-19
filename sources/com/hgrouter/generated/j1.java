package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.channel.module.recommend.ChannelListModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class j1 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.j1$a$a, reason: collision with other inner class name */
        class C0442a implements com.hgrouter.lifecycle.f.a {
            C0442a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new ChannelListModuleLoader();
            }
        }

        static {
            a = new C0442a();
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
