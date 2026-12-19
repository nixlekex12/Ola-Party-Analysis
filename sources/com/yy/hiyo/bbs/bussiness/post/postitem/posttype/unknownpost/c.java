package com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.UnknowPostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView;
import com.yy.hiyo.bbs.databinding.m1;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends com.yy.hiyo.bbs.bussiness.post.postitem.a {

    @NotNull
    private final m1 p;

    public c(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        m1 r7 = m1.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…PostTextBinding::inflate)");
        this.p = r7;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        z3();
        setTopView(r7.k);
        setBottomView(r7.c);
        setTagView(r7.i);
        s3();
        ArrayList<BaseView> r0 = getMChildViewList();
        TopView r1 = getTopView();
        Intrinsics.e(r1);
        r0.add(r1);
        ArrayList<BaseView> r3 = getMChildViewList();
        BottomView r4 = getBottomView();
        Intrinsics.e(r4);
        r3.add(r4);
        ArrayList<BaseView> r8 = getMChildViewList();
        TagView r9 = getTagView();
        Intrinsics.e(r9);
        r8.add(r9);
        getMChildViewList().add(r7.j);
        getMChildViewList().add(r7.h);
        getMChildViewList().add(r7.b);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = m1.c(r10, this, true);
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a, com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void f3(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.f3(r2);
        TopView r0 = this.p.k;
        if (r0 == null) goto L5;
        r0.setData(r2);
    L5:
        BottomView r1 = this.p.c;
        if (r1 == null) goto L8;
        r1.setData(r2);
    L8:
        TagView r3 = this.p.i;
        if (r3 == null) goto L11;
        r3.setData(r2);
    L11:
        TagViewNewStyle r4 = this.p.h;
        if (r4 == null) goto L15;
        r4.setData(r2);
    L15:
        if ((r2 instanceof UnknowPostInfo) == false) goto L24;
        TextSectionInfo r5 = ((UnknowPostInfo) r2).getTextSection();
        if (r5 == null) goto L25;
        r5.setMTxt(x0.k(R.string.tips_unknown_post));
        String r6 = r5.getMTxt();
        if (r6 == null) goto L21;
        int r7 = r6.length();
    L22:
        r5.setMLength(Integer.valueOf(r7));
        this.p.j.setData(r5);
        return;
    L21:
        r7 = 0;
        goto L22
    L25:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
