package com.yy.im.parse.item;

import com.live.party.R;
import com.yy.hiidostatis.api.HiidoSDK;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class h {

    @NotNull
    public static final h a = null;

    static {
        a = new h();
    }

    private h() {
    }

    public final boolean a(@NotNull com.yy.hiyo.im.base.o r8, @Nullable JSONObject r9, @NotNull com.yy.hiyo.im.base.data.f r10) {
        Intrinsics.checkNotNullParameter(r8, "item");
        Intrinsics.checkNotNullParameter(r10, "builder");
        if (r9 == null) goto L5;
        JSONObject r11 = r9.optJSONObject("login_info");
    L7:
        if (r11 != null) goto L9;
        return false;
    L9:
        String r12 = r11.optString("txt");
        if (r12 != null) goto L13;
        r12 = "";
    L13:
        if (r12.length() != 0) goto L15;
        boolean r1 = true;
    L16:
        if (r1 == false) goto L18;
        return true;
    L18:
        g r2 = (g) com.yy.base.utils.json.a.j(r12, g.class);
        if (r2 != null) goto L21;
        return true;
    L21:
        String r3 = HiidoSDK.o().k(com.yy.base.g.b);
        com.yy.base.logger.m.l("LoginNewDeviceMsg", "parse " + r8 + ", " + r12 + ", my id: " + r3, new Object[0]);
        if (Intrinsics.c(r2.a(), r3) == true) goto L25;
        r10.E(90).j(r8.l()).z0(r8.l()).y0(false).D(com.yy.base.utils.p1.P(r8.m())).B0(r8.n()).K0(r8.b()).I0(com.yy.appbase.account.b.n()).k(com.yy.base.utils.x0.k(R.string.im_device_login_title)).n(r12);
        return true;
    L25:
        com.yy.base.logger.m.l("LoginNewDeviceMsg", "自己的设备 登录的，忽略", new Object[0]);
        return true;
    L15:
        r1 = false;
        goto L16
    L5:
        r11 = null;
        goto L7
    }
}
