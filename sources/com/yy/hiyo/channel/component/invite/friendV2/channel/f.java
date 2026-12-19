package com.yy.hiyo.channel.component.invite.friendV2.channel;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.component.invite.friend.behavior.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f implements com.yy.hiyo.channel.component.invite.friendV2.channel.d {

    @NotNull
    private final ShareToChannelData a;
    private long b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ f a;

        public a(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ShareToChannelData.RequestStatus r0 = this.a.getData().getRequestStatus();
            ShareToChannelData.RequestStatus r1 = ShareToChannelData.RequestStatus.LOADING;
            if (r0 != r1) goto L6;
            return;
        L6:
            if (this.a.getData().getRequestStatus() == ShareToChannelData.RequestStatus.IDLE) goto L8;
        L12:
            f.c(this.a, System.currentTimeMillis());
            this.a.getData().setRequestStatus(r1);
            ((l) ServiceManagerProxy.c().U(l.class)).s7(new b(this.a), true);
            return;
        L8:
            if ((!this.a.getData().getChannelItemList().isEmpty()) == false) goto L12;
            if ((f.b(this.a) + ((long) 120000)) <= System.currentTimeMillis()) goto L12;
        }
    }

    @SourceDebugExtension
    public static final class b implements l.f {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r3, @Nullable Exception r4) {
            m.d("ShareToChannelService", "loadJoinedChannels onError code: " + r3 + ",error: " + r4, new Object[0]);
            this.a.getData().getChannelItemList().d(r.m());
            this.a.getData().setRequestStatus(ShareToChannelData.RequestStatus.ERROR);
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r12) {
            if (r12 == null) goto L17;
            Collection<? extends e> r0 = new ArrayList();
            Iterator<T> r13 = r12.iterator();
        L5:
            if (r13.hasNext() == false) goto L18;
            MyJoinChannelItem r1 = (MyJoinChannelItem) r13.next();
            ChannelPluginData r2 = r1.mPluginData;
            boolean r3 = true;
            if (r2 != null) goto L9;
        L11:
            r3 = false;
        L12:
            if (r3 == false) goto L14;
            String r5 = r1.cid;
            Intrinsics.checkNotNullExpressionValue(r5, "channelItem.cid");
            String r6 = r1.cvid;
            Intrinsics.checkNotNullExpressionValue(r6, "channelItem.cvid");
            String r7 = r1.channelAvatar;
            Intrinsics.checkNotNullExpressionValue(r7, "channelItem.channelAvatar");
            String r8 = r1.name;
            Intrinsics.checkNotNullExpressionValue(r8, "channelItem.name");
            e r4 = new e(r5, r6, r7, r8, r1.ownerUid);
        L15:
            if (r4 == null) goto L5;
            r0.add(r4);
            goto L5
        L14:
            r4 = null;
            goto L15
        L9:
            if (1 != r2.mode) goto L11;
        L18:
            this.a.getData().getChannelItemList().d(r0);
            this.a.getData().setRequestStatus(ShareToChannelData.RequestStatus.IDLE);
            return;
        L17:
            r0 = r.m();
            goto L18
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ f a;

        public c(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator<e> r0 = this.a.getData().getChannelItemList().iterator();
            int r2 = 0;
        L4:
            if (r0.hasNext() == false) goto L9;
            int r3 = r2 + 1;
            e r4 = r0.next();
            if (r4.d() == false) goto L8;
            r4.e(false);
            this.a.getData().getChannelItemList().set(r2, r4);
        L8:
            r2 = r3;
            goto L4
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ String b;
        final /* synthetic */ f c;

        public d(g r1, String r2, f r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.g(this.b);
            Iterator<e> r0 = this.c.getData().getChannelItemList().iterator();
            int r1 = 0;
        L4:
            if (r0.hasNext() == false) goto L9;
            int r2 = r1 + 1;
            e r3 = r0.next();
            if (Intrinsics.c(r3.a(), this.b) == false) goto L8;
            r3.e(true);
            this.c.getData().getChannelItemList().set(r1, r3);
        L8:
            r1 = r2;
            goto L4
        }
    }

    public f() {
        this.a = new ShareToChannelData();
    }

    public static final /* synthetic */ long b(f r2) {
        return r2.b;
    }

    public static final /* synthetic */ void c(f r0, long r1) {
        r0.b = r1;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.channel.d
    public void S9() {
        if (u.O() == false) goto L11;
        Iterator<e> r0 = getData().getChannelItemList().iterator();
        int r2 = 0;
    L6:
        if (r0.hasNext() == false) goto L16;
        int r3 = r2 + 1;
        e r4 = r0.next();
        if (r4.d() == false) goto L10;
        r4.e(false);
        getData().getChannelItemList().set(r2, r4);
    L10:
        r2 = r3;
        goto L6
    L16:
        return;
    L11:
        u.W(new c(this));
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.channel.d
    @NotNull
    public ShareToChannelData getData() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.channel.d
    public void load() {
        if (u.O() == false) goto L15;
        ShareToChannelData.RequestStatus r0 = getData().getRequestStatus();
        ShareToChannelData.RequestStatus r1 = ShareToChannelData.RequestStatus.LOADING;
        if (r0 != r1) goto L8;
        return;
    L8:
        if (getData().getRequestStatus() == ShareToChannelData.RequestStatus.IDLE) goto L10;
    L14:
        c(this, System.currentTimeMillis());
        getData().setRequestStatus(r1);
        ((l) ServiceManagerProxy.c().U(l.class)).s7(new b(this), true);
        return;
    L10:
        if ((!getData().getChannelItemList().isEmpty()) == false) goto L14;
        if ((b(this) + ((long) 120000)) <= System.currentTimeMillis()) goto L14;
        return;
    L15:
        u.W(new a(this));
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.channel.d
    public void pp(@NotNull String r5, @NotNull g r6) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "friendInviteBehavior");
        if (u.O() == false) goto L11;
        r6.g(r5);
        Iterator<e> r7 = getData().getChannelItemList().iterator();
        int r0 = 0;
    L6:
        if (r7.hasNext() == false) goto L16;
        int r1 = r0 + 1;
        e r2 = r7.next();
        if (Intrinsics.c(r2.a(), r5) == false) goto L10;
        r2.e(true);
        getData().getChannelItemList().set(r0, r2);
    L10:
        r0 = r1;
        goto L6
    L16:
        return;
    L11:
        u.W(new d(r6, r5, this));
    }
}
