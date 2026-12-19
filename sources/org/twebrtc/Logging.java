package org.twebrtc;

import androidx.annotation.Nullable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.EnumSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Segment;

/* JADX INFO: loaded from: classes12.dex */
public class Logging {
    public static final Logger fallbackLogger = null;

    @Nullable
    public static Loggable loggable;
    public static Severity loggableSeverity;
    public static volatile boolean loggingEnabled;

    /* JADX INFO: renamed from: org.twebrtc.Logging$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$org$twebrtc$Logging$Severity = null;

        static {
            int[] r0 = new int[Severity.values().length];
            $SwitchMap$org$twebrtc$Logging$Severity = r0;
            r0[Severity.LS_ERROR.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$org$twebrtc$Logging$Severity[Severity.LS_WARNING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$org$twebrtc$Logging$Severity[Severity.LS_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static final enum Severity extends Enum<Severity> {
        public static final /* synthetic */ Severity[] $VALUES = null;
        public static final Severity LS_ERROR = null;
        public static final Severity LS_INFO = null;
        public static final Severity LS_NONE = null;
        public static final Severity LS_VERBOSE = null;
        public static final Severity LS_WARNING = null;

        static {
            Severity r0 = new Severity("LS_VERBOSE", 0);
            LS_VERBOSE = r0;
            Severity r1 = new Severity("LS_INFO", 1);
            LS_INFO = r1;
            Severity r3 = new Severity("LS_WARNING", 2);
            LS_WARNING = r3;
            Severity r5 = new Severity("LS_ERROR", 3);
            LS_ERROR = r5;
            Severity r7 = new Severity("LS_NONE", 4);
            LS_NONE = r7;
            $VALUES = new Severity[]{r0, r1, r3, r5, r7};
        }

        public Severity(String r1, int r2) {
            super(r1, r2);
        }

        public static Severity valueOf(String r1) {
            return (Severity) Enum.valueOf(Severity.class, r1);
        }

