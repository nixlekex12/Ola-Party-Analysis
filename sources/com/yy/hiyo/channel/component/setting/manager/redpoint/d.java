package com.yy.hiyo.channel.component.setting.manager.redpoint;

import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.o;
import com.yy.hiyo.channel.base.service.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends a {

    @NotNull
    private final j a;

    public d(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.component.setting.manager.redpoint.f
    public boolean a() {
        o r0 = this.a.x().A0();
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.c());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L9;
    L13:
        return false;
    L9:
        if (this.a.t3().d4() < 10) goto L13;
        if (d1.g("key_group_setting_level_dashboard_red_point", true) == false) goto L13;
        return true;
    L5:
        r1 = null;
        goto L7
    }

    public void c(boolean r2) {
        d1.u("key_group_setting_level_dashboard_red_point", false);
        b();
    }
}
