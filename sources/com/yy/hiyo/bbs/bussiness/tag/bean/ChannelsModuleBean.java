package com.yy.hiyo.bbs.bussiness.tag.bean;

import androidx.annotation.MainThread;
import com.yy.appbase.common.DataStatus;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelsModuleBean implements e0 {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private final List<i> c;
    private boolean d;

    @NotNull
    private String f;

    @NotNull
    private String g;
    private int h;

    @NotNull
    private final kotlin.j i;

    @SourceDebugExtension
    public static final class a implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ ChannelsModuleBean a;

        a(ChannelsModuleBean r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
            ChannelsModuleBean.a(this.a).d(DataStatus.READY, Boolean.FALSE);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, @Nullable List<UserInfoKS> r5) {
            if (r5 == null) goto L13;
            LinkedHashMap r0 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(kotlin.collections.r.w(r5, 10)), 16));
            Iterator<T> r6 = r5.iterator();
        L5:
            if (r6.hasNext() == false) goto L7;
            UserInfoKS r7 = (UserInfoKS) r6.next();
            r0.put(Long.valueOf(r7.uid), r7);
            goto L5
        L7:
            Iterator<T> r8 = this.a.b().iterator();
        L9:
            if (r8.hasNext() == false) goto L13;
            i r9 = (i) r8.next();
            UserInfoKS r1 = (UserInfoKS) r0.get(Long.valueOf(r9.getOwnerUid()));
            if (r1 == null) goto L9;
            com.yy.hiyo.bbs.bussiness.common.r.a.y(r9, r1);
        L13:
            ChannelsModuleBean.a(this.a).d(DataStatus.READY, Boolean.TRUE);
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return com.yy.appbase.service.callback.z.a(this);
        }
    }

    public ChannelsModuleBean() {
        this.a = "";
        this.b = "";
        this.c = new ArrayList();
        this.f = "";
        this.g = "";
        this.i = kotlin.k.b(ChannelsModuleBean$ownerInfoStatus$2.INSTANCE);
    }

    public static final /* synthetic */ com.yy.appbase.common.p a(ChannelsModuleBean r0) {
        return r0.e();
    }

    private final com.yy.appbase.common.p<Boolean> e() {
        return (com.yy.appbase.common.p) this.i.getValue();
    }

    @NotNull
    public final List<i> b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    public final int g() {
        return this.h;
    }

    @MainThread
    @NotNull
    public final com.yy.appbase.common.p<Boolean> h() {
        if (e().b() != DataStatus.NONE) goto L10;
        e().c(DataStatus.LOADING);
        List<i> r0 = this.c;
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        r1.add(Long.valueOf(((i) r2.next()).getOwnerUid()));
        goto L6
    L8:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r1, new a(this));
    L10:
        return e();
    }

    public final void i(boolean r1) {
        this.d = r1;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    @NotNull
    public String toString() {
        return "ChannelsModuleBean( tagId='" + this.f + "', topicId='" + this.g + "', icon='" + this.a + "', name='" + this.b + "', channels=" + this.c + ", hasMore=" + this.d + ')';
    }
}
