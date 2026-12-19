package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class xc {

    @SerializedName("big_emoji")
    @Nullable
    private final yc a;

    @SerializedName("bottom_tab_click")
    @Nullable
    private final yc b;

    @SerializedName("pk_game_result")
    @Nullable
    private final yc c;

    @SerializedName("ad_gift_decs")
    @Nullable
    private final yc d;

    @SerializedName("exit_video_channel_config")
    @Nullable
    private final yc e;

    @SerializedName("exit_voice_channel_config")
    @Nullable
    private final yc f;

    @SerializedName("swipe_channel_config")
    @Nullable
    private final yc g;

    @Nullable
    public final yc a() {
        return this.d;
    }

    @Nullable
    public final yc b() {
        return this.a;
    }

    @Nullable
    public final yc c() {
        return this.b;
    }

    @Nullable
    public final yc d() {
        return this.e;
    }

    @Nullable
    public final yc e() {
        return this.f;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof xc) == true) goto L8;
        return false;
    L8:
        xc r6 = (xc) r5;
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
        if (Intrinsics.c(this.f, r6.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    @Nullable
    public final yc f() {
        return this.c;
    }

    @Nullable
    public final yc g() {
        return this.g;
    }

    public int hashCode() {
        yc r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        yc r4 = this.b;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        yc r7 = this.c;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 + r8) * 31;
        yc r10 = this.d;
        if (r10 != null) goto L17;
        int r11 = 0;
    L18:
        int r12 = (r9 + r11) * 31;
        yc r13 = this.e;
        if (r13 != null) goto L21;
        int r14 = 0;
    L22:
        int r15 = (r12 + r14) * 31;
        yc r16 = this.f;
        if (r16 != null) goto L25;
        int r17 = 0;
    L26:
        int r18 = (r15 + r17) * 31;
        yc r19 = this.g;
        if (r19 == null) goto L31;
        r1 = r19.hashCode();
    L31:
        return r18 + r1;
    L25:
        r17 = r16.hashCode();
        goto L26
    L21:
        r14 = r13.hashCode();
        goto L22
    L17:
        r11 = r10.hashCode();
        goto L18
    L13:
        r8 = r7.hashCode();
        goto L14
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "V3AdConfigData(bigEmoji=" + this.a + ", bottomTab=" + this.b + ", pkGameResult=" + this.c + ", adGift=" + this.d + ", exitVideoChannelConfig=" + this.e + ", exitVoiceChannelConfig=" + this.f + ", swipeChannelConfig=" + this.g + ')';
    }
}
