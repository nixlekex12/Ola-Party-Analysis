package com.yy.hiyo.relation.friend;

import com.yy.base.g;
import com.yy.hiyo.relation.base.fans.c;
import com.yy.hiyo.relation.base.friend.b;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import com.yy.hiyo.relation.base.friend.data.NewFriendsData;
import com.yy.hiyo.relation.fanslist.f;
import com.yy.hiyo.relation.friend.data.FriendListRepository;
import com.yy.hiyo.relation.friend.proto.FriendListProto;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FriendService implements com.yy.hiyo.relation.base.friend.a {

    @Nullable
    private a a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    public FriendService() {
        this.b = k.b(FriendService$listRepository$2.INSTANCE);
        this.c = k.b(new FriendService$friendListProto$2(this));
    }

    public static final /* synthetic */ FriendListRepository b(FriendService r0) {
        return r0.d();
    }

    private final FriendListProto c() {
        return (FriendListProto) this.c.getValue();
    }

    private final FriendListRepository d() {
        return (FriendListRepository) this.b.getValue();
    }

    @Override // com.yy.hiyo.relation.base.friend.a
    @Nullable
    public c Ju(long r3) {
        return new f(r3, Sz(r3));
    }

    @Override // com.yy.hiyo.relation.base.friend.a
    @NotNull
    public b Sz(long r6) {
        boolean r0 = true;
        if (r6 <= 0) goto L5;
    L9:
        a r1 = this.a;
        if (r1 != null) goto L12;
    L14:
        r0 = false;
    L15:
        if (r0 == true) goto L18;
        this.a = null;
    L18:
        if (this.a != null) goto L20;
        this.a = new a(r6);
    L20:
        a r7 = this.a;
        Intrinsics.e(r7);
        return r7;
    L12:
        if (r1.m() != r6) goto L14;
    L5:
        if ((!g.f) == true) goto L9;
        throw new IllegalArgumentException("uid illegal".toString());
    }

    @Override // com.yy.hiyo.relation.base.friend.a
    @Nullable
    public c Vh(long r2, boolean r4) {
        com.yy.hiyo.relation.followlist.g r0 = new com.yy.hiyo.relation.followlist.g(r2);
        r0.s(r4);
        return r0;
    }

    @Override // com.yy.hiyo.relation.base.friend.a
    @NotNull
    public FriendInfoList Yf() {
        return d().B();
    }

    @Override // com.yy.hiyo.relation.base.friend.a
    @NotNull
    public FriendInfoList Yh(boolean r3) {
        FriendInfoList r0 = d().B();
        c().e(r3);
        return r0;
    }

    @Override // com.yy.hiyo.relation.base.friend.a
    public void bL() {
        d().N();
    }

    @Override // com.yy.hiyo.relation.base.friend.a
    public void mK(long r2) {
        d().u(r2);
    }

    @Override // com.yy.hiyo.relation.base.friend.a
    @Nullable
    public NewFriendsData xe() {
        return d().E();
    }
}
