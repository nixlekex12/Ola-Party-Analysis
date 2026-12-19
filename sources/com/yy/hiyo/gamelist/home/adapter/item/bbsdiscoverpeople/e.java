package com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople;

import com.yy.hiyo.gamelist.home.data.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    public final boolean a() {
        s r0 = s.b;
        if (r0.getInt("discover_people_module_show_num", 0) < 3) goto L10;
        long r6 = r0.getLong("discover_people_module_frozen_time", 0);
        if ((System.currentTimeMillis() - r6) >= 172800000) goto L7;
        return false;
    L7:
        r0.putInt("discover_people_module_show_num", 0);
        r0.putLong("discover_people_module_frozen_time", 0);
        return true;
    L10:
        return true;
    }

    public final void b(int r5) {
        int r0 = 0;
        if (r5 == 0) goto L7;
        r0 = s.b.getInt("discover_people_module_show_num", 0) + 1;
    L7:
        if (r0 < 3) goto L9;
        long r2 = System.currentTimeMillis();
    L10:
        s r6 = s.b;
        r6.putInt("discover_people_module_show_num", r0);
        r6.putLong("discover_people_module_frozen_time", r2);
        return;
    L9:
        r2 = 0;
        goto L10
    }
}
