package com.yy.hiyo.gamelist.home.tag;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TagMainPage$onShow$observer$1 implements androidx.lifecycle.u<List<? extends m>> {
    final /* synthetic */ TagMainPage a;

    TagMainPage$onShow$observer$1(TagMainPage r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a(TagMainPage r0, TagMainPage$onShow$observer$1 r1) {
        c(r0, r1);
    }

    private static final void c(TagMainPage r1, TagMainPage$onShow$observer$1 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "this$1");
        r r3 = TagMainPage.H(r1);
        if (r3 != null) goto L5;
        Intrinsics.x("presenter");
        r3 = null;
    L5:
        r3.gb().o(r2);
    }

    public void b(@Nullable List<m> r11) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "second_pg_show");
        r r1 = TagMainPage.H(this.a);
        if (r1 != null) goto L5;
        Intrinsics.x("presenter");
        r1 = null;
    L5:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("topentrance_gid", r1.x().a());
        if (r11 != null) goto L8;
        r11 = kotlin.collections.r.m();
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r2.p("label_id", kotlin.collections.r.r0(r11, "#", null, null, 0, null, TagMainPage$onShow$observer$1$onChanged$1.INSTANCE, 30, null)));
        final TagMainPage r12 = this.a;
        r12.post(new f0(r12, this));
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(List<? extends m> r1) {
        b(r1);
    }
}
