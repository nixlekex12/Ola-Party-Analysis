package com.yy.hiyo.component.publicscreen.biz;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.r;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelGuideMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    @NotNull
    public static final a d = null;

    @NotNull
    private final ChannelDetailInfo a;
    private int b;

    @Nullable
    private e c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements d1.f {
        final /* synthetic */ f a;
        final /* synthetic */ e0 b;

        b(f r1, e0 r2) {
            this.a = r1;
            this.b = r2;
        }

        private final void b(int r3) {
            if (r3 != 1) goto L8;
            e r0 = f.a(this.a);
            if (r0 == null) goto L9;
            JoinChannelGuideMsg r4 = j.s(this.b.l(), r3);
            Intrinsics.checkNotNullExpressionValue(r4, "generateJoinChannelMsg(channel.topChannelId, role)");
            r0.a(r4);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            b(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r1, int r2) {
            b(r2);
        }
    }

    static {
        d = new a(null);
    }

    public f(@NotNull ChannelDetailInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "channelDetailInfo");
        this.a = r2;
    }

    public static final /* synthetic */ e a(f r0) {
        return r0.c;
    }

    public final void b() {
        this.c = null;
    }

    public final void c(@NotNull BaseImMsg r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
        if (this.a.baseInfo.roomShowType != 1) goto L6;
        return;
    L6:
        if (r7.getFrom() == com.yy.appbase.account.b.n()) goto L8;
        return;
    L8:
        int r8 = this.b + 1;
        this.b = r8;
        if (r8 == 10) goto L11;
        return;
    L11:
        String r9 = this.a.baseInfo.region.region;
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        if (r.a(r9, r0.region) == false) goto L14;
        return;
    L14:
        e r10 = this.c;
        d1 r1 = null;
        if (r10 == null) goto L17;
        com.yy.hiyo.channel.base.service.j r11 = r10.getChannel();
    L19:
        if ((r11 instanceof e0) == false) goto L21;
        e0 r12 = (e0) r11;
    L22:
        if (r12 == null) goto L26;
        com.yy.hiyo.channel.base.service.j r2 = r12.q();
        if (r2 == null) goto L26;
        r1 = r2.t3();
    L26:
        if (r1 == null) goto L29;
        r1.wd(new b(this, r12));
        return;
    L29:
        return;
    L21:
        r12 = null;
        goto L22
    L17:
        r11 = null;
        goto L19
    }

    public final void d(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.c = r2;
    }
}
