package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class OnlineUserSearchData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "online_user_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<z0> onlineUserList;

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

    public OnlineUserSearchData() {
        this.onlineUserList = new com.yy.base.event.kvo.list.a(this, "online_user_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<z0> getOnlineUserList() {
        return this.onlineUserList;
    }
}
