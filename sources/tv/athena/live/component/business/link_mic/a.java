package tv.athena.live.component.business.link_mic;

import android.os.CountDownTimer;
import com.google.protobuf.nano.h;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.utils.l;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a extends CountDownTimer {
    private int a;
    private long b;

    @Nullable
    private InterfaceC2860a c;
    private boolean d;
    private final long e;
    private final long f;
    private final tv.athena.live.component.business.link_mic.repository.a g;

    /* JADX INFO: renamed from: tv.athena.live.component.business.link_mic.a$a, reason: collision with other inner class name */
    @Metadata
    public interface InterfaceC2860a {
        void a(int r1);
    }

    @Metadata
    public static final class b extends l.f<LpfLiveinterconnect.LiveInterconnectHeartbeatResp> {
        final /* synthetic */ a b;

        b(a r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveinterconnect.LiveInterconnectHeartbeatResp a() {
            return new LpfLiveinterconnect.LiveInterconnectHeartbeatResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.a("LinkMicViewModel", "pingLiveInterconnectHeartbeat onMessageFail [code : " + r2.getResultCode() + ']');
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.LiveInterconnectHeartbeatResp> r4) {
            Intrinsics.g(r4, "response");
            int r0 = ((LpfLiveinterconnect.LiveInterconnectHeartbeatResp) r4.getMessage()).connectStatus;
            tv.athena.live.utils.a.f("LinkMicViewModel", "pingLiveInterconnectHeartbeat onMessageSuccess [code : " + ((LpfLiveinterconnect.LiveInterconnectHeartbeatResp) r4.getMessage()).code + "][connectStatus : " + r0 + ']');
            InterfaceC2860a r5 = this.b.a();
            if (r5 == null) goto L6;
            r5.a(r0);
            return;
        }
    }

    public a(long r2, long r4, @NotNull tv.athena.live.component.business.link_mic.repository.a r6) {
        Intrinsics.g(r6, "linkMicRepository");
        super(r2, r4);
        this.e = r2;
        this.f = r4;
        this.g = r6;
        this.a = -1;
        this.b = -1;
    }

    private final void b() {
        if (this.b != (-1)) goto L6;
        tv.athena.live.utils.a.f("LinkMicViewModel", "pingLinkHeart mSid = -1");
        return;
    L6:
        LpfLiveinterconnect.LiveInterconnectHeartbeatReq r0 = new LpfLiveinterconnect.LiveInterconnectHeartbeatReq();
        r0.sid = this.b;
        r0.businessType = this.a;
        this.g.h(r0, new b(this));
    }

    @Nullable
    public final InterfaceC2860a a() {
        return this.c;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        this.a = -1;
        this.b = -1;
        this.c = null;
        this.d = false;
        tv.athena.live.utils.a.f("LinkMicViewModel", "linkHeartCountDown finish");
    }

    @Override // android.os.CountDownTimer
    public void onTick(long r1) {
        b();
    }
}
