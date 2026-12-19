package com.yy.hiyo.bbs.bussiness.discovery;

import android.os.Message;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.gb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends com.yy.framework.core.k {
    public f(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@Nullable Message r10) {
        if (r10 == null) goto L53;
        int r1 = r10.what;
        if (r1 != com.yy.appbase.a.s.f) goto L39;
        Object r2 = r10.obj;
        r10.obj = null;
        UserInfoKS r11 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r11, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        int r3 = com.yy.base.utils.m.e(r11.birthday);
        if (Intrinsics.c("US", r11.country) == false) goto L9;
    L14:
        boolean r4 = true;
    L15:
        if (r4 == true) goto L17;
    L18:
        if (r4 == false) goto L20;
    L22:
        boolean r5 = false;
    L23:
        com.yy.appbase.unifyconfig.config.a r6 = UnifyConfig.INSTANCE.getConfigData(BssCode.SHOW_DISCOVER_NEARBY_CONFIG);
        if ((r6 instanceof gb) == false) goto L26;
        gb r7 = (gb) r6;
    L27:
        if (r7 != null) goto L29;
    L31:
        boolean r8 = false;
    L32:
        com.yy.base.logger.m.l("BbsDiscoverPeopleController", "country: " + r11.country + ", age: " + r3 + ", showNearBy: " + r8, new Object[0]);
        if ((r2 instanceof com.yy.hiyo.mvp.base.h) == false) goto L54;
        if (r5 == false) goto L56;
        if (r8 == false) goto L56;
        return new y((com.yy.hiyo.mvp.base.h) r2, 1);
    L56:
        return new g0((com.yy.hiyo.mvp.base.h) r2, 1);
    L54:
        return null;
    L29:
        if (r7.a() != true) goto L31;
        r8 = true;
        goto L32
    L26:
        r7 = null;
        goto L27
    L20:
        if (r3 < 16) goto L22;
    L21:
        r5 = true;
        goto L23
    L17:
        if (r3 >= 18) goto L21;
    L9:
        if (Intrinsics.c("BR", r11.country) == true) goto L14;
        if (Intrinsics.c("ES", r11.country) == true) goto L14;
        r4 = false;
        goto L15
    L39:
        if (r1 != com.yy.hiyo.im.m.y) goto L44;
        Object r9 = r10.obj;
        r10.obj = null;
        if ((r9 instanceof com.yy.hiyo.mvp.base.h) == true) goto L58;
        return null;
    L58:
        return new g0((com.yy.hiyo.mvp.base.h) r9, 2);
    L44:
        if (r1 != com.yy.hiyo.bbs.a.a) goto L53;
        Object r12 = r10.obj;
        r10.obj = null;
        if ((r12 instanceof com.yy.hiyo.mvp.base.h) == false) goto L59;
        int r0 = 3;
        if (r10.arg1 == 3) goto L60;
        r0 = 4;
    L60:
        return new g0((com.yy.hiyo.mvp.base.h) r12, r0);
    L59:
        return null;
    L53:
        return super.handleMessageSync(r10);
    }
}
