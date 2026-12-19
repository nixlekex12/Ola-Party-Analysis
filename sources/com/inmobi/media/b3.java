package com.inmobi.media;

import android.content.ContentValues;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b3 extends u1<e4> {
    public b3() {
        super("c_data", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, e_data TEXT NOT NULL, timestamp INTEGER NOT NULL )");
        Intrinsics.checkNotNullExpressionValue(b3.class.getSimpleName(), "ContextualDataDao::class.java.simpleName");
    }

    @Override // com.inmobi.media.u1
    public e4 a(ContentValues r5) {
        Intrinsics.checkNotNullParameter(r5, "contentValues");
        String r1 = r5.getAsString("e_data");
        Intrinsics.checkNotNullExpressionValue(r1, "contentValues.getAsString(COLUMN_DATA)");
        Long r6 = r5.getAsLong("timestamp");
        Intrinsics.checkNotNullExpressionValue(r6, "contentValues.getAsLong(COLUMN_TIMESTAMP)");
        return new e4(r1, r6.longValue());
    }

    @Override // com.inmobi.media.u1
    public ContentValues b(e4 r4) {
        e4 r5 = r4;
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        ContentValues r0 = new ContentValues();
        r0.put("e_data", r5.a);
        r0.put("timestamp", Long.valueOf(r5.b));
        return r0;
    }
}
