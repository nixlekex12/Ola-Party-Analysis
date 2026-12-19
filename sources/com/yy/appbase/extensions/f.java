package com.yy.appbase.extensions;

import biz.AccountSource;
import biz.EUserType;
import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public static final boolean a(@Nullable UserInfoKS r3) {
        if (com.yy.base.env.a.e() == false) goto L5;
        return false;
    L5:
        if (r3 != null) goto L8;
        return false;
    L8:
        if (f(r3) == false) goto L35;
        String r0 = r3.avatar3d;
        if (r0 != null) goto L12;
    L15:
        boolean r1 = true;
    L16:
        if (r1 == true) goto L36;
        String r2 = r3.scene;
        if (r2 != null) goto L20;
    L23:
        boolean r4 = true;
    L24:
        if (r4 == false) goto L33;
        String r5 = r3.shot3d;
        if (r5 != null) goto L28;
    L31:
        boolean r6 = true;
    L32:
        if (r6 == false) goto L33;
        return false;
    L28:
        if (kotlin.text.h.C(r5) == true) goto L31;
        r6 = false;
    L33:
        return true;
    L20:
        if (kotlin.text.h.C(r2) == true) goto L23;
        r4 = false;
        goto L24
    L36:
        return false;
    L12:
        if (kotlin.text.h.C(r0) == true) goto L15;
        r1 = false;
        goto L16
    L35:
        return false;
    }

    public static final boolean b(@Nullable UserInfoKS r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        if (r2.userType != EUserType.USER_AI_CHAT.getValue()) goto L9;
        return true;
    L9:
        return false;
    }

    public static final boolean c(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (((r4.flatBit >> 16) & 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean d(@Nullable UserInfoKS r2) {
        if (r2 == null) goto L11;
        Integer r3 = r2.regSource;
        int r1 = AccountSource.ACCOUNT_SOURCE_MT.getValue();
        if (r3 != null) goto L8;
        return false;
    L8:
        if (r3.intValue() != r1) goto L12;
        return true;
    L12:
        return false;
    L11:
        return false;
    }

    public static final boolean e(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (((r4.flatBit >> 15) & 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean f(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (com.yy.base.env.a.e() == false) goto L5;
    L7:
        return false;
    L5:
        if (((r4.flatBit >> 8) & 1) != 1) goto L7;
        return true;
    }

    public static final boolean g(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (com.yy.base.env.a.e() == false) goto L5;
    L7:
        return false;
    L5:
        if (((r4.flatBit >> 12) & 1) != 1) goto L7;
        return true;
    }

    public static final boolean h(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (com.yy.base.env.a.e() == false) goto L5;
    L7:
        return false;
    L5:
        if (((r4.flatBit >> 10) & 1) != 1) goto L7;
        return true;
    }

    public static final boolean i(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (com.yy.base.env.a.e() == false) goto L5;
    L7:
        return false;
    L5:
        if (((r4.flatBit >> 11) & 1) != 1) goto L7;
        return true;
    }

    public static final boolean j(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (com.yy.base.env.a.e() == false) goto L5;
    L7:
        return false;
    L5:
        if (((r4.flatBit >> 9) & 1) != 1) goto L7;
        return true;
    }

    public static final boolean k(@NotNull UserInfoKS r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        if (b(r9) == false) goto L6;
        return false;
    L6:
        if (r10 == false) goto L11;
        if (((r9.flatBit >> 7) & 1) != 1) goto L16;
    L9:
        return true;
    L16:
        return false;
    L11:
        if (r9.uid != com.yy.appbase.account.b.n()) goto L14;
        return false;
    L14:
        if (((r9.flatBit >> 7) & 1) == 1) goto L9;
        return false;
    }

    public static /* synthetic */ boolean l(UserInfoKS r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return k(r0, r1);
    }

    public static final boolean m(@NotNull UserInfoKS r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        if (r10 == false) goto L8;
        if (((r9.flatBit >> 6) & 1) == 1) goto L14;
    L9:
        return false;
    L14:
        return true;
    L8:
        if (r9.uid == com.yy.appbase.account.b.n()) goto L9;
        if (((r9.flatBit >> 6) & 1) != 1) goto L9;
        return true;
    }

    public static /* synthetic */ boolean n(UserInfoKS r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return m(r0, r1);
    }
}
