package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.FollowCreateChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FollowingCreateChannelWindow extends DefaultWindow {

    @NotNull
    private final Context a;

    public FollowingCreateChannelWindow(@NotNull Context r2, @Nullable com.yy.framework.core.ui.g0 r3, @NotNull FollowCreateChannel r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r4, "topItemData");
        super(r2, r3, "FollowingCreateChannelWindow");
        this.a = r2;
        getBaseLayer().addView(new FollowingCreateChannelPage(getContext(), r4));
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }
}
