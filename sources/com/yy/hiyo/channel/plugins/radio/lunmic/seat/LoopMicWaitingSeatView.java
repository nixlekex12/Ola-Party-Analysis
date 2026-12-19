package com.yy.hiyo.channel.plugins.radio.lunmic.seat;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import biz.UserInfo;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.cbase.context.pagelifecycle.d;
import com.yy.hiyo.channel.plugins.radio.lunmic.databinding.h;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LoopMicWaitingSeatView extends YYLinearLayout implements d {

    @NotNull
    private final h a;

    @JvmOverloads
    public LoopMicWaitingSeatView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LoopMicWaitingSeatView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        h r8 = h.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…SeatViewBinding::inflate)");
        this.a = r8;
        setOrientation(1);
        k.E(this);
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = h.b(r9, this);
        goto L7
    }

    public /* synthetic */ LoopMicWaitingSeatView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        k.E(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void r(@Nullable UserInfo r4, boolean r5) {
        if (r5 == false) goto L4;
        int r6 = R.drawable.icon_loop_mic_header_official;
    L6:
        if (r4 != null) goto L8;
        YYTextView r7 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.loopMicWaitingTitleTv");
        k.E(r7);
        this.a.c.setText(x0.k(R.string.radio_room_loop_mic_no_anchor));
        g.P(this.a.b, r6);
        return;
    L8:
        YYTextView r1 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.loopMicWaitingTitleTv");
        k.Y(r1);
        this.a.d.setText(r4.nick);
        this.a.c.setText(x0.k(R.string.radio_room_loop_mic_waiting_anchor));
        g.R(this.a.b, r4.avatar + x1.t(75, true), r6);
        return;
    L4:
        r6 = R.drawable.icon_loop_mic_header_union;
        goto L6
    }
}
