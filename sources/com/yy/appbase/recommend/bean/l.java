package com.yy.appbase.recommend.bean;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.BizStrategyType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class l extends g {

    @NotNull
    private final String a;
    private int b;

    public l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        super(r2);
        this.a = r2;
        this.b = BizStrategyType.NONE.getValue();
    }

    public final int a() {
        return this.b;
    }

    public final void b(int r1) {
        this.b = r1;
    }

    @Override // com.yy.appbase.recommend.bean.g, com.yy.appbase.recommend.bean.c
    @NotNull
    public String getId() {
        return this.a;
    }

    @Override // com.yy.appbase.recommend.bean.g, com.yy.appbase.recommend.bean.c
    @NotNull
    public String toString() {
        return "Channel(id='" + getId() + "', name='" + getName() + "', label=" + getLabel() + ", ownerUid=" + getOwnerUid() + ", playerNum=" + getPlayerNum() + ", pluginType=" + getPluginType() + ')';
    }
}
