package com.hgrouter.navigate.hagowindow;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import androidx.annotation.NonNull;
import com.hgrouter.HgRouter;
import com.hgrouter.navigate.common.c;
import com.hgrouter.navigate.core.e;
import com.hgrouter.navigate.core.f;
import com.hgrouter.navigate.core.h;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.service.g;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public class HagoWindowHandler extends f {

    @NonNull
    private String b;

    @NonNull
    private final Class c;

    public static class InstantiationException extends AndroidRuntimeException {
        public InstantiationException(String r1, Exception r2) {
            super(r1, r2);
        }
    }

    public <T extends AbstractWindow> HagoWindowHandler(@NonNull Class<T> r1) {
        this.c = r1;
        this.b = r1.getName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractWindow f(Class<AbstractWindow> r3, Bundle r4) {
        AbstractWindow r1 = r3.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: InvocationTargetException -> L9 NoSuchMethodException -> L12 IllegalAccessException -> L15 java.lang.InstantiationException -> L17
        if (r4 == null) goto L8;
        r4.setClassLoader(r1.getClass().getClassLoader());     // Catch: InvocationTargetException -> L9 NoSuchMethodException -> L12 IllegalAccessException -> L15 java.lang.InstantiationException -> L17
        if ((r1 instanceof c) == false) goto L8;
        ((c) r1).setArguments(r4);     // Catch: InvocationTargetException -> L9 NoSuchMethodException -> L12 IllegalAccessException -> L15 java.lang.InstantiationException -> L17
    L8:
        return r1;
    L15:
        e = e;
    L19:
        throw new InstantiationException("Unable to instantiate window " + r3.getName() + ": make sure class name exists, is public, and has an empty constructor that is public", e);
    L17:
        e = e;
    L12:
        e = move-exception;
        throw new InstantiationException("Unable to instantiate window " + r3.getName() + ": could not find window constructor", e);
    L9:
        e = move-exception;
        throw new InstantiationException("Unable to instantiate window " + r3.getName() + ": calling window constructor caused an exception", e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hgrouter.navigate.core.f
    protected void d(@NonNull h r8, @NonNull e r9) {
        if (TextUtils.isEmpty(this.b) == false) goto L8;
        String r10 = "HagoWindowHandler.handleInternal()应返回的带有ClassName";
    L5:
        com.yy.base.a.f("HagoWindowHandler", r10);
        r9.onComplete(400);
        return;
    L8:
        if ((r8 instanceof b) == true) goto L10;
        r10 = "HagoWindow UriRequest应是HagoUriRequest实例";
        goto L5
    L10:
        g r0 = (g) HgRouter.g(g.class);
        if (r0 == null) goto L20;
        b r11 = (b) r8;
        m r1 = r0.getEnv();
        Bundle r2 = ((Bundle) r11.c(Bundle.class, "com.hgrouter.navigate.activity.intent_extra")).getBundle("com.hgrouter.hgwindow.intent_extra");
        AbstractWindow r3 = f(this.c, r2);
        r3.init(r1.getContext(), r11.v(), r11.w(), r11.x());
        if ((r3 instanceof c) == false) goto L15;
        ((c) r3).onInit(r2);
    L15:
        boolean r4 = r11.z();
        com.yy.framework.core.ui.f r5 = r1.k2();
        boolean r12 = r11.y();
        if (r4 == false) goto L18;
        r5.q(r3, r12);
    L19:
        r9.onComplete(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        return;
    L18:
        r5.r(r3, r12);
        goto L19
    L20:
        com.yy.base.a.f("HagoWindowHandler", "HagoWindowHandler windowService 不应该为空");
        r9.onComplete(400);
    }

    @Override // com.hgrouter.navigate.core.f
    protected boolean e(@NonNull h r1) {
        return true;
    }
}
