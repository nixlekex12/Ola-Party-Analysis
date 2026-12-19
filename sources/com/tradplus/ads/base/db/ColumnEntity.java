package com.tradplus.ads.base.db;

import android.text.TextUtils;
import com.tradplus.ads.base.db.annotation.Column;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public final class ColumnEntity {
    private final boolean isAutoId;
    private final boolean isId;
    private final String name;
    private final String sql;

    ColumnEntity(Field r5, Column r6) {
        boolean r0 = false;
        if (r6 != null) goto L6;
        this.name = r5.getName();
        this.isId = false;
        this.isAutoId = false;
        String r1 = null;
    L15:
        StringBuilder r2 = new StringBuilder();
        r2.append("\"");
        r2.append(this.name);
        r2.append("\"");
        r2.append(" ");
        r2.append(TableUtils.getTypeText(r5.getType()));
        if (TextUtils.isEmpty(r1) == true) goto L19;
        r2.append(" default ");
        r2.append(r1);
    L19:
        if (this.isId == false) goto L23;
        r2.append(" primary key");
        if (r6.autoGen() == false) goto L23;
        r2.append(" autoincrement");
    L23:
        this.sql = r2.toString();
        return;
    L6:
        if (TextUtils.isEmpty(r6.name()) == false) goto L8;
        String r3 = r5.getName();
    L9:
        this.name = r3;
        boolean r4 = r6.isId();
        this.isId = r4;
        if (r4 == true) goto L12;
    L14:
        this.isAutoId = r0;
        r1 = r6.property();
        goto L15
    L12:
        if (r6.autoGen() == false) goto L14;
        r0 = true;
        goto L14
    L8:
        r3 = r6.name();
        goto L9
    }

    public String getName() {
        return this.name;
    }

    public String getSql() {
        return this.sql;
    }

    public boolean isAutoId() {
        return this.isAutoId;
    }

    public boolean isId() {
        return this.isId;
    }
}
