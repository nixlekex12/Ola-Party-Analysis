package com.yy.hiyo.voice.base.mediav1.bean;

import com.yy.hiyo.voice.base.bean.VideoCodecType;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.wath.bean.LineStreamInfo;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends c {

    @Nullable
    private final Object g;

    public a(@NotNull StreamType r10, @NotNull StreamSubType r11, @NotNull String r12, @Nullable Object r13, @NotNull String r14, @NotNull ServiceProvider r15, @VideoCodecType @NotNull String r16) {
        Intrinsics.checkNotNullParameter(r10, "type");
        Intrinsics.checkNotNullParameter(r11, "subType");
        Intrinsics.checkNotNullParameter(r12, "uid");
        Intrinsics.checkNotNullParameter(r14, "codeRate");
        Intrinsics.checkNotNullParameter(r15, "provider");
        Intrinsics.checkNotNullParameter(r16, "videoCodec");
        super(r10, r12, r14, r11, r15, r16, null);
        this.g = r13;
    }

    @Override // com.yy.hiyo.voice.base.mediav1.bean.c
    public boolean equals(@Nullable Object r5) {
        if ((r5 instanceof a) == true) goto L5;
        return false;
    L5:
        a r2 = (a) r5;
        if (Intrinsics.c(e(), r2.e()) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.g, r2.g) == true) goto L12;
        return false;
    L12:
        return super.equals(r5);
    }

    @Nullable
    public final Object g() {
        return this.g;
    }

    @Override // com.yy.hiyo.voice.base.mediav1.bean.c
    @NotNull
    public String toString() {
        Object r0 = this.g;
        Intrinsics.f(r0, "null cannot be cast to non-null type tv.athena.live.api.wath.bean.LineStreamInfo");
        LineStreamInfo r1 = (LineStreamInfo) r0;
        return "CdnStreamInfo(uid='" + r1.getJoinUids() + "', codeRate='" + a() + "', subType='" + c() + "', provider=" + b() + "), size=" + r1.getVideoWidth() + 'x' + r1.getVideoHeight() + ",videoCodec=" + f() + " \n url=" + ((String) r.k0(r1.getStreamUrls(), 0));
    }
}
