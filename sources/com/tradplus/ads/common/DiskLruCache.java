package com.tradplus.ads.common;

import com.yy.base.taskexecutor.hook.g;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class DiskLruCache implements Closeable {
    static final Pattern LEGAL_KEY_PATTERN = null;
    private static final OutputStream NULL_OUTPUT_STREAM = null;
    private final int appVersion;
    private final Callable<Void> cleanupCallable;
    private final File directory;
    final ThreadPoolExecutor executorService;
    private final File journalFile;
    private final File journalFileBackup;
    private final File journalFileTmp;
    private Writer journalWriter;
    private final LinkedHashMap<String, Entry> lruEntries;
    private long maxSize;
    private long nextSequenceNumber;
    private int redundantOpCount;
    private long size;
    private final int valueCount;

    public final class Editor {
        private boolean committed;
        private final Entry entry;
        private boolean hasErrors;
        final /* synthetic */ DiskLruCache this$0;
        private final boolean[] written;

        private class FaultHidingOutputStream extends FilterOutputStream {
            final /* synthetic */ Editor this$1;

            private FaultHidingOutputStream(Editor r1, OutputStream r2) {
                this.this$1 = r1;
                super(r2);
            }

            /* synthetic */ FaultHidingOutputStream(Editor r1, OutputStream r2, AnonymousClass1 r3) {
                this(r1, r2);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ((FilterOutputStream) this).out.close();     // Catch: IOException -> L4
                return;
            L4:
                Editor.access$2302(this.this$1, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                ((FilterOutputStream) this).out.flush();     // Catch: IOException -> L4
                return;
            L4:
                Editor.access$2302(this.this$1, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int r2) {
                ((FilterOutputStream) this).out.write(r2);     // Catch: IOException -> L4
                return;
            L4:
                Editor.access$2302(this.this$1, true);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] r2, int r3, int r4) {
                ((FilterOutputStream) this).out.write(r2, r3, r4);     // Catch: IOException -> L4
                return;
            L4:
                Editor.access$2302(this.this$1, true);
            }
        }

        private Editor(DiskLruCache r1, Entry r2) {
            this.this$0 = r1;
            this.entry = r2;
            if (Entry.access$600(r2) == false) goto L5;
            boolean[] r3 = null;
        L6:
            this.written = r3;
            return;
        L5:
            r3 = new boolean[DiskLruCache.access$1800(r1)];
            goto L6
        }

        /* synthetic */ Editor(DiskLruCache r1, Entry r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        static /* synthetic */ Entry access$1400(Editor r0) {
            return r0.entry;
        }

        static /* synthetic */ boolean[] access$1500(Editor r0) {
            return r0.written;
        }

        static /* synthetic */ boolean access$2302(Editor r0, boolean r1) {
            r0.hasErrors = r1;
            return r1;
        }

        public void abort() {
            DiskLruCache.access$2200(this.this$0, this, false);
        }

        public void abortUnlessCommitted() {
            if (this.committed == true) goto L9;
            abort();     // Catch: IOException -> L6
            return;
        L10:
            return;
        }

        public void commit() {
            if (this.hasErrors == false) goto L5;
            DiskLruCache.access$2200(this.this$0, this, false);
            this.this$0.remove(Entry.access$1100(this.entry));
        L6:
            this.committed = true;
            return;
        L5:
            DiskLruCache.access$2200(this.this$0, this, true);
            goto L6
        }

        public String getString(int r1) {
            InputStream r2 = newInputStream(r1);
            if (r2 != null) goto L7;
            return null;
        L7:
            return DiskLruCache.access$1700(r2);
        }

        public InputStream newInputStream(int r5) {
            DiskLruCache r0 = this.this$0;
            monitor-enter(r0);
        L17:
            th = move-exception;
            throw th;
        L5:
            if (Entry.access$700(this.entry) != this) goto L16;
            if (Entry.access$600(this.entry) == true) goto L20;
            monitor-exit(r0);     // Catch: Throwable -> L17
            return null;
        L20:
            FileInputStream r1 = new FileInputStream(this.entry.getCleanFile(r5));     // Catch: FileNotFoundException -> L13 Throwable -> L17
            monitor-exit(r0);     // Catch: Throwable -> L17
            return r1;
        L14:
            return null;
        L16:
            throw new IllegalStateException();     // Catch: Throwable -> L17
        }

        public OutputStream newOutputStream(int r4) {
            DiskLruCache r0 = this.this$0;
            monitor-enter(r0);
        L22:
            th = move-exception;
            throw th;
        L5:
            if (Entry.access$700(this.entry) != this) goto L21;
            if (Entry.access$600(this.entry) == true) goto L9;
            this.written[r4] = true;     // Catch: Throwable -> L22
        L9:
            File r5 = this.entry.getDirtyFile(r4);     // Catch: Throwable -> L22
            FileOutputStream r1 = new FileOutputStream(r5);     // Catch: FileNotFoundException -> L12 Throwable -> L22
        L14:
            FaultHidingOutputStream r6 = new FaultHidingOutputStream(this, r1, null);     // Catch: Throwable -> L22
            monitor-exit(r0);     // Catch: Throwable -> L22
            return r6;
        L12:
            DiskLruCache.access$1900(this.this$0).mkdirs();     // Catch: Throwable -> L22
            r1 = new FileOutputStream(r5);     // Catch: FileNotFoundException -> L17 Throwable -> L22
        L19:
            return DiskLruCache.access$2000();
        L21:
            throw new IllegalStateException();     // Catch: Throwable -> L22
        }

        public void set(int r4, String r5) {
            OutputStreamWriter r0 = null;
            OutputStreamWriter r1 = new OutputStreamWriter(newOutputStream(r4), DiskLruCacheUtil.UTF_8);     // Catch: Throwable -> L9
            r1.write(r5);     // Catch: Throwable -> L7
            DiskLruCacheUtil.closeQuietly(r1);
            return;
        L7:
            th = th;
            r0 = r1;
        L10:
            DiskLruCacheUtil.closeQuietly(r0);
            throw th;
        L9:
            th = th;
            goto L10
        }
    }

    private final class Entry {
        private Editor currentEditor;
        private final String key;
        private final long[] lengths;
        private boolean readable;
        private long sequenceNumber;
        final /* synthetic */ DiskLruCache this$0;

        private Entry(DiskLruCache r1, String r2) {
            this.this$0 = r1;
            this.key = r2;
            this.lengths = new long[DiskLruCache.access$1800(r1)];
        }

        /* synthetic */ Entry(DiskLruCache r1, String r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        static /* synthetic */ long[] access$1000(Entry r0) {
            return r0.lengths;
        }

        static /* synthetic */ String access$1100(Entry r0) {
            return r0.key;
        }

        static /* synthetic */ long access$1200(Entry r2) {
            return r2.sequenceNumber;
        }

        static /* synthetic */ long access$1202(Entry r0, long r1) {
            r0.sequenceNumber = r1;
            return r1;
        }

        static /* synthetic */ boolean access$600(Entry r0) {
            return r0.readable;
        }

        static /* synthetic */ boolean access$602(Entry r0, boolean r1) {
            r0.readable = r1;
            return r1;
        }

        static /* synthetic */ Editor access$700(Entry r0) {
            return r0.currentEditor;
        }

        static /* synthetic */ Editor access$702(Entry r0, Editor r1) {
            r0.currentEditor = r1;
            return r1;
        }

        static /* synthetic */ void access$800(Entry r0, String[] r1) {
            r0.setLengths(r1);
        }

        private IOException invalidLengths(String[] r4) {
            throw new IOException("unexpected journal line: " + Arrays.toString(r4));
        }

        private void setLengths(String[] r5) {
            if (r5.length != DiskLruCache.access$1800(this.this$0)) goto L13;
            int r0 = 0;
        L14:
            if (r0 >= r5.length) goto L9;
            this.lengths[r0] = Long.parseLong(r5[r0]);     // Catch: NumberFormatException -> L10
            r0 = r0 + 1;
            goto L14
        L9:
            return;
        L11:
            throw invalidLengths(r5);
        L13:
            throw invalidLengths(r5);
        }

        public File getCleanFile(int r5) {
            return new File(DiskLruCache.access$1900(this.this$0), this.key + "." + r5);
        }

        public File getDirtyFile(int r5) {
            return new File(DiskLruCache.access$1900(this.this$0), this.key + "." + r5 + ".tmp");
        }

        public String getLengths() {
            StringBuilder r0 = new StringBuilder();
            long[] r1 = this.lengths;
            int r2 = r1.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L6;
            long r4 = r1[r3];
            r0.append(' ');
            r0.append(r4);
            r3 = r3 + 1;
            goto L3
        L6:
            return r0.toString();
        }
    }

    public final class Snapshot implements Closeable {
        private final InputStream[] ins;
        private final String key;
        private final long[] lengths;
        private final long sequenceNumber;
        final /* synthetic */ DiskLruCache this$0;

        private Snapshot(DiskLruCache r1, String r2, long r3, InputStream[] r5, long[] r6) {
            this.this$0 = r1;
            this.key = r2;
            this.sequenceNumber = r3;
            this.ins = r5;
            this.lengths = r6;
        }

        /* synthetic */ Snapshot(DiskLruCache r1, String r2, long r3, InputStream[] r5, long[] r6, AnonymousClass1 r7) {
            this(r1, r2, r3, r5, r6);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            InputStream[] r0 = this.ins;
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L5;
            DiskLruCacheUtil.closeQuietly(r0[r2]);
            r2 = r2 + 1;
            goto L3
        }

        public Editor edit() {
            return DiskLruCache.access$1600(this.this$0, this.key, this.sequenceNumber);
        }

        public InputStream getInputStream(int r2) {
            return this.ins[r2];
        }

        public long getLength(int r4) {
            return this.lengths[r4];
        }

        public String getString(int r1) {
            return DiskLruCache.access$1700(getInputStream(r1));
        }
    }

    static {
        LEGAL_KEY_PATTERN = Pattern.compile("[a-z0-9_-]{1,64}");
        NULL_OUTPUT_STREAM = new AnonymousClass2();
    }

    private DiskLruCache(File r18, int r19, int r20, long r21) {
        this.size = 0;
        this.lruEntries = new LinkedHashMap(0, 0.75f, true);
        this.nextSequenceNumber = 0;
        this.executorService = new g(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.tradplus.ads.common.DiskLruCache", "com.tradplus.ads.common.DiskLruCache#<init>");
        this.cleanupCallable = new AnonymousClass1(this);
        this.directory = r18;
        this.appVersion = r19;
        this.journalFile = new File(r18, "journal");
        this.journalFileTmp = new File(r18, "journal.tmp");
        this.journalFileBackup = new File(r18, "journal.bkp");
        this.valueCount = r20;
        this.maxSize = r21;
    }

    static /* synthetic */ Writer access$000(DiskLruCache r0) {
        return r0.journalWriter;
    }

    static /* synthetic */ void access$100(DiskLruCache r0) {
        r0.trimToSize();
    }

    static /* synthetic */ Editor access$1600(DiskLruCache r0, String r1, long r2) {
        return r0.edit(r1, r2);
    }

    static /* synthetic */ String access$1700(InputStream r0) {
        return inputStreamToString(r0);
    }

    static /* synthetic */ int access$1800(DiskLruCache r0) {
        return r0.valueCount;
    }

    static /* synthetic */ File access$1900(DiskLruCache r0) {
        return r0.directory;
    }

    static /* synthetic */ boolean access$200(DiskLruCache r0) {
        return r0.journalRebuildRequired();
    }

    static /* synthetic */ OutputStream access$2000() {
        return NULL_OUTPUT_STREAM;
    }

    static /* synthetic */ void access$2200(DiskLruCache r0, Editor r1, boolean r2) {
        r0.completeEdit(r1, r2);
    }

    static /* synthetic */ void access$300(DiskLruCache r0) {
        r0.rebuildJournal();
    }

    static /* synthetic */ int access$402(DiskLruCache r0, int r1) {
        r0.redundantOpCount = r1;
        return r1;
    }

    private void checkNotClosed() {
        if (this.journalWriter == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("cache is closed");
    }

    private synchronized void completeEdit(Editor r10, boolean r11) {
        monitor-enter(this);
        Entry r0 = Editor.access$1400(r10);     // Catch: Throwable -> L46
        if (Entry.access$700(r0) != r10) goto L45;
        int r1 = 0;
        if (r11 == false) goto L23;
        if (Entry.access$600(r0) == true) goto L23;
        int r2 = 0;
    L11:
        if (r2 >= this.valueCount) goto L23;
        if (Editor.access$1500(r10)[r2] == false) goto L20;
        if (r0.getDirtyFile(r2).exists() == false) goto L16;
        r2 = r2 + 1;
        goto L11
    L16:
        r10.abort();     // Catch: Throwable -> L46
        monitor-exit(this);
        return;
    L20:
        r10.abort();     // Catch: Throwable -> L46
        throw new IllegalStateException("Newly created entry didn't create value for index " + r2);     // Catch: Throwable -> L46
    L23:
        if (r1 >= this.valueCount) goto L31;
        File r12 = r0.getDirtyFile(r1);     // Catch: Throwable -> L46
        if (r11 == true) goto L27;
        deleteIfExists(r12);     // Catch: Throwable -> L46
    L30:
        r1 = r1 + 1;     // Catch: Throwable -> L46
        goto L23
    L27:
        if (r12.exists() == false) goto L30;
        File r3 = r0.getCleanFile(r1);     // Catch: Throwable -> L46
        r12.renameTo(r3);     // Catch: Throwable -> L46
        long r4 = Entry.access$1000(r0)[r1];     // Catch: Throwable -> L46
        long r5 = r3.length();     // Catch: Throwable -> L46
        Entry.access$1000(r0)[r1] = r5;     // Catch: Throwable -> L46
        this.size = (this.size - r4) + r5;     // Catch: Throwable -> L46
        goto L30
    L31:
        this.redundantOpCount++;     // Catch: Throwable -> L46
        Entry.access$702(r0, null);     // Catch: Throwable -> L46
        if ((Entry.access$600(r0) | r11) == false) goto L36;
        Entry.access$602(r0, true);     // Catch: Throwable -> L46
        this.journalWriter.write("CLEAN " + Entry.access$1100(r0) + r0.getLengths() + '\n');     // Catch: Throwable -> L46
        if (r11 == false) goto L37;
        long r13 = this.nextSequenceNumber;     // Catch: Throwable -> L46
        this.nextSequenceNumber = 1 + r13;     // Catch: Throwable -> L46
        Entry.access$1202(r0, r13);     // Catch: Throwable -> L46
    L37:
        this.journalWriter.flush();     // Catch: Throwable -> L46
        if (this.size <= this.maxSize) goto L40;
    L41:
        this.executorService.submit(this.cleanupCallable);     // Catch: Throwable -> L46
    L42:
        monitor-exit(this);
        return;
    L40:
        if (journalRebuildRequired() == false) goto L42;
    L36:
        this.lruEntries.remove(Entry.access$1100(r0));     // Catch: Throwable -> L46
        this.journalWriter.write("REMOVE " + Entry.access$1100(r0) + '\n');     // Catch: Throwable -> L46
        goto L37
    L45:
        throw new IllegalStateException();     // Catch: Throwable -> L46
    L46:
        th = move-exception;
        throw th;
    }

    private static void deleteIfExists(File r1) {
        if (r1.exists() == true) goto L5;
        return;
    L5:
        if (r1.delete() == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    private synchronized Editor edit(String r6, long r7) {
        monitor-enter(this);
        checkNotClosed();     // Catch: Throwable -> L20
        validateKey(r6);     // Catch: Throwable -> L20
        Entry r0 = this.lruEntries.get(r6);     // Catch: Throwable -> L20
        AnonymousClass1 r3 = null;
        if (r7 == (-1)) goto L11;
        if (r0 != null) goto L8;
    L9:
        monitor-exit(this);
        return null;
    L8:
        if (Entry.access$1200(r0) != r7) goto L9;
    L11:
        if (r0 != null) goto L14;
        r0 = new Entry(this, r6, r3);     // Catch: Throwable -> L20
        this.lruEntries.put(r6, r0);     // Catch: Throwable -> L20
    L17:
        Editor r8 = new Editor(this, r0, r3);     // Catch: Throwable -> L20
        Entry.access$702(r0, r8);     // Catch: Throwable -> L20
        this.journalWriter.write("DIRTY " + r6 + '\n');     // Catch: Throwable -> L20
        this.journalWriter.flush();     // Catch: Throwable -> L20
        monitor-exit(this);
        return r8;
    L14:
        if (Entry.access$700(r0) == null) goto L17;
        monitor-exit(this);
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    private static String inputStreamToString(InputStream r2) {
        return DiskLruCacheUtil.readFully(new InputStreamReader(r2, DiskLruCacheUtil.UTF_8));
    }

    private boolean journalRebuildRequired() {
        int r0 = this.redundantOpCount;
        if (r0 >= 2000) goto L5;
    L7:
        return false;
    L5:
        if (r0 < this.lruEntries.size()) goto L7;
        return true;
    }

    public static DiskLruCache open(File r11, int r12, int r13, long r14) {
        if (r14 <= 0) goto L21;
        if (r13 <= 0) goto L19;
        File r0 = new File(r11, "journal.bkp");
        if (r0.exists() == false) goto L11;
        File r1 = new File(r11, "journal");
        if (r1.exists() == false) goto L10;
        r0.delete();
        goto L11
    L10:
        renameTo(r0, r1, false);
    L11:
        DiskLruCache r2 = new DiskLruCache(r11, r12, r13, r14);
        if (r2.journalFile.exists() == true) goto L22;
    L16:
        r11.mkdirs();
        DiskLruCache r3 = new DiskLruCache(r11, r12, r13, r14);
        r3.rebuildJournal();
        return r3;
    L22:
        r2.readJournal();     // Catch: IOException -> L15
        r2.processJournal();     // Catch: IOException -> L15
        r2.journalWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(r2.journalFile, true), DiskLruCacheUtil.US_ASCII));     // Catch: IOException -> L15
        return r2;
    L15:
        r2.delete();
        goto L16
    L19:
        throw new IllegalArgumentException("valueCount <= 0");
    L21:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private void processJournal() {
        deleteIfExists(this.journalFileTmp);
        Iterator<Entry> r0 = this.lruEntries.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        Entry r1 = r0.next();
        int r3 = 0;
        if (Entry.access$700(r1) == null) goto L8;
        Entry.access$702(r1, null);
    L12:
        if (r3 >= this.valueCount) goto L14;
        deleteIfExists(r1.getCleanFile(r3));
        deleteIfExists(r1.getDirtyFile(r3));
        r3 = r3 + 1;
        goto L12
    L14:
        r0.remove();
    L8:
        if (r3 >= this.valueCount) goto L4;
        this.size += Entry.access$1000(r1)[r3];
        r3 = r3 + 1;
        goto L8
    }

    private void readJournal() {
        DiskLruCacheStrictLineReader r1 = new DiskLruCacheStrictLineReader(new FileInputStream(this.journalFile), DiskLruCacheUtil.US_ASCII);
        String r2 = r1.readLine();     // Catch: Throwable -> L21
        String r3 = r1.readLine();     // Catch: Throwable -> L21
        String r4 = r1.readLine();     // Catch: Throwable -> L21
        String r5 = r1.readLine();     // Catch: Throwable -> L21
        String r6 = r1.readLine();     // Catch: Throwable -> L21
        if ("libcore.io.DiskLruCache".equals(r2) == false) goto L20;
        if ("1".equals(r3) == false) goto L20;
        if (Integer.toString(this.appVersion).equals(r4) == false) goto L20;
        if (Integer.toString(this.valueCount).equals(r5) == false) goto L20;
        if ("".equals(r6) == false) goto L20;
        int r0 = 0;
    L24:
        readJournalLine(r1.readLine());     // Catch: EOFException -> L16 Throwable -> L21
        r0 = r0 + 1;
        goto L24
    L16:
        this.redundantOpCount = r0 - this.lruEntries.size();     // Catch: Throwable -> L21
        DiskLruCacheUtil.closeQuietly(r1);
        return;
    L20:
        throw new IOException("unexpected journal header: [" + r2 + ", " + r3 + ", " + r5 + ", " + r6 + "]");     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        DiskLruCacheUtil.closeQuietly(r1);
        throw th;
    }

    private void readJournalLine(String r9) {
        int r1 = r9.indexOf(32);
        if (r1 == (-1)) goto L36;
        int r4 = r1 + 1;
        int r0 = r9.indexOf(32, r4);
        if (r0 != (-1)) goto L12;
        String r5 = r9.substring(r4);
        if (r1 == 6) goto L9;
    L13:
        Entry r6 = this.lruEntries.get(r5);
        AnonymousClass1 r7 = null;
        if (r6 != null) goto L17;
        r6 = new Entry(this, r5, r7);
        this.lruEntries.put(r5, r6);
    L17:
        if (r0 == (-1)) goto L22;
        if (r1 != 5) goto L22;
        if (r9.startsWith("CLEAN") == false) goto L22;
        String[] r10 = r9.substring(r0 + 1).split(" ");
        Entry.access$602(r6, true);
        Entry.access$702(r6, null);
        Entry.access$800(r6, r10);
        return;
    L22:
        if (r0 != (-1)) goto L27;
        if (r1 != 5) goto L27;
        if (r9.startsWith("DIRTY") == false) goto L27;
        Entry.access$702(r6, new Editor(this, r6, r7));
        return;
    L27:
        if (r0 != (-1)) goto L34;
        if (r1 != 4) goto L34;
        if (r9.startsWith("READ") == false) goto L34;
        return;
    L34:
        throw new IOException("unexpected journal line: " + r9);
    L9:
        if (r9.startsWith("REMOVE") == false) goto L13;
        this.lruEntries.remove(r5);
        return;
    L12:
        r5 = r9.substring(r4, r0);
        goto L13
    L36:
        throw new IOException("unexpected journal line: " + r9);
    }

    private synchronized void rebuildJournal() {
        monitor-enter(this);
        Writer r0 = this.journalWriter;     // Catch: Throwable -> L26
        if (r0 == null) goto L6;
        r0.close();     // Catch: Throwable -> L26
    L6:
        BufferedWriter r1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.journalFileTmp), DiskLruCacheUtil.US_ASCII));     // Catch: Throwable -> L26
        r1.write("libcore.io.DiskLruCache");     // Catch: Throwable -> L23
        r1.write("\n");     // Catch: Throwable -> L23
        r1.write("1");     // Catch: Throwable -> L23
        r1.write("\n");     // Catch: Throwable -> L23
        r1.write(Integer.toString(this.appVersion));     // Catch: Throwable -> L23
        r1.write("\n");     // Catch: Throwable -> L23
        r1.write(Integer.toString(this.valueCount));     // Catch: Throwable -> L23
        r1.write("\n");     // Catch: Throwable -> L23
        r1.write("\n");     // Catch: Throwable -> L23
        Iterator<Entry> r2 = this.lruEntries.values().iterator();     // Catch: Throwable -> L23
    L8:
        if (r2.hasNext() == false) goto L17;
        Entry r3 = r2.next();     // Catch: Throwable -> L23
        if (Entry.access$700(r3) == null) goto L14;
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L23
        r4.append("DIRTY ");     // Catch: Throwable -> L23
        r4.append(Entry.access$1100(r3));     // Catch: Throwable -> L23
        r4.append('\n');     // Catch: Throwable -> L23
    L15:
        r1.write(r4.toString());     // Catch: Throwable -> L23
        goto L8
    L14:
        r4 = new StringBuilder();     // Catch: Throwable -> L23
        r4.append("CLEAN ");     // Catch: Throwable -> L23
        r4.append(Entry.access$1100(r3));     // Catch: Throwable -> L23
        r4.append(r3.getLengths());     // Catch: Throwable -> L23
        r4.append('\n');     // Catch: Throwable -> L23
        goto L15
    L17:
        r1.close();     // Catch: Throwable -> L26
        if (this.journalFile.exists() == false) goto L20;
        renameTo(this.journalFile, this.journalFileBackup, true);     // Catch: Throwable -> L26
    L20:
        renameTo(this.journalFileTmp, this.journalFile, false);     // Catch: Throwable -> L26
        this.journalFileBackup.delete();     // Catch: Throwable -> L26
        this.journalWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.journalFile, true), DiskLruCacheUtil.US_ASCII));     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L23:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L26
        throw th;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    private static void renameTo(File r0, File r1, boolean r2) {
        if (r2 == false) goto L5;
        deleteIfExists(r1);
    L5:
        if (r0.renameTo(r1) == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    private void trimToSize() {
    L3:
        if (this.size <= this.maxSize) goto L5;
        remove(this.lruEntries.entrySet().iterator().next().getKey());
        goto L3
    }

    private void validateKey(String r4) {
        if (LEGAL_KEY_PATTERN.matcher(r4).matches() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + r4 + "\"");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.journalWriter != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator r0 = new ArrayList(this.lruEntries.values()).iterator();     // Catch: Throwable -> L16
    L9:
        if (r0.hasNext() == false) goto L13;
        Entry r1 = (Entry) r0.next();     // Catch: Throwable -> L16
        if (Entry.access$700(r1) == null) goto L9;
        Entry.access$700(r1).abort();     // Catch: Throwable -> L16
        goto L9
    L13:
        trimToSize();     // Catch: Throwable -> L16
        this.journalWriter.close();     // Catch: Throwable -> L16
        this.journalWriter = null;     // Catch: Throwable -> L16
        monitor-exit(this);
    }

    public void delete() {
        close();
        DiskLruCacheUtil.deleteContents(this.directory);
    }

    public Editor edit(String r3) {
        return edit(r3, -1);
    }

    public synchronized void flush() {
        monitor-enter(this);
        checkNotClosed();     // Catch: Throwable -> L6
        trimToSize();     // Catch: Throwable -> L6
        this.journalWriter.flush();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized Snapshot get(String r12) {
        monitor-enter(this);
        checkNotClosed();     // Catch: Throwable -> L32
        validateKey(r12);     // Catch: Throwable -> L32
        Entry r0 = this.lruEntries.get(r12);     // Catch: Throwable -> L32
        if (r0 != null) goto L9;
        monitor-exit(this);
        return null;
    L9:
        if (Entry.access$600(r0) == true) goto L12;
        monitor-exit(this);
        return null;
    L12:
        InputStream[] r8 = new InputStream[this.valueCount];     // Catch: Throwable -> L32
        int r2 = 0;
        int r3 = 0;
    L36:
        if (r3 >= this.valueCount) goto L18;
        r8[r3] = new FileInputStream(r0.getCleanFile(r3));     // Catch: FileNotFoundException -> L35 Throwable -> L32
        r3 = r3 + 1;
        goto L36
    L18:
        this.redundantOpCount++;     // Catch: Throwable -> L32
        this.journalWriter.append("READ " + r12 + '\n');     // Catch: Throwable -> L32
        if (journalRebuildRequired() == false) goto L21;
        this.executorService.submit(this.cleanupCallable);     // Catch: Throwable -> L32
    L21:
        Snapshot r1 = new Snapshot(this, r12, Entry.access$1200(r0), r8, Entry.access$1000(r0), null);     // Catch: Throwable -> L32
        monitor-exit(this);
        return r1;
    L25:
        if (r2 >= this.valueCount) goto L30;
        InputStream r13 = r8[r2];     // Catch: Throwable -> L32
        if (r13 == null) goto L30;
        DiskLruCacheUtil.closeQuietly(r13);     // Catch: Throwable -> L32
        r2 = r2 + 1;
    L30:
        monitor-exit(this);
        return null;
    L32:
        th = move-exception;
        throw th;
    }

    public File getDirectory() {
        return this.directory;
    }

    public synchronized long getMaxSize() {
        monitor-enter(this);
        long r0 = this.maxSize;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean isClosed() {
        monitor-enter(this);
        if (this.journalWriter != null) goto L6;
        boolean r0 = true;
    L7:
        monitor-exit(this);
        return r0;
    L6:
        r0 = false;
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized boolean remove(String r8) {
        monitor-enter(this);
        checkNotClosed();     // Catch: Throwable -> L25
        validateKey(r8);     // Catch: Throwable -> L25
        Entry r0 = this.lruEntries.get(r8);     // Catch: Throwable -> L25
        int r1 = 0;
        if (r0 != null) goto L6;
    L23:
        monitor-exit(this);
        return false;
    L6:
        if (Entry.access$700(r0) != null) goto L23;
    L9:
        if (r1 >= this.valueCount) goto L18;
        File r2 = r0.getCleanFile(r1);     // Catch: Throwable -> L25
        if (r2.exists() == false) goto L17;
        if (r2.delete() == true) goto L17;
        throw new IOException("failed to delete " + r2);     // Catch: Throwable -> L25
    L17:
        this.size -= Entry.access$1000(r0)[r1];     // Catch: Throwable -> L25
        Entry.access$1000(r0)[r1] = 0;     // Catch: Throwable -> L25
        r1 = r1 + 1;     // Catch: Throwable -> L25
        goto L9
    L18:
        this.redundantOpCount++;     // Catch: Throwable -> L25
        this.journalWriter.append("REMOVE " + r8 + '\n');     // Catch: Throwable -> L25
        this.lruEntries.remove(r8);     // Catch: Throwable -> L25
        if (journalRebuildRequired() == false) goto L21;
        this.executorService.submit(this.cleanupCallable);     // Catch: Throwable -> L25
    L21:
        monitor-exit(this);
        return true;
    L25:
        th = move-exception;
        throw th;
    }

    public synchronized void setMaxSize(long r1) {
        monitor-enter(this);
        this.maxSize = r1;     // Catch: Throwable -> L6
        this.executorService.submit(this.cleanupCallable);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized long size() {
        monitor-enter(this);
        long r0 = this.size;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
