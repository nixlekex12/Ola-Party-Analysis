package tv.athena.live.component.business.roomInfov2;

import android.text.TextUtils;
import androidx.lifecycle.u;
import com.google.protobuf.nano.h;
import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.MessageBinding;
import tv.athena.live.api.roominfov2.RoomInfoV2Api;
import tv.athena.live.base.LiveRoomBzMode;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;
import tv.athena.live.basesdk.thunderblotwrapper.e;
import tv.athena.live.utils.j;
import tv.athena.live.utils.l;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;
import tv.athena.service.api.event.ServiceBroadcastEvent;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class RoomInfoV2ViewModel extends tv.athena.live.basesdk.thunderblotwrapper.a implements tv.athena.live.base.arch.d {
    public static final a g = null;
    private long a;
    private final ArrayList<RoomInfoV2Api.RoomInfoV2Listener> b;
    private RoomInfoV2Component c;
    private final u<String> d;
    private final u<Boolean> e;
    private LpfLiveroomtemplateV2.LiveRoomInfoV2 f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends l.f<LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2> {
        final /* synthetic */ RoomInfoV2ViewModel b;

        b(RoomInfoV2ViewModel r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2 a() {
            return new LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "getLiveRoomInfoRespV2 onMessageFail(" + r2 + ')');
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2> r5) {
            Intrinsics.g(r5, "response");
            tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "getLiveRoomInfoRespV2 onMessageSuccess " + ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r5.getMessage()).code);
            if (((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r5.getMessage()).code != 0) goto L7;
            long r0 = ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r5.getMessage()).timestamp;
            RoomInfoV2ViewModel.h(this.b, "onRequest", ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r5.getMessage()).liveRoomInfo, r0);
            return;
        }
    }

    @Metadata
    static final class c<T> implements u<Boolean> {
        final /* synthetic */ RoomInfoV2ViewModel a;

        c(RoomInfoV2ViewModel r1) {
            this.a = r1;
        }

        public final void a(@Nullable Boolean r9) {
            tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "observerHasRegisterBroadcastFlag " + r9 + ' ');
            if (Intrinsics.c(r9, Boolean.TRUE) == false) goto L15;
            RoomInfoV2Component r10 = RoomInfoV2ViewModel.g(this.a);
            if (r10 == null) goto L11;
            tv.athena.live.base.manager.d r11 = r10.c();
            if (r11 == null) goto L11;
            tv.athena.live.base.manager.a r12 = r11.b();
            if (r12 == null) goto L11;
            String r13 = r12.e();
        L12:
            if (r13 == null) goto L16;
            tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "observerHasRegisterBroadcastFlag [sid: " + r13 + ']');
            j r0 = j.c;
            LpfLiveroomtemplateV2.LiveRoomInfoV2 r3 = r0.d().get(r13);
            tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "observerHasRegisterBroadcastFlag [mCacheTimeStamp :" + r0.e() + "] [cacheContainer: " + r0.d().containsKey(r13));
            RoomInfoV2ViewModel.h(this.a, "observerHasRegisterBroadcastFlag", r3, r0.e());
            this.a.getLiveRoomInfoRespV2(r13);
            return;
        L16:
            return;
        L11:
            r13 = null;
            goto L12
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Boolean r1) {
            a(r1);
        }
    }

    @Metadata
    static final class d<T> implements u<String> {
        final /* synthetic */ RoomInfoV2ViewModel a;

        d(RoomInfoV2ViewModel r1) {
            this.a = r1;
        }

        public final void a(@Nullable String r7) {
            if (r7 == null) goto L5;
            tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "observerStreamRoomId " + r7 + ' ');
            j r0 = j.c;
            LpfLiveroomtemplateV2.LiveRoomInfoV2 r2 = r0.d().get(r7);
            tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "observerStreamRoomId [mCacheTimeStamp :" + r0.e() + "] ");
            RoomInfoV2ViewModel.h(this.a, "onCreate", r2, r0.e());
            RoomInfoV2ViewModel r1 = this.a;
            Intrinsics.d(r7, "it");
            r1.getLiveRoomInfoRespV2(r7);
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(String r1) {
            a(r1);
        }
    }

    static {
        g = new a(null);
    }

    public RoomInfoV2ViewModel() {
        this.a = -1;
        this.b = new ArrayList();
        this.d = new d(this);
        this.e = new c(this);
    }

    public static final /* synthetic */ RoomInfoV2Component g(RoomInfoV2ViewModel r0) {
        return r0.c;
    }

    public static final /* synthetic */ void h(RoomInfoV2ViewModel r0, String r1, LpfLiveroomtemplateV2.LiveRoomInfoV2 r2, long r3) {
        r0.j(r1, r2, r3);
    }

    private final void j(String r8, LpfLiveroomtemplateV2.LiveRoomInfoV2 r9, long r10) {
        if (r9 != null) goto L7;
        StringBuilder r11 = new StringBuilder();
        r11.append("handleLiveRoomInfoV2 from:");
        r11.append(r8);
        r11.append(",roomInfoV2 = null");
    L5:
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", r11.toString());
        return;
    L7:
        RoomInfoV2Component r2 = this.c;
        String r3 = null;
        if (r2 == null) goto L14;
        tv.athena.live.base.manager.d r4 = r2.c();
        if (r4 == null) goto L14;
        tv.athena.live.base.manager.a r5 = r4.b();
        if (r5 == null) goto L14;
        String r6 = r5.e();
    L15:
        LpfLiveinfo.ChannelLiveInfo r7 = r9.channelInfo;
        if (r7 == null) goto L18;
        r3 = r7.streamRoomId;
    L18:
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "onBroadcast RoomInfoV2Event from:" + r8 + " [currentStreamSid : " + r6 + " ] ; [broadcastStreamRoomId : " + r3 + ']');
        if ((!Intrinsics.c(r6, r3)) == false) goto L22;
        return;
    L22:
        if (this.a <= r10) goto L24;
        r11 = new StringBuilder();
        r11.append("handleLiveRoomInfoV2 from:");
        r11.append(r8);
        r11.append(",lastTimeStamp > timeStamp:");
        r11.append(this.a);
        r11.append(',');
        r11.append(r10);
        goto L5
    L24:
        this.a = r10;
        if (Intrinsics.c(tv.athena.live.component.business.activitybar.webview.util.b.a(this.f), tv.athena.live.component.business.activitybar.webview.util.b.a(r9)) == false) goto L27;
        StringBuilder r12 = new StringBuilder();
        r12.append("handleLiveRoomInfoV2 from:");
        r12.append(r8);
        r12.append(',');
        r12.append(this.a);
        r12.append(',');
        r12.append(r10);
        r12.append(",mCacheLiveRoomInfoV2 == roomInfoV2");
    L28:
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", r12.toString());
        handleRoomInfoV2(r9);
        LpfLiveinfo.ChannelLiveInfo r13 = r9.channelInfo;
        if (r13 == null) goto L32;
        HashMap<String, LpfLiveroomtemplateV2.LiveRoomInfoV2> r14 = j.c.d();
        String r15 = r13.streamRoomId;
        Intrinsics.d(r15, "it.streamRoomId");
        r14.put(r15, r9);
        return;
    L32:
        return;
    L27:
        this.f = r9;
        r12 = new StringBuilder();
        r12.append("handleLiveRoomInfoV2 from:");
        r12.append(r8);
        r12.append(',');
        r12.append(this.a);
        r12.append(',');
        r12.append(r10);
        r12.append(',');
        r12.append(r9);
    L14:
        r6 = null;
        goto L15
    }

    public final void addRoomInfoV2Listener(@NotNull RoomInfoV2Api.RoomInfoV2Listener r3) {
        Intrinsics.g(r3, "roomInfoV2Listener");
        if (this.b.contains(r3) == true) goto L6;
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "addStreamInfoListener : " + r3);
        this.b.add(r3);
        return;
    }

    @MessageBinding
    public final void appStatus(@NotNull ApplicationStatus r3) {
        Intrinsics.g(r3, "applicationStatus");
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "appStatus [status : " + r3.a() + ']');
        if (tv.athena.live.component.business.roomInfov2.b.a[r3.a().ordinal()] != 2) goto L16;
        RoomInfoV2Component r4 = this.c;
        if (r4 == null) goto L13;
        tv.athena.live.base.manager.a r5 = r4.c().b();
        if (r5 == null) goto L14;
        String r6 = r5.e();
        if (r6 == null) goto L15;
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "appOnForeground getLiveRoomInfoRespV2");
        getLiveRoomInfoRespV2(r6);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    public final void getLiveRoomInfoRespV2(@NotNull String r6) {
        Intrinsics.g(r6, "streamRoomId");
        LpfLiveroomtemplateV2.GetLiveRoomInfoReqV2 r0 = new LpfLiveroomtemplateV2.GetLiveRoomInfoReqV2();
        RoomInfoV2Component r1 = this.c;
        Boolean r2 = null;
        if (r1 == null) goto L7;
        tv.athena.live.base.manager.d r3 = r1.c();
        if (r3 == null) goto L7;
        LiveRoomBzMode r4 = r3.d();
    L8:
        RoomInfoV2Component r5 = this.c;
        if (r5 == null) goto L16;
        tv.athena.live.base.manager.d r7 = r5.c();
        if (r7 == null) goto L16;
        tv.athena.live.base.manager.a r8 = r7.b();
        if (r8 == null) goto L16;
        r2 = r8.a();
    L16:
        if (r4 != LiveRoomBzMode.PURESDK) goto L22;
        if ((!Intrinsics.c(r2, Boolean.TRUE)) == false) goto L22;
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "getLiveRoomInfoRespV2 当前 puresdk 模式，但是并没有注册中台sid无法获取");
        return;
    L22:
        if (TextUtils.isEmpty(r6) == false) goto L25;
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "getLiveRoomInfoRespV2 当前 puresdk 模式，streamRoomId == null or empty");
        return;
    L25:
        r0.streamRoomId = r6;
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "getLiveRoomInfoRespV2 req: " + r0);
        j.c.c(r0, new b(this));
        return;
    L7:
        r4 = null;
        goto L8
    }

    public final void handleRoomInfoV2(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r3) {
        Intrinsics.g(r3, "roomInfoV2");
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((RoomInfoV2Api.RoomInfoV2Listener) r0.next()).onRoomInfoV2Change(r3);
        goto L4
    }

    public final void handleRoomInfoV2(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r2, long r3) {
        Intrinsics.g(r2, "roomInfoV2");
        j("getRoomInfoResponse", r2, r3);
    }

    public final void i() {
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "destroy");
        tv.athena.core.sly.a.a.c(this);
        e.h.c().i(this);
        j.c.b();
        RoomInfoV2Component r0 = this.c;
        if (r0 == null) goto L11;
        tv.athena.live.base.manager.a r1 = r0.c().b();
        if (r1 == null) goto L7;
        r1.j(this.d);
    L7:
        tv.athena.live.base.manager.a r2 = r0.c().b();
        if (r2 == null) goto L12;
        r2.i(this.e);
        return;
    L12:
        return;
    }

    public final void k(@NotNull RoomInfoV2Component r3) {
        Intrinsics.g(r3, "component");
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "onCreate (" + r3 + "))");
        tv.athena.core.sly.a.a.b(this);
        e.h.c().g(this);
        this.c = r3;
        if (r3 == null) goto L11;
        tv.athena.live.base.manager.a r0 = r3.c().b();
        if (r0 == null) goto L7;
        r0.h(this.d);
    L7:
        tv.athena.live.base.manager.a r4 = r3.c().b();
        if (r4 == null) goto L12;
        r4.f(this.e);
        return;
    L12:
        return;
    }

    @MessageBinding
    public final void onBroadcastGroupEvent(@Nullable ServiceBroadcastEvent r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if ((!Intrinsics.c(r5.getServerName(), "lpfLiveRoomTemplateV2")) == false) goto L7;
        return;
    L7:
        if (Intrinsics.c(r5.getFuncName(), "updateLiveRoomInfoBroadcastV2") == false) goto L11;
        LpfLiveroomtemplateV2.UpdateLiveRoomInfoBroadcastV2 r6 = LpfLiveroomtemplateV2.UpdateLiveRoomInfoBroadcastV2.parseFrom(r5.getMessage());
        LpfLiveroomtemplateV2.LiveRoomInfoV2 r0 = r6.liveRoomInfo;
        long r1 = r6.timestamp;
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "onBroadcastGroupEvent " + this);
        j("onBroadcast", r0, r1);
        return;
    }

    public final void onLeave() {
        tv.athena.core.sly.a.a.c(this);
        e.h.c().i(this);
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onNetworkTypeChanged(int r3) {
        super.onNetworkTypeChanged(r3);
        if (r3 == 1) goto L12;
        RoomInfoV2Component r4 = this.c;
        if (r4 == null) goto L13;
        tv.athena.live.base.manager.a r5 = r4.c().b();
        if (r5 == null) goto L14;
        String r6 = r5.e();
        if (r6 == null) goto L15;
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "appOnForeground getLiveRoomInfoRespV2");
        getLiveRoomInfoRespV2(r6);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    public final void removeRoomInfoV2Listener(@NotNull RoomInfoV2Api.RoomInfoV2Listener r3) {
        Intrinsics.g(r3, "roomInfoV2Listener");
        if (this.b.contains(r3) == true) goto L6;
        tv.athena.live.utils.a.f("RoomInfoV2ViewModel", "removeRoomInfoV2Listener : " + r3);
        this.b.remove(r3);
        return;
    }
}
