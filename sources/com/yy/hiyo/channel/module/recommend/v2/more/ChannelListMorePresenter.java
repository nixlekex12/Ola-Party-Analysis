package com.yy.hiyo.channel.module.recommend.v2.more;

import com.yy.appbase.recommend.bean.q;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.service.n1;
import com.yy.hiyo.channel.module.recommend.base.bean.i1;
import com.yy.hiyo.channel.module.recommend.base.bean.k0;
import com.yy.hiyo.channel.module.recommend.base.bean.w;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.recommend.v2.common.a0;
import com.yy.hiyo.channel.module.recommend.v2.common.b0;
import com.yy.hiyo.channel.module.recommend.v2.data.p;
import com.yy.hiyo.channel.module.recommend.v2.main.z;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelListMorePresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements com.yy.appbase.common.event.b {

    @NotNull
    public static final a d = null;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.n a;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.v2.data.a b;

    @NotNull
    private final com.yy.appbase.common.event.b c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public ChannelListMorePresenter() {
        this.c = this;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.n Xe() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.v2.data.a Ye() {
        com.yy.hiyo.channel.module.recommend.v2.data.a r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.hiyo.channel.module.recommend.base.bean.n r1 = this.a;
        if (r1 != null) goto L8;
        return null;
    L8:
        if ((r1 instanceof k0) == false) goto L12;
        com.yy.hiyo.channel.module.recommend.v2.data.a r2 = new com.yy.hiyo.channel.module.recommend.v2.data.m((k0) r1);
    L10:
        this.b = r2;
        return r2;
    L12:
        if ((r1 instanceof com.yy.hiyo.channel.module.recommend.base.bean.e) == false) goto L15;
        r2 = new com.yy.hiyo.channel.module.recommend.v2.data.b(r1);
        goto L10
    L15:
        if ((r1 instanceof i1) == false) goto L17;
        r2 = new p(r1);
        goto L10
    L17:
        r2 = new com.yy.hiyo.channel.module.recommend.v2.data.j(r1);
        goto L10
    }

    @NotNull
    public final com.yy.appbase.common.event.b Ze() {
        return this.c;
    }

    public final void af(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.n r2) {
        Intrinsics.checkNotNullParameter(r2, "group");
        if (Intrinsics.c(r2, this.a) == false) goto L5;
        return;
    L5:
        this.a = r2;
        this.b = null;
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r9, @Nullable Map<String, ? extends Object> r10) {
        Intrinsics.checkNotNullParameter(r9, "event");
        if (isDestroyed() == false) goto L6;
        com.yy.base.logger.m.d("FTChannelNewListChannelListMorePresenter", "receive " + r9 + ", but isDestroyed", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("FTChannelNewListChannelListMorePresenter", "onEvent " + r9, new Object[0]);
        if ((r9 instanceof a0) == false) goto L27;
        a0 r11 = (a0) r9;
        if ((r11.a() instanceof q) == false) goto L11;
        ((n1) ServiceManagerProxy.c().U(n1.class)).Ho(r11.a().getId(), FirstEntType.OTHER_ROOM_LIST, "10", "-1", ChannelListMorePresenter$onEvent$1.INSTANCE);
        RoomTrack.INSTANCE.reportContentClickForTeamUpHall(r11.a().getId(), z.a.a(r11));
        return;
    L11:
        EnterParam.b r12 = EnterParam.of(r11.a().getId());
        r12.o0("ROOM_LIST_EVENT", z.a.a(r11));
        com.yy.hiyo.channel.module.recommend.base.bean.n r0 = this.a;
        if ((r0 instanceof w) == false) goto L16;
        String r1 = "7";
    L19:
        r12.Z(19).a0(new EntryInfo(FirstEntType.OTHER_ROOM_LIST, r1, null, 4, null));
        if (((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).n1(r11.b()) == false) goto L23;
        r12.o0("from_radio_video", Boolean.TRUE);
    L23:
        if ((r11.a() instanceof y0) == false) goto L25;
        r12.o0("is_live", Boolean.TRUE);
    L25:
        r12.g0(r11.d());
        r12.h0("57");
        com.yy.hiyo.channel.module.recommend.v2.common.b r2 = com.yy.hiyo.channel.module.recommend.v2.common.b.a;
        EnterParam r13 = r12.V();
        Intrinsics.checkNotNullExpressionValue(r13, "enterParamBuilder.build()");
        r2.d(r13, r11.a(), null);
        return;
    L16:
        if ((r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.e) == false) goto L18;
        r1 = "11";
        goto L19
    L18:
        r1 = "-1";
        goto L19
    L27:
        if ((r9 instanceof b0) == false) goto L35;
        b0 r14 = (b0) r9;
        if ((r14.a() instanceof q) == false) goto L31;
        RoomTrack.INSTANCE.reportContentShowTeamUpRoom(z.a.b(r14));
        return;
    L31:
        RoomTrack.INSTANCE.reportContentShowRoom(z.a.b(r14));
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
    }
}
