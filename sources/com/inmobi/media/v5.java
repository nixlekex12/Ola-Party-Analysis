package com.inmobi.media;

import android.content.ContentValues;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class v5 extends i4<x5> {
    public v5() {
        super(CrashHianalyticsData.EVENT_ID_CRASH, "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, componentType TEXT NOT NULL, eventId TEXT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, ts TEXT NOT NULL)");
    }

    @Override // com.inmobi.media.u1
    public Object a(ContentValues r10) {
        Intrinsics.checkNotNullParameter(r10, "contentValues");
        Intrinsics.checkNotNullParameter(r10, "contentValues");
        String r1 = r10.getAsString("eventId");
        String r3 = r10.getAsString("eventType");
        String r4 = r10.getAsString("componentType");
        String r5 = r10.getAsString("payload");
        String r6 = r10.getAsString("ts");
        Intrinsics.checkNotNullExpressionValue(r6, "contentValues.getAsStrin…LUMN_INSERTION_TIMESTAMP)");
        long r7 = Long.parseLong(r6);
        Intrinsics.checkNotNullExpressionValue(r1, "eventId");
        Intrinsics.checkNotNullExpressionValue(r4, "column");
        Intrinsics.checkNotNullExpressionValue(r3, "eventType");
        x5 r8 = new x5(r1, r4, r3, r5);
        r8.b = r7;
        Integer r11 = r10.getAsInteger("id");
        Intrinsics.checkNotNullExpressionValue(r11, "contentValues.getAsInteger(EventDao.COLUMN_ID)");
        r8.c = r11.intValue();
        return r8;
    }

    @Override // com.inmobi.media.u1
    public ContentValues b(Object r4) {
        x5 r5 = (x5) r4;
        Intrinsics.checkNotNullParameter(r5, "item");
        r5.getClass();
        ContentValues r0 = new ContentValues();
        r0.put("eventId", r5.e);
        r0.put("componentType", r5.f);
        r0.put("eventType", r5.a);
        r0.put("payload", r5.a());
        r0.put("ts", String.valueOf(r5.b));
        return r0;
    }
}
