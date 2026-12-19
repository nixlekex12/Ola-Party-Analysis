package com.yy.hiyo.channel.component.setting.view;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelManagerTopBar extends ChannelMemberTopBar {
    @JvmOverloads
    public ChannelManagerTopBar(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ChannelManagerTopBar(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        getBinding().h.setText(x0.k(R.string.title_manage_administrator));
    }

    public /* synthetic */ ChannelManagerTopBar(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar
    public void Z(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
