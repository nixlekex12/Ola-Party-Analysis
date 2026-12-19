package tv.athena.live.component.business.wath;

import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.wath.AudienceCDNStatus;
import tv.athena.live.api.wath.AudienceLineStreamInfoListener;
import tv.athena.live.api.wath.bean.LineStreamInfo;
import tv.athena.live.utils.t;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class AudienceLineStreamHandle {
    private final String a;
    private a b;
    private final ConcurrentLinkedQueue<LineStreamInfo> c;
    private final ConcurrentLinkedQueue<LineStreamInfo> d;
    private AudienceCDNStatus e;
    private ConcurrentLinkedQueue<LineStreamInfo> f;

    @Metadata
    public final class a implements AudienceLineStreamInfoListener {

        @Nullable
        private Function1<? super List<LineStreamInfo>, Unit> a;

        @Nullable
        private Function1<? super List<LineStreamInfo>, Unit> b;

        @Nullable
        private Function1<? super List<LineStreamInfo>, Unit> c;

        @Nullable
        private Function1<? super AudienceCDNStatus, Unit> d;
        final /* synthetic */ AudienceLineStreamHandle e;

        public a(AudienceLineStreamHandle r1) {
            this.e = r1;
        }

        @Nullable
        public final Function1<AudienceCDNStatus, Unit> a() {
            return this.d;
        }

        @Nullable
        public final Function1<List<LineStreamInfo>, Unit> b() {
            return this.a;
        }

        @Nullable
        public final Function1<List<LineStreamInfo>, Unit> c() {
            return this.b;
        }

        @Nullable
        public final Function1<List<LineStreamInfo>, Unit> d() {
            return this.c;
        }

        @Override // tv.athena.live.api.wath.AudienceLineStreamInfoListener
        public void onAudienceCDNStatus(@NotNull Function1<? super AudienceCDNStatus, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.d = r2;
        }

        @Override // tv.athena.live.api.wath.AudienceLineStreamInfoListener
        public void onAudienceLineStreamInfoArrive(@NotNull Function1<? super List<LineStreamInfo>, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.a = r2;
        }

        @Override // tv.athena.live.api.wath.AudienceLineStreamInfoListener
        public void onAudienceLineStreamLeave(@NotNull Function1<? super List<LineStreamInfo>, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.b = r2;
        }

        @Override // tv.athena.live.api.wath.AudienceLineStreamInfoListener
        public void onRecommendLineStream(@NotNull Function1<? super List<LineStreamInfo>, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.c = r2;
        }
    }

    public AudienceLineStreamHandle() {
        this.a = "AudienceLineStreamHandle";
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        tv.athena.live.utils.a.f("AudienceLineStreamHandle", "init");
    }

    public static final /* synthetic */ void a(AudienceLineStreamHandle r0, AudienceCDNStatus r1) {
        r0.h(r1);
    }

    private final List<LineStreamInfo> d(List<LineStreamInfo> r4, ConcurrentLinkedQueue<LineStreamInfo> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        Object r1 = r6.next();
        if ((!r5.contains((LineStreamInfo) r1)) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        String r7 = this.a;
        StringBuilder r8 = new StringBuilder();
        r8.append("handleArrive ");
        a r2 = this.b;
        if (r2 == null) goto L11;
        Function1<List<LineStreamInfo>, Unit> r3 = r2.c();
    L12:
        r8.append(r3);
        r8.append(" -- size: ");
        r8.append(r0.size());
        tv.athena.live.utils.a.f(r7, r8.toString());
        return r0;
    L11:
        r3 = null;
        goto L12
    }

    private final List<LineStreamInfo> e(List<LineStreamInfo> r4, ConcurrentLinkedQueue<LineStreamInfo> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        Object r1 = r6.next();
        if ((!r4.contains((LineStreamInfo) r1)) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        String r7 = this.a;
        StringBuilder r8 = new StringBuilder();
        r8.append("handleLeave ");
        a r2 = this.b;
        if (r2 == null) goto L11;
        Function1<List<LineStreamInfo>, Unit> r3 = r2.c();
    L12:
        r8.append(r3);
        r8.append(" -- size: ");
        r8.append(r0.size());
        tv.athena.live.utils.a.f(r7, r8.toString());
        return r0;
    L11:
        r3 = null;
        goto L12
    }

    private final List<LineStreamInfo> f(LinkedList<LineStreamInfo> r5) {
        Function1<List<LineStreamInfo>, Unit> r1 = null;
        if (r5.isEmpty() == false) goto L6;
        tv.athena.live.utils.a.f(this.a, "handleReCommendLineStreams mNewAudienceStreamInfos isEmpty");
        return null;
    L6:
        String r0 = this.a;
        StringBuilder r2 = new StringBuilder();
        r2.append("handleReCommendLineStreams ");
        a r3 = this.b;
        if (r3 == null) goto L9;
        r1 = r3.d();
    L9:
        r2.append(r1);
        r2.append(" -- size: ");
        r2.append(r5.size());
        tv.athena.live.utils.a.f(r0, r2.toString());
        this.d.clear();
        this.d.addAll(r5);
        t.d.b("startFromRegisterBroadcastByStreamRoomId", "endByCallBackAudienceMsg");
        return r5;
    }

    private final void h(AudienceCDNStatus r4) {
        String r0 = this.a;
        StringBuilder r1 = new StringBuilder();
        r1.append("notifyAudienceCDNStatus ");
        r1.append("[listener : ");
        a r2 = this.b;
        if (r2 == null) goto L5;
        Function1<AudienceCDNStatus, Unit> r3 = r2.a();
    L6:
        r1.append(r3);
        r1.append("] ");
        r1.append("[status :");
        r1.append(r4);
        r1.append(']');
        tv.athena.live.utils.a.f(r0, r1.toString());
        this.e = r4;
        a r5 = this.b;
        if (r5 == null) goto L12;
        Function1<AudienceCDNStatus, Unit> r6 = r5.a();
        if (r6 == null) goto L13;
        Unit r7 = r6.invoke(r4);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Nullable
    public final AudienceCDNStatus b() {
        tv.athena.live.utils.a.f(this.a, "getAudienceCDNStatus " + this.e);
        return this.e;
    }

    @NotNull
    public final List<LineStreamInfo> c() {
        tv.athena.live.utils.a.f(this.a, "getCdnLineStreamInfo size " + this.c.size());
        return r.U0(this.c);
    }

    public final void g(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r7) {
        Intrinsics.g(r7, "roomInfoV2");
        String r0 = this.a;
        StringBuilder r1 = new StringBuilder();
        r1.append("handleRoomInfoV2 [ streamRoomId : ");
        LpfLiveinfo.ChannelLiveInfo r2 = r7.channelInfo;
        if (r2 == null) goto L5;
        String r3 = r2.streamRoomId;
    L6:
        r1.append(r3);
        r1.append("  ; ");
        r1.append(" audienceCdnStatus ");
        r1.append(r7.audienceCdnStatus);
        r1.append(" ;");
        tv.athena.live.utils.a.f(r0, r1.toString());
        int r4 = r7.audienceCdnStatus;
        if (r4 == 0) goto L14;
        if (r4 != 1) goto L10;
        AudienceCDNStatus r5 = AudienceCDNStatus.WAIT;
    L15:
        h(r5);
    L16:
        LinkedList<LineStreamInfo> r8 = tv.athena.live.component.business.utils.a.a.a(r7, new AudienceLineStreamHandle$handleRoomInfoV2$mNewAudienceStreamInfos$1(this));
        if (r8 == null) goto L43;
        List<LineStreamInfo> r6 = e(r8, this.c);
        List<LineStreamInfo> r9 = d(r8, this.c);
        List<LineStreamInfo> r10 = f(r8);
        this.c.clear();
        this.c.addAll(r8);
        if (Intrinsics.c(tv.athena.live.component.business.activitybar.webview.util.b.a(this.f), tv.athena.live.component.business.activitybar.webview.util.b.a(this.c)) == false) goto L21;
        String r11 = this.a;
        String r12 = "handleRoomInfoV2 isSame";
    L22:
        tv.athena.live.utils.a.f(r11, r12);
        if ((!r6.isEmpty()) == false) goto L30;
        a r13 = this.b;
        if (r13 == null) goto L30;
        Function1<List<LineStreamInfo>, Unit> r14 = r13.c();
        if (r14 == null) goto L30;
        Unit r15 = r14.invoke(r6);
    L30:
        if ((!r9.isEmpty()) == false) goto L36;
        a r16 = this.b;
        if (r16 == null) goto L36;
        Function1<List<LineStreamInfo>, Unit> r17 = r16.b();
        if (r17 == null) goto L36;
        Unit r18 = r17.invoke(r9);
    L36:
        if (r10 == null) goto L45;
        a r19 = this.b;
        if (r19 == null) goto L46;
        Function1<List<LineStreamInfo>, Unit> r20 = r19.d();
        if (r20 == null) goto L47;
        Unit r21 = r20.invoke(r10);
        return;
    L47:
        return;
    L46:
        return;
    L45:
        return;
    L21:
        this.f = this.c;
        r11 = this.a;
        r12 = "handleRoomInfoV2 newCaches " + this.c;
        goto L22
    L43:
        tv.athena.live.utils.a.f(this.a, "mNewAudienceStreamInfos == null");
        h(AudienceCDNStatus.END);
        return;
    L10:
        if (r4 != 2) goto L16;
        r5 = AudienceCDNStatus.READY;
        goto L15
    L14:
        r5 = AudienceCDNStatus.END;
        goto L15
    L5:
        r3 = null;
        goto L6
    }

    public final void i() {
        this.b = null;
        this.c.clear();
        tv.athena.live.utils.a.f(this.a, "AudienceLineStreamHandle onDestroy");
    }

    public final void j(@NotNull Function1<? super AudienceLineStreamInfoListener, Unit> r2) {
        Intrinsics.g(r2, "listener");
        a r0 = new a(this);
        r2.invoke(r0);
        this.b = r0;
        tv.athena.live.utils.a.f(this.a, "AudienceLineStreamHandle setLineStreamInfoListener");
    }
}
