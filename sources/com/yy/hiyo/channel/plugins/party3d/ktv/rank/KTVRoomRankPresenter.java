package com.yy.hiyo.channel.plugins.party3d.ktv.rank;

import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.plugins.party3d.ktv.KTV3dPresenter;
import com.yy.hiyo.ktvtool.base.bean.RoomRank;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class KTVRoomRankPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @NotNull
    public static final a j = null;

    @Nullable
    private KTVRoomRankView h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<RoomRank> {
        final /* synthetic */ KTVRoomRankPresenter a;

        b(KTVRoomRankPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(RoomRank r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @NotNull String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.l("KTVRoomRankPresenter", "getRoomRank fail code: " + r2 + ", msg: " + r3, new Object[0]);
        }

        public void a(@NotNull RoomRank r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.l("KTVRoomRankPresenter", "getRoomRank success: " + r3, new Object[0]);
            KTVRoomRankPresenter.kf(this.a, r3);
        }
    }

    static {
        j = new a(null);
    }

    public KTVRoomRankPresenter() {
        this.i = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void jf(RoomRank r0, View r1) {
        mf(r0, r1);
    }

    public static final /* synthetic */ void kf(KTVRoomRankPresenter r0, RoomRank r1) {
        r0.lf(r1);
    }

    private final void lf(final RoomRank r3) {
        KTVRoomRankView r0 = this.h;
        Intrinsics.e(r0);
        r0.setVisibility(0);
        KTVRoomRankView r1 = this.h;
        Intrinsics.e(r1);
        r1.setData(r3.getAvatars());
        KTVRoomRankView r2 = this.h;
        Intrinsics.e(r2);
        r2.setOnClickListener(new com.yy.hiyo.channel.plugins.party3d.ktv.rank.a(r3));
        this.i.d(r3);
    }

    private static final void mf(RoomRank r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$roomRank");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0.getRankH5());
        com.yy.hiyo.ktvtool.base.report.a.a.n();
    }

    private final void nf() {
        com.yy.hiyo.ktvtool.base.service.b r0 = ((KTV3dPresenter) getPresenter(KTV3dPresenter.class)).kf();
        if (r0 == null) goto L5;
        com.yy.hiyo.ktvtool.base.service.a r1 = r0.e();
    L6:
        if (r1 == null) goto L9;
        r1.b(new b(this));
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void pf(YYPlaceHolderView r5) {
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        KTVRoomRankView r0 = new KTVRoomRankView(r1, null, 2, null);
        this.h = r0;
        Intrinsics.e(r0);
        r0.setVisibility(8);
        KTVRoomRankView r2 = this.h;
        Intrinsics.e(r2);
        r5.c(r2);
    }

    @KvoMethodAnnotation(name = "kvo_avatars", sourceClass = RoomRank.class)
    public final void onAvatarsChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        List<String> r3 = (List) r2.o();
        KTVRoomRankView r0 = this.h;
        Intrinsics.e(r0);
        Intrinsics.e(r3);
        r0.setData(r3);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.i.a();
    }

    public final void setVisible(boolean r2) {
        KTVRoomRankView r0 = this.h;
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == false) goto L6;
        pf((YYPlaceHolderView) r2);
        nf();
        return;
    }
}
