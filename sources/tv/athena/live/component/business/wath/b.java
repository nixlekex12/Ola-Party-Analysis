package tv.athena.live.component.business.wath;

import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import com.yy.liveplatform.proto.nano.LpfUser;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.wath.RoomInfoV2Listener;
import tv.athena.live.api.wath.bean.RoomInfoV2Wrapper;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b {
    private final String a;
    private a b;
    private int c;
    private LpfUser.UserInfo d;
    private LpfLiveinfo.ChannelLiveInfo e;
    private String f;
    private boolean g;
    private Integer h;
    private RoomInfoV2Wrapper i;

    @Metadata
    public final class a implements RoomInfoV2Listener {

        @Nullable
        private Function1<? super Integer, Unit> a;

        @Nullable
        private Function1<? super LpfUser.UserInfo, Unit> b;

        @Nullable
        private Function1<? super LpfLiveinfo.ChannelLiveInfo, Unit> c;

        @Nullable
        private Function1<? super String, Unit> d;

        @Nullable
        private Function1<? super Boolean, Unit> e;

        @Nullable
        private Function1<? super Integer, Unit> f;
        final /* synthetic */ b g;

        public a(b r1) {
            this.g = r1;
        }

        @Nullable
        public final Function1<Boolean, Unit> a() {
            return this.e;
        }

        @Nullable
        public final Function1<LpfLiveinfo.ChannelLiveInfo, Unit> b() {
            return this.c;
        }

        @Nullable
        public final Function1<Integer, Unit> c() {
            return this.a;
        }

        @Nullable
        public final Function1<Integer, Unit> d() {
            return this.f;
        }

        @Nullable
        public final Function1<LpfUser.UserInfo, Unit> e() {
            return this.b;
        }

        @Nullable
        public final Function1<String, Unit> f() {
            return this.d;
        }

        @Override // tv.athena.live.api.wath.RoomInfoV2Listener
        public void onChannelCloseChange(@NotNull Function1<? super Boolean, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.e = r2;
        }

        @Override // tv.athena.live.api.wath.RoomInfoV2Listener
        public void onChannelInfoChange(@NotNull Function1<? super LpfLiveinfo.ChannelLiveInfo, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.c = r2;
        }

        @Override // tv.athena.live.api.wath.RoomInfoV2Listener
        public void onLiveBzTypeChange(@NotNull Function1<? super Integer, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.a = r2;
        }

        @Override // tv.athena.live.api.wath.RoomInfoV2Listener
        public void onLiveStatusChange(@NotNull Function1<? super Integer, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.f = r2;
        }

        @Override // tv.athena.live.api.wath.RoomInfoV2Listener
        public void onOwUserInfoChange(@NotNull Function1<? super LpfUser.UserInfo, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.b = r2;
        }

        @Override // tv.athena.live.api.wath.RoomInfoV2Listener
        public void onRoomInfoV2ExtendChange(@NotNull Function1<? super String, Unit> r2) {
            Intrinsics.g(r2, "action");
            this.d = r2;
        }
    }

    public b() {
        this.a = "RoomInfoDispatch";
        this.c = -1;
        this.h = -1;
        tv.athena.live.utils.a.f("RoomInfoDispatch", "init");
    }

    private final void b(Boolean r5) {
        if (r5 == null) goto L12;
        boolean r0 = r5.booleanValue();
        if (this.g == r0) goto L13;
        tv.athena.live.utils.a.f(this.a, "notifyChannelCloseChange " + r5 + " -- " + this.g);
        a r1 = this.b;
        if (r1 == null) goto L10;
        Function1<Boolean, Unit> r2 = r1.a();
        if (r2 == null) goto L10;
        Unit r6 = r2.invoke(r5);
    L10:
        this.g = r0;
        return;
    L13:
        return;
    }

    private final void c(LpfLiveinfo.ChannelLiveInfo r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if ((!Intrinsics.c(String.valueOf(this.e), r4.toString())) == false) goto L13;
        tv.athena.live.utils.a.f(this.a, "notifyChannelInfoChange " + r4);
        a r0 = this.b;
        if (r0 == null) goto L10;
        Function1<LpfLiveinfo.ChannelLiveInfo, Unit> r1 = r0.b();
        if (r1 == null) goto L10;
        Unit r2 = r1.invoke(r4);
    L10:
        this.e = r4;
        return;
    }

    private final void d(Integer r5) {
        if (r5 == null) goto L12;
        int r0 = r5.intValue();
        if (this.c == r0) goto L13;
        tv.athena.live.utils.a.f(this.a, "notifyLiveBzTypeChange [" + r5 + " : " + this.c + ']');
        a r6 = this.b;
        if (r6 == null) goto L10;
        Function1<Integer, Unit> r7 = r6.c();
        if (r7 == null) goto L10;
        Unit r8 = r7.invoke(Integer.valueOf(r0));
    L10:
        this.c = r0;
        return;
    L13:
        return;
    }

    private final void e(Integer r4) {
        tv.athena.live.utils.a.f(this.a, "notifyLiveStatusChange " + r4 + " -- " + this.h);
        if (r4 == null) goto L13;
        int r0 = r4.intValue();
        if ((!Intrinsics.c(this.h, r4)) == false) goto L14;
        a r5 = this.b;
        if (r5 == null) goto L11;
        Function1<Integer, Unit> r6 = r5.d();
        if (r6 == null) goto L11;
        Unit r7 = r6.invoke(Integer.valueOf(r0));
    L11:
        this.h = Integer.valueOf(r0);
        return;
    L14:
        return;
    }

    private final void f(LpfUser.UserInfo r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if ((!Intrinsics.c(String.valueOf(this.d), r4.toString())) == false) goto L13;
        tv.athena.live.utils.a.f(this.a, "notifyOwUserInfoChange " + r4);
        a r0 = this.b;
        if (r0 == null) goto L10;
        Function1<LpfUser.UserInfo, Unit> r1 = r0.e();
        if (r1 == null) goto L10;
        Unit r2 = r1.invoke(r4);
    L10:
        this.d = r4;
        return;
    }

    private final void g(String r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if ((!Intrinsics.c(String.valueOf(this.f), r4)) == false) goto L13;
        tv.athena.live.utils.a.f(this.a, "notifyRoomInfoV2ExtendChange " + r4);
        a r0 = this.b;
        if (r0 == null) goto L10;
        Function1<String, Unit> r1 = r0.f();
        if (r1 == null) goto L10;
        Unit r2 = r1.invoke(r4);
    L10:
        this.f = r4;
        return;
    }

    public final void a(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r9) {
        Intrinsics.g(r9, "roomInfoV2");
        int r0 = r9.liveBzType;
        LpfUser.UserInfo r3 = r9.owUser;
        LpfLiveinfo.ChannelLiveInfo r4 = r9.channelInfo;
        String r5 = r9.extend;
        if (r4 == null) goto L5;
        Boolean r6 = Boolean.valueOf(r4.channelClose);
    L6:
        LpfLiveinfo.ChannelLiveInfo r10 = r9.channelInfo;
        if (r10 == null) goto L9;
        Integer r7 = Integer.valueOf(r10.liveStatus);
    L10:
        d(Integer.valueOf(r0));
        f(r3);
        c(r4);
        g(r5);
        b(r6);
        e(r7);
        this.i = new RoomInfoV2Wrapper(Integer.valueOf(r0), r3, r4, r5, r6, r7);
        return;
    L9:
        r7 = null;
        goto L10
    L5:
        r6 = null;
        goto L6
    }

    public final void h() {
        this.b = null;
        this.c = -1;
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void i(@NotNull Function1<? super RoomInfoV2Listener, Unit> r4) {
        Intrinsics.g(r4, "listenerBuilder");
        a r0 = new a(this);
        r4.invoke(r0);
        this.b = r0;
        tv.athena.live.utils.a.f(this.a, "registerListenerBuilder (" + r4 + ") -- " + this.b);
    }
}
