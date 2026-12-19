package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes2.dex */
final class SchemaManager extends SQLiteOpenHelper {
    private static final String CREATE_INITIAL_GLOBAL_LOG_EVENT_STATE_VALUE_SQL = null;
    private static final List<Migration> INCREMENTAL_MIGRATIONS = null;
    private static final Migration MIGRATE_TO_V1 = null;
    private static final Migration MIGRATE_TO_V2 = null;
    private static final Migration MIGRATE_TO_V3 = null;
    private static final Migration MIGRATE_TO_V4 = null;
    private static final Migration MIGRATION_TO_V5 = null;
    static int SCHEMA_VERSION;
    private boolean configured;
    private final int schemaVersion;

    public interface Migration {
        void upgrade(SQLiteDatabase r1);
    }

    static {
        CREATE_INITIAL_GLOBAL_LOG_EVENT_STATE_VALUE_SQL = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";
        SCHEMA_VERSION = 5;
        Migration r1 = new c0();
        MIGRATE_TO_V1 = r1;
        Migration r2 = new d0();
        MIGRATE_TO_V2 = r2;
        Migration r3 = new e0();
        MIGRATE_TO_V3 = r3;
        Migration r4 = new f0();
        MIGRATE_TO_V4 = r4;
        Migration r5 = new g0();
        MIGRATION_TO_V5 = r5;
        INCREMENTAL_MIGRATIONS = Arrays.asList(new Migration[]{r1, r2, r3, r4, r5});
    }

    @Inject
    SchemaManager(Context r2, @Named String r3, @Named int r4) {
        super(r2, r3, null, r4);
        this.schemaVersion = r4;
    }

    public static /* synthetic */ void a(SQLiteDatabase r0) {
        lambda$static$1(r0);
    }

    public static /* synthetic */ void b(SQLiteDatabase r0) {
        lambda$static$2(r0);
    }

    public static /* synthetic */ void c(SQLiteDatabase r0) {
        lambda$static$3(r0);
    }

    public static /* synthetic */ void d(SQLiteDatabase r0) {
        lambda$static$0(r0);
    }

    public static /* synthetic */ void e(SQLiteDatabase r0) {
        lambda$static$4(r0);
    }

    private void ensureConfigured(SQLiteDatabase r2) {
        if (this.configured == true) goto L6;
        onConfigure(r2);
        return;
    }

    private static /* synthetic */ void lambda$static$0(SQLiteDatabase r1) {
        r1.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        r1.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        r1.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        r1.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        r1.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    private static /* synthetic */ void lambda$static$1(SQLiteDatabase r1) {
        r1.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        r1.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        r1.execSQL("DROP INDEX contexts_backend_priority");
    }

    private static /* synthetic */ void lambda$static$2(SQLiteDatabase r1) {
        r1.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
    }

    private static /* synthetic */ void lambda$static$3(SQLiteDatabase r1) {
        r1.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        r1.execSQL("DROP TABLE IF EXISTS event_payloads");
        r1.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    private static /* synthetic */ void lambda$static$4(SQLiteDatabase r1) {
        r1.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        r1.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        r1.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        r1.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        r1.execSQL(CREATE_INITIAL_GLOBAL_LOG_EVENT_STATE_VALUE_SQL);
    }

    private void onCreate(SQLiteDatabase r2, int r3) {
        ensureConfigured(r2);
        upgrade(r2, 0, r3);
    }

    private void upgrade(SQLiteDatabase r4, int r5, int r6) {
        List<Migration> r0 = INCREMENTAL_MIGRATIONS;
        if (r6 > r0.size()) goto L8;
    L4:
        if (r5 >= r6) goto L6;
        INCREMENTAL_MIGRATIONS.get(r5).upgrade(r4);
        r5 = r5 + 1;
        goto L4
    L6:
        return;
    L8:
        throw new IllegalArgumentException("Migration from " + r5 + " to " + r6 + " was requested, but cannot be performed. Only " + r0.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase r4) {
        this.configured = true;
        r4.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        r4.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r2) {
        onCreate(r2, this.schemaVersion);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase r1, int r2, int r3) {
        r1.execSQL("DROP TABLE events");
        r1.execSQL("DROP TABLE event_metadata");
        r1.execSQL("DROP TABLE transport_contexts");
        r1.execSQL("DROP TABLE IF EXISTS event_payloads");
        r1.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        r1.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        onCreate(r1, r3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase r1) {
        ensureConfigured(r1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
        ensureConfigured(r1);
        upgrade(r1, r2, r3);
    }
}
