package com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.d1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final C2100a c = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a$a, reason: collision with other inner class name */
    public static final class C2100a {
        private C2100a() {
        }

        public /* synthetic */ C2100a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "act");
            String r1 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(r1, "randomUUID().toString()");
            return new a(r4, r1, null);
        }
    }

    static {
        c = new C2100a(null);
    }

    private a(String r4, String r5) {
        this.a = r5;
        String r6 = String.format(Locale.ENGLISH, "log_%s", Arrays.copyOf(new Object[]{r4}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "format(locale, this, *args)");
        this.b = r6;
    }

    public /* synthetic */ a(String r1, String r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final a a(@NotNull String r1) {
        return c.a(r1);
    }

    public static /* synthetic */ void d(a r9, String r10, String r11, Throwable r12, int r13, int r14, int r15, int r16, int r17, Object r18) {
        if ((r17 & 4) == 0) goto L5;
        Throwable r4 = null;
    L7:
        if ((r17 & 8) == 0) goto L9;
        int r5 = 0;
    L11:
        if ((r17 & 16) == 0) goto L13;
        int r6 = 0;
    L15:
        if ((r17 & 32) == 0) goto L17;
        int r7 = 0;
    L19:
        if ((r17 & 64) == 0) goto L21;
        int r8 = 0;
    L22:
        r9.c(r10, r11, r4, r5, r6, r7, r8);
        return;
    L21:
        r8 = r16;
        goto L22
    L17:
        r7 = r15;
        goto L19
    L13:
        r6 = r14;
        goto L15
    L9:
        r5 = r13;
        goto L11
    L5:
        r4 = r12;
        goto L7
    }

    public static /* synthetic */ void h(a r9, String r10, String r11, int r12, int r13, int r14, int r15, int r16, Object r17) {
        if ((r16 & 4) == 0) goto L5;
        int r5 = 0;
    L7:
        if ((r16 & 8) == 0) goto L9;
        int r6 = 0;
    L11:
        if ((r16 & 16) == 0) goto L13;
        int r7 = 0;
    L15:
        if ((r16 & 32) == 0) goto L17;
        int r8 = 0;
    L18:
        r9.g(r10, r11, r5, r6, r7, r8);
        return;
    L17:
        r8 = r15;
        goto L18
    L13:
        r7 = r14;
        goto L15
    L9:
        r6 = r13;
        goto L11
    L5:
        r5 = r12;
        goto L7
    }

    private final void i(int r3, String r4, String r5, Throwable r6, int r7, int r8, int r9, int r10) {
        if (d1.g("key_log_upload", false) == true) goto L5;
        return;
    L5:
        if (r6 == null) goto L10;
        String r11 = r5 + '\n' + r6;
        if (r11 == null) goto L10;
        r5 = r11;
    L10:
        StatisContent r12 = new StatisContent();
        r12.h("act", "hagoperf");
        r12.h("perftype", this.b);
        r12.f("ifield", r3);
        r12.f("ifieldtwo", r7);
        r12.f("ifieldthree", r8);
        r12.f("ifieldfour", r9);
        r12.f("ifieldfive", r10);
        r12.h("sfield", this.a);
        r12.h("sfieldtwo", r4);
        r12.g("sfieldthree", System.currentTimeMillis());
        r12.h("sfieldfour", r5);
        i.M(r12);
    }

    @JvmOverloads
    public final void b(@NotNull String r12, @NotNull String r13, @Nullable Throwable r14, int r15) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.MessageBody.MSG);
        d(this, r12, r13, r14, r15, 0, 0, 0, 112, null);
    }

    @JvmOverloads
    public final void c(@NotNull String r11, @NotNull String r12, @Nullable Throwable r13, int r14, int r15, int r16, int r17) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.MessageBody.MSG);
        i(20, r11, r12, r13, r14, r15, r16, r17);
    }

    @JvmOverloads
    public final void e(@NotNull String r11, @NotNull String r12, int r13) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.MessageBody.MSG);
        h(this, r11, r12, r13, 0, 0, 0, 56, null);
    }

    @JvmOverloads
    public final void f(@NotNull String r11, @NotNull String r12, int r13, int r14) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.MessageBody.MSG);
        h(this, r11, r12, r13, r14, 0, 0, 48, null);
    }

    @JvmOverloads
    public final void g(@NotNull String r11, @NotNull String r12, int r13, int r14, int r15, int r16) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.MessageBody.MSG);
        i(1, r11, r12, null, r13, r14, r15, r16);
    }
}
