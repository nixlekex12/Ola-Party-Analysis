package com.yy.hiyo.channel.plugins.radio.sticker;

import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.cbase.channelhiido.f;
import com.yy.hiyo.channel.plugins.radio.sticker.callback.e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b implements e {

    @NotNull
    public static final a e = null;

    @NotNull
    private com.yy.hiyo.channel.plugins.radio.sticker.a a;

    @Nullable
    private String b;

    @NotNull
    private t<List<com.yy.hiyo.channel.plugins.radio.sticker.base.a>> c;

    @NotNull
    private t<Map<Long, com.yy.hiyo.channel.plugins.radio.sticker.base.a>> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.sticker.b$b, reason: collision with other inner class name */
    public static final class C1644b implements com.yy.hiyo.channel.plugins.radio.sticker.callback.b {
        final /* synthetic */ b a;

        C1644b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.b
        public void onError(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.b
        public void onSuccess(@NotNull List<com.yy.hiyo.channel.plugins.radio.sticker.base.a> r8) {
            Intrinsics.checkNotNullParameter(r8, "list");
            LinkedHashMap r0 = new LinkedHashMap();
            if (r.f(r8) == true) goto L12;
            StringBuilder r1 = new StringBuilder();
            int r2 = 0;
            int r3 = r8.size();
        L5:
            if (r2 >= r3) goto L11;
            com.yy.hiyo.channel.plugins.radio.sticker.base.a r4 = r8.get(r2);
            r0.put(Long.valueOf(r4.e()), r4);
            int r5 = r8.size() - 1;
            r1.append(r4.c());
            if (r2 == r5) goto L10;
            r1.append("#");
        L10:
            r2 = r2 + 1;
            goto L5
        L11:
            f r9 = f.a;
            String r6 = r1.toString();
            Intrinsics.checkNotNullExpressionValue(r6, "ids.toString()");
            r9.J0(r6);
        L12:
            this.a.h().q(r0);
        }
    }

    public static final class c implements com.yy.hiyo.channel.plugins.radio.sticker.callback.b {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.b
        public void onError(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.b
        public void onSuccess(@NotNull List<com.yy.hiyo.channel.plugins.radio.sticker.base.a> r2) {
            Intrinsics.checkNotNullParameter(r2, "list");
            this.a.i().q(r2);
        }
    }

    static {
        e = new a(null);
    }

    public b(@Nullable String r2) {
        this.a = new com.yy.hiyo.channel.plugins.radio.sticker.a();
        this.b = r2;
        this.c = new t();
        this.d = new t();
        this.a.d(this);
    }

    private final void k(com.yy.hiyo.channel.plugins.radio.sticker.base.a r4, boolean r5) {
        Map<Long, com.yy.hiyo.channel.plugins.radio.sticker.base.a> r0 = this.d.f();
        if (r0 != null) goto L5;
        r0 = new LinkedHashMap();
    L5:
        long r1 = r4.e();
        if (r5 == false) goto L8;
        r0.put(Long.valueOf(r1), r4);
    L9:
        this.d.q(r0);
        return;
    L8:
        r0.remove(Long.valueOf(r1));
        f.a.C(r4.c());
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.e
    public void a() {
        LinkedHashMap r0 = new LinkedHashMap();
        if (r.g(this.d.f()) == true) goto L8;
        Map<Long, com.yy.hiyo.channel.plugins.radio.sticker.base.a> r1 = this.d.f();
        Intrinsics.e(r1);
        Iterator<com.yy.hiyo.channel.plugins.radio.sticker.base.a> r2 = r1.values().iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        com.yy.hiyo.channel.plugins.radio.sticker.base.a r3 = r2.next();
        f.a.C(r3.c());
    L8:
        this.d.q(r0);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.e
    public void b(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r2) {
        Intrinsics.checkNotNullParameter(r2, "stickerInfo");
        k(r2, true);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.e
    public void c(@NotNull List<Long> r10) {
        Intrinsics.checkNotNullParameter(r10, "seqIdList");
        if (r.f(r10) == true) goto L8;
        Iterator<Long> r11 = r10.iterator();
    L6:
        if (r11.hasNext() == false) goto L10;
        k(new com.yy.hiyo.channel.plugins.radio.sticker.base.a(0, "", "", "", 0, r11.next().longValue()), false);
        goto L6
    L10:
        return;
    }

    public final void d(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r3, @Nullable com.yy.hiyo.channel.plugins.radio.sticker.callback.a r4) {
        Intrinsics.checkNotNullParameter(r3, "stickerInfo");
        this.a.e(this.b, r3, r4);
    }

    public final void e() {
        this.a.i();
    }

    public final void f() {
        this.a.f(this.b, new C1644b(this));
    }

    public final void g() {
        if (r.f(this.c.f()) == false) goto L6;
        this.a.h(this.b, new c(this));
        return;
    }

    @NotNull
    public final t<Map<Long, com.yy.hiyo.channel.plugins.radio.sticker.base.a>> h() {
        return this.d;
    }

    @NotNull
    public final t<List<com.yy.hiyo.channel.plugins.radio.sticker.base.a>> i() {
        return this.c;
    }

    public final void j(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r5) {
        Intrinsics.checkNotNullParameter(r5, "stickerInfo");
        this.a.g(this.b, r5.e());
    }
}
