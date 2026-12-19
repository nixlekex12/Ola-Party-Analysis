package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class AcrossRecommendInfo extends com.yy.appbase.recommend.bean.g {
    private boolean isSelected;
    private int position;
    private boolean radioVideoMode;
    private int recommendType;

    public AcrossRecommendInfo(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "id");
        super(r2);
        this.radioVideoMode = r3;
    }

    public static /* synthetic */ void getPosition$annotations() {
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean getRadioVideoMode() {
        return this.radioVideoMode;
    }

    public final int getRecommendType() {
        return this.recommendType;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setPosition(int r1) {
        this.position = r1;
    }

    public final void setRadioVideoMode(boolean r1) {
        this.radioVideoMode = r1;
    }

    public final void setRecommendType(int r1) {
        this.recommendType = r1;
    }

    public final void setSelected(boolean r1) {
        this.isSelected = r1;
    }

    @Override // com.yy.appbase.recommend.bean.g, com.yy.appbase.recommend.bean.c
    @NotNull
    public String toString() {
        return "ChannelAcrossRecommendInfo(recommendType=" + this.recommendType + ", ownerAvatar=" + getOwnerAvatar() + ", ownerNick=" + getOwnerNick() + ", name=" + getName() + ", gid=" + getGid() + ", playerNum=" + getPlayerNum() + ", distance=" + getDistance() + ", pluginType=" + getPluginType() + ", song=" + getSong() + ", freeSeatNum=" + getFreeSeatNum() + ", pluginLabelMsg=" + getPluginLabelMsg() + ')';
    }
}
