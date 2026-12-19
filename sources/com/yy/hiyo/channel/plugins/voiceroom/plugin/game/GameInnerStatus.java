package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
public class GameInnerStatus {
    public boolean a;

    @GamePlayStatus
    public int b;

    @Retention(RetentionPolicy.CLASS)
    public @interface GamePlayStatus {
    }

    public GameInnerStatus() {
    }
}
