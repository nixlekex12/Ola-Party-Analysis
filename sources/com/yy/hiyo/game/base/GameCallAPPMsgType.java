package com.yy.hiyo.game.base;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GameCallAPPMsgType {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final String VERSION = null;
    private static final long VERSION_NUM = 0;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String getVERSION() {
            return GameCallAPPMsgType.access$getVERSION$cp();
        }

        public final long getVERSION_NUM() {
            return GameCallAPPMsgType.access$getVERSION_NUM$cp();
        }
    }

    static {
        Companion = new Companion(null);
        VERSION = "version";
        VERSION_NUM = 1;
    }

    public GameCallAPPMsgType() {
    }

    public static final /* synthetic */ String access$getVERSION$cp() {
        return VERSION;
    }

    public static final /* synthetic */ long access$getVERSION_NUM$cp() {
        return VERSION_NUM;
    }
}
