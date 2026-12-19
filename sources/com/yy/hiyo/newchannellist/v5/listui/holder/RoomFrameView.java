package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.newchannellist.databinding.y;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomFrameView extends FrameLayout {

    @NotNull
    private final kotlin.j a;

    @JvmOverloads
    public RoomFrameView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.a = kotlin.k.b(new RoomFrameView$bind$2(this));
    }

    public static final /* synthetic */ y a(RoomFrameView r0) {
        return r0.getBind();
    }

    private final y getBind() {
        return (y) this.a.getValue();
    }

    public final void b(@NotNull com.yy.hiyo.newchannellist.l r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        kotlinx.coroutines.g.d(com.yy.hiyo.newchannellist.o.a(), null, null, new RoomFrameView$setData$1(r8, r9, this, null), 3, null);
    }
}
