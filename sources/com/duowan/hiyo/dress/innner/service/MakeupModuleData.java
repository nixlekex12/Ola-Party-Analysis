package com.duowan.hiyo.dress.innner.service;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class MakeupModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    private final PaletteInfo paletteInfo;

    public MakeupModuleData() {
        this.paletteInfo = new PaletteInfo();
    }

    @NotNull
    public final PaletteInfo getPaletteInfo() {
        return this.paletteInfo;
    }
}
