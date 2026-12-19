package com.yy.hiyo.channel.base.utils;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.d1;
import com.yy.base.utils.m0;
import com.yy.base.utils.s1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelStatsHelper {

    @NotNull
    public static final ChannelStatsHelper a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static final String c = null;

    @NotNull
    private static final kotlin.j d = null;
    private static boolean e;

    static {
        a = new ChannelStatsHelper();
        b = "team_up_room_enter_record";
        c = "turerkey";
        d = kotlin.k.b(ChannelStatsHelper$mLruSettingFlags$2.INSTANCE);
    }

    private ChannelStatsHelper() {
    }

    public static final /* synthetic */ String a() {
        return b;
    }

    private final void b(com.yy.hiyo.channel.base.service.j r11) {
        if (r11.R2().yf().mode == 400) goto L5;
        return;
    L5:
        long r2 = d1.n("key_current_enter_channel_time", 0);
        if (r2 != 0) goto L8;
        return;
    L8:
        d1.x("key_in_team_up_channel_time" + com.yy.appbase.account.b.n(), d1.n("key_in_team_up_channel_time" + com.yy.appbase.account.b.n(), 0) + (s1.l() - r2));
        d1.x("key_current_enter_channel_time", 0);
    }

    private final m0 d() {
        return (m0) d.getValue();
    }

    private final void e(com.yy.hiyo.channel.base.service.j r3) {
        if (r3.R2().yf().mode != 1) goto L5;
        return;
    L5:
        if (r3.v().isRejoin == true) goto L10;
        e = true;
        return;
    }

    private final void h(com.yy.hiyo.channel.base.service.j r5) {
        if (r5.R2().yf().mode == 400) goto L5;
    L10:
        long r2 = 0;
    L8:
        d1.x("key_current_enter_channel_time", r2);
        return;
    L5:
        if (r5.v().isRejoin == true) goto L10;
        r2 = s1.l();
        goto L8
    }

    private final void i(com.yy.hiyo.channel.base.service.j r4) {
        if (r4.R2().yf().mode == 400) goto L5;
        return;
    L5:
        if (r4.v().isRejoin == true) goto L10;
        d().m(c + r4.e(), true);
        return;
    }

    public final long c() {
        return d1.n("key_in_team_up_channel_time" + com.yy.appbase.account.b.n(), 0);
    }

    public final boolean f() {
        return e;
    }

    public final boolean g(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        return d().h(c + r4, false);
    }

    public final void j(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        h(r2);
        i(r2);
        e(r2);
    }

    public final void k(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        b(r2);
    }
}
