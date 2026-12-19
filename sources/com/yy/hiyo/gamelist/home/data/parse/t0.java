package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.socialmdeia.SocialMediaInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.socialmedia.SocialMediaItemData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 implements i0<List<AItemData>, List<AItemData>> {

    @NotNull
    private final i0.a a;

    @Nullable
    private SocialMediaItemData b;
    private boolean c;

    public static final class a implements com.yy.appbase.callback.b<SocialMediaInfo> {
        final /* synthetic */ t0 a;

        a(t0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(SocialMediaInfo r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            SocialMediaItemData r4 = t0.d(this.a);
            if (r4 == null) goto L7;
            r4.setCanShow(false);
            return;
        }

        public void a(@Nullable SocialMediaInfo r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.l("SocialMediaParse", "check onSuccess canShow " + r4, new Object[0]);
            if (r4 == null) goto L9;
            if (r4.a() == false) goto L9;
            t0.f(this.a, new SocialMediaItemData(r4));
            SocialMediaItemData r6 = t0.d(this.a);
            Intrinsics.e(r6);
            r6.moduleId = "social_medial_module_id";
            SocialMediaItemData r7 = t0.d(this.a);
            Intrinsics.e(r7);
            r7.contentId = "social_medial_content_id";
        L7:
            t0.c(this.a).onDataChanged();
            return;
        L9:
            if (t0.d(this.a) == null) goto L15;
            SocialMediaItemData r8 = t0.d(this.a);
            if (r8 == null) goto L7;
            r8.setCanShow(false);
            goto L7
        }
    }

    public t0(@NotNull i0.a r2) {
        Intrinsics.checkNotNullParameter(r2, "mDataChanged");
        this.a = r2;
    }

    public static /* synthetic */ void b(t0 r0) {
        k(r0);
    }

    public static final /* synthetic */ i0.a c(t0 r0) {
        return r0.a;
    }

    public static final /* synthetic */ SocialMediaItemData d(t0 r0) {
        return r0.b;
    }

    public static final /* synthetic */ void f(t0 r0, SocialMediaItemData r1) {
        r0.b = r1;
    }

    private final void g() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.hgrouter.service.b r1 = r0.U(com.yy.appbase.service.d0.class);
        Intrinsics.e(r1);
        ((com.yy.appbase.service.d0) r1).Xo(new a(this));
    }

    private final List<AItemData> j(List<AItemData> r3) {
        if (r3.isEmpty() == false) goto L5;
    L20:
        return r3;
    L5:
        if (this.b == null) goto L20;
        ArrayList r0 = new ArrayList();
        r0.addAll(r3);
        if (r0.size() <= 0) goto L19;
        SocialMediaItemData r4 = this.b;
        if (r4 == null) goto L19;
        if (r4.getCanShow() == false) goto L17;
        if (r0.contains(r4) == true) goto L19;
        r0.add(0, r4);
        goto L19
    L17:
        if (r0.contains(r4) == false) goto L19;
        r0.remove(r4);
    L19:
        return r0;
    }

    private static final void k(t0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public /* synthetic */ void a(boolean r1, boolean r2) {
        h0.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.g0
    public /* synthetic */ void e() {
        f0.a(this);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public void h() {
        this.c = true;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.g0
    @NotNull
    public p0<List<AItemData>> i(@NotNull com.yy.hiyo.gamelist.home.data.u r3, @NotNull p0<List<AItemData>> r4) {
        Intrinsics.checkNotNullParameter(r3, "res");
        Intrinsics.checkNotNullParameter(r4, "last");
        List<AItemData> r5 = r4.b;
        Intrinsics.checkNotNullExpressionValue(r5, "last.data");
        List<AItemData> r6 = r5;
        if (r4.b() == false) goto L5;
    L8:
        List<AItemData> r7 = r4.b;
        Intrinsics.checkNotNullExpressionValue(r7, "last.data");
        r6 = j(r7);
        boolean r8 = true;
    L10:
        return new p0(r8, r6);
    L5:
        if (this.b != null) goto L8;
        r8 = false;
        goto L10
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public void l() {
        com.yy.base.taskexecutor.u.W(new s0(this));
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0
    public /* synthetic */ void m(Object r1) {
        h0.c(this, r1);
    }
}
