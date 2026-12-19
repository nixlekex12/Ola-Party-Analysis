package com.yy.hiyo.channel.component.channellist.content.viewmodel;

import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetEndPageReq;
import net.ihago.channel.srv.mgr.GetEndPageRes;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmReq;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class LiveDataViewModel extends CommonContentViewModel {

    @NotNull
    private static final a f = null;

    @NotNull
    private final t<GetEndPageRes> c;

    @NotNull
    private final t<GetShowAnchorCurrentLiveCharmRes> d;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<GetEndPageRes> {
        final /* synthetic */ LiveDataViewModel g;

        b(LiveDataViewModel r1) {
            this.g = r1;
            super("GetDrawerLiveData");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetEndPageRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetEndPageRes) r1, r2, r4);
        }

        public void x(@NotNull GetEndPageRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, "res");
            this.g.af().q(r1);
        }
    }

    public static final class c extends k<GetShowAnchorCurrentLiveCharmRes> {
        final /* synthetic */ LiveDataViewModel g;

        c(LiveDataViewModel r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetShowAnchorCurrentLiveCharmRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetShowAnchorCurrentLiveCharmRes) r1, r2, r4);
        }

        public void x(@NotNull GetShowAnchorCurrentLiveCharmRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, "res");
            this.g.Ze().q(r1);
        }
    }

    static {
        f = new a(null);
    }

    public LiveDataViewModel() {
        this.c = new t();
        this.d = new t();
    }

    @NotNull
    public final t<GetShowAnchorCurrentLiveCharmRes> Ze() {
        return this.d;
    }

    @NotNull
    public final t<GetEndPageRes> af() {
        return this.c;
    }

    public final void bf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        m.l("LiveDataViewModel", "getLiveData() called with: channelId = " + r4, new Object[0]);
        r.o().M(new GetEndPageReq.Builder().cid(r4).showing(Boolean.TRUE).build(), new b(this));
        r.o().N(r4, new GetShowAnchorCurrentLiveCharmReq.Builder().live_id(null).build(), new c(this));
    }
}
