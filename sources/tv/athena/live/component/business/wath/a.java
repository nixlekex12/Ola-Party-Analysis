package tv.athena.live.component.business.wath;

import android.os.Handler;
import android.os.Looper;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import com.yy.liveplatform.proto.nano.LpfUser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.wath.LiveStatus;
import tv.athena.live.api.wath.MediaProtocol;
import tv.athena.live.api.wath.MediaType;
import tv.athena.live.api.wath.MicInfoListener;
import tv.athena.live.api.wath.MicInfoV2;
import tv.athena.live.api.wath.MicStatusV2;
import tv.athena.live.api.wath.bean.LineStreamInfo;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    public static final C2868a e = null;
    private final HashMap<Integer, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo> a;
    private b b;
    private LpfLiveroomtemplateV2.LiveRoomInfoV2 c;

    @NotNull
    private final WatchComponent d;

    /* JADX INFO: renamed from: tv.athena.live.component.business.wath.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2868a {
        private C2868a() {
        }

        public /* synthetic */ C2868a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public final class b implements MicInfoListener {

        @Nullable
        private Function2<? super Integer, ? super MicInfoV2, Unit> a;

        @Nullable
        private o<? super Integer, ? super LiveStatus, ? super MediaType, ? super LineStreamInfo, Unit> b;
        final /* synthetic */ a c;

        public b(a r1) {
            this.c = r1;
        }

        @Nullable
        public final Function2<Integer, MicInfoV2, Unit> a() {
            return this.a;
        }

        @Nullable
        public final o<Integer, LiveStatus, MediaType, LineStreamInfo, Unit> b() {
            return this.b;
        }

        @Override // tv.athena.live.api.wath.MicInfoListener
        public void onMicInfoChange(@NotNull Function2<? super Integer, ? super MicInfoV2, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.a = r2;
        }

        @Override // tv.athena.live.api.wath.MicInfoListener
        public void onStreamChange(@NotNull o<? super Integer, ? super LiveStatus, ? super MediaType, ? super LineStreamInfo, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.b = r2;
        }
    }

    @Metadata
    static final class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LpfLiveroomtemplateV2.LiveRoomInfoV2 r0 = a.a(this.a);
            if (r0 == null) goto L6;
            this.a.g(r0, true);
            return;
        }
    }

    static {
        e = new C2868a(null);
    }

    public a(@NotNull WatchComponent r2) {
        Intrinsics.g(r2, "watchComponent");
        this.d = r2;
        this.a = new HashMap();
        tv.athena.live.utils.a.f("MicPositionHandle", "init");
    }

    public static final /* synthetic */ LpfLiveroomtemplateV2.LiveRoomInfoV2 a(a r0) {
        return r0.c;
    }

    private final void c(LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r5, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r6) {
        Long r0 = null;
        if (r5 == null) goto L7;
        LpfUser.UserInfo r1 = r5.user;
        if (r1 == null) goto L7;
        Long r2 = Long.valueOf(r1.uid);
    L8:
        LpfUser.UserInfo r3 = r6.user;
        if (r3 == null) goto L12;
        r0 = Long.valueOf(r3.uid);
    L12:
        if (Intrinsics.c(r2, r0) == false) goto L17;
        if (r5 == null) goto L17;
        if (r5.clientStreamStatus != r6.clientStreamStatus) goto L17;
        return;
    L17:
        int r7 = r6.clientStreamStatus;
        if (r7 != 0) goto L20;
    L23:
        MicStatusV2 r8 = MicStatusV2.SEAT_FOREGROUND;
    L24:
        int r4 = r6.positionInfo.position;
        MicInfoV2 r9 = new MicInfoV2(r6, r8);
        tv.athena.live.utils.a.f("MicPositionHandle", "handlePositionClientStreamStatus " + r4 + " , " + r8);
        b r10 = this.b;
        if (r10 == null) goto L30;
        Function2<Integer, MicInfoV2, Unit> r11 = r10.a();
        if (r11 == null) goto L31;
        Unit r12 = r11.invoke(Integer.valueOf(r4), r9);
        return;
    L31:
        return;
    L30:
        return;
    L20:
        if (r7 != 2) goto L23;
        r8 = MicStatusV2.SEAT_BACKGROUND;
    L7:
        r2 = null;
        goto L8
    }

    private final void d(LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r4, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r5) {
        int r0 = r5.positionInfo.positionStatus;
        if (r4 == null) goto L7;
        LpfLiveinterconnect.LivePositionInfo r6 = r4.positionInfo;
        if (r6 == null) goto L7;
        Integer r7 = Integer.valueOf(r6.positionStatus);
    L8:
        if (r7 != null) goto L11;
    L13:
        if (r0 != 0) goto L15;
    L24:
        MicStatusV2 r8 = MicStatusV2.SEAT_EMPTY;
    L25:
        MicInfoV2 r1 = new MicInfoV2(r5, r8);
        int r9 = r5.positionInfo.position;
        tv.athena.live.utils.a.f("MicPositionHandle", "handlePositionStatus " + r9 + ", " + r8);
        b r10 = this.b;
        if (r10 == null) goto L31;
        Function2<Integer, MicInfoV2, Unit> r11 = r10.a();
        if (r11 == null) goto L32;
        Unit r12 = r11.invoke(Integer.valueOf(r9), r1);
        return;
    L32:
        return;
    L31:
        return;
    L15:
        if (r0 != 1) goto L17;
        r8 = MicStatusV2.SEAT_NORMAL;
        goto L25
    L17:
        if (r0 != 2) goto L19;
        r8 = MicStatusV2.SEAT_LOACKED;
        goto L25
    L19:
        if (r0 != 3) goto L24;
        r8 = MicStatusV2.SEAT_AUDIO_CLOSE;
        goto L25
    L11:
        if (r7.intValue() != r0) goto L13;
        return;
    L7:
        r7 = null;
        goto L8
    }

    private final void e(LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r13, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r14) {
        if (r13 != null) goto L5;
        j(r14);
        return;
    L5:
        boolean r1 = false;
        if (i(r13, r14) == false) goto L17;
        boolean r3 = true;
        if (r13.liveStatus == r14.liveStatus) goto L11;
        tv.athena.live.utils.a.f("MicPositionHandle", "handlePositionStreamStatus [cache uid : " + r13.user.uid + " liveStatus : " + r13.liveStatus + "] [newS uid: " + r14.user.uid + " liveStatus : " + r14.liveStatus + ']');
        r1 = true;
    L11:
        if (r13.mediaType == r14.mediaType) goto L13;
        tv.athena.live.utils.a.f("MicPositionHandle", "handlePositionStreamStatus [cache uid : " + r13.user.uid + " mediaType : " + r13.mediaType + "] [newS uid: " + r14.user.uid + " mediaType : " + r14.mediaType + ']');
    L14:
        if (r3 == false) goto L19;
        j(r14);
        return;
    L19:
        return;
    L13:
        r3 = r1;
        goto L14
    L17:
        r13.liveStatus = 0;
        j(r13);
        j(r14);
    }

    private final void f(LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r4, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r5) {
        String r0 = null;
        if (r4 == null) goto L5;
        LpfUser.UserInfo r6 = r4.user;
    L6:
        String r7 = String.valueOf(r6);
        LpfUser.UserInfo r1 = r5.user;
        if (r1 == null) goto L10;
        r0 = r1.toString();
    L10:
        if ((!Intrinsics.c(r7, r0)) == false) goto L17;
        MicStatusV2 r8 = MicStatusV2.SEAT_USER_INFO_CHANGE;
        MicInfoV2 r2 = new MicInfoV2(r5, r8);
        int r9 = r5.positionInfo.position;
        tv.athena.live.utils.a.f("MicPositionHandle", "handlePositionUserInfoChange " + r9 + ", " + r8);
        b r10 = this.b;
        if (r10 == null) goto L18;
        Function2<Integer, MicInfoV2, Unit> r11 = r10.a();
        if (r11 == null) goto L19;
        Unit r12 = r11.invoke(Integer.valueOf(r9), r2);
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L5:
        r6 = null;
        goto L6
    }

    public static /* synthetic */ void h(a r0, LpfLiveroomtemplateV2.LiveRoomInfoV2 r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.g(r1, r2);
    }

    private final boolean i(LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r8, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r9) {
        long r0 = r8.sid;
        if (r0 == 0) goto L19;
        long r4 = r9.sid;
        if (r4 == 0) goto L19;
        if (r0 != r4) goto L19;
        LpfUser.UserInfo r10 = r8.user;
        if (r10 == null) goto L19;
        LpfUser.UserInfo r11 = r9.user;
        if (r11 == null) goto L19;
        long r1 = r10.uid;
        if (r1 == 0) goto L19;
        long r12 = r11.uid;
        if (r12 == 0) goto L19;
        if (r1 != r12) goto L19;
        return true;
    L19:
        return false;
    }

    private final void j(LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r24) {
        if (r24.user == null) goto L25;
        new MicInfoV2(r24, MicStatusV2.SEAT_NORMAL);
        int r1 = r24.positionInfo.position;
        int r2 = r24.liveStatus;
        if (r2 == 0) goto L9;
        if (r2 != 1) goto L9;
        LiveStatus r3 = LiveStatus.LIVING;
    L10:
        int r4 = r24.mediaType;
        if (r4 == 0) goto L18;
        if (r4 != 1) goto L14;
        MediaType r5 = MediaType.MT_AUDIO;
    L19:
        String r6 = r24.streamRoomId;
        ArrayList r7 = new ArrayList();
        r7.add(Long.valueOf(r24.user.uid));
        String r8 = "thunder://" + r6 + '/' + r24.user.uid + '/';
        ArrayList r9 = new ArrayList();
        r9.add(r8);
        LineStreamInfo r10 = new LineStreamInfo(0, r6, r7, r5, MediaProtocol.THUNDER_BOLOT, r9, "source", 0, 0, 0, 0, null, false, null, 0, 30720, null);
        tv.athena.live.utils.a.f("MicPositionHandle", "notifyStreamInfoChange [position: " + r1 + ", uid : " + r24.user.uid + "sid : " + r24.streamRoomId + "liveStatus: " + r3 + ", mediaType: " + r5 + ']');
        b r11 = this.b;
        if (r11 == null) goto L26;
        o<Integer, LiveStatus, MediaType, LineStreamInfo, Unit> r12 = r11.b();
        if (r12 == null) goto L27;
        Unit r13 = r12.invoke(Integer.valueOf(r1), r3, r5, r10);
        return;
    L27:
        return;
    L26:
        return;
    L14:
        if (r4 == 2) goto L16;
        r5 = MediaType.NONE;
        goto L19
    L16:
        r5 = MediaType.MT_VIDEO;
        goto L19
    L18:
        r5 = MediaType.MT_AV;
    L9:
        r3 = LiveStatus.END;
        goto L10
    }

    private final void m(LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r4) {
        int r0 = r4.positionInfo.position;
        LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r1 = this.a.get(Integer.valueOf(r0));
        e(r1, r4);
        d(r1, r4);
        c(r1, r4);
        f(r1, r4);
        this.a.put(Integer.valueOf(r0), r4);
    }

    @Nullable
    public final HashMap<Integer, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo> b() {
        tv.athena.live.utils.a.f("MicPositionHandle", "getMicInfos size = " + this.a.size());
        return this.a;
    }

    public final void g(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r5, boolean r6) {
        Intrinsics.g(r5, "roomInfoV2");
        this.c = r5;
        LpfLiveroomtemplateV2.LiveInterconnectStreamInfo[] r7 = r5.liveInterconnectStreamInfos;
        Intrinsics.d(r7, "newStreamInfos");
        int r2 = 0;
        if (r7.length != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L16;
        tv.athena.live.utils.a.f("MicPositionHandle", "************Room is empty************");
        Collection<LpfLiveroomtemplateV2.LiveInterconnectStreamInfo> r8 = this.a.values();
        Intrinsics.d(r8, "mCacheStreamInfos.values");
        Iterator<T> r9 = r8.iterator();
    L10:
        if (r9.hasNext() == false) goto L14;
        LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r10 = (LpfLiveroomtemplateV2.LiveInterconnectStreamInfo) r9.next();
        if (r10.liveStatus != 1) goto L10;
        r10.liveStatus = 0;
        Intrinsics.d(r10, "item");
        j(r10);
        goto L10
    L14:
        this.a.clear();
        return;
    L16:
        if (r6 == false) goto L18;
        tv.athena.live.utils.a.f("MicPositionHandle", "handleRoomInfoV2 [hasForceUpdate :" + r6 + ']');
        this.a.clear();
    L18:
        int r11 = r7.length;
    L19:
        if (r2 >= r11) goto L21;
        LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r1 = r7[r2];
        Intrinsics.d(r1, "newStreamInfo");
        m(r1);
        r2 = r2 + 1;
        goto L19
    L21:
        return;
    L5:
        r0 = false;
        goto L7
    }

    public final void k() {
        this.b = null;
    }

    public final void l(@NotNull Function1<? super MicInfoListener, Unit> r3) {
        Intrinsics.g(r3, "micInfoListener");
        b r0 = new b(this);
        r3.invoke(r0);
        this.b = r0;
        tv.athena.live.utils.a.f("MicPositionHandle", "setMicInfoListener " + r3);
        new Handler(Looper.getMainLooper()).post(new c(this));
    }
}
