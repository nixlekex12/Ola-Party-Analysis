package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.GlobalMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.firebase.transport.LogSourceMetrics;
import com.google.android.datatransport.runtime.firebase.transport.StorageMetrics;
import com.google.android.datatransport.runtime.firebase.transport.TimeWindow;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes2.dex */
@Singleton
@WorkerThread
public class SQLiteEventStore implements EventStore, SynchronizationGuard, ClientHealthMetricsStore {
    private static final Encoding PROTOBUF_ENCODING = null;
    private final EventStoreConfig config;
    private final Clock monotonicClock;
    private final javax.inject.a<String> packageName;
    private final SchemaManager schemaManager;
    private final Clock wallClock;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    interface Function<T, U> {
        U apply(T r1);
    }

    private static class Metadata {
        final String key;
        final String value;

        private Metadata(String r1, String r2) {
            this.key = r1;
            this.value = r2;
        }

        /* synthetic */ Metadata(String r1, String r2, AnonymousClass1 r3) {
            this(r1, r2);
        }
    }

    interface Producer<T> {
        T produce();
    }

    static {
        PROTOBUF_ENCODING = Encoding.of("proto");
    }

    @Inject
    SQLiteEventStore(@WallTime Clock r1, @Monotonic Clock r2, EventStoreConfig r3, SchemaManager r4, @Named javax.inject.a<String> r5) {
        this.schemaManager = r4;
        this.wallClock = r1;
        this.monotonicClock = r2;
        this.config = r3;
        this.packageName = r5;
    }

    public static /* synthetic */ Long B(Cursor r0) {
        return lambda$getTransportContextId$2(r0);
    }

    public static /* synthetic */ Object C(SQLiteEventStore r0, String r1, String r2, SQLiteDatabase r3) {
        return r0.lambda$recordFailure$4(r1, r2, r3);
    }

    public static /* synthetic */ Long K(SQLiteEventStore r0, EventInternal r1, TransportContext r2, SQLiteDatabase r3) {
        return r0.lambda$persist$1(r1, r2, r3);
    }

    public static /* synthetic */ Object O(Map r0, Cursor r1) {
        return lambda$loadMetadata$16(r0, r1);
    }

    public static /* synthetic */ ClientMetrics Q(SQLiteEventStore r0, Map r1, ClientMetrics.Builder r2, Cursor r3) {
        return r0.lambda$loadClientMetrics$19(r1, r2, r3);
    }

    public static /* synthetic */ Object R(SQLiteEventStore r0, Cursor r1) {
        return r0.lambda$recordFailure$3(r1);
    }

    public static /* synthetic */ Integer V(SQLiteEventStore r0, long r1, SQLiteDatabase r3) {
        return r0.lambda$cleanUp$12(r1, r3);
    }

    public static /* synthetic */ List W(SQLiteDatabase r0) {
        return lambda$loadActiveContexts$10(r0);
    }

    public static /* synthetic */ SQLiteDatabase a(Throwable r0) {
        return lambda$getDb$0(r0);
    }

    public static /* synthetic */ Boolean a0(Cursor r0) {
        return lambda$recordLogEventDropped$17(r0);
    }

    public static /* synthetic */ Object b(Throwable r0) {
        return lambda$ensureBeginTransaction$25(r0);
    }

    public static /* synthetic */ TimeWindow c(long r0, Cursor r2) {
        return lambda$getTimeWindow$21(r0, r2);
    }

