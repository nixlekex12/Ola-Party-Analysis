package com.yy.hiyo.channel.base.service.certification;

import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ymicro.srv.fmgrowup.FmOfficialAttestationType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class CertificationItem extends e {
    private boolean isValid;

    @NotNull
    private String medalIcon;

    @NotNull
    private String prefixIcon;

    @NotNull
    private String tagIcon;
    private int type;

    public CertificationItem() {
        this.type = FmOfficialAttestationType.OFFICIAL_NONE.getValue();
        this.tagIcon = "";
        this.medalIcon = "";
        this.prefixIcon = "";
    }

    @NotNull
    public final String getMedalIcon() {
        return this.medalIcon;
    }

    @NotNull
    public final String getPrefixIcon() {
        return this.prefixIcon;
    }

    @NotNull
    public final String getTagIcon() {
        return this.tagIcon;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public final void setMedalIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.medalIcon = r2;
    }

    public final void setPrefixIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.prefixIcon = r2;
    }

    public final void setTagIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.tagIcon = r2;
    }

    public final void setType(int r1) {
        this.type = r1;
    }

    public final void setValid(boolean r1) {
        this.isValid = r1;
    }
}
