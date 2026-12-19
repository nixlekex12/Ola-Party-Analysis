package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.tag.TagMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class TagViewNewStyle extends BaseBasicView {

    @NotNull
    public static final a j = null;

    @NotNull
    private static final String k = null;

    @NotNull
    private static final String l = null;

    @NotNull
    private static final String m = null;

    @Nullable
    private BasePostInfo b;
    private YYTextView c;
    private RoundImageView d;
    private YYLinearLayout f;
    private YYTextView g;
    private YYTextView h;
    private YYConstraintLayout i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
        String r0 = x0.k(R.string.btn_tag_activity_join);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_tag_activity_join)");
        k = r0;
        String r1 = x0.k(R.string.btn_push_go);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.btn_push_go)");
        l = r1;
        String r2 = x0.k(R.string.bbs_tag_new_style_play);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.bbs_tag_new_style_play)");
        m = r2;
    }

    public TagViewNewStyle(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        initView();
    }

    public TagViewNewStyle(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        initView();
    }

    public static /* synthetic */ void A(TagViewNewStyle r0, TagBean r1, View r2) {
        D(r0, r1, r2);
    }

    private static final void B(TagBean r1, TagViewNewStyle r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$tagInfo");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((i0) ServiceManagerProxy.c().U(i0.class)).FI(Uri.parse(r1.getMActivityJumpUrl()));
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r4 = r2.getMViewEventListener();
        if (r4 == null) goto L6;
        r4.m6(r1.getMActivityId());
        return;
    }

    private static final void C(TagViewNewStyle r3, View r4) {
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

    private static final void D(TagViewNewStyle r1, TagBean r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$tagInfo");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r4 = r1.getMViewEventListener();
        if (r4 == null) goto L9;
        BasePostInfo r0 = r1.b;
        if (r0 == null) goto L7;
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r5 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.a(r0);
    L8:
        Intrinsics.e(r5);
        r4.Yc(r5);
        goto L9
    L7:
        r5 = null;
    L9:
        b1 r6 = b1.a;
        String r7 = r2.getMId();
        BasePostInfo r8 = r1.b;
        if (r8 == null) goto L13;
        String r9 = r8.getPostId();
        if (r9 == null) goto L13;
    L14:
        r6.S1(r7, r9);
        return;
    L13:
        r9 = "";
        goto L14
    }

    private static final void E(TagBean r1, TagViewNewStyle r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$tagInfo");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L7;
        i0 r5 = (i0) r4.U(i0.class);
        if (r5 == null) goto L7;
        r5.nO(r1.getMJumpUrl());
    L7:
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r6 = r2.getMViewEventListener();
        if (r6 == null) goto L11;
        r6.m6(r1.getMAid());
        return;
    }

    public static /* synthetic */ void s(TagViewNewStyle r0, View r1) {
        C(r0, r1);
    }

    @SuppressLint({"ResourceAsColor"})
    private final void setTagNewStyleData(final TagBean r15) {
        if (CommonExtensionsKt.k(r15.getMAid()) == false) goto L5;
    L8:
        RoundImageView r0 = this.d;
        YYLinearLayout r3 = null;
        if (r0 != null) goto L11;
        Intrinsics.x("newTagActionIcon");
        r0 = null;
    L11:
        com.yy.weight.extensions.k.E(r0);
        YYLinearLayout r1 = this.f;
        if (r1 != null) goto L14;
        Intrinsics.x("newTagActionView");
        r1 = null;
    L14:
        r1.setOnClickListener(null);
        if (com.yy.base.utils.r.e(r15.getMText()) == false) goto L17;
        setVisibility(8);
        return;
    L17:
        boolean r2 = false;
        setVisibility(0);
        if (TextUtils.isEmpty(r15.getMActivityId()) == true) goto L38;
        YYTextView r4 = this.g;
        if (r4 != null) goto L22;
        Intrinsics.x("newTagNameTv");
        r4 = null;
    L22:
        r4.setText(r15.getMActivityTemplateName());
        YYTextView r5 = this.g;
        if (r5 != null) goto L25;
        Intrinsics.x("newTagNameTv");
        r5 = null;
    L25:
        com.yy.weight.e.a(r5, R.drawable.icon_tag_new_activity, 0, 0, 0);
        YYTextView r6 = this.c;
        if (r6 != null) goto L28;
        Intrinsics.x("newTagDescTv");
        r6 = null;
    L28:
        r6.setText(x0.l(R.string.bbs_new_tag_from, new Object[]{r15.getMText()}));
        YYTextView r7 = this.h;
        if (r7 != null) goto L31;
        Intrinsics.x("newTagActionTv");
        r7 = null;
    L31:
        r7.setText(k);
        View.OnClickListener r8 = new p(r15, this);
        YYConstraintLayout r9 = this.i;
        if (r9 != null) goto L34;
        Intrinsics.x("newTagContainer");
        r9 = null;
    L34:
        r9.setOnClickListener(r8);
        YYLinearLayout r10 = this.f;
        if (r10 != null) goto L37;
    L36:
        Intrinsics.x("newTagActionView");
        r10 = null;
    L37:
        r10.setOnClickListener(r8);
        if (TextUtils.isEmpty(r15.getMGid()) == true) goto L102;
        BasePostInfo r11 = this.b;
        if (r11 == null) goto L80;
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r12 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.a(r11);
    L81:
        if (r12 == null) goto L102;
        GameInfo r13 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r15.getMGid());
        if (r13 == null) goto L85;
        String r14 = r13.getIconUrl();
    L86:
        if (r14 != null) goto L88;
        r14 = "";
    L88:
        String r16 = r14;
        RoundImageView r17 = this.d;
        if (r17 != null) goto L91;
        Intrinsics.x("newTagActionIcon");
        r17 = null;
    L91:
        com.yy.base.imageloader.g.R(r17, CommonExtensionsKt.C(r16, 16, 0, false, 6, null), R.drawable.icon_default_photo);
        RoundImageView r18 = this.d;
        if (r18 != null) goto L94;
        Intrinsics.x("newTagActionIcon");
        r18 = null;
    L94:
        com.yy.weight.extensions.k.Y(r18);
        YYTextView r19 = this.h;
        if (r19 != null) goto L97;
        Intrinsics.x("newTagActionTv");
        r19 = null;
    L97:
        r19.setText(m);
        YYLinearLayout r20 = this.f;
        if (r20 != null) goto L100;
        Intrinsics.x("newTagActionView");
        r20 = null;
    L100:
        r20.setOnClickListener(new r(this, r15));
    L111:
        if (TextUtils.isEmpty(r15.getMAid()) == false) goto L113;
        return;
    L113:
        if (TextUtils.isEmpty(r15.getMJumpUrl()) == false) goto L115;
        return;
    L115:
        if (r15.isTagMode(TagMode.TAG_MODE_GAME_BANNER) == false) goto L126;
        RoundImageView r21 = this.d;
        if (r21 != null) goto L119;
        Intrinsics.x("newTagActionIcon");
        r21 = null;
    L119:
        com.yy.base.imageloader.g.R(r21, CommonExtensionsKt.C(r15.getMIcon(), 16, 0, false, 6, null), R.drawable.icon_default_photo);
        RoundImageView r22 = this.d;
        if (r22 != null) goto L122;
        Intrinsics.x("newTagActionIcon");
        r22 = null;
    L122:
        com.yy.weight.extensions.k.Y(r22);
        YYTextView r23 = this.h;
        if (r23 != null) goto L125;
        Intrinsics.x("newTagActionTv");
        r23 = null;
    L125:
        r23.setText(m);
    L126:
        YYLinearLayout r24 = this.f;
        if (r24 != null) goto L129;
        Intrinsics.x("newTagActionView");
    L130:
        r3.setOnClickListener(new s(r15, this));
        return;
    L129:
        r3 = r24;
        goto L130
    L85:
        r14 = null;
        goto L86
    L80:
        r12 = null;
    L102:
        if (TextUtils.isEmpty(r15.getMActivityId()) == false) goto L111;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r25 = getMViewEventListener();
        if (r25 != null) goto L106;
    L108:
        if (r2 == false) goto L111;
        com.yy.weight.extensions.k.E(this);
        goto L111
    L106:
        if (r25.Md() != 3) goto L108;
        r2 = true;
        goto L108
    L38:
        YYTextView r26 = this.g;
        if (r26 != null) goto L41;
        Intrinsics.x("newTagNameTv");
        r26 = null;
    L41:
        r26.setText(r15.getMText());
        YYTextView r27 = this.g;
        if (r27 != null) goto L44;
        Intrinsics.x("newTagNameTv");
        r27 = null;
    L44:
        com.yy.weight.e.a(r27, R.drawable.icon_bbs_tag, 0, 0, 0);
        if (r15.isTagMode(TagMode.TAG_MODE_SELFIE) == false) goto L62;
        int r28 = com.yy.hiyo.bbs.util.a.a.d();
        com.yy.appbase.service.g0 r29 = (com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class);
        if (r29 == null) goto L49;
        UserInfoKS r30 = r29.u3(com.yy.appbase.account.b.n());
    L50:
        if (r30 != null) goto L52;
    L54:
        boolean r31 = false;
    L55:
        if (r31 == false) goto L57;
        int r32 = R.string.bbs_tag_selfie_tag_desc_male;
    L58:
        YYTextView r110 = this.c;
        if (r110 != null) goto L61;
        Intrinsics.x("newTagDescTv");
        r110 = null;
    L61:
        r110.setText(getResources().getString(r32, new Object[]{Integer.valueOf(r28)}));
    L66:
        YYTextView r33 = this.h;
        if (r33 != null) goto L69;
        Intrinsics.x("newTagActionTv");
        r33 = null;
    L69:
        r33.setText(l);
        r8 = new q(this);
        YYConstraintLayout r34 = this.i;
        if (r34 != null) goto L72;
        Intrinsics.x("newTagContainer");
        r34 = null;
    L72:
        r34.setOnClickListener(r8);
        r10 = this.f;
        if (r10 != null) goto L37;
    L57:
        r32 = R.string.bbs_tag_selfie_tag_desc_female;
        goto L58
    L52:
        if (r30.sex != 0) goto L54;
        r31 = true;
        goto L55
    L49:
        r30 = null;
        goto L50
    L62:
        YYTextView r35 = this.c;
        if (r35 != null) goto L65;
        Intrinsics.x("newTagDescTv");
        r35 = null;
    L65:
        r35.setText(r15.getMDesc());
        goto L66
    L5:
        if (com.yy.hiyo.bbs.base.f.a.g(r15.getMId()) == false) goto L8;
        setVisibility(8);
    }

    public static /* synthetic */ void u(TagBean r0, TagViewNewStyle r1, View r2) {
        B(r0, r1, r2);
    }

    public static /* synthetic */ void z(TagBean r0, TagViewNewStyle r1, View r2) {
        E(r0, r1, r2);
    }

    public int getLayoutId() {
        return R.layout.view_post_tag_new_style;
    }

    @Nullable
    protected final BasePostInfo getMPostInfo() {
        return this.b;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void initView() {
        View.inflate(getContext(), getLayoutId(), this);
        View r0 = findViewById(R.id.newTagDescTv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.newTagDescTv)");
        this.c = (YYTextView) r0;
        View r1 = findViewById(R.id.newTagActionIcon);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.newTagActionIcon)");
        this.d = (RoundImageView) r1;
        View r2 = findViewById(R.id.newTagActionView);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.newTagActionView)");
        this.f = (YYLinearLayout) r2;
        View r3 = findViewById(R.id.newTagNameTv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.newTagNameTv)");
        this.g = (YYTextView) r3;
        View r4 = findViewById(R.id.newTagActionTv);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.newTagActionTv)");
        this.h = (YYTextView) r4;
        View r5 = findViewById(R.id.newTagContainer);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.newTagContainer)");
        this.i = (YYConstraintLayout) r5;
        setLayoutParams(new LinearLayout.LayoutParams(-1, a1.f().a(48.0f)));
        YYTextView r6 = this.c;
        if (r6 != null) goto L5;
        Intrinsics.x("newTagDescTv");
        r6 = null;
    L5:
        com.yy.weight.extensions.k.R(r6);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull BasePostInfo r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        ArrayList<TagBean> r0 = r3.getMTags();
        if (r0 == null) goto L5;
        TagBean r1 = (TagBean) kotlin.collections.r.k0(r0, 0);
    L6:
        if (r1 != null) goto L8;
    L12:
        com.yy.weight.extensions.k.E(this);
        return;
    L8:
        if (TextUtils.isEmpty(r1.getMActivityId()) == true) goto L10;
    L11:
        r3.getFamilyGroupData();
        goto L12
    L10:
        if (r1.getMIsFeedShow() == false) goto L12;
    L5:
        r1 = null;
        goto L6
    }

    protected final void setMPostInfo(@Nullable BasePostInfo r1) {
        this.b = r1;
    }

    public final void setTagBackground(@DrawableRes int r2) {
        if (getVisibility() != 0) goto L9;
        YYConstraintLayout r0 = this.i;
        if (r0 != null) goto L7;
        Intrinsics.x("newTagContainer");
        r0 = null;
    L7:
        r0.setBackground(x0.e(r2));
        return;
    }
}
