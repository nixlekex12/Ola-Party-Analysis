package com.yy.hiyo.channel.creator;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.base.utils.y0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.bean.ChannelCoverData;
import com.yy.hiyo.channel.creator.bean.ChannelTemplateData;
import com.yy.hiyo.channel.creator.bean.RoomCreateData;
import com.yy.hiyo.channel.creator.bean.RoomPermissionData;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.FamilyTheme;
import net.ihago.channel.srv.mgr.GetFamilyThemesReq;
import net.ihago.channel.srv.mgr.GetMyShowRoomReq;
import net.ihago.channel.srv.mgr.GetMyShowRoomRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RoomCreateService implements com.yy.hiyo.channel.creator.service.c {

    @NotNull
    private static final a d = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ RoomCreateService a;

        public b(RoomCreateService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List r0 = RoomCreateService.c(this.a);
            if ((!r0.isEmpty()) == false) goto L5;
            com.yy.base.taskexecutor.u.X(new d(this.a, r0), 0);
        L5:
            ((com.yy.hiyo.channel.creator.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.c.class)).VK(new c(this.a, r0));
        }
    }

    public static final class c implements com.yy.appbase.callback.b<List<? extends ChannelTemplateData>> {
        final /* synthetic */ RoomCreateService a;
        final /* synthetic */ List<ChannelTemplateData> b;

        c(RoomCreateService r1, List<ChannelTemplateData> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends ChannelTemplateData> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            RoomCreateService.f(this.a, this.b, r.m());
        }

        public void a(@Nullable List<ChannelTemplateData> r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 != null) goto L5;
        L8:
            boolean r4 = true;
        L9:
            if (r4 == false) goto L11;
            RoomCreateService.f(this.a, this.b, r.m());
            return;
        L11:
            RoomCreateService.f(this.a, this.b, r2);
            return;
        L5:
            if (r2.isEmpty() == true) goto L8;
            r4 = false;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ RoomCreateService a;
        final /* synthetic */ List b;

        public d(RoomCreateService r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RoomCreateService.e(this.a).getChannelTemplateList().d(this.b);
        }
    }

    public static final class e implements androidx.lifecycle.u<y0<ChannelPermissionData>> {
        final /* synthetic */ LiveData<y0<ChannelPermissionData>> a;
        final /* synthetic */ RoomCreateService b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.yy.hiyo.channel.base.l d;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;

        e(LiveData<y0<ChannelPermissionData>> r1, RoomCreateService r2, boolean r3, com.yy.hiyo.channel.base.l r4, String r5, boolean r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
        }

        public static /* synthetic */ void a(Ref$BooleanRef r0, Ref$BooleanRef r1, Ref$BooleanRef r2, RoomCreateService r3, Ref$BooleanRef r4, Ref$BooleanRef r5, boolean r6, Throwable r7) {
            e(r0, r1, r2, r3, r4, r5, r6, r7);
        }

        public static /* synthetic */ void b(RoomCreateService r0, Ref$BooleanRef r1, Ref$BooleanRef r2, Ref$BooleanRef r3, Ref$BooleanRef r4, Ref$BooleanRef r5, boolean r6, com.yy.hiyo.channel.base.l r7, String r8, boolean r9, ChannelPermissionData r10) {
            d(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
        }

        private static final void d(RoomCreateService r17, Ref$BooleanRef r18, Ref$BooleanRef r19, Ref$BooleanRef r20, Ref$BooleanRef r21, Ref$BooleanRef r22, boolean r23, com.yy.hiyo.channel.base.l r24, String r25, boolean r26, ChannelPermissionData r27) {
            Intrinsics.checkNotNullParameter(r17, "this$0");
            Intrinsics.checkNotNullParameter(r18, "$channelPermission");
            Intrinsics.checkNotNullParameter(r19, "$partyPermission");
            Intrinsics.checkNotNullParameter(r20, "$multiVideoPermission");
            Intrinsics.checkNotNullParameter(r21, "$radioAudioPermission");
            Intrinsics.checkNotNullParameter(r22, "$radioVideoPermission");
            Intrinsics.checkNotNullParameter(r25, "$pCid");
            RoomCreateService.e(r17).setLastCid(r27.getCid());
            boolean r8 = true;
            if (RoomCreateService.e(r17).isCreateChannel() == false) goto L6;
            r18.element = true;
            r19.element = false;
            r20.element = false;
        L5:
            r21.element = false;
            r22.element = false;
        L18:
            List<Integer> r5 = r27.getCreateChannelTabList();
            if (r5 != null) goto L21;
        L24:
            if (r8 == true) goto L26;
            RoomCreateService.e(r17).getCreateChannelTabList().clear();
            RoomCreateService.e(r17).getCreateChannelTabList().addAll(r27.getCreateChannelTabList());
        L26:
            RoomCreateService.e(r17).setChannelCoverData(new ChannelCoverData(r27.getCover(), r27.getCover3dParty(), r27.isCoverAuditing()));
            RoomCreateService.e(r17).setCreatePermission(new RoomPermissionData(r20.element, r21.element, r22.element, r19.element, r18.element, r26));
            RoomCreateService.e(r17).setPaidLiveConfig(r27.getPaidLiveConfig());
            com.yy.base.logger.m.l("RoomCreateService", "checkCreatePermit success " + r20.element + ' ' + r21.element + ' ' + r22.element + ' ' + r27.isOnlyLive(), new Object[0]);
            return;
        L21:
            if (r5.isEmpty() == true) goto L24;
            r8 = false;
            goto L24
        L6:
            r18.element = false;
            r19.element = !r27.isOnlyLive();
            r20.element = r27.getMultiVideoPermission();
            r21.element = r27.getRadioAudioPermission();
            r22.element = r27.getRadioVideoPermission();
            RoomCreateService.e(r17).setModifyChannelNameLimitTime(r27.getModifyChannelNameLimitTime());
            if (r23 == false) goto L18;
            if (d1.g("radio_from_group_enabled", false) == true) goto L18;
            com.yy.hiyo.channel.base.service.j r6 = r24.tm(r25);
            if (r6 == null) goto L15;
            com.yy.hiyo.channel.base.service.d1 r7 = r6.t3();
            if (r7 == null) goto L15;
            boolean r9 = r7.S1();
        L16:
            if (r9 == true) goto L18;
        L15:
            r9 = false;
            goto L16
        }

        private static final void e(Ref$BooleanRef r7, Ref$BooleanRef r8, Ref$BooleanRef r9, RoomCreateService r10, Ref$BooleanRef r11, Ref$BooleanRef r12, boolean r13, Throwable r14) {
            Intrinsics.checkNotNullParameter(r7, "$multiVideoPermission");
            Intrinsics.checkNotNullParameter(r8, "$radioAudioPermission");
            Intrinsics.checkNotNullParameter(r9, "$radioVideoPermission");
            Intrinsics.checkNotNullParameter(r10, "this$0");
            Intrinsics.checkNotNullParameter(r11, "$channelPermission");
            Intrinsics.checkNotNullParameter(r12, "$partyPermission");
            com.yy.base.logger.m.l("RoomCreateService", "checkCreatePermit false", new Object[0]);
            r7.element = d1.g("key_permit_multivideo" + com.yy.appbase.account.b.n(), false);
            r8.element = d1.g("key_permit_radio_audio" + com.yy.appbase.account.b.n(), false);
            r9.element = d1.g("key_permit_radio_video" + com.yy.appbase.account.b.n(), false);
            if (RoomCreateService.e(r10).isCreateChannel() == false) goto L5;
            r11.element = true;
            r12.element = false;
            r7.element = false;
            r8.element = false;
            r9.element = false;
        L6:
            RoomCreateService.b(r10, RoomCreateService.e(r10).getCreateChannelTabList());
            RoomCreateService.e(r10).setCreatePermission(new RoomPermissionData(r7.element, r8.element, r9.element, r12.element, r11.element, r13));
            return;
        L5:
            r11.element = false;
            r12.element = true;
            goto L6
        }

        public void c(@NotNull y0<ChannelPermissionData> r20) {
            Intrinsics.checkNotNullParameter(r20, "t");
            final Ref$BooleanRef r2 = new Ref$BooleanRef();
            final Ref$BooleanRef r14 = new Ref$BooleanRef();
            final Ref$BooleanRef r15 = new Ref$BooleanRef();
            final Ref$BooleanRef r16 = new Ref$BooleanRef();
            final Ref$BooleanRef r17 = new Ref$BooleanRef();
            final RoomCreateService r4 = this.b;
            final boolean r10 = this.c;
            final com.yy.hiyo.channel.base.l r11 = this.d;
            final String r12 = this.f;
            final boolean r13 = this.g;
            r20.d(new s(r4, r17, r16, r2, r14, r15, r10, r11, r12, r13));
            final RoomCreateService r7 = this.b;
            final boolean r18 = this.g;
            r20.c(new t(r2, r14, r15, r7, r17, r16, r18));
            this.a.o(this);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(y0<ChannelPermissionData> r1) {
            c(r1);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<GetMyShowRoomRes> {
        final /* synthetic */ Context g;
        final /* synthetic */ Runnable h;

        f(Context r1, Runnable r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetMyShowRoomRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
            com.yy.base.logger.m.l("RoomCreateService", "requestSelectShowRoom onError start show code:" + r3, new Object[0]);
            this.h.run();
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetMyShowRoomRes) r1, r2, r4);
        }

        public void x(@NotNull GetMyShowRoomRes r8, long r9, @NotNull String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
            super.w(r8, r9, r11);
            com.yy.base.logger.m.l("RoomCreateService", "requestSelectShowRoom onResponse code:" + r9 + " msg:" + r11, new Object[0]);
            if (q(r9) == false) goto L13;
            com.yy.base.logger.m.l("RoomCreateService", "requestSelectShowRoom onResponse show uid:" + r8.show_uid, new Object[0]);
            Long r10 = r8.show_uid;
            Intrinsics.checkNotNullExpressionValue(r10, "message.show_uid");
            if (r10.longValue() <= 0) goto L13;
            Long r12 = r8.show_uid;
            long r3 = com.yy.appbase.account.b.n();
            if (r12 != null) goto L10;
        L11:
            com.yy.base.logger.m.l("RoomCreateService", "requestSelectShowRoom onResponse showdialog", new Object[0]);
            String r13 = r8.cid;
            Intrinsics.checkNotNullExpressionValue(r13, "message.cid");
            Long r14 = r8.show_uid;
            Intrinsics.checkNotNullExpressionValue(r14, "message.show_uid");
            new com.yy.framework.core.ui.dialog.frame.h(this.g).x(new com.yy.hiyo.channel.creator.widget.l(r13, r14.longValue()));
            RoomTrack.INSTANCE.otherOnMyMicShowReport();
            return;
        L10:
            if (r12.longValue() != r3) goto L11;
        L13:
            com.yy.base.logger.m.l("RoomCreateService", "requestSelectShowRoom onResponse start show", new Object[0]);
            this.h.run();
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ RoomCreateService b;

        public g(List r1, RoomCreateService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.utils.filestorage.b.l().D(!com.yy.base.g.f, com.yy.base.utils.json.a.o(this.a), RoomCreateService.d(this.b));
        }
    }

    static {
        d = new a(null);
    }

    public RoomCreateService() {
        this.a = kotlin.k.b(RoomCreateService$mData$2.INSTANCE);
        this.b = kotlin.k.b(RoomCreateService$mChannelTemplateRequestManager$2.INSTANCE);
        this.c = kotlin.k.b(RoomCreateService$channelRpcService$2.INSTANCE);
    }

    public static final /* synthetic */ void b(RoomCreateService r0, List r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ List c(RoomCreateService r0) {
        return r0.l();
    }

    public static final /* synthetic */ String d(RoomCreateService r0) {
        return r0.n();
    }

    public static final /* synthetic */ RoomCreateData e(RoomCreateService r0) {
        return r0.q();
    }

    public static final /* synthetic */ void f(RoomCreateService r0, List r1, List r2) {
        r0.t(r1, r2);
    }

    private final void h(List<Integer> r4) {
        String r0 = CommonExtensionsKt.h(d1.o("key_create_channel_tab_list" + com.yy.appbase.account.b.n()));
        if (r0 == null) goto L14;
        List r1 = com.yy.base.utils.json.a.i(r0, Integer.TYPE);
        if (r1 != null) goto L7;
    L10:
        boolean r2 = true;
    L11:
        if (r2 == true) goto L15;
        r4.clear();
        Intrinsics.checkNotNullExpressionValue(r1, "lastTabList");
        r4.addAll(r1);
        return;
    L15:
        return;
    L7:
        if (r1.isEmpty() == true) goto L10;
        r2 = false;
        goto L11
    }

    private final net.ihago.channel.srv.mgr.a i() {
        return (net.ihago.channel.srv.mgr.a) this.c.getValue();
    }

    @WorkerThread
    private final List<ChannelTemplateData> l() {
        com.yy.base.utils.filestorage.b r1 = com.yy.base.utils.filestorage.b.l();     // Catch: Exception -> L9
        if (com.yy.base.g.f == true) goto L6;
        boolean r2 = true;
    L7:
        List<ChannelTemplateData> r3 = com.yy.base.utils.json.a.i(r1.t(r2, n()), ChannelTemplateData.class);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "{\n        val templatesS…teData::class.java)\n    }");     // Catch: Exception -> L9
        return r3;
    L6:
        r2 = false;
    L9:
        e = move-exception;
        com.yy.base.logger.m.d("RoomCreateService", "getChannelTemplatesSync parse json string error: " + e, new Object[0]);
        return r.m();
    }

    private final String n() {
        return "channel_templates_" + com.yy.appbase.account.b.n() + ".json";
    }

    private final com.yy.hiyo.channel.creator.request.channeltemplate.a p() {
        return (com.yy.hiyo.channel.creator.request.channeltemplate.a) this.b.getValue();
    }

    private final RoomCreateData q() {
        return (RoomCreateData) this.a.getValue();
    }

    @MainThread
    private final void s(List<ChannelTemplateData> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new g(r5, this), 0, r0.a());
    }

    private final void t(List<ChannelTemplateData> r11, List<ChannelTemplateData> r12) {
        if ((!r12.isEmpty()) == false) goto L7;
        q().getChannelTemplateList().d(r12);
        s(r12);
        return;
    L7:
        if (r11.isEmpty() == false) goto L10;
        q().getChannelTemplateList().d(r.e(new ChannelTemplateData("default", null, null, null, null, null, null, 126, null)));
        return;
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void B3(@NotNull List<com.yy.hiyo.channel.creator.bean.e> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        q().getCurSeatPatternList().d(r2);
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void Hx(boolean r2) {
        q().setCreateChannel(r2);
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public boolean Ky() {
        return q().getLastPermission().samePermission(q().getCreatePermission());
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public int L() {
        return q().getRoleType();
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void NJ(@Nullable final Function1<? super List<FamilyTheme>, Unit> r4, @Nullable final Function2<? super Long, ? super String, Unit> r5) {
        net.ihago.channel.srv.mgr.a r0 = i();
        GetFamilyThemesReq r1 = new GetFamilyThemesReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().build()");
        r0.h(r1).a().a(new RoomCreateService$requestFamilyThemes$1(this, r4)).a(new RoomCreateService$requestFamilyThemes$2(r5));
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    @Nullable
    public com.yy.hiyo.channel.base.bean.create.a O2() {
        return q().getCreateChannelParam();
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void Rn() {
        q().setLastPermission(new RoomPermissionData(false, false, false, false, false, false));
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void VK(@NotNull com.yy.appbase.callback.b<List<ChannelTemplateData>> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        p().u(r2);
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void W5(@NotNull FragmentActivity r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r11, "context");
        com.yy.hiyo.channel.base.bean.create.a r0 = O2();
        Boolean r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.F;
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
        String r8 = "";
    L10:
        com.yy.base.logger.m.l("RoomCreateService", "requestCreatePermission pCid:" + r8, new Object[0]);
        com.yy.hiyo.channel.base.bean.create.a r4 = q().getCreateChannelParam();
        if (r4 == null) goto L13;
        r1 = Boolean.valueOf(r4.G);
    L13:
        boolean r6 = com.yy.appbase.extension.a.a(r1);
        if (r6 == false) goto L16;
        r3 = r8;
    L16:
        com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        LiveData<y0<ChannelPermissionData>> r5 = r7.HI(r6, true, true, r3);
        r5.j(r11, new e(r5, this, r6, r7, r8, r12));
        return;
    L9:
        r8 = r2;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void Wa(@NotNull com.yy.hiyo.channel.base.bean.create.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        q().setCreateChannelParam(r2);
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    @NotNull
    public RoomCreateData a() {
        return q();
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void ca(int r2) {
        q().setRoleType(r2);
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public int fI() {
        return q().getFirstRoomType();
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    @NotNull
    public ChannelCoverData h2() {
        return q().getChannelCoverData();
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public boolean hC() {
        return q().getCreateFromHomeBottom();
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public boolean hJ() {
        return q().isCreateChannel();
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    @NotNull
    public RoomPermissionData hj() {
        return q().getCreatePermission();
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void na(int r2) {
        RoomCreateData r0 = q();
        if (r2 != 0) goto L5;
        r2 = 0;
    L5:
        r0.setFirstRoomType(r2);
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void q6() {
        q().setLastPermission(q().getCreatePermission());
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void rD(@NotNull List<com.yy.hiyo.channel.creator.bean.e> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        q().getSupportSeatPatternList().d(r2);
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void sn(boolean r2) {
        q().setCreateFromHomeBottom(r2);
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void vc(@NotNull Context r4, @NotNull Runnable r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "runnable");
        GetMyShowRoomReq r0 = new GetMyShowRoomReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        com.yy.hiyo.proto.r.o().H(r0, new f(r4, r5));
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public boolean w8() {
        com.yy.hiyo.channel.base.bean.create.a r0 = q().getCreateChannelParam();
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.G);
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void wv(@NotNull String r3, @Nullable EnterParam.d r4) {
        Intrinsics.checkNotNullParameter(r3, "fromSource");
        com.yy.hiyo.channel.creator.bean.d r0 = (com.yy.hiyo.channel.creator.bean.d) com.yy.base.utils.json.a.j(d1.o("key_last_create_3d_fill_in_info"), com.yy.hiyo.channel.creator.bean.d.class);
        if (r0 != null) goto L5;
    L9:
        com.yy.hiyo.channel.base.bean.create.a r5 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().g(r3).d(r4).c();
        Message r6 = Message.obtain();
        r6.what = com.yy.appbase.a.d.V;
        r6.obj = r5;
        r6.arg1 = 7;
        com.yy.framework.core.v.r().v(r6);
        return;
    L5:
        if (TextUtils.isEmpty(r0.c()) == true) goto L9;
        if (TextUtils.isEmpty(r0.b()) == true) goto L9;
        Message r7 = Message.obtain();
        r7.what = com.yy.appbase.a.d.M0;
        Bundle r8 = new Bundle();
        r8.putString("gid", r0.b());
        r8.putBoolean("soloShowCreate", true);
        r7.setData(r8);
        com.yy.framework.core.v.r().v(r7);
    }

    @Override // com.yy.hiyo.channel.creator.service.c
    public void zq() {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new b(this), 0, r0.a());
    }
}
