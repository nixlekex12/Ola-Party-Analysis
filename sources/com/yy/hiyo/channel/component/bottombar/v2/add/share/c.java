package com.yy.hiyo.channel.component.bottombar.v2.add.share;

import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @Nullable
    private MyJoinChannelItem a;

    @Nullable
    private GroupChatClassificationData b;

    public c() {
    }

    @Nullable
    public final MyJoinChannelItem a() {
        return this.a;
    }

    @Nullable
    public final GroupChatClassificationData b() {
        return this.b;
    }

    public final void c(@Nullable MyJoinChannelItem r1) {
        this.a = r1;
    }

    public final void d(@Nullable GroupChatClassificationData r1) {
        this.b = r1;
    }
}
