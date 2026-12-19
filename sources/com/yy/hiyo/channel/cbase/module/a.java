package com.yy.hiyo.channel.cbase.module;

import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.cbase.module.a$a, reason: collision with other inner class name */
    public static final class C1230a {
        public static boolean a(@NotNull a r0, @NotNull j r1) {
            Intrinsics.checkNotNullParameter(r1, "channel");
            return true;
        }

        @UiThread
        public static void b(@NotNull a r0, boolean r1, @NotNull ChannelDetailInfo r2, @NotNull x r3, @NotNull EnterParam r4) {
            Intrinsics.checkNotNullParameter(r2, "info");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "enterParam");
        }

        @UiThread
        public static void c(@NotNull a r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.CHANNEL_ID);
        }

        public static void d(@NotNull a r0, @NotNull EnterParam r1) {
            Intrinsics.checkNotNullParameter(r1, "enterParam");
        }

        @UiThread
        public static void e(@NotNull a r0, @NotNull b r1, @NotNull j r2) {
            Intrinsics.checkNotNullParameter(r1, "loader");
            Intrinsics.checkNotNullParameter(r2, "channel");
        }

        @CallSuper
        @UiThread
        public static void f(@NotNull a r1, @NotNull AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
            Intrinsics.checkNotNullParameter(r2, "plugin");
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            Intrinsics.checkNotNullParameter(r4, "beforePlugin");
            if ((r1 instanceof e) == false) goto L6;
            r2.g((e) r1);
            return;
        }
    }

    @UiThread
    void a(@NotNull String r1);

    @UiThread
    void d(boolean r1, @NotNull ChannelDetailInfo r2, @NotNull x r3, @NotNull EnterParam r4);

    boolean f(@NotNull j r1);

    @CallSuper
    @UiThread
    void g(@NotNull AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r1, @NotNull ChannelPluginData r2, @NotNull ChannelPluginData r3);

    @UiThread
    void h(@NotNull b r1, @NotNull j r2);

    void j(@NotNull EnterParam r1);
}
