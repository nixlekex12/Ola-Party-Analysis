package com.yy.socialplatformbase.data;

/* JADX INFO: loaded from: classes10.dex */
public final enum AFLoggerLogLevel extends Enum<AFLoggerLogLevel> {
    private static final /* synthetic */ AFLoggerLogLevel[] $VALUES = null;
    public static final AFLoggerLogLevel DEBUG = null;
    public static final AFLoggerLogLevel ERROR = null;
    public static final AFLoggerLogLevel INFO = null;
    public static final AFLoggerLogLevel NONE = null;
    public static final AFLoggerLogLevel VERBOSE = null;
    public static final AFLoggerLogLevel WARNING = null;
    private int level;

    static {
        AFLoggerLogLevel r0 = new AFLoggerLogLevel("NONE", 0, 0);
        NONE = r0;
        AFLoggerLogLevel r1 = new AFLoggerLogLevel("ERROR", 1, 1);
        ERROR = r1;
        AFLoggerLogLevel r3 = new AFLoggerLogLevel("WARNING", 2, 2);
        WARNING = r3;
        AFLoggerLogLevel r5 = new AFLoggerLogLevel("INFO", 3, 3);
        INFO = r5;
        AFLoggerLogLevel r7 = new AFLoggerLogLevel("DEBUG", 4, 4);
        DEBUG = r7;
        AFLoggerLogLevel r9 = new AFLoggerLogLevel("VERBOSE", 5, 5);
        VERBOSE = r9;
        $VALUES = new AFLoggerLogLevel[]{r0, r1, r3, r5, r7, r9};
    }

    private AFLoggerLogLevel(String r1, int r2, int r3) {
        super(r1, r2);
        this.level = r3;
    }

    public static AFLoggerLogLevel valueOf(String r1) {
        return (AFLoggerLogLevel) Enum.valueOf(AFLoggerLogLevel.class, r1);
    }

    public static AFLoggerLogLevel[] values() {
        return (AFLoggerLogLevel[]) $VALUES.clone();
    }

    public final int getLevel() {
        return this.level;
    }
}
