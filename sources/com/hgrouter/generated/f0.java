package com.hgrouter.generated;

import android.content.Context;
import com.hgrouter.StartUpTiming;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerModuleLoader;

/* JADX INFO: loaded from: classes3.dex */
public class f0 {

    private static class a {
        static final com.hgrouter.lifecycle.f.a a = null;

        /* JADX INFO: renamed from: com.hgrouter.generated.f0$a$a, reason: collision with other inner class name */
        class C0429a implements com.hgrouter.lifecycle.f.a {
            C0429a() {
            }

            @Override // com.hgrouter.lifecycle.f.a
            public com.hgrouter.lifecycle.h a() {
                return new ChannelDrawerModuleLoader();
            }
        }

        static {
            a = new C0429a();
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
