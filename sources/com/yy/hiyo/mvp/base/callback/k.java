package com.yy.hiyo.mvp.base.callback;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import com.squareup.wire.AndroidMessage;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public final class k<T extends AndroidMessage<T, ?>> extends com.yy.hiyo.proto.callback.d<T> implements u<Boolean> {

    @Nullable
    private com.yy.hiyo.proto.callback.d<T> d;

    @Nullable
    private WeakReference<a> f;

    public k() {
    }

    public static /* synthetic */ Unit m(a r0, k r1) {
        return p(r0, r1);
    }

    public static /* synthetic */ void n(k r0, a r1) {
        r0.q(r1);
    }

    private boolean o() {
        WeakReference<a> r0 = this.f;
        if (r0 == null) goto L5;
        a r1 = r0.get();
    L7:
        if (this.d == null) goto L13;
        if (r1 == null) goto L13;
        if (Boolean.TRUE.equals(r1.isDestroyData().f()) == true) goto L13;
        return false;
    L13:
        return true;
    L5:
        r1 = null;
        goto L7
    }

    private static /* synthetic */ Unit p(a r0, k r1) {
        r0.isDestroyData().k(r1);
        return null;
    }

    private /* synthetic */ void q(a r1) {
        r1.isDestroyData().o(this);
    }

    public static <T extends AndroidMessage<T, ?>> k<T> r(final a r2, com.yy.hiyo.proto.callback.d<T> r3) {
        final k<T> r0 = new k();
        ((k) r0).f = new WeakReference(r2);
        ((k) r0).d = r3;
        com.yy.hiyo.mvp.base.a.d(new i(r2, r0));
        return r0;
    }

    private void t() {
        WeakReference<a> r0 = this.f;
        if (r0 == null) goto L8;
        final a r1 = r0.get();
        if (r1 == null) goto L7;
        com.yy.base.taskexecutor.u.W(new j(this, r1));
    L7:
        this.f.clear();
        this.f = null;
    L8:
        this.d = null;
    }

    @Override // com.yy.hiyo.proto.callback.b
    public long b() {
        com.yy.hiyo.proto.callback.d<T> r0 = this.d;
        if (r0 == null) goto L7;
        return r0.b();
    L7:
        return super.b();
    }

    @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
    public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
        u((AndroidMessage) r1);
    }

    @Override // com.yy.hiyo.proto.callback.b
    public boolean f(boolean r3, String r4, int r5) {
        if (o() == false) goto L6;
        t();
        return false;
    L6:
        com.yy.hiyo.proto.callback.d<T> r0 = this.d;
        if (r0 == null) goto L12;
        boolean r6 = r0.f(r3, r4, r5);
        if (r6 == true) goto L11;
        t();
    L11:
        return r6;
    L12:
        return false;
    }

    @Override // com.yy.hiyo.proto.callback.b
    public boolean g(boolean r3) {
        if (o() == false) goto L6;
        t();
        return false;
    L6:
        com.yy.hiyo.proto.callback.d<T> r0 = this.d;
        if (r0 == null) goto L12;
        boolean r4 = r0.g(r3);
        if (r4 == true) goto L11;
        t();
    L11:
        return r4;
    L12:
        return false;
    }

    @Override // com.yy.hiyo.proto.callback.d
    public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
        v((AndroidMessage) r1, r2, r4);
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(@Nullable Boolean r1) {
        s(r1);
    }

    public void s(@Nullable Boolean r2) {
        if (Boolean.TRUE.equals(r2) == false) goto L6;
        t();
        return;
    }

    public void u(@Nullable T r2) {
        super.e(r2);
        if (o() == true) goto L7;
        com.yy.hiyo.proto.callback.d<T> r0 = this.d;
        if (r0 == null) goto L7;
        r0.e(r2);
    L7:
        t();
    }

    public void v(@NonNull T r2, long r3, String r5) {
        super.l(r2, r3, r5);
        if (o() == true) goto L7;
        com.yy.hiyo.proto.callback.d<T> r0 = this.d;
        if (r0 == null) goto L7;
        r0.l(r2, r3, r5);
    L7:
        t();
    }
}
