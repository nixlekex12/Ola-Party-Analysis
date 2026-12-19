package com.yy.hiyo.wallet.base.ai.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.aipack.PackInfo;
import net.ihago.money.api.aipack.PackMeta;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class AiCimPackItemInfo extends e {

    @NotNull
    private final PackMeta data;

    @KvoFieldAnnotation(name = "kvo_ai_cim_pack_is_select")
    private boolean isSelected;

    @NotNull
    private final PackInfo pack;

    public AiCimPackItemInfo(@NotNull PackMeta r2, @NotNull PackInfo r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "pack");
        this.data = r2;
        this.pack = r3;
    }

    @NotNull
    public final PackMeta getData() {
        return this.data;
    }

    @NotNull
    public final PackInfo getPack() {
        return this.pack;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean r2) {
        setValue("kvo_ai_cim_pack_is_select", Boolean.valueOf(r2));
    }
}
