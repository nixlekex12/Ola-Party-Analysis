package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class m7 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private b a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @SerializedName("baseConfig")
        @Nullable
        private c a;

        @SerializedName("countryList")
        @Nullable
        private List<c> b;

        public b() {
        }

        @Nullable
        public final c a() {
            return this.a;
        }

        @Nullable
        public final List<c> b() {
            return this.b;
        }
    }

    public static final class c {

        @SerializedName("country")
        @NotNull
        private String a;

        @SerializedName("officeLabelUrl")
        @NotNull
        private String b;

        @SerializedName("officeLabelTxt")
        @NotNull
        private String c;

        @SerializedName("unionLabelUrl")
        @NotNull
        private String d;

        @SerializedName("unionLabelTxt")
        @NotNull
        private String e;

        public c() {
            this.a = "";
            this.b = "";
            this.c = "";
            this.d = "";
            this.e = "";
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.c;
        }

        @NotNull
        public final String c() {
            return this.b;
        }

        @NotNull
        public final String d() {
            return this.e;
        }

        @NotNull
        public final String e() {
            return this.d;
        }
    }

    static {
        b = new a(null);
    }

    public m7() {
    }

    @Nullable
    public final synchronized c a(@Nullable String r6) {
        monitor-enter(this);
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L40
        r1.append("getLoopMicConfig countryCode: ");     // Catch: Throwable -> L40
        r1.append(r6);     // Catch: Throwable -> L40
        r1.append(" data ");     // Catch: Throwable -> L40
        boolean r3 = true;
        if (this.a != null) goto L6;
        boolean r2 = true;
    L7:
        r1.append(r2);     // Catch: Throwable -> L40
        com.yy.base.logger.m.l("LoopMicLabelConfig", r1.toString(), new Object[0]);     // Catch: Throwable -> L40
        if (r6 != null) goto L10;
    L13:
        c r0 = null;
        if (r3 == true) goto L38;
        b r4 = this.a;     // Catch: Throwable -> L40
        if (r4 == null) goto L38;
        if (r4 == null) goto L29;
        List<c> r5 = r4.b();     // Catch: Throwable -> L40
        if (r5 == null) goto L29;
        Iterator<T> r7 = r5.iterator();     // Catch: Throwable -> L40
    L23:
        if (r7.hasNext() == false) goto L27;
        Object r8 = r7.next();     // Catch: Throwable -> L40
        if (com.yy.base.utils.p1.n(((c) r8).a(), r6) == false) goto L23;
    L28:
        c r9 = (c) r8;     // Catch: Throwable -> L40
    L30:
        if (r9 != null) goto L35;
        b r10 = this.a;     // Catch: Throwable -> L40
        if (r10 == null) goto L36;
        r0 = r10.a();     // Catch: Throwable -> L40
    L36:
        monitor-exit(this);
        return r0;
    L35:
        r0 = r9;
        goto L36
    L27:
        r8 = null;
    L29:
        r9 = null;
    L38:
        monitor-exit(this);
        return null;
    L10:
        if (r6.length() == 0) goto L13;
        r3 = false;
        goto L13
    L6:
        r2 = false;
    L40:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.LOOP_MIC_LABEL;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        com.yy.base.logger.m.l("LoopMicLabelConfig", "parseConfig " + r4, new Object[0]);
        if (r4 == null) goto L6;
        this.a = (b) com.yy.base.utils.json.a.j(r4, b.class);
        return;
    }
}
