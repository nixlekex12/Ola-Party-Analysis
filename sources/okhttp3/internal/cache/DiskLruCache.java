package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.b;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.a;
import kotlin.text.Regex;
import kotlin.text.h;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class DiskLruCache implements Closeable, Flushable {

    @JvmField
    public static final long ANY_SEQUENCE_NUMBER = 0;

    @JvmField
    @NotNull
    public static final String CLEAN = null;

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final String DIRTY = null;

    @JvmField
    @NotNull
    public static final String JOURNAL_FILE = null;

    @JvmField
    @NotNull
    public static final String JOURNAL_FILE_BACKUP = null;

    @JvmField
    @NotNull
    public static final String JOURNAL_FILE_TEMP = null;

    @JvmField
    @NotNull
    public static final Regex LEGAL_KEY_PATTERN = null;

    @JvmField
    @NotNull
    public static final String MAGIC = null;

    @JvmField
    @NotNull
    public static final String READ = null;

    @JvmField
    @NotNull
    public static final String REMOVE = null;

    @JvmField
    @NotNull
    public static final String VERSION_1 = null;
    private final int appVersion;
    private boolean civilizedFileSystem;

    @NotNull
    private final TaskQueue cleanupQueue;

    @NotNull
    private final DiskLruCache$cleanupTask$1 cleanupTask;
    private boolean closed;

    @NotNull
    private final File directory;

    @NotNull
    private final FileSystem fileSystem;
    private boolean hasJournalErrors;
    private boolean initialized;

    @NotNull
    private final File journalFile;

    @NotNull
    private final File journalFileBackup;

    @NotNull
    private final File journalFileTmp;

    @Nullable
    private BufferedSink journalWriter;

    @NotNull
    private final LinkedHashMap<String, Entry> lruEntries;
    private long maxSize;
    private boolean mostRecentRebuildFailed;
    private boolean mostRecentTrimFailed;
    private long nextSequenceNumber;
    private int redundantOpCount;
    private long size;
    private final int valueCount;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public final class Editor {
        private boolean done;

        @NotNull
        private final Entry entry;
        final /* synthetic */ DiskLruCache this$0;

        @Nullable
        private final boolean[] written;

        public Editor(@NotNull DiskLruCache r2, Entry r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "entry");
            this.this$0 = r2;
            this.entry = r3;
            if (r3.getReadable$okhttp() == false) goto L5;
            boolean[] r4 = null;
        L6:
            this.written = r4;
            return;
        L5:
            r4 = new boolean[r2.getValueCount$okhttp()];
            goto L6
        }

        public final void abort() throws IOException {
            DiskLruCache r0 = this.this$0;
            monitor-enter(r0);
        L14:
            th = move-exception;
            throw th;
        L5:
            if ((!this.done) == false) goto L13;
            if (Intrinsics.c(getEntry$okhttp().getCurrentEditor$okhttp(), this) == false) goto L9;
            r0.completeEdit$okhttp(this, false);     // Catch: Throwable -> L14
        L9:
            this.done = true;     // Catch: Throwable -> L14
            Unit r1 = Unit.a;     // Catch: Throwable -> L14
            monitor-exit(r0);
            return;
        L13:
            throw new IllegalStateException("Check failed.".toString());     // Catch: Throwable -> L14
        }

        public final void commit() throws IOException {
            DiskLruCache r0 = this.this$0;
            monitor-enter(r0);
        L14:
            th = move-exception;
            throw th;
        L5:
            if ((!this.done) == false) goto L13;
            if (Intrinsics.c(getEntry$okhttp().getCurrentEditor$okhttp(), this) == false) goto L9;
            r0.completeEdit$okhttp(this, true);     // Catch: Throwable -> L14
        L9:
            this.done = true;     // Catch: Throwable -> L14
            Unit r1 = Unit.a;     // Catch: Throwable -> L14
            monitor-exit(r0);
            return;
        L13:
            throw new IllegalStateException("Check failed.".toString());     // Catch: Throwable -> L14
        }

        public final void detach$okhttp() {
            if (Intrinsics.c(this.entry.getCurrentEditor$okhttp(), this) == true) goto L5;
            return;
        L5:
            if (DiskLruCache.access$getCivilizedFileSystem$p(this.this$0) == false) goto L7;
            this.this$0.completeEdit$okhttp(this, false);
            return;
        L7:
            this.entry.setZombie$okhttp(true);
        }

        @NotNull
        public final Entry getEntry$okhttp() {
            return this.entry;
        }

        @Nullable
        public final boolean[] getWritten$okhttp() {
            return this.written;
        }

        @NotNull
        public final Sink newSink(int r4) {
            final DiskLruCache r0 = this.this$0;
            monitor-enter(r0);
        L24:
            th = move-exception;
            throw th;
        L5:
            if ((!this.done) == false) goto L23;
            if (Intrinsics.c(getEntry$okhttp().getCurrentEditor$okhttp(), this) == true) goto L12;
            Sink r5 = Okio.blackhole();     // Catch: Throwable -> L24
            monitor-exit(r0);
            return r5;
        L12:
            if (getEntry$okhttp().getReadable$okhttp() == true) goto L28;
            boolean[] r1 = getWritten$okhttp();     // Catch: Throwable -> L24
            Intrinsics.e(r1);     // Catch: Throwable -> L24
            r1[r4] = true;     // Catch: Throwable -> L24
        L28:
            FaultHidingSink r2 = new FaultHidingSink(r0.getFileSystem$okhttp().sink(getEntry$okhttp().getDirtyFiles$okhttp().get(r4)), new DiskLruCache$Editor$newSink$1$1(r0, this));     // Catch: Throwable -> L24
            monitor-exit(r0);
            return r2;
        L21:
            return Okio.blackhole();
        L23:
            throw new IllegalStateException("Check failed.".toString());     // Catch: Throwable -> L24
        }

        @Nullable
        public final Source newSource(int r5) {
            DiskLruCache r0 = this.this$0;
            monitor-enter(r0);
        L20:
            th = move-exception;
            throw th;
        L5:
            if ((!this.done) == false) goto L19;
            Source r2 = null;
            if (getEntry$okhttp().getReadable$okhttp() == true) goto L9;
        L16:
            monitor-exit(r0);
            return null;
        L9:
            if (Intrinsics.c(getEntry$okhttp().getCurrentEditor$okhttp(), this) == false) goto L16;
            if (getEntry$okhttp().getZombie$okhttp() == true) goto L16;
            r2 = r0.getFileSystem$okhttp().source(getEntry$okhttp().getCleanFiles$okhttp().get(r5));     // Catch: FileNotFoundException -> L23 Throwable -> L20
        L14:
            monitor-exit(r0);
            return r2;
        L19:
            throw new IllegalStateException("Check failed.".toString());     // Catch: Throwable -> L20
        }
    }

    @Metadata
    public final class Entry {

        @NotNull
        private final List<File> cleanFiles;

        @Nullable
        private Editor currentEditor;

        @NotNull
        private final List<File> dirtyFiles;

        @NotNull
        private final String key;

        @NotNull
        private final long[] lengths;
        private int lockingSourceCount;
        private boolean readable;
        private long sequenceNumber;
        final /* synthetic */ DiskLruCache this$0;
        private boolean zombie;

        public Entry(@NotNull DiskLruCache r7, String r8) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Intrinsics.checkNotNullParameter(r8, "key");
            this.this$0 = r7;
            this.key = r8;
            this.lengths = new long[r7.getValueCount$okhttp()];
            this.cleanFiles = new ArrayList();
            this.dirtyFiles = new ArrayList();
            StringBuilder r0 = new StringBuilder(r8);
            r0.append('.');
            int r9 = r0.length();
            int r10 = r7.getValueCount$okhttp();
            int r1 = 0;
        L3:
            if (r1 >= r10) goto L5;
            int r2 = r1 + 1;
            r0.append(r1);
            this.cleanFiles.add(new File(this.this$0.getDirectory(), r0.toString()));
            r0.append(".tmp");
            this.dirtyFiles.add(new File(this.this$0.getDirectory(), r0.toString()));
            r0.setLength(r9);
            r1 = r2;
            goto L3
        }

        private final Void invalidLengths(List<String> r3) throws IOException {
            throw new IOException(Intrinsics.o("unexpected journal line: ", r3));
        }

        private final Source newSource(int r3) {
            final Source r4 = this.this$0.getFileSystem$okhttp().source(this.cleanFiles.get(r3));
            if (DiskLruCache.access$getCivilizedFileSystem$p(this.this$0) == false) goto L5;
            return r4;
        L5:
            this.lockingSourceCount++;
            final DiskLruCache r1 = this.this$0;
            return new DiskLruCache$Entry$newSource$1(r4, r1, this);
        }

        @NotNull
        public final List<File> getCleanFiles$okhttp() {
            return this.cleanFiles;
        }

        @Nullable
        public final Editor getCurrentEditor$okhttp() {
            return this.currentEditor;
        }

        @NotNull
        public final List<File> getDirtyFiles$okhttp() {
            return this.dirtyFiles;
        }

        @NotNull
        public final String getKey$okhttp() {
            return this.key;
        }

        @NotNull
        public final long[] getLengths$okhttp() {
            return this.lengths;
        }

        public final int getLockingSourceCount$okhttp() {
            return this.lockingSourceCount;
        }

        public final boolean getReadable$okhttp() {
            return this.readable;
        }

        public final long getSequenceNumber$okhttp() {
            return this.sequenceNumber;
        }

        public final boolean getZombie$okhttp() {
            return this.zombie;
        }

        public final void setCurrentEditor$okhttp(@Nullable Editor r1) {
            this.currentEditor = r1;
        }

        public final void setLengths$okhttp(@NotNull List<String> r7) throws IOException {
            Intrinsics.checkNotNullParameter(r7, "strings");
            if (r7.size() != this.this$0.getValueCount$okhttp()) goto L12;
            int r0 = 0;
            int r1 = r7.size();     // Catch: NumberFormatException -> L10
        L6:
            if (r0 >= r1) goto L9;
            int r2 = r0 + 1;     // Catch: NumberFormatException -> L10
            this.lengths[r0] = Long.parseLong(r7.get(r0));     // Catch: NumberFormatException -> L10
            r0 = r2;
            goto L6
        L9:
            return;
        L10:
            invalidLengths(r7);
            throw new KotlinNothingValueException();
        L12:
            invalidLengths(r7);
            throw new KotlinNothingValueException();
        }

        public final void setLockingSourceCount$okhttp(int r1) {
            this.lockingSourceCount = r1;
        }

        public final void setReadable$okhttp(boolean r1) {
            this.readable = r1;
        }

        public final void setSequenceNumber$okhttp(long r1) {
            this.sequenceNumber = r1;
        }

        public final void setZombie$okhttp(boolean r1) {
            this.zombie = r1;
        }

        @Nullable
        public final Snapshot snapshot$okhttp() {
            DiskLruCache r0 = this.this$0;
            if (Util.assertionsEnabled == false) goto L10;
            if (Thread.holdsLock(r0) == true) goto L10;
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + r0);
        L10:
            if (this.readable == true) goto L13;
            return null;
        L13:
            if (DiskLruCache.access$getCivilizedFileSystem$p(this.this$0) == false) goto L15;
        L19:
            ArrayList r1 = new ArrayList();
            long[] r8 = (long[]) this.lengths.clone();
            int r2 = 0;
            int r3 = this.this$0.getValueCount$okhttp();     // Catch: FileNotFoundException -> L25
        L21:
            if (r2 >= r3) goto L23;
            r1.add(newSource(r2));     // Catch: FileNotFoundException -> L25
            r2 = r2 + 1;     // Catch: FileNotFoundException -> L25
            goto L21
        L23:
            return new Snapshot(this.this$0, this.key, this.sequenceNumber, r1, r8);
        L25:
            Iterator r4 = r1.iterator();
        L27:
            if (r4.hasNext() == false) goto L32;
            Util.closeQuietly((Source) r4.next());
            goto L27
        L32:
            this.this$0.removeEntry$okhttp(this);     // Catch: IOException -> L31
        L30:
            return null;
        L15:
            if (this.currentEditor == null) goto L17;
        L18:
            return null;
        L17:
            if (this.zombie == false) goto L19;
            goto L18
        }

        public final void writeLengths$okhttp(@NotNull BufferedSink r7) throws IOException {
            Intrinsics.checkNotNullParameter(r7, "writer");
            long[] r0 = this.lengths;
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L5;
            long r3 = r0[r2];
            r2 = r2 + 1;
            r7.writeByte(32).writeDecimalLong(r3);
            goto L3
        }
    }

    @Metadata
    public final class Snapshot implements Closeable {

        @NotNull
        private final String key;

        @NotNull
        private final long[] lengths;
        private final long sequenceNumber;

        @NotNull
        private final List<Source> sources;
        final /* synthetic */ DiskLruCache this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public Snapshot(@NotNull DiskLruCache r2, String r3, @NotNull long r4, @NotNull List<? extends Source> r6, long[] r7) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "key");
            Intrinsics.checkNotNullParameter(r6, "sources");
            Intrinsics.checkNotNullParameter(r7, "lengths");
            this.this$0 = r2;
            this.key = r3;
            this.sequenceNumber = r4;
            this.sources = r6;
            this.lengths = r7;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator<Source> r0 = this.sources.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            Util.closeQuietly(r0.next());
            goto L4
        }

        @Nullable
        public final Editor edit() throws IOException {
            return this.this$0.edit(this.key, this.sequenceNumber);
        }

        public final long getLength(int r4) {
            return this.lengths[r4];
        }

        @NotNull
        public final Source getSource(int r2) {
            return this.sources.get(r2);
        }

        @NotNull
        public final String key() {
            return this.key;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.cache.DiskLruCache$snapshots$1, reason: invalid class name */
    @Metadata
    public static final class AnonymousClass1 implements Iterator<Snapshot>, a {

        @NotNull
        private final Iterator<Entry> delegate;

        @Nullable
        private Snapshot nextSnapshot;

        @Nullable
        private Snapshot removeSnapshot;
        final /* synthetic */ DiskLruCache this$0;

        AnonymousClass1(DiskLruCache r2) {
            this.this$0 = r2;
            Iterator<Entry> r3 = new ArrayList(r2.getLruEntries$okhttp().values()).iterator();
            Intrinsics.checkNotNullExpressionValue(r3, "ArrayList(lruEntries.values).iterator()");
            this.delegate = r3;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextSnapshot == null) goto L5;
            return true;
        L5:
            DiskLruCache r0 = this.this$0;
            monitor-enter(r0);
        L26:
            th = move-exception;
            throw th;
        L9:
            if (r0.getClosed$okhttp() == false) goto L13;
            monitor-exit(r0);
            return false;
        L13:
            if (this.delegate.hasNext() == false) goto L23;
            Entry r2 = this.delegate.next();     // Catch: Throwable -> L26
            if (r2 != null) goto L17;
            Snapshot r3 = null;
        L18:
            if (r3 == null) goto L13;
            this.nextSnapshot = r3;     // Catch: Throwable -> L26
            monitor-exit(r0);
            return true;
        L17:
            r3 = r2.snapshot$okhttp();     // Catch: Throwable -> L26
            goto L18
        L23:
            Unit r1 = Unit.a;     // Catch: Throwable -> L26
            monitor-exit(r0);
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Snapshot next() {
            return next2();
        }

        @Override // java.util.Iterator
        @NotNull
        /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
        public Snapshot next2() {
            if (hasNext() == false) goto L7;
            Snapshot r0 = this.nextSnapshot;
            this.removeSnapshot = r0;
            this.nextSnapshot = null;
            Intrinsics.e(r0);
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            Snapshot r0 = this.removeSnapshot;
            if (r0 == null) goto L13;
            this.this$0.remove(r0.key());     // Catch: Throwable -> L7 IOException -> L14
        L7:
            th = move-exception;
            this.removeSnapshot = null;
            throw th;
        L10:
            this.removeSnapshot = null;
            return;
        L13:
            throw new IllegalStateException("remove() before next()".toString());
        }
    }

    static {
        Companion = new Companion(null);
        JOURNAL_FILE = "journal";
        JOURNAL_FILE_TEMP = "journal.tmp";
        JOURNAL_FILE_BACKUP = "journal.bkp";
        MAGIC = "libcore.io.DiskLruCache";
        VERSION_1 = "1";
        ANY_SEQUENCE_NUMBER = -1;
        LEGAL_KEY_PATTERN = new Regex("[a-z0-9_-]{1,120}");
        CLEAN = "CLEAN";
        DIRTY = "DIRTY";
        REMOVE = "REMOVE";
        READ = "READ";
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [okhttp3.internal.cache.DiskLruCache$cleanupTask$1] */
    public DiskLruCache(@NotNull FileSystem r5, @NotNull File r6, int r7, int r8, long r9, @NotNull TaskRunner r11) {
        Intrinsics.checkNotNullParameter(r5, "fileSystem");
        Intrinsics.checkNotNullParameter(r6, "directory");
        Intrinsics.checkNotNullParameter(r11, "taskRunner");
        this.fileSystem = r5;
        this.directory = r6;
        this.appVersion = r7;
        this.valueCount = r8;
        this.maxSize = r9;
        boolean r10 = false;
        this.lruEntries = new LinkedHashMap(0, 0.75f, true);
        this.cleanupQueue = r11.newQueue();
        final String r12 = Intrinsics.o(Util.okHttpName, " Cache");
        this.cleanupTask = new DiskLruCache$cleanupTask$1(this, r12);
        if (r9 <= 0) goto L5;
        boolean r13 = true;
    L6:
        if (r13 == false) goto L15;
        if (r8 <= 0) goto L9;
        r10 = true;
    L9:
        if (r10 == false) goto L13;
        this.journalFile = new File(r6, JOURNAL_FILE);
        this.journalFileTmp = new File(r6, JOURNAL_FILE_TEMP);
        this.journalFileBackup = new File(r6, JOURNAL_FILE_BACKUP);
        return;
    L13:
        throw new IllegalArgumentException("valueCount <= 0".toString());
    L15:
        throw new IllegalArgumentException("maxSize <= 0".toString());
    L5:
        r13 = false;
        goto L6
    }

    public static final /* synthetic */ boolean access$getCivilizedFileSystem$p(DiskLruCache r0) {
        return r0.civilizedFileSystem;
    }

    public static final /* synthetic */ boolean access$getInitialized$p(DiskLruCache r0) {
        return r0.initialized;
    }

    public static final /* synthetic */ boolean access$journalRebuildRequired(DiskLruCache r0) {
        return r0.journalRebuildRequired();
    }

    public static final /* synthetic */ void access$setHasJournalErrors$p(DiskLruCache r0, boolean r1) {
        r0.hasJournalErrors = r1;
    }

    public static final /* synthetic */ void access$setJournalWriter$p(DiskLruCache r0, BufferedSink r1) {
        r0.journalWriter = r1;
    }

    public static final /* synthetic */ void access$setMostRecentRebuildFailed$p(DiskLruCache r0, boolean r1) {
        r0.mostRecentRebuildFailed = r1;
    }

    public static final /* synthetic */ void access$setMostRecentTrimFailed$p(DiskLruCache r0, boolean r1) {
        r0.mostRecentTrimFailed = r1;
    }

    public static final /* synthetic */ void access$setRedundantOpCount$p(DiskLruCache r0, int r1) {
        r0.redundantOpCount = r1;
    }

    private final synchronized void checkNotClosed() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L5:
        if ((!this.closed) == false) goto L9;
        monitor-exit(this);
        return;
    L9:
        throw new IllegalStateException("cache is closed".toString());     // Catch: Throwable -> L10
    }

    public static /* synthetic */ Editor edit$default(DiskLruCache r0, String r1, long r2, int r4, Object r5) throws IOException {
        if ((r4 & 2) == 0) goto L6;
        r2 = ANY_SEQUENCE_NUMBER;
    L6:
        return r0.edit(r1, r2);
    }

    private final boolean journalRebuildRequired() {
        int r0 = this.redundantOpCount;
        if (r0 >= 2000) goto L5;
    L7:
        return false;
    L5:
        if (r0 < this.lruEntries.size()) goto L7;
        return true;
    }

    private final BufferedSink newJournalWriter() throws FileNotFoundException {
        return Okio.buffer(new FaultHidingSink(this.fileSystem.appendingSink(this.journalFile), new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
    }

    private final void processJournal() throws IOException {
        this.fileSystem.delete(this.journalFileTmp);
        Iterator<Entry> r0 = this.lruEntries.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        Entry r1 = r0.next();
        Intrinsics.checkNotNullExpressionValue(r1, "i.next()");
        Entry r2 = r1;
        int r3 = 0;
        if (r2.getCurrentEditor$okhttp() == null) goto L7;
        r2.setCurrentEditor$okhttp(null);
        int r4 = this.valueCount;
    L11:
        if (r3 >= r4) goto L13;
        this.fileSystem.delete(r2.getCleanFiles$okhttp().get(r3));
        this.fileSystem.delete(r2.getDirtyFiles$okhttp().get(r3));
        r3 = r3 + 1;
        goto L11
    L13:
        r0.remove();
        goto L4
    L7:
        int r5 = this.valueCount;
    L8:
        if (r3 >= r5) goto L4;
        this.size += r2.getLengths$okhttp()[r3];
        r3 = r3 + 1;
        goto L8
    }

    private final void readJournal() throws IOException {
        BufferedSource r1 = Okio.buffer(this.fileSystem.source(this.journalFile));
        String r2 = r1.readUtf8LineStrict();     // Catch: Throwable -> L28
        String r3 = r1.readUtf8LineStrict();     // Catch: Throwable -> L28
        String r4 = r1.readUtf8LineStrict();     // Catch: Throwable -> L28
        String r5 = r1.readUtf8LineStrict();     // Catch: Throwable -> L28
        String r6 = r1.readUtf8LineStrict();     // Catch: Throwable -> L28
        if (Intrinsics.c(MAGIC, r2) == false) goto L27;
        if (Intrinsics.c(VERSION_1, r3) == false) goto L27;
        if (Intrinsics.c(String.valueOf(this.appVersion), r4) == false) goto L27;
        if (Intrinsics.c(String.valueOf(getValueCount$okhttp()), r5) == false) goto L27;
        int r7 = 0;
        if (r6.length() <= 0) goto L15;
        boolean r8 = true;
    L16:
        if (r8 == true) goto L27;
    L34:
        readJournalLine(r1.readUtf8LineStrict());     // Catch: EOFException -> L19 Throwable -> L28
        r7 = r7 + 1;
        goto L34
    L19:
        this.redundantOpCount = r7 - getLruEntries$okhttp().size();     // Catch: Throwable -> L28
        if (r1.exhausted() == true) goto L22;
        rebuildJournal$okhttp();     // Catch: Throwable -> L28
    L23:
        Unit r0 = Unit.a;     // Catch: Throwable -> L28
        b.a(r1, null);
        return;
    L22:
        this.journalWriter = newJournalWriter();     // Catch: Throwable -> L28
        goto L23
    L15:
        r8 = false;
    L27:
        throw new IOException("unexpected journal header: [" + r2 + ", " + r3 + ", " + r5 + ", " + r6 + ']');     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        b.a(r1, th);
        throw th;
    }

    private final void readJournalLine(String r19) throws IOException {
        int r8 = h.g0(r19, ' ', 0, false, 6, null);
        if (r8 == (-1)) goto L37;
        int r11 = r8 + 1;
        int r1 = h.g0(r19, ' ', r11, false, 4, null);
        if (r1 != (-1)) goto L12;
        String r6 = r19.substring(r11);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).substring(startIndex)");
        String r12 = REMOVE;
        if (r8 == r12.length()) goto L9;
    L13:
        Entry r13 = this.lruEntries.get(r6);
        if (r13 != null) goto L16;
        r13 = new Entry(this, r6);
        this.lruEntries.put(r6, r13);
    L16:
        if (r1 == (-1)) goto L22;
        String r7 = CLEAN;
        if (r8 != r7.length()) goto L22;
        if (h.P(r19, r7, false, 2, null) == false) goto L22;
        String r14 = r19.substring(r1 + 1);
        Intrinsics.checkNotNullExpressionValue(r14, "this as java.lang.String).substring(startIndex)");
        List<String> r2 = h.I0(r14, new char[]{' '}, false, 0, 6, null);
        r13.setReadable$okhttp(true);
        r13.setCurrentEditor$okhttp(null);
        r13.setLengths$okhttp(r2);
        return;
    L22:
        if (r1 != (-1)) goto L28;
        String r3 = DIRTY;
        if (r8 != r3.length()) goto L28;
        if (h.P(r19, r3, false, 2, null) == false) goto L28;
        r13.setCurrentEditor$okhttp(new Editor(this, r13));
        return;
    L28:
        if (r1 != (-1)) goto L35;
        String r4 = READ;
        if (r8 != r4.length()) goto L35;
        if (h.P(r19, r4, false, 2, null) == false) goto L35;
        return;
    L35:
        throw new IOException(Intrinsics.o("unexpected journal line: ", r19));
    L9:
        if (h.P(r19, r12, false, 2, null) == false) goto L13;
        this.lruEntries.remove(r6);
        return;
    L12:
        r6 = r19.substring(r11, r1);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        goto L13
    L37:
        throw new IOException(Intrinsics.o("unexpected journal line: ", r19));
    }

    private final boolean removeOldestEntry() {
        Iterator<Entry> r0 = this.lruEntries.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        Entry r1 = r0.next();
        if (r1.getZombie$okhttp() == true) goto L4;
        Intrinsics.checkNotNullExpressionValue(r1, "toEvict");
        removeEntry$okhttp(r1);
        return true;
    L9:
        return false;
    }

    private final void validateKey(String r3) {
        if (LEGAL_KEY_PATTERN.matches(r3) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + r3 + '\"').toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L4:
        if (this.initialized == true) goto L6;
    L23:
        this.closed = true;     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L6:
        if (this.closed == true) goto L23;
        Collection<Entry> r0 = this.lruEntries.values();     // Catch: Throwable -> L26
        Intrinsics.checkNotNullExpressionValue(r0, "lruEntries.values");     // Catch: Throwable -> L26
        int r2 = 0;
        Object[] r1 = r0.toArray(new Entry[0]);     // Catch: Throwable -> L26
        if (r1 == null) goto L22;
        Entry[] r3 = (Entry[]) r1;     // Catch: Throwable -> L26
        int r4 = r3.length;     // Catch: Throwable -> L26
    L11:
        if (r2 >= r4) goto L18;
        Entry r5 = r3[r2];     // Catch: Throwable -> L26
        r2 = r2 + 1;     // Catch: Throwable -> L26
        if (r5.getCurrentEditor$okhttp() == null) goto L11;
        Editor r6 = r5.getCurrentEditor$okhttp();     // Catch: Throwable -> L26
        if (r6 == null) goto L11;
        r6.detach$okhttp();     // Catch: Throwable -> L26
        goto L11
    L18:
        trimToSize();     // Catch: Throwable -> L26
        BufferedSink r7 = this.journalWriter;     // Catch: Throwable -> L26
        Intrinsics.e(r7);     // Catch: Throwable -> L26
        r7.close();     // Catch: Throwable -> L26
        this.journalWriter = null;     // Catch: Throwable -> L26
        this.closed = true;     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L22:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: Throwable -> L26
    }

    public final synchronized void completeEdit$okhttp(@NotNull Editor r10, boolean r11) throws IOException {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r10, "editor");     // Catch: Throwable -> L54
        Entry r0 = r10.getEntry$okhttp();     // Catch: Throwable -> L54
        if (Intrinsics.c(r0.getCurrentEditor$okhttp(), r10) == false) goto L53;
        int r1 = 0;
        if (r11 == true) goto L8;
    L21:
        int r12 = this.valueCount;     // Catch: Throwable -> L54
    L22:
        if (r1 >= r12) goto L32;
        int r2 = r1 + 1;     // Catch: Throwable -> L54
        File r3 = r0.getDirtyFiles$okhttp().get(r1);     // Catch: Throwable -> L54
        if (r11 == true) goto L26;
    L30:
        this.fileSystem.delete(r3);     // Catch: Throwable -> L54
    L31:
        r1 = r2;
        goto L22
    L26:
        if (r0.getZombie$okhttp() == true) goto L30;
        if (this.fileSystem.exists(r3) == false) goto L31;
        File r4 = r0.getCleanFiles$okhttp().get(r1);     // Catch: Throwable -> L54
        this.fileSystem.rename(r3, r4);     // Catch: Throwable -> L54
        long r5 = r0.getLengths$okhttp()[r1];     // Catch: Throwable -> L54
        long r6 = this.fileSystem.size(r4);     // Catch: Throwable -> L54
        r0.getLengths$okhttp()[r1] = r6;     // Catch: Throwable -> L54
        this.size = (this.size - r5) + r6;     // Catch: Throwable -> L54
        goto L31
    L32:
        r0.setCurrentEditor$okhttp(null);     // Catch: Throwable -> L54
        if (r0.getZombie$okhttp() == false) goto L37;
        removeEntry$okhttp(r0);     // Catch: Throwable -> L54
        monitor-exit(this);
        return;
    L37:
        this.redundantOpCount++;     // Catch: Throwable -> L54
        BufferedSink r13 = this.journalWriter;     // Catch: Throwable -> L54
        Intrinsics.e(r13);     // Catch: Throwable -> L54
        if (r0.getReadable$okhttp() == true) goto L42;
        if (r11 == true) goto L42;
        getLruEntries$okhttp().remove(r0.getKey$okhttp());     // Catch: Throwable -> L54
        r13.writeUtf8(REMOVE).writeByte(32);     // Catch: Throwable -> L54
        r13.writeUtf8(r0.getKey$okhttp());     // Catch: Throwable -> L54
        r13.writeByte(10);     // Catch: Throwable -> L54
    L45:
        r13.flush();     // Catch: Throwable -> L54
        if (this.size <= this.maxSize) goto L48;
    L49:
        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0, 2, null);     // Catch: Throwable -> L54
    L50:
        monitor-exit(this);
        return;
    L48:
        if (journalRebuildRequired() == false) goto L50;
    L42:
        r0.setReadable$okhttp(true);     // Catch: Throwable -> L54
        r13.writeUtf8(CLEAN).writeByte(32);     // Catch: Throwable -> L54
        r13.writeUtf8(r0.getKey$okhttp());     // Catch: Throwable -> L54
        r0.writeLengths$okhttp(r13);     // Catch: Throwable -> L54
        r13.writeByte(10);     // Catch: Throwable -> L54
        if (r11 == false) goto L45;
        long r7 = this.nextSequenceNumber;     // Catch: Throwable -> L54
        this.nextSequenceNumber = 1 + r7;     // Catch: Throwable -> L54
        r0.setSequenceNumber$okhttp(r7);     // Catch: Throwable -> L54
        goto L45
    L8:
        if (r0.getReadable$okhttp() == true) goto L21;
        int r8 = this.valueCount;     // Catch: Throwable -> L54
        int r9 = 0;
    L10:
        if (r9 >= r8) goto L21;
        int r14 = r9 + 1;     // Catch: Throwable -> L54
        boolean[] r15 = r10.getWritten$okhttp();     // Catch: Throwable -> L54
        Intrinsics.e(r15);     // Catch: Throwable -> L54
        if (r15[r9] == false) goto L19;
        if (this.fileSystem.exists(r0.getDirtyFiles$okhttp().get(r9)) == false) goto L15;
        r9 = r14;
        goto L10
    L15:
        r10.abort();     // Catch: Throwable -> L54
        monitor-exit(this);
        return;
    L19:
        r10.abort();     // Catch: Throwable -> L54
        throw new IllegalStateException(Intrinsics.o("Newly created entry didn't create value for index ", Integer.valueOf(r9)));     // Catch: Throwable -> L54
    L53:
        throw new IllegalStateException("Check failed.".toString());     // Catch: Throwable -> L54
    L54:
        th = move-exception;
        throw th;
    }

    public final void delete() throws IOException {
        close();
        this.fileSystem.deleteContents(this.directory);
    }

    @JvmOverloads
    @Nullable
    public final Editor edit(@NotNull String r8) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "key");
        return edit$default(this, r8, 0, 2, null);
    }

    @JvmOverloads
    @Nullable
    public final synchronized Editor edit(@NotNull String r11, long r12) throws IOException {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r11, "key");     // Catch: Throwable -> L39
        initialize();     // Catch: Throwable -> L39
        checkNotClosed();     // Catch: Throwable -> L39
        validateKey(r11);     // Catch: Throwable -> L39
        Entry r0 = this.lruEntries.get(r11);     // Catch: Throwable -> L39
        if (r12 == ANY_SEQUENCE_NUMBER) goto L11;
        if (r0 != null) goto L8;
    L9:
        monitor-exit(this);
        return null;
    L8:
        if (r0.getSequenceNumber$okhttp() != r12) goto L9;
    L11:
        if (r0 != null) goto L13;
        Editor r13 = null;
    L14:
        if (r13 == null) goto L17;
        monitor-exit(this);
        return null;
    L17:
        if (r0 == null) goto L23;
        if (r0.getLockingSourceCount$okhttp() == 0) goto L23;
        monitor-exit(this);
        return null;
    L23:
        if (this.mostRecentTrimFailed == false) goto L25;
    L36:
        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0, 2, null);     // Catch: Throwable -> L39
        monitor-exit(this);
        return null;
    L25:
        if (this.mostRecentRebuildFailed == true) goto L36;
        BufferedSink r14 = this.journalWriter;     // Catch: Throwable -> L39
        Intrinsics.e(r14);     // Catch: Throwable -> L39
        r14.writeUtf8(DIRTY).writeByte(32).writeUtf8(r11).writeByte(10);     // Catch: Throwable -> L39
        r14.flush();     // Catch: Throwable -> L39
        if (this.hasJournalErrors == false) goto L31;
        monitor-exit(this);
        return null;
    L31:
        if (r0 != null) goto L33;
        r0 = new Entry(this, r11);     // Catch: Throwable -> L39
        this.lruEntries.put(r11, r0);     // Catch: Throwable -> L39
    L33:
        Editor r15 = new Editor(this, r0);     // Catch: Throwable -> L39
        r0.setCurrentEditor$okhttp(r15);     // Catch: Throwable -> L39
        monitor-exit(this);
        return r15;
    L13:
        r13 = r0.getCurrentEditor$okhttp();     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;
    }

    public final synchronized void evictAll() throws IOException {
        monitor-enter(this);
        initialize();     // Catch: Throwable -> L13
        Collection<Entry> r0 = this.lruEntries.values();     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r0, "lruEntries.values");     // Catch: Throwable -> L13
        Object[] r1 = r0.toArray(new Entry[0]);     // Catch: Throwable -> L13
        if (r1 == null) goto L12;
        Entry[] r2 = (Entry[]) r1;     // Catch: Throwable -> L13
        int r3 = r2.length;     // Catch: Throwable -> L13
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L8;
        Entry r5 = r2[r4];     // Catch: Throwable -> L13
        r4 = r4 + 1;     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r5, "entry");     // Catch: Throwable -> L13
        removeEntry$okhttp(r5);     // Catch: Throwable -> L13
        goto L6
    L8:
        this.mostRecentTrimFailed = false;     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L12:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.initialized == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        checkNotClosed();     // Catch: Throwable -> L10
        trimToSize();     // Catch: Throwable -> L10
        BufferedSink r0 = this.journalWriter;     // Catch: Throwable -> L10
        Intrinsics.e(r0);     // Catch: Throwable -> L10
        r0.flush();     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    @Nullable
    public final synchronized Snapshot get(@NotNull String r8) throws IOException {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r8, "key");     // Catch: Throwable -> L17
        initialize();     // Catch: Throwable -> L17
        checkNotClosed();     // Catch: Throwable -> L17
        validateKey(r8);     // Catch: Throwable -> L17
        Entry r0 = this.lruEntries.get(r8);     // Catch: Throwable -> L17
        if (r0 != null) goto L8;
        monitor-exit(this);
        return null;
    L8:
        Snapshot r1 = r0.snapshot$okhttp();     // Catch: Throwable -> L17
        if (r1 != null) goto L12;
        monitor-exit(this);
        return null;
    L12:
        this.redundantOpCount++;     // Catch: Throwable -> L17
        BufferedSink r2 = this.journalWriter;     // Catch: Throwable -> L17
        Intrinsics.e(r2);     // Catch: Throwable -> L17
        r2.writeUtf8(READ).writeByte(32).writeUtf8(r8).writeByte(10);     // Catch: Throwable -> L17
        if (journalRebuildRequired() == false) goto L15;
        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0, 2, null);     // Catch: Throwable -> L17
    L15:
        monitor-exit(this);
        return r1;
    L17:
        th = move-exception;
        throw th;
    }

    public final boolean getClosed$okhttp() {
        return this.closed;
    }

    @NotNull
    public final File getDirectory() {
        return this.directory;
    }

    @NotNull
    public final FileSystem getFileSystem$okhttp() {
        return this.fileSystem;
    }

    @NotNull
    public final LinkedHashMap<String, Entry> getLruEntries$okhttp() {
        return this.lruEntries;
    }

    public final synchronized long getMaxSize() {
        monitor-enter(this);
        long r0 = this.maxSize;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final int getValueCount$okhttp() {
        return this.valueCount;
    }

    public final synchronized void initialize() throws IOException {
        monitor-enter(this);
    L37:
        th = move-exception;
        throw th;
    L4:
        if (Util.assertionsEnabled == false) goto L11;
        if (Thread.holdsLock(this) == true) goto L11;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);     // Catch: Throwable -> L37
    L11:
        if (this.initialized == false) goto L15;
        monitor-exit(this);
        return;
    L15:
        if (this.fileSystem.exists(this.journalFileBackup) == true) goto L17;
    L20:
        this.civilizedFileSystem = Util.isCivilized(this.fileSystem, this.journalFileBackup);     // Catch: Throwable -> L37
        if (this.fileSystem.exists(this.journalFile) == true) goto L42;
    L34:
        rebuildJournal$okhttp();     // Catch: Throwable -> L37
        this.initialized = true;     // Catch: Throwable -> L37
        monitor-exit(this);
        return;
    L42:
        readJournal();     // Catch: IOException -> L26 Throwable -> L37
        processJournal();     // Catch: IOException -> L26 Throwable -> L37
        this.initialized = true;     // Catch: IOException -> L26 Throwable -> L37
        monitor-exit(this);
        return;
    L26:
        e = move-exception;
        Platform.Companion.get().log("DiskLruCache " + this.directory + " is corrupt: " + e.getMessage() + ", removing", 5, e);     // Catch: Throwable -> L37
        delete();     // Catch: Throwable -> L31
        this.closed = false;     // Catch: Throwable -> L37
        goto L34
    L31:
        th = move-exception;
        this.closed = false;     // Catch: Throwable -> L37
        throw th;     // Catch: Throwable -> L37
    L17:
        if (this.fileSystem.exists(this.journalFile) == false) goto L19;
        this.fileSystem.delete(this.journalFileBackup);     // Catch: Throwable -> L37
        goto L20
    L19:
        this.fileSystem.rename(this.journalFileBackup, this.journalFile);     // Catch: Throwable -> L37
        goto L20
    }

    public final synchronized boolean isClosed() {
        monitor-enter(this);
        boolean r0 = this.closed;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void rebuildJournal$okhttp() throws IOException {
        monitor-enter(this);
        BufferedSink r0 = this.journalWriter;     // Catch: Throwable -> L29
        if (r0 == null) goto L7;
        r0.close();     // Catch: Throwable -> L29
    L7:
        BufferedSink r1 = Okio.buffer(this.fileSystem.sink(this.journalFileTmp));     // Catch: Throwable -> L29
        r1.writeUtf8(MAGIC).writeByte(10);     // Catch: Throwable -> L24
        r1.writeUtf8(VERSION_1).writeByte(10);     // Catch: Throwable -> L24
        r1.writeDecimalLong(this.appVersion).writeByte(10);     // Catch: Throwable -> L24
        r1.writeDecimalLong(getValueCount$okhttp()).writeByte(10);     // Catch: Throwable -> L24
        r1.writeByte(10);     // Catch: Throwable -> L24
        Iterator<Entry> r2 = getLruEntries$okhttp().values().iterator();     // Catch: Throwable -> L24
    L11:
        if (r2.hasNext() == false) goto L17;
        Entry r4 = r2.next();     // Catch: Throwable -> L24
        if (r4.getCurrentEditor$okhttp() == null) goto L16;
        r1.writeUtf8(DIRTY).writeByte(32);     // Catch: Throwable -> L24
        r1.writeUtf8(r4.getKey$okhttp());     // Catch: Throwable -> L24
    L15:
        r1.writeByte(10);     // Catch: Throwable -> L24
        goto L11
    L16:
        r1.writeUtf8(CLEAN).writeByte(32);     // Catch: Throwable -> L24
        r1.writeUtf8(r4.getKey$okhttp());     // Catch: Throwable -> L24
        r4.writeLengths$okhttp(r1);     // Catch: Throwable -> L24
        goto L15
    L17:
        Unit r3 = Unit.a;     // Catch: Throwable -> L24
        b.a(r1, null);     // Catch: Throwable -> L29
        if (this.fileSystem.exists(this.journalFile) == false) goto L21;
        this.fileSystem.rename(this.journalFile, this.journalFileBackup);     // Catch: Throwable -> L29
    L21:
        this.fileSystem.rename(this.journalFileTmp, this.journalFile);     // Catch: Throwable -> L29
        this.fileSystem.delete(this.journalFileBackup);     // Catch: Throwable -> L29
        this.journalWriter = newJournalWriter();     // Catch: Throwable -> L29
        this.hasJournalErrors = false;     // Catch: Throwable -> L29
        this.mostRecentRebuildFailed = false;     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        b.a(r1, th);     // Catch: Throwable -> L29
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean remove(@NotNull String r7) throws IOException {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r7, "key");     // Catch: Throwable -> L15
        initialize();     // Catch: Throwable -> L15
        checkNotClosed();     // Catch: Throwable -> L15
        validateKey(r7);     // Catch: Throwable -> L15
        Entry r8 = this.lruEntries.get(r7);     // Catch: Throwable -> L15
        if (r8 != null) goto L8;
        monitor-exit(this);
        return false;
    L8:
        boolean r9 = removeEntry$okhttp(r8);     // Catch: Throwable -> L15
        if (r9 == true) goto L11;
    L13:
        monitor-exit(this);
        return r9;
    L11:
        if (this.size > this.maxSize) goto L13;
        this.mostRecentTrimFailed = false;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    public final boolean removeEntry$okhttp(@NotNull Entry r12) throws IOException {
        Intrinsics.checkNotNullParameter(r12, "entry");
        if (this.civilizedFileSystem == false) goto L5;
    L16:
        Editor r0 = r12.getCurrentEditor$okhttp();
        if (r0 == null) goto L20;
        r0.detach$okhttp();
    L20:
        int r1 = 0;
        int r4 = this.valueCount;
    L21:
        if (r1 >= r4) goto L23;
        this.fileSystem.delete(r12.getCleanFiles$okhttp().get(r1));
        this.size -= r12.getLengths$okhttp()[r1];
        r12.getLengths$okhttp()[r1] = 0;
        r1 = r1 + 1;
        goto L21
    L23:
        this.redundantOpCount++;
        BufferedSink r2 = this.journalWriter;
        if (r2 == null) goto L27;
        r2.writeUtf8(REMOVE);
        r2.writeByte(32);
        r2.writeUtf8(r12.getKey$okhttp());
        r2.writeByte(10);
    L27:
        this.lruEntries.remove(r12.getKey$okhttp());
        if (journalRebuildRequired() == false) goto L30;
        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0, 2, null);
    L30:
        return true;
    L5:
        if (r12.getLockingSourceCount$okhttp() <= 0) goto L11;
        BufferedSink r3 = this.journalWriter;
        if (r3 == null) goto L11;
        r3.writeUtf8(DIRTY);
        r3.writeByte(32);
        r3.writeUtf8(r12.getKey$okhttp());
        r3.writeByte(10);
        r3.flush();
    L11:
        if (r12.getLockingSourceCount$okhttp() <= 0) goto L13;
    L14:
        r12.setZombie$okhttp(true);
        return true;
    L13:
        if (r12.getCurrentEditor$okhttp() == null) goto L16;
        goto L14
    }

    public final void setClosed$okhttp(boolean r1) {
        this.closed = r1;
    }

    public final synchronized void setMaxSize(long r7) {
        monitor-enter(this);
        this.maxSize = r7;     // Catch: Throwable -> L8
        if (this.initialized == false) goto L6;
        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0, 2, null);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized long size() throws IOException {
        monitor-enter(this);
        initialize();     // Catch: Throwable -> L6
        long r0 = this.size;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized Iterator<Snapshot> snapshots() throws IOException {
        monitor-enter(this);
        initialize();     // Catch: Throwable -> L6
        AnonymousClass1 r0 = new AnonymousClass1(this);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final void trimToSize() throws IOException {
    L3:
        if (this.size <= this.maxSize) goto L7;
        if (removeOldestEntry() == true) goto L3;
        return;
    L7:
        this.mostRecentTrimFailed = false;
    }
}
