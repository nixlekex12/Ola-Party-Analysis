package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class a<T extends BasePostInfo> extends BaseItemBinder.ViewHolder<T> {

    @NotNull
    public static final C1100a c = null;
    private static int d;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postitem.view.a b;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.a$a, reason: collision with other inner class name */
    public static final class C1100a {
        private C1100a() {
        }

        public /* synthetic */ C1100a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return a.s();
        }

        public final void b(int r1) {
            a.t(r1);
        }
    }

    static {
        c = new C1100a(null);
    }

    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    public static final /* synthetic */ int s() {
        return d;
    }

    public static final /* synthetic */ void t(int r0) {
        d = r0;
    }

    public void A() {
    }

    public void B(@NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
    }

    public final void C(@Nullable com.yy.hiyo.bbs.bussiness.post.postitem.view.a r1) {
        this.b = r1;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        w((BasePostInfo) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((BasePostInfo) r1);
    }

    @Nullable
    public final com.yy.hiyo.bbs.bussiness.post.postitem.view.a u() {
        return this.b;
    }

    public void v() {
    }

    public void w(@NotNull T r3, @Nullable List<Object> r4) {
        Intrinsics.checkNotNullParameter(r3, "item");
        if (r4 == null) goto L14;
        Iterator<T> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L24;
        Object r0 = r5.next();
        if (Intrinsics.c(r0, 2) == true) goto L9;
        if (Intrinsics.c(r0, 1) == true) goto L12;
        B(r3);
        goto L6
    L12:
        z(r3);
        goto L6
    L9:
        y(r3);
        goto L6
    L24:
        return;
    }

    public void x() {
    }

    public void y(@NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
    }

    public void z(@NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
    }
}
