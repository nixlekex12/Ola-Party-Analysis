package com.yy.hiyo.gamelist.home;

import androidx.annotation.NonNull;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes8.dex */
public interface r {

    public interface a {
        void a(List<? extends com.yy.hiyo.gamelist.base.bean.d> r1);

        void d();

        void f(boolean r1);

        void g(com.yy.hiyo.gamelist.base.bean.d r1);

        void h();

        void onBindViewHolder(@NonNull com.yy.hiyo.gamelist.home.adapter.c r1, int r2);

        void onCreateViewHolder(@Nonnull com.yy.hiyo.gamelist.home.adapter.c r1);
    }

    void addHomeListObserver(a r1);
}
