package com.yy.hiyo.channel.base.rolepermission;

import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.rolepermission.a$a, reason: collision with other inner class name */
    public interface InterfaceC1212a {
        @UiThread
        void Q1(long r1, RoleSession r3);
    }

    boolean J2(long r1, RolePermission... r3);

    void be(InterfaceC1212a r1);

    void h0(long r1, com.yy.base.callback.a<RoleSession> r3);

    void t0(InterfaceC1212a r1);

    RoleSession y8(long r1);
}
