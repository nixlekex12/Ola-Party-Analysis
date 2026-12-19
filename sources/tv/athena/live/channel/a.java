package tv.athena.live.channel;

import android.text.TextUtils;
import com.yy.liveplatform.proto.nano.LpfChannel;
import com.yy.liveplatform.proto.nano.LpfHeartbeat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.basesdk.config.BaseDataConfig;
import tv.athena.live.utils.k;
import tv.athena.live.utils.l;
import tv.athena.live.utils.n;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    public static final a a = null;

    /* JADX INFO: renamed from: tv.athena.live.channel.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2847a implements k.c {
        C2847a() {
        }

        @Override // tv.athena.live.utils.k.c
        public void a(long r3) {
            a.a.c(r3, "service_channel_retry_error");
        }
    }

    @Metadata
    public static final class b implements IDataCallback<Integer> {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ Ref$LongRef c;

        b(long r1, String r3, Ref$LongRef r4) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
        }

        public void a(int r5) {
            tv.athena.live.utils.a.f("ChannelRepositiy", "onDataLoaded result=" + r5);
            k.g();
            n.i(tv.athena.live.constants.a.k.d(), System.currentTimeMillis() - this.c.element, "0");
        }

        @Override // tv.athena.live.api.IDataCallback
        public /* bridge */ /* synthetic */ void onDataLoaded(Integer r1) {
            a(r1.intValue());
        }

        @Override // tv.athena.live.api.IDataCallback
        public void onDataNotAvailable(int r5, @NotNull String r6) {
            Intrinsics.g(r6, "desc");
            tv.athena.live.utils.a.f("ChannelRepositiy", "onDataNotAvailable errorCode=" + r5 + ",desc=" + r6);
            k.l(this.a);
            if (TextUtils.isEmpty(this.b) == false) goto L5;
            String r7 = String.valueOf(r5) + "-100";
        L6:
            n.i(tv.athena.live.constants.a.k.d(), System.currentTimeMillis() - this.c.element, r7);
            return;
        L5:
            r7 = this.b;
            goto L6
        }
    }

    static {
        a = new a();
        k.o(new C2847a());
    }

    private a() {
    }

    public static /* synthetic */ void e(a r0, long r1, String r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r3 = "";
    L5:
        r0.c(r1, r3);
    }

    public final void a(@NotNull LpfChannel.EntranceChannelReq r3, @NotNull l.f<LpfChannel.EntranceChannelResp> r4) {
        Intrinsics.g(r3, "entranceChannelReq");
        Intrinsics.g(r4, "call");
        l.e r0 = new l.e();
        r0.b = "entranceChannel";
        r0.c = "lpfChannel";
        r0.d = r3;
        l.b(r0, r4);
    }

    public final void b(long r2, long r4, @NotNull long[] r6, @NotNull String r7, @NotNull l.f<LpfChannel.InviteUserToChannelResp> r8) {
        Intrinsics.g(r6, "toUids");
        Intrinsics.g(r7, "extend");
        Intrinsics.g(r8, "call");
        LpfChannel.InviteUserToChannelReq r0 = new LpfChannel.InviteUserToChannelReq();
        r0.anchorUid = r2;
        r0.sid = r4;
        r0.toUids = r6;
        r0.extend = r7;
        l.e r3 = new l.e();
        r3.b = "inviteUserToChannel";
        r3.c = "lpfChannel";
        r3.d = r0;
        l.b(r3, r8);
    }

    public final void c(long r4, @NotNull String r6) {
        Intrinsics.g(r6, "userErrorCode");
        Ref$LongRef r0 = new Ref$LongRef();
        r0.element = System.currentTimeMillis();
        d(r4, new b(r4, r6, r0));
    }

    public final void d(long r6, @Nullable IDataCallback<Integer> r8) {
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L5
        r2.append("registerChannelBroadcast broadcastType: ");     // Catch: Throwable -> L5
        String r3 = BaseDataConfig.q();     // Catch: Throwable -> L5
        Intrinsics.d(r3, "BaseDataConfig.getBroadcastType()");     // Catch: Throwable -> L5
        r2.append(Long.parseLong(r3));     // Catch: Throwable -> L5
        r2.append(" ;");     // Catch: Throwable -> L5
        r2.append("topSid: ");     // Catch: Throwable -> L5
        r2.append(r6);     // Catch: Throwable -> L5
        tv.athena.live.utils.a.f("ChannelRepositiy", r2.toString());     // Catch: Throwable -> L5
        String r4 = BaseDataConfig.q();     // Catch: Throwable -> L5
        Intrinsics.d(r4, "BaseDataConfig.getBroadcastType()");     // Catch: Throwable -> L5
        l.d(Long.parseLong(r4), r6, r8);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        tv.athena.live.utils.a.f("ChannelRepositiy", "registerChannelBroadcast error e = " + th);
    }

    public final void f(@NotNull LpfHeartbeat.LpfHeartbeatReq r3, @NotNull l.f<LpfHeartbeat.LpfHeartbeatResp> r4) {
        Intrinsics.g(r3, "heartbeatReq");
        Intrinsics.g(r4, "resultCallBack");
        l.e r0 = new l.e();
        r0.c = "lpfHeartbeat";
        r0.b = "lpfHeartbeat";
        r0.d = r3;
        l.b(r0, r4);
    }

    public final void g(long r2) {
        h(r2, null);
    }

    public final void h(long r6, @Nullable IDataCallback<Integer> r8) {
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L5
        r2.append("unRegisterChannelBroadcast broadcastType: ");     // Catch: Throwable -> L5
        String r3 = BaseDataConfig.q();     // Catch: Throwable -> L5
        Intrinsics.d(r3, "BaseDataConfig.getBroadcastType()");     // Catch: Throwable -> L5
        r2.append(Long.parseLong(r3));     // Catch: Throwable -> L5
        r2.append(" ;");     // Catch: Throwable -> L5
        r2.append("topSid: ");     // Catch: Throwable -> L5
        r2.append(r6);     // Catch: Throwable -> L5
        tv.athena.live.utils.a.f("ChannelRepositiy", r2.toString());     // Catch: Throwable -> L5
        String r4 = BaseDataConfig.q();     // Catch: Throwable -> L5
        Intrinsics.d(r4, "BaseDataConfig.getBroadcastType()");     // Catch: Throwable -> L5
        l.i(Long.parseLong(r4), r6, r8);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        tv.athena.live.utils.a.f("ChannelRepositiy", "unRegisterChannelBroadcast error e = " + th);
    }
}
