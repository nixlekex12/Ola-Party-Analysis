package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class JNILogging {
    public final Loggable loggable;

    public JNILogging(Loggable r1) {
        this.loggable = r1;
    }

    @CalledByNative
    public void logToInjectable(String r3, Integer r4, String r5) {
        this.loggable.onLogMessage(r3, Logging.Severity.values()[r4.intValue()], r5);
    }
}
