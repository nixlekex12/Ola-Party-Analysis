package com.yy.base.okhttp.duplicator;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.annotation.KeepConstructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@KeepConstructor
public final class a {

    @SerializedName("enable")
    private boolean a;

    @SerializedName("request_groups")
    @NotNull
    private final List<C0816a> b;

    /* JADX INFO: renamed from: com.yy.base.okhttp.duplicator.a$a, reason: collision with other inner class name */
    @KeepConstructor
    @SourceDebugExtension
    public static final class C0816a {

        @SerializedName("group_id")
        private final int a;

        @SerializedName("default_cache_time")
        private final long b;

        @SerializedName("request_items")
        @Nullable
        private final List<b> c;

        @SerializedName("byte2FileThreshold")
        private final int d;

        @Nullable
        public final b a(@Nullable String r5) {
            Object r1 = null;
            if (TextUtils.isEmpty(r5) == false) goto L5;
            return null;
        L5:
            List<b> r0 = this.c;
            if (r0 == null) goto L18;
            Iterator<T> r2 = r0.iterator();
        L9:
            if (r2.hasNext() == false) goto L14;
            Object r3 = r2.next();
            if (Intrinsics.c(((b) r3).b(), r5) == false) goto L9;
            r1 = r3;
        L14:
            return (b) r1;
        L18:
            return null;
        }

        public final long b() {
            return this.b;
        }

        public final int c() {
            return this.a;
        }

        public final int d() {
            return this.d;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof C0816a) == true) goto L8;
            return false;
        L8:
            C0816a r9 = (C0816a) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r9.c) == true) goto L18;
            return false;
        L18:
            if (this.d == r9.d) goto L20;
            return false;
        L20:
            return true;
        }

        public int hashCode() {
            int r0 = ((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31;
            List<b> r1 = this.c;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return ((r0 + r2) * 31) + this.d;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "RequestGroupConfig(groupId=" + this.a + ", cacheTime=" + this.b + ", itemList=" + this.c + ", threshold=" + this.d + ')';
        }
    }

    @KeepConstructor
    public static final class b {

        @SerializedName("isEnable")
        private final boolean a;

        @SerializedName(RemoteMessageConst.Notification.URL)
        @NotNull
        private final String b;

        @SerializedName("cache_time")
        private final long c;

        public final long a() {
            return this.c;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof b) == true) goto L8;
            return false;
        L8:
            b r9 = (b) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r9.b) == true) goto L15;
            return false;
        L15:
            if (this.c == r9.c) goto L17;
            return false;
        L17:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = r0;
            if (r0 == false) goto L6;
            r1 = 1;
        L6:
            return (((r1 * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
        }

        @NotNull
        public String toString() {
            return "RequestItem(isEnable=" + this.a + ", url=" + this.b + ", cacheTime=" + this.c + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public a(boolean r2, @NotNull List<C0816a> r3) {
        Intrinsics.checkNotNullParameter(r3, "enableRequestGroup");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ a(boolean r1, List r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = false;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = new ArrayList();
    L8:
        this(r1, r2);
    }

    @Nullable
    public final C0816a a(@Nullable Integer r6) {
        Object r0 = null;
        if (r6 != null) goto L5;
        return null;
    L5:
        Iterator<T> r1 = this.b.iterator();
    L7:
        if (r1.hasNext() == false) goto L15;
        Object r2 = r1.next();
        if (((C0816a) r2).c() != r6.intValue()) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L7;
        r0 = r2;
        goto L15
    L11:
        r3 = false;
    L15:
        return (C0816a) r0;
    }

    public final boolean b() {
        return this.a;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (r1 * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "GracePreventDuplicatorConfigBean(isEnable=" + this.a + ", enableRequestGroup=" + this.b + ')';
    }
}
