package com.yy.hiyo.im.session.viewmodel;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ActiveFriendsData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_friends_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.hiyo.im.session.viewmodel.a> friendsList;

    @KvoFieldAnnotation(name = "kvo_strategy_recc")
    private boolean isRecommend;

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

    public ActiveFriendsData() {
        this.friendsList = new com.yy.base.event.kvo.list.a(this, "kvo_friends_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.im.session.viewmodel.a> getFriendsList() {
        return this.friendsList;
    }

    public final boolean isRecommend() {
        return this.isRecommend;
    }

    public final void setRecommend(boolean r2) {
        setValue("kvo_strategy_recc", Boolean.valueOf(r2));
    }
}
