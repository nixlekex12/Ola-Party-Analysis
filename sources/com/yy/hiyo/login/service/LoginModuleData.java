package com.yy.hiyo.login.service;

import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.h;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.LoginCommon;
import com.yy.appbase.unifyconfig.config.k7;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.g;
import com.yy.base.utils.w0;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class LoginModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final JLoginTypeInfo loginTypeInfo;

    @KvoFieldAnnotation(name = "loginWindowClosed")
    @NotNull
    private Object loginWindowClosed;

    @KvoFieldAnnotation(name = "mainBgUrl")
    @NotNull
    private String mainBgUrl;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public LoginModuleData() {
        this.loginTypeInfo = new JLoginTypeInfo();
        this.mainBgUrl = "";
        this.loginWindowClosed = new Object();
    }

    @NotNull
    public final LoginCommon getCommon() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_COMMON);
        if ((r0 instanceof k7) == false) goto L5;
        k7 r1 = (k7) r0;
    L6:
        if (r1 == null) goto L10;
        LoginCommon r2 = r1.d();
        if (r2 == null) goto L10;
        return r2;
    L10:
        return new LoginCommon();
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public final JLoginTypeInfo getLoginTypeInfo() {
        return this.loginTypeInfo;
    }

    @NotNull
    public final Object getLoginWindowClosed() {
        return this.loginWindowClosed;
    }

    @NotNull
    public final String getMainBgUrl() {
        return this.mainBgUrl;
    }

    public final void setLoginWindowClosed(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("loginWindowClosed", r2);
    }

    public final void setMainBgUrl(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "value");
        if (r5.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        int r1 = w0.i();
        c.x(g.b).w(r5).h(h.a).O0(r1, (int) ((r1 * 812.0f) / 750));
    L8:
        setValue("mainBgUrl", r5);
        return;
    L5:
        r0 = false;
        goto L6
    }
}
