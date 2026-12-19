package com.yy.hiyo.channel.plugins.pickme.business;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.channel.plugins.pickme.base.d;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements com.yy.hiyo.channel.plugins.pickme.business.base.b, com.yy.hiyo.channel.plugins.pickme.base.a {
    protected d a;
    protected com.yy.hiyo.channel.plugins.pickme.business.base.d b;

    public a(@NonNull d r1) {
        this.a = r1;
        this.b = g();
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.base.a
    public void Gd(int r1, @Nullable Bundle r2) {
    }

    protected abstract com.yy.hiyo.channel.plugins.pickme.business.base.d g();
}
