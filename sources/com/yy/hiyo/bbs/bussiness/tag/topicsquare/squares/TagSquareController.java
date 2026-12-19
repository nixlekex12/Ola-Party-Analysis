package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.b1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TagSquareController extends com.yy.framework.core.l {
    public TagSquareController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void tO(b1 r6) {
        int r0 = r6.c().ordinal() + 1;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_squre_show").p("tag_squre_pg_source", String.valueOf(r0)));
        FragmentActivity r2 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r2, "activity");
        TagSquareController$showWindow$window$1 r3 = new TagSquareController$showWindow$window$1(new TagSquareModule(r2, r6), this, r6, this.mContext);
        this.mWindowMgr.r(r3, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        if (r3.what != com.yy.appbase.a.s.l) goto L6;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.TopicSquareParam");
        tO((b1) r4);
        return;
    }
}
