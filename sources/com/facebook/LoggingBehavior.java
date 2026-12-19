package com.facebook;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum LoggingBehavior extends Enum<LoggingBehavior> {
    private static final /* synthetic */ LoggingBehavior[] $VALUES = null;
    public static final LoggingBehavior APP_EVENTS = null;
    public static final LoggingBehavior CACHE = null;
    public static final LoggingBehavior DEVELOPER_ERRORS = null;
    public static final LoggingBehavior GRAPH_API_DEBUG_INFO = null;
    public static final LoggingBehavior GRAPH_API_DEBUG_WARNING = null;
    public static final LoggingBehavior INCLUDE_ACCESS_TOKENS = null;
    public static final LoggingBehavior INCLUDE_RAW_RESPONSES = null;
    public static final LoggingBehavior REQUESTS = null;

    private static final /* synthetic */ LoggingBehavior[] $values() {
        return new LoggingBehavior[]{REQUESTS, INCLUDE_ACCESS_TOKENS, INCLUDE_RAW_RESPONSES, CACHE, APP_EVENTS, DEVELOPER_ERRORS, GRAPH_API_DEBUG_WARNING, GRAPH_API_DEBUG_INFO};
    }

    static {
        REQUESTS = new LoggingBehavior("REQUESTS", 0);
        INCLUDE_ACCESS_TOKENS = new LoggingBehavior("INCLUDE_ACCESS_TOKENS", 1);
        INCLUDE_RAW_RESPONSES = new LoggingBehavior("INCLUDE_RAW_RESPONSES", 2);
        CACHE = new LoggingBehavior("CACHE", 3);
        APP_EVENTS = new LoggingBehavior("APP_EVENTS", 4);
        DEVELOPER_ERRORS = new LoggingBehavior("DEVELOPER_ERRORS", 5);
        GRAPH_API_DEBUG_WARNING = new LoggingBehavior("GRAPH_API_DEBUG_WARNING", 6);
        GRAPH_API_DEBUG_INFO = new LoggingBehavior("GRAPH_API_DEBUG_INFO", 7);
        $VALUES = $values();
    }

    private LoggingBehavior(String r1, int r2) {
        super(r1, r2);
    }

    public static LoggingBehavior valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (LoggingBehavior) Enum.valueOf(LoggingBehavior.class, r1);
    }

    public static LoggingBehavior[] values() {
        LoggingBehavior[] r0 = $VALUES;
        return (LoggingBehavior[]) Arrays.copyOf(r0, r0.length);
    }
}