        public static Severity[] values() {
            return (Severity[]) $VALUES.clone();
        }
    }

    @Deprecated
    public static final enum TraceLevel extends Enum<TraceLevel> {
        public static final /* synthetic */ TraceLevel[] $VALUES = null;
        public static final TraceLevel TRACE_ALL = null;
        public static final TraceLevel TRACE_APICALL = null;
        public static final TraceLevel TRACE_CRITICAL = null;
        public static final TraceLevel TRACE_DEBUG = null;
        public static final TraceLevel TRACE_DEFAULT = null;
        public static final TraceLevel TRACE_ERROR = null;
        public static final TraceLevel TRACE_INFO = null;
        public static final TraceLevel TRACE_MEMORY = null;
        public static final TraceLevel TRACE_MODULECALL = null;
        public static final TraceLevel TRACE_NONE = null;
        public static final TraceLevel TRACE_STATEINFO = null;
        public static final TraceLevel TRACE_STREAM = null;
        public static final TraceLevel TRACE_TERSEINFO = null;
        public static final TraceLevel TRACE_TIMER = null;
        public static final TraceLevel TRACE_WARNING = null;
        public final int level;

        static {
            TraceLevel r0 = new TraceLevel("TRACE_NONE", 0, 0);
            TRACE_NONE = r0;
            TraceLevel r1 = new TraceLevel("TRACE_STATEINFO", 1, 1);
            TRACE_STATEINFO = r1;
            TraceLevel r3 = new TraceLevel("TRACE_WARNING", 2, 2);
            TRACE_WARNING = r3;
            TraceLevel r5 = new TraceLevel("TRACE_ERROR", 3, 4);
            TRACE_ERROR = r5;
            TraceLevel r7 = new TraceLevel("TRACE_CRITICAL", 4, 8);
            TRACE_CRITICAL = r7;
            TraceLevel r10 = new TraceLevel("TRACE_APICALL", 5, 16);
            TRACE_APICALL = r10;
            TraceLevel r12 = new TraceLevel("TRACE_DEFAULT", 6, 255);
            TRACE_DEFAULT = r12;
            TraceLevel r13 = new TraceLevel("TRACE_MODULECALL", 7, 32);
            TRACE_MODULECALL = r13;
            TraceLevel r9 = new TraceLevel("TRACE_MEMORY", 8, 256);
            TRACE_MEMORY = r9;
            TraceLevel r14 = new TraceLevel("TRACE_TIMER", 9, 512);
            TRACE_TIMER = r14;
            TraceLevel r8 = new TraceLevel("TRACE_STREAM", 10, Segment.SHARE_MINIMUM);
            TRACE_STREAM = r8;
            TraceLevel r6 = new TraceLevel("TRACE_DEBUG", 11, 2048);
            TRACE_DEBUG = r6;
            TraceLevel r4 = new TraceLevel("TRACE_INFO", 12, 4096);
            TRACE_INFO = r4;
            TraceLevel r2 = new TraceLevel("TRACE_TERSEINFO", 13, Segment.SIZE);
            TRACE_TERSEINFO = r2;
            TraceLevel r11 = new TraceLevel("TRACE_ALL", 14, 65535);
            TRACE_ALL = r11;
            $VALUES = new TraceLevel[]{r0, r1, r3, r5, r7, r10, r12, r13, r9, r14, r8, r6, r4, r2, r11};
        }

        public TraceLevel(String r1, int r2, int r3) {
            super(r1, r2);
            this.level = r3;
        }

        public static TraceLevel valueOf(String r1) {
            return (TraceLevel) Enum.valueOf(TraceLevel.class, r1);
        }

        public static TraceLevel[] values() {
            return (TraceLevel[]) $VALUES.clone();
        }
    }

    static {
        fallbackLogger = createFallbackLogger();
    }

    public Logging() {
    }

    public static Logger createFallbackLogger() {
        Logger r0 = Logger.getLogger("org.twebrtc.Logging");
        r0.setLevel(Level.ALL);
        return r0;
    }

    public static void d(String r1, String r2) {
        log(Severity.LS_INFO, r1, r2);
    }

    public static void deleteInjectedLoggable() {
        loggable = null;
    }

    public static void e(String r1, String r2) {
        log(Severity.LS_ERROR, r1, r2);
    }

    public static void e(String r1, String r2, Throwable r3) {
        Severity r0 = Severity.LS_ERROR;
        log(r0, r1, r2);
        log(r0, r1, r3.toString());
        log(r0, r1, getStackTraceString(r3));
    }

    public static void enableLogThreads() {
        nativeEnableLogThreads();
    }

    public static void enableLogTimeStamps() {
        nativeEnableLogTimeStamps();
    }

    public static synchronized void enableLogToDebugOutput(Severity r2) {
        monitor-enter(Logging.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (loggable != null) goto L10;
        nativeEnableLogToDebugOutput(r2.ordinal());     // Catch: Throwable -> L11
        loggingEnabled = true;     // Catch: Throwable -> L11
        monitor-exit(Logging.class);
        return;
    L10:
        throw new IllegalStateException("Logging to native debug output not supported while Loggable is injected. Delete the Loggable before calling this method.");     // Catch: Throwable -> L11
    }

    @Deprecated
    public static void enableTracing(String r0, EnumSet<TraceLevel> r1) {
    }

    public static String getStackTraceString(Throwable r2) {
        if (r2 != null) goto L5;
        return "";
    L5:
        StringWriter r0 = new StringWriter();
        r2.printStackTrace(new PrintWriter(r0));
        return r0.toString();
    }

    public static void injectLoggable(Loggable r0, Severity r1) {
        if (r0 == null) goto L5;
        loggable = r0;
        loggableSeverity = r1;
        return;
    }

    public static void log(Severity r2, String r3, String r4) {
        if (r3 == null) goto L28;
        if (r4 == null) goto L28;
        if (loggable != null) goto L7;
        boolean r0 = loggingEnabled;
        int r5 = r2.ordinal();
        if (r0 == false) goto L16;
        nativeLog(r5, r3, r4);
        return;
    L16:
        if (r5 != 1) goto L18;
        Level r6 = Level.INFO;
    L25:
        fallbackLogger.log(r6, r3 + ": " + r4);
        return;
    L18:
        if (r5 != 2) goto L20;
        r6 = Level.WARNING;
        goto L25
    L20:
        if (r5 == 3) goto L22;
        r6 = Level.FINE;
        goto L25
    L22:
        r6 = Level.SEVERE;
        goto L25
    L7:
        if (r2.ordinal() >= loggableSeverity.ordinal()) goto L9;
        return;
    L9:
        loggable.onLogMessage(r4, r2, r3);
        return;
    L28:
        throw new IllegalArgumentException("Logging tag or message may not be null.");
    }

    public static native void nativeEnableLogThreads();

    public static native void nativeEnableLogTimeStamps();

    public static native void nativeEnableLogToDebugOutput(int r0);

    public static native void nativeLog(int r0, String r1, String r2);

    public static void v(String r1, String r2) {
        log(Severity.LS_VERBOSE, r1, r2);
    }

    public static void w(String r1, String r2) {
        log(Severity.LS_WARNING, r1, r2);
    }

    public static void w(String r1, String r2, Throwable r3) {
        Severity r0 = Severity.LS_WARNING;
        log(r0, r1, r2);
        log(r0, r1, r3.toString());
        log(r0, r1, getStackTraceString(r3));
    }
}