    private LogEventDropped.Reason convertToReason(int r4) {
        LogEventDropped.Reason r0 = LogEventDropped.Reason.REASON_UNKNOWN;
        if (r4 != r0.getNumber()) goto L5;
        return r0;
    L5:
        LogEventDropped.Reason r1 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (r4 != r1.getNumber()) goto L8;
        return r1;
    L8:
        LogEventDropped.Reason r2 = LogEventDropped.Reason.CACHE_FULL;
        if (r4 != r2.getNumber()) goto L11;
        return r2;
    L11:
        LogEventDropped.Reason r3 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (r4 != r3.getNumber()) goto L14;
        return r3;
    L14:
        LogEventDropped.Reason r5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (r4 != r5.getNumber()) goto L17;
        return r5;
    L17:
        LogEventDropped.Reason r6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (r4 != r6.getNumber()) goto L20;
        return r6;
    L20:
        LogEventDropped.Reason r7 = LogEventDropped.Reason.SERVER_ERROR;
        if (r4 != r7.getNumber()) goto L23;
        return r7;
    L23:
        Logging.d("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(r4));
        return r0;
    }

    public static /* synthetic */ List d(SQLiteEventStore r0, TransportContext r1, SQLiteDatabase r2) {
        return r0.lambda$loadBatch$8(r1, r2);
    }

    public static /* synthetic */ Object e(SQLiteDatabase r0) {
        return lambda$ensureBeginTransaction$24(r0);
    }

    private void ensureBeginTransaction(final SQLiteDatabase r2) {
        retryIfDbLocked(new k(r2), new m());
    }

    private long ensureTransportContext(SQLiteDatabase r5, TransportContext r6) {
        Long r0 = getTransportContextId(r5, r6);
        if (r0 != null) goto L5;
        ContentValues r1 = new ContentValues();
        r1.put("backend_name", r6.getBackendName());
        r1.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(PriorityMapping.toInt(r6.getPriority())));
        r1.put("next_request_ms", 0);
        if (r6.getExtras() == null) goto L10;
        r1.put("extras", Base64.encodeToString(r6.getExtras(), 0));
    L10:
        return r5.insert("transport_contexts", null, r1);
    L5:
        return r0.longValue();
    }

    public static /* synthetic */ Object g(long r0, TransportContext r2, SQLiteDatabase r3) {
        return lambda$recordNextCallTime$7(r0, r2, r3);
    }

    private GlobalMetrics getGlobalMetrics() {
        return GlobalMetrics.newBuilder().setStorageMetrics(StorageMetrics.newBuilder().setCurrentCacheSizeBytes(getByteSize()).setMaxCacheSizeBytes(EventStoreConfig.DEFAULT.getMaxStorageSizeInBytes()).build()).build();
    }

