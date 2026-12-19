package com.yy.hiyo.wallet.prop.gift.ui.diy.bean;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final a g = null;
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @Nullable
    private final List<String> e;

    @Nullable
    private final String f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final b a(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r15) {
            Intrinsics.checkNotNullParameter(r15, "result");
            com.yy.hiyo.wallet.base.revenue.prop.bean.c r16 = r15.e();
            List r0 = null;
            if (r16 == null) goto L5;
            String r17 = r16.N;
        L6:
            boolean r2 = true;
            if (TextUtils.isEmpty(r17) == false) goto L78;
        L19:
            c r18 = null;
        L20:
            if (r18 != null) goto L22;
        L77:
            return null;
        L22:
            if (d(r18.c()) == false) goto L76;
            int r1 = r18.c();
            String r6 = "";
            if (r1 != GetPropsPartsResult.PartType.BACKGROUND.getValue()) goto L36;
            if (TextUtils.isEmpty(r18.d()) == false) goto L29;
            m.d("DiyGiftResConfig", "res is empty!", new Object[0]);
            return null;
        L29:
            int r5 = r18.c();
            String r3 = r18.b();
            if (r3 == null) goto L33;
            r6 = r3;
        L33:
            String r7 = r18.d();
            Intrinsics.e(r7);
            return new b(r5, r6, r7, "", null, null);
        L36:
            if (r1 != GetPropsPartsResult.PartType.NEW_BACKGROUND.getValue()) goto L77;
            d r4 = e(r18.a());
            String r8 = r18.b();
            if (r8 != null) goto L40;
            String r9 = "";
        L41:
            if (r4 == null) goto L43;
            String r10 = r4.c();
        L44:
            if (r4 == null) goto L46;
            String r11 = r4.d();
        L47:
            if (r10 != null) goto L49;
        L52:
            boolean r12 = true;
        L53:
            if (r12 == true) goto L74;
            if (r11 != null) goto L56;
        L59:
            boolean r13 = true;
        L60:
            if (r13 == true) goto L74;
            String r14 = r4.b();
            if (r14 != null) goto L65;
        L68:
            if (r2 == true) goto L73;
            String r19 = r4.b();
            if (r19 == null) goto L73;
            r0 = h.J0(r19, new String[]{"#"}, false, 0, 6, null);
        L73:
            return new b(r18.c(), r9, r10, r11, r0, r4.a());
        L65:
            if (r14.length() == 0) goto L68;
            r2 = false;
            goto L68
        L56:
            if (r11.length() == 0) goto L59;
            r13 = false;
        L74:
            m.d("DiyGiftResConfig", "new res is empty!", new Object[0]);
            return null;
        L49:
            if (r10.length() == 0) goto L52;
            r12 = false;
            goto L53
        L46:
            r11 = null;
            goto L47
        L43:
            r10 = null;
            goto L44
        L40:
            r9 = r8;
            goto L41
        L76:
            m.d("DiyGiftResConfig", "Diy礼物，不兼容的类型：" + r18.c(), new Object[0]);
            goto L77
        L78:
            List r110 = com.yy.base.utils.json.a.i(r17, c.class);     // Catch: Exception -> L18
            if (r110 != null) goto L11;
        L14:
            boolean r20 = true;
        L15:
            if (r20 == true) goto L19;
            r18 = (c) r110.get(0);     // Catch: Exception -> L18
            goto L20
        L11:
            if (r110.isEmpty() == true) goto L14;
            r20 = false;
        L18:
            m.d("DiyGiftResConfig", "giftBroPropsPart2Config parseRes error!", new Object[0]);
            goto L19
        L5:
            r17 = null;
            goto L6
        }

        public final boolean b(int r2) {
            if (r2 != GetPropsPartsResult.PartType.UNKNOWN.getValue()) goto L5;
        L7:
            return false;
        L5:
            if (r2 == GetPropsPartsResult.PartType.BACKGROUND.getValue()) goto L7;
            return true;
        }

        public final boolean c(int r2) {
            if (r2 != GetPropsPartsResult.PartType.BACKGROUND.getValue()) goto L5;
            return true;
        L5:
            return false;
        }

        public final boolean d(int r2) {
            if (r2 != GetPropsPartsResult.PartType.BACKGROUND.getValue()) goto L5;
        L8:
            return true;
        L5:
            if (r2 == GetPropsPartsResult.PartType.NEW_BACKGROUND.getValue()) goto L8;
            return false;
        }

        @Nullable
        public final d e(@Nullable String r4) {
            if (TextUtils.isEmpty(r4) == false) goto L9;
            return null;
        L9:
            return (d) com.yy.base.utils.json.a.j(r4, d.class);
        L7:
            m.d("DiyGiftResConfig", "giftBroPropsPart2Config parseRes error!", new Object[0]);
            return null;
        }
    }

    static {
        g = new a(null);
    }

    public b(int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @Nullable List<String> r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r4, "svga");
        Intrinsics.checkNotNullParameter(r5, "video");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    @Nullable
    public final String a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @Nullable
    public final List<String> c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (this.a == r6.a) goto L12;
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
        if (Intrinsics.c(this.f, r6.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @NotNull
    public final String f() {
        return this.d;
    }

    public int hashCode() {
        int r0 = ((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        List<String> r1 = this.e;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.f;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return r4 + r2;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "DiyGiftResConfig(type=" + this.a + ", icon=" + this.b + ", svga=" + this.c + ", video=" + this.d + ", keys=" + this.e + ", color=" + this.f + ')';
    }
}
