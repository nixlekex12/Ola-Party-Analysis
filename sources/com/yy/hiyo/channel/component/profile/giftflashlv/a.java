package com.yy.hiyo.channel.component.profile.giftflashlv;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.privilege.GetGiftEffectConfsReq;
import net.ihago.money.api.privilege.GetGiftEffectConfsRes;
import net.ihago.money.api.privilege.GetGiftEffectsReq;
import net.ihago.money.api.privilege.GetGiftEffectsRes;
import net.ihago.money.api.privilege.PrivilegeNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final C1333a c = null;

    @Nullable
    private Function1<? super PrivilegeNotify, Unit> a;

    @NotNull
    private final d b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.profile.giftflashlv.a$a, reason: collision with other inner class name */
    public static final class C1333a {
        private C1333a() {
        }

        public /* synthetic */ C1333a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<GetGiftEffectConfsRes> {
        final /* synthetic */ Function1<GetGiftEffectConfsRes, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super GetGiftEffectConfsRes, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetGiftEffectConfsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetGiftEffectConfsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (r.u(r4) == false) goto L5;
            this.d.invoke(r3);
        L5:
            m.l("UserGFDataModel", "code " + r4 + " msgTip" + r6 + " data" + r3.effect_confs, new Object[0]);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<GetGiftEffectsRes> {
        final /* synthetic */ Function1<GetGiftEffectsRes, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super GetGiftEffectsRes, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetGiftEffectsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetGiftEffectsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            if (r.u(r3) == false) goto L5;
            this.d.invoke(r2);
        L5:
            m.l("UserGFDataModel", "code " + r3 + " msgTip" + r5, new Object[0]);
        }
    }

    public static final class d implements f<PrivilegeNotify> {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull PrivilegeNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("UserGFDataModel", "onNotify uri" + r4.uri + ' ', new Object[0]);
            Function1 r0 = a.a(this.a);
            if (r0 == null) goto L6;
            r0.invoke(r4);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.privilege";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((PrivilegeNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        c = new C1333a(null);
    }

    public a() {
        this.b = new d(this);
    }

    public static final /* synthetic */ Function1 a(a r0) {
        return r0.a;
    }

    public final void b(@NotNull Function1<? super GetGiftEffectConfsRes, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetGiftEffectConfsReq r0 = new GetGiftEffectConfsReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).build();
        r.o().H(r0, new b(r4));
    }

    public final void c(@NotNull List<Long> r4, @NotNull Function1<? super GetGiftEffectsRes, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "uids");
        Intrinsics.checkNotNullParameter(r5, "callback");
        GetGiftEffectsReq r6 = new GetGiftEffectsReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).uids(r4).build();
        r.o().H(r6, new c(r5));
    }

    public final void d(@NotNull Function1<? super PrivilegeNotify, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        r.o().B(this.b);
    }

    public final void e() {
        this.a = null;
        r.o().S(this.b);
    }
}
