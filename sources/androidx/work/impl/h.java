package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class h {

    @NonNull
    public static androidx.room.migration.b a;

    @NonNull
    public static androidx.room.migration.b b;

    @NonNull
    public static androidx.room.migration.b c;

    @NonNull
    public static androidx.room.migration.b d;

    @NonNull
    public static androidx.room.migration.b e;

    @NonNull
    public static androidx.room.migration.b f;

    @NonNull
    public static androidx.room.migration.b g;

    class a extends androidx.room.migration.b {
        a(int r1, int r2) {
            super(r1, r2);
        }

        @Override // androidx.room.migration.b
        public void a(@NonNull androidx.sqlite.db.j r2) {
            r2.J("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            r2.J("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            r2.J("DROP TABLE IF EXISTS alarmInfo");
            r2.J("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    class b extends androidx.room.migration.b {
        b(int r1, int r2) {
            super(r1, r2);
        }

        @Override // androidx.room.migration.b
        public void a(@NonNull androidx.sqlite.db.j r3) {
            if (Build.VERSION.SDK_INT < 23) goto L6;
            r3.J("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
            return;
        }
    }

    class c extends androidx.room.migration.b {
        c(int r1, int r2) {
            super(r1, r2);
        }

        @Override // androidx.room.migration.b
        public void a(@NonNull androidx.sqlite.db.j r2) {
            r2.J("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            r2.J("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    class d extends androidx.room.migration.b {
        d(int r1, int r2) {
            super(r1, r2);
        }

        @Override // androidx.room.migration.b
        public void a(@NonNull androidx.sqlite.db.j r2) {
            r2.J("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    class e extends androidx.room.migration.b {
        e(int r1, int r2) {
            super(r1, r2);
        }

        @Override // androidx.room.migration.b
        public void a(@NonNull androidx.sqlite.db.j r2) {
            r2.J("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    class f extends androidx.room.migration.b {
        f(int r1, int r2) {
            super(r1, r2);
        }

        @Override // androidx.room.migration.b
        public void a(@NonNull androidx.sqlite.db.j r2) {
            r2.J("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    class g extends androidx.room.migration.b {
        g(int r1, int r2) {
            super(r1, r2);
        }

        @Override // androidx.room.migration.b
        public void a(@NonNull androidx.sqlite.db.j r2) {
            r2.J("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.h$h, reason: collision with other inner class name */
    public static class C0100h extends androidx.room.migration.b {
        final Context c;

        public C0100h(@NonNull Context r1, int r2, int r3) {
            super(r2, r3);
            this.c = r1;
        }

        @Override // androidx.room.migration.b
        public void a(@NonNull androidx.sqlite.db.j r6) {
            if (this.b < 10) goto L5;
            r6.M("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            return;
        L5:
            this.c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }

    public static class i extends androidx.room.migration.b {
        final Context c;

        public i(@NonNull Context r3) {
            super(9, 10);
            this.c = r3;
        }

        @Override // androidx.room.migration.b
        public void a(@NonNull androidx.sqlite.db.j r2) {
            r2.J("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            androidx.work.impl.utils.g.b(this.c, r2);
            androidx.work.impl.utils.e.a(this.c, r2);
        }
    }

    static {
        a = new a(1, 2);
        b = new b(3, 4);
        c = new c(4, 5);
        d = new d(6, 7);
        e = new e(7, 8);
        f = new f(8, 9);
        g = new g(11, 12);
    }
}
