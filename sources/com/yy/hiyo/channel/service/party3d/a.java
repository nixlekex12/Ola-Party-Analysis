package com.yy.hiyo.channel.service.party3d;

import com.yy.hiyo.channel.base.bean.CampData;
import com.yy.hiyo.channel.base.service.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements h {

    @NotNull
    private final CampData a;

    public a() {
        this.a = new CampData();
    }

    @Override // com.yy.hiyo.channel.base.service.h
    @NotNull
    public CampData a() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.base.service.h
    public void reset() {
        this.a.reset();
    }
}
