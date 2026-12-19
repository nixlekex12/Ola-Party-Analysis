package tv.athena.klog.api;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class LogLevel {
    public static final LogLevel INSTANCE = null;
    private static final int LEVEL_DEBUG = 2;
    private static final int LEVEL_ERROR = 5;
    private static final int LEVEL_INFO = 3;
    private static final int LEVEL_VERBOSE = 1;
    private static final int LEVEL_WARN = 4;

    static {
        INSTANCE = new LogLevel();
        LEVEL_VERBOSE = 1;
        LEVEL_DEBUG = 2;
        LEVEL_INFO = 3;
        LEVEL_WARN = 4;
        LEVEL_ERROR = 5;
    }

    private LogLevel() {
    }

    public final int getLEVEL_DEBUG() {
        return LEVEL_DEBUG;
    }

    public final int getLEVEL_ERROR() {
        return LEVEL_ERROR;
    }

    public final int getLEVEL_INFO() {
        return LEVEL_INFO;
    }

    public final int getLEVEL_VERBOSE() {
        return LEVEL_VERBOSE;
    }

    public final int getLEVEL_WARN() {
        return LEVEL_WARN;
    }
}
