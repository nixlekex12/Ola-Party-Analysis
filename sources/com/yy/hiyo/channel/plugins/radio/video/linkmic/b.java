package com.yy.hiyo.channel.plugins.radio.video.linkmic;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.plugins.radio.sticker.StickerPresenter;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.hiyo.linkmic.base.c;
import com.yy.mediaservice.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private static final a b = null;

    @NotNull
    private final UserLinkMicPresenter a;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public b(@NotNull UserLinkMicPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.a = r2;
    }

    private final int a(com.yy.hiyo.linkmic.base.bean.b r6) {
        long r0 = com.yy.appbase.account.b.n();
        Long r2 = r6.e();
        if (r2 != null) goto L6;
    L8:
        long r1 = com.yy.appbase.account.b.n();
        Long r7 = r6.h();
        if (r7 != null) goto L12;
    L14:
        return 3;
    L12:
        if (r1 != r7.longValue()) goto L14;
        return 2;
    L6:
        if (r0 != r2.longValue()) goto L8;
        return 1;
    }

    private final void b(com.yy.hiyo.linkmic.base.bean.b r6) {
        int r1 = r6.i();
        x r0 = (x) ServiceManagerProxy.getService(x.class);
        if (r1 != 2) goto L8;
        if (r0 == null) goto L14;
        com.yy.mediaservice.room.a r7 = x.a.a(r0, r6.f(), false, 2, null);
        if (r7 == null) goto L15;
        long r2 = com.yy.hiyo.voice.base.c.j;
    L12:
        r7.setSceneId(r2);
        return;
    L15:
        return;
    L14:
        return;
    L8:
        if (r0 == null) goto L16;
        r7 = x.a.a(r0, r6.f(), false, 2, null);
        if (r7 == null) goto L17;
        r2 = com.yy.hiyo.voice.base.c.k;
        goto L12
    L17:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.linkmic.base.c
    public void R6(@NotNull com.yy.hiyo.linkmic.base.bean.b r7) {
        Intrinsics.checkNotNullParameter(r7, "info");
        l.c0(this.a.e(), 0, 0, 0);
        x r1 = (x) ServiceManagerProxy.getService(x.class);
        if (r1 == null) goto L7;
        com.yy.mediaservice.room.a r2 = x.a.a(r1, r7.f(), false, 2, null);
        if (r2 == null) goto L7;
        r2.setSceneId(com.yy.hiyo.voice.base.c.g);
    L7:
        this.a.R6(r7);
        if (((ChannelPageContext) this.a.getMvpContext()).Eb(StickerPresenter.class) == false) goto L11;
        ((StickerPresenter) this.a.getPresenter(StickerPresenter.class)).rf(0);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.linkmic.base.c
    public void V9(@NotNull com.yy.hiyo.linkmic.base.bean.b r7) {
        Intrinsics.checkNotNullParameter(r7, "info");
        int r1 = a(r7);
        String r2 = this.a.e();
        int r3 = r7.i();
        Long r4 = r7.g();
        if (r4 == null) goto L5;
        long r5 = r4.longValue();
    L6:
        l.c0(r2, r3, r5, r1);
        b(r7);
        this.a.V9(r7);
        if (((ChannelPageContext) this.a.getMvpContext()).Eb(StickerPresenter.class) == false) goto L10;
        ((StickerPresenter) this.a.getPresenter(StickerPresenter.class)).rf(8);
        return;
    L10:
        return;
    L5:
        r5 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.linkmic.base.c
    public void c2(@NotNull com.yy.hiyo.linkmic.base.bean.b r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        int r0 = a(r6);
        b(r6);
        String r1 = this.a.e();
        int r2 = r6.i();
        Long r3 = r6.g();
        if (r3 == null) goto L5;
        long r4 = r3.longValue();
    L6:
        l.c0(r1, r2, r4, r0);
        this.a.c2(r6);
        return;
    L5:
        r4 = 0;
        goto L6
    }
}
