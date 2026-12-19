package com.inmobi.media;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class kd extends i4<ld> {
    public kd() {
        super("telemetry", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, eventSource TEXT NOT NULL, ts TEXT NOT NULL)");
    }

    @Override // com.inmobi.media.u1
    public Object a(ContentValues r9) {
        Intrinsics.checkNotNullParameter(r9, "contentValues");
        Intrinsics.checkNotNullParameter(r9, "contentValues");
        String r1 = r9.getAsString("eventType");
        String r2 = r9.getAsString("payload");
        String r4 = r9.getAsString("eventSource");
        String r5 = r9.getAsString("ts");
        Intrinsics.checkNotNullExpressionValue(r5, "contentValues.getAsStrin…LUMN_INSERTION_TIMESTAMP)");
        long r6 = Long.parseLong(r5);
        Intrinsics.checkNotNullExpressionValue(r1, "eventType");
        Intrinsics.checkNotNullExpressionValue(r4, "eventSource");
        ld r7 = new ld(r1, r2, r4);
        r7.b = r6;
        Integer r10 = r9.getAsInteger("id");
        Intrinsics.checkNotNullExpressionValue(r10, "contentValues.getAsInteger(EventDao.COLUMN_ID)");
        r7.c = r10.intValue();
        return r7;
    }

    @Override // com.inmobi.media.u1
    public ContentValues b(Object r4) {
        ld r5 = (ld) r4;
        Intrinsics.checkNotNullParameter(r5, "item");
        r5.getClass();
        ContentValues r0 = new ContentValues();
        r0.put("eventType", r5.a);
        r0.put("payload", r5.a());
        r0.put("eventSource", r5.e);
        r0.put("ts", String.valueOf(r5.b));
        return r0;
    }
}
