package com.yy.appbase.resource.file;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    @NotNull
    private final String a;

    @NotNull
    private String b;

    @Nullable
    private final b c;
    private final long d;

    @Nullable
    private final List<String> e;
    private boolean f;

    public e(@NotNull String r2, @NotNull String r3, @Nullable b r4, long r5, @Nullable List<String> r7) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "md5");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
    }

    public /* synthetic */ e(String r8, String r9, b r10, long r11, List r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 2) == 0) goto L5;
        r9 = "";
    L5:
        String r2 = r9;
        if ((r14 & 4) == 0) goto L8;
        b r3 = null;
    L10:
        if ((r14 & 8) == 0) goto L12;
        r11 = -1;
    L12:
        long r4 = r11;
        if ((r14 & 16) == 0) goto L15;
        List r6 = null;
    L16:
        this(r8, r2, r3, r4, r6);
        return;
    L15:
        r6 = r13;
        goto L16
    L8:
        r3 = r10;
        goto L10
    }

    @Nullable
    public final List<String> a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        if (this.f == false) goto L6;
        String r0 = ResPersistUtils.g(this.a);
        Intrinsics.checkNotNullExpressionValue(r0, "getFileSuffix(url)");
        return r0;
    L6:
        return "";
    }

    @NotNull
    public final String c() {
        if (TextUtils.isEmpty(this.b) == false) goto L5;
        b r0 = this.c;
        if (r0 == null) goto L13;
        String r1 = r0.a(this.a);
        if (r1 != null) goto L11;
        r1 = "";
    L11:
        this.b = r1;
    L13:
        return this.b;
    L5:
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public final boolean e() {
        return this.f;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L5;
        return true;
    L5:
        Class<?> r1 = getClass();
        if (r4 == null) goto L8;
        Class<?> r2 = r4.getClass();
    L10:
        if (Intrinsics.c(r1, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.resource.file.ResInfo");
        if (Intrinsics.c(this.a, ((e) r4).a) == true) goto L15;
        return false;
    L15:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    @Nullable
    public final b f() {
        return this.c;
    }

    public final long g() {
        return this.d;
    }

    @NotNull
    public final String h() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final void i(boolean r1) {
        this.f = r1;
    }

    @NotNull
    public String toString() {
        return "ResInfo(url='" + this.a + "', md5='" + this.b + "')";
    }
}
