package com.yy.hiyo.channel.component.setting.manager.redpoint;

import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends a {

    @NotNull
    private final j a;

    public b(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.component.setting.manager.redpoint.f
    public boolean a() {
        if (this.a.t3().d4() != 15) goto L24;
        ChannelDetailInfo r0 = this.a.x().a1();
        if (r0 == null) goto L11;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L11;
        if (r1.isFamily() == true) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == false) goto L24;
        ChannelDetailInfo r3 = this.a.x().a1();
        if (r3 == null) goto L18;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L18;
        String r5 = r4.source;
    L20:
        if (Intrinsics.c(r5, "hago.game") == true) goto L24;
        if (d1.g("key_group_setting_category_red_point", false) == true) goto L24;
        return true;
    L18:
        r5 = null;
    L11:
        r2 = false;
    L24:
        return false;
    }

    public void c(boolean r2) {
        d1.u("key_group_setting_category_red_point", !r2);
        b();
    }
}
