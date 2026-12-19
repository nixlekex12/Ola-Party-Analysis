package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class yd extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private a a;

    public static final class a {

        @SerializedName("showEnterPoint")
        private final boolean a;

        @SerializedName("index")
        private final int b;

        @SerializedName("openLink")
        @NotNull
        private final String c;

        @SerializedName("permit")
        @NotNull
        private final List<String> d;

        public a() {
            this(false, 0, null, null, 15, null);
        }

        public a(boolean r2, int r3, @NotNull String r4, @NotNull List<String> r5) {
            Intrinsics.checkNotNullParameter(r4, "openLink");
            Intrinsics.checkNotNullParameter(r5, "urls");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public /* synthetic */ a(boolean r2, int r3, String r4, List r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 1) == 0) goto L6;
            r2 = false;
        L6:
            if ((r6 & 2) == 0) goto L9;
            r3 = 0;
        L9:
            if ((r6 & 4) == 0) goto L12;
            r4 = "";
        L12:
            if ((r6 & 8) == 0) goto L14;
            r5 = new ArrayList();
        L14:
            this(r2, r3, r4, r5);
        }

        @NotNull
        public final String a() {
            return this.c;
        }

        public final boolean b() {
            return this.a;
        }

        @NotNull
        public final List<String> c() {
            return this.d;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r6.d) == true) goto L20;
            return false;
        L20:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = r0;
            if (r0 == false) goto L6;
            r1 = 1;
        L6:
            return (((((r1 * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        @NotNull
        public String toString() {
            return "YouTubeShareEntity(show=" + this.a + ", index=" + this.b + ", openLink=" + this.c + ", urls=" + this.d + ')';
        }
    }

    public yd() {
    }

    @Nullable
    public final a a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.YOUTUBE_SHARE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return;
    L10:
        this.a = (a) com.yy.base.utils.json.a.j(r3, a.class);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d(this, "parse YouTubeShareConfig failed : " + e, new Object[0]);
    }
}
