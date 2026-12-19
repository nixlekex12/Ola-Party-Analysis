package com.yy.hiyo.bbs;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d1 {

    @NotNull
    public static final d1 a = null;

    static {
        a = new d1();
    }

    private d1() {
    }

    public final boolean a() {
        c1 r0 = c1.b;
        if (r0.getInt("follow_tab_discover_people_module_show_num", 0) < 3) goto L10;
        long r6 = r0.getLong("follow_tab_discover_people_module_frozen_time", 0);
        if ((System.currentTimeMillis() - r6) >= 172800000) goto L7;
        return false;
    L7:
        r0.putInt("follow_tab_discover_people_module_show_num", 0);
        r0.putLong("follow_tab_discover_people_module_frozen_time", 0);
        return true;
    L10:
        return true;
    }

    public final void b(int r5) {
        int r0 = 0;
        if (r5 == 0) goto L7;
        r0 = c1.b.getInt("follow_tab_discover_people_module_show_num", 0) + 1;
    L7:
        if (r0 < 3) goto L9;
        long r2 = System.currentTimeMillis();
    L10:
        c1 r6 = c1.b;
        r6.putInt("follow_tab_discover_people_module_show_num", r0);
        r6.putLong("follow_tab_discover_people_module_frozen_time", r2);
        return;
    L9:
        r2 = 0;
        goto L10
    }
}
