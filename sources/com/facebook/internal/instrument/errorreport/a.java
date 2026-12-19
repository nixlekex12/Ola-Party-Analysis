package com.facebook.internal.instrument.errorreport;

import androidx.annotation.RestrictTo;
import com.facebook.internal.instrument.j;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class a {

    @NotNull
    public static final C0330a d = null;

    @NotNull
    private String a;

    @Nullable
    private String b;

    @Nullable
    private Long c;

    /* JADX INFO: renamed from: com.facebook.internal.instrument.errorreport.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0330a {
        private C0330a() {
        }

        public /* synthetic */ C0330a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C0330a(null);
    }

    public a(@NotNull File r4) {
        Intrinsics.checkNotNullParameter(r4, "file");
        String r5 = r4.getName();
        Intrinsics.checkNotNullExpressionValue(r5, "file.name");
        this.a = r5;
        JSONObject r6 = j.r(r5, true);
        if (r6 == null) goto L6;
        this.c = Long.valueOf(r6.optLong("timestamp", 0));
        this.b = r6.optString("error_message", null);
        return;
    }

    public a(@Nullable String r5) {
        this.c = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.b = r5;
        StringBuffer r6 = new StringBuffer();
        r6.append("error_log_");
        Long r0 = this.c;
        if (r0 == null) goto L7;
        r6.append(r0.longValue());
        r6.append(".json");
        String r7 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "StringBuffer()\n            .append(InstrumentUtility.ERROR_REPORT_PREFIX)\n            .append(timestamp as Long)\n            .append(\".json\")\n            .toString()");
        this.a = r7;
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
    }

    public final void a() {
        j r0 = j.a;
        j.d(this.a);
    }

    public final int b(@NotNull a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Long r0 = this.c;
        if (r0 != null) goto L6;
        return -1;
    L6:
        long r1 = r0.longValue();
        Long r6 = r5.c;
        if (r6 != null) goto L11;
        return 1;
    L11:
        return Intrinsics.i(r6.longValue(), r1);
    }

    @Nullable
    public final JSONObject c() {
        JSONObject r0 = new JSONObject();
        Long r1 = this.c;     // Catch: JSONException -> L8
        if (r1 == null) goto L6;
        r0.put("timestamp", r1);     // Catch: JSONException -> L8
    L6:
        r0.put("error_message", this.b);     // Catch: JSONException -> L8
        return r0;
    L8:
        return null;
    }

    public final boolean d() {
        if (this.b != null) goto L5;
    L7:
        return false;
    L5:
        if (this.c == null) goto L7;
        return true;
    }

    public final void e() {
        if (d() == false) goto L6;
        j r0 = j.a;
        j.t(this.a, toString());
        return;
    }

    @NotNull
    public String toString() {
        JSONObject r0 = c();
        if (r0 == null) goto L5;
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "params.toString()");
        return r1;
    L5:
        return super.toString();
    }
}
