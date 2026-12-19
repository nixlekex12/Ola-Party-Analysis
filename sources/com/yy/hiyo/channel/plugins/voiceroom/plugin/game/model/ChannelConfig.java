package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.model;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class ChannelConfig {
    private final int entry;
    private final boolean ludoNewUser;
    private final int roomMode;

    public ChannelConfig(int r1, int r2, boolean r3) {
        this.entry = r1;
        this.roomMode = r2;
        this.ludoNewUser = r3;
    }

    public /* synthetic */ ChannelConfig(int r1, int r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        this(r1, r2, r3);
    }

    public final int getEntry() {
        return this.entry;
    }

    public final boolean getLudoNewUser() {
        return this.ludoNewUser;
    }

    public final int getRoomMode() {
        return this.roomMode;
    }
}
