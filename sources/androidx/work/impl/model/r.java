package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.s0;
import androidx.room.v0;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r implements q {
    private final RoomDatabase a;
    private final androidx.room.q<p> b;
    private final v0 c;
    private final v0 d;
    private final v0 e;
    private final v0 f;
    private final v0 g;
    private final v0 h;
    private final v0 i;
    private final v0 j;

    class a extends androidx.room.q<p> {
        final /* synthetic */ r d;

        a(r r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.q
        public /* bridge */ /* synthetic */ void g(androidx.sqlite.db.n r1, p r2) {
            i(r1, r2);
        }

        public void i(androidx.sqlite.db.n r11, p r12) {
            String r0 = r12.a;
            if (r0 != null) goto L5;
            r11.t(1);
        L6:
            r11.o(2, v.j(r12.b));
            String r1 = r12.c;
            if (r1 != null) goto L9;
            r11.t(3);
        L10:
            String r2 = r12.d;
            if (r2 != null) goto L13;
            r11.t(4);
        L14:
            byte[] r3 = androidx.work.d.k(r12.e);
            if (r3 != null) goto L17;
            r11.t(5);
        L18:
            byte[] r4 = androidx.work.d.k(r12.f);
            if (r4 != null) goto L21;
            r11.t(6);
        L22:
            r11.o(7, r12.g);
            r11.o(8, r12.h);
            r11.o(9, r12.i);
            r11.o(10, r12.k);
            r11.o(11, v.a(r12.l));
            r11.o(12, r12.m);
            r11.o(13, r12.n);
            r11.o(14, r12.o);
            r11.o(15, r12.p);
            r11.o(16, r12.q ? 1 : 0);
            r11.o(17, v.i(r12.r));
            androidx.work.b r13 = r12.j;
            if (r13 == null) goto L28;
            r11.o(18, v.h(r13.b()));
            r11.o(19, r13.g() ? 1 : 0);
            r11.o(20, r13.h() ? 1 : 0);
            r11.o(21, r13.f() ? 1 : 0);
            r11.o(22, r13.i() ? 1 : 0);
            r11.o(23, r13.c());
            r11.o(24, r13.d());
            byte[] r14 = v.c(r13.a());
            if (r14 == null) goto L29;
            r11.q(25, r14);
            return;
        L29:
            r11.t(25);
            return;
        L28:
            r11.t(18);
            r11.t(19);
            r11.t(20);
            r11.t(21);
            r11.t(22);
            r11.t(23);
            r11.t(24);
            goto L29
        L21:
            r11.q(6, r4);
            goto L22
        L17:
            r11.q(5, r3);
            goto L18
        L13:
            r11.l(4, r2);
            goto L14
        L9:
            r11.l(3, r1);
            goto L10
        L5:
            r11.l(1, r0);
            goto L6
        }
    }

    class b extends v0 {
        final /* synthetic */ r d;

        b(r r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    class c extends v0 {
        final /* synthetic */ r d;

        c(r r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    class d extends v0 {
        final /* synthetic */ r d;

        d(r r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    class e extends v0 {
        final /* synthetic */ r d;

        e(r r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    class f extends v0 {
        final /* synthetic */ r d;

        f(r r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    class g extends v0 {
        final /* synthetic */ r d;

        g(r r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    class h extends v0 {
        final /* synthetic */ r d;

        h(r r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    class i extends v0 {
        final /* synthetic */ r d;

        i(r r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public r(RoomDatabase r2) {
        this.a = r2;
        this.b = new a(this, r2);
        this.c = new b(this, r2);
        this.d = new c(this, r2);
        this.e = new d(this, r2);
        this.f = new e(this, r2);
        this.g = new f(this, r2);
        this.h = new g(this, r2);
        this.i = new h(this, r2);
        this.j = new i(this, r2);
    }

    @Override // androidx.work.impl.model.q
    public int a(WorkInfo.State r5, String... r6) {
        this.a.d();
        StringBuilder r0 = androidx.room.util.f.b();
        r0.append("UPDATE workspec SET state=");
        r0.append("?");
        r0.append(" WHERE id IN (");
        androidx.room.util.f.a(r0, r6.length);
        r0.append(")");
        androidx.sqlite.db.n r1 = this.a.f(r0.toString());
        r1.o(1, v.j(r5));
        int r7 = r6.length;
        int r2 = 2;
        int r3 = 0;
    L3:
        if (r3 >= r7) goto L9;
        String r4 = r6[r3];
        if (r4 != null) goto L7;
        r1.t(r2);
    L8:
        r2 = r2 + 1;
        r3 = r3 + 1;
        goto L3
    L7:
        r1.l(r2, r4);
        goto L8
    L9:
        this.a.e();
        int r8 = r1.y();     // Catch: Throwable -> L13
        this.a.A();     // Catch: Throwable -> L13
        this.a.i();
        return r8;
    L13:
        th = move-exception;
        this.a.i();
        throw th;
    }

    @Override // androidx.work.impl.model.q
    public void b(p r2) {
        this.a.d();
        this.a.e();
        this.b.h(r2);     // Catch: Throwable -> L6
        this.a.A();     // Catch: Throwable -> L6
        this.a.i();
        return;
    L6:
        th = move-exception;
        this.a.i();
        throw th;
    }

    @Override // androidx.work.impl.model.q
    public List<String> c(String r5) {
        s0 r0 = s0.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (r5 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        Cursor r6 = androidx.room.util.c.b(this.a, r0, false, null);
        ArrayList r1 = new ArrayList(r6.getCount());     // Catch: Throwable -> L14
    L9:
        if (r6.moveToNext() == false) goto L12;
        r1.add(r6.getString(0));     // Catch: Throwable -> L14
        goto L9
    L12:
        r6.close();
        r0.release();
        return r1;
    L14:
        th = move-exception;
        r6.close();
        r0.release();
        throw th;
    L5:
        r0.l(1, r5);
        goto L6
    }

    @Override // androidx.work.impl.model.q
    public void d(String r3) {
        this.a.d();
        androidx.sqlite.db.n r0 = this.c.a();
        if (r3 != null) goto L5;
        r0.t(1);
    L6:
        this.a.e();
        r0.y();     // Catch: Throwable -> L10
        this.a.A();     // Catch: Throwable -> L10
        this.a.i();
        this.c.f(r0);
        return;
    L10:
        th = move-exception;
        this.a.i();
        this.c.f(r0);
        throw th;
    L5:
        r0.l(1, r3);
        goto L6
    }

    @Override // androidx.work.impl.model.q
    public WorkInfo.State e(String r5) {
        s0 r0 = s0.c("SELECT state FROM workspec WHERE id=?", 1);
        if (r5 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        WorkInfo.State r2 = null;
        Cursor r6 = androidx.room.util.c.b(this.a, r0, false, null);
    L12:
        th = move-exception;
        r6.close();
        r0.release();
        throw th;
    L8:
        if (r6.moveToFirst() == false) goto L10;
        r2 = v.g(r6.getInt(0));     // Catch: Throwable -> L12
    L10:
        r6.close();
        r0.release();
        return r2;
    L5:
        r0.l(1, r5);
        goto L6
    }

    @Override // androidx.work.impl.model.q
    public List<String> f(String r5) {
        s0 r0 = s0.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (r5 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        Cursor r6 = androidx.room.util.c.b(this.a, r0, false, null);
        ArrayList r1 = new ArrayList(r6.getCount());     // Catch: Throwable -> L14
    L9:
        if (r6.moveToNext() == false) goto L12;
        r1.add(r6.getString(0));     // Catch: Throwable -> L14
        goto L9
    L12:
        r6.close();
        r0.release();
        return r1;
    L14:
        th = move-exception;
        r6.close();
        r0.release();
        throw th;
    L5:
        r0.l(1, r5);
        goto L6
    }

    @Override // androidx.work.impl.model.q
    public List<androidx.work.d> g(String r5) {
        s0 r0 = s0.c("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (r5 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        Cursor r6 = androidx.room.util.c.b(this.a, r0, false, null);
        ArrayList r1 = new ArrayList(r6.getCount());     // Catch: Throwable -> L14
    L9:
        if (r6.moveToNext() == false) goto L12;
        r1.add(androidx.work.d.g(r6.getBlob(0)));     // Catch: Throwable -> L14
        goto L9
    L12:
        r6.close();
        r0.release();
        return r1;
    L14:
        th = move-exception;
        r6.close();
        r0.release();
        throw th;
    L5:
        r0.l(1, r5);
        goto L6
    }

    @Override // androidx.work.impl.model.q
    public List<p> h(int r35) {
        s0 r3 = s0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        r3.o(1, r35);
        this.a.d();
        Cursor r5 = androidx.room.util.c.b(this.a, r3, false, null);
        int r0 = androidx.room.util.b.e(r5, "required_network_type");     // Catch: Throwable -> L34
        int r6 = androidx.room.util.b.e(r5, "requires_charging");     // Catch: Throwable -> L34
        int r7 = androidx.room.util.b.e(r5, "requires_device_idle");     // Catch: Throwable -> L34
        int r8 = androidx.room.util.b.e(r5, "requires_battery_not_low");     // Catch: Throwable -> L34
        int r9 = androidx.room.util.b.e(r5, "requires_storage_not_low");     // Catch: Throwable -> L34
        int r10 = androidx.room.util.b.e(r5, "trigger_content_update_delay");     // Catch: Throwable -> L34
        int r11 = androidx.room.util.b.e(r5, "trigger_max_content_delay");     // Catch: Throwable -> L34
        int r12 = androidx.room.util.b.e(r5, "content_uri_triggers");     // Catch: Throwable -> L34
        int r13 = androidx.room.util.b.e(r5, "id");     // Catch: Throwable -> L34
        int r14 = androidx.room.util.b.e(r5, "state");     // Catch: Throwable -> L34
        int r15 = androidx.room.util.b.e(r5, "worker_class_name");     // Catch: Throwable -> L34
        int r2 = androidx.room.util.b.e(r5, "input_merger_class_name");     // Catch: Throwable -> L34
        int r4 = androidx.room.util.b.e(r5, "input");     // Catch: Throwable -> L34
        int r1 = androidx.room.util.b.e(r5, "output");     // Catch: Throwable -> L34
        s0 r16 = r3;
        int r17 = androidx.room.util.b.e(r5, "initial_delay");     // Catch: Throwable -> L32
        int r18 = androidx.room.util.b.e(r5, "interval_duration");     // Catch: Throwable -> L32
        int r19 = androidx.room.util.b.e(r5, "flex_duration");     // Catch: Throwable -> L32
        int r20 = androidx.room.util.b.e(r5, "run_attempt_count");     // Catch: Throwable -> L32
        int r21 = androidx.room.util.b.e(r5, "backoff_policy");     // Catch: Throwable -> L32
        int r22 = androidx.room.util.b.e(r5, "backoff_delay_duration");     // Catch: Throwable -> L32
        int r23 = androidx.room.util.b.e(r5, "period_start_time");     // Catch: Throwable -> L32
        int r24 = androidx.room.util.b.e(r5, "minimum_retention_duration");     // Catch: Throwable -> L32
        int r25 = androidx.room.util.b.e(r5, "schedule_requested_at");     // Catch: Throwable -> L32
        int r26 = androidx.room.util.b.e(r5, "run_in_foreground");     // Catch: Throwable -> L32
        int r27 = androidx.room.util.b.e(r5, "out_of_quota_policy");     // Catch: Throwable -> L32
        int r28 = r1;
        ArrayList r29 = new ArrayList(r5.getCount());     // Catch: Throwable -> L32
    L7:
        if (r5.moveToNext() == false) goto L30;
        String r30 = r5.getString(r13);     // Catch: Throwable -> L32
        int r210 = r13;
        String r110 = r5.getString(r15);     // Catch: Throwable -> L32
        int r31 = r15;
        androidx.work.b r111 = new androidx.work.b();     // Catch: Throwable -> L32
        int r32 = r0;
        r111.k(v.e(r5.getInt(r0)));     // Catch: Throwable -> L32
        if (r5.getInt(r6) == 0) goto L11;
        boolean r33 = true;
    L12:
        r111.m(r33);     // Catch: Throwable -> L32
        if (r5.getInt(r7) == 0) goto L15;
        boolean r34 = true;
    L16:
        r111.n(r34);     // Catch: Throwable -> L32
        if (r5.getInt(r8) == 0) goto L19;
        boolean r36 = true;
    L20:
        r111.l(r36);     // Catch: Throwable -> L32
        if (r5.getInt(r9) == 0) goto L23;
        boolean r37 = true;
    L24:
        r111.o(r37);     // Catch: Throwable -> L32
        int r38 = r6;
        int r39 = r7;
        r111.p(r5.getLong(r10));     // Catch: Throwable -> L32
        r111.q(r5.getLong(r11));     // Catch: Throwable -> L32
        r111.j(v.b(r5.getBlob(r12)));     // Catch: Throwable -> L32
        p r40 = new p(r30, r110);     // Catch: Throwable -> L32
        r40.b = v.g(r5.getInt(r14));     // Catch: Throwable -> L32
        r40.d = r5.getString(r2);     // Catch: Throwable -> L32
        r40.e = androidx.work.d.g(r5.getBlob(r4));     // Catch: Throwable -> L32
        int r41 = r28;
        r40.f = androidx.work.d.g(r5.getBlob(r41));     // Catch: Throwable -> L32
        r28 = r41;
        int r42 = r17;
        r40.g = r5.getLong(r42);     // Catch: Throwable -> L32
        int r112 = r2;
        int r43 = r18;
        r40.h = r5.getLong(r43);     // Catch: Throwable -> L32
        int r44 = r8;
        int r45 = r19;
        r40.i = r5.getLong(r45);     // Catch: Throwable -> L32
        int r46 = r20;
        r40.k = r5.getInt(r46);     // Catch: Throwable -> L32
        int r47 = r21;
        r40.l = v.d(r5.getInt(r47));     // Catch: Throwable -> L32
        r19 = r45;
        int r48 = r22;
        r40.m = r5.getLong(r48);     // Catch: Throwable -> L32
        int r49 = r23;
        r40.n = r5.getLong(r49);     // Catch: Throwable -> L32
        r23 = r49;
        int r50 = r24;
        r40.o = r5.getLong(r50);     // Catch: Throwable -> L32
        int r51 = r25;
        r40.p = r5.getLong(r51);     // Catch: Throwable -> L32
        int r52 = r26;
        if (r5.getInt(r52) == 0) goto L27;
        boolean r53 = true;
    L28:
        r40.q = r53;     // Catch: Throwable -> L32
        int r54 = r27;
        r40.r = v.f(r5.getInt(r54));     // Catch: Throwable -> L32
        r40.j = r111;     // Catch: Throwable -> L32
        r29.add(r40);     // Catch: Throwable -> L32
        r27 = r54;
        r6 = r38;
        r2 = r112;
        r17 = r42;
        r18 = r43;
        r20 = r46;
        r25 = r51;
        r13 = r210;
        r15 = r31;
        r0 = r32;
        r26 = r52;
        r24 = r50;
        r7 = r39;
        r22 = r48;
        r8 = r44;
        r21 = r47;
        goto L7
    L27:
        r53 = false;
        goto L28
    L23:
        r37 = false;
        goto L24
    L19:
        r36 = false;
        goto L20
    L15:
        r34 = false;
        goto L16
    L11:
        r33 = false;
        goto L12
    L30:
        r5.close();
        r16.release();
        return r29;
    L32:
        th = th;
    L36:
        r5.close();
        r16.release();
        throw th;
    L34:
        th = th;
        r16 = r3;
        goto L36
    }

    @Override // androidx.work.impl.model.q
    public boolean i() {
        boolean r1 = false;
        s0 r0 = s0.c("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.a.d();
        Cursor r2 = androidx.room.util.c.b(this.a, r0, false, null);
    L10:
        th = move-exception;
        r2.close();
        r0.release();
        throw th;
    L4:
        if (r2.moveToFirst() == false) goto L8;
        if (r2.getInt(0) == 0) goto L8;
        r1 = true;
    L8:
        r2.close();
        r0.release();
        return r1;
    }

    @Override // androidx.work.impl.model.q
    public int j(String r3) {
        this.a.d();
        androidx.sqlite.db.n r0 = this.g.a();
        if (r3 != null) goto L5;
        r0.t(1);
    L6:
        this.a.e();
        int r4 = r0.y();     // Catch: Throwable -> L10
        this.a.A();     // Catch: Throwable -> L10
        this.a.i();
        this.g.f(r0);
        return r4;
    L10:
        th = move-exception;
        this.a.i();
        this.g.f(r0);
        throw th;
    L5:
        r0.l(1, r3);
        goto L6
    }

    @Override // androidx.work.impl.model.q
    public void k(String r3, long r4) {
        this.a.d();
        androidx.sqlite.db.n r0 = this.e.a();
        r0.o(1, r4);
        if (r3 != null) goto L5;
        r0.t(2);
    L6:
        this.a.e();
        r0.y();     // Catch: Throwable -> L10
        this.a.A();     // Catch: Throwable -> L10
        this.a.i();
        this.e.f(r0);
        return;
    L10:
        th = move-exception;
        this.a.i();
        this.e.f(r0);
        throw th;
    L5:
        r0.l(2, r3);
        goto L6
    }

    @Override // androidx.work.impl.model.q
    public List<p> l(long r34) {
        s0 r3 = s0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        r3.o(1, r34);
        this.a.d();
        Cursor r5 = androidx.room.util.c.b(this.a, r3, false, null);
        int r0 = androidx.room.util.b.e(r5, "required_network_type");     // Catch: Throwable -> L34
        int r6 = androidx.room.util.b.e(r5, "requires_charging");     // Catch: Throwable -> L34
        int r7 = androidx.room.util.b.e(r5, "requires_device_idle");     // Catch: Throwable -> L34
        int r8 = androidx.room.util.b.e(r5, "requires_battery_not_low");     // Catch: Throwable -> L34
        int r9 = androidx.room.util.b.e(r5, "requires_storage_not_low");     // Catch: Throwable -> L34
        int r10 = androidx.room.util.b.e(r5, "trigger_content_update_delay");     // Catch: Throwable -> L34
        int r11 = androidx.room.util.b.e(r5, "trigger_max_content_delay");     // Catch: Throwable -> L34
        int r12 = androidx.room.util.b.e(r5, "content_uri_triggers");     // Catch: Throwable -> L34
        int r13 = androidx.room.util.b.e(r5, "id");     // Catch: Throwable -> L34
        int r14 = androidx.room.util.b.e(r5, "state");     // Catch: Throwable -> L34
        int r15 = androidx.room.util.b.e(r5, "worker_class_name");     // Catch: Throwable -> L34
        int r2 = androidx.room.util.b.e(r5, "input_merger_class_name");     // Catch: Throwable -> L34
        int r4 = androidx.room.util.b.e(r5, "input");     // Catch: Throwable -> L34
        int r1 = androidx.room.util.b.e(r5, "output");     // Catch: Throwable -> L34
        s0 r16 = r3;
        int r35 = androidx.room.util.b.e(r5, "initial_delay");     // Catch: Throwable -> L32
        int r17 = androidx.room.util.b.e(r5, "interval_duration");     // Catch: Throwable -> L32
        int r18 = androidx.room.util.b.e(r5, "flex_duration");     // Catch: Throwable -> L32
        int r19 = androidx.room.util.b.e(r5, "run_attempt_count");     // Catch: Throwable -> L32
        int r20 = androidx.room.util.b.e(r5, "backoff_policy");     // Catch: Throwable -> L32
        int r21 = androidx.room.util.b.e(r5, "backoff_delay_duration");     // Catch: Throwable -> L32
        int r22 = androidx.room.util.b.e(r5, "period_start_time");     // Catch: Throwable -> L32
        int r23 = androidx.room.util.b.e(r5, "minimum_retention_duration");     // Catch: Throwable -> L32
        int r24 = androidx.room.util.b.e(r5, "schedule_requested_at");     // Catch: Throwable -> L32
        int r25 = androidx.room.util.b.e(r5, "run_in_foreground");     // Catch: Throwable -> L32
        int r26 = androidx.room.util.b.e(r5, "out_of_quota_policy");     // Catch: Throwable -> L32
        int r27 = r1;
        ArrayList r28 = new ArrayList(r5.getCount());     // Catch: Throwable -> L32
    L7:
        if (r5.moveToNext() == false) goto L30;
        String r29 = r5.getString(r13);     // Catch: Throwable -> L32
        int r210 = r13;
        String r110 = r5.getString(r15);     // Catch: Throwable -> L32
        int r211 = r15;
        androidx.work.b r111 = new androidx.work.b();     // Catch: Throwable -> L32
        int r31 = r0;
        r111.k(v.e(r5.getInt(r0)));     // Catch: Throwable -> L32
        if (r5.getInt(r6) == 0) goto L11;
        boolean r30 = true;
    L12:
        r111.m(r30);     // Catch: Throwable -> L32
        if (r5.getInt(r7) == 0) goto L15;
        boolean r32 = true;
    L16:
        r111.n(r32);     // Catch: Throwable -> L32
        if (r5.getInt(r8) == 0) goto L19;
        boolean r33 = true;
    L20:
        r111.l(r33);     // Catch: Throwable -> L32
        if (r5.getInt(r9) == 0) goto L23;
        boolean r36 = true;
    L24:
        r111.o(r36);     // Catch: Throwable -> L32
        int r37 = r6;
        int r38 = r7;
        r111.p(r5.getLong(r10));     // Catch: Throwable -> L32
        r111.q(r5.getLong(r11));     // Catch: Throwable -> L32
        r111.j(v.b(r5.getBlob(r12)));     // Catch: Throwable -> L32
        p r39 = new p(r29, r110);     // Catch: Throwable -> L32
        r39.b = v.g(r5.getInt(r14));     // Catch: Throwable -> L32
        r39.d = r5.getString(r2);     // Catch: Throwable -> L32
        r39.e = androidx.work.d.g(r5.getBlob(r4));     // Catch: Throwable -> L32
        int r40 = r27;
        r39.f = androidx.work.d.g(r5.getBlob(r40));     // Catch: Throwable -> L32
        int r41 = r35;
        r27 = r40;
        r39.g = r5.getLong(r41);     // Catch: Throwable -> L32
        int r112 = r2;
        int r42 = r17;
        r39.h = r5.getLong(r42);     // Catch: Throwable -> L32
        int r43 = r8;
        int r44 = r18;
        r39.i = r5.getLong(r44);     // Catch: Throwable -> L32
        int r45 = r19;
        r39.k = r5.getInt(r45);     // Catch: Throwable -> L32
        int r46 = r20;
        r39.l = v.d(r5.getInt(r46));     // Catch: Throwable -> L32
        r18 = r44;
        int r47 = r21;
        r39.m = r5.getLong(r47);     // Catch: Throwable -> L32
        int r48 = r22;
        r39.n = r5.getLong(r48);     // Catch: Throwable -> L32
        r22 = r48;
        int r49 = r23;
        r39.o = r5.getLong(r49);     // Catch: Throwable -> L32
        int r50 = r24;
        r39.p = r5.getLong(r50);     // Catch: Throwable -> L32
        int r51 = r25;
        if (r5.getInt(r51) == 0) goto L27;
        boolean r52 = true;
    L28:
        r39.q = r52;     // Catch: Throwable -> L32
        int r53 = r26;
        r39.r = v.f(r5.getInt(r53));     // Catch: Throwable -> L32
        r39.j = r111;     // Catch: Throwable -> L32
        r28.add(r39);     // Catch: Throwable -> L32
        r6 = r37;
        r26 = r53;
        r2 = r112;
        r35 = r41;
        r17 = r42;
        r19 = r45;
        r24 = r50;
        r13 = r210;
        r15 = r211;
        r0 = r31;
        r25 = r51;
        r23 = r49;
        r7 = r38;
        r21 = r47;
        r8 = r43;
        r20 = r46;
        goto L7
    L27:
        r52 = false;
        goto L28
    L23:
        r36 = false;
        goto L24
    L19:
        r33 = false;
        goto L20
    L15:
        r32 = false;
        goto L16
    L11:
        r30 = false;
        goto L12
    L30:
        r5.close();
        r16.release();
        return r28;
    L32:
        th = th;
    L36:
        r5.close();
        r16.release();
        throw th;
    L34:
        th = th;
        r16 = r3;
        goto L36
    }

    @Override // androidx.work.impl.model.q
    public List<p> m() {
        s0 r3 = s0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.a.d();
        Cursor r4 = androidx.room.util.c.b(this.a, r3, false, null);
        int r0 = androidx.room.util.b.e(r4, "required_network_type");     // Catch: Throwable -> L34
        int r5 = androidx.room.util.b.e(r4, "requires_charging");     // Catch: Throwable -> L34
        int r6 = androidx.room.util.b.e(r4, "requires_device_idle");     // Catch: Throwable -> L34
        int r7 = androidx.room.util.b.e(r4, "requires_battery_not_low");     // Catch: Throwable -> L34
        int r8 = androidx.room.util.b.e(r4, "requires_storage_not_low");     // Catch: Throwable -> L34
        int r9 = androidx.room.util.b.e(r4, "trigger_content_update_delay");     // Catch: Throwable -> L34
        int r10 = androidx.room.util.b.e(r4, "trigger_max_content_delay");     // Catch: Throwable -> L34
        int r11 = androidx.room.util.b.e(r4, "content_uri_triggers");     // Catch: Throwable -> L34
        int r12 = androidx.room.util.b.e(r4, "id");     // Catch: Throwable -> L34
        int r13 = androidx.room.util.b.e(r4, "state");     // Catch: Throwable -> L34
        int r14 = androidx.room.util.b.e(r4, "worker_class_name");     // Catch: Throwable -> L34
        int r15 = androidx.room.util.b.e(r4, "input_merger_class_name");     // Catch: Throwable -> L34
        int r2 = androidx.room.util.b.e(r4, "input");     // Catch: Throwable -> L34
        int r1 = androidx.room.util.b.e(r4, "output");     // Catch: Throwable -> L34
        s0 r16 = r3;
        int r17 = androidx.room.util.b.e(r4, "initial_delay");     // Catch: Throwable -> L32
        int r18 = androidx.room.util.b.e(r4, "interval_duration");     // Catch: Throwable -> L32
        int r19 = androidx.room.util.b.e(r4, "flex_duration");     // Catch: Throwable -> L32
        int r20 = androidx.room.util.b.e(r4, "run_attempt_count");     // Catch: Throwable -> L32
        int r21 = androidx.room.util.b.e(r4, "backoff_policy");     // Catch: Throwable -> L32
        int r22 = androidx.room.util.b.e(r4, "backoff_delay_duration");     // Catch: Throwable -> L32
        int r23 = androidx.room.util.b.e(r4, "period_start_time");     // Catch: Throwable -> L32
        int r24 = androidx.room.util.b.e(r4, "minimum_retention_duration");     // Catch: Throwable -> L32
        int r25 = androidx.room.util.b.e(r4, "schedule_requested_at");     // Catch: Throwable -> L32
        int r26 = androidx.room.util.b.e(r4, "run_in_foreground");     // Catch: Throwable -> L32
        int r27 = androidx.room.util.b.e(r4, "out_of_quota_policy");     // Catch: Throwable -> L32
        int r28 = r1;
        ArrayList r29 = new ArrayList(r4.getCount());     // Catch: Throwable -> L32
    L7:
        if (r4.moveToNext() == false) goto L30;
        String r30 = r4.getString(r12);     // Catch: Throwable -> L32
        int r210 = r12;
        String r110 = r4.getString(r14);     // Catch: Throwable -> L32
        int r31 = r14;
        androidx.work.b r111 = new androidx.work.b();     // Catch: Throwable -> L32
        int r32 = r0;
        r111.k(v.e(r4.getInt(r0)));     // Catch: Throwable -> L32
        if (r4.getInt(r5) == 0) goto L11;
        boolean r33 = true;
    L12:
        r111.m(r33);     // Catch: Throwable -> L32
        if (r4.getInt(r6) == 0) goto L15;
        boolean r34 = true;
    L16:
        r111.n(r34);     // Catch: Throwable -> L32
        if (r4.getInt(r7) == 0) goto L19;
        boolean r35 = true;
    L20:
        r111.l(r35);     // Catch: Throwable -> L32
        if (r4.getInt(r8) == 0) goto L23;
        boolean r36 = true;
    L24:
        r111.o(r36);     // Catch: Throwable -> L32
        int r37 = r5;
        int r38 = r6;
        r111.p(r4.getLong(r9));     // Catch: Throwable -> L32
        r111.q(r4.getLong(r10));     // Catch: Throwable -> L32
        r111.j(v.b(r4.getBlob(r11)));     // Catch: Throwable -> L32
        p r39 = new p(r30, r110);     // Catch: Throwable -> L32
        r39.b = v.g(r4.getInt(r13));     // Catch: Throwable -> L32
        r39.d = r4.getString(r15);     // Catch: Throwable -> L32
        r39.e = androidx.work.d.g(r4.getBlob(r2));     // Catch: Throwable -> L32
        int r40 = r28;
        r39.f = androidx.work.d.g(r4.getBlob(r40));     // Catch: Throwable -> L32
        r28 = r40;
        int r41 = r17;
        r39.g = r4.getLong(r41);     // Catch: Throwable -> L32
        int r112 = r2;
        int r42 = r18;
        r39.h = r4.getLong(r42);     // Catch: Throwable -> L32
        int r43 = r7;
        int r44 = r19;
        r39.i = r4.getLong(r44);     // Catch: Throwable -> L32
        int r45 = r20;
        r39.k = r4.getInt(r45);     // Catch: Throwable -> L32
        int r46 = r21;
        r39.l = v.d(r4.getInt(r46));     // Catch: Throwable -> L32
        r19 = r44;
        int r47 = r22;
        r39.m = r4.getLong(r47);     // Catch: Throwable -> L32
        int r48 = r23;
        r39.n = r4.getLong(r48);     // Catch: Throwable -> L32
        r23 = r48;
        int r49 = r24;
        r39.o = r4.getLong(r49);     // Catch: Throwable -> L32
        int r50 = r25;
        r39.p = r4.getLong(r50);     // Catch: Throwable -> L32
        int r51 = r26;
        if (r4.getInt(r51) == 0) goto L27;
        boolean r52 = true;
    L28:
        r39.q = r52;     // Catch: Throwable -> L32
        int r53 = r27;
        r39.r = v.f(r4.getInt(r53));     // Catch: Throwable -> L32
        r39.j = r111;     // Catch: Throwable -> L32
        r29.add(r39);     // Catch: Throwable -> L32
        r27 = r53;
        r5 = r37;
        r2 = r112;
        r17 = r41;
        r18 = r42;
        r20 = r45;
        r25 = r50;
        r12 = r210;
        r14 = r31;
        r0 = r32;
        r26 = r51;
        r24 = r49;
        r6 = r38;
        r22 = r47;
        r7 = r43;
        r21 = r46;
        goto L7
    L27:
        r52 = false;
        goto L28
    L23:
        r36 = false;
        goto L24
    L19:
        r35 = false;
        goto L20
    L15:
        r34 = false;
        goto L16
    L11:
        r33 = false;
        goto L12
    L30:
        r4.close();
        r16.release();
        return r29;
    L32:
        th = th;
    L36:
        r4.close();
        r16.release();
        throw th;
    L34:
        th = th;
        r16 = r3;
        goto L36
    }

    @Override // androidx.work.impl.model.q
    public p n(String r29) {
        s0 r2 = s0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (r29 != null) goto L5;
        r2.t(1);
    L6:
        this.a.d();
        Cursor r6 = androidx.room.util.c.b(this.a, r2, false, null);
        int r0 = androidx.room.util.b.e(r6, "required_network_type");     // Catch: Throwable -> L38
        int r7 = androidx.room.util.b.e(r6, "requires_charging");     // Catch: Throwable -> L38
        int r8 = androidx.room.util.b.e(r6, "requires_device_idle");     // Catch: Throwable -> L38
        int r9 = androidx.room.util.b.e(r6, "requires_battery_not_low");     // Catch: Throwable -> L38
        int r10 = androidx.room.util.b.e(r6, "requires_storage_not_low");     // Catch: Throwable -> L38
        int r11 = androidx.room.util.b.e(r6, "trigger_content_update_delay");     // Catch: Throwable -> L38
        int r12 = androidx.room.util.b.e(r6, "trigger_max_content_delay");     // Catch: Throwable -> L38
        int r13 = androidx.room.util.b.e(r6, "content_uri_triggers");     // Catch: Throwable -> L38
        int r14 = androidx.room.util.b.e(r6, "id");     // Catch: Throwable -> L38
        int r15 = androidx.room.util.b.e(r6, "state");     // Catch: Throwable -> L38
        int r3 = androidx.room.util.b.e(r6, "worker_class_name");     // Catch: Throwable -> L38
        int r4 = androidx.room.util.b.e(r6, "input_merger_class_name");     // Catch: Throwable -> L38
        int r5 = androidx.room.util.b.e(r6, "input");     // Catch: Throwable -> L38
        int r1 = androidx.room.util.b.e(r6, "output");     // Catch: Throwable -> L38
        s0 r16 = r2;
        int r17 = androidx.room.util.b.e(r6, "initial_delay");     // Catch: Throwable -> L36
        int r18 = androidx.room.util.b.e(r6, "interval_duration");     // Catch: Throwable -> L36
        int r19 = androidx.room.util.b.e(r6, "flex_duration");     // Catch: Throwable -> L36
        int r20 = androidx.room.util.b.e(r6, "run_attempt_count");     // Catch: Throwable -> L36
        int r21 = androidx.room.util.b.e(r6, "backoff_policy");     // Catch: Throwable -> L36
        int r22 = androidx.room.util.b.e(r6, "backoff_delay_duration");     // Catch: Throwable -> L36
        int r23 = androidx.room.util.b.e(r6, "period_start_time");     // Catch: Throwable -> L36
        int r24 = androidx.room.util.b.e(r6, "minimum_retention_duration");     // Catch: Throwable -> L36
        int r25 = androidx.room.util.b.e(r6, "schedule_requested_at");     // Catch: Throwable -> L36
        int r26 = androidx.room.util.b.e(r6, "run_in_foreground");     // Catch: Throwable -> L36
        int r27 = androidx.room.util.b.e(r6, "out_of_quota_policy");     // Catch: Throwable -> L36
        if (r6.moveToFirst() == false) goto L33;
        String r110 = r6.getString(r14);     // Catch: Throwable -> L36
        String r28 = r6.getString(r3);     // Catch: Throwable -> L36
        androidx.work.b r30 = new androidx.work.b();     // Catch: Throwable -> L36
        r30.k(v.e(r6.getInt(r0)));     // Catch: Throwable -> L36
        if (r6.getInt(r7) == 0) goto L14;
        boolean r31 = true;
    L15:
        r30.m(r31);     // Catch: Throwable -> L36
        if (r6.getInt(r8) == 0) goto L18;
        boolean r32 = true;
    L19:
        r30.n(r32);     // Catch: Throwable -> L36
        if (r6.getInt(r9) == 0) goto L22;
        boolean r33 = true;
    L23:
        r30.l(r33);     // Catch: Throwable -> L36
        if (r6.getInt(r10) == 0) goto L26;
        boolean r34 = true;
    L27:
        r30.o(r34);     // Catch: Throwable -> L36
        r30.p(r6.getLong(r11));     // Catch: Throwable -> L36
        r30.q(r6.getLong(r12));     // Catch: Throwable -> L36
        r30.j(v.b(r6.getBlob(r13)));     // Catch: Throwable -> L36
        p r35 = new p(r110, r28);     // Catch: Throwable -> L36
        r35.b = v.g(r6.getInt(r15));     // Catch: Throwable -> L36
        r35.d = r6.getString(r4);     // Catch: Throwable -> L36
        r35.e = androidx.work.d.g(r6.getBlob(r5));     // Catch: Throwable -> L36
        r35.f = androidx.work.d.g(r6.getBlob(r1));     // Catch: Throwable -> L36
        r35.g = r6.getLong(r17);     // Catch: Throwable -> L36
        r35.h = r6.getLong(r18);     // Catch: Throwable -> L36
        r35.i = r6.getLong(r19);     // Catch: Throwable -> L36
        r35.k = r6.getInt(r20);     // Catch: Throwable -> L36
        r35.l = v.d(r6.getInt(r21));     // Catch: Throwable -> L36
        r35.m = r6.getLong(r22);     // Catch: Throwable -> L36
        r35.n = r6.getLong(r23);     // Catch: Throwable -> L36
        r35.o = r6.getLong(r24);     // Catch: Throwable -> L36
        r35.p = r6.getLong(r25);     // Catch: Throwable -> L36
        if (r6.getInt(r26) == 0) goto L30;
        boolean r36 = true;
    L31:
        r35.q = r36;     // Catch: Throwable -> L36
        r35.r = v.f(r6.getInt(r27));     // Catch: Throwable -> L36
        r35.j = r30;     // Catch: Throwable -> L36
        p r37 = r35;
    L34:
        r6.close();
        r16.release();
        return r37;
    L30:
        r36 = false;
        goto L31
    L26:
        r34 = false;
        goto L27
    L22:
        r33 = false;
        goto L23
    L18:
        r32 = false;
        goto L19
    L14:
        r31 = false;
        goto L15
    L33:
        r37 = null;
    L36:
        th = th;
    L40:
        r6.close();
        r16.release();
        throw th;
    L38:
        th = th;
        r16 = r2;
        goto L40
    L5:
        r2.l(1, r29);
        goto L6
    }

    @Override // androidx.work.impl.model.q
    public int o() {
        this.a.d();
        androidx.sqlite.db.n r0 = this.i.a();
        this.a.e();
        int r1 = r0.y();     // Catch: Throwable -> L6
        this.a.A();     // Catch: Throwable -> L6
        this.a.i();
        this.i.f(r0);
        return r1;
    L6:
        th = move-exception;
        this.a.i();
        this.i.f(r0);
        throw th;
    }

    @Override // androidx.work.impl.model.q
    public int p(String r3, long r4) {
        this.a.d();
        androidx.sqlite.db.n r0 = this.h.a();
        r0.o(1, r4);
        if (r3 != null) goto L5;
        r0.t(2);
    L6:
        this.a.e();
        int r5 = r0.y();     // Catch: Throwable -> L10
        this.a.A();     // Catch: Throwable -> L10
        this.a.i();
        this.h.f(r0);
        return r5;
    L10:
        th = move-exception;
        this.a.i();
        this.h.f(r0);
        throw th;
    L5:
        r0.l(2, r3);
        goto L6
    }

    @Override // androidx.work.impl.model.q
    public List<p.b> q(String r7) {
        s0 r0 = s0.c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (r7 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        Cursor r8 = androidx.room.util.c.b(this.a, r0, false, null);
        int r1 = androidx.room.util.b.e(r8, "id");     // Catch: Throwable -> L14
        int r2 = androidx.room.util.b.e(r8, "state");     // Catch: Throwable -> L14
        ArrayList r3 = new ArrayList(r8.getCount());     // Catch: Throwable -> L14
    L9:
        if (r8.moveToNext() == false) goto L12;
        p.b r4 = new p.b();     // Catch: Throwable -> L14
        r4.a = r8.getString(r1);     // Catch: Throwable -> L14
        r4.b = v.g(r8.getInt(r2));     // Catch: Throwable -> L14
        r3.add(r4);     // Catch: Throwable -> L14
        goto L9
    L12:
        r8.close();
        r0.release();
        return r3;
    L14:
        th = move-exception;
        r8.close();
        r0.release();
        throw th;
    L5:
        r0.l(1, r7);
        goto L6
    }

    @Override // androidx.work.impl.model.q
    public List<p> r(int r35) {
        s0 r3 = s0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        r3.o(1, r35);
        this.a.d();
        Cursor r5 = androidx.room.util.c.b(this.a, r3, false, null);
        int r0 = androidx.room.util.b.e(r5, "required_network_type");     // Catch: Throwable -> L34
        int r6 = androidx.room.util.b.e(r5, "requires_charging");     // Catch: Throwable -> L34
        int r7 = androidx.room.util.b.e(r5, "requires_device_idle");     // Catch: Throwable -> L34
        int r8 = androidx.room.util.b.e(r5, "requires_battery_not_low");     // Catch: Throwable -> L34
        int r9 = androidx.room.util.b.e(r5, "requires_storage_not_low");     // Catch: Throwable -> L34
        int r10 = androidx.room.util.b.e(r5, "trigger_content_update_delay");     // Catch: Throwable -> L34
        int r11 = androidx.room.util.b.e(r5, "trigger_max_content_delay");     // Catch: Throwable -> L34
        int r12 = androidx.room.util.b.e(r5, "content_uri_triggers");     // Catch: Throwable -> L34
        int r13 = androidx.room.util.b.e(r5, "id");     // Catch: Throwable -> L34
        int r14 = androidx.room.util.b.e(r5, "state");     // Catch: Throwable -> L34
        int r15 = androidx.room.util.b.e(r5, "worker_class_name");     // Catch: Throwable -> L34
        int r2 = androidx.room.util.b.e(r5, "input_merger_class_name");     // Catch: Throwable -> L34
        int r4 = androidx.room.util.b.e(r5, "input");     // Catch: Throwable -> L34
        int r1 = androidx.room.util.b.e(r5, "output");     // Catch: Throwable -> L34
        s0 r16 = r3;
        int r17 = androidx.room.util.b.e(r5, "initial_delay");     // Catch: Throwable -> L32
        int r18 = androidx.room.util.b.e(r5, "interval_duration");     // Catch: Throwable -> L32
        int r19 = androidx.room.util.b.e(r5, "flex_duration");     // Catch: Throwable -> L32
        int r20 = androidx.room.util.b.e(r5, "run_attempt_count");     // Catch: Throwable -> L32
        int r21 = androidx.room.util.b.e(r5, "backoff_policy");     // Catch: Throwable -> L32
        int r22 = androidx.room.util.b.e(r5, "backoff_delay_duration");     // Catch: Throwable -> L32
        int r23 = androidx.room.util.b.e(r5, "period_start_time");     // Catch: Throwable -> L32
        int r24 = androidx.room.util.b.e(r5, "minimum_retention_duration");     // Catch: Throwable -> L32
        int r25 = androidx.room.util.b.e(r5, "schedule_requested_at");     // Catch: Throwable -> L32
        int r26 = androidx.room.util.b.e(r5, "run_in_foreground");     // Catch: Throwable -> L32
        int r27 = androidx.room.util.b.e(r5, "out_of_quota_policy");     // Catch: Throwable -> L32
        int r28 = r1;
        ArrayList r29 = new ArrayList(r5.getCount());     // Catch: Throwable -> L32
    L7:
        if (r5.moveToNext() == false) goto L30;
        String r30 = r5.getString(r13);     // Catch: Throwable -> L32
        int r210 = r13;
        String r110 = r5.getString(r15);     // Catch: Throwable -> L32
        int r31 = r15;
        androidx.work.b r111 = new androidx.work.b();     // Catch: Throwable -> L32
        int r32 = r0;
        r111.k(v.e(r5.getInt(r0)));     // Catch: Throwable -> L32
        if (r5.getInt(r6) == 0) goto L11;
        boolean r33 = true;
    L12:
        r111.m(r33);     // Catch: Throwable -> L32
        if (r5.getInt(r7) == 0) goto L15;
        boolean r34 = true;
    L16:
        r111.n(r34);     // Catch: Throwable -> L32
        if (r5.getInt(r8) == 0) goto L19;
        boolean r36 = true;
    L20:
        r111.l(r36);     // Catch: Throwable -> L32
        if (r5.getInt(r9) == 0) goto L23;
        boolean r37 = true;
    L24:
        r111.o(r37);     // Catch: Throwable -> L32
        int r38 = r6;
        int r39 = r7;
        r111.p(r5.getLong(r10));     // Catch: Throwable -> L32
        r111.q(r5.getLong(r11));     // Catch: Throwable -> L32
        r111.j(v.b(r5.getBlob(r12)));     // Catch: Throwable -> L32
        p r40 = new p(r30, r110);     // Catch: Throwable -> L32
        r40.b = v.g(r5.getInt(r14));     // Catch: Throwable -> L32
        r40.d = r5.getString(r2);     // Catch: Throwable -> L32
        r40.e = androidx.work.d.g(r5.getBlob(r4));     // Catch: Throwable -> L32
        int r41 = r28;
        r40.f = androidx.work.d.g(r5.getBlob(r41));     // Catch: Throwable -> L32
        r28 = r41;
        int r42 = r17;
        r40.g = r5.getLong(r42);     // Catch: Throwable -> L32
        int r112 = r2;
        int r43 = r18;
        r40.h = r5.getLong(r43);     // Catch: Throwable -> L32
        int r44 = r8;
        int r45 = r19;
        r40.i = r5.getLong(r45);     // Catch: Throwable -> L32
        int r46 = r20;
        r40.k = r5.getInt(r46);     // Catch: Throwable -> L32
        int r47 = r21;
        r40.l = v.d(r5.getInt(r47));     // Catch: Throwable -> L32
        r19 = r45;
        int r48 = r22;
        r40.m = r5.getLong(r48);     // Catch: Throwable -> L32
        int r49 = r23;
        r40.n = r5.getLong(r49);     // Catch: Throwable -> L32
        r23 = r49;
        int r50 = r24;
        r40.o = r5.getLong(r50);     // Catch: Throwable -> L32
        int r51 = r25;
        r40.p = r5.getLong(r51);     // Catch: Throwable -> L32
        int r52 = r26;
        if (r5.getInt(r52) == 0) goto L27;
        boolean r53 = true;
    L28:
        r40.q = r53;     // Catch: Throwable -> L32
        int r54 = r27;
        r40.r = v.f(r5.getInt(r54));     // Catch: Throwable -> L32
        r40.j = r111;     // Catch: Throwable -> L32
        r29.add(r40);     // Catch: Throwable -> L32
        r27 = r54;
        r6 = r38;
        r2 = r112;
        r17 = r42;
        r18 = r43;
        r20 = r46;
        r25 = r51;
        r13 = r210;
        r15 = r31;
        r0 = r32;
        r26 = r52;
        r24 = r50;
        r7 = r39;
        r22 = r48;
        r8 = r44;
        r21 = r47;
        goto L7
    L27:
        r53 = false;
        goto L28
    L23:
        r37 = false;
        goto L24
    L19:
        r36 = false;
        goto L20
    L15:
        r34 = false;
        goto L16
    L11:
        r33 = false;
        goto L12
    L30:
        r5.close();
        r16.release();
        return r29;
    L32:
        th = th;
    L36:
        r5.close();
        r16.release();
        throw th;
    L34:
        th = th;
        r16 = r3;
        goto L36
    }

    @Override // androidx.work.impl.model.q
    public void s(String r3, androidx.work.d r4) {
        this.a.d();
        androidx.sqlite.db.n r0 = this.d.a();
        byte[] r5 = androidx.work.d.k(r4);
        if (r5 != null) goto L5;
        r0.t(1);
    L7:
        if (r3 != null) goto L9;
        r0.t(2);
    L10:
        this.a.e();
        r0.y();     // Catch: Throwable -> L14
        this.a.A();     // Catch: Throwable -> L14
        this.a.i();
        this.d.f(r0);
        return;
    L14:
        th = move-exception;
        this.a.i();
        this.d.f(r0);
        throw th;
    L9:
        r0.l(2, r3);
        goto L10
    L5:
        r0.q(1, r5);
        goto L7
    }

    @Override // androidx.work.impl.model.q
    public List<p> t() {
        s0 r3 = s0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.a.d();
        Cursor r4 = androidx.room.util.c.b(this.a, r3, false, null);
        int r0 = androidx.room.util.b.e(r4, "required_network_type");     // Catch: Throwable -> L34
        int r5 = androidx.room.util.b.e(r4, "requires_charging");     // Catch: Throwable -> L34
        int r6 = androidx.room.util.b.e(r4, "requires_device_idle");     // Catch: Throwable -> L34
        int r7 = androidx.room.util.b.e(r4, "requires_battery_not_low");     // Catch: Throwable -> L34
        int r8 = androidx.room.util.b.e(r4, "requires_storage_not_low");     // Catch: Throwable -> L34
        int r9 = androidx.room.util.b.e(r4, "trigger_content_update_delay");     // Catch: Throwable -> L34
        int r10 = androidx.room.util.b.e(r4, "trigger_max_content_delay");     // Catch: Throwable -> L34
        int r11 = androidx.room.util.b.e(r4, "content_uri_triggers");     // Catch: Throwable -> L34
        int r12 = androidx.room.util.b.e(r4, "id");     // Catch: Throwable -> L34
        int r13 = androidx.room.util.b.e(r4, "state");     // Catch: Throwable -> L34
        int r14 = androidx.room.util.b.e(r4, "worker_class_name");     // Catch: Throwable -> L34
        int r15 = androidx.room.util.b.e(r4, "input_merger_class_name");     // Catch: Throwable -> L34
        int r2 = androidx.room.util.b.e(r4, "input");     // Catch: Throwable -> L34
        int r1 = androidx.room.util.b.e(r4, "output");     // Catch: Throwable -> L34
        s0 r16 = r3;
        int r17 = androidx.room.util.b.e(r4, "initial_delay");     // Catch: Throwable -> L32
        int r18 = androidx.room.util.b.e(r4, "interval_duration");     // Catch: Throwable -> L32
        int r19 = androidx.room.util.b.e(r4, "flex_duration");     // Catch: Throwable -> L32
        int r20 = androidx.room.util.b.e(r4, "run_attempt_count");     // Catch: Throwable -> L32
        int r21 = androidx.room.util.b.e(r4, "backoff_policy");     // Catch: Throwable -> L32
        int r22 = androidx.room.util.b.e(r4, "backoff_delay_duration");     // Catch: Throwable -> L32
        int r23 = androidx.room.util.b.e(r4, "period_start_time");     // Catch: Throwable -> L32
        int r24 = androidx.room.util.b.e(r4, "minimum_retention_duration");     // Catch: Throwable -> L32
        int r25 = androidx.room.util.b.e(r4, "schedule_requested_at");     // Catch: Throwable -> L32
        int r26 = androidx.room.util.b.e(r4, "run_in_foreground");     // Catch: Throwable -> L32
        int r27 = androidx.room.util.b.e(r4, "out_of_quota_policy");     // Catch: Throwable -> L32
        int r28 = r1;
        ArrayList r29 = new ArrayList(r4.getCount());     // Catch: Throwable -> L32
    L7:
        if (r4.moveToNext() == false) goto L30;
        String r30 = r4.getString(r12);     // Catch: Throwable -> L32
        int r210 = r12;
        String r110 = r4.getString(r14);     // Catch: Throwable -> L32
        int r31 = r14;
        androidx.work.b r111 = new androidx.work.b();     // Catch: Throwable -> L32
        int r32 = r0;
        r111.k(v.e(r4.getInt(r0)));     // Catch: Throwable -> L32
        if (r4.getInt(r5) == 0) goto L11;
        boolean r33 = true;
    L12:
        r111.m(r33);     // Catch: Throwable -> L32
        if (r4.getInt(r6) == 0) goto L15;
        boolean r34 = true;
    L16:
        r111.n(r34);     // Catch: Throwable -> L32
        if (r4.getInt(r7) == 0) goto L19;
        boolean r35 = true;
    L20:
        r111.l(r35);     // Catch: Throwable -> L32
        if (r4.getInt(r8) == 0) goto L23;
        boolean r36 = true;
    L24:
        r111.o(r36);     // Catch: Throwable -> L32
        int r37 = r5;
        int r38 = r6;
        r111.p(r4.getLong(r9));     // Catch: Throwable -> L32
        r111.q(r4.getLong(r10));     // Catch: Throwable -> L32
        r111.j(v.b(r4.getBlob(r11)));     // Catch: Throwable -> L32
        p r39 = new p(r30, r110);     // Catch: Throwable -> L32
        r39.b = v.g(r4.getInt(r13));     // Catch: Throwable -> L32
        r39.d = r4.getString(r15);     // Catch: Throwable -> L32
        r39.e = androidx.work.d.g(r4.getBlob(r2));     // Catch: Throwable -> L32
        int r40 = r28;
        r39.f = androidx.work.d.g(r4.getBlob(r40));     // Catch: Throwable -> L32
        r28 = r40;
        int r41 = r17;
        r39.g = r4.getLong(r41);     // Catch: Throwable -> L32
        int r112 = r2;
        int r42 = r18;
        r39.h = r4.getLong(r42);     // Catch: Throwable -> L32
        int r43 = r7;
        int r44 = r19;
        r39.i = r4.getLong(r44);     // Catch: Throwable -> L32
        int r45 = r20;
        r39.k = r4.getInt(r45);     // Catch: Throwable -> L32
        int r46 = r21;
        r39.l = v.d(r4.getInt(r46));     // Catch: Throwable -> L32
        r19 = r44;
        int r47 = r22;
        r39.m = r4.getLong(r47);     // Catch: Throwable -> L32
        int r48 = r23;
        r39.n = r4.getLong(r48);     // Catch: Throwable -> L32
        r23 = r48;
        int r49 = r24;
        r39.o = r4.getLong(r49);     // Catch: Throwable -> L32
        int r50 = r25;
        r39.p = r4.getLong(r50);     // Catch: Throwable -> L32
        int r51 = r26;
        if (r4.getInt(r51) == 0) goto L27;
        boolean r52 = true;
    L28:
        r39.q = r52;     // Catch: Throwable -> L32
        int r53 = r27;
        r39.r = v.f(r4.getInt(r53));     // Catch: Throwable -> L32
        r39.j = r111;     // Catch: Throwable -> L32
        r29.add(r39);     // Catch: Throwable -> L32
        r27 = r53;
        r5 = r37;
        r2 = r112;
        r17 = r41;
        r18 = r42;
        r20 = r45;
        r25 = r50;
        r12 = r210;
        r14 = r31;
        r0 = r32;
        r26 = r51;
        r24 = r49;
        r6 = r38;
        r22 = r47;
        r7 = r43;
        r21 = r46;
        goto L7
    L27:
        r52 = false;
        goto L28
    L23:
        r36 = false;
        goto L24
    L19:
        r35 = false;
        goto L20
    L15:
        r34 = false;
        goto L16
    L11:
        r33 = false;
        goto L12
    L30:
        r4.close();
        r16.release();
        return r29;
    L32:
        th = th;
    L36:
        r4.close();
        r16.release();
        throw th;
    L34:
        th = th;
        r16 = r3;
        goto L36
    }

    @Override // androidx.work.impl.model.q
    public int u(String r3) {
        this.a.d();
        androidx.sqlite.db.n r0 = this.f.a();
        if (r3 != null) goto L5;
        r0.t(1);
    L6:
        this.a.e();
        int r4 = r0.y();     // Catch: Throwable -> L10
        this.a.A();     // Catch: Throwable -> L10
        this.a.i();
        this.f.f(r0);
        return r4;
    L10:
        th = move-exception;
        this.a.i();
        this.f.f(r0);
        throw th;
    L5:
        r0.l(1, r3);
        goto L6
    }
}
