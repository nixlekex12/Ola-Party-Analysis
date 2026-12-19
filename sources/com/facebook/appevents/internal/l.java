package com.facebook.appevents.internal;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.w;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class l {

    @NotNull
    public static final a g = null;

    @Nullable
    private final Long a;

    @Nullable
    private Long b;

    @NotNull
    private UUID c;
    private int d;

    @Nullable
    private Long e;

    @Nullable
    private n f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final void a() {
            SharedPreferences.Editor r0 = PreferenceManager.getDefaultSharedPreferences(w.l()).edit();
            r0.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
            r0.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
            r0.remove("com.facebook.appevents.SessionInfo.interruptionCount");
            r0.remove("com.facebook.appevents.SessionInfo.sessionId");
            r0.apply();
            n.c.a();
        }

        @JvmStatic
        @Nullable
        public final l b() {
            SharedPreferences r0 = PreferenceManager.getDefaultSharedPreferences(w.l());
            long r4 = r0.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0);
            long r6 = r0.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0);
            String r1 = r0.getString("com.facebook.appevents.SessionInfo.sessionId", null);
            if (r4 != 0) goto L5;
        L10:
            return null;
        L5:
            if (r6 == 0) goto L10;
            if (r1 == null) goto L10;
            l r2 = new l(Long.valueOf(r4), Long.valueOf(r6), null, 4, null);
            l.a(r2, r0.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0));
            r2.l(n.c.b());
            r2.i(Long.valueOf(System.currentTimeMillis()));
            UUID r3 = UUID.fromString(r1);
            Intrinsics.checkNotNullExpressionValue(r3, "fromString(sessionIDStr)");
            r2.j(r3);
            return r2;
        }
    }

    static {
        g = new a(null);
    }

    @JvmOverloads
    public l(@Nullable Long r2, @Nullable Long r3, @NotNull UUID r4) {
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ l(Long r1, Long r2, UUID r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(r3, "randomUUID()");
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void a(l r0, int r1) {
        r0.d = r1;
    }

    @Nullable
    public final Long b() {
        Long r0 = this.e;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return 0L;
    }

    public final int c() {
        return this.d;
    }

    @NotNull
    public final UUID d() {
        return this.c;
    }

    @Nullable
    public final Long e() {
        return this.b;
    }

    public final long f() {
        if (this.a == null) goto L11;
        Long r0 = this.b;
        if (r0 == null) goto L11;
        if (r0 == null) goto L10;
        return r0.longValue() - this.a.longValue();
    L10:
        throw new IllegalStateException("Required value was null.".toString());
    L11:
        return 0;
    }

    @Nullable
    public final n g() {
        return this.f;
    }

    public final void h() {
        this.d++;
    }

    public final void i(@Nullable Long r1) {
        this.e = r1;
    }

    public final void j(@NotNull UUID r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void k(@Nullable Long r1) {
        this.b = r1;
    }

    public final void l(@Nullable n r1) {
        this.f = r1;
    }

    public final void m() {
        SharedPreferences.Editor r0 = PreferenceManager.getDefaultSharedPreferences(w.l()).edit();
        Long r1 = this.a;
        long r2 = 0;
        if (r1 != null) goto L5;
        long r4 = 0;
    L6:
        r0.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", r4);
        Long r3 = this.b;
        if (r3 == null) goto L10;
        r2 = r3.longValue();
    L10:
        r0.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", r2);
        r0.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.d);
        r0.putString("com.facebook.appevents.SessionInfo.sessionId", this.c.toString());
        r0.apply();
        n r5 = this.f;
        if (r5 == null) goto L16;
        if (r5 == null) goto L17;
        r5.a();
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r4 = r1.longValue();
        goto L6
    }
}
