package com.yy.hiyo.festival.screen.room;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.i;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.g;
import com.yy.hiyo.channel.cbase.publicscreen.callback.l;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.festival.base.ScreenData;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.proto.callback.f;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.srv.celebration.AuditStatus;
import net.ihago.room.srv.celebration.BGInfo;
import net.ihago.room.srv.celebration.BGType;
import net.ihago.room.srv.celebration.BasicLayoutURL;
import net.ihago.room.srv.celebration.CelebrationNotify;
import net.ihago.room.srv.celebration.ChangeReason;
import net.ihago.room.srv.celebration.GetRoomBackgroundListRes;
import net.ihago.room.srv.celebration.RoomConfChangeNotify;
import net.ihago.room.srv.celebration.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ScreenViewPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e, l<com.yy.hiyo.channel.cbase.publicscreen.msg.a> {

    @Nullable
    private ScreenView h;

    @NotNull
    private final j i;

    @NotNull
    private final a j;

    @SourceDebugExtension
    public static final class a implements f<CelebrationNotify> {
        final /* synthetic */ ScreenViewPresenter a;

        /* JADX INFO: renamed from: com.yy.hiyo.festival.screen.room.ScreenViewPresenter$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C1815a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[Uri.values().length];
                r0[Uri.UriRoomConfChange.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
            L11:
                r0[Uri.UriCustomizedBGChang.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
            L15:
                r0[Uri.UriPrivilegeExpired.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
            L6:
                a = r0;
            }
        }

        a(ScreenViewPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull CelebrationNotify r8) {
            Intrinsics.checkNotNullParameter(r8, "notify");
            if (Intrinsics.c(this.a.e(), r8.header.roomid) == true) goto L5;
            return;
        L5:
            Uri r0 = r8.uri;
            if (r0 != null) goto L8;
            int r1 = -1;
        L10:
            if (r1 != 1) goto L12;
            RoomConfChangeNotify r9 = r8.room_conf_change_notify;
            if (r9.customized_word_content.__isDefaultInstance() == true) goto L64;
            ScreenData r2 = ScreenViewPresenter.kf(this.a).M();
            String r3 = r9.customized_word_content.current_content;
            Intrinsics.checkNotNullExpressionValue(r3, "confNotify.customized_word_content.current_content");
        L62:
            r2.notifyText(r3);
        L63:
            ScreenViewPresenter.kf(this.a).M().setTextSerials(r.X0(r.e(r9.customized_word_content.serial)));
            if (CommonExtensionsKt.k(r9.new_color) == false) goto L78;
            ScreenViewPresenter.kf(this.a).M().setTextColor(i.e(r9.new_color));
        L78:
            Integer r4 = r9.current_bg_type;
            Intrinsics.checkNotNullExpressionValue(r4, "confNotify.current_bg_type");
            if (r4.intValue() <= 0) goto L96;
            com.yy.hiyo.festival.base.a r5 = ScreenViewPresenter.kf(this.a);
            Integer r10 = r9.current_bg_type;
            Intrinsics.checkNotNullExpressionValue(r10, "confNotify.current_bg_type");
            r5.VH(r10.intValue());
            return;
        L96:
            return;
        L64:
            Integer r6 = r9.current_bg_type;
            Intrinsics.checkNotNullExpressionValue(r6, "confNotify.current_bg_type");
            if (r6.intValue() <= 0) goto L67;
            Integer r7 = r9.current_bg_type;
        L68:
            int r11 = BGType.BGTypeCustomized.getValue();
            if (r7 != null) goto L72;
        L74:
            com.yy.hiyo.festival.base.a r12 = ScreenViewPresenter.kf(this.a);
            Intrinsics.checkNotNullExpressionValue(r7, "bgType");
            r12.Dv(r7.intValue());
            goto L63
        L72:
            if (r7.intValue() != r11) goto L74;
            r2 = ScreenViewPresenter.kf(this.a).M();
            r3 = "";
            goto L62
        L67:
            r7 = Integer.valueOf(ScreenViewPresenter.kf(this.a).M().getBgType());
            goto L68
        L12:
            if (r1 == 2) goto L15;
            return;
        L15:
            if (r8.customized_bg_change_notify.__isDefaultInstance() == true) goto L46;
            ArrayList r13 = new ArrayList();
            List<BGInfo> r14 = r8.customized_bg_change_notify.customized_upload_bg_list.bg_infos;
            Intrinsics.checkNotNullExpressionValue(r14, "notify.customized_bg_cha…d_upload_bg_list.bg_infos");
            ArrayList r15 = new ArrayList();
            Iterator<T> r16 = r14.iterator();
        L17:
            String r17 = null;
            if (r16.hasNext() == false) goto L27;
            BGInfo r18 = (BGInfo) r16.next();
            Integer r19 = r18.audit_status;
            int r20 = AuditStatus.AuditStatusSuc.getValue();
            if (r19 != null) goto L23;
        L25:
            if (r17 == null) goto L17;
            r15.add(r17);
            goto L17
        L23:
            if (r19.intValue() != r20) goto L25;
            r17 = r18.url;
            goto L25
        L27:
            r13.addAll(r15);
            if (r13.isEmpty() == false) goto L30;
            r13.add("https://o-static.ihago.net/cdyres/5fd66a34062800b6f6da66c0602d30dd/fes_custom_bg_default.webp");
        L30:
            ScreenViewPresenter.kf(this.a).M().setCustomBgUrls(r13);
            if (ScreenViewPresenter.kf(this.a).M().getBgType() != BGType.BGTypeCustomized.getValue()) goto L33;
            ScreenViewPresenter.kf(this.a).M().setBgUrls(ScreenViewPresenter.kf(this.a).M().getCustomBgUrls());
        L33:
            ScreenData r21 = ScreenViewPresenter.kf(this.a).M();
            List<BGInfo> r22 = r8.customized_bg_change_notify.customized_upload_bg_list.bg_infos;
            Intrinsics.checkNotNullExpressionValue(r22, "notify.customized_bg_cha…                .bg_infos");
            ArrayList r23 = new ArrayList();
            Iterator<T> r24 = r22.iterator();
        L35:
            if (r24.hasNext() == false) goto L45;
            BGInfo r25 = (BGInfo) r24.next();
            Integer r26 = r25.audit_status;
            int r27 = AuditStatus.AuditStatusSuc.getValue();
            if (r26 != null) goto L40;
        L42:
            String r28 = null;
        L43:
            if (r28 == null) goto L35;
            r23.add(r28);
            goto L35
        L40:
            if (r26.intValue() != r27) goto L42;
            r28 = r25.serial;
            goto L43
        L45:
            r21.setBgSerials(r.X0(r23));
        L46:
            Integer r29 = r8.customized_bg_change_notify.change_reason;
            int r30 = ChangeReason.ChangeReasonUserAudit.getValue();
            if (r29 != null) goto L50;
            return;
        L50:
            if (r29.intValue() != r30) goto L92;
            Integer r31 = r8.customized_bg_change_notify.audit_status;
            int r32 = AuditStatus.AuditStatusSuc.getValue();
            if (r31 != null) goto L55;
            return;
        L55:
            if (r31.intValue() == r32) goto L57;
            return;
        L57:
            if (this.a.getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L94;
            ScreenViewPresenter r33 = this.a;
            String r34 = x0.k(R.string.fes_custom_bg_review_passed);
            Intrinsics.checkNotNullExpressionValue(r34, "getString(R.string.fes_custom_bg_review_passed)");
            String r35 = x0.k(R.string.fes_custom_bg_go_to_setting);
            Intrinsics.checkNotNullExpressionValue(r35, "getString(R.string.fes_custom_bg_go_to_setting)");
            ScreenViewPresenter.lf(r33, r34, r35);
            return;
        L94:
            return;
        L92:
            return;
        L8:
            r1 = C1815a.a[r0.ordinal()];
            goto L10
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.srv.celebration";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((CelebrationNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<GetRoomBackgroundListRes> {
        final /* synthetic */ ScreenViewPresenter a;

        b(ScreenViewPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetRoomBackgroundListRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.w("ScreenViewPresenter_TAG", "requestScreenSetting error code: " + r1, new Object[0]);
        }

        public void a(@NotNull GetRoomBackgroundListRes r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ScreenViewPresenter r5 = this.a;
            BasicLayoutURL r0 = r3.basic_layout_url;
            Intrinsics.checkNotNullExpressionValue(r0, "data.basic_layout_url");
            ScreenViewPresenter.mf(r5, r0);
            ScreenViewPresenter r6 = this.a;
            Long r7 = r3.privilege.remain_secs;
            Intrinsics.checkNotNullExpressionValue(r7, "data.privilege.remain_secs");
            ScreenViewPresenter.jf(r6, r7.longValue());
        }
    }

    public ScreenViewPresenter() {
        this.i = k.b(ScreenViewPresenter$screenService$2.INSTANCE);
        this.j = new a(this);
    }

    public static final /* synthetic */ void jf(ScreenViewPresenter r0, long r1) {
        r0.nf(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.festival.base.a kf(ScreenViewPresenter r0) {
        return r0.pf();
    }

    public static final /* synthetic */ void lf(ScreenViewPresenter r0, String r1, String r2) {
        r0.rf(r1, r2);
    }

    public static final /* synthetic */ void mf(ScreenViewPresenter r0, BasicLayoutURL r1) {
        r0.sf(r1);
    }

    private final void nf(long r4) {
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L5;
        return;
    L5:
        if (r4 > 1) goto L7;
        return;
    L7:
        if (r4 >= s1.a.b(1)) goto L12;
        String r5 = x0.k(R.string.fes_privilege_about_to_expire);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.fes_privilege_about_to_expire)");
        String r6 = x0.k(R.string.fes_privilege_go_to_see);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.fes_privilege_go_to_see)");
        rf(r5, r6);
        return;
    }

    private final com.yy.hiyo.festival.base.a pf() {
        return (com.yy.hiyo.festival.base.a) this.i.getValue();
    }

    private final void rf(String r7, String r8) {
        com.yy.hiyo.channel.cbase.publicscreen.msg.a r2 = com.yy.hiyo.channel.cbase.publicscreen.msg.a.n.a().g(r7).e(r8).w(this).f();
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r9 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        g r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        e0 r10 = getChannel();
        if (r10 == null) goto L9;
        ChannelDetailInfo r11 = r10.t();
        if (r11 == null) goto L9;
        ChannelInfo r12 = r11.baseInfo;
        if (r12 == null) goto L9;
        String r13 = r12.gid;
    L10:
        GrabCusPacketMsg r14 = r0.p(r13, r2, 0, 0);
        if (r9 == null) goto L14;
        r9.b8(r14);
        return;
    L14:
        return;
    L9:
        r13 = null;
        goto L10
    }

    private final void sf(BasicLayoutURL r4) {
        com.yy.hiyo.channel.base.bean.theme.a r0 = new com.yy.hiyo.channel.base.bean.theme.a(r4.basic_layout_url);
        if (com.yy.base.g.a() != 3) goto L10;
        String r1 = r4.basic_layout_url_mp4;
        Intrinsics.checkNotNullExpressionValue(r1, "bean.basic_layout_url_mp4");
        if (r1.length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == false) goto L10;
        r0 = new com.yy.hiyo.channel.base.bean.theme.a(r4.basic_layout_url_mp4);
        goto L10
    L7:
        r2 = false;
    L10:
        ((ThemePresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(ThemePresenter.class)).Q9().q(r0);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.l
    public /* bridge */ /* synthetic */ void W7(com.yy.hiyo.channel.cbase.publicscreen.callback.i r1, Object r2) {
        qf((com.yy.hiyo.channel.cbase.publicscreen.msg.a) r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        com.yy.hiyo.proto.r.o().B(this.j);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.proto.r.o().S(this.j);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public void qf(@NotNull com.yy.hiyo.channel.cbase.publicscreen.msg.a r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        pf().Xa(new com.yy.hiyo.festival.base.b(e()));
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == false) goto L6;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        ScreenView r0 = new ScreenView(r1, null, 2, null);
        this.h = r0;
        Intrinsics.e(r0);
        r0.r3(pf().M());
        pf().AN(e(), new b(this));
        ScreenView r2 = this.h;
        Intrinsics.e(r2);
        ((YYPlaceHolderView) r5).c(r2);
        return;
    }
}
