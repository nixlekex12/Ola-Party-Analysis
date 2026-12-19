package com.yy.hiyo.channel.component.familygroup.views;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class a extends p {
    public a(@NotNull Context r8, @Nullable ViewGroup r9, @Nullable MyJoinChannelItem r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9, r10, 0);
    }

    @Override // com.yy.hiyo.channel.component.familygroup.views.p
    protected void c() {
        super.c();
        YYTextView r0 = a();
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.E(r0);
        return;
    }
}
