package com.yy.hiyo.wallet.prop.common.pannel.ui.receiver;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.logger.m;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class SafeLinearLayoutManager extends LinearLayoutManager {
    public SafeLinearLayoutManager(@Nullable Context r1, int r2, boolean r3) {
        super(r1, r2, r3);
    }

    public SafeLinearLayoutManager(@Nullable Context r1, @Nullable AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(@Nullable RecyclerView.s r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r5, "state");
        super.onLayoutChildren(r4, r5);     // Catch: IndexOutOfBoundsException -> L5
        return;
    L5:
        e = move-exception;
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "gift_receive_recycleview");
        r0.f("ifield", findFirstVisibleItemPosition());
        r0.f("ifieldtwo", findLastVisibleItemPosition());
        r0.f("ifieldthree", getChildCount());
        r0.h("sfield", e.getMessage());
        i.M(r0);
        m.c("SafeLinearLayoutManager", "onLayoutChildren crash state: " + r5, e, new Object[0]);
    }
}
