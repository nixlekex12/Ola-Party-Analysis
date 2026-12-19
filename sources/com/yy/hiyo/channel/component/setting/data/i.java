package com.yy.hiyo.channel.component.setting.data;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements IGroupItem<g> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final g a;
    private int b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final i a(@NotNull i r9, int r10) {
            Intrinsics.checkNotNullParameter(r9, "item");
            ChannelUser r0 = i.b(r9).a();
            if (r0 == null) goto L5;
            long r1 = r0.uid;
        L6:
            ChannelUser r3 = i.b(r9).a();
            if (r3 == null) goto L9;
            String r4 = r3.remark;
        L11:
            return new i(new g(ChannelUser.obtain(r1, r10, r4), i.b(r9).c(), i.b(r9).b()), r9.d(), r9.e(), false, 8, null);
        L9:
            r4 = null;
            goto L11
        L5:
            r1 = 0;
            goto L6
        }
    }

    static {
        g = new a(null);
    }

    public i(@NotNull g r2, int r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "mData");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ i(g r2, int r3, boolean r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = 1;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = false;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = false;
    L11:
        this(r2, r3, r4, r5);
    }

    public static final /* synthetic */ g b(i r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.IGroupItem
    public /* bridge */ /* synthetic */ g a() {
        return c();
    }

    @NotNull
    public g c() {
        return this.a;
    }

    public final int d() {
        return this.b;
    }

    public final boolean e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if ((r5 instanceof i) == false) goto L20;
        if (this.a.c() == null) goto L17;
        i r6 = (i) r5;
        if (r6.a.c() == null) goto L21;
        UserInfoKS r0 = this.a.c();
        Long r1 = null;
        if (r0 == null) goto L11;
        Long r2 = Long.valueOf(r0.uid);
    L12:
        UserInfoKS r7 = r6.a.c();
        if (r7 == null) goto L16;
        r1 = Long.valueOf(r7.uid);
    L16:
        return Intrinsics.c(r2, r1);
    L11:
        r2 = null;
        goto L12
    L21:
        return false;
    L17:
        return false;
    L20:
        return super.equals(r5);
    }

    public final boolean f() {
        return this.d;
    }

    public final boolean g() {
        return this.f;
    }

    public final boolean h() {
        return this.e;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.c);
    }

    public final void i(boolean r1) {
        this.c = r1;
    }

    public final void j(boolean r1) {
        this.d = r1;
    }

    public final void k(boolean r1) {
        this.f = r1;
    }

    public final void l(boolean r1) {
        this.e = r1;
    }

    public final void m(int r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.IGroupItem
    public int type() {
        return this.b;
    }
}
