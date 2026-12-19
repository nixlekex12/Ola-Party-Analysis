package com.yy.hiyo.emotion.base.gif.widget;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiidostatis.api.StatisContent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class WrapContentGridLayoutManager extends GridLayoutManager {

    @NotNull
    public static final a k = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public WrapContentGridLayoutManager(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(@Nullable RecyclerView.s r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r5, "state");
        super.onLayoutChildren(r4, r5);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "gif_layoutmanager_crash");
        r0.f("ifield", findFirstVisibleItemPosition());
        r0.f("ifieldtwo", findLastVisibleItemPosition());
        r0.f("ifieldthree", getChildCount());
        r0.h("sfield", e.getMessage());
        com.yy.yylite.commonbase.hiido.i.M(r0);
        com.yy.base.logger.m.l("WrapContentLinearLayout", "WrapContentGridLayoutManager crash state:%s, e:%s,", new Object[]{e, r5});
    }
}
