package com.yy.hiyo.game.base.bean;

import common.ERet;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public class PkInviteBaseDef {

    @Retention(RetentionPolicy.SOURCE)
    public @interface InviteFailCode {
        public static final long GAME_FULL = 0;
        public static final long GAME_MAINTAIN = 0;
        public static final long GAME_NOT_HAVE = 0;
        public static final long INVITE_OUT = 0;

        static {
            GAME_NOT_HAVE = ERet.kRetErrGameIdNotExist.getValue();
            GAME_MAINTAIN = ERet.kRetErrGameMaintain.getValue();
            GAME_FULL = ERet.kRetErrGameFull.getValue();
            INVITE_OUT = ERet.kRetErrImPkInviteOutOfDate.getValue();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface InviteStatus {
    }

    public PkInviteBaseDef() {
    }
}
