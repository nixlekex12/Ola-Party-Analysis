package com.yy.hiyo.relation.findfriend.v2;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.relation.findfriend.v2.data.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class FindFriendModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "contact_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<d> contactList;

    @KvoFieldAnnotation(name = "hago_friend_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<e0> hagoFriendList;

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

    public FindFriendModuleData() {
        this.hagoFriendList = new com.yy.base.event.kvo.list.a(this, "hago_friend_list");
        this.contactList = new com.yy.base.event.kvo.list.a(this, "contact_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<d> getContactList() {
        return this.contactList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<e0> getHagoFriendList() {
        return this.hagoFriendList;
    }
}
