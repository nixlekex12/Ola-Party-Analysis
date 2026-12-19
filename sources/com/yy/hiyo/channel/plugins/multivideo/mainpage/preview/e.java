package com.yy.hiyo.channel.plugins.multivideo.mainpage.preview;

import android.app.Activity;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.p1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.j1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    public static final a k = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.a a;

    @Nullable
    private j b;

    @NotNull
    private String c;
    private boolean d;

    @Nullable
    private YYFrameLayout e;

    @NotNull
    private com.yy.hiyo.channel.plugins.multivideo.business.seat.b f;

    @Nullable
    private Activity g;
    private boolean h;

    @NotNull
    private j1 i;

    @NotNull
    private final t j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements j.c {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void A(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailByOnlineLimit ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void B(@Nullable EnterParam r1, long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "resMsg");
            m.d("MultiVideoPreviewCore", "onNotMatchChannel ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void C(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailByInviteClickMaxLimit ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void D(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "resMsg");
            m.d("MultiVideoPreviewCore", "onModifyChannelLimit", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void E(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailClientHardwareBad ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void a(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onInOwnerBlackList ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void b(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailEnterMultiVideoRoom ent:" + r1 + ", mHasStop:" + e.e(this.a), new Object[0]);
            if (e.e(this.a) == false) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.a r4 = e.d(this.a);
            if (r4 == null) goto L14;
            if (r1 == null) goto L9;
            String r6 = r1.roomId;
        L10:
            if (r6 != null) goto L12;
            r6 = "";
        L12:
            r4.a(r6, -1, "onFailEnterMultiVideoRoom");
            return;
        L9:
            r6 = null;
            goto L10
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void c(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onPrivateChannel ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void d(@Nullable String r1, @Nullable EnterParam r2, @NotNull String r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, "msgTip");
            Intrinsics.checkNotNullParameter(r6, "resMsg");
            m.d("MultiVideoPreviewCore", "onRetryUnBannedChannel ent:" + r2 + ", cid:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void e(@Nullable EnterParam r1, @Nullable ChannelDetailInfo r2, @Nullable x r3) {
            m.l("MultiVideoPreviewCore", "joinChannel onSuccess!!!, mHasStop:" + e.e(this.a), new Object[0]);
            if (e.e(this.a) == false) goto L5;
            return;
        L5:
            e.f(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void f(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void g(@Nullable EnterParam r1, @Nullable com.yy.hiyo.channel.base.bean.j r2, @NotNull String r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, "msgTip");
            Intrinsics.checkNotNullParameter(r6, "resMsg");
            m.d("MultiVideoPreviewCore", "onChannelBanned ent:" + r1 + ", bannedData:" + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void h(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onKickOffFrozenError ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void i(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailByInviteExpire ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void j(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailChannelAllDisBand ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void k(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailByNeedPassword ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void l(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onNeedInvitationCode", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void m(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onAgeLimit ent:" + r1 + ", msgTip:" + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void n(@Nullable EnterParam r1, long r2, @Nullable String r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailByBocaiNoPermit", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void o(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailNumberNoArrow ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void p(@Nullable EnterParam r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            m.d("MultiVideoPreviewCore", "onError ent:" + r3 + ", errorCode:" + r4 + ", tips:" + r5 + ", e:" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void q(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailByChannelNotExist ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void r(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailByPasswordError ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void s(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void t(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void u(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onSceneExpired", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void v(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailByPasswordTryTooFrequently ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void w(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onNotScenePermit", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void x(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onFailChannelMatchFail ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void y(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onCrossRegionNotAllow ent:" + r1, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void z(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            m.d("MultiVideoPreviewCore", "onEnterLimitPopWindow param:" + r1 + ", msg:" + r2, new Object[0]);
        }
    }

    public static final class c implements j.e {
        c() {
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void a(int r3, @Nullable String r4, @Nullable Exception r5) {
            m.l("MultiVideoPreviewCore", "stopPreview leave onError code:" + r3 + ", tips:" + r4 + ", e:" + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void b(@Nullable String r3, @Nullable ChannelLeaveResp r4) {
            m.l("MultiVideoPreviewCore", "stopPreview leave onSuccess cid:" + r3 + ", leaveResp:" + r4, new Object[0]);
        }
    }

    static {
        k = new a(null);
    }

    public e() {
        this.c = "";
        this.f = new com.yy.hiyo.channel.plugins.multivideo.business.seat.b();
        this.i = new com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.b(this);
        this.j = new com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.c(this);
    }

    public static /* synthetic */ void a(e r0, View r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void b(e r0, List r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void c(e r0, y r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.a d(e r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean e(e r0) {
        return r0.d;
    }

    public static final /* synthetic */ void f(e r0) {
        r0.m();
    }

    private final void g() {
        this.h = true;
        EnterParam r0 = new EnterParam();
        r0.roomId = this.c;
        r0.entry = EnterParam.e.a;
        r0.setExtra("pluginType", 15);
        j r1 = this.b;
        if (r1 == null) goto L6;
        r1.J0(r0, new b(this));
        return;
    }

    private static final void h(e r3, y r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4.a != com.yy.appbase.notify.a.H0) goto L10;
        m.l("MultiVideoPreviewCore", "JOIN_MEDIA_CHANNEL_SUCCESS mNeedMuteAudio:" + r3.h, new Object[0]);
        if (r3.h == false) goto L11;
        com.hgrouter.service.b r5 = ServiceManagerProxy.getService(com.yy.mediaservice.x.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getService(IMediaComponent::class.java)");
        com.yy.mediaservice.room.a r6 = com.yy.mediaservice.x.a.a((com.yy.mediaservice.x) r5, r3.c, false, 2, null);
        if (r6 == null) goto L12;
        r6.i0();
        r6.d0(1);
        return;
    L12:
        return;
    L11:
        return;
    }

    private static final void i(e r11, List r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        int r1 = 0;
        m.l("MultiVideoPreviewCore", "ISeatUpdateListener destroy:" + r11.d + ", it:" + r12, new Object[0]);
        if (r11.d == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.plugins.multivideo.business.seat.b r0 = r11.f;
        Intrinsics.checkNotNullExpressionValue(r12, "it");
        List r13 = r0.b(r12);
        ArrayList r2 = new ArrayList(8);
        ArrayList r3 = new ArrayList(8);
        Iterator r14 = r13.iterator();
        int r5 = 0;
        boolean r6 = true;
    L7:
        if (r14.hasNext() == false) goto L15;
        Object r7 = r14.next();
        int r8 = r5 + 1;
        if (r5 >= 0) goto L11;
        r.v();
    L11:
        m1 r9 = (m1) r7;
        com.yy.hiyo.channel.plugins.multivideo.t r10 = com.yy.hiyo.channel.plugins.multivideo.t.a;
        Intrinsics.checkNotNullExpressionValue(r9, "item");
        com.yy.hiyo.voice.base.bean.d r15 = r10.c(r9, r5);
        r2.add(r15);
        if (1 != r15.b()) goto L14;
        r6 = false;
    L14:
        r3.add(r10.d(r9, r5));
        r5 = r8;
        goto L7
    L15:
        com.yy.hiyo.multivideo.e r16 = new com.yy.hiyo.multivideo.e(r2, r3);
        com.yy.hiyo.channel.plugins.multivideo.business.seat.b r4 = r11.f;
        Activity r17 = r11.g;
        Intrinsics.e(r17);
        r4.d(r17, r16, false);
        YYFrameLayout r18 = r11.e;
        if (r18 == null) goto L25;
        if (r6 == false) goto L20;
        r1 = 8;
    L20:
        r18.setVisibility(r1);
        return;
    }

    private static final void k(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.onVideoClick();
        return;
    }

    private final void m() {
        j r0 = this.b;
        if (r0 == null) goto L8;
        h1 r1 = r0.T2();
        if (r1 == null) goto L9;
        r1.o2(this.i);
        return;
    L9:
        return;
    }

    public void j(@Nullable Activity r4, @Nullable YYFrameLayout r5, @Nullable String r6, @Nullable com.yy.hiyo.channel.plugins.multivideo.mainpage.preview.a r7) {
        if (p1.E(r6) == true) goto L16;
        if (r5 == null) goto L16;
        if (r4 == null) goto L16;
        if (p1.G(this.c) == false) goto L11;
        m.d("MultiVideoPreviewCore", "startPreview multi invoke!! cur:" + this.c + ", input:" + r6, new Object[0]);
        return;
    L11:
        this.g = r4;
        Intrinsics.e(r6);
        this.c = r6;
        this.e = r5;
        this.b = ((l) ServiceManagerProxy.getService(l.class)).tm(this.c);
        YYFrameLayout r8 = this.e;
        if (r8 == null) goto L14;
        r8.setOnClickListener(new d(this));
    L14:
        this.a = r7;
        z.i().p(com.yy.appbase.notify.a.H0, this.j);
        g();
        return;
    L16:
        m.d("MultiVideoPreviewCore", "startPreview with some params error!!! cid:" + r6 + ", container:" + r5 + ", context:" + r4, new Object[0]);
    }

    public void l() {
        m.l("MultiVideoPreviewCore", "stopPreview mHasStop:" + this.d, new Object[0]);
        if (this.d == false) goto L5;
        return;
    L5:
        this.h = false;
        z.i().t(com.yy.appbase.notify.a.H0, this.j);
        j r0 = this.b;
        if (r0 == null) goto L10;
        h1 r1 = r0.T2();
        if (r1 == null) goto L10;
        r1.Q6(this.i);
    L10:
        j r2 = this.b;
        if (r2 == null) goto L13;
        r2.Z2(new c());
    L13:
        YYFrameLayout r3 = this.e;
        if (r3 == null) goto L16;
        r3.removeAllViews();
    L16:
        this.d = true;
        this.e = null;
        this.g = null;
        this.b = null;
    }
}
