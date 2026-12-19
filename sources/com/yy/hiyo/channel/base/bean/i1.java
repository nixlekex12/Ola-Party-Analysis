package com.yy.hiyo.channel.base.bean;

import com.yy.appbase.kvo.UserInfoKS;
import net.ihago.channel.srv.edge.NoticeChannelInfo;

/* JADX INFO: loaded from: classes6.dex */
public class i1 {
    private NoticeChannelInfo a;
    private UserInfoKS b;
    private String c;

    public i1() {
    }

    public NoticeChannelInfo a() {
        return this.a;
    }

    public String b() {
        return this.c;
    }

    public UserInfoKS c() {
        return this.b;
    }

    public void d(NoticeChannelInfo r1) {
        this.a = r1;
    }

    public void e(String r1) {
        this.c = r1;
    }

    public void f(UserInfoKS r1) {
        this.b = r1;
    }
}
