package tv.athena.klog.hide.writer;

/* JADX INFO: loaded from: classes12.dex */
public class FileLog {
    public FileLog() {
    }

    public static native void close();

    public static native void fileMaxSize(int r0);

    public static native void flush(boolean r0);

    public static native void level(int r0);

    public static native void logWrite(int r0, String r1, String r2, String r3, int r4, int r5, long r6, long r8, String r10);

    public static native void mode(int r0);

    public static native void open(String r0, String r1, String r2, int r3, int r4, String r5, boolean r6);

    public static native void useConsoleLog(boolean r0);
}
