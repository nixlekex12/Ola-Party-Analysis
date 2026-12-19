package com.duowan.hiyo.dress.innner.business.page.moremenu.setting;

import com.duowan.hiyo.dress.innner.business.page.moremenu.DressMenuItemData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.account.b;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.d1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class a extends com.duowan.hiyo.dress.innner.business.page.moremenu.widget.a {

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final UserInfoKS c;

    public a(@NotNull DressMenuItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super(r4);
        com.yy.base.event.kvo.helper.a r5 = new com.yy.base.event.kvo.helper.a(this);
        this.b = r5;
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        this.c = r0;
        r5.d(r0);
    }

    @KvoMethodAnnotation(name = "flatBit", sourceClass = UserInfoKS.class, thread = 1)
    private final void onSync3DAvatarStatusChanged(com.yy.base.event.kvo.b r7) {
        Object r8 = r7.n(0L);
        Intrinsics.checkNotNullExpressionValue(r8, "event.caseNewValue(0L)");
        if (((((Number) r8).longValue() >> 8) & 1) != 1) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        a().setRedDot(false);
        return;
    L9:
        a().setRedDot(d1.g("key_show_dress_setting_red_point", true));
        return;
    L5:
        r0 = false;
        goto L6
    }
}
