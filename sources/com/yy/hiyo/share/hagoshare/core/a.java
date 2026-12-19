package com.yy.hiyo.share.hagoshare.core;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.n1;
import com.yy.hiyo.channel.base.bean.o1;
import com.yy.hiyo.channel.base.bean.r1;
import com.yy.hiyo.channel.base.bean.s1;
import com.yy.hiyo.channel.base.bean.t1;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.im.base.k;
import com.yy.hiyo.share.hagoshare.data.BbsCardData;
import com.yy.hiyo.share.hagoshare.data.BigCardData;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.hiyo.share.hagoshare.data.ImageCardData;
import com.yy.hiyo.share.hagoshare.data.SmallCardData;
import com.yy.hiyo.share.hagoshare.data.TextCardData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements b {

    /* JADX INFO: renamed from: com.yy.hiyo.share.hagoshare.core.a$a, reason: collision with other inner class name */
    public static final class C2327a implements k.c {
        final /* synthetic */ com.yy.hiyo.channel.base.bean.d a;
        final /* synthetic */ String b;

        C2327a(com.yy.hiyo.channel.base.bean.d r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void a(@Nullable String r1, int r2, @Nullable Exception r3) {
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void b(@Nullable String r3, @Nullable String r4) {
            com.yy.hiyo.channel.base.bean.d r5 = this.a;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r5.n(r4);
            ((l) ServiceManagerProxy.c().U(l.class)).tm(this.b).u3().C8(this.a, this.b, true);
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void c(@Nullable String r1, int r2, int r3) {
            r1 r4 = (r1) this.a;
            r4.z(r2);
            r4.y(r3);
        }
    }

    public a() {
    }

    @Override // com.yy.hiyo.share.hagoshare.core.b
    public void a(@NotNull CardData r7) {
        Intrinsics.checkNotNullParameter(r7, "shareData");
        String r0 = r7.getToChannelId();
        if (r0.length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        return;
    L9:
        if ((r7 instanceof ImageCardData) == false) goto L13;
        r1 r2 = new r1();
        r2.n(((ImageCardData) r7).getImage());
        com.yy.hiyo.channel.base.bean.d r3 = r2;
    L11:
        r3.q(1);
        r3.o(r7.getInput());
        com.yy.hiyo.channel.base.bean.d r4 = r3;
    L35:
        if ((r4 instanceof r1) == false) goto L37;
        new k().a(r4.c(), new C2327a(r4, r0));
        return;
    L37:
        ((l) ServiceManagerProxy.c().U(l.class)).tm(r0).u3().C8(r4, r0, true);
        return;
    L13:
        if ((r7 instanceof TextCardData) == false) goto L17;
        s1 r5 = new s1();
        String r6 = ((TextCardData) r7).getContent();
        s1 r8 = r5;
    L15:
        r8.l(r6);
        r3 = r8;
        goto L11
    L17:
        if ((r7 instanceof BigCardData) == false) goto L20;
        o1 r9 = new o1();
        r9.s(r7.getSource());
        r9.v(r7.getType());
        r9.m(r7.getId());
        BigCardData r10 = (BigCardData) r7;
        r9.u(r10.getTitle());
        r9.t(r10.getSubTitle());
        r9.l(r10.getContent());
        r9.n(r10.getImage());
        r9.p(r10.getJumpUrl());
        r9.y(r10.getButtonText());
        r9.z(r10.getShowButton());
        r3 = r9;
        goto L11
    L20:
        if ((r7 instanceof SmallCardData) == false) goto L27;
        t1 r11 = new t1();
        r11.s(r7.getSource());
        r11.v(r7.getType());
        r11.m(r7.getId());
        SmallCardData r12 = (SmallCardData) r7;
        r11.u(r12.getTitle());
        r11.t(r12.getSubTitle());
        r11.l(r12.getContent());
        r11.n(r12.getImage());
        r11.p(r12.getJumpUrl());
        r11.q(1);
        r11.o(r7.getInput());
        r11.y(r12.getPluginId());
        if (Intrinsics.c(r7.getType(), "voice_channel") == false) goto L24;
        boolean r13 = true;
    L25:
        r11.x(r13);
        r11.r(r7.getSmallUrl());
        r4 = r11;
        goto L35
    L24:
        r13 = r12.isCircleIcon();
        goto L25
    L27:
        if ((r7 instanceof BbsCardData) == false) goto L33;
        n1 r14 = new n1();
        r14.s(r7.getSource());
        r14.v(r7.getType());
        r14.m(r7.getId());
        BbsCardData r15 = (BbsCardData) r7;
        r14.u(r15.getTitle());
        r14.t(r15.getSubTitle());
        r14.l(r15.getContent());
        r14.n(r15.getImage());
        r14.p(r15.getJumpUrl());
        r14.q(1);
        r14.o(r7.getInput());
        r14.B(r15.getPluginId());
        if (Intrinsics.c(r7.getType(), "voice_channel") == false) goto L31;
        boolean r16 = true;
    L32:
        r14.z(r16);
        r14.r(r7.getSmallUrl());
        r14.A(r15.getExtra());
        r14.C(r15.getReverse());
        r4 = r14;
        goto L35
    L31:
        r16 = r15.isCircleIcon();
        goto L32
    L33:
        r6 = "";
        r8 = new s1();
        goto L15
    L5:
        r1 = false;
        goto L6
    }
}
