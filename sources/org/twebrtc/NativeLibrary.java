package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class NativeLibrary {
    public static String TAG = "NativeLibrary";
    public static boolean libraryLoaded;
    public static Object lock;

    public static class DefaultLoader implements NativeLibraryLoader {
        public DefaultLoader() {
        }

        @Override // org.twebrtc.NativeLibraryLoader
        public boolean load(String r4) {
            Logging.d(NativeLibrary.access$000(), "Loading library: " + r4);
            com.yy.hiyo.aab.aop.a.d(r4);
            return true;
        }
    }

    static {
        lock = new Object();
    }

    public NativeLibrary() {
    }

    public static /* synthetic */ String access$000() {
        return TAG;
    }

    public static void initialize(NativeLibraryLoader r4, String r5) {
        Object r0 = lock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (libraryLoaded == false) goto L9;
        Logging.d(TAG, "Native library has already been loaded.");     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L9:
        Logging.d(TAG, "Loading native library: " + r5);     // Catch: Throwable -> L12
        libraryLoaded = r4.load(r5);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
    }

    public static boolean isLoaded() {
        Object r0 = lock;
        monitor-enter(r0);
        boolean r1 = libraryLoaded;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
