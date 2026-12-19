package com.yy.hiyo.channel.family;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class MemberPageData extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "kvo_member_num")
    private long memberNum;

    @KvoFieldAnnotation(name = "kvo_family_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<a> totalList;

    public MemberPageData() {
        this.totalList = new com.yy.base.event.kvo.list.a(this, "kvo_family_list");
    }

    public final long getMemberNum() {
        return this.memberNum;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<a> getTotalList() {
        return this.totalList;
    }

    public final void setMemberNum(long r1) {
        setValue("kvo_member_num", Long.valueOf(r1));
    }
}
