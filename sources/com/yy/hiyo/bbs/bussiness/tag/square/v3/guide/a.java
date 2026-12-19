package com.yy.hiyo.bbs.bussiness.tag.square.v3.guide;

import android.os.Message;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.d1;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.bussiness.tag.bean.w;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends RecyclerView.q {

    @NotNull
    public static final C1125a d = null;

    @NotNull
    private final RecyclerView a;
    private final int b;

    @Nullable
    private TagBean c;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.a$a, reason: collision with other inner class name */
    public static final class C1125a {
        private C1125a() {
        }

        public /* synthetic */ C1125a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C1125a(null);
    }

    public a(@NotNull RecyclerView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "postListView");
        this.a = r2;
        this.b = r3;
    }

    private final void d() {
        RecyclerView.m r0 = this.a.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L5;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.findLastVisibleItemPosition() < 3) goto L12;
        g();
        f();
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void f() {
        this.a.removeOnScrollListener(this);
    }

    private final void g() {
        TagBean r0 = this.c;
        if (r0 == null) goto L6;
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.s.p;
        r1.obj = new w(r0);
        r1.arg1 = this.b;
        v.r().v(r1);
        return;
    }

    public final void e() {
        String r0 = "square_page_new_user_" + com.yy.appbase.account.b.n();
        if (d1.g(r0, true) == true) goto L5;
        return;
    L5:
        d1.u(r0, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        super.onScrollStateChanged(r2, r3);
        if (r3 != 0) goto L6;
        d();
        return;
    }
}
