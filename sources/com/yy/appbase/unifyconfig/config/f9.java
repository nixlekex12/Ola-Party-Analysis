package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class f9 extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private a a;

    public static final class a {

        @SerializedName("entryCountry")
        @Nullable
        private List<String> a;

        @SerializedName("voiceRoomSendToSelfSwitch")
        private boolean b;

        @SerializedName("voiceRoomEntryCountry")
        @Nullable
        private List<String> c;

        @SerializedName("party3dSendToSelfSwitch")
        private boolean d;

        @SerializedName("party3dEntryCountry")
        @Nullable
        private List<String> e;

        public a() {
            this.b = true;
            this.d = true;
        }

        @Nullable
        public final List<String> a() {
            return this.a;
        }

        @Nullable
        public final List<String> b() {
            return this.e;
        }

        public final boolean c() {
            return this.d;
        }

        @Nullable
        public final List<String> d() {
            return this.c;
        }

        public final boolean e() {
            return this.b;
        }
    }

    public f9() {
    }

    public final synchronized boolean a(@NotNull String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r6, "countryCode");     // Catch: Throwable -> L20
        com.yy.base.logger.m.l("ProfileCardGiftEntryConfig", "isClose countryCode: %s", new Object[]{r6});     // Catch: Throwable -> L20
        if (com.yy.base.utils.r.e(r6) == false) goto L7;
        monitor-exit(this);
        return false;
    L7:
        a r0 = this.a;     // Catch: Throwable -> L20
        if (r0 == null) goto L18;
        List<String> r1 = r0.a();     // Catch: Throwable -> L20
        if (r1 == null) goto L18;
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L20
    L13:
        if (r2.hasNext() == false) goto L18;
        if (com.yy.base.utils.p1.n(r6, (String) r2.next()) == false) goto L13;
        monitor-exit(this);
        return true;
    L18:
        monitor-exit(this);
        return false;
    L20:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean b(@NotNull String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r6, "countryCode");     // Catch: Throwable -> L33
        com.yy.base.logger.m.l("ProfileCardGiftEntryConfig", "isClose3D countryCode: %s", new Object[]{r6});     // Catch: Throwable -> L33
        a r0 = this.a;     // Catch: Throwable -> L33
        if (r0 != null) goto L6;
    L8:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L13;
        monitor-exit(this);
        return true;
    L13:
        if (com.yy.base.utils.r.e(r6) == false) goto L16;
        monitor-exit(this);
        return false;
    L16:
        a r2 = this.a;     // Catch: Throwable -> L33
        if (r2 == null) goto L31;
        List<String> r3 = r2.b();     // Catch: Throwable -> L33
        if (r3 == null) goto L31;
        Iterator<T> r4 = r3.iterator();     // Catch: Throwable -> L33
    L22:
        if (r4.hasNext() == false) goto L26;
        Object r5 = r4.next();     // Catch: Throwable -> L33
        if (com.yy.base.utils.p1.n(r6, (String) r5) == false) goto L22;
    L27:
        if (((String) r5) == null) goto L31;
        monitor-exit(this);
        return true;
    L26:
        r5 = null;
    L31:
        monitor-exit(this);
        return false;
    L6:
        if (r0.c() == true) goto L8;
        r1 = true;
    L33:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean c(@NotNull String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r6, "countryCode");     // Catch: Throwable -> L33
        com.yy.base.logger.m.l("ProfileCardGiftEntryConfig", "isCloseVoiceRoom countryCode: %s", new Object[]{r6});     // Catch: Throwable -> L33
        a r0 = this.a;     // Catch: Throwable -> L33
        if (r0 != null) goto L6;
    L8:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L13;
        monitor-exit(this);
        return true;
    L13:
        if (com.yy.base.utils.r.e(r6) == false) goto L16;
        monitor-exit(this);
        return false;
    L16:
        a r2 = this.a;     // Catch: Throwable -> L33
        if (r2 == null) goto L31;
        List<String> r3 = r2.d();     // Catch: Throwable -> L33
        if (r3 == null) goto L31;
        Iterator<T> r4 = r3.iterator();     // Catch: Throwable -> L33
    L22:
        if (r4.hasNext() == false) goto L26;
        Object r5 = r4.next();     // Catch: Throwable -> L33
        if (com.yy.base.utils.p1.n(r6, (String) r5) == false) goto L22;
    L27:
        if (((String) r5) == null) goto L31;
        monitor-exit(this);
        return true;
    L26:
        r5 = null;
    L31:
        monitor-exit(this);
        return false;
    L6:
        if (r0.e() == true) goto L8;
        r1 = true;
    L33:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PROFILE_CARD_GIFT_ENTRY_SWITCH;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a = (a) com.yy.base.utils.json.a.j(r2, a.class);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        return true;
    }
}
