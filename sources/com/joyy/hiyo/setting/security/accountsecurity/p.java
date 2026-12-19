package com.joyy.hiyo.setting.security.accountsecurity;

import android.graphics.drawable.Drawable;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.account.LoginTypeData;
import com.yy.hiyo.login.security.setting.BindItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    @SerializedName("open_source")
    private final int a;

    @SerializedName("id")
    @NotNull
    private final String b;

    @SerializedName("name")
    @NotNull
    private final String c;

    @SerializedName("country_code")
    @NotNull
    private final String d;

    public p() {
        this(0, null, null, null, 15, null);
    }

    public p(int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "openId");
        Intrinsics.checkNotNullParameter(r4, "userName");
        Intrinsics.checkNotNullParameter(r5, "countryCode");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ p(int r2, String r3, String r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = "";
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = "";
    L14:
        this(r2, r3, r4, r5);
    }

    @NotNull
    public final BindItem a() {
        int r0 = this.a;
        if (r0 != 1) goto L5;
    L25:
        LoginTypeData r1 = LoginTypeData.LINE;
    L26:
        String r4 = this.b;
        String r5 = this.c;
        Drawable r6 = AccountSecurityServiceKt.f(r1);
        String r7 = AccountSecurityServiceKt.i(r1);
        Intrinsics.checkNotNullExpressionValue(r7, "type.getTitle()");
        BindItem r14 = new BindItem(r1, r4, r5, r6, r7, null, null, AccountSecurityServiceKt.h(r1), AccountSecurityServiceKt.g(r1), 96, null);
        r14.setBound(true);
        if (r1 != LoginTypeData.PHONE) goto L29;
        r14.setCountryCode(this.d);
        r14.setPhoneNum(kotlin.text.h.y0(this.b, this.d));
    L29:
        return r14;
    L5:
        if (r0 != 9) goto L7;
        r1 = LoginTypeData.ZALO;
        goto L26
    L7:
        if (r0 != 14) goto L9;
        r1 = LoginTypeData.SNAPCHAT;
        goto L26
    L9:
        if (r0 != 21) goto L11;
        r1 = LoginTypeData.PHONE;
        goto L26
    L11:
        if (r0 != 31) goto L13;
        r1 = LoginTypeData.TIKTOK;
        goto L26
    L13:
        if (r0 != 5) goto L15;
        r1 = LoginTypeData.FACEBOOK;
        goto L26
    L15:
        if (r0 != 6) goto L17;
        r1 = LoginTypeData.GOOGLE;
        goto L26
    L17:
        if (r0 == 7) goto L25;
        com.yy.base.logger.m.e("BindsRes", new RuntimeException("invalid item: " + this));
        r1 = LoginTypeData.INVALID;
        goto L26
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof p) == true) goto L8;
        return false;
    L8:
        p r6 = (p) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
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

    public int hashCode() {
        return (((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "Item(openSource=" + this.a + ", openId=" + this.b + ", userName=" + this.c + ", countryCode=" + this.d + ')';
    }
}
