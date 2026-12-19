package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.ActDetail;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends c {

    @NotNull
    private final String A;
    private final int B;

    @NotNull
    private final CharSequence C;

    @NotNull
    private final String D;

    @NotNull
    private final String E;

    @NotNull
    private final ActDetail F;

    @NotNull
    private final String G;

    @NotNull
    private final String H;

    @NotNull
    private final String z;

    public p(@NotNull String r3, @NotNull String r4, int r5, @NotNull CharSequence r6, @NotNull String r7, @NotNull String r8, @NotNull ActDetail r9, @NotNull String r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r3, "cover");
        Intrinsics.checkNotNullParameter(r4, "theme");
        Intrinsics.checkNotNullParameter(r6, "status");
        Intrinsics.checkNotNullParameter(r7, "title");
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "detail");
        Intrinsics.checkNotNullParameter(r10, "leftLabelIcon");
        Intrinsics.checkNotNullParameter(r11, "rightLabelIcon");
        String r0 = r9.act_info.act_id;
        Intrinsics.checkNotNullExpressionValue(r0, "detail.act_info.act_id");
        super(r0, r9);
        this.z = r3;
        this.A = r4;
        this.B = r5;
        this.C = r6;
        this.D = r7;
        this.E = r8;
        this.F = r9;
        this.G = r10;
        this.H = r11;
    }

    public /* synthetic */ p(String r14, String r15, int r16, CharSequence r17, String r18, String r19, ActDetail r20, String r21, String r22, int r23, DefaultConstructorMarker r24) {
        if ((r23 & TJ.FLAG_FORCESSE3) == 0) goto L5;
        String r11 = "";
    L7:
        if ((r23 & 256) == 0) goto L9;
        String r12 = "";
    L10:
        this(r14, r15, r16, r17, r18, r19, r20, r11, r12);
        return;
    L9:
        r12 = r22;
        goto L10
    L5:
        r11 = r21;
        goto L7
    }

    @NotNull
    public final String I() {
        return this.z;
    }

    @NotNull
    public final ActDetail J() {
        return this.F;
    }

    @NotNull
    public final String K() {
        return this.G;
    }

    public final int L() {
        return this.B;
    }

    @NotNull
    public final CharSequence M() {
        return this.C;
    }

    @NotNull
    public final String N() {
        return this.A;
    }

    @NotNull
    public final String O() {
        return this.D;
    }
}
