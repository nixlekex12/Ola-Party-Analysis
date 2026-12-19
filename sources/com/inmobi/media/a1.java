package com.inmobi.media;

import android.content.ContentValues;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a1 extends u1<f> {
    public a1() {
        super("asset", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, disk_uri TEXT, ts TEXT NOT NULL, created_ts TEXT NOT NULL, ttl TEXT NOT NULL, soft_ttl TEXT NOT NULL)");
    }

    @Nullable
    public final f a(@NotNull String r12) {
        Intrinsics.checkNotNullParameter(r12, "remoteUrl");
        List r13 = u1.a(this, "url=? ", new String[]{r12}, null, null, "created_ts DESC ", 1, 12, null);
        if (r13.isEmpty() == false) goto L6;
        return null;
    L6:
        return (f) r13.get(0);
    }

    @Override // com.inmobi.media.u1
    public f a(ContentValues r20) {
        Intrinsics.checkNotNullParameter(r20, "contentValues");
        Integer r2 = r20.getAsInteger("id");
        Integer r3 = r20.getAsInteger("pending_attempts");
        String r7 = r20.getAsString(RemoteMessageConst.Notification.URL);
        String r8 = r20.getAsString("disk_uri");
        Long r5 = r20.getAsLong("ts");
        Long r6 = r20.getAsLong("created_ts");
        Long r10 = r20.getAsLong(RemoteMessageConst.TTL);
        Long r0 = r20.getAsLong("soft_ttl");
        Intrinsics.checkNotNullExpressionValue(r2, "id");
        int r1 = r2.intValue();
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullExpressionValue(r3, "pendingAttempts");
        int r4 = r3.intValue();
        Intrinsics.checkNotNullExpressionValue(r5, "lastRetryTimestamp");
        long r9 = r5.longValue();
        Intrinsics.checkNotNullExpressionValue(r6, "createdTime");
        long r12 = r6.longValue();
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.TTL);
        long r14 = r10.longValue();
        Intrinsics.checkNotNullExpressionValue(r0, "softTtl");
        return new f(r1, r7, r8, r4, r9, r12, r14, r0.longValue());
    }

    public final void a(@NotNull f r3) {
        Intrinsics.checkNotNullParameter(r3, "asset");
        a("id = ?", new String[]{String.valueOf(r3.a)});
    }

    @Override // com.inmobi.media.u1
    public ContentValues b(f r4) {
        f r5 = r4;
        Intrinsics.checkNotNullParameter(r5, "adAsset");
        ContentValues r0 = new ContentValues();
        r0.put("id", Integer.valueOf(r5.a));
        r0.put(RemoteMessageConst.Notification.URL, r5.b);
        r0.put("disk_uri", r5.c);
        r0.put("pending_attempts", Integer.valueOf(r5.d));
        r0.put("ts", String.valueOf(r5.e));
        r0.put("created_ts", String.valueOf(r5.f));
        r0.put(RemoteMessageConst.TTL, String.valueOf(r5.g));
        r0.put("soft_ttl", String.valueOf(r5.h));
        return r0;
    }

    @Nullable
    public final f b(@NotNull String r12) {
        Intrinsics.checkNotNullParameter(r12, "remoteUrl");
        List r13 = u1.a(this, "url=? ", new String[]{r12}, null, null, "created_ts DESC ", 1, 12, null);
        if (r13.isEmpty() == false) goto L6;
        return null;
    L6:
        return (f) r13.get(0);
    }

    @NotNull
    public final List<f> b() {
        List r0 = u1.a(this, null, null, null, null, "created_ts DESC ", null, 47, null);
        ArrayList r1 = new ArrayList();
        Iterator r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L14;
        Object r3 = r2.next();
        f r4 = (f) r3;
        boolean r5 = true;
        if (r4 != null) goto L9;
    L11:
        r5 = false;
    L12:
        if (r5 == false) goto L4;
        r1.add(r3);
        goto L4
    L9:
        if (r4.b() != true) goto L11;
    L14:
        ArrayList r6 = new ArrayList();
        Iterator r7 = r1.iterator();
    L16:
        if (r7.hasNext() == false) goto L20;
        f r8 = (f) r7.next();
        if (r8 == null) goto L16;
        r6.add(r8);
        goto L16
    L20:
        return r6;
    }

    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
    public final void b2(@NotNull f r4) {
        Intrinsics.checkNotNullParameter(r4, "asset");
        b(r4, "url = ?", new String[]{r4.b.toString()});
    }

    @NotNull
    public final List<f> c() {
        List r0 = u1.a(this, null, null, null, null, "ts ASC ", null, 47, null);
        ArrayList r1 = new ArrayList();
        Iterator r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L14;
        Object r3 = r2.next();
        f r4 = (f) r3;
        if (r4 != null) goto L9;
    L11:
        boolean r5 = false;
    L12:
        if (r5 == false) goto L4;
        r1.add(r3);
        goto L4
    L9:
        if (r4.b() == true) goto L11;
        r5 = true;
        goto L12
    L14:
        ArrayList r6 = new ArrayList();
        Iterator r7 = r1.iterator();
    L16:
        if (r7.hasNext() == false) goto L20;
        f r8 = (f) r7.next();
        if (r8 == null) goto L16;
        r6.add(r8);
        goto L16
    L20:
        return r6;
    }
}
