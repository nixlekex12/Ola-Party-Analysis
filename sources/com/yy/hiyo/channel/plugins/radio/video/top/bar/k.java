package com.yy.hiyo.channel.plugins.radio.video.top.bar;

import com.yy.base.memoryrecycle.views.q;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.ViewerInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends q<ViewerInfo> {
    public k(@NotNull List<ViewerInfo> r2, @NotNull List<ViewerInfo> r3) {
        Intrinsics.checkNotNullParameter(r2, "oldList");
        Intrinsics.checkNotNullParameter(r3, "newList");
        super(r2, r3);
    }

    protected boolean a(@NotNull ViewerInfo r2, @NotNull ViewerInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "oldItem");
        Intrinsics.checkNotNullParameter(r3, "newItem");
        return Objects.equals(r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.q
    public /* bridge */ /* synthetic */ boolean areContentsTheSame(ViewerInfo r1, ViewerInfo r2) {
        return a(r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.q
    public /* bridge */ /* synthetic */ boolean areItemsTheSame(ViewerInfo r1, ViewerInfo r2) {
        return b(r1, r2);
    }

    protected boolean b(@NotNull ViewerInfo r2, @NotNull ViewerInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "oldItem");
        Intrinsics.checkNotNullParameter(r3, "newItem");
        return Objects.equals(r2, r3);
    }
}
