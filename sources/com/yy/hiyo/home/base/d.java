package com.yy.hiyo.home.base;

import com.yy.framework.core.m;
import com.yy.webservice.event.JsEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface d extends com.hgrouter.service.b {

    @NotNull
    public static final a X7 = null;

    public static final class a {
        static final /* synthetic */ a a = null;
        private static boolean b;

        static {
            a = new a();
        }

        private a() {
        }

        public final boolean a() {
            return b;
        }

        public final void b(boolean r1) {
            b = r1;
        }
    }

    static {
        X7 = a.a;
    }

    @NotNull
    JsEvent[] qC(@NotNull m r1);
}
