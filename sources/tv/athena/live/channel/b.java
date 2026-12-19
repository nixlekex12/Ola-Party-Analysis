package tv.athena.live.channel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.channel.IChannelService;
import tv.athena.live.basesdk.thunderblotwrapper.e;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b extends tv.athena.live.basesdk.thunderblotwrapper.a implements IChannelService {
    public static final a e = null;
    private IDataCallback<IChannelService.EnterChannelResult> a;
    private boolean b;
    private long c;
    private String d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public b() {
        this.c = -1;
        this.d = "invalied";
    }

    private final void g(String r6, String r7, String r8) {
        tv.athena.core.sly.a.C2841a r0 = tv.athena.core.sly.a.a;
        r0.a(new c(0, r7, System.currentTimeMillis()));
        e r1 = e.h;
        r1.i();
        r1.c().g(this);
        if (r6 == null) goto L13;
        byte[] r9 = r6.getBytes(kotlin.text.b.b);
        Intrinsics.d(r9, "(this as java.lang.String).getBytes(charset)");
        int r10 = r1.h(r9, r7, r8);
        tv.athena.live.utils.a.f("ChannelServiceSDKImpl", "joinRoom [channel = " + r7 + "]  [uid = " + r8 + "] ");
        if (r10 == 0) goto L11;
        tv.athena.live.utils.a.f("ChannelServiceSDKImpl", "joinRoom thunder failed channelId = " + r7 + " uid = " + r8);
        IDataCallback<IChannelService.EnterChannelResult> r11 = this.a;
        if (r11 == null) goto L9;
        r11.onDataNotAvailable(r10, "join thunder refuse");
    L9:
        this.a = null;
        r0.a(new c(-1, r7, System.currentTimeMillis()));
        return;
    L11:
        r0.a(new c(1, r7, System.currentTimeMillis()));
        return;
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void addEnterChannelListener(@NotNull IChannelService.EnterChannelListener r2) {
        Intrinsics.g(r2, "listener");
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void entranceChannel(long r11, @Nullable String r13, long r14, @Nullable String r16, @Nullable String r17, @Nullable String r18, @Nullable String r19, @Nullable IDataCallback<IChannelService.EnterChannelResult> r20) {
        entranceChannel(r11, r13, String.valueOf(r14), r16, r17, r18, r19, r20);
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void entranceChannel(long r1, @Nullable String r3, @NotNull String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable IDataCallback<IChannelService.EnterChannelResult> r9) {
        Intrinsics.g(r4, "sid");
        this.a = r9;
        tv.athena.live.utils.a.f("ChannelServiceSDKImpl", "entranceChannel  currentSid : " + d0.a);
        this.d = r4;
        g(r6, r4, String.valueOf(r1));
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void inviteUserToChannelReq(long r1, long r3, @NotNull long[] r5, @NotNull String r6, @Nullable IDataCallback<Integer> r7) {
        Intrinsics.g(r5, "toUids");
        Intrinsics.g(r6, "extend");
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void leaveChannel(long r1, long r3) {
        leaveChannel(r1, String.valueOf(r3));
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void leaveChannel(long r3, @NotNull String r5) {
        Intrinsics.g(r5, "sid");
        tv.athena.live.utils.a.f("ChannelServiceSDKImpl", "leaveChannel uid = " + r3 + ", sid = " + r5 + " ; currentSid = " + this.d + " ; mCurrentChannelSid = " + this.c);
        e r4 = e.h;
        r4.i();
        r4.c().i(this);
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onError(int r3) {
        super.onError(r3);
        tv.athena.live.utils.a.f("ChannelServiceSDKImpl", "joinRoom onError uid");
        this.b = true;
        IDataCallback<IChannelService.EnterChannelResult> r0 = this.a;
        if (r0 == null) goto L5;
        r0.onDataNotAvailable(r3, "join thunder room onError");
    L5:
        this.a = null;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onJoinRoomSuccess(@Nullable String r4, @Nullable String r5, int r6) {
        super.onJoinRoomSuccess(r4, r5, r6);
        tv.athena.live.utils.a.f("ChannelServiceSDKImpl", "joinRoom success uid = " + r5);
        IDataCallback<IChannelService.EnterChannelResult> r7 = this.a;
        if (r7 == null) goto L5;
        r7.onDataLoaded(new IChannelService.EnterChannelResult(0, null));
    L5:
        if (r4 == null) goto L7;
        tv.athena.live.utils.a.f("ChannelServiceSDKImpl", "joinRoom success post RoomStatusEvent ");
        tv.athena.core.sly.a.a.a(new d(0, r4));
    L7:
        this.a = null;
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void onLeave() {
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void removeEnterChannelListener(@NotNull IChannelService.EnterChannelListener r2) {
        Intrinsics.g(r2, "listener");
    }
}
