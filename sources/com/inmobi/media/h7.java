package com.inmobi.media;

import android.content.ContentValues;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class h7 extends u1<g7> {

    @Nullable
    public a b;

    public interface a {
        void a();
    }

    static {
        Intrinsics.checkNotNullExpressionValue(h7.class.getSimpleName(), "LogDataDao::class.java.simpleName");
    }

    public h7() {
        super("logs_v2", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, filename TEXT NOT NULL, saveTimestamp INTEGER NOT NULL, retryCount INTEGER NOT NULL, hasLoggerFinished INTEGER NOT NULL, checkpoints INTEGER NOT NULL,lastRetryTimestamp INTEGER NOT NULL )");
    }

    @Override // com.inmobi.media.u1
    public g7 a(ContentValues r13) {
        Intrinsics.checkNotNullParameter(r13, "contentValues");
        String r2 = r13.getAsString("filename");
        Long r0 = r13.getAsLong("saveTimestamp");
        Integer r1 = r13.getAsInteger("retryCount");
        Long r3 = r13.getAsLong("lastRetryTimestamp");
        Integer r4 = r13.getAsInteger("checkpoints");
        Integer r14 = r13.getAsInteger("hasLoggerFinished");
        if (r14 != null) goto L6;
    L8:
        boolean r8 = false;
    L9:
        Intrinsics.checkNotNullExpressionValue(r2, "getAsString(COLUMN_FILENAME)");
        Intrinsics.checkNotNullExpressionValue(r0, "getAsLong(COLUMN_LOG_TIMESTAMP)");
        long r5 = r0.longValue();
        Intrinsics.checkNotNullExpressionValue(r1, "getAsInteger(COLUMN_RETRY_COUNT)");
        int r6 = r1.intValue();
        Intrinsics.checkNotNullExpressionValue(r3, "getAsLong(COLUMN_LAST_RETRY_TIMESTAMP)");
        long r9 = r3.longValue();
        Intrinsics.checkNotNullExpressionValue(r4, "getAsInteger(COLUMN_CHECKPOINTS_HIT)");
        return new g7(r2, r5, r6, r9, r8, r4.intValue());
    L6:
        if (r14.intValue() != 1) goto L8;
        r8 = true;
        goto L9
    }

    public final void a(@NotNull g7 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        u1.a(this, "filename=\"" + r3.a + '\"', null, 2, null);
    }

    @Override // com.inmobi.media.u1
    public ContentValues b(g7 r4) {
        g7 r5 = r4;
        Intrinsics.checkNotNullParameter(r5, "item");
        ContentValues r0 = new ContentValues();
        r0.put("filename", r5.a);
        r0.put("saveTimestamp", Long.valueOf(r5.b));
        r0.put("retryCount", Integer.valueOf(r5.c));
        r0.put("lastRetryTimestamp", Long.valueOf(r5.d));
        r0.put("checkpoints", Integer.valueOf(r5.f));
        r0.put("hasLoggerFinished", Integer.valueOf(r5.e ? 1 : 0));
        return r0;
    }

    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
    public final void b2(@NotNull g7 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        b(r3, "filename=\"" + r3.a + '\"', null);
        a r4 = this.b;
        if (r4 == null) goto L7;
        r4.a();
        return;
    }
}
