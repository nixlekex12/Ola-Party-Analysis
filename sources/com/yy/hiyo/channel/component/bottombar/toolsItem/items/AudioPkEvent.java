package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioPkEvent extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public AudioPkEvent() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e s(AudioPkEvent r0) {
        return r0.u();
    }

    private final void t() {
        l();
        j().isDestroy();
    }

    private final com.yy.hiyo.channel.base.bean.e u() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.short_audio_pk);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.short_audio_pk)");
        r6.C(r0);
        r6.s(R.drawable.icon_audio_pk_tool);
        return r6;
    }

    private final boolean v() {
        if (i().R2().yf().mode != 10) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.AUDIO_PK;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r5, @NotNull final com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r6) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super.e(r5, r6);
        boolean r0 = false;
        if (v() == false) goto L21;
        d1 r7 = i().t3();
        boolean r1 = true;
        if (r7 != null) goto L7;
    L9:
        boolean r8 = false;
    L10:
        if (r8 == true) goto L19;
        d1 r9 = i().t3();
        if (r9 != null) goto L14;
    L16:
        r1 = false;
    L17:
        if (r1 == false) goto L21;
    L14:
        if (r9.J() != true) goto L16;
    L19:
        if (i().t().baseInfo.isAmongUsUser() == true) goto L21;
        r0 = ((com.yy.hiyo.channel.service.audiopk.a) i().c3(com.yy.hiyo.channel.service.audiopk.a.class)).Nh(new AudioPkEvent$checkPermission$1(r6, this));
        goto L21
    L7:
        if (r7.O(com.yy.appbase.account.b.n()) != true) goto L9;
        r8 = true;
    L21:
        if (r0 == false) goto L24;
        r6.onSuccess(u());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        t();
    }
}
