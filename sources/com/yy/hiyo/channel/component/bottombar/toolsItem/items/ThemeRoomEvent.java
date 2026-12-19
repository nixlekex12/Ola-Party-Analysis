package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import android.os.SystemClock;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.module.chat.IChatModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ThemeRoomEvent extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    private final String e;

    public ThemeRoomEvent() {
        this.e = "ThemeRoomEvent";
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e s(ThemeRoomEvent r0) {
        return r0.v();
    }

    public static final /* synthetic */ String t(ThemeRoomEvent r0) {
        return r0.e;
    }

    private final void u() {
        l();
        if (j().isDestroy() == false) goto L6;
        return;
    L6:
        if (j().Eb(IChatModulePresenter.class) == false) goto L9;
        ((IChatModulePresenter) k(IChatModulePresenter.class)).kf();
        return;
    }

    private final com.yy.hiyo.channel.base.bean.e v() {
        boolean r0 = x();
        if (r0 == true) goto L5;
    L7:
        ((IChatModulePresenter) k(IChatModulePresenter.class)).nf();
        ((com.yy.hiyo.channel.service.themeroom.e) i().c3(com.yy.hiyo.channel.service.themeroom.e.class)).mj();
        com.yy.hiyo.channel.base.bean.e r1 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        r1.v(r0);
        String r2 = com.yy.base.utils.x0.k(R.string.short_chat_theme_room);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.short_chat_theme_room)");
        r1.C(r2);
        r1.s(R.drawable.icon_theme_room_tool);
        return r1;
    L5:
        if (j().isDestroy() == true) goto L7;
        ((BottomPresenter) k(BottomPresenter.class)).Sh(c().getId(), true);
        goto L7
    }

    private final boolean w() {
        if (i().R2().yf().mode != 10) goto L11;
        d1 r0 = i().t3();
        if (r0 == null) goto L7;
        Boolean r1 = Boolean.valueOf(r0.j1(com.yy.appbase.account.b.n()));
    L9:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L11;
        return true;
    L7:
        r1 = null;
    L11:
        return false;
    }

    private final boolean x() {
        String r0 = com.yy.hiyo.channel.cbase.e.b.getString("key_bottom_chat_theme_room_red_dot_text", "");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return false;
    L5:
        com.yy.hiyo.channel.service.themeroom.e r1 = (com.yy.hiyo.channel.service.themeroom.e) i().c3(com.yy.hiyo.channel.service.themeroom.e.class);
        com.yy.hiyo.channel.service.themeroom.a r3 = null;
        r3 = (com.yy.hiyo.channel.service.themeroom.a) new com.google.gson.e().l(r0, com.yy.hiyo.channel.service.themeroom.a.class);     // Catch: Exception -> L8
    L10:
        if (r3 != null) goto L12;
    L14:
        return false;
    L12:
        if (r3.equals(r1.ci()) == true) goto L14;
        return true;
    L8:
        e = move-exception;
        com.yy.base.logger.m.d("ThemeRoomEvent", "isShowRedDot: %s", new Object[]{e.toString()});
        goto L10
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.THEME_ROOM;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull final com.yy.hiyo.mvp.base.h r10, @NotNull final com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r11) {
        Intrinsics.checkNotNullParameter(r10, "mvpContext");
        Intrinsics.checkNotNullParameter(r11, "callback");
        super.e(r10, r11);
        final long r3 = SystemClock.elapsedRealtime();
        if (w() == false) goto L6;
        final com.yy.hiyo.channel.service.themeroom.e r0 = (com.yy.hiyo.channel.service.themeroom.e) i().c3(com.yy.hiyo.channel.service.themeroom.e.class);
        r0.ui(new ThemeRoomEvent$checkPermission$1(this, r3, r0, r11, r10));
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        u();
        if (r3.g() == false) goto L6;
        r3.v(false);
        ((com.yy.hiyo.channel.service.themeroom.e) i().c3(com.yy.hiyo.channel.service.themeroom.e.class)).rj();
        ((BottomPresenter) k(BottomPresenter.class)).Sh(c().getId(), false);
        return;
    }
}
