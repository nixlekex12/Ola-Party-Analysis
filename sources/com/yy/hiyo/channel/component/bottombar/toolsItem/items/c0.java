package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.j1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public c0() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        if (u() == false) goto L5;
        String r0 = com.yy.base.utils.x0.k(R.string.title_voice_on);
        String r1 = "getString(R.string.title_voice_on)";
    L6:
        Intrinsics.checkNotNullExpressionValue(r0, r1);
        r6.C(r0);
        if (u() == false) goto L9;
        int r2 = R.drawable.icon_bottom_add_voice_on;
    L10:
        r6.s(r2);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    L9:
        r2 = R.drawable.icon_bottom_add_voice_off;
        goto L10
    L5:
        r0 = com.yy.base.utils.x0.k(R.string.title_voice_off);
        r1 = "getString(\n             …R.string.title_voice_off)";
        goto L6
    }

    private final boolean t() {
        return com.yy.hiyo.channel.base.e0.e(i().T2().H(com.yy.appbase.account.b.n()));
    }

    private final boolean u() {
        return com.yy.hiyo.channel.base.e0.f(i().T2().H(com.yy.appbase.account.b.n()));
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.MULTI_VOICE;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (i().T2().W8() == false) goto L6;
        r3.onSuccess(s());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r8) {
        Intrinsics.checkNotNullParameter(r8, "bottomItemBean");
        super.f(r8);
        l();
        j1 r9 = (j1) j().F7().getExtra("ROOM_LIST_EVENT", null);
        if (r9 == null) goto L5;
        String r10 = r9.x();
    L7:
        if (r10 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == false) goto L16;
        r10 = (String) j().F7().getExtra("token", "");
    L16:
        if (u() == false) goto L19;
        com.yy.hiyo.channel.base.service.t0 r4 = i().D3();
        Intrinsics.checkNotNullExpressionValue(r4, "channel.mediaService");
        com.yy.hiyo.channel.base.service.t0.a.a(r4, 1, null, 2, null);
        com.yy.hiyo.channel.cbase.channelhiido.c.a.x(false);
        RoomTrack.INSTANCE.onVoiceRoomClickCloseMic(i().e(), "2", r10);
        return;
    L19:
        if (t() == false) goto L21;
        ToastUtils.l(j().getContext(), R.string.tips_open_room_mic_forbid);
        return;
    L21:
        com.yy.hiyo.channel.base.service.t0 r0 = i().D3();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.mediaService");
        com.yy.hiyo.channel.base.service.t0.a.b(r0, 1, null, 2, null);
        com.yy.hiyo.channel.cbase.channelhiido.c.a.x(true);
        RoomTrack.INSTANCE.onVoiceRoomClickOpenMic(i().e(), "2", r10);
        return;
    L9:
        if (r10.length() == 0) goto L12;
        r3 = false;
        goto L13
    L5:
        r10 = null;
        goto L7
    }
}
