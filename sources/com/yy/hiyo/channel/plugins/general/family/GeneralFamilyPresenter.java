package com.yy.hiyo.channel.plugins.general.family;

import com.yy.base.utils.s1;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.module.family.FamilyCommonPresent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class GeneralFamilyPresenter extends FamilyCommonPresent {
    public GeneralFamilyPresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "page");
        super.Fc(r5, r6);
        if (getChannel().t().baseInfo.isFamily() == true) goto L5;
        return;
    L5:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L7;
        return;
    L7:
        if (s1.r(com.yy.appbase.account.a.a().getLong("key_channel_last_req_family_disband_data", 0), System.currentTimeMillis()) == true) goto L12;
        com.yy.appbase.account.a.a().putLong("key_channel_last_req_family_disband_data", System.currentTimeMillis());
        ((FamilyCommonPresent) getPresenter(FamilyCommonPresent.class)).jf(e());
        return;
    }
}
