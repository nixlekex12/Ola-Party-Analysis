package com.yy.hiyo.channel.component.invite.online.viewholder;

import android.content.Context;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends b.C1316b {
    public d(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.component.invite.online.viewholder.b.C1316b
    public int getLayoutId() {
        return R.layout.room_online_group_title_item_v2;
    }

    @Override // com.yy.hiyo.channel.component.invite.online.viewholder.b.C1316b, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
