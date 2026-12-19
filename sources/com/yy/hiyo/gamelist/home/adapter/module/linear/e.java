package com.yy.hiyo.gamelist.home.adapter.module.linear;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;

/* JADX INFO: loaded from: classes8.dex */
public class e extends com.yy.hiyo.gamelist.home.adapter.item.a<f> {
    public e() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(@NonNull ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    public f h(@NonNull ViewGroup r2, int r3) {
        return new f(new ModuleContainer(r2.getContext()));
    }
}
