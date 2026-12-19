package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.post.f;
import com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.callback.b;
import com.yy.hiyo.bbs.bussiness.post.postitem.a;
import com.yy.hiyo.bbs.bussiness.post.postitem.posttype.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a<T extends BasePostInfo, V extends com.yy.hiyo.bbs.bussiness.post.postitem.a> extends BaseItemBinder.ViewHolder<T> {

    @NotNull
    private final V b;

    @Nullable
    private l c;

    @Nullable
    private b d;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.post.a$a, reason: collision with other inner class name */
    public static final class C1105a implements com.yy.hiyo.bbs.bussiness.post.b {
        final /* synthetic */ a<T, V> a;

        C1105a(a<T, V> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.b
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "postId");
            com.yy.hiyo.bbs.bussiness.post.b.a.a(this, r2);
            b r0 = this.a.s();
            if (r0 == null) goto L6;
            r0.postDeleted(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.b
        public void b(boolean r1, @Nullable Integer r2) {
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.b
        public void c(boolean r1, int r2, @Nullable Integer r3) {
            com.yy.hiyo.bbs.bussiness.post.b.a.b(this, r1, r2, r3);
        }
    }

    public a(@NotNull V r2) {
        Intrinsics.checkNotNullParameter(r2, "mView");
        super(r2);
        this.b = r2;
    }

    @Nullable
    protected final b s() {
        return this.d;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        u((BasePostInfo) r1);
    }

    @NotNull
    public final V t() {
        return this.b;
    }

    public void u(@NotNull T r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        f r1 = f.a;
        Context r2 = this.b.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mView.context");
        V r4 = this.b;
        b r0 = this.d;
        if (r0 == null) goto L5;
        int r6 = r0.getPostDetailFrom();
    L6:
        l r9 = r1.a(r2, r8, r4, 1, r6);
        this.c = r9;
        if (r9 == null) goto L10;
        r9.d(new C1105a(this));
        return;
    L10:
        return;
    L5:
        r6 = -1;
        goto L6
    }

    public final void v(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }
}
