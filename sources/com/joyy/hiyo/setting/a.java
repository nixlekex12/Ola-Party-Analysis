package com.joyy.hiyo.setting;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.account.LoginTypeData;
import com.yy.hiyo.login.security.setting.BindItem;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: com.joyy.hiyo.setting.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0569a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoginTypeData.values().length];
            r0[LoginTypeData.FACEBOOK.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[LoginTypeData.GOOGLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[LoginTypeData.TIKTOK.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final void a(@NotNull String r2, @NotNull Pair<String, String>... r3) {
        Intrinsics.checkNotNullParameter(r2, "functionId");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", r2).p("uid", String.valueOf(com.yy.appbase.account.b.n())).q(j0.y(r3)));
    }

    public static /* synthetic */ void b(String r0, Pair[] r1, int r2, Object r3) {
        if ((r2 & 2) == 0) goto L5;
        r1 = new Pair[0];
    L5:
        a(r0, r1);
    }

    public static final void c(@NotNull BindItem r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        String r2 = "0";
        if (r5.getType() != LoginTypeData.PHONE) goto L9;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("phone_mgt_click");
        if (r5.isBound() == true) goto L8;
        r2 = "1";
    L8:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("phone_bind_state", r2);
        String r1 = "obtain()\n            .ev…ta.isBound) \"0\" else \"1\")";
    L14:
        Intrinsics.checkNotNullExpressionValue(r6, r1);
        com.yy.appbase.extensions.e.b(r6);
        return;
    L9:
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20023769").e("thirdparty_click");
        if (r5.isBound() == true) goto L13;
        r2 = "1";
    L13:
        r6 = r3.p("thirdparty_bind_state", r2).p("thirdparty_type", d(r5.getType()));
        r1 = "obtain()\n            .ev….toHiidoThirdpartyType())";
        goto L14
    }

    @NotNull
    public static final String d(@NotNull LoginTypeData r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        int r2 = C0569a.a[r1.ordinal()];
        if (r2 != 1) goto L5;
        return "0";
    L5:
        if (r2 != 2) goto L7;
        return "1";
    L7:
        if (r2 == 3) goto L9;
        return "";
    L9:
        return "2";
    }
}