    private long getPageCount() {
        return getDb().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long getPageSize() {
        return getDb().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private TimeWindow getTimeWindow() {
        final long r0 = this.wallClock.getTime();
        return (TimeWindow) inTransaction(new w(r0));
    }

    @Nullable
    private Long getTransportContextId(SQLiteDatabase r14, TransportContext r15) {
        StringBuilder r0 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList r1 = new ArrayList(Arrays.asList(new String[]{r15.getBackendName(), String.valueOf(PriorityMapping.toInt(r15.getPriority()))}));
        if (r15.getExtras() == null) goto L5;
        r0.append(" and extras = ?");
        r1.add(Base64.encodeToString(r15.getExtras(), 0));
    L7:
        return (Long) tryWithCursor(r14.query("transport_contexts", new String[]{"_id"}, r0.toString(), (String[]) r1.toArray(new String[0]), null, null, null), new t());
    L5:
        r0.append(" and extras is null");
        goto L7
    }

    public static /* synthetic */ byte[] h(Cursor r0) {
        return lambda$readPayload$15(r0);
    }

    public static /* synthetic */ Object i(SQLiteDatabase r0) {
        return lambda$clearDb$13(r0);
    }

    private boolean isStorageAtLimit() {
        if ((getPageCount() * getPageSize()) < this.config.getMaxStorageSizeInBytes()) goto L5;
        return true;
    L5:
        return false;
    }

    public static /* synthetic */ List j(Cursor r0) {
        return lambda$loadActiveContexts$9(r0);
    }

    private List<PersistedEvent> join(List<PersistedEvent> r7, Map<Long, Set<Metadata>> r8) {
        ListIterator<PersistedEvent> r0 = r7.listIterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        PersistedEvent r1 = r0.next();
        if (r8.containsKey(Long.valueOf(r1.getId())) == false) goto L4;
        EventInternal.Builder r2 = r1.getEvent().toBuilder();
        Iterator<Metadata> r3 = r8.get(Long.valueOf(r1.getId())).iterator();
    L10:
        if (r3.hasNext() == false) goto L12;
        Metadata r4 = r3.next();
        r2.addMetadata(r4.key, r4.value);
        goto L10
    L12:
        r0.set(PersistedEvent.create(r1.getId(), r1.getTransportContext(), r2.build()));
        goto L4
    L13:
        return r7;
    }

    public static /* synthetic */ Object k(String r0, LogEventDropped.Reason r1, long r2, SQLiteDatabase r4) {
        return lambda$recordLogEventDropped$18(r0, r1, r2, r4);
    }

    private /* synthetic */ Object lambda$cleanUp$11(Cursor r5) {
    L3:
        if (r5.moveToNext() == false) goto L5;
        recordLogEventDropped(r5.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, r5.getString(1));
        goto L3
    L5:
        return null;
    }

    private /* synthetic */ Integer lambda$cleanUp$12(long r2, SQLiteDatabase r4) {
        String[] r0 = {String.valueOf(r2)};
        tryWithCursor(r4.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", r0), new r(this));
        return Integer.valueOf(r4.delete("events", "timestamp_ms < ?", r0));
    }

    private static /* synthetic */ Object lambda$clearDb$13(SQLiteDatabase r4) {
        r4.delete("events", null, new String[0]);
        r4.delete("transport_contexts", null, new String[0]);
        return null;
    }

    private static /* synthetic */ Object lambda$ensureBeginTransaction$24(SQLiteDatabase r0) {
        r0.beginTransaction();
        return null;
    }

    private static /* synthetic */ Object lambda$ensureBeginTransaction$25(Throwable r2) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", r2);
    }

    private static /* synthetic */ SQLiteDatabase lambda$getDb$0(Throwable r2) {
        throw new SynchronizationException("Timed out while trying to open db.", r2);
    }

    private static /* synthetic */ Long lambda$getNextCallTime$5(Cursor r2) {
        if (r2.moveToNext() == false) goto L7;
        long r0 = r2.getLong(0);
    L6:
        return Long.valueOf(r0);
    L7:
        r0 = 0;
        goto L6
    }

    private static /* synthetic */ TimeWindow lambda$getTimeWindow$21(long r2, Cursor r4) {
        r4.moveToNext();
        long r0 = r4.getLong(0);
        return TimeWindow.newBuilder().setStartMs(r0).setEndMs(r2).build();
    }

    private static /* synthetic */ TimeWindow lambda$getTimeWindow$22(final long r2, SQLiteDatabase r4) {
        return (TimeWindow) tryWithCursor(r4.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new s(r2));
    }

    private static /* synthetic */ Long lambda$getTransportContextId$2(Cursor r2) {
        if (r2.moveToNext() == true) goto L7;
        return null;
    L7:
        return Long.valueOf(r2.getLong(0));
    }

    private /* synthetic */ Boolean lambda$hasPendingEventsFor$6(TransportContext r3, SQLiteDatabase r4) {
        Long r5 = getTransportContextId(r4, r3);
        if (r5 != null) goto L7;
        return Boolean.FALSE;
    L7:
        return (Boolean) tryWithCursor(getDb().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{r5.toString()}), new n());
    }

    private static /* synthetic */ List lambda$loadActiveContexts$10(SQLiteDatabase r2) {
        return (List) tryWithCursor(r2.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new p());
    }

    private static /* synthetic */ List lambda$loadActiveContexts$9(Cursor r3) {
        ArrayList r0 = new ArrayList();
    L4:
        if (r3.moveToNext() == false) goto L6;
        r0.add(TransportContext.builder().setBackendName(r3.getString(1)).setPriority(PriorityMapping.valueOf(r3.getInt(2))).setExtras(maybeBase64Decode(r3.getString(3))).build());
        goto L4
    L6:
        return r0;
    }

    private /* synthetic */ List lambda$loadBatch$8(TransportContext r8, SQLiteDatabase r9) {
        List<PersistedEvent> r0 = loadEvents(r9, r8, this.config.getLoadBatchSize());
        Priority[] r1 = Priority.values();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L13;
        Priority r4 = r1[r3];
        if (r4 == r8.getPriority()) goto L11;
        int r5 = this.config.getLoadBatchSize() - r0.size();
        if (r5 <= 0) goto L13;
        r0.addAll(loadEvents(r9, r8.withPriority(r4), r5));
    L11:
        r3 = r3 + 1;
    L13:
        return join(r0, loadMetadata(r9, r0));
    }

    private /* synthetic */ ClientMetrics lambda$loadClientMetrics$19(Map r6, ClientMetrics.Builder r7, Cursor r8) {
    L3:
        if (r8.moveToNext() == false) goto L8;
        String r0 = r8.getString(0);
        LogEventDropped.Reason r1 = convertToReason(r8.getInt(1));
        long r2 = r8.getLong(2);
        if (r6.containsKey(r0) == true) goto L7;
        r6.put(r0, new ArrayList());
    L7:
        ((List) r6.get(r0)).add(LogEventDropped.newBuilder().setReason(r1).setEventsDroppedCount(r2).build());
        goto L3
    L8:
        populateLogSourcesMetrics(r7, r6);
        r7.setWindow(getTimeWindow());
        r7.setGlobalMetrics(getGlobalMetrics());
        r7.setAppNamespace(this.packageName.get());
        return r7.build();
    }

    private /* synthetic */ ClientMetrics lambda$loadClientMetrics$20(String r2, final Map r3, final ClientMetrics.Builder r4, SQLiteDatabase r5) {
        return (ClientMetrics) tryWithCursor(r5.rawQuery(r2, new String[0]), new x(this, r3, r4));
    }

    private /* synthetic */ Object lambda$loadEvents$14(List r7, TransportContext r8, Cursor r9) {
    L3:
        if (r9.moveToNext() == false) goto L15;
        boolean r0 = false;
        long r1 = r9.getLong(0);
        if (r9.getInt(7) == 0) goto L7;
        r0 = true;
    L7:
        EventInternal.Builder r3 = EventInternal.builder().setTransportName(r9.getString(1)).setEventMillis(r9.getLong(2)).setUptimeMillis(r9.getLong(3));
        if (r0 == false) goto L10;
        EncodedPayload r2 = new EncodedPayload(toEncoding(r9.getString(4)), r9.getBlob(5));
    L11:
        r3.setEncodedPayload(r2);
        if (r9.isNull(6) == true) goto L14;
        r3.setCode(Integer.valueOf(r9.getInt(6)));
    L14:
        r7.add(PersistedEvent.create(r1, r8, r3.build()));
        goto L3
    L10:
        r2 = new EncodedPayload(toEncoding(r9.getString(4)), readPayload(r1));
        goto L11
    L15:
        return null;
    }

    private static /* synthetic */ Object lambda$loadMetadata$16(Map r5, Cursor r6) {
    L2:
        AnonymousClass1 r1 = null;
        if (r6.moveToNext() == false) goto L8;
        long r2 = r6.getLong(0);
        Set r0 = (Set) r5.get(Long.valueOf(r2));
        if (r0 != null) goto L7;
        r0 = new HashSet();
        r5.put(Long.valueOf(r2), r0);
    L7:
        r0.add(new Metadata(r6.getString(1), r6.getString(2), r1));
        goto L2
    L8:
        return null;
    }

    private /* synthetic */ Long lambda$persist$1(EventInternal r12, TransportContext r13, SQLiteDatabase r14) {
        if (isStorageAtLimit() == false) goto L6;
        recordLogEventDropped(1, LogEventDropped.Reason.CACHE_FULL, r12.getTransportName());
        return -1L;
    L6:
        long r0 = ensureTransportContext(r14, r13);
        int r15 = this.config.getMaxBlobByteSizePerRow();
        byte[] r2 = r12.getEncodedPayload().getBytes();
        int r5 = 1;
        if (r2.length > r15) goto L9;
        boolean r3 = true;
    L10:
        ContentValues r6 = new ContentValues();
        r6.put("context_id", Long.valueOf(r0));
        r6.put("transport_name", r12.getTransportName());
        r6.put("timestamp_ms", Long.valueOf(r12.getEventMillis()));
        r6.put("uptime_ms", Long.valueOf(r12.getUptimeMillis()));
        r6.put("payload_encoding", r12.getEncodedPayload().getEncoding().getName());
        r6.put("code", r12.getCode());
        r6.put("num_attempts", 0);
        r6.put("inline", Boolean.valueOf(r3));
        if (r3 == false) goto L13;
        byte[] r1 = r2;
    L14:
        r6.put("payload", r1);
        long r7 = r14.insert("events", null, r6);
        if (r3 == true) goto L19;
        int r4 = (int) Math.ceil(((double) r2.length) / ((double) r15));
    L17:
        if (r5 > r4) goto L19;
        byte[] r8 = Arrays.copyOfRange(r2, (r5 - 1) * r15, Math.min(r5 * r15, r2.length));
        ContentValues r9 = new ContentValues();
        r9.put("event_id", Long.valueOf(r7));
        r9.put("sequence_num", Integer.valueOf(r5));
        r9.put("bytes", r8);
        r14.insert("event_payloads", null, r9);
        r5 = r5 + 1;
    L19:
        Iterator<Map.Entry<String, String>> r16 = r12.getMetadata().entrySet().iterator();
    L21:
        if (r16.hasNext() == false) goto L24;
        Map.Entry<String, String> r17 = r16.next();
        ContentValues r10 = new ContentValues();
        r10.put("event_id", Long.valueOf(r7));
        r10.put("name", r17.getKey());
        r10.put("value", r17.getValue());
        r14.insert("event_metadata", null, r10);
        goto L21
    L24:
        return Long.valueOf(r7);
    L13:
        r1 = new byte[0];
        goto L14
    L9:
        r3 = false;
        goto L10
    }

    private static /* synthetic */ byte[] lambda$readPayload$15(Cursor r6) {
        ArrayList r0 = new ArrayList();
        int r2 = 0;
    L4:
        if (r6.moveToNext() == false) goto L6;
        byte[] r3 = r6.getBlob(0);
        r0.add(r3);
        r2 = r2 + r3.length;
        goto L4
    L6:
        byte[] r7 = new byte[r2];
        int r4 = 0;
        int r5 = 0;
    L8:
        if (r4 >= r0.size()) goto L10;
        byte[] r8 = (byte[]) r0.get(r4);
        System.arraycopy(r8, 0, r7, r5, r8.length);
        r5 = r5 + r8.length;
        r4 = r4 + 1;
        goto L8
    L10:
        return r7;
    }

    private /* synthetic */ Object lambda$recordFailure$3(Cursor r5) {
    L3:
        if (r5.moveToNext() == false) goto L5;
        recordLogEventDropped(r5.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, r5.getString(1));
        goto L3
    L5:
        return null;
    }

    private /* synthetic */ Object lambda$recordFailure$4(String r2, String r3, SQLiteDatabase r4) {
        r4.compileStatement(r2).execute();
        tryWithCursor(r4.rawQuery(r3, null), new f(this));
        r4.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    private static /* synthetic */ Boolean lambda$recordLogEventDropped$17(Cursor r0) {
        if (r0.getCount() <= 0) goto L5;
        boolean r1 = true;
    L7:
        return Boolean.valueOf(r1);
    L5:
        r1 = false;
        goto L7
    }

    private static /* synthetic */ Object lambda$recordLogEventDropped$18(String r6, LogEventDropped.Reason r7, long r8, SQLiteDatabase r10) {
        if (((Boolean) tryWithCursor(r10.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{r6, Integer.toString(r7.getNumber())}), new z())).booleanValue() == true) goto L5;
        ContentValues r0 = new ContentValues();
        r0.put("log_source", r6);
        r0.put("reason", Integer.valueOf(r7.getNumber()));
        r0.put("events_dropped_count", Long.valueOf(r8));
        r10.insert("log_event_dropped", null, r0);
    L6:
        return null;
    L5:
        r10.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + r8 + " WHERE log_source = ? AND reason = ?", new String[]{r6, Integer.toString(r7.getNumber())});
        goto L6
    }

