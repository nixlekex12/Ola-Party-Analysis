package com.yy.hiyo.proto;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a<T> implements com.yy.hiyo.proto.notify.b<T> {

    /* JADX INFO: renamed from: com.yy.hiyo.proto.a$a, reason: collision with other inner class name */
    public static class C2251a {
        public String a;
        public String b;
        public long c;
        public String d;

        public C2251a() {
        }
    }

    public a() {
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public void a(T r1, C2251a r2) {
        u(r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public void u(@NonNull T r1) {
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
