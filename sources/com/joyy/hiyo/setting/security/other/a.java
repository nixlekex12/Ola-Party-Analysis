package com.joyy.hiyo.setting.security.other;

import com.yy.appbase.account.LoginTypeData;
import com.yy.socialplatformbase.c;
import com.yy.socialplatformbase.data.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.other.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0582a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoginTypeData.values().length];
            r0[LoginTypeData.FACEBOOK.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L19:
            r0[LoginTypeData.GOOGLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L27:
            r0[LoginTypeData.TIKTOK.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L21:
            r0[LoginTypeData.ZALO.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[LoginTypeData.LINE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L17:
            r0[LoginTypeData.SNAPCHAT.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L9:
            a = r0;
        }
    }

    public static final /* synthetic */ com.yy.socialplatformbase.a a(LoginTypeData r0) {
        return b(r0);
    }

    private static final com.yy.socialplatformbase.a b(LoginTypeData r1) {
        com.yy.socialplatformbase.a r2 = c.c().d(c(r1));
        Intrinsics.checkNotNullExpressionValue(r2, "getInstance().getPlatform(platformId)");
        return r2;
    }

    private static final int c(LoginTypeData r1) {
        switch(C0582a.a[r1.ordinal()]) {
            case 1: goto L10;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        return -1;
    L5:
        return 14;
    L6:
        return 7;
    L7:
        return 9;
    L8:
        return 31;
    L9:
        return 6;
    L10:
        return 5;
    }

    @NotNull
    public static final String d(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return "AuthorizedData{, isClientAuthorize=" + r2.g + ",, errorTime=" + r2.h + ",, userId='" + r2.a + ",}";
    }
}
