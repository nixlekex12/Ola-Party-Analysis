package com.yy.hiyo.wallet.redpacket.room.presenter;

import java.util.List;
import net.ihago.money.api.redpacket.PacketInfo;
import net.ihago.money.api.redpacket.ShareInfo;
import net.ihago.money.api.redpacket.WinnerInfo;

/* JADX INFO: loaded from: classes9.dex */
public class e {
    private PacketInfo a;
    private List<WinnerInfo> b;
    private ShareInfo c;
    private boolean d;
    private boolean e;

    public e(PacketInfo r1, List<WinnerInfo> r2, ShareInfo r3, boolean r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public String a() {
        PacketInfo r0 = this.a;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.id;
    }

    public PacketInfo b() {
        return this.a;
    }

    public ShareInfo c() {
        return this.c;
    }

    public List<WinnerInfo> d() {
        return this.b;
    }

    public boolean e() {
        return this.d;
    }

    public void f(boolean r1) {
        this.e = r1;
    }
}
