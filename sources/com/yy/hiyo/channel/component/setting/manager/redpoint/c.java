package com.yy.hiyo.channel.component.setting.manager.redpoint;

import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.service.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends a {

    @NotNull
    private final j a;

    public c(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.component.setting.manager.redpoint.f
    public boolean a() {
        return d1.g("key_group_setting_intro_show", true);
    }

    public void c(boolean r2) {
        d1.u("key_group_setting_intro_show", false);
        b();
    }
}
