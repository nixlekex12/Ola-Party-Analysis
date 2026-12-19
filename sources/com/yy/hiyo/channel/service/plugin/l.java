package com.yy.hiyo.channel.service.plugin;

import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface l extends k<ChannelPluginData, ChannelPluginData> {

    public static final class a {
        public static boolean a(@NotNull l r0, @NotNull NotifyDataDefine.o r1) {
            Intrinsics.checkNotNullParameter(r1, "start");
            return true;
        }
    }

    boolean a(@NotNull NotifyDataDefine.o r1);

    void clear();
}
