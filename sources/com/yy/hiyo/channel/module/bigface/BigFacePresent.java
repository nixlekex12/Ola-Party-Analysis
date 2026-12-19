package com.yy.hiyo.channel.module.bigface;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.bigemoji.EmojiPush;
import net.ihago.room.api.bigemoji.GotEmojiPopNotify;
import net.ihago.room.api.bigemoji.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class BigFacePresent extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a i = null;

    @NotNull
    private b h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements f<EmojiPush> {
        final /* synthetic */ BigFacePresent a;

        b(BigFacePresent r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a() {
            c();
        }

        private static final void c() {
            ToastUtils.q(g.c, x0.k(R.string.tips_ad_emoji_unlock), 0);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void b(@NotNull EmojiPush r6) {
            Intrinsics.checkNotNullParameter(r6, "notify");
            if (r6.uri != Uri.UriEmojiChangeNotify) goto L8;
            com.yy.hiyo.bigface.b r1 = (com.yy.hiyo.bigface.b) ServiceManagerProxy.getService(com.yy.hiyo.bigface.b.class);
            if (r1 == null) goto L8;
            r1.L8(this.a.e(), false, null);
        L8:
            if (r6.uri != Uri.UriGotEmojiPopNotify) goto L18;
            m.l("BigFacePresent", "onNotify: UriGotEmojiPopNotify,  tab_type: " + r6.got_emoji_pop_notify.emoji.tab_type + ", expire_sec: " + r6.got_emoji_pop_notify.expire_sec, new Object[0]);     // Catch: Exception -> L11
        L12:
            GotEmojiPopNotify r7 = r6.got_emoji_pop_notify;
            if (r7 == null) goto L19;
            com.yy.hiyo.bigface.b r0 = (com.yy.hiyo.bigface.b) ServiceManagerProxy.getService(com.yy.hiyo.bigface.b.class);
            Long r8 = r7.expire_sec;
            Intrinsics.checkNotNullExpressionValue(r8, "it.expire_sec");
            r0.hb(r8.longValue());
            u.W(new com.yy.hiyo.channel.module.bigface.a());
            return;
        L19:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.api.bigemoji";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            b((EmojiPush) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        i = new a(null);
    }

    public BigFacePresent() {
        this.h = new b(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        r.o().B(this.h);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        r.o().S(this.h);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
