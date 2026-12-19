package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.ActDetail;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends c {

    @NotNull
    private final String A;

    @NotNull
    private final String B;

    @NotNull
    private final String C;

    @NotNull
    private final ActDetail D;

    @NotNull
    private final String E;

    @NotNull
    private final String F;
    private boolean G;

    @NotNull
    private final String z;

    public n(@NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull ActDetail r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r3, "cover");
        Intrinsics.checkNotNullParameter(r4, "theme");
        Intrinsics.checkNotNullParameter(r5, "title");
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r7, "detail");
        Intrinsics.checkNotNullParameter(r8, "leftLabelIcon");
        Intrinsics.checkNotNullParameter(r9, "rightLabelIcon");
        String r0 = r7.act_info.act_id;
        Intrinsics.checkNotNullExpressionValue(r0, "detail.act_info.act_id");
        super(r0, r7);
        this.z = r3;
        this.A = r4;
        this.B = r5;
        this.C = r6;
        this.D = r7;
        this.E = r8;
        this.F = r9;
        Boolean r10 = r7.is_uid_booked;
        Intrinsics.checkNotNullExpressionValue(r10, "detail.is_uid_booked");
        this.G = r10.booleanValue();
    }

    public /* synthetic */ n(String r11, String r12, String r13, String r14, ActDetail r15, String r16, String r17, int r18, DefaultConstructorMarker r19) {
        if ((r18 & 32) == 0) goto L5;
        String r8 = "";
    L7:
        if ((r18 & 64) == 0) goto L9;
        String r9 = "";
    L10:
        this(r11, r12, r13, r14, r15, r8, r9);
        return;
    L9:
        r9 = r17;
        goto L10
    L5:
        r8 = r16;
        goto L7
    }

    @NotNull
    public final String I() {
        return this.z;
    }

    @NotNull
    public final ActDetail J() {
        return this.D;
    }

    @NotNull
    public final String K() {
        return this.E;
    }

    @NotNull
    public final String L() {
        return this.A;
    }

    @NotNull
    public final String M() {
        return this.B;
    }

    public final boolean N() {
        return this.G;
    }

    public final void O(boolean r1) {
        this.G = r1;
    }
}
