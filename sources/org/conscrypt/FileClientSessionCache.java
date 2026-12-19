package org.conscrypt;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSession;
import org.conscrypt.io.IoUtils;

/* JADX INFO: loaded from: classes12.dex */
public final class FileClientSessionCache {
    static final Map<File, Impl> caches = null;
    private static final Logger logger = null;

    static class CacheFile extends File {
        long lastModified;
        final String name;

        CacheFile(File r3, String r4) {
            super(r3, r4);
            this.lastModified = -1;
            this.name = r4;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.io.File
        public int compareTo(File r6) {
            long r0 = lastModified() - r6.lastModified();
            if (r0 == 0) goto L5;
            if (r0 >= 0) goto L8;
            return -1;
        L8:
            return 1;
        L5:
            return super.compareTo(r6);
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(File r1) {
            return compareTo(r1);
        }

        @Override // java.io.File
        public long lastModified() {
            long r0 = this.lastModified;
            if (r0 != (-1)) goto L6;
            long r1 = super.lastModified();
            this.lastModified = r1;
            return r1;
        L6:
            return r0;
        }
    }

    static class Impl implements SSLClientSessionCache {
        Map<String, File> accessOrder;
        final File directory;
        String[] initialFiles;
        int size;

        Impl(File r4) throws IOException {
            this.accessOrder = newAccessOrder();
            boolean r0 = r4.exists();
            if (r0 == true) goto L5;
        L9:
            if (r0 == false) goto L16;
            String[] r1 = r4.list();
            this.initialFiles = r1;
            if (r1 == null) goto L14;
            Arrays.sort(r1);
            int r2 = this.initialFiles.length;
        L18:
            this.size = r2;
            this.directory = r4;
            return;
        L14:
            throw new IOException(r4 + " exists but cannot list contents.");
        L16:
            if (r4.mkdirs() == false) goto L21;
            r2 = 0;
            goto L18
        L21:
            throw new IOException("Creation of " + r4 + " directory failed.");
        L5:
            if (r4.isDirectory() == true) goto L9;
            throw new IOException(r4 + " exists but is not a directory.");
        }

        private void delete(File r4) {
            if (r4.delete() == true) goto L5;
            IOException r0 = new IOException("FileClientSessionCache: Failed to delete " + r4 + ".");
            FileClientSessionCache.access$000().log(Level.WARNING, r0.getMessage(), r0);
        L5:
            this.size--;
        }

        private static String fileName(String r1, int r2) {
            if (r1 == null) goto L6;
            return r1 + "." + r2;
        L6:
            throw new NullPointerException("host == null");
        }

        private void indexFiles() {
            String[] r0 = this.initialFiles;
            if (r0 == null) goto L22;
            this.initialFiles = null;
            TreeSet r1 = new TreeSet();
            int r2 = r0.length;
            int r3 = 0;
        L5:
            if (r3 >= r2) goto L11;
            String r4 = r0[r3];
            if (this.accessOrder.containsKey(r4) == true) goto L9;
            r1.add(new CacheFile(this.directory, r4));
        L9:
            r3 = r3 + 1;
            goto L5
        L11:
            if (r1.isEmpty() == true) goto L23;
            Map<String, File> r5 = newAccessOrder();
            Iterator r6 = r1.iterator();
        L14:
            if (r6.hasNext() == false) goto L16;
            CacheFile r7 = (CacheFile) r6.next();
            r5.put(r7.name, r7);
            goto L14
        L16:
            r5.putAll(this.accessOrder);
            this.accessOrder = r5;
            return;
        L23:
            return;
        }

        static void logReadError(String r4, File r5, Throwable r6) {
            FileClientSessionCache.access$000().log(Level.WARNING, "FileClientSessionCache: Error reading session data for " + r4 + " from " + r5 + ".", r6);
        }

        static void logWriteError(String r4, File r5, Throwable r6) {
            FileClientSessionCache.access$000().log(Level.WARNING, "FileClientSessionCache: Error writing session data for " + r4 + " to " + r5 + ".", r6);
        }

        private void makeRoom() {
            if (this.size > 12) goto L5;
            return;
        L5:
            indexFiles();
            int r0 = this.size - 12;
            Iterator<File> r1 = this.accessOrder.values().iterator();
        L6:
            delete(r1.next());
            r1.remove();
            r0 = r0 - 1;
            if (r0 > 0) goto L6;
        }

        private static Map<String, File> newAccessOrder() {
            return new LinkedHashMap(12, 0.75f, true);
        }

        @Override // org.conscrypt.SSLClientSessionCache
        public synchronized byte[] getSessionData(String r5, int r6) {
            monitor-enter(this);
            String r7 = fileName(r5, r6);     // Catch: Throwable -> L32
            File r0 = this.accessOrder.get(r7);     // Catch: Throwable -> L32
            if (r0 != null) goto L37;
            String[] r1 = this.initialFiles;     // Catch: Throwable -> L32
            if (r1 != null) goto L10;
            monitor-exit(this);
            return null;
        L10:
            if (Arrays.binarySearch(r1, r7) >= 0) goto L13;
            monitor-exit(this);
            return null;
        L13:
            r0 = new File(this.directory, r7);     // Catch: Throwable -> L32
            this.accessOrder.put(r7, r0);     // Catch: Throwable -> L32
        L37:
            FileInputStream r8 = new FileInputStream(r0);     // Catch: FileNotFoundException -> L28 Throwable -> L32
            byte[] r2 = new byte[(int) r0.length()];     // Catch: Throwable -> L19 IOException -> L21
            new DataInputStream(r8).readFully(r2);     // Catch: Throwable -> L19 IOException -> L21
            IoUtils.closeQuietly(r8);     // Catch: Throwable -> L32
            monitor-exit(this);
            return r2;
        L19:
            th = move-exception;
            IoUtils.closeQuietly(r8);     // Catch: Throwable -> L32
            throw th;     // Catch: Throwable -> L32
        L21:
            e = move-exception;
            logReadError(r5, r0, e);     // Catch: Throwable -> L19
            IoUtils.closeQuietly(r8);     // Catch: Throwable -> L32
            return null;
        L28:
            e = move-exception;
            logReadError(r5, r0, e);     // Catch: Throwable -> L32
            return null;
        L32:
            th = move-exception;
            throw th;
        }

        @Override // org.conscrypt.SSLClientSessionCache
        public synchronized void putSessionData(SSLSession r5, byte[] r6) {
            monitor-enter(this);
            String r0 = r5.getPeerHost();     // Catch: Throwable -> L52
            if (r6 == null) goto L51;
            String r7 = fileName(r0, r5.getPeerPort());     // Catch: Throwable -> L52
            File r1 = new File(this.directory, r7);     // Catch: Throwable -> L52
            boolean r2 = r1.exists();     // Catch: Throwable -> L52
            FileOutputStream r3 = new FileOutputStream(r1);     // Catch: FileNotFoundException -> L46 Throwable -> L52
            if (r2 == true) goto L61;
            this.size++;     // Catch: Throwable -> L52
            makeRoom();     // Catch: Throwable -> L52
        L61:
            r3.write(r6);     // Catch: Throwable -> L20 IOException -> L22
            r3.close();     // Catch: Throwable -> L13 IOException -> L15
            this.accessOrder.put(r7, r1);     // Catch: Throwable -> L52
        L31:
            monitor-exit(this);
            return;
        L15:
            e = move-exception;
            logWriteError(r0, r1, e);     // Catch: Throwable -> L13
        L17:
            delete(r1);     // Catch: Throwable -> L52
            goto L31
        L13:
            th = move-exception;
            delete(r1);     // Catch: Throwable -> L52
            throw th;     // Catch: Throwable -> L52
        L20:
            th = move-exception;
            r3.close();     // Catch: Throwable -> L38 IOException -> L40
        L36:
            delete(r1);     // Catch: Throwable -> L52
            throw th;     // Catch: Throwable -> L52
        L38:
            th = move-exception;
            delete(r1);     // Catch: Throwable -> L52
            throw th;     // Catch: Throwable -> L52
        L40:
            e = move-exception;
            logWriteError(r0, r1, e);     // Catch: Throwable -> L38
        L22:
            e = move-exception;
            logWriteError(r0, r1, e);     // Catch: Throwable -> L20
        L66:
            r3.close();     // Catch: Throwable -> L26 IOException -> L28
        L28:
            e = move-exception;
            logWriteError(r0, r1, e);     // Catch: Throwable -> L26
        L26:
            th = move-exception;
            delete(r1);     // Catch: Throwable -> L52
            throw th;     // Catch: Throwable -> L52
        L46:
            e = move-exception;
            logWriteError(r0, r1, e);     // Catch: Throwable -> L52
            return;
        L51:
            throw new NullPointerException("sessionData == null");     // Catch: Throwable -> L52
        L52:
            th = move-exception;
            throw th;
        }
    }

    static {
        logger = Logger.getLogger(FileClientSessionCache.class.getName());
        caches = new HashMap();
    }

    private FileClientSessionCache() {
    }

    static /* synthetic */ Logger access$000() {
        return logger;
    }

    static synchronized void reset() {
        monitor-enter(FileClientSessionCache.class);
        caches.clear();     // Catch: Throwable -> L7
        monitor-exit(FileClientSessionCache.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized SSLClientSessionCache usingDirectory(File r3) throws IOException {
        monitor-enter(FileClientSessionCache.class);
        Map<File, Impl> r1 = caches;     // Catch: Throwable -> L9
        Impl r2 = r1.get(r3);     // Catch: Throwable -> L9
        if (r2 != null) goto L7;
        r2 = new Impl(r3);     // Catch: Throwable -> L9
        r1.put(r3, r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(FileClientSessionCache.class);
        return r2;
    L9:
        th = move-exception;
        throw th;
    }
}
