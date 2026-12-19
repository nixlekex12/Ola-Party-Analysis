package com.yy.hiyo.cactivity.mine;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class j extends CommonActListView {
    @JvmOverloads
    public j(@NotNull com.yy.hiyo.cactivity.mine.base.a r2, @NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r2, "listService");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r2, r3, r4);
    }

    public /* synthetic */ j(com.yy.hiyo.cactivity.mine.base.a r1, Context r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView
    @NotNull
    public ActItemSource getSource() {
        return ActItemSource.MineBook;
    }

    @Override // com.yy.hiyo.cactivity.mine.CommonActListView, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
