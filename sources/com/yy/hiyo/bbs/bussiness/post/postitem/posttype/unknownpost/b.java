package com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost;

import android.content.Context;
import android.graphics.Typeface;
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
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.NewPostDetailBottomView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle;
import com.yy.hiyo.bbs.databinding.n1;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b extends com.yy.hiyo.bbs.bussiness.post.postitem.a {

    @NotNull
    private final n1 p;

    public b(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        n1 r7 = n1.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…stTextV1Binding::inflate)");
        this.p = r7;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        z3();
        setTagView(r7.i);
        s3();
        ArrayList<BaseView> r0 = getMChildViewList();
        TagView r1 = getTagView();
        Intrinsics.e(r1);
        r0.add(r1);
        getMChildViewList().add(r7.j);
        getMChildViewList().add(r7.h);
        getMChildViewList().add(r7.b);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = n1.c(r8, this, true);
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a, com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void f3(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.f3(r2);
        TagView r0 = getTagView();
        if (r0 == null) goto L5;
        r0.setData(r2);
    L5:
        TagViewNewStyle r1 = this.p.h;
        if (r1 == null) goto L8;
        r1.setData(r2);
    L8:
        NewPostDetailBottomView r3 = this.p.c;
        if (r3 == null) goto L12;
        r3.setData(r2);
    L12:
        if ((r2 instanceof UnknowPostInfo) == false) goto L21;
        TextSectionInfo r4 = ((UnknowPostInfo) r2).getTextSection();
        if (r4 == null) goto L22;
        r4.setMTxt(x0.k(R.string.tips_unknown_post));
        String r5 = r4.getMTxt();
        if (r5 == null) goto L18;
        int r6 = r5.length();
    L19:
        r4.setMLength(Integer.valueOf(r6));
        this.p.j.setData(r4);
        this.p.j.getBinding().b.setTypeface(Typeface.defaultFromStyle(1));
        return;
    L18:
        r6 = 0;
        goto L19
    L22:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
