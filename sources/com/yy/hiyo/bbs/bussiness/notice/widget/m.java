package com.yy.hiyo.bbs.bussiness.notice.widget;

import android.view.View;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends BaseItemBinder.ViewHolder<k> {
    public m(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        r2.setOnClickListener(new l());
    }

    private static final void _init_$lambda$0(View r2) {
        com.yy.framework.core.v.r().a(com.yy.appbase.a.C0726a.e);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "notice_liked_post_enter_click"));
    }

    public static /* synthetic */ void s(View r0) {
        _init_$lambda$0(r0);
    }
}
