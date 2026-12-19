package com.yy.hiyo.proto.callback;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.r;

/* JADX INFO: loaded from: classes9.dex */
public class k<T extends AndroidMessage<?, ?>> extends d<T> {
    private String d;
    private boolean f;

    public k() {
        this.d = "SimpleProtoCallback";
    }

    public k(String r2) {
        this(r2, false);
    }

    public k(String r2, boolean r3) {
        this.d = "SimpleProtoCallback";
        this.d = r2 + " SimpleProtoCallback";
        this.f = r3;
    }

    public static /* synthetic */ void m(k r0) {
        r0.s();
    }

    public static /* synthetic */ void n(k r0, String r1, int r2) {
        r0.r(r1, r2);
    }

    private boolean o() {
        if (l.F() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f == false) goto L7;
        return true;
    }

    private void p(String r5, int r6) {
        m.d(this.d, "doMock reason %s, code %d", new Object[]{r5, Integer.valueOf(r6)});
        AndroidMessage r0 = t();
        if (r0 == null) goto L5;
        w(r0, 0, "");
        return;
    L5:
        u(r5, r6);
    }

    private /* synthetic */ void r(String r3, int r4) {
        if (o() == false) goto L5;
        p(r3, r4);
        return;
    L5:
        u("retryWhenError " + r3, r4);
    }

    private /* synthetic */ void s() {
        if (o() == false) goto L5;
        p("retryWhenTimeout", 99);
        return;
    L5:
        u("retryWhenTimeout", 99);
    }

    @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
    @Deprecated
    public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
        v((AndroidMessage) r1);
    }

    @Override // com.yy.hiyo.proto.callback.b
    public boolean f(boolean r1, final String r2, final int r3) {
        u.W(new j(this, r2, r3));
        return false;
    }

    @Override // com.yy.hiyo.proto.callback.b
    public boolean g(boolean r1) {
        u.W(new i(this));
        return false;
    }

    @Override // com.yy.hiyo.proto.callback.d
    public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
        w((AndroidMessage) r1, r2, r4);
    }

    protected boolean q(long r1) {
        return r.u(r1);
    }

    protected T t() {
        return null;
    }

    public void u(String r4, int r5) {
        m.d(this.d, "onError reason: %s, code: %d", new Object[]{r4, Integer.valueOf(r5)});
    }

    @Deprecated
    public void v(@Nullable T r3) {
        if (m.o() == false) goto L7;
        m.l(this.d, "onResponse!", new Object[0]);
        return;
    }

    public void w(@NonNull T r3, long r4, String r6) {
        if (com.yy.base.utils.g.e() == true) goto L11;
        String r5 = this.d;
        Object[] r0 = new Object[2];
        r0[0] = String.valueOf(r4);
        if (r6 != null) goto L9;
        r6 = "";
    L9:
        r0[1] = r6;
        m.l(r5, "onResponse code:%s, msgTip:%s!", r0);
        return;
    }
}
