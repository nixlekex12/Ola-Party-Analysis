package com.yy.hiyo.wallet.base.ai.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.aipack.PackInfo;
import net.ihago.money.api.aipack.PackMeta;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class AiCimNewUserItemInfo extends AiCimPackItemInfo {
    public AiCimNewUserItemInfo(@NotNull PackMeta r2, @NotNull PackInfo r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "pack");
        super(r2, r3);
    }
}
