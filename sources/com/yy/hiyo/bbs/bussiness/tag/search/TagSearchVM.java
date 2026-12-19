package com.yy.hiyo.bbs.bussiness.tag.search;

import android.content.SharedPreferences;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.y0;
import com.yy.hiyo.bbs.service.k0;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.List;
import java.util.Set;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagSearchVM extends BasePresenter<com.yy.hiyo.mvp.base.h> {

    @NotNull
    private final t<TagSearchWindow.a> a;

    @NotNull
    private final t<Set<String>> b;

    @NotNull
    private final LiveData<Boolean> c;
    private String d;

    @NotNull
    private final SharedPreferences f;

    public static final class a implements com.yy.appbase.callback.b<List<? extends TagBean>> {
        final /* synthetic */ TagSearchVM a;

        a(TagSearchVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends TagBean> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            String r4 = TagSearchVM.Ye(this.a);
            if (r4 != null) goto L6;
            Intrinsics.x("lastSearchKeyword");
            r4 = null;
        L6:
            if (Intrinsics.c(r4, r3[0]) == true) goto L8;
            return;
        L8:
            this.a.df().n(TagSearchWindow.a.c.a);
        }

        public void a(@NotNull List<TagBean> r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r5, "ext");
            String r0 = TagSearchVM.Ye(this.a);
            if (r0 != null) goto L6;
            Intrinsics.x("lastSearchKeyword");
            r0 = null;
        L6:
            if (Intrinsics.c(r0, r5[0]) == true) goto L8;
            return;
        L8:
            t<TagSearchWindow.a> r1 = this.a.df();
            Object r6 = r5[0];
            Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
            r1.n(new TagSearchWindow.a.C1120a((String) r6, r4));
        }
    }

    public TagSearchVM() {
        t<TagSearchWindow.a> r0 = new t();
        this.a = r0;
        t<Set<String>> r1 = new t();
        this.b = r1;
        LiveData<Boolean> r2 = c0.a(((com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.b.class)).w1(), new f());
        Intrinsics.checkNotNullExpressionValue(r2, "map(\n            Service…cket > 0 } ?: false\n    }");
        this.c = r2;
        SharedPreferences r3 = k0.a.a();
        this.f = r3;
        r0.q(TagSearchWindow.a.e.a);
        Set<String> r4 = r3.getStringSet("key_tag_search_history", s0.d());
        Intrinsics.e(r4);
        r1.q(r.Y0(r.N0(r4, 15)));
    }

    public static /* synthetic */ Boolean Xe(com.yy.hiyo.bbs.base.bean.b r0) {
        return Ze(r0);
    }

    public static final /* synthetic */ String Ye(TagSearchVM r0) {
        return r0.d;
    }

    private static final Boolean Ze(com.yy.hiyo.bbs.base.bean.b r1) {
        boolean r0 = false;
        if (r1 == null) goto L8;
        if (r1.d() <= 0) goto L8;
        r0 = true;
    L8:
        return Boolean.valueOf(r0);
    }

    public final void af() {
        Set<String> r0 = this.b.f();
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        SharedPreferences.Editor r1 = this.f.edit();
        Intrinsics.checkNotNullExpressionValue(r1, "editor");
        r1.remove("key_tag_search_history");
        r1.apply();
        t<Set<String>> r2 = this.b;
        r2.q(r2.f());
        this.a.q(TagSearchWindow.a.b.a);
    }

    @NotNull
    public final LiveData<Boolean> bf() {
        return this.c;
    }

    @NotNull
    public final t<Set<String>> cf() {
        return this.b;
    }

    @NotNull
    public final t<TagSearchWindow.a> df() {
        return this.a;
    }

    public final void ef(@NotNull String r4, @NotNull y0 r5) {
        Intrinsics.checkNotNullParameter(r4, "name");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        this.a.q(TagSearchWindow.a.d.a);
        this.d = r4;
        Set<String> r0 = this.b.f();
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.add(r4));
    L7:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L10;
        SharedPreferences.Editor r2 = this.f.edit();
        Intrinsics.checkNotNullExpressionValue(r2, "editor");
        r2.putStringSet("key_tag_search_history", this.b.f());
        r2.apply();
        t<Set<String>> r3 = this.b;
        r3.q(r3.f());
    L10:
        if (r5.b() != FromType.POST_EDITOR) goto L12;
        int r6 = 1;
    L13:
        ((com.yy.hiyo.bbs.base.service.j) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.j.class)).GA(r4, "", r6, new a(this));
        return;
    L12:
        r6 = 0;
        goto L13
    L5:
        r1 = null;
        goto L7
    }
}
