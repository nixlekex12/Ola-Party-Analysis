package com.inmobi.media;

import android.content.ContentValues;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class l2 extends u1<k2> {
    public l2() {
        super("click", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, ping_in_webview TEXT NOT NULL, follow_redirect TEXT NOT NULL, ts TEXT NOT NULL, track_extras TEXT, created_ts TEXT NOT NULL )");
    }

    @Override // com.inmobi.media.u1
    public k2 a(ContentValues r19) {
        Intrinsics.checkNotNullParameter(r19, "contentValues");
        Integer r4 = r19.getAsInteger("id");
        Integer r5 = r19.getAsInteger("pending_attempts");
        String r9 = r19.getAsString(RemoteMessageConst.Notification.URL);
        Long r7 = r19.getAsLong("ts");
        Long r8 = r19.getAsLong("created_ts");
        Boolean r10 = r19.getAsBoolean("follow_redirect");
        Boolean r11 = r19.getAsBoolean("ping_in_webview");
        String r0 = r19.getAsString("track_extras");
        HashMap r12 = new HashMap();
        if (r0 == null) goto L11;
        r12.putAll(a(new JSONObject(r0)));     // Catch: Throwable -> L13
    L9:
        Intrinsics.checkNotNullExpressionValue("l2", "TAG");
    L11:
        Intrinsics.checkNotNullExpressionValue(r4, "id");
        int r2 = r4.intValue();
        Intrinsics.checkNotNullExpressionValue(r9, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullExpressionValue(r10, "followRedirect");
        boolean r3 = r10.booleanValue();
        Intrinsics.checkNotNullExpressionValue(r11, "pingInWebview");
        boolean r6 = r11.booleanValue();
        Intrinsics.checkNotNullExpressionValue(r5, "pendingAttempts");
        int r13 = r5.intValue();
        Intrinsics.checkNotNullExpressionValue(r7, "lastRetryTimestamp");
        long r14 = r7.longValue();
        Intrinsics.checkNotNullExpressionValue(r8, "createdTime");
        return new k2(r2, r9, r12, r3, r6, r13, r14, r8.longValue());
    }

    @NotNull
    public final List<k2> a(int r10, int r11) {
        if (u1.b(this, null, null, null, null, null, null, 63, null) != 0) goto L7;
        return new ArrayList();
    L7:
        if ((-1) != r10) goto L9;
        Integer r12 = null;
    L10:
        Integer r6 = r12;
        List r13 = u1.a(this, null, null, "ts", Intrinsics.o("ts < ", Long.valueOf(System.currentTimeMillis() - ((long) r11))), "ts ASC ", r6, 3, null);
        ArrayList r14 = new ArrayList();
        Iterator r15 = r13.iterator();
    L12:
        if (r15.hasNext() == false) goto L16;
        k2 r0 = (k2) r15.next();
        if (r0 == null) goto L12;
        r14.add(r0);
        goto L12
    L16:
        return r14;
    L9:
        r12 = Integer.valueOf(r10);
        goto L10
    }

    public final Map<String, String> a(JSONObject r5) throws JSONException {
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r5.keys();
    L4:
        if (r1.hasNext() == false) goto L10;
        String r2 = r1.next();
        Intrinsics.checkNotNullExpressionValue(r2, "key");
        Object r3 = r5.get(r2);
        if (r3 == null) goto L9;
        r0.put(r2, (String) r3);
        goto L4
    L9:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    L10:
        return r0;
    }

    public final void a(@NotNull k2 r3) {
        Intrinsics.checkNotNullParameter(r3, "click");
        a("id = ?", new String[]{String.valueOf(r3.a)});
    }

    @Override // com.inmobi.media.u1
    public ContentValues b(k2 r4) {
        k2 r5 = r4;
        Intrinsics.checkNotNullParameter(r5, "click");
        ContentValues r0 = new ContentValues();
        r0.put("id", Integer.valueOf(r5.a));
        r0.put(RemoteMessageConst.Notification.URL, r5.b);
        r0.put("pending_attempts", Integer.valueOf(r5.f));
        r0.put("ts", Long.valueOf(r5.g));
        r0.put("created_ts", Long.valueOf(r5.h));
        r0.put("follow_redirect", Boolean.valueOf(r5.d));
        r0.put("ping_in_webview", Boolean.valueOf(r5.e));
        Map<String, String> r1 = r5.c;
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L15;
        Map<String, String> r6 = r5.c;
        if (r6 == null) goto L14;
        r0.put("track_extras", new JSONObject(r6).toString());
        goto L15
    L14:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<*, *>");
    L15:
        return r0;
    L5:
        if (r1.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }
}
