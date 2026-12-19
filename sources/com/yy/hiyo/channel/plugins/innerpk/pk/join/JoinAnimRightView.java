package com.yy.hiyo.channel.plugins.innerpk.pk.join;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class JoinAnimRightView extends JoinAnimView {
    public JoinAnimRightView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    public /* synthetic */ JoinAnimRightView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimView
    public int getLayoutId() {
        return R.layout.layout_channel_inner_pk_join_anim_v;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.join.JoinAnimView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
