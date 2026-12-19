package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.view.ViewGroup;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends DiscoverWithFollowHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.b> {
    private final int B;

    public j(@NotNull ViewGroup r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "parent");
        super(r8, r9, false, 4, null);
        this.B = r9;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_bbs_space_layout;
    }
}
