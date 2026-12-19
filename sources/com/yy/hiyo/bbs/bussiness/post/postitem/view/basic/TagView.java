package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.databinding.g3;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagView extends BaseBasicView {

    @NotNull
    private final g3 b;

    public TagView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        g3 r8 = g3.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, ViewPostTagBinding::inflate)");
        this.b = r8;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = g3.b(r9, this);
        goto L7
    }

    public TagView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        g3 r9 = g3.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, ViewPostTagBinding::inflate)");
        this.b = r9;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = g3.b(r10, this);
        goto L7
    }

    private final void initView() {
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
    }

    public static /* synthetic */ void s(TagView r0, View r1) {
        u(r0, r1);
    }

    private static final void u(TagView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r5 = r3.getMViewEventListener();
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r6 == false) goto L11;
        return;
    L11:
        if (r3.r() == false) goto L20;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r7 = r3.getMViewEventListener();
        if (r7 != null) goto L15;
    L17:
        r0 = false;
    L18:
        if (r0 == false) goto L20;
        return;
    L15:
        if (r7.getPostDetailFrom() != 3) goto L17;
    L20:
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r8 = r3.getMViewEventListener();
        if (r8 == null) goto L24;
        r8.I5();
        return;
    L24:
        return;
    L5:
        if (r5.Md() != 3) goto L7;
        r6 = true;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull BasePostInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        ArrayList<TagBean> r5 = r4.getMTags();
        if (r5 == null) goto L5;
        TagBean r6 = (TagBean) kotlin.collections.r.k0(r5, 0);
    L6:
        if (r6 != null) goto L8;
    L18:
        setTagView(r6);
        return;
    L8:
        if (TextUtils.isEmpty(r6.getMActivityId()) == false) goto L12;
        if (r6.getMIsFeedShow() == true) goto L18;
    L12:
        if (TextUtils.isEmpty(r6.getMActivityId()) == false) goto L18;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r1 = getMViewEventListener();
        if (r1 == null) goto L18;
        if (r1.Md() != 3) goto L18;
        goto L18
    L5:
        r6 = null;
        goto L6
    }

    public final void setTagLayoutBackground(@DrawableRes int r2) {
        if (getVisibility() != 0) goto L6;
        setBackground(x0.e(r2));
        return;
    }

    public final void setTagView(@Nullable TagBean r4) {
        if (com.yy.appbase.util.u.j(this) == false) goto L6;
        return;
    L6:
        if (r4 != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        if (r4 == null) goto L13;
        String r5 = r4.getMText();
    L15:
        if (com.yy.base.utils.r.e(r5) == false) goto L17;
        setVisibility(8);
        return;
    L17:
        setVisibility(0);
        this.b.b.setText(r5);
        YYTextView r6 = this.b.b;
        if (r1 == false) goto L20;
        r6.setTextColor(x0.b(R.color.tag_activity_text));
        setBackground(x0.e(R.drawable.bg_tag_activity));
        YYTextView r7 = this.b.b;
        int r2 = R.drawable.icon_bbs_tag_activity;
        int r3 = R.drawable.icon_actag_right_arrow;
    L21:
        com.yy.weight.e.a(r7, r2, 0, r3, 0);
        this.b.b.setOnClickListener(new o(this));
        com.yy.hiyo.bbs.base.z.b(this.b.b, w0.d(20.0f));
        return;
    L20:
        r6.setTextColor(x0.b(R.color.tag_text));
        setBackground(x0.e(R.drawable.bg_tag_normal));
        r7 = this.b.b;
        r2 = R.drawable.icon_bbs_tag;
        r3 = R.drawable.icon_tag_right_arrow;
        goto L21
    L13:
        r5 = null;
        goto L15
    L8:
        if (CommonExtensionsKt.k(r4.getMAid()) == false) goto L10;
        r1 = true;
        goto L11
    }
}
