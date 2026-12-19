package com.yy.hiyo.channel.cbase.publicscreen;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyChannelRecDiamondMsg extends BaseImMsg {

    @Nullable
    private e receDiamondContent;

    @Nullable
    private f sendDiamondContent;

    public FamilyChannelRecDiamondMsg() {
    }

    public FamilyChannelRecDiamondMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "imMsg");
        super(r2);
    }

    @Nullable
    public final e getReceDiamondContent() {
        return this.receDiamondContent;
    }

    @Nullable
    public final f getSendDiamondContent() {
        return this.sendDiamondContent;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return "";
    }

    public final void setReceDiamondContent(@Nullable e r1) {
        this.receDiamondContent = r1;
    }

    public final void setSendDiamondContent(@Nullable f r1) {
        this.sendDiamondContent = r1;
    }
}
