package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FamilyUpgradeMsg extends BaseImMsg {

    @NotNull
    private String familyId;
    private int familyLevel;

    public FamilyUpgradeMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "imMsg");
        super(r2);
        this.familyId = "";
    }

    @NotNull
    public final String getFamilyId() {
        return this.familyId;
    }

    public final int getFamilyLevel() {
        return this.familyLevel;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final void setFamilyId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.familyId = r2;
    }

    public final void setFamilyLevel(int r1) {
        this.familyLevel = r1;
    }
}
