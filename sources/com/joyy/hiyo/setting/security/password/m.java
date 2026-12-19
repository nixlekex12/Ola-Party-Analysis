package com.joyy.hiyo.setting.security.password;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    @SerializedName("password")
    @NotNull
    private final String a;

    @SerializedName("q_and_as")
    @NotNull
    private final String b;

    @NotNull
    private final transient String c;

    @SerializedName("sms_code")
    @NotNull
    private final String d;

    @SerializedName("open_source")
    private final int e;

    @SerializedName("open_key")
    @NotNull
    private final String f;

    @SerializedName("open_id")
    @NotNull
    private final String g;

    @SerializedName("access_token")
    @NotNull
    private final String h;

    @SerializedName("id_token")
    @NotNull
    private final String i;

    @SerializedName("nonce")
    @NotNull
    private final String j;

    @SerializedName("ts")
    @NotNull
    private final String k;

    public m(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, int r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull String r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r2, "password");
        Intrinsics.checkNotNullParameter(r3, "questions");
        Intrinsics.checkNotNullParameter(r4, "phoneNum");
        Intrinsics.checkNotNullParameter(r5, "smsCode");
        Intrinsics.checkNotNullParameter(r7, "openKey");
        Intrinsics.checkNotNullParameter(r8, "openId");
        Intrinsics.checkNotNullParameter(r9, "accessToken");
        Intrinsics.checkNotNullParameter(r10, "idToken");
        Intrinsics.checkNotNullParameter(r11, "nonce");
        Intrinsics.checkNotNullParameter(r12, "ts");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
    }

    public /* synthetic */ m(String r16, String r17, String r18, String r19, int r20, String r21, String r22, String r23, String r24, String r25, String r26, int r27, DefaultConstructorMarker r28) {
        if ((r27 & 4) == 0) goto L5;
        String r6 = "";
    L7:
        if ((r27 & 8) == 0) goto L9;
        String r7 = "";
    L10:
        boolean r3 = false;
        if ((r27 & 16) == 0) goto L13;
        int r8 = 0;
    L15:
        if ((r27 & 32) == 0) goto L17;
        String r9 = "";
    L19:
        if ((r27 & 64) == 0) goto L21;
        String r10 = "";
    L23:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L25;
        String r11 = "";
    L27:
        if ((r27 & 256) == 0) goto L29;
        String r12 = "";
    L31:
        if ((r27 & 512) == 0) goto L33;
        String r13 = String.valueOf(System.currentTimeMillis());
    L35:
        if ((r27 & Segment.SHARE_MINIMUM) != 0) goto L37;
        String r14 = r26;
    L44:
        this(r16, r17, r6, r7, r8, r9, r10, r11, r12, r13, r14);
        return;
    L37:
        if (r7.length() <= 0) goto L39;
        r3 = true;
    L39:
        if (r3 == false) goto L41;
        String r0 = com.yy.hiyo.http.b.c(r6, r7, null, 0, 12, null);
    L42:
        r14 = r0;
        goto L44
    L41:
        r0 = com.yy.hiyo.http.b.a(r10);
        goto L42
    L33:
        r13 = r25;
        goto L35
    L29:
        r12 = r24;
        goto L31
    L25:
        r11 = r23;
        goto L27
    L21:
        r10 = r22;
        goto L23
    L17:
        r9 = r21;
        goto L19
    L13:
        r8 = r20;
        goto L15
    L9:
        r7 = r19;
        goto L10
    L5:
        r6 = r18;
        goto L7
    }
}
