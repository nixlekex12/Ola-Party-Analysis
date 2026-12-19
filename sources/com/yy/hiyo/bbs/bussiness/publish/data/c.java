package com.yy.hiyo.bbs.bussiness.publish.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    private final List<f> a;

    @Nullable
    private final e b;

    @Nullable
    private final String c;

    @Nullable
    private final TagBean d;

    @NotNull
    private final d e;
    private final int f;

    @NotNull
    private final String g;

    @NotNull
    private final ArrayList<String> h;

    @NotNull
    private final List<Long> i;

    @NotNull
    private final List<Integer> j;

    @NotNull
    private final List<String> k;
    private final int l;
    private final int m;

    @NotNull
    private final String n;

    @NotNull
    private final String o;
    private final int p;

    @NotNull
    private final String q;

    public c(@NotNull List<f> r13, @Nullable e r14, @Nullable String r15, @Nullable TagBean r16, @NotNull d r17, int r18, @NotNull String r19, @NotNull ArrayList<String> r20, @NotNull List<Long> r21, @NotNull List<Integer> r22, @NotNull List<String> r23, int r24, int r25, @NotNull String r26, @NotNull String r27, int r28, @NotNull String r29) {
        Intrinsics.checkNotNullParameter(r13, "mPhotoLost");
        Intrinsics.checkNotNullParameter(r17, "locationInfo");
        Intrinsics.checkNotNullParameter(r19, "activityId");
        Intrinsics.checkNotNullParameter(r20, "cidList");
        Intrinsics.checkNotNullParameter(r21, "atUserUidList");
        Intrinsics.checkNotNullParameter(r22, "atUserIndexList");
        Intrinsics.checkNotNullParameter(r23, "atUserNickList");
        Intrinsics.checkNotNullParameter(r26, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r27, "userRole");
        Intrinsics.checkNotNullParameter(r29, "shareCid");
        this.a = r13;
        this.b = r14;
        this.c = r15;
        this.d = r16;
        this.e = r17;
        this.f = r18;
        this.g = r19;
        this.h = r20;
        this.i = r21;
        this.j = r22;
        this.k = r23;
        this.l = r24;
        this.m = r25;
        this.n = r26;
        this.o = r27;
        this.p = r28;
        this.q = r29;
    }

    @NotNull
    public final String a() {
        return this.g;
    }

    public final int b() {
        return this.l;
    }

    @NotNull
    public final List<Integer> c() {
        return this.j;
    }

    @NotNull
    public final List<String> d() {
        return this.k;
    }

    @NotNull
    public final List<Long> e() {
        return this.i;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == true) goto L8;
        return false;
    L8:
        c r6 = (c) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r6.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r6.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r6.i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r6.j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.k, r6.k) == true) goto L42;
        return false;
    L42:
        if (this.l == r6.l) goto L45;
        return false;
    L45:
        if (this.m == r6.m) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.n, r6.n) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.o, r6.o) == true) goto L54;
        return false;
    L54:
        if (this.p == r6.p) goto L57;
        return false;
    L57:
        if (Intrinsics.c(this.q, r6.q) == true) goto L59;
        return false;
    L59:
        return true;
    }

    @NotNull
    public final String f() {
        return this.n;
    }

    @NotNull
    public final ArrayList<String> g() {
        return this.h;
    }

    @Nullable
    public final String h() {
        return this.c;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        e r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.c;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        TagBean r8 = this.d;
        if (r8 == null) goto L15;
        r2 = r8.hashCode();
    L15:
        return ((((((((((((((((((((((((((r7 + r2) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l) * 31) + this.m) * 31) + this.n.hashCode()) * 31) + this.o.hashCode()) * 31) + this.p) * 31) + this.q.hashCode();
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    public final int i() {
        return this.f;
    }

    @NotNull
    public final d j() {
        return this.e;
    }

    @NotNull
    public final List<f> k() {
        return this.a;
    }

    public final int l() {
        return this.p;
    }

    public final int m() {
        return this.m;
    }

    @NotNull
    public final String n() {
        return this.q;
    }

    @Nullable
    public final TagBean o() {
        return this.d;
    }

    @NotNull
    public final String p() {
        return this.o;
    }

    @Nullable
    public final e q() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "PublishEntity(mPhotoLost=" + this.a + ", videoInfo=" + this.b + ", content=" + this.c + ", tag=" + this.d + ", locationInfo=" + this.e + ", fromPage=" + this.f + ", activityId=" + this.g + ", cidList=" + this.h + ", atUserUidList=" + this.i + ", atUserIndexList=" + this.j + ", atUserNickList=" + this.k + ", atType=" + this.l + ", publishSyncMethod=" + this.m + ", channelId=" + this.n + ", userRole=" + this.o + ", produceMode=" + this.p + ", shareCid=" + this.q + ')';
    }
}
