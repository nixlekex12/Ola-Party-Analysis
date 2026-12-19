package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.databinding.c3;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.TagMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagViewNewVideoPostDetail extends BaseBasicView {

    @NotNull
    private final c3 b;

    @Nullable
    private BasePostInfo c;

    public TagViewNewVideoPostDetail(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        c3 r8 = c3.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…NewStyleBinding::inflate)");
        this.b = r8;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = c3.b(r9, this);
        goto L7
    }

    public TagViewNewVideoPostDetail(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        c3 r9 = c3.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Vie…NewStyleBinding::inflate)");
        this.b = r9;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = c3.b(r10, this);
        goto L7
    }

    private static final void A(TagViewNewVideoPostDetail r3, View r4) {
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

    private final void initView() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, a1.f().a(48.0f)));
    }

    public static /* synthetic */ void s(TagBean r0, View r1) {
        z(r0, r1);
    }

    @SuppressLint({"ResourceAsColor"})
    private final void setTagNewStyleData(final TagBean r6) {
        if (CommonExtensionsKt.k(r6.getMAid()) == true) goto L9;
        if (com.yy.hiyo.bbs.base.f.a.g(r6.getMId()) == false) goto L9;
        setVisibility(8);
        return;
    L9:
        if (com.yy.base.utils.r.e(r6.getMText()) == false) goto L11;
        setVisibility(8);
        return;
    L11:
        setVisibility(0);
        if (TextUtils.isEmpty(r6.getMActivityId()) == true) goto L14;
        this.b.d.setText(r6.getMActivityTemplateName());
        com.yy.weight.e.a(this.b.d, R.drawable.icon_tag_new_activity, 0, 0, 0);
        this.b.c.setText(x0.l(R.string.bbs_new_tag_from, new Object[]{r6.getMText()}));
        this.b.b.setOnClickListener(new t(r6));
        return;
    L14:
        this.b.d.setText(r6.getMText());
        com.yy.weight.e.a(this.b.d, R.drawable.icon_bbs_tag, 0, 0, 0);
        if (r6.isTagMode(TagMode.TAG_MODE_SELFIE) == false) goto L29;
        int r7 = com.yy.hiyo.bbs.util.a.a.d();
        com.yy.appbase.service.g0 r1 = (com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class);
        if (r1 == null) goto L19;
        UserInfoKS r2 = r1.u3(com.yy.appbase.account.b.n());
    L20:
        if (r2 != null) goto L22;
    L24:
        boolean r3 = false;
    L25:
        if (r3 == false) goto L27;
        int r4 = R.string.bbs_tag_selfie_tag_desc_male;
    L28:
        this.b.c.setText(getResources().getString(r4, new Object[]{Integer.valueOf(r7)}));
    L30:
        this.b.b.setOnClickListener(new u(this));
        return;
    L27:
        r4 = R.string.bbs_tag_selfie_tag_desc_female;
        goto L28
    L22:
        if (r2.sex != 0) goto L24;
        r3 = true;
        goto L25
    L19:
        r2 = null;
        goto L20
    L29:
        this.b.c.setText(r6.getMDesc());
        goto L30
    }

    public static /* synthetic */ void u(TagViewNewVideoPostDetail r0, View r1) {
        A(r0, r1);
    }

    private static final void z(TagBean r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$tagInfo");
        ((i0) ServiceManagerProxy.c().U(i0.class)).FI(Uri.parse(r1.getMActivityJumpUrl()));
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.c = r2;
        ArrayList<TagBean> r3 = r2.getMTags();
        if (r3 == null) goto L5;
        TagBean r4 = (TagBean) kotlin.collections.r.k0(r3, 0);
    L6:
        if (r4 != null) goto L8;
    L10:
        com.yy.weight.extensions.k.E(this);
        return;
    L8:
        if (TextUtils.isEmpty(r4.getMActivityId()) == false) goto L10;
        r4.getMIsFeedShow();
        goto L10
    L5:
        r4 = null;
        goto L6
    }

    public final void setTagLayoutBackground(@DrawableRes int r2) {
        this.b.b.setBackground(x0.e(r2));
    }
}