    private static /* synthetic */ Object lambda$recordNextCallTime$7(long r3, TransportContext r5, SQLiteDatabase r6) {
        ContentValues r0 = new ContentValues();
        r0.put("next_request_ms", Long.valueOf(r3));
        if (r6.update("transport_contexts", r0, "backend_name = ? and priority = ?", new String[]{r5.getBackendName(), String.valueOf(PriorityMapping.toInt(r5.getPriority()))}) >= 1) goto L5;
        r0.put("backend_name", r5.getBackendName());
        r0.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(PriorityMapping.toInt(r5.getPriority())));
        r6.insert("transport_contexts", null, r0);
    L5:
        return null;
    }

    private /* synthetic */ Object lambda$resetClientMetrics$23(SQLiteDatabase r4) {
        r4.compileStatement("DELETE FROM log_event_dropped").execute();
        r4.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.wallClock.getTime()).execute();
        return null;
    }

    private List<PersistedEvent> loadEvents(SQLiteDatabase r20, final TransportContext r21, int r22) {
        final ArrayList r0 = new ArrayList();
        Long r1 = getTransportContextId(r20, r21);
        if (r1 != null) goto L5;
        return r0;
    L5:
        tryWithCursor(r20.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{r1.toString()}, null, null, null, String.valueOf(r22)), new i(this, r0, r21));
        return r0;
    }

    private Map<Long, Set<Metadata>> loadMetadata(SQLiteDatabase r13, List<PersistedEvent> r14) {
        final HashMap r0 = new HashMap();
        StringBuilder r1 = new StringBuilder("event_id IN (");
        int r2 = 0;
    L4:
        if (r2 >= r14.size()) goto L9;
        r1.append(r14.get(r2).getId());
        if (r2 >= (r14.size() - 1)) goto L8;
        r1.append(',');
    L8:
        r2 = r2 + 1;
        goto L4
    L9:
        r1.append(')');
        tryWithCursor(r13.query("event_metadata", new String[]{"event_id", "name", "value"}, r1.toString(), null, null, null, null), new l(r0));
        return r0;
    }

    public static /* synthetic */ Object m(SQLiteEventStore r0, Cursor r1) {
        return r0.lambda$cleanUp$11(r1);
    }

    private static byte[] maybeBase64Decode(@Nullable String r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return Base64.decode(r1, 0);
    }

    public static /* synthetic */ Boolean n(SQLiteEventStore r0, TransportContext r1, SQLiteDatabase r2) {
        return r0.lambda$hasPendingEventsFor$6(r1, r2);
    }

    public static /* synthetic */ TimeWindow p(long r0, SQLiteDatabase r2) {
        return lambda$getTimeWindow$22(r0, r2);
    }

    private void populateLogSourcesMetrics(ClientMetrics.Builder r4, Map<String, List<LogEventDropped>> r5) {
        Iterator<Map.Entry<String, List<LogEventDropped>>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Map.Entry<String, List<LogEventDropped>> r0 = r6.next();
        r4.addLogSourceMetrics(LogSourceMetrics.newBuilder().setLogSource(r0.getKey()).setLogEventDroppedList(r0.getValue()).build());
        goto L4
    }

    private byte[] readPayload(long r9) {
        return (byte[]) tryWithCursor(getDb().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(r9)}, null, null, "sequence_num"), new u());
    }

    private <T> T retryIfDbLocked(Producer<T> r9, Function<Throwable, T> r10) {
        long r0 = this.monotonicClock.getTime();
    L11:
        return r9.produce();
    L5:
        e = move-exception;
        if (this.monotonicClock.getTime() >= (((long) this.config.getCriticalSectionEnterTimeoutMs()) + r0)) goto L9;
        SystemClock.sleep(50);
        goto L11
    L9:
        return r10.apply(e);
    }

    public static /* synthetic */ Long s(Cursor r0) {
        return lambda$getNextCallTime$5(r0);
    }

    private static Encoding toEncoding(@Nullable String r0) {
        if (r0 != null) goto L6;
        return PROTOBUF_ENCODING;
    L6:
        return Encoding.of(r0);
    }

    private static String toIdList(Iterable<PersistedEvent> r3) {
        StringBuilder r0 = new StringBuilder("(");
        Iterator<PersistedEvent> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        r0.append(r4.next().getId());
        if (r4.hasNext() == false) goto L4;
        r0.append(',');
        goto L4
    L8:
        r0.append(')');
        return r0.toString();
    }

    @VisibleForTesting
    static <T> T tryWithCursor(Cursor r0, Function<Cursor, T> r1) {
        T r2 = r1.apply(r0);     // Catch: Throwable -> L5
        r0.close();
        return r2;
    L5:
        th = move-exception;
        r0.close();
        throw th;
    }

    public static /* synthetic */ ClientMetrics u(SQLiteEventStore r0, String r1, Map r2, ClientMetrics.Builder r3, SQLiteDatabase r4) {
        return r0.lambda$loadClientMetrics$20(r1, r2, r3, r4);
    }

    public static /* synthetic */ Object v(SQLiteEventStore r0, List r1, TransportContext r2, Cursor r3) {
        return r0.lambda$loadEvents$14(r1, r2, r3);
    }

    public static /* synthetic */ Object w(SQLiteEventStore r0, SQLiteDatabase r1) {
        return r0.lambda$resetClientMetrics$23(r1);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public int cleanUp() {
        final long r0 = this.wallClock.getTime() - this.config.getEventCleanUpAge();
        return ((Integer) inTransaction(new j(this, r0))).intValue();
    }

    @RestrictTo
    public void clearDb() {
        inTransaction(new a());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.schemaManager.close();
    }

    @VisibleForTesting
    long getByteSize() {
        return getPageCount() * getPageSize();
    }

    @VisibleForTesting
    SQLiteDatabase getDb() {
        final SchemaManager r0 = this.schemaManager;
        Objects.requireNonNull(r0);
        return (SQLiteDatabase) retryIfDbLocked(new c(r0), new d());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public long getNextCallTime(TransportContext r5) {
        return ((Long) tryWithCursor(getDb().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{r5.getBackendName(), String.valueOf(PriorityMapping.toInt(r5.getPriority()))}), new e())).longValue();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public boolean hasPendingEventsFor(final TransportContext r2) {
        return ((Boolean) inTransaction(new a0(this, r2))).booleanValue();
    }

    @VisibleForTesting
    <T> T inTransaction(Function<SQLiteDatabase, T> r2) {
        SQLiteDatabase r0 = getDb();
        r0.beginTransaction();
        T r3 = r2.apply(r0);     // Catch: Throwable -> L6
        r0.setTransactionSuccessful();     // Catch: Throwable -> L6
        r0.endTransaction();
        return r3;
    L6:
        th = move-exception;
        r0.endTransaction();
        throw th;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public Iterable<TransportContext> loadActiveContexts() {
        return (Iterable) inTransaction(new y());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public Iterable<PersistedEvent> loadBatch(final TransportContext r2) {
        return (Iterable) inTransaction(new o(this, r2));
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore
    public ClientMetrics loadClientMetrics() {
        final ClientMetrics.Builder r0 = ClientMetrics.newBuilder();
        final HashMap r1 = new HashMap();
        final String r3 = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (ClientMetrics) inTransaction(new v(this, r3, r1, r0));
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    @Nullable
    public PersistedEvent persist(final TransportContext r6, final EventInternal r7) {
        Logging.d("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", new Object[]{r6.getPriority(), r7.getTransportName(), r6.getBackendName()});
        long r0 = ((Long) inTransaction(new b0(this, r7, r6))).longValue();
        if (r0 >= 1) goto L7;
        return null;
    L7:
        return PersistedEvent.create(r0, r6, r7);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public void recordFailure(Iterable<PersistedEvent> r3) {
        if (r3.iterator().hasNext() == true) goto L5;
        return;
    L5:
        final String r4 = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + toIdList(r3);
        final String r1 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
        inTransaction(new q(this, r4, r1));
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore
    public void recordLogEventDropped(final long r2, final LogEventDropped.Reason r4, final String r5) {
        inTransaction(new b(r5, r4, r2));
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public void recordNextCallTime(final TransportContext r2, final long r3) {
        inTransaction(new g(r3, r2));
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStore
    public void recordSuccess(Iterable<PersistedEvent> r3) {
        if (r3.iterator().hasNext() == true) goto L5;
        return;
    L5:
        getDb().compileStatement("DELETE FROM events WHERE _id in " + toIdList(r3)).execute();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore
    public void resetClientMetrics() {
        inTransaction(new h(this));
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard
    public <T> T runCriticalSection(SynchronizationGuard.CriticalSection<T> r2) {
        SQLiteDatabase r0 = getDb();
        ensureBeginTransaction(r0);
        T r3 = r2.execute();     // Catch: Throwable -> L6
        r0.setTransactionSuccessful();     // Catch: Throwable -> L6
        r0.endTransaction();
        return r3;
    L6:
        th = move-exception;
        r0.endTransaction();
        throw th;
    }
}
