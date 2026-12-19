package com.yy.hiyo.channel.plugins.chat;

import android.view.View;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.i;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.channel.plugins.voiceroom.b {
    public a(@NotNull AbsChannelWindow r2, @NotNull i r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.b
    public int L() {
        return R.layout.channel_voice_room_page_channel;
    }

    public final int M() {
        View r0 = m(R.id.publicScreenHolder);
        boolean r1 = false;
        if (r0 == null) goto L5;
        int r2 = r0.getTop();
    L6:
        View r3 = m(R.id.familyHolder);
        if ((r3 instanceof YYPlaceHolderView) == false) goto L9;
    L21:
        int r4 = w0.d(10.0f);
    L23:
        return r2 + r4;
    L9:
        if (r3 != null) goto L11;
    L16:
        if (r1 == false) goto L21;
        if (r3.getTop() <= 0) goto L20;
        r2 = r3.getTop();
    L20:
        r4 = w0.d(38.0f);
        goto L23
    L11:
        if (r3.getVisibility() != 0) goto L13;
        boolean r5 = true;
    L14:
        if (r5 != true) goto L16;
        r1 = true;
        goto L16
    L13:
        r5 = false;
        goto L14
    L5:
        r2 = 0;
        goto L6
    }
}
