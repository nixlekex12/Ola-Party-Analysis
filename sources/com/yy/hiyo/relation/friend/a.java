package com.yy.hiyo.relation.friend;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.relation.base.friend.NewFansAndFriend;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.follow.PullNewFansAndFriendsReq;
import net.ihago.room.srv.follow.PullNewFansAndFriendsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements com.yy.hiyo.relation.base.friend.b {

    @NotNull
    public static final C2306a e = null;
    private final long a;

    @NotNull
    private final NewFansAndFriend b;
    private long c;
    private long d;

    /* JADX INFO: renamed from: com.yy.hiyo.relation.friend.a$a, reason: collision with other inner class name */
    public static final class C2306a {
        private C2306a() {
        }

        public /* synthetic */ C2306a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<PullNewFansAndFriendsRes> {
        final /* synthetic */ a g;
        final /* synthetic */ boolean h;

        b(a r1, boolean r2) {
            this.g = r1;
            this.h = r2;
            super("NewFansAndFriendHandler");
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            if (this.h == false) goto L6;
            return Long.MIN_VALUE;
        L6:
            return 5000;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PullNewFansAndFriendsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PullNewFansAndFriendsRes) r1, r2, r4);
        }

        public void x(@NotNull PullNewFansAndFriendsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            a r4 = this.g;
            Long r6 = r2.fans_timestamp;
            Intrinsics.checkNotNullExpressionValue(r6, "message.fans_timestamp");
            a.k(r4, "key_new_fans_timestamp", r6.longValue());
            a r7 = this.g;
            Long r8 = r2.friends_timestamp;
            Intrinsics.checkNotNullExpressionValue(r8, "message.friends_timestamp");
            a.k(r7, "key_new_friend_timestamp", r8.longValue());
            Integer r9 = r2.fans_num;
            Integer r10 = r2.friends_num;
            m.l("NewFansAndFriendHandler", "requestNew fans_num: %d, friends_num: %d", new Object[]{r9, r10});
            NewFansAndFriend r11 = a.j(this.g);
            Intrinsics.checkNotNullExpressionValue(r9, "fan");
            r11.setFans(r9.intValue());
            NewFansAndFriend r12 = a.j(this.g);
            Intrinsics.checkNotNullExpressionValue(r10, "friend");
            r12.setFriend(r10.intValue());
        }
    }

    static {
        e = new C2306a(null);
    }

    public a(long r6) {
        this.a = r6;
        NewFansAndFriend r0 = new NewFansAndFriend(d1.l("key_new_fans_count" + r6, 0), d1.l("key_new_friend_count" + r6, 0));
        this.b = r0;
        com.yy.base.event.kvo.a.c(r0, this);
    }

    public static final /* synthetic */ NewFansAndFriend j(a r0) {
        return r0.b;
    }

    public static final /* synthetic */ void k(a r0, String r1, long r2) {
        r0.n(r1, r2);
    }

    private final long l(String r4) {
        return d1.n(r4 + this.a, 0);
    }

    private final void n(String r4, long r5) {
        if (d1.e(r4 + this.a) == true) goto L6;
        d1.x(r4 + this.a, r5);
        return;
    }

    @Override // com.yy.hiyo.relation.base.friend.b
    public void a() {
        if (this.d <= 0) goto L6;
        d1.x("key_new_friend_timestamp" + this.a, this.d);
        return;
    }

    @Override // com.yy.hiyo.relation.base.friend.b
    @NotNull
    public NewFansAndFriend b() {
        return this.b;
    }

    @Override // com.yy.hiyo.relation.base.friend.b
    public void c(boolean r10) {
        long r0 = l("key_new_fans_timestamp");
        long r2 = l("key_new_friend_timestamp");
        m.l("NewFansAndFriendHandler", "requestNew uid: %d, fansTime: %d, friendTime: %d", new Object[]{Long.valueOf(this.a), Long.valueOf(r0), Long.valueOf(r2)});
        if (this.a > 0) goto L5;
        return;
    L5:
        r.o().H(new PullNewFansAndFriendsReq.Builder().uid(Long.valueOf(this.a)).fans_timestamp(Long.valueOf(r0)).friends_timestamp(Long.valueOf(r2)).build(), new b(this, r10));
    }

    @Override // com.yy.hiyo.relation.base.friend.b
    public long d() {
        return l("key_new_friend_timestamp");
    }

    @Override // com.yy.hiyo.relation.base.friend.b
    public void e(long r4) {
        this.c = r4;
        if (r4 > 0) goto L5;
        return;
    L5:
        if (d1.e("key_new_fans_timestamp" + this.a) == true) goto L9;
        d1.x("key_new_fans_timestamp" + this.a, this.c);
        return;
    }

    @Override // com.yy.hiyo.relation.base.friend.b
    public long f() {
        return l("key_new_fans_timestamp");
    }

    @Override // com.yy.hiyo.relation.base.friend.b
    public void g(long r4) {
        this.d = r4;
        if (r4 > 0) goto L5;
        return;
    L5:
        if (d1.e("key_new_friend_timestamp" + this.a) == true) goto L9;
        d1.x("key_new_friend_timestamp" + this.a, this.d);
        return;
    }

    @Override // com.yy.hiyo.relation.base.friend.b
    public void h(long r2) {
        this.b.setCp((int) r2);
    }

    @Override // com.yy.hiyo.relation.base.friend.b
    public void i() {
        if (this.c <= 0) goto L6;
        d1.x("key_new_fans_timestamp" + this.a, this.c);
        return;
    }

    public final long m() {
        return this.a;
    }

    @KvoMethodAnnotation(name = "fans", sourceClass = NewFansAndFriend.class)
    public final void onFansUpdate$relation_release(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        Integer r5 = (Integer) r4.o();
        if (r5 == null) goto L6;
        d1.w("key_new_fans_count" + this.a, r5.intValue());
        return;
    }

    @KvoMethodAnnotation(name = "friend", sourceClass = NewFansAndFriend.class)
    public final void onFriendUpdate$relation_release(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        Integer r5 = (Integer) r4.o();
        if (r5 == null) goto L6;
        d1.w("key_new_friend_count" + this.a, r5.intValue());
        return;
    }
}
