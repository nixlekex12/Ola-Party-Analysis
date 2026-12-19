package com.yy.appbase.unifyconfig.config;

import android.content.UriMatcher;
import android.net.Uri;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class y2 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private UriMatcher a;

    @NotNull
    private b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @SerializedName("opt_enable")
        private boolean a;

        @SerializedName("opt_parts")
        @NotNull
        private List<c> b;

        public b() {
            this.a = true;
            this.b = kotlin.collections.r.m();
        }

        public final boolean a() {
            return this.a;
        }

        @NotNull
        public final List<c> b() {
            return this.b;
        }
    }

    public static final class c {

        @SerializedName("auth")
        @Nullable
        private String a;

        @SerializedName("path")
        @Nullable
        private String b;

        @SerializedName("enable")
        private boolean c;

        public c() {
            this.c = true;
        }

        @Nullable
        public final String a() {
            return this.a;
        }

        public final boolean b() {
            return this.c;
        }

        @Nullable
        public final String c() {
            return this.b;
        }
    }

    static {
        c = new a(null);
    }

    public y2() {
        this.a = new UriMatcher(-1);
        this.b = new b();
    }

    public final boolean a(@NotNull Uri r3) {
        Intrinsics.checkNotNullParameter(r3, "uri");
        if (this.b.a() == true) goto L6;
        return false;
    L6:
        if (this.a.match(r3) == 1) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.DP_JUMP_OPT_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L20;
        b r6 = (b) com.yy.base.utils.json.a.j(r5, b.class);
        if (r6 == null) goto L26;
        this.b = r6;
        if (r6.a() == false) goto L27;
        Iterator<c> r7 = this.b.b().iterator();
    L16:
        if (r7.hasNext() == false) goto L28;
        c r2 = r7.next();
        if (r2.b() == true) goto L16;
        this.a.addURI(r2.a(), r2.c(), 1);
        goto L16
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L20:
        return;
    L5:
        if (r5.length() == 0) goto L8;
        r1 = false;
        goto L9
    }
}
