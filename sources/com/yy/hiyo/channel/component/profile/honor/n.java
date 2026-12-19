package com.yy.hiyo.channel.component.profile.honor;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.usercard.UserCardNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends com.yy.hiyo.mvp.base.b<UserCardNotify> {
    public n() {
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.money.api.usercard";
    }

    @Override // com.yy.hiyo.mvp.base.b
    public /* bridge */ /* synthetic */ boolean i(UserCardNotify r1) {
        return j(r1);
    }

    protected boolean j(@NotNull UserCardNotify r2) {
        Intrinsics.checkNotNullParameter(r2, "notify");
        return true;
    }
}
