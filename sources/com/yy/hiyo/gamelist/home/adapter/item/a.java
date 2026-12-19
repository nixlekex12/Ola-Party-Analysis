package com.yy.hiyo.gamelist.home.adapter.item;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import com.yy.hiyo.gamelist.home.adapter.item.b;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a<T extends b> {
    public a() {
    }

    protected final View f(ViewGroup r3, @LayoutRes int r4) {
        return LayoutInflater.from(r3.getContext()).inflate(r4, r3, false);
    }

    public abstract T g(@NonNull ViewGroup r1, int r2);
}
