package com.yy.im.chatim.adapter;

import android.graphics.BitmapFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.image.compress.h;
import com.yy.base.utils.p1;
import com.yy.hiyo.im.base.MsgContentCreator;
import com.yy.hiyo.im.base.k;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.base.s;
import com.yy.im.MsgProtocolHelper;
import ikxd.msg.IM;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends AbsMsgAdapter {

    @NotNull
    public static final a d = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements h {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ m c;
        final /* synthetic */ ImMessageDBBean d;
        final /* synthetic */ d e;
        final /* synthetic */ com.yy.hiyo.im.base.d<s> f;

        public static final class a implements k.c {
            final /* synthetic */ m a;
            final /* synthetic */ ImMessageDBBean b;
            final /* synthetic */ d c;
            final /* synthetic */ com.yy.hiyo.im.base.d<s> d;

            a(m r1, ImMessageDBBean r2, d r3, com.yy.hiyo.im.base.d<s> r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.yy.hiyo.im.base.k.c
            public void a(@NotNull String r2, int r3, @NotNull Exception r4) {
                Intrinsics.checkNotNullParameter(r2, "path");
                Intrinsics.checkNotNullParameter(r4, "exception");
                com.yy.base.logger.m.l("ImageSendAdapter", "sendImageMsg onUploadFail errorCode=%d, exception=%s", new Object[]{Integer.valueOf(r3), r4.toString()});
                this.c.i(this.b, 1);
            }

            @Override // com.yy.hiyo.im.base.k.c
            public void b(@NotNull String r10, @NotNull String r11) {
                Intrinsics.checkNotNullParameter(r10, "path");
                Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
                com.yy.base.logger.m.l("ImageSendAdapter", "sendImageMsg onImageUploadSuccess", new Object[0]);
                if (this.a == null) goto L19;
                ImMessageDBBean r0 = this.b;
                if (r0 == null) goto L8;
                r0.setContent(r11);
            L8:
                String r1 = (String) this.a.a("pushStr");
                Integer r2 = (Integer) this.a.a("emojiType");
                com.yy.hiyo.im.h r7 = (com.yy.hiyo.im.h) this.a.a("postData");
                MsgContentCreator r3 = MsgContentCreator.Instance;
                if (r1 != null) goto L11;
                r1 = "";
            L11:
                String r5 = r1;
                int r6 = CommonExtensionsKt.o(r2);
                ImMessageDBBean r4 = this.b;
                if (r4 != null) goto L14;
            L16:
                boolean r8 = false;
            L17:
                String r12 = r3.initMsgImageContent(r11, r5, r6, r7, r8);
                Intrinsics.checkNotNullExpressionValue(r12, "Instance.initMsgImageCon…sgBean.fromDiscoveryPage)");
                m.b r13 = m.o().r(r12).z(this.a.j()).w(this.a.h()).u(this.a.f()).q(this.a.c()).s(this.a.e()).v(this.a.g());
                IM r14 = MsgProtocolHelper.Instance.initMsgReq(r13.o());
                d r15 = this.c;
                Intrinsics.checkNotNullExpressionValue(r14, "messageBytes");
                r15.h(r14, this.a, this.b, this.d);
                return;
            L14:
                if (r4.getFromDiscoveryPage() == false) goto L16;
                r8 = true;
                goto L17
            }

            @Override // com.yy.hiyo.im.base.k.c
            public void c(@NotNull String r1, int r2, int r3) {
                Intrinsics.checkNotNullParameter(r1, "path");
            }
        }

        b(int r1, int r2, m r3, ImMessageDBBean r4, d r5, com.yy.hiyo.im.base.d<s> r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.yy.base.image.compress.h
        public void a(@NotNull File r7) {
            Intrinsics.checkNotNullParameter(r7, "file");
            com.yy.base.logger.m.l("ImageSendAdapter", "sendImageMsg compress onSuccess", new Object[0]);
            new k().b(r7.getAbsolutePath(), new a(this.c, this.d, this.e, this.f), this.a, this.b);
        }

        @Override // com.yy.base.image.compress.h
        public void b(@NotNull CopyOnWriteArrayList<com.yy.base.image.compress.a> r2) {
            Intrinsics.checkNotNullParameter(r2, "photos");
        }

        @Override // com.yy.base.image.compress.h
        public void onError(@NotNull Throwable r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            com.yy.base.logger.m.l("ImageSendAdapter", "sendImageMsg compress onError %s", new Object[]{r3.toString()});
        }

        @Override // com.yy.base.image.compress.h
        public void onStart() {
            com.yy.base.logger.m.l("ImageSendAdapter", "sendImageMsg compress onStart", new Object[0]);
        }
    }

    static {
        d = new a(null);
    }

    public d(@NotNull com.yy.im.chatim.e r2, @NotNull List<com.yy.hiyo.im.base.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "msgModel");
        Intrinsics.checkNotNullParameter(r3, "listeners");
        super(r2, r3);
    }

    @Override // com.yy.im.chatim.adapter.AbsMsgAdapter, com.yy.im.chatim.inter.b
    public void c(@Nullable m r11, @Nullable ImMessageDBBean r12, @Nullable com.yy.hiyo.im.base.d<s> r13) {
        String r0 = null;
        if (r12 == null) goto L5;
        String r1 = r12.getContent();
    L7:
        if (p1.E(r1) == false) goto L27;
        com.yy.base.logger.m.l("ImageSendAdapter", "sendImageMsg remoteUrl null", new Object[0]);
        BitmapFactory.Options r2 = new BitmapFactory.Options();
        r2.inJustDecodeBounds = true;
        if (r12 == null) goto L11;
        String r3 = r12.getReserve2();
    L12:
        com.yy.base.memoryrecycle.b.j(r3, r2);
        int r4 = r2.outWidth;
        int r5 = r2.outHeight;
        if (r4 <= 0) goto L17;
        if (r5 <= 0) goto L17;
        StringBuilder r6 = new StringBuilder();
        r6.append(r4);
        r6.append(':');
        r6.append(r5);
        String r7 = r6.toString();
    L18:
        if (r12 == null) goto L21;
        r12.setReserve1(r7);
    L21:
        b(r12);
        g(r12);
        com.yy.im.utils.e r8 = com.yy.im.utils.e.a;
        if (r12 == null) goto L24;
        r0 = r12.getReserve2();
    L24:
        if (r0 != null) goto L26;
        r0 = "";
    L26:
        r8.b(r0, new b(r4, r5, r11, r12, this, r13));
        return;
    L17:
        r7 = null;
        goto L18
    L11:
        r3 = null;
        goto L12
    L27:
        super.c(r11, r12, r13);
        return;
    L5:
        r1 = null;
        goto L7
    }
}
