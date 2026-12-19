package com.yy.hiyo.login.exception;

import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public a() {
    }

    private final LoginTypeConfigData a() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_TYPE_CONFIG);
        if ((r0 instanceof LoginTypeConfigData) == true) goto L7;
        return null;
    L7:
        return (LoginTypeConfigData) r0;
    }

    public final boolean b(@NotNull h r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "manager");
        String r7 = LoginTypeData.of(r6).getName();
        LoginTypeConfigData r0 = a();
        Map r1 = null;
        if (r0 == null) goto L5;
        List<String> r2 = r0.exceptionTypeList;
    L6:
        if (r2 != null) goto L9;
        r2 = r.m();
    L9:
        if (r2.contains(r7) == true) goto L11;
        return false;
    L11:
        LoginTypeConfigData r3 = a();
        if (r3 == null) goto L14;
        r1 = r3.exceptionTips;
    L14:
        if (r1 != null) goto L16;
        r1 = j0.h();
    L16:
        String r4 = (String) r1.get(r7);
        if (r4 != null) goto L19;
        r4 = x0.l(R.string.login_exception_tips, new Object[]{r7});
    L19:
        e0 r8 = new e0();
        r8.p(true);
        r8.u(true);
        Intrinsics.checkNotNullExpressionValue(r4, "tips");
        r8.q(r4);
        r8.f();
        r5.x(r8);
        return true;
    L5:
        r2 = null;
        goto L6
    }
}
