package org.cocos2dx.lib.js;

import com.yy.base.taskexecutor.hook.f;
import java.util.ArrayList;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxLocalStorage {
    private static final Object mMutex = null;
    private static DBOperationThread sDBOperationThread;
    private static final DBOperationThreadManager sDBThreadManager = null;

    public static class DBOperationThread extends Thread {
        private ArrayList<Runnable> mEventQueue;
        private boolean mExited;
        private boolean mShouldExit;

        public DBOperationThread() {
            super("\u200borg.cocos2dx.lib.js.Cocos2dxLocalStorage$DBOperationThread");
            this.mShouldExit = false;
            this.mExited = false;
            this.mEventQueue = new ArrayList(8);
        }

        public static /* synthetic */ boolean access$002(DBOperationThread r0, boolean r1) {
            r0.mExited = r1;
            return r1;
        }

        private void guardedRun() throws InterruptedException {
        L2:
            DBOperationThreadManager r0 = Cocos2dxLocalStorage.access$200();
            monitor-enter(r0);
        L21:
        L18:
            th = move-exception;
            throw th;
        L5:
            if (this.mEventQueue.isEmpty() == false) goto L6;
            if (this.mShouldExit == true) goto L15;
            Cocos2dxLocalStorage.access$200().wait();     // Catch: Throwable -> L18
            goto L21
        L15:
            monitor-exit(r0);     // Catch: Throwable -> L18
            return;
        L6:
            Runnable r1 = this.mEventQueue.remove(0);     // Catch: Throwable -> L18
            monitor-exit(r0);     // Catch: Throwable -> L18
            if (r1 == null) goto L11;
            r1.run();
        L11:
            if (this.mShouldExit == true) goto L2;
            Thread.sleep(2);
            goto L2
        }

        public void queueEvent(Runnable r3) {
            if (r3 == null) goto L12;
            DBOperationThreadManager r0 = Cocos2dxLocalStorage.access$200();
            monitor-enter(r0);
            this.mEventQueue.add(r3);     // Catch: Throwable -> L8
            Cocos2dxLocalStorage.access$200().notifyAll();     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            return;
        L8:
            th = move-exception;
            throw th;
        L12:
            throw new IllegalArgumentException("r must not be null");
        }

        public void requestExitAndWait() {
            Log.i("DBOperationThread", "requestExitAndWait begin ...");
            DBOperationThreadManager r0 = Cocos2dxLocalStorage.access$200();
            monitor-enter(r0);
            this.mShouldExit = true;     // Catch: Throwable -> L14
            Cocos2dxLocalStorage.access$200().notifyAll();     // Catch: Throwable -> L14
        L7:
            if (this.mExited == true) goto L11;
            Cocos2dxLocalStorage.access$200().wait();     // Catch: InterruptedException -> L10 Throwable -> L14
        L10:
            Thread.currentThread().interrupt();     // Catch: Throwable -> L14
            goto L7
        L11:
            monitor-exit(r0);     // Catch: Throwable -> L14
            Log.i("DBOperationThread", "requestExitAndWait end ...");
            return;
        L14:
            th = move-exception;
            throw th;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            guardedRun();     // Catch: Throwable -> L4 InterruptedException -> L6
        L8:
            Cocos2dxLocalStorage.access$200().threadExiting(this);
            return;
        L6:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L4
        L4:
            th = move-exception;
            Cocos2dxLocalStorage.access$200().threadExiting(this);
            throw th;
        }
    }

    public static class DBOperationThreadManager {
        private static String DB_TAG = "DBOperationThreadManager";

        static {
        }

        private DBOperationThreadManager() {
        }

        public /* synthetic */ DBOperationThreadManager(AnonymousClass1 r1) {
            this();
        }

        public synchronized void threadExiting(DBOperationThread r5) {
            monitor-enter(this);
            Log.i(DB_TAG, "exiting tid=" + r5.getId());     // Catch: Throwable -> L6
            DBOperationThread.access$002(r5, true);     // Catch: Throwable -> L6
            notifyAll();     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    static {
        mMutex = new Object();
        sDBThreadManager = new DBOperationThreadManager(null);
        sDBOperationThread = null;
    }

    public Cocos2dxLocalStorage() {
    }

    public static /* synthetic */ DBOperationThreadManager access$200() {
        return sDBThreadManager;
    }

    public static /* synthetic */ Object access$300() {
        return mMutex;
    }

    private static void clearJNI(int r1) {
        final Cocos2dxHelperData r2 = Cocos2dxHelper.getCocos2dxHelperData(r1);
        Runnable r0 = new AnonymousClass5(r2);
        if (r2.mIsLocalStorageInSubThread == false) goto L5;
        lazyInitDBOperationThread();
        sDBOperationThread.queueEvent(r0);
        return;
    L5:
        r0.run();
    }

    private static void destroyJNI(int r2) {
        Log.i("Cocos2dxLocalStorage", "Cocos2dxLocalStorage.destroy ...");
        final Cocos2dxHelperData r3 = Cocos2dxHelper.getCocos2dxHelperData(r2);
        Runnable r0 = new AnonymousClass2(r3);
        if (r3.mIsLocalStorageInSubThread == false) goto L5;
        lazyInitDBOperationThread();
        sDBOperationThread.queueEvent(r0);
        return;
    L5:
        r0.run();
    }

    private static String getAllDataJNI(int r2) {
        Cocos2dxHelperData r3 = Cocos2dxHelper.getCocos2dxHelperData(r2);
        String r0 = null;
        if (r3 == null) goto L14;
        Object r1 = mMutex;
        monitor-enter(r1);
        Cocos2dxDatabase r4 = r3.mDatabase;     // Catch: Throwable -> L11
        if (r4 == null) goto L9;
        r0 = r4.getAllData();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L15:
        return r0;
    L11:
        th = move-exception;
        throw th;
    L14:
        Log.e("Cocos2dxLocalStorage", "getAllDataJNI, Cocos2dxLocalStorage wasn't initialized!");
        goto L15
    }

    private static String getItemJNI(int r2, String r3) {
        Cocos2dxHelperData r4 = Cocos2dxHelper.getCocos2dxHelperData(r2);
        String r0 = null;
        if (r4 == null) goto L14;
        Object r1 = mMutex;
        monitor-enter(r1);
        Cocos2dxDatabase r5 = r4.mDatabase;     // Catch: Throwable -> L11
        if (r5 == null) goto L9;
        r0 = r5.getItem(r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L15:
        return r0;
    L11:
        th = move-exception;
        throw th;
    L14:
        Log.e("Cocos2dxLocalStorage", "getItemJNI, Cocos2dxLocalStorage wasn't initialized!");
        goto L15
    }

    private static String getKeyJNI(int r2, int r3) {
        Cocos2dxHelperData r4 = Cocos2dxHelper.getCocos2dxHelperData(r2);
        String r0 = null;
        if (r4 == null) goto L14;
        Object r1 = mMutex;
        monitor-enter(r1);
        Cocos2dxDatabase r5 = r4.mDatabase;     // Catch: Throwable -> L11
        if (r5 == null) goto L9;
        r0 = r5.getKey(r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L15:
        return r0;
    L11:
        th = move-exception;
        throw th;
    L14:
        Log.e("Cocos2dxLocalStorage", "getKey, Cocos2dxLocalStorage wasn't initialized!");
        goto L15
    }

    private static int getLengthJNI(int r2) {
        Cocos2dxHelperData r3 = Cocos2dxHelper.getCocos2dxHelperData(r2);
        int r0 = 0;
        if (r3 == null) goto L14;
        Object r1 = mMutex;
        monitor-enter(r1);
        Cocos2dxDatabase r4 = r3.mDatabase;     // Catch: Throwable -> L11
        if (r4 == null) goto L9;
        r0 = r4.getLength();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
    L15:
        return r0;
    L11:
        th = move-exception;
        throw th;
    L14:
        Log.e("Cocos2dxLocalStorage", "getLength, Cocos2dxLocalStorage wasn't initialized!");
        goto L15
    }

    private static boolean initJNI(final int r2, final String r3, final String r4) {
        Log.i("Cocos2dxLocalStorage", "Cocos2dxLocalStorage.init: dbName: " + r3 + ", tableName: " + r4);
        final Cocos2dxHelperData r0 = Cocos2dxHelper.getCocos2dxHelperData(r2);
        Runnable r1 = new AnonymousClass1(r0, r2, r3, r4);
        if (r0.mIsLocalStorageInSubThread == false) goto L5;
        lazyInitDBOperationThread();
        sDBOperationThread.queueEvent(r1);
    L7:
        return r0.mIsLocalStorageInited;
    L5:
        r1.run();
        goto L7
    }

    private static synchronized void lazyInitDBOperationThread() {
        monitor-enter(Cocos2dxLocalStorage.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (sDBOperationThread != null) goto L7;
        DBOperationThread r1 = new DBOperationThread();     // Catch: Throwable -> L9
        sDBOperationThread = r1;     // Catch: Throwable -> L9
        f.h(r1, "\u200borg.cocos2dx.lib.js.Cocos2dxLocalStorage").start();     // Catch: Throwable -> L9
    L7:
        monitor-exit(Cocos2dxLocalStorage.class);
    }

    private static void removeItemJNI(int r1, final String r2) {
        final Cocos2dxHelperData r3 = Cocos2dxHelper.getCocos2dxHelperData(r1);
        Runnable r0 = new AnonymousClass4(r3, r2);
        if (r3.mIsLocalStorageInSubThread == false) goto L5;
        lazyInitDBOperationThread();
        sDBOperationThread.queueEvent(r0);
        return;
    L5:
        r0.run();
    }

    private static void setItemJNI(int r1, final String r2, final String r3) {
        final Cocos2dxHelperData r4 = Cocos2dxHelper.getCocos2dxHelperData(r1);
        Runnable r0 = new AnonymousClass3(r4, r2, r3);
        if (r4.mIsLocalStorageInSubThread == false) goto L5;
        lazyInitDBOperationThread();
        sDBOperationThread.queueEvent(r0);
        return;
    L5:
        r0.run();
    }

    private static void setOperationInSubThreadJNI(int r2, boolean r3) {
        Log.i("Cocos2dxLocalStorage", "setOperationInSubThreadJNI, gameLauncherID: " + r2 + ", inSubThread: " + r3);
        Cocos2dxHelperData r0 = Cocos2dxHelper.getCocos2dxHelperData(r2);
        if (r0 == null) goto L5;
        r0.mIsLocalStorageInSubThread = r3;
        return;
    L5:
        Log.e("Cocos2dxLocalStorage", "setOperationInSubThread, could not find data, gameLauncherID: " + r2);
    }
}
