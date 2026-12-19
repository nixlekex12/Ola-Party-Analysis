package tv.athena.live.component.business.roominfo;

import androidx.lifecycle.u;
import com.google.gson.e;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.h;
import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplate;
import com.yy.liveplatform.proto.nano.LpfUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.MessageBinding;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.roominfo.MicInfo;
import tv.athena.live.api.roominfo.RoomInfoApi;
import tv.athena.live.api.roominfo.RoomInfoWrapper;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;
import tv.athena.live.utils.r;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;
import tv.athena.service.api.event.ServiceBroadcastEvent;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class RoomInfoViewModel extends tv.athena.live.basesdk.thunderblotwrapper.a implements tv.athena.live.base.arch.d {
    private static final String k = null;
    public static final a l = null;
    private final ArrayList<RoomInfoApi.RoomInfoListener> a;
    private final tv.athena.live.component.business.roominfo.repository.a b;

    @NotNull
    private r<LpfLiveinfo.LiveInfo> c;
    private final ConcurrentHashMap<Integer, LpfLiveinterconnect.LiveInterconnectInfo> d;
    private final e e;
    private tv.athena.live.base.manager.a f;
    private final RoomInfoWrapper g;
    private long h;
    private Integer i;
    private u<Long> j;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean a(a r0, LpfLiveinterconnect.LiveInterconnectInfo r1, LpfLiveinterconnect.LiveInterconnectInfo r2) {
            return r0.b(r1, r2);
        }

        private final boolean b(LpfLiveinterconnect.LiveInterconnectInfo r8, LpfLiveinterconnect.LiveInterconnectInfo r9) {
            if (r8 == null) goto L21;
            if (r9 == null) goto L21;
            long r0 = r8.sid;
            if (r0 == 0) goto L21;
            long r4 = r9.sid;
            if (r4 == 0) goto L21;
            if (r0 != r4) goto L21;
            LpfUser.UserInfo r10 = r8.user;
            if (r10 == null) goto L21;
            LpfUser.UserInfo r11 = r9.user;
            if (r11 == null) goto L21;
            long r1 = r11.uid;
            if (r1 == 0) goto L21;
            long r12 = r10.uid;
            if (r12 == 0) goto L21;
            if (r12 != r1) goto L21;
            return true;
        L21:
            return false;
        }
    }

    @Metadata
    public static final class b implements IMessageCallback<LpfLiveroomtemplate.GetLiveRoomInfoResp> {
        final /* synthetic */ RoomInfoViewModel a;

        b(RoomInfoViewModel r1) {
            this.a = r1;
        }

        @NotNull
        public LpfLiveroomtemplate.GetLiveRoomInfoResp a() {
            return new LpfLiveroomtemplate.GetLiveRoomInfoResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            tv.athena.live.utils.a.f(RoomInfoViewModel.h(), "getLiveRoomInfo error reason = " + r3);
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveroomtemplate.GetLiveRoomInfoResp> r6) {
            Intrinsics.g(r6, "response");
            LpfLiveroomtemplate.GetLiveRoomInfoResp r7 = (LpfLiveroomtemplate.GetLiveRoomInfoResp) r6.getMessage();
            tv.athena.live.utils.a.f(RoomInfoViewModel.h(), "getLiveRoomInfo onMessageSuccess : [code : " + r7.code + "   [ timeStamp : " + r7.timestamp + "  [ lastTimeStamp : " + RoomInfoViewModel.g(this.a) + "] ");
            if (RoomInfoViewModel.g(this.a) <= r7.timestamp) goto L5;
            return;
        L5:
            RoomInfoViewModel.i(this.a, r7.liveRoomInfo);
            RoomInfoViewModel.j(this.a, r7.timestamp);
        }
    }

    @Metadata
    public static final class c implements IMessageCallback<LpfLiveinfo.GetLiveInfoByUidResp> {
        final /* synthetic */ IDataCallback a;

        c(IDataCallback r1) {
            this.a = r1;
        }

        @NotNull
        public LpfLiveinfo.GetLiveInfoByUidResp a() {
            return new LpfLiveinfo.GetLiveInfoByUidResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.d(RoomInfoViewModel.h(), "getLiveRoomInfoByUid fail", r3);
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinfo.GetLiveInfoByUidResp> r4) {
            Intrinsics.g(r4, "response");
            LpfLiveinfo.GetLiveInfoByUidResp r5 = (LpfLiveinfo.GetLiveInfoByUidResp) r4.getMessage();
            if (r5.code != 0) goto L7;
            LpfLiveinfo.LiveInfo r0 = r5.liveInfo;
            if (r0 == null) goto L7;
            tv.athena.live.utils.a.f(RoomInfoViewModel.h(), "getLiveRoomInfoByUid success,liveInfo:" + r0);
            IDataCallback r6 = this.a;
            Intrinsics.d(r0, "info");
            r6.onDataLoaded(r0);
            return;
        L7:
            tv.athena.live.utils.a.f(RoomInfoViewModel.h(), "getLiveRoomInfoByUid fail [ code : " + r5.code + " [message: " + r5.message + ']');
            IDataCallback r1 = this.a;
            int r2 = r5.code;
            String r7 = r5.message;
            Intrinsics.d(r7, "rsp.message");
            r1.onDataNotAvailable(r2, r7);
        }
    }

    @Metadata
    static final class d<T> implements u<Long> {
        final /* synthetic */ RoomInfoViewModel a;

        d(RoomInfoViewModel r1) {
            this.a = r1;
        }

        public final void a(@Nullable Long r4) {
            if (r4 == null) goto L5;
            this.a.m(r4);
            RoomInfoViewModel.k(this.a, r4.longValue());
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Long r1) {
            a(r1);
        }
    }

    static {
        l = new a(null);
        String r0 = RoomInfoViewModel.class.getSimpleName();
        Intrinsics.d(r0, "RoomInfoViewModel::class.java.simpleName");
        k = r0;
    }

    public RoomInfoViewModel() {
        this.a = new ArrayList();
        this.b = new tv.athena.live.component.business.roominfo.repository.a();
        this.c = new r();
        this.d = new ConcurrentHashMap();
        this.e = new e();
        this.g = new RoomInfoWrapper(0, 0, false, null, 0, null, null, 127, null);
        this.h = -1;
        this.j = new d(this);
    }

    private final void A(MicInfo r5) {
        String r0 = k;
        StringBuilder r1 = new StringBuilder();
        r1.append("notifyOutSide micInfo pos: ");
        r1.append(r5.getInfo().positionInfo.position);
        r1.append(" ; ");
        r1.append("uid: ");
        LpfUser.UserInfo r2 = r5.getInfo().user;
        if (r2 == null) goto L5;
        Long r3 = Long.valueOf(r2.uid);
    L6:
        r1.append(r3);
        r1.append(" ; status: ");
        r1.append(r5.getStatus());
        r1.append(" ; sid: ");
        r1.append(r5.getInfo().sid);
        tv.athena.live.utils.a.f(r0, r1.toString());
        Iterator<RoomInfoApi.RoomInfoListener> r4 = this.a.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        r4.next().onRoomInfoChange(r5);
        goto L8
    L10:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void B(LpfLiveroomtemplate.LiveRoomInfo r9) {
        boolean r4 = true;
        if (this.g.getSid() == r9.sid) goto L5;
        tv.athena.live.utils.a.f(k, "notifyRoomInfoBroadcastChange [lastSid : " + this.g.getSid() + "] [ newSid : " + r9.sid);
        this.g.setSid(r9.sid);
        boolean r0 = true;
    L6:
        RoomInfoWrapper r1 = this.g;
        LpfLiveinfo.ChannelLiveInfo r2 = r9.channelInfo;
        if (r2 == null) goto L9;
        String r3 = r2.uploadCoverUrl;
    L10:
        r1.setCoverUrl(r3);
        if (this.g.getAnchorLiveStatus() == r9.anchorLiveStatus) goto L14;
        tv.athena.live.utils.a.f(k, "notifyRoomInfoBroadcastChange [lastAnchorLiveStatus : " + this.g.getAnchorLiveStatus() + "] [ newAnchorLiveStatus : " + r9.anchorLiveStatus);
        this.g.setAnchorLiveStatus(r9.anchorLiveStatus);
        r0 = true;
    L14:
        if (this.g.getBusinessType() == r9.businessType) goto L16;
        tv.athena.live.utils.a.f(k, "notifyRoomInfoBroadcastChange [lastBusinessType : " + this.g.getBusinessType() + "] [ newBusinessType : " + r9.businessType + ']');
        this.g.setBusinessType(r9.businessType);
        r0 = true;
    L16:
        LpfLiveinfo.ChannelLiveInfo r5 = r9.channelInfo;
        if (r5 != null) goto L19;
    L24:
        LpfUser.UserInfo r6 = r9.anchorUserInfo;
        if (r6 != null) goto L27;
    L31:
        if (r0 == false) goto L36;
        Iterator<RoomInfoApi.RoomInfoListener> r10 = this.a.iterator();
    L34:
        if (r10.hasNext() == false) goto L38;
        r10.next().onRoomInfoStatusChange(this.g);
        goto L34
    L38:
        return;
    L36:
        return;
    L27:
        if (y(this.g.getAnchorInfo(), r6) == true) goto L29;
        tv.athena.live.utils.a.f(k, "notifyRoomInfoBroadcastChange [lastAnchorInfo : " + this.g.getAnchorInfo() + " ] [ newAnchorInfo : " + r6 + ']');
    L30:
        this.g.setAnchorInfo(r9.anchorUserInfo);
        r0 = r4;
        goto L31
    L29:
        r4 = r0;
        goto L30
    L19:
        if (this.g.getChannelClose() == r5.channelClose) goto L22;
        tv.athena.live.utils.a.f(k, "notifyRoomInfoBroadcastChange [lastChannelClose : " + this.g.getChannelClose() + "] [ newChannelClose : " + r5.channelClose + ']');
        this.g.setChannelClose(r9.channelInfo.channelClose);
    L22:
        if (this.g.getTitle().equals(r5.title) == true) goto L24;
        tv.athena.live.utils.a.f(k, "notifyRoomInfoBroadcastChange channelTitle : " + r9.channelInfo.title);
        RoomInfoWrapper r7 = this.g;
        String r8 = r9.channelInfo.title;
        Intrinsics.d(r8, "roomInfo.channelInfo.title");
        r7.setTitle(r8);
        r0 = true;
        goto L24
    L9:
        r3 = null;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    private final void D(LpfLiveinterconnect.LiveInterconnectInfo r7) {
        int r0 = r7.positionInfo.position;
        LpfLiveinterconnect.LiveInterconnectInfo r1 = this.d.get(Integer.valueOf(r0));
        String r2 = k;
        tv.athena.live.utils.a.f(r2, "\n\n*********************************************************************************");
        StringBuilder r3 = new StringBuilder();
        r3.append("updateLinkMicInfo,更新麦位各种状态 位置 [position: ");
        r3.append(r0);
        r3.append("] [uid: ");
        LpfUser.UserInfo r4 = r7.user;
        if (r4 == null) goto L5;
        Long r5 = Long.valueOf(r4.uid);
    L6:
        r3.append(r5);
        r3.append(']');
        tv.athena.live.utils.a.f(r2, r3.toString());
        tv.athena.live.utils.a.f(r2, "updateLinkMicInfo 麦位上一次存储的信息 ：[lastItem:\n " + r1 + ']');
        tv.athena.live.utils.a.f(r2, "updateLinkMicInfo 麦位最新存储的信息 ： [newItem:\n " + r7 + ']');
        tv.athena.live.utils.a.f(r2, "*********************************************************************************");
        r(r1, r7);
        v(r1, r7);
        t(r1, r7);
        u(r1, r7);
        s(r1, r7);
        this.d.put(Integer.valueOf(r0), r7);
        return;
    L5:
        r5 = null;
        goto L6
    }

    private final void E(long r5) {
        tv.athena.live.utils.a.f(k, "updateRoomInfoWrapperSid [commonSid :" + r5 + "] -- [roomInfoWrapper.sid : " + this.g.getSid() + ']');
        if (r5 == this.g.getSid()) goto L8;
        this.g.setSid(r5);
        Iterator<RoomInfoApi.RoomInfoListener> r6 = this.a.iterator();
    L6:
        if (r6.hasNext() == false) goto L10;
        r6.next().onRoomInfoStatusChange(this.g);
        goto L6
    L10:
        return;
    }

    public static final /* synthetic */ long g(RoomInfoViewModel r2) {
        return r2.h;
    }

    public static final /* synthetic */ String h() {
        return k;
    }

    public static final /* synthetic */ void i(RoomInfoViewModel r0, LpfLiveroomtemplate.LiveRoomInfo r1) {
        r0.w(r1);
    }

    public static final /* synthetic */ void j(RoomInfoViewModel r0, long r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void k(RoomInfoViewModel r0, long r1) {
        r0.E(r1);
    }

    private final String p(int r3) {
        switch(r3) {
            case 1: goto L10;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            case 7: goto L4;
            default: goto L12;
        };
    L4:
        return "4G";
    L5:
        return "3G";
    L6:
        return "2G";
    L7:
        return "MOBILE(未识别的移动网络)";
    L8:
        return "WIFI";
    L9:
        return "CABLE(有线网络)";
    L10:
        return "DISCONNECTED";
    L12:
        return "UNKNOWN(" + r3 + ')';
    }

    private final void q(LpfLiveroomtemplate.LiveRoomInfo r4) {
        if (r4.liveViewModule != null) goto L6;
        tv.athena.live.utils.a.f(k, "handleLiveViewModule 处理观看模块 roomInfo.liveViewModule == null");
        return;
    L6:
        tv.athena.live.utils.a.f(k, "handleLiveViewModule  观看模块 [ type : " + r4.liveViewModule.type);
        LpfLiveroomtemplate.LiveViewModule r5 = r4.liveViewModule;
        int r0 = r5.type;
        if (r0 != 0) goto L9;
        List<LpfLiveinterconnect.LiveInterconnectInfo> r6 = new ArrayList();
    L23:
        z(r6);
        return;
    L9:
        if (r0 != 1) goto L11;
        LpfLiveinterconnect.LiveInterconnectingInfo r7 = (LpfLiveinterconnect.LiveInterconnectingInfo) this.e.l(r5.info, LpfLiveinterconnect.LiveInterconnectingInfo.class);
        if (r7 == null) goto L26;
        LpfLiveinterconnect.LiveInterconnectInfo[] r8 = r7.connectInfos;
        Intrinsics.d(r8, "info.connectInfos");
        r6 = j.h0(r8);
        goto L23
    L26:
        return;
    L11:
        if (r0 != 2) goto L27;
        LpfLiveroomtemplate.LiveInterConnectingViewInfo r9 = (LpfLiveroomtemplate.LiveInterConnectingViewInfo) this.e.l(r5.info, LpfLiveroomtemplate.LiveInterConnectingViewInfo.class);
        if (r9 == null) goto L16;
        LpfLiveinterconnect.LiveInterconnectingInfo r1 = r9.connectingInfo;
    L17:
        if (r1 == null) goto L25;
        LpfLiveinterconnect.LiveInterconnectInfo[] r10 = r9.connectingInfo.connectInfos;
        Intrinsics.d(r10, "info.connectingInfo.connectInfos");
        r6 = j.h0(r10);
        goto L23
    L25:
        return;
    L16:
        r1 = null;
        goto L17
    }

    private final void r(LpfLiveinterconnect.LiveInterconnectInfo r6, LpfLiveinterconnect.LiveInterconnectInfo r7) {
        String r0 = k;
        StringBuilder r1 = new StringBuilder();
        r1.append("handlePositionMediaType uid=");
        Integer r2 = null;
        if (r7 == null) goto L7;
        LpfUser.UserInfo r3 = r7.user;
        if (r3 == null) goto L7;
        Long r4 = Long.valueOf(r3.uid);
    L8:
        r1.append(r4);
        r1.append(" mediaType=");
        if (r7 == null) goto L11;
        r2 = Integer.valueOf(r7.mediaType);
    L11:
        r1.append(r2.intValue());
        tv.athena.live.utils.a.f(r0, r1.toString());
        if (r6 != null) goto L14;
        return;
    L14:
        if (r6.mediaType == r7.mediaType) goto L18;
        A(new MicInfo(r7, MicInfo.MicStatus.MEDIA_TYPE_CHANGE));
        return;
    L18:
        return;
    L7:
        r4 = null;
        goto L8
    }

    private final void s(LpfLiveinterconnect.LiveInterconnectInfo r5, LpfLiveinterconnect.LiveInterconnectInfo r6) {
        Integer r0 = null;
        if (r5 == null) goto L5;
        LpfUser.UserInfo r1 = r5.user;
    L6:
        if (r1 == null) goto L8;
    L14:
        LpfUser.UserInfo r2 = r6.user;
        if (r2 == null) goto L25;
        if (r5 == null) goto L20;
        LpfUser.UserInfo r7 = r5.user;
        if (r7 == null) goto L20;
        String r8 = r7.toString();
    L22:
        if (kotlin.text.h.A(r8, r2.toString(), false, 2, null) == true) goto L26;
        tv.athena.live.utils.a.f(k, "handlePositionMicInfoExtend 通知麦位用户 拓展字段变化 ");
        A(new MicInfo(r6, MicInfo.MicStatus.MIC_USER_INFO_CHANGE));
        return;
    L26:
        return;
    L20:
        r8 = null;
        goto L22
    L25:
        return;
    L8:
        if (r6.user == null) goto L14;
        String r9 = k;
        StringBuilder r3 = new StringBuilder();
        r3.append("handlePositionMicInfoExtend 处理麦位拓展字段 [position: ");
        LpfLiveinterconnect.LivePositionInfo r4 = r6.positionInfo;
        if (r4 == null) goto L12;
        r0 = Integer.valueOf(r4.position);
    L12:
        r3.append(r0);
        r3.append(']');
        tv.athena.live.utils.a.f(r9, r3.toString());
        A(new MicInfo(r6, MicInfo.MicStatus.MIC_USER_INFO_CHANGE));
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void t(LpfLiveinterconnect.LiveInterconnectInfo r5, LpfLiveinterconnect.LiveInterconnectInfo r6) {
        int r0 = r6.positionInfo.positionStatus;
        if (r5 == null) goto L7;
        LpfLiveinterconnect.LivePositionInfo r7 = r5.positionInfo;
        if (r7 == null) goto L7;
        Integer r8 = Integer.valueOf(r7.positionStatus);
    L8:
        tv.athena.live.utils.a.f(k, "handlePositionStatus 处理麦位情况 [ lastPositionStatus: " + r8 + " ] [ currentPositionStatus : " + r0 + ']');
        if (r8 != null) goto L12;
    L14:
        if (r0 != 0) goto L16;
        MicInfo r9 = new MicInfo(r6, MicInfo.MicStatus.MIC_EMPTY);
    L26:
        A(r9);
        return;
    L16:
        if (r0 != 1) goto L18;
        A(new MicInfo(r6, MicInfo.MicStatus.AUDIO_OPEN));
        r9 = new MicInfo(r6, MicInfo.MicStatus.MIC_UNLOCK);
        goto L26
    L18:
        if (r0 != 2) goto L20;
        r9 = new MicInfo(r6, MicInfo.MicStatus.MIC_LOCKED);
        goto L26
    L20:
        if (r0 != 3) goto L28;
        r9 = new MicInfo(r6, MicInfo.MicStatus.AUDIO_CLOSE);
        goto L26
    L28:
        return;
    L12:
        if (r8.intValue() != r0) goto L14;
        return;
    L7:
        r8 = null;
        goto L8
    }

    private final void u(LpfLiveinterconnect.LiveInterconnectInfo r4, LpfLiveinterconnect.LiveInterconnectInfo r5) {
        if (r5.liveStatus == 1) goto L7;
        String r6 = k;
        StringBuilder r0 = new StringBuilder();
        r0.append("handlePositionStreamStatus 处理麦位处于前后台情况 position ");
        r0.append(r5.positionInfo.position);
        String r7 = " the liveStatus is not living";
    L5:
        r0.append(r7);
        tv.athena.live.utils.a.f(r6, r0.toString());
        return;
    L7:
        if (r4 != null) goto L9;
    L11:
        tv.athena.live.utils.a.f(k, "handlePositionStreamStatus 处理麦位处于前后台情况 position " + r5.positionInfo.position + " clientStream " + r5.clientStreamStatus);
        if (r5.clientStreamStatus != 0) goto L15;
        A(new MicInfo(r5, MicInfo.MicStatus.MIC_FOREGROUND));
    L15:
        if (r5.clientStreamStatus != 2) goto L18;
        A(new MicInfo(r5, MicInfo.MicStatus.MIC_BACKGROUND));
        return;
    L18:
        return;
    L9:
        if (r5.clientStreamStatus != r4.clientStreamStatus) goto L11;
        r6 = k;
        r0 = new StringBuilder();
        r0.append("handlePositionStreamStatus 处理麦位处于前后台情况 position ");
        r0.append(r5.positionInfo.position);
        r7 = " the same clientStream";
        goto L5
    }

    private final void v(LpfLiveinterconnect.LiveInterconnectInfo r7, LpfLiveinterconnect.LiveInterconnectInfo r8) {
        String r0 = k;
        StringBuilder r1 = new StringBuilder();
        r1.append("************ handlePositionVideoStatus 视频模块 pos=");
        r1.append(r8.positionInfo.position);
        r1.append(' ');
        r1.append("lastItem=");
        Integer r3 = null;
        if (r7 == null) goto L7;
        LpfUser.UserInfo r4 = r7.user;
        if (r4 == null) goto L7;
        Long r5 = Long.valueOf(r4.uid);
    L8:
        r1.append(r5);
        r1.append(" lastStatus=");
        if (r7 == null) goto L11;
        Integer r6 = Integer.valueOf(r7.liveStatus);
    L12:
        r1.append(r6);
        r1.append(" ;");
        r1.append(" curItem=");
        LpfUser.UserInfo r9 = r8.user;
        if (r9 == null) goto L15;
        Long r10 = Long.valueOf(r9.uid);
    L16:
        r1.append(r10);
        r1.append(' ');
        r1.append(" curStatus=");
        r1.append(r8.liveStatus);
        tv.athena.live.utils.a.f(r0, r1.toString());
        if (r7 != null) goto L31;
        int r11 = r8.liveStatus;
        if (r11 == 0) goto L25;
        if (r11 == 1) goto L23;
        return;
    L23:
        if (r8.user == null) goto L56;
        A(new MicInfo(r8, MicInfo.MicStatus.VIDEO_OPEN));
        return;
    L56:
        return;
    L25:
        StringBuilder r12 = new StringBuilder();
        r12.append("handlePositionVideoStatus 位置 ");
        LpfLiveinterconnect.LivePositionInfo r13 = r8.positionInfo;
        if (r13 == null) goto L28;
        r3 = Integer.valueOf(r13.position);
    L28:
        r12.append(r3);
        r12.append(" not in live");
        tv.athena.live.utils.a.f(r0, r12.toString());
        return;
    L31:
        if (a.a(l, r7, r8) == false) goto L48;
        int r2 = r8.liveStatus;
        int r14 = r7.liveStatus;
        if (r2 != r14) goto L36;
        tv.athena.live.utils.a.f(r0, "handlePositionVideoStatus 视频模块 same person but status not change");
        return;
    L36:
        if (r2 == r14) goto L59;
        if (r2 == 0) goto L44;
        if (r2 == 1) goto L41;
        return;
    L41:
        if (r8.user == null) goto L60;
        A(new MicInfo(r8, MicInfo.MicStatus.VIDEO_OPEN));
        return;
    L60:
        return;
    L44:
        if (r7.user == null) goto L62;
        A(new MicInfo(r7, MicInfo.MicStatus.VIDEO_CLOSE));
        return;
    L62:
        return;
    L59:
        return;
    L48:
        if (r7.user == null) goto L51;
        tv.athena.live.utils.a.f(r0, "handlePositionVideoStatus 视频模块 通知关闭上一个连麦者视频模块 name=" + r7.user.uid);
        A(new MicInfo(r7, MicInfo.MicStatus.VIDEO_CLOSE));
    L51:
        if (r8.liveStatus == 1) goto L53;
        return;
    L53:
        if (r8.user == null) goto L65;
        tv.athena.live.utils.a.f(r0, "handlePositionVideoStatus 视频模块 通知打开新的连麦者视频模块");
        A(new MicInfo(r8, MicInfo.MicStatus.VIDEO_OPEN));
        return;
    L65:
        return;
    L15:
        r10 = null;
        goto L16
    L11:
        r6 = null;
    L7:
        r5 = null;
        goto L8
    }

    private final void w(LpfLiveroomtemplate.LiveRoomInfo r8) {
        if (r8 != null) goto L6;
        tv.athena.live.utils.a.f(k, "handleRoomInfoUpdate roomInfo == null");     // Catch: Exception -> L28
        return;
    L6:
        if (this.a.isEmpty() == false) goto L9;
        tv.athena.live.utils.a.f(k, "handleRoomInfoUpdate mRoomInfoListeners isEmpty");     // Catch: Exception -> L28
        return;
    L9:
        long r0 = r8.sid;     // Catch: Exception -> L28
        tv.athena.live.base.manager.a r2 = this.f;     // Catch: Exception -> L28
        Long r3 = null;
        if (r2 == null) goto L12;
        Long r4 = r2.d();     // Catch: Exception -> L28
    L14:
        if (r4 != null) goto L17;
    L18:
        String r1 = k;     // Catch: Exception -> L28
        StringBuilder r5 = new StringBuilder();     // Catch: Exception -> L28
        r5.append("handleRoomInfoUpdate is not the same sid ");     // Catch: Exception -> L28
        r5.append("[roomInfo.sid : ");     // Catch: Exception -> L28
        r5.append(r8.sid);     // Catch: Exception -> L28
        r5.append("] ");     // Catch: Exception -> L28
        r5.append("[mCommonViewModel.sid : ");     // Catch: Exception -> L28
        tv.athena.live.base.manager.a r9 = this.f;     // Catch: Exception -> L28
        if (r9 == null) goto L21;
        r3 = r9.d();     // Catch: Exception -> L28
    L21:
        r5.append(r3);     // Catch: Exception -> L28
        r5.append(']');     // Catch: Exception -> L28
        tv.athena.live.utils.a.f(r1, r5.toString());     // Catch: Exception -> L28
        return;
    L17:
        if (r0 != r4.longValue()) goto L18;
        tv.athena.live.utils.a.f(k, "handleRoomInfoUpdate 当前房间房主的 uid [anchorUid : " + r8.anchorUid + ']');     // Catch: Exception -> L28
        tv.athena.live.base.manager.a r6 = this.f;     // Catch: Exception -> L28
        if (r6 == null) goto L26;
        r6.o(Long.valueOf(r8.anchorUid));     // Catch: Exception -> L28
    L26:
        q(r8);     // Catch: Exception -> L28
        B(r8);     // Catch: Exception -> L28
        return;
    L12:
        r4 = null;
    L28:
        e = move-exception;
        e.printStackTrace();
        tv.athena.live.utils.a.d(k, "handleRoomInfoUpdate error", e);
    }

    private final void x() {
        tv.athena.live.base.manager.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.g(this.j);
        return;
    }

    private final boolean y(LpfUser.UserInfo r4, LpfUser.UserInfo r5) {
        if (r4 != null) goto L4;
        return false;
    L4:
        if (r4.uid != r5.uid) goto L9;
        return true;
    L9:
        return false;
    }

    private final void z(List<LpfLiveinterconnect.LiveInterconnectInfo> r7) {
        if (r7 != null) goto L6;
        tv.athena.live.utils.a.f(k, "notifyLinkMicChange 通知麦位列表数据更新 newLiveInterConnectInfo == null");
        return;
    L6:
        if (r7.isEmpty() == false) goto L18;
        tv.athena.live.utils.a.f(k, "notifyLinkMicChange, 麦位列表数据为空 streamer is over");
        Iterator<LpfLiveinterconnect.LiveInterconnectInfo> r8 = this.d.values().iterator();
    L9:
        if (r8.hasNext() == false) goto L15;
        LpfLiveinterconnect.LiveInterconnectInfo r0 = r8.next();
        if (r0.liveStatus != 1) goto L9;
        if (r0.user == null) goto L9;
        Intrinsics.d(r0, "item");
        A(new MicInfo(r0, MicInfo.MicStatus.VIDEO_CLOSE));
        goto L9
    L15:
        this.d.clear();
        return;
    L18:
        if (this.d.size() <= r7.size()) goto L25;
        int r1 = this.d.size();
        String r2 = k;
        tv.athena.live.utils.a.f(r2, "Crop mLastLinkMicInfoList because callBack size changed[" + this.d.size() + " to " + r7.size() + ']');
        tv.athena.live.utils.a.f(r2, "**********************");
    L20:
        if (r1 < 1) goto L24;
        if (this.d.size() <= r7.size()) goto L24;
        this.d.remove(Integer.valueOf(r1));
        tv.athena.live.utils.a.f(k, "Del invalid position=" + r1);
        r1 = r1 + (-1);
    L24:
        tv.athena.live.utils.a.f(k, "**********************");
    L25:
        Iterator<LpfLiveinterconnect.LiveInterconnectInfo> r9 = r7.iterator();
    L27:
        if (r9.hasNext() == false) goto L29;
        D(r9.next());
        goto L27
    }

    public final void C(@NotNull RoomInfoComponent r4) {
        Intrinsics.g(r4, "component");
        tv.athena.live.utils.a.f(k, "onCreate(" + r4 + ')');
        tv.athena.core.sly.a.a.b(this);
        tv.athena.live.base.manager.d r5 = r4.c();
        if (r5 == null) goto L5;
        tv.athena.live.base.manager.a r6 = r5.b();
    L6:
        this.f = r6;
        tv.athena.live.basesdk.thunderblotwrapper.e.h.c().g(this);
        x();
        return;
    L5:
        r6 = null;
        goto L6
    }

    public final void addRoomInfoListener(@Nullable RoomInfoApi.RoomInfoListener r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (this.a.contains(r4) == true) goto L8;
        tv.athena.live.utils.a.f(k, "addRoomInfoListener " + r4);
        this.a.add(r4);
        return;
    }

    @MessageBinding
    public final void appStatus(@NotNull ApplicationStatus r4) {
        Intrinsics.g(r4, "applicationStatus");
        String r0 = k;
        tv.athena.live.utils.a.f(r0, "appStatus [status : " + r4.a() + ']');
        int r5 = tv.athena.live.component.business.roominfo.b.a[r4.a().ordinal()];
        if (r5 != 1) goto L5;
        tv.athena.live.utils.a.f(r0, "appOnBackground");
        return;
    L5:
        if (r5 != 2) goto L15;
        tv.athena.live.utils.a.f(r0, "appOnForeground");
        tv.athena.live.base.manager.a r6 = this.f;
        if (r6 == null) goto L10;
        Long r7 = r6.d();
    L11:
        m(r7);
        return;
    L10:
        r7 = null;
        goto L11
    }

    public final void getLiveRoomInfoByUid(long r3, int r5, @NotNull IDataCallback<LpfLiveinfo.LiveInfo> r6) {
        Intrinsics.g(r6, "callback");
        this.b.a(r3, r5, new c(r6));
    }

    @androidx.annotation.Nullable
    @Nullable
    public final LpfLiveinterconnect.LiveInterconnectInfo getMicInfo(int r2) {
        return this.d.get(Integer.valueOf(r2));
    }

    @NotNull
    public final Map<Integer, LpfLiveinterconnect.LiveInterconnectInfo> getMicInfos() {
        tv.athena.live.utils.a.f(k, "getRoomInfoWrapper " + this.g);
        return this.d;
    }

    @NotNull
    public final RoomInfoWrapper getRoomInfoWrapper() {
        tv.athena.live.utils.a.f(k, "getRoomInfoWrapper " + this.g);
        return this.g;
    }

    public final void l() {
        tv.athena.live.utils.a.f(k, "destroy");
        tv.athena.core.sly.a.a.c(this);
        tv.athena.live.basesdk.thunderblotwrapper.e.h.c().i(this);
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final void m(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r7v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    public final boolean n(long r7) {
        Iterator<LpfLiveinterconnect.LiveInterconnectInfo> r0 = this.d.values().iterator();
    L3:
        boolean r2 = false;
        if (r0.hasNext() == false) goto L15;
        LpfLiveinterconnect.LiveInterconnectInfo r1 = r0.next();
        LpfUser.UserInfo r3 = r1.user;
        if (r3 == null) goto L3;
        if (r3.uid != r7) goto L3;
        tv.athena.live.utils.a.f(k, "getLiveStatusByUid " + r1.liveStatus);
        int r4 = r1.liveStatus;
        if (r4 == 0) goto L14;
        r2 = true;
        if (r4 != 1) goto L3;
    L14:
        return r2;
    L15:
        tv.athena.live.utils.a.f(k, "getLiveStatusByUid does not have");
        return false;
    }

    @NotNull
    public final r<LpfLiveinfo.LiveInfo> o() {
        return this.c;
    }

    @MessageBinding
    public final void onBroadcastGroupEvent(@Nullable ServiceBroadcastEvent r6) {
        if (r6 != null) goto L16;
        return;
    L16:
    L13:
        e = move-exception;
        e.printStackTrace();
        return;
    L5:
        if (Intrinsics.c("updateLiveRoomInfoBroadcast", r6.getFuncName()) == false) goto L18;
        LpfLiveroomtemplate.UpdateLiveRoomInfoBroadcast r7 = LpfLiveroomtemplate.UpdateLiveRoomInfoBroadcast.parseFrom(r6.getMessage());     // Catch: InvalidProtocolBufferNanoException -> L13
        if (r7 == null) goto L19;
        tv.athena.live.utils.a.f(k, "onBroadcastGroupEvent [ timeStamp : " + r7.timestamp + "]  [lastTimeStamp : " + this.h + "] ");     // Catch: InvalidProtocolBufferNanoException -> L13
        if (this.h <= r7.timestamp) goto L11;
        return;
    L11:
        w(r7.liveRoomInfo);     // Catch: InvalidProtocolBufferNanoException -> L13
        this.h = r7.timestamp;     // Catch: InvalidProtocolBufferNanoException -> L13
        return;
    L19:
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onNetworkTypeChanged(int r6) {
        String r0 = k;
        tv.athena.live.utils.a.f(r0, "onNetType: " + p(r6));
        Integer r1 = this.i;
        boolean r2 = false;
        if (r1 != null) goto L6;
    L7:
        Integer r3 = this.i;
        if (r3 != null) goto L11;
    L13:
        boolean r4 = false;
    L16:
        if (r6 != 3) goto L18;
    L23:
        r2 = true;
    L24:
        if (r4 == false) goto L27;
        if (r2 == false) goto L27;
        tv.athena.live.utils.a.f(r0, "Update roomInfo with network valid");
        m(Long.valueOf(this.g.getSid()));
    L27:
        this.i = Integer.valueOf(r6);
        return;
    L18:
        if (r6 == 2) goto L23;
        if (r6 == 6) goto L23;
        if (r6 != 7) goto L24;
    L11:
        if (r3.intValue() != 5) goto L13;
    L14:
        r4 = true;
        goto L16
    L6:
        if (r1.intValue() == 1) goto L14;
        goto L7
    }

    public final void removeRoomInfoListener(@Nullable RoomInfoApi.RoomInfoListener r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (this.a.contains(r4) == false) goto L8;
        tv.athena.live.utils.a.f(k, "removeRoomInfoListener " + r4);
        this.a.remove(r4);
        return;
    }
}
