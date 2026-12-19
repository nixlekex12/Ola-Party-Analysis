package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.ChannelAct;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FollowingChannelActWindow extends DefaultWindow {

    @NotNull
    private final Context a;

    public FollowingChannelActWindow(@NotNull Context r2, @Nullable com.yy.framework.core.ui.g0 r3, @NotNull ChannelAct r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r4, "topItemData");
        super(r2, r3, "FollowingChannelActWindow");
        this.a = r2;
        getBaseLayer().addView(new FollowingChannelActPage(getContext(), r4));
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }
}
