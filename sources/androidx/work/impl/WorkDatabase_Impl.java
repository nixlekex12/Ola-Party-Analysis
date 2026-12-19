package androidx.work.impl;

import androidx.room.RoomDatabase;
import androidx.room.r0;
import androidx.room.v;
import androidx.work.impl.model.l;
import androidx.work.impl.model.n;
import androidx.work.impl.model.o;
import androidx.work.impl.model.q;
import androidx.work.impl.model.r;
import androidx.work.impl.model.t;
import androidx.work.impl.model.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile q p;
    private volatile androidx.work.impl.model.b q;
    private volatile t r;
    private volatile androidx.work.impl.model.h s;
    private volatile androidx.work.impl.model.k t;
    private volatile n u;
    private volatile androidx.work.impl.model.e v;

    class a extends r0.a {
        final /* synthetic */ WorkDatabase_Impl b;

        a(WorkDatabase_Impl r1, int r2) {
            this.b = r1;
            super(r2);
        }

        @Override // androidx.room.r0.a
        public void a(androidx.sqlite.db.j r2) {
            r2.J("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            r2.J("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            r2.J("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            r2.J("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            r2.J("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            r2.J("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            r2.J("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            r2.J("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            r2.J("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            r2.J("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            r2.J("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            r2.J("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            r2.J("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            r2.J("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            r2.J("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
        }

        @Override // androidx.room.r0.a
        public void b(androidx.sqlite.db.j r4) {
            r4.J("DROP TABLE IF EXISTS `Dependency`");
            r4.J("DROP TABLE IF EXISTS `WorkSpec`");
            r4.J("DROP TABLE IF EXISTS `WorkTag`");
            r4.J("DROP TABLE IF EXISTS `SystemIdInfo`");
            r4.J("DROP TABLE IF EXISTS `WorkName`");
            r4.J("DROP TABLE IF EXISTS `WorkProgress`");
            r4.J("DROP TABLE IF EXISTS `Preference`");
            if (WorkDatabase_Impl.N(this.b) == null) goto L7;
            int r0 = 0;
            int r1 = WorkDatabase_Impl.O(this.b).size();
        L5:
            if (r0 >= r1) goto L9;
            ((RoomDatabase.b) WorkDatabase_Impl.Q(this.b).get(r0)).b(r4);
            r0 = r0 + 1;
            goto L5
        L9:
            return;
        }

        @Override // androidx.room.r0.a
        protected void c(androidx.sqlite.db.j r4) {
            if (WorkDatabase_Impl.R(this.b) == null) goto L7;
            int r0 = 0;
            int r1 = WorkDatabase_Impl.S(this.b).size();
        L5:
            if (r0 >= r1) goto L9;
            ((RoomDatabase.b) WorkDatabase_Impl.T(this.b).get(r0)).a(r4);
            r0 = r0 + 1;
            goto L5
        L9:
            return;
        }

        @Override // androidx.room.r0.a
        public void d(androidx.sqlite.db.j r4) {
            WorkDatabase_Impl.U(this.b, r4);
            r4.J("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.V(this.b, r4);
            if (WorkDatabase_Impl.W(this.b) == null) goto L7;
            int r0 = 0;
            int r1 = WorkDatabase_Impl.X(this.b).size();
        L5:
            if (r0 >= r1) goto L9;
            ((RoomDatabase.b) WorkDatabase_Impl.P(this.b).get(r0)).c(r4);
            r0 = r0 + 1;
            goto L5
        L9:
            return;
        }

        @Override // androidx.room.r0.a
        public void e(androidx.sqlite.db.j r1) {
        }

        @Override // androidx.room.r0.a
        public void f(androidx.sqlite.db.j r1) {
            androidx.room.util.c.a(r1);
        }

        @Override // androidx.room.r0.a
        protected r0.b g(androidx.sqlite.db.j r29) {
            HashMap r1 = new HashMap(2);
            r1.put("work_spec_id", new androidx.room.util.g.a("work_spec_id", "TEXT", true, 1, null, 1));
            r1.put("prerequisite_id", new androidx.room.util.g.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet r4 = new HashSet(2);
            r4.add(new androidx.room.util.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
            r4.add(new androidx.room.util.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"prerequisite_id"}), Arrays.asList(new String[]{"id"})));
            HashSet r6 = new HashSet(2);
            r6.add(new androidx.room.util.g.d("index_Dependency_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"})));
            r6.add(new androidx.room.util.g.d("index_Dependency_prerequisite_id", false, Arrays.asList(new String[]{"prerequisite_id"})));
            androidx.room.util.g r5 = new androidx.room.util.g("Dependency", r1, r4, r6);
            androidx.room.util.g r2 = androidx.room.util.g.a(r29, "Dependency");
            if (r5.equals(r2) == false) goto L5;
            HashMap r3 = new HashMap(25);
            r3.put("id", new androidx.room.util.g.a("id", "TEXT", true, 1, null, 1));
            r3.put("state", new androidx.room.util.g.a("state", "INTEGER", true, 0, null, 1));
            r3.put("worker_class_name", new androidx.room.util.g.a("worker_class_name", "TEXT", true, 0, null, 1));
            r3.put("input_merger_class_name", new androidx.room.util.g.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            r3.put("input", new androidx.room.util.g.a("input", "BLOB", true, 0, null, 1));
            r3.put("output", new androidx.room.util.g.a("output", "BLOB", true, 0, null, 1));
            r3.put("initial_delay", new androidx.room.util.g.a("initial_delay", "INTEGER", true, 0, null, 1));
            r3.put("interval_duration", new androidx.room.util.g.a("interval_duration", "INTEGER", true, 0, null, 1));
            r3.put("flex_duration", new androidx.room.util.g.a("flex_duration", "INTEGER", true, 0, null, 1));
            r3.put("run_attempt_count", new androidx.room.util.g.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            r3.put("backoff_policy", new androidx.room.util.g.a("backoff_policy", "INTEGER", true, 0, null, 1));
            r3.put("backoff_delay_duration", new androidx.room.util.g.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            r3.put("period_start_time", new androidx.room.util.g.a("period_start_time", "INTEGER", true, 0, null, 1));
            r3.put("minimum_retention_duration", new androidx.room.util.g.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            r3.put("schedule_requested_at", new androidx.room.util.g.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            r3.put("run_in_foreground", new androidx.room.util.g.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            r3.put("out_of_quota_policy", new androidx.room.util.g.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            r3.put("required_network_type", new androidx.room.util.g.a("required_network_type", "INTEGER", false, 0, null, 1));
            r3.put("requires_charging", new androidx.room.util.g.a("requires_charging", "INTEGER", true, 0, null, 1));
            r3.put("requires_device_idle", new androidx.room.util.g.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            r3.put("requires_battery_not_low", new androidx.room.util.g.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            r3.put("requires_storage_not_low", new androidx.room.util.g.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            r3.put("trigger_content_update_delay", new androidx.room.util.g.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            r3.put("trigger_max_content_delay", new androidx.room.util.g.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            r3.put("content_uri_triggers", new androidx.room.util.g.a("content_uri_triggers", "BLOB", false, 0, null, 1));
            HashSet r7 = new HashSet(0);
            HashSet r8 = new HashSet(2);
            r8.add(new androidx.room.util.g.d("index_WorkSpec_schedule_requested_at", false, Arrays.asList(new String[]{"schedule_requested_at"})));
            r8.add(new androidx.room.util.g.d("index_WorkSpec_period_start_time", false, Arrays.asList(new String[]{"period_start_time"})));
            androidx.room.util.g r9 = new androidx.room.util.g("WorkSpec", r3, r7, r8);
            androidx.room.util.g r10 = androidx.room.util.g.a(r29, "WorkSpec");
            if (r9.equals(r10) == false) goto L9;
            HashMap r11 = new HashMap(2);
            r11.put(RemoteMessageConst.Notification.TAG, new androidx.room.util.g.a(RemoteMessageConst.Notification.TAG, "TEXT", true, 1, null, 1));
            r11.put("work_spec_id", new androidx.room.util.g.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet r12 = new HashSet(1);
            r12.add(new androidx.room.util.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
            HashSet r13 = new HashSet(1);
            r13.add(new androidx.room.util.g.d("index_WorkTag_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"})));
            androidx.room.util.g r14 = new androidx.room.util.g("WorkTag", r11, r12, r13);
            androidx.room.util.g r15 = androidx.room.util.g.a(r29, "WorkTag");
            if (r14.equals(r15) == false) goto L13;
            HashMap r16 = new HashMap(2);
            r16.put("work_spec_id", new androidx.room.util.g.a("work_spec_id", "TEXT", true, 1, null, 1));
            r16.put("system_id", new androidx.room.util.g.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet r17 = new HashSet(1);
            r17.add(new androidx.room.util.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
            androidx.room.util.g r18 = new androidx.room.util.g("SystemIdInfo", r16, r17, new HashSet(0));
            androidx.room.util.g r19 = androidx.room.util.g.a(r29, "SystemIdInfo");
            if (r18.equals(r19) == false) goto L17;
            HashMap r20 = new HashMap(2);
            r20.put("name", new androidx.room.util.g.a("name", "TEXT", true, 1, null, 1));
            r20.put("work_spec_id", new androidx.room.util.g.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet r21 = new HashSet(1);
            r21.add(new androidx.room.util.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
            HashSet r22 = new HashSet(1);
            r22.add(new androidx.room.util.g.d("index_WorkName_work_spec_id", false, Arrays.asList(new String[]{"work_spec_id"})));
            androidx.room.util.g r23 = new androidx.room.util.g("WorkName", r20, r21, r22);
            androidx.room.util.g r24 = androidx.room.util.g.a(r29, "WorkName");
            if (r23.equals(r24) == false) goto L21;
            HashMap r25 = new HashMap(2);
            r25.put("work_spec_id", new androidx.room.util.g.a("work_spec_id", "TEXT", true, 1, null, 1));
            r25.put("progress", new androidx.room.util.g.a("progress", "BLOB", true, 0, null, 1));
            HashSet r26 = new HashSet(1);
            r26.add(new androidx.room.util.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
            androidx.room.util.g r27 = new androidx.room.util.g("WorkProgress", r25, r26, new HashSet(0));
            androidx.room.util.g r28 = androidx.room.util.g.a(r29, "WorkProgress");
            if (r27.equals(r28) == false) goto L25;
            HashMap r30 = new HashMap(2);
            r30.put("key", new androidx.room.util.g.a("key", "TEXT", true, 1, null, 1));
            r30.put("long_value", new androidx.room.util.g.a("long_value", "INTEGER", false, 0, null, 1));
            androidx.room.util.g r31 = new androidx.room.util.g("Preference", r30, new HashSet(0), new HashSet(0));
            androidx.room.util.g r0 = androidx.room.util.g.a(r29, "Preference");
            if (r31.equals(r0) == true) goto L31;
            return new r0.b(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + r31 + "\n Found:\n" + r0);
        L31:
            return new r0.b(true, null);
        L25:
            return new r0.b(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + r27 + "\n Found:\n" + r28);
        L21:
            return new r0.b(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + r23 + "\n Found:\n" + r24);
        L17:
            return new r0.b(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + r18 + "\n Found:\n" + r19);
        L13:
            return new r0.b(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + r14 + "\n Found:\n" + r15);
        L9:
            return new r0.b(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + r9 + "\n Found:\n" + r10);
        L5:
            return new r0.b(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + r5 + "\n Found:\n" + r2);
        }
    }

    public WorkDatabase_Impl() {
    }

    static /* synthetic */ List N(WorkDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List O(WorkDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List P(WorkDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List Q(WorkDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List R(WorkDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List S(WorkDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List T(WorkDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ androidx.sqlite.db.j U(WorkDatabase_Impl r0, androidx.sqlite.db.j r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ void V(WorkDatabase_Impl r0, androidx.sqlite.db.j r1) {
        r0.t(r1);
    }

    static /* synthetic */ List W(WorkDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List X(WorkDatabase_Impl r0) {
        return r0.h;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.b D() {
        if (this.q != null) goto L5;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (this.q != null) goto L10;
        this.q = new androidx.work.impl.model.c(this);     // Catch: Throwable -> L13
    L10:
        androidx.work.impl.model.b r0 = this.q;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L5:
        return this.q;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.e H() {
        if (this.v != null) goto L5;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (this.v != null) goto L10;
        this.v = new androidx.work.impl.model.f(this);     // Catch: Throwable -> L13
    L10:
        androidx.work.impl.model.e r0 = this.v;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L5:
        return this.v;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.h I() {
        if (this.s != null) goto L5;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (this.s != null) goto L10;
        this.s = new androidx.work.impl.model.i(this);     // Catch: Throwable -> L13
    L10:
        androidx.work.impl.model.h r0 = this.s;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L5:
        return this.s;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.model.k J() {
        if (this.t != null) goto L5;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (this.t != null) goto L10;
        this.t = new l(this);     // Catch: Throwable -> L13
    L10:
        androidx.work.impl.model.k r0 = this.t;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L5:
        return this.t;
    }

    @Override // androidx.work.impl.WorkDatabase
    public n K() {
        if (this.u != null) goto L5;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (this.u != null) goto L10;
        this.u = new o(this);     // Catch: Throwable -> L13
    L10:
        n r0 = this.u;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L5:
        return this.u;
    }

    @Override // androidx.work.impl.WorkDatabase
    public q L() {
        if (this.p != null) goto L5;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (this.p != null) goto L10;
        this.p = new r(this);     // Catch: Throwable -> L13
    L10:
        q r0 = this.p;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L5:
        return this.p;
    }

    @Override // androidx.work.impl.WorkDatabase
    public t M() {
        if (this.r != null) goto L5;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (this.r != null) goto L10;
        this.r = new u(this);     // Catch: Throwable -> L13
    L10:
        t r0 = this.r;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L5:
        return this.r;
    }

    @Override // androidx.room.RoomDatabase
    protected v g() {
        return new v(this, new HashMap(0), new HashMap(0), new String[]{"Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference"});
    }

    @Override // androidx.room.RoomDatabase
    protected androidx.sqlite.db.k h(androidx.room.n r5) {
        r0 r0 = new r0(r5, new a(this, 12), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6");
        androidx.sqlite.db.k.b r1 = androidx.sqlite.db.k.b.a(r5.b).c(r5.c).b(r0).a();
        return r5.a.a(r1);
    }
}
