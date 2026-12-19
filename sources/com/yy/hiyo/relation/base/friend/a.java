package com.yy.hiyo.relation.base.friend;

import com.yy.hiyo.relation.base.fans.c;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import com.yy.hiyo.relation.base.friend.data.NewFriendsData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends com.hgrouter.service.b {

    /* JADX INFO: renamed from: com.yy.hiyo.relation.base.friend.a$a, reason: collision with other inner class name */
    public static final class C2279a {
        public static /* synthetic */ c a(a r0, long r1, boolean r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 2) == 0) goto L7;
            r3 = true;
        L7:
            return r0.Vh(r1, r3);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFollowModel");
        }
    }

    @Nullable
    c Ju(long r1);

    @NotNull
    b Sz(long r1);

    @Nullable
    c Vh(long r1, boolean r3);

    @NotNull
    FriendInfoList Yf();

    @NotNull
    FriendInfoList Yh(boolean r1);

    void bL();

    void mK(long r1);

    @Nullable
    NewFriendsData xe();
}
