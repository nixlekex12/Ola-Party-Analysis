package com.yy.hiyo.gamelist.home.nativead;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class NativeAdItemData extends AItemData {
    private int adId;
    private float ratio;

    public NativeAdItemData() {
        this.ratio = 0.5242424f;
    }

    public final int getAdId() {
        return this.adId;
    }

    public final float getRatio() {
        return this.ratio;
    }

    public final void setAdId(int r1) {
        this.adId = r1;
    }

    public final void setRatio(float r1) {
        this.ratio = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("NativeAdItemData(module=");
        AModuleData r1 = this.moduleData;
        if (r1 == null) goto L5;
        Long r2 = Long.valueOf(r1.tabId);
    L6:
        r0.append(r2);
        r0.append(", adId=");
        r0.append(this.adId);
        r0.append(", ratio=");
        r0.append(this.ratio);
        r0.append(')');
        return r0.toString();
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 29998;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
