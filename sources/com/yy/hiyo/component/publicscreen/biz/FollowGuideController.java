package com.yy.hiyo.component.publicscreen.biz;

import biz.IMSecType;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.k;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;
import com.yy.hiyo.component.publicscreen.msg.FollowGuideMsg;
import com.yy.hiyo.proto.r;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.lowactive.LowActiveNotify;
import net.ihago.act.api.lowactive.LowactiveUri;
import net.ihago.act.api.lowactive.NotifyFollowGuideMsg;
import net.ihago.act.api.lowactive.ReportAtInfoReq;
import net.ihago.act.api.lowactive.ReportAtInfoRsp;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FollowGuideController extends k {

    @Nullable
    private e a;
    private int b;

    @NotNull
    private a c;

    public static final class a implements com.yy.hiyo.proto.callback.f<LowActiveNotify> {
        final /* synthetic */ FollowGuideController a;

        a(FollowGuideController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull LowActiveNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("FollowGuideController", "onNotify", new Object[0]);
            List<Integer> r0 = r4.uris;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.size() <= 0) goto L19;
            Iterator<Integer> r1 = r0.iterator();
        L8:
            if (r1.hasNext() == false) goto L20;
            Integer r2 = r1.next();
            if (r2 == null) goto L8;
            FollowGuideController.tO(this.a, r2.intValue(), r4);
            goto L8
        L20:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.act.api.lowactive";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((LowActiveNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<ReportAtInfoRsp> {
        b() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportAtInfoRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportAtInfoRsp) r1, r2, r4);
        }

        public void x(@NotNull ReportAtInfoRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            r.u(r3);
        }
    }

    public FollowGuideController(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.c = new a(this);
    }

    private final void AO(long r2, String r4) {
        ReportAtInfoReq r0 = new ReportAtInfoReq(Long.valueOf(r2), r4);
        r.o().M(r0, new b());
    }

    public static final /* synthetic */ void tO(FollowGuideController r0, int r1, LowActiveNotify r2) {
        r0.wO(r1, r2);
    }

    public static final /* synthetic */ void uO(FollowGuideController r0, FollowGuideMsg r1, boolean r2) {
        r0.zO(r1, r2);
    }

    private final void wO(int r3, LowActiveNotify r4) {
        if (r3 != LowactiveUri.UriFollowGuide.getValue()) goto L6;
        m.l("FollowGuideController", "UriFollowGuide", new Object[0]);
        yO(r4.follow_guide_msg);
        return;
    }

    private final void yO(NotifyFollowGuideMsg r11) {
        if (r11 != null) goto L4;
        return;
    L4:
        int r0 = this.b;
        if (r0 != 14) goto L7;
        return;
    L7:
        if (r0 == 15) goto L15;
        e r1 = this.a;
        if (r1 == null) goto L12;
        String r2 = r11.cid;
        Long r3 = r11.content_type;
        Intrinsics.checkNotNullExpressionValue(r3, "msg.content_type");
        long r4 = r3.longValue();
        Long r5 = r11.follow_uid;
        Intrinsics.checkNotNullExpressionValue(r5, "msg.follow_uid");
        FollowGuideMsg r6 = j.l(r2, r4, r5.longValue(), r11.follow_name, r11.follow_avatar, (int) r11.follow_sex.longValue());
        Intrinsics.checkNotNullExpressionValue(r6, "generateFollowGuideMsg(m…  msg.follow_sex.toInt())");
        r1.a(r6);
    L12:
        com.yy.hiyo.component.publicscreen.helper.b.a.b(r11);
        return;
    }

    private final void zO(FollowGuideMsg r2, boolean r3) {
        if (r3 == false) goto L4;
        com.yy.hiyo.component.publicscreen.helper.b r4 = com.yy.hiyo.component.publicscreen.helper.b.a;
        String r0 = "interactive_follow_succ_show";
    L5:
        r4.a(r2, r0);
        return;
    L4:
        r4 = com.yy.hiyo.component.publicscreen.helper.b.a;
        r0 = "interactive_follow_fail_show";
        goto L5
    }

    public final void BO(@NotNull e r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        this.b = r3;
        r.o().B(this.c);
    }

    @Override // com.yy.framework.core.b
    public void destroy() {
        r.o().S(this.c);
        this.a = null;
    }

    public final void vO(@NotNull BaseImMsg r8) {
        Intrinsics.checkNotNullParameter(r8, "baseImMsg");
        m.l("FollowGuideController", "findAtMsgToServer :%s", new Object[]{r8});
        List<MsgSection> r1 = r8.getSections();
        Intrinsics.checkNotNullExpressionValue(r1, "baseImMsg.getSections()");
        if (r1.isEmpty() == false) goto L5;
        return;
    L5:
        MsgSection r2 = r1.get(0);
        if (r2.getType() == IMSecType.IST_TAT.getValue()) goto L9;
        m.l("FollowGuideController", "findAtMsgToServer :%s", new Object[]{"MsgType is not MsgType.ESTAt"});
        return;
    L9:
        long r3 = r8.getFrom();
        long r0 = com.yy.base.utils.json.a.f(r2.getContent()).optLong("uid");
        if (r3 == com.yy.appbase.account.b.n()) goto L12;
        return;
    L12:
        String r9 = r8.getCid();
        Intrinsics.checkNotNullExpressionValue(r9, "baseImMsg.cid");
        AO(r0, r9);
    }

    public final void xO(@NotNull final FollowGuideMsg r7, @NotNull e r8) {
        Intrinsics.checkNotNullParameter(r7, "item");
        Intrinsics.checkNotNullParameter(r8, "callback");
        com.yy.hiyo.component.publicscreen.helper.b r9 = com.yy.hiyo.component.publicscreen.helper.b.a;
        r9.a(r7, "interactive_follow_click");
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L6;
        ToastUtils.l(this.mContext, R.string.check_network_and_retry);
        r9.a(r7, "interactive_follow_fail_show");
        return;
    L6:
        r7.setEnableClick(false);
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class);
        Long r10 = r7.getFollowUid();
        Intrinsics.e(r10);
        r0.Bd(r10.longValue(), EPath.PATH_VOICE.getValue(), new FollowGuideController$onFollowClick$1(this, r7), new FollowGuideController$onFollowClick$2(this, r7));
    }
}
