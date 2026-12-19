package com.yy.hiyo.channel.plugins.audiopk.pk.media;

import androidx.lifecycle.t;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.util.w;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.pk.base.audio.bean.j;
import com.yy.hiyo.pk.base.audio.bean.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.mediaservice.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlin.properties.c;
import kotlin.reflect.l;
import net.ihago.channel.srv.mgr.GetBgMusicPlayUIDReq;
import net.ihago.channel.srv.mgr.GetBgMusicPlayUIDRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LinkMicMediaPresenter extends AbsAudioPkPresenter {
    static final /* synthetic */ l<Object>[] m = null;

    @NotNull
    private final w h;
    private long i;

    @NotNull
    private final c j;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> k;
    private boolean l;

    public static final class a extends k<GetBgMusicPlayUIDRes> {
        final /* synthetic */ LinkMicMediaPresenter g;

        a(LinkMicMediaPresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetBgMusicPlayUIDRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            LinkMicMediaPresenter.uf(this.g, -1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetBgMusicPlayUIDRes) r1, r2, r4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void x(@NotNull GetBgMusicPlayUIDRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L17;
            LinkMicMediaPresenter r5 = this.g;
            Long r7 = r3.uid;
            Intrinsics.checkNotNullExpressionValue(r7, "res.uid");
            LinkMicMediaPresenter.uf(r5, r7.longValue());
            if (LinkMicMediaPresenter.tf(this.g) == false) goto L20;
            m r8 = ((AudioPkContext) this.g.getMvpContext()).n().getOtherTeam();
            if (r8 == null) goto L16;
            String r9 = r8.b();
            if (r9 == null) goto L19;
            x r10 = LinkMicMediaPresenter.rf(this.g);
            if (r10 == null) goto L21;
            com.yy.mediaservice.room.a r11 = x.a.a(r10, this.g.e(), false, 2, null);
            if (r11 == null) goto L22;
            r11.F(r9, LinkMicMediaPresenter.sf(this.g), true);
            return;
        L22:
            return;
        L21:
            return;
        L19:
            return;
        L16:
            return;
        L20:
            return;
        L17:
            LinkMicMediaPresenter.uf(this.g, -1);
        }
    }

    @SourceDebugExtension
    public static final class b extends kotlin.properties.b<Boolean> {
        final /* synthetic */ LinkMicMediaPresenter c;

        public b(Object r1, LinkMicMediaPresenter r2) {
            this.c = r2;
            super(r1);
        }

        @Override // kotlin.properties.b
        protected void afterChange(@NotNull l<?> r2, Boolean r3, Boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "property");
            boolean r5 = r4.booleanValue();
            if (r3.booleanValue() == r5) goto L6;
            this.c.Af().q(Boolean.valueOf(r5));
            return;
        }
    }

    static {
        m = new l[]{z.i(new PropertyReference1Impl(LinkMicMediaPresenter.class, "mediaService", "getMediaService()Lcom/yy/mediaservice/IMediaComponent;", 0)), z.e(new MutablePropertyReference1Impl(LinkMicMediaPresenter.class, "isOtherRoomVoiceEnable", "isOtherRoomVoiceEnable()Z", 0))};
    }

    public LinkMicMediaPresenter() {
        this.h = new w(x.class);
        this.i = -1;
        kotlin.properties.a r0 = kotlin.properties.a.a;
        Boolean r1 = Boolean.TRUE;
        this.j = new b(r1, this);
        com.yy.appbase.safelivedata.a<Boolean> r2 = new com.yy.appbase.safelivedata.a();
        r2.q(r1);
        this.k = r2;
    }

    private static final void Df(LinkMicMediaPresenter r8, AudioPkContext r9, Integer r10) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$mvpContext");
        if (r8.isDestroyed() == false) goto L5;
        return;
    L5:
        if (r8.zf() == false) goto L51;
        if (r10 != null) goto L9;
        return;
    L9:
        if (r10.intValue() != 2) goto L56;
        m r11 = r9.n().getOtherTeam();
        if (r11 == null) goto L52;
        String r12 = r11.b();
        if (r12 != null) goto L17;
        return;
    L17:
        if (r8.l == true) goto L19;
        r8.l = true;
        r8.Ef(r12);
    L19:
        com.yy.hiyo.pk.base.audio.a r13 = r9.n();
        if ((r13 instanceof com.yy.hiyo.channel.plugins.audiopk.pk.data.b) == false) goto L22;
        com.yy.hiyo.channel.plugins.audiopk.pk.data.b r14 = (com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r13;
    L23:
        if (r14 == null) goto L25;
        List<j> r15 = r14.m();
    L27:
        if (r15 != null) goto L29;
    L32:
        boolean r16 = true;
    L33:
        if (r16 == true) goto L35;
    L42:
        x r17 = r8.xf();
        if (r17 == null) goto L53;
        com.yy.mediaservice.room.a r18 = x.a.a(r17, r8.e(), false, 2, null);
        if (r18 == null) goto L54;
        r18.F(r12, r8.yf(), true);
        return;
    L54:
        return;
    L53:
        return;
    L35:
        if (r8.i > 0) goto L42;
        x r19 = r8.xf();
        if (r19 == null) goto L48;
        com.yy.mediaservice.room.a r20 = x.a.a(r19, r8.e(), false, 2, null);
        if (r20 == null) goto L49;
        r20.Z(r12);
        return;
    L49:
        return;
    L48:
        return;
    L29:
        if (r15.isEmpty() == true) goto L32;
        r16 = false;
        goto L33
    L25:
        r15 = null;
        goto L27
    L22:
        r14 = null;
        goto L23
    L52:
        return;
    L56:
        return;
    }

    private final void Ef(String r4) {
        GetBgMusicPlayUIDReq r0 = new GetBgMusicPlayUIDReq.Builder().cid(r4).build();
        r.o().N(r4, r0, new a(this));
    }

    private final void Ff(boolean r4) {
        this.j.setValue(this, m[1], Boolean.valueOf(r4));
    }

    public static /* synthetic */ void qf(LinkMicMediaPresenter r0, AudioPkContext r1, Integer r2) {
        Df(r0, r1, r2);
    }

    public static final /* synthetic */ x rf(LinkMicMediaPresenter r0) {
        return r0.xf();
    }

    public static final /* synthetic */ List sf(LinkMicMediaPresenter r0) {
        return r0.yf();
    }

    public static final /* synthetic */ boolean tf(LinkMicMediaPresenter r0) {
        return r0.zf();
    }

    public static final /* synthetic */ void uf(LinkMicMediaPresenter r0, long r1) {
        r0.i = r1;
    }

    private final x xf() {
        return (x) this.h.a(this, m[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Long> yf() {
        if ((((AudioPkContext) getMvpContext()).n() instanceof com.yy.hiyo.channel.plugins.audiopk.pk.data.b) == false) goto L5;
        com.yy.hiyo.pk.base.audio.a r0 = ((AudioPkContext) getMvpContext()).n();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        List<j> r1 = ((com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r0).m();
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        Long r4 = ((j) r3.next()).d().uid;
        if (r4 == null) goto L8;
        r2.add(r4);
        goto L8
    L12:
        List<Long> r5 = kotlin.collections.r.X0(r2);
        long r6 = this.i;
        if (r6 > 0) goto L15;
    L17:
        return r5;
    L15:
        if (r5.contains(Long.valueOf(r6)) == true) goto L17;
        r5.add(Long.valueOf(this.i));
        goto L17
    L5:
        return new ArrayList();
    }

    private final boolean zf() {
        return ((Boolean) this.j.getValue(this, m[1])).booleanValue();
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Boolean> Af() {
        return this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Bf(@NotNull NotifyDataDefine.a r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        String r0 = r6.d;
        m r1 = jf().getOtherTeam();
        if (r1 == null) goto L8;
        String r2 = r1.b();
    L10:
        if (Intrinsics.c(r0, r2) == true) goto L12;
        return;
    L12:
        if (r6.b == false) goto L14;
        long r3 = r6.a;
    L15:
        this.i = r3;
        if (zf() == false) goto L29;
        m r7 = ((AudioPkContext) getMvpContext()).n().getOtherTeam();
        if (r7 == null) goto L30;
        String r8 = r7.b();
        if (r8 == null) goto L33;
        x r4 = xf();
        if (r4 == null) goto L31;
        com.yy.mediaservice.room.a r5 = x.a.a(r4, e(), false, 2, null);
        if (r5 == null) goto L32;
        r5.F(r8, yf(), true);
        return;
    L32:
        return;
    L31:
        return;
    L33:
        return;
    L30:
        return;
    L29:
        return;
    L14:
        r3 = -1;
        goto L15
    L8:
        r2 = null;
        goto L10
    }

    public void Cf(@NotNull final AudioPkContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        com.yy.hiyo.pk.base.audio.a r0 = r3.n();
        if ((r0 instanceof com.yy.hiyo.channel.plugins.audiopk.pk.data.b) == false) goto L5;
        com.yy.hiyo.channel.plugins.audiopk.pk.data.b r1 = (com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r0;
    L6:
        if (r1 == null) goto L11;
        t<Integer> r2 = r1.a();
        if (r2 == null) goto L12;
        r2.j(r3, new com.yy.hiyo.channel.plugins.audiopk.pk.media.a(this, r3));
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        Cf((AudioPkContext) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.l = false;
        this.i = -1;
        m r1 = ((AudioPkContext) getMvpContext()).n().getOtherTeam();
        if (r1 == null) goto L12;
        String r2 = r1.b();
        if (r2 == null) goto L13;
        x r3 = xf();
        if (r3 == null) goto L14;
        com.yy.mediaservice.room.a r0 = x.a.a(r3, e(), false, 2, null);
        if (r0 == null) goto L15;
        r0.Z(r2);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        Cf((AudioPkContext) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (zf() == false) goto L21;
        m r0 = ((AudioPkContext) getMvpContext()).n().getOtherTeam();
        if (r0 == null) goto L20;
        String r1 = r0.b();
        if (r1 == null) goto L22;
        x r2 = xf();
        if (r2 == null) goto L17;
        com.yy.mediaservice.room.a r3 = x.a.a(r2, e(), false, 2, null);
        if (r3 == null) goto L17;
        r3.Z(r1);
    L17:
        Ff(false);
        return;
    L22:
        return;
    L20:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void wf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (zf() == true) goto L21;
        m r0 = ((AudioPkContext) getMvpContext()).n().getOtherTeam();
        if (r0 == null) goto L20;
        String r1 = r0.b();
        if (r1 == null) goto L22;
        x r2 = xf();
        if (r2 == null) goto L17;
        com.yy.mediaservice.room.a r3 = x.a.a(r2, e(), false, 2, null);
        if (r3 == null) goto L17;
        r3.F(r1, yf(), true);
    L17:
        Ff(true);
        return;
    L22:
        return;
    L20:
        return;
    }
}
