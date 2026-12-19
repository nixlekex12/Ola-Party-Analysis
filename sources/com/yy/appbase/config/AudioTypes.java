package com.yy.appbase.config;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class AudioTypes {
    public static final String[] a = null;
    public static final String[] b = null;
    public static final String[] c = null;
    public static final String[] d = null;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PKGameAudio {
    }

    static {
        a = new String[]{"gameBg", "doubleScore", "redpacketBg"};
        b = new String[]{"redPacketTime", "fiveTimeLeft", "pkMatchingSuccessVoice", "pkImMsgReceiveVoice", "pkLoginSuccessVoice", "readyGo", "notifyToastVoice"};
        c = new String[]{"pkGameAddStar", "pkGameDropStar", "pkGameAddScore", "pkGameDropScore", "pkGameLevelChange", "pkGameWinPointAdd", "pkGameWinPointDrop", "pkGameUnlockGameRing", "pkGameGradeChange"};
        d = new String[]{"micUp321go", "micUpAllCanNotSing", "micUpClickGet", "micUpDieOut", "micUpResultShow", "micUpSingFail", "micUpSingSuccess"};
    }
}
