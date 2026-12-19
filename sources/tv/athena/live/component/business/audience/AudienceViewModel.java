package tv.athena.live.component.business.audience;

import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.google.protobuf.nano.h;
import com.yy.liveplatform.proto.nano.LpfChannel;
import com.yy.liveplatform.proto.nano.LpfUser;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.MessageBinding;
import tv.athena.live.api.audience.AudienceApi;
import tv.athena.live.base.arch.d;
import tv.athena.live.utils.r;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;
import tv.athena.service.api.event.ServiceBroadcastEvent;

/* JADX INFO: loaded from: classes12.dex */
public class AudienceViewModel implements d {
    private static final String f = "AudienceViewModel";
    private tv.athena.live.base.manager.d a;
    private tv.athena.live.component.business.audience.repository.a b;
    private t<List<LpfUser.UserInfo>> c;
    private t<String> d;
    private u<Long> e;

    class a implements u<Long> {
        final /* synthetic */ AudienceViewModel a;

        a(AudienceViewModel r1) {
            this.a = r1;
        }

        public void a(@Nullable Long r5) {
            AudienceViewModel.a(this.a, r5.longValue(), 50, 0);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Long r1) {
            a(r1);
        }
    }

    class b implements IMessageCallback<LpfChannel.GetChannelUsersResp> {
        final /* synthetic */ AudienceViewModel a;

        b(AudienceViewModel r1) {
            this.a = r1;
        }

        @NotNull
        public LpfChannel.GetChannelUsersResp a() {
            return new LpfChannel.GetChannelUsersResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        @NotNull
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r1, @Nullable Exception r2) {
            tv.athena.live.utils.a.g(AudienceViewModel.c(), r1.toString());
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfChannel.GetChannelUsersResp> r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (r2.getMessage() == null) goto L9;
            AudienceViewModel.b(this.a).q(Arrays.asList(((LpfChannel.GetChannelUsersResp) r2.getMessage()).users));
            return;
        }
    }

    class c implements IMessageCallback<LpfChannel.GetChannelUsersResp> {
        final /* synthetic */ AudienceApi.OnChannelQueryListener a;
        final /* synthetic */ AudienceViewModel b;

        c(AudienceViewModel r1, AudienceApi.OnChannelQueryListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @NotNull
        public LpfChannel.GetChannelUsersResp a() {
            return new LpfChannel.GetChannelUsersResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        @NotNull
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            tv.athena.live.utils.a.g(AudienceViewModel.c(), r2.toString());
            AudienceApi.OnChannelQueryListener r4 = this.a;
            if (r4 == null) goto L6;
            r4.onFail(r2.getResultCode(), r2.toString());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfChannel.GetChannelUsersResp> r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (r2.getMessage() == null) goto L12;
            AudienceApi.OnChannelQueryListener r0 = this.a;
            if (r0 == null) goto L11;
            r0.onSuccess(Arrays.asList(((LpfChannel.GetChannelUsersResp) r2.getMessage()).users));
            return;
        L11:
            return;
        }
    }

    static {
    }

    public AudienceViewModel(tv.athena.live.base.manager.d r2) {
        this.c = new r();
        this.d = new r();
        this.e = new a(this);
        this.a = r2;
        this.b = new tv.athena.live.component.business.audience.repository.a();
        tv.athena.core.sly.a.a.b(this);
        this.a.b().g(this.e);
    }

    static /* synthetic */ void a(AudienceViewModel r0, long r1, int r3, int r4) {
        r0.e(r1, r3, r4);
    }

    static /* synthetic */ t b(AudienceViewModel r0) {
        return r0.c;
    }

    static /* synthetic */ String c() {
        return f;
    }

    private void e(long r7, int r9, int r10) {
        this.b.a(r7, r9, r10, new b(this));
    }

    public void d(int r8, int r9, AudienceApi.OnChannelQueryListener r10) {
        long r2 = this.a.b().d().longValue();
        this.b.a(r2, r8, r9, new c(this, r10));
    }

    public void f(n r2, u<List<LpfUser.UserInfo>> r3) {
        this.c.j(r2, r3);
    }

    public void g(n r2, u<String> r3) {
        this.d.j(r2, r3);
    }

    public void h() {
        tv.athena.core.sly.a.a.c(this);
        this.a.b().k(this.e);
    }

    @MessageBinding
    public void onBroadcastGroupEvent(ServiceBroadcastEvent r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.b.b(this.c, this.d, r4);
    }
}
