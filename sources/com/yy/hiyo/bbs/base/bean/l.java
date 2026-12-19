package com.yy.hiyo.bbs.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements o {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final UserInfoKS c;

    @NotNull
    private final String d;
    private final long e;

    @NotNull
    private final String f;
    private final boolean g;
    private final boolean h;

    public l(@NotNull String r2, @NotNull String r3, @NotNull UserInfoKS r4, @NotNull String r5, long r6, @NotNull String r8, boolean r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "roomCover");
        Intrinsics.checkNotNullParameter(r4, "user");
        Intrinsics.checkNotNullParameter(r5, "reason");
        Intrinsics.checkNotNullParameter(r8, "token");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r9;
        this.h = r10;
    }

    public /* synthetic */ l(String r14, String r15, UserInfoKS r16, String r17, long r18, String r20, boolean r21, boolean r22, int r23, DefaultConstructorMarker r24) {
        if ((r23 & 64) == 0) goto L5;
        boolean r11 = false;
    L7:
        if ((r23 & TJ.FLAG_FORCESSE3) == 0) goto L9;
        boolean r12 = false;
    L10:
        this(r14, r15, r16, r17, r18, r20, r11, r12);
        return;
    L9:
        r12 = r22;
        goto L10
    L5:
        r11 = r21;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    @NotNull
    public UserInfoKS a() {
        return this.c;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    public boolean b() {
        return this.h;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    public boolean c() {
        return this.g;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    @NotNull
    public String getReason() {
        return this.d;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    @NotNull
    public String getToken() {
        return this.f;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    public long getType() {
        return this.e;
    }
}
