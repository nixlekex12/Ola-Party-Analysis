package com.inmobi.media;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Calendar;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class f6 implements e6 {

    @NotNull
    public final c6 a;

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ f6 a;

        public a(f6 r1) {
            this.a = r1;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            s7.a(this.a.a.c.a);
            nc.a.e().a(this.a.a.c);
            return Unit.a;
        }
    }

    public static final class b extends Lambda implements Function0<Unit> {
        public final /* synthetic */ f6 a;
        public final /* synthetic */ String b;

        public b(f6 r1, String r2) {
            this.a = r1;
            this.b = r2;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            c6 r0 = this.a.a;
            JSONObject r1 = r0.a;
            JSONArray r2 = r0.b;
            JSONObject r3 = new JSONObject();
            r3.put("vitals", r1);
            r3.put("log", r2);
            String r4 = r3.toString();
            Intrinsics.checkNotNullExpressionValue(r4, "JSONObject().apply {\n   …ata)\n        }.toString()");
            s7.a(this.b, r4, this.a.a.c.a);
            String r5 = this.a.a.c.a;
            long r6 = Calendar.getInstance().getTimeInMillis();
            g7 r7 = this.a.a.c;
            g7 r8 = new g7(r5, r6, 0, r7.d, true, r7.f);
            nc.a.e().b2(r8);
            return Unit.a;
        }
    }

    public f6(@NotNull c6 r2) {
        Intrinsics.checkNotNullParameter(r2, "incompleteLogData");
        this.a = r2;
    }

    @Override // com.inmobi.media.e6
    @NotNull
    public Object a() {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        return Result.m826constructorimpl(Result.m825boximpl(r7.a.a(new a(this))));
    L4:
        th = move-exception;
        Result.a r1 = Result.Companion;
        return Result.m826constructorimpl(kotlin.n.a(th));
    }

    @Override // com.inmobi.media.e6
    @NotNull
    public Object a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L11
        JSONObject r1 = this.a.a;     // Catch: Throwable -> L11
        Intrinsics.checkNotNullParameter(r1, "<this>");     // Catch: Throwable -> L11
        if (Intrinsics.c(r1.toString(), "{}") == false) goto L6;
    L9:
        return Result.m826constructorimpl(Unit.a);
    L6:
        if (r2.a(this.a.b) == true) goto L9;
        r7.a.a(new b(this, r3));     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        Result.a r2 = Result.Companion;
        return Result.m826constructorimpl(kotlin.n.a(th));
    }

    @Override // com.inmobi.media.e6
    public void a(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        this.a.b.put(l7.a(i7.c, r3, r4));     // Catch: Exception -> L5
        return;
    L5:
        Intrinsics.o("failed to add - ", r4);
    }

    @Override // com.inmobi.media.e6
    public void a(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "value");
        this.a.a.put(r3, r4);     // Catch: Exception -> L5
        return;
    }

    @Override // com.inmobi.media.e6
    public long b() {
        return this.a.c.b;
    }
}
