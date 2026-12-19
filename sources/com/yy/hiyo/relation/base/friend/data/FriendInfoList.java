package com.yy.hiyo.relation.base.friend.data;

import com.yy.base.env.l;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.relation.base.data.KvoData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class FriendInfoList extends KvoData {

    @NotNull
    public static final a Companion = null;
    private boolean first;

    @KvoFieldAnnotation(name = "friendList")
    @NotNull
    private List<com.yy.hiyo.relation.base.friend.data.a> friendList;
    private long timestamp;

    @KvoFieldAnnotation(name = "uidList")
    @NotNull
    private List<Long> uidList;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public FriendInfoList() {
        if (l.F() == true) goto L5;
        List<com.yy.hiyo.relation.base.friend.data.a> r0 = new ArrayList();
    L6:
        this.friendList = r0;
        this.uidList = new ArrayList();
        return;
    L5:
        r0 = c.a(this, r.m());
        goto L6
    }

    public final boolean getFirst() {
        return this.first;
    }

    @NotNull
    public final List<com.yy.hiyo.relation.base.friend.data.a> getFriendList() {
        return this.friendList;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final List<Long> getUidList() {
        return this.uidList;
    }

    @Override // com.yy.hiyo.relation.base.data.KvoData
    public void reset() {
        super.reset();
        setFriendList(new ArrayList());
        setUidList(new ArrayList());
        this.timestamp = 0;
        this.first = false;
    }

    public final void setFirst(boolean r1) {
        this.first = r1;
    }

    public final void setFriendList(@NotNull List<com.yy.hiyo.relation.base.friend.data.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        if (l.F() == false) goto L6;
        r2 = c.a(this, r2);
    L6:
        setValue("friendList", r2);
    }

    public final void setTimestamp(long r1) {
        this.timestamp = r1;
    }

    public final void setUidList(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("uidList", r2);
    }
}
