package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.databinding.l0;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BannerSectionView extends BaseSectionView {

    @Nullable
    private com.yy.hiyo.bbs.base.bean.sectioninfo.a b;

    @Nullable
    private TagBean c;

    @NotNull
    private final l0 d;

    public BannerSectionView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        l0 r6 = l0.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…stBannerBinding::inflate)");
        this.d = r6;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = l0.b(r7, this);
        goto L7
    }

    public BannerSectionView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        l0 r8 = l0.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…stBannerBinding::inflate)");
        this.d = r8;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = l0.b(r9, this);
        goto L7
    }

    public BannerSectionView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        l0 r9 = l0.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…stBannerBinding::inflate)");
        this.d = r9;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = l0.b(r10, this);
        goto L7
    }

    public static /* synthetic */ void A(BannerSectionView r0, com.yy.hiyo.bbs.base.bean.sectioninfo.a r1, com.yy.hiyo.bbs.base.bean.b r2) {
        E(r0, r1, r2);
    }

    public static /* synthetic */ void B(BannerSectionView r0, View r1) {
        C(r0, r1);
    }

    private static final void C(BannerSectionView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2 = r0.getMViewEventListener();
        if (r2 == null) goto L9;
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r3 = r0.b;
        if (r3 != null) goto L7;
        r3 = new com.yy.hiyo.bbs.base.bean.sectioninfo.a();
    L7:
        r2.Yc(r3);
        return;
    }

    private static final void D(BannerSectionView r1, GameDownloadInfo.DownloadState r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYTextView r3 = r1.d.l;
        if (r2 != GameDownloadInfo.DownloadState.downloading) goto L5;
    L8:
        int r4 = 4;
    L9:
        r3.setVisibility(r4);
        return;
    L5:
        if (r2 == GameDownloadInfo.DownloadState.download_start) goto L8;
        r4 = 0;
        goto L9
    }

    private static final void E(BannerSectionView r1, com.yy.hiyo.bbs.base.bean.sectioninfo.a r2, com.yy.hiyo.bbs.base.bean.b r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$sectionInfo");
        RecycleImageView r4 = r1.d.k;
        if (r3 == null) goto L9;
        Map<String, com.yy.hiyo.bbs.base.bean.w> r5 = r3.f();
        if (r5 == null) goto L9;
        com.yy.hiyo.bbs.base.bean.w r6 = r5.get(r2.a());
        if (r6 == null) goto L9;
        String r7 = r6.e();
    L10:
        com.yy.base.imageloader.g.Q(r4, r7);
        return;
    L9:
        r7 = null;
        goto L10
    }

    private static final void F(BannerSectionView r0, com.yy.hiyo.bbs.base.bean.sectioninfo.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r3 = r0.getMViewEventListener();
        if (r3 == null) goto L6;
        r3.O7(r1);
        return;
    }

    private static final void H(BannerSectionView r0, com.yy.hiyo.bbs.base.bean.sectioninfo.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r3 = r0.getMViewEventListener();
        if (r3 == null) goto L6;
        r3.u4(r1);
        return;
    }

    private final void J(com.yy.hiyo.bbs.base.bean.sectioninfo.a r1) {
        setAvatar(r1);
        setTextContent(r1);
        setButton(r1);
        setGameDownload(r1);
    }

    private final void initView() {
        this.d.l.setOnClickListener(new c(this));
        this.d.f.setBorderRadius(3);
        this.d.f.setProgressShow(false);
        this.d.f.setMarkBackground(com.yy.base.utils.i.e("#330091ff"));
        this.d.f.setType(1);
        this.d.f.setProgressBarDrawable(R.drawable.progress_drawable_0091ff_330091ff);
        this.d.f.setSimpleProgressSize(true);
        this.d.f.setDownloadStateListener(new d(this));
    }

    public static /* synthetic */ void s(BannerSectionView r0, com.yy.hiyo.bbs.base.bean.sectioninfo.a r1, View r2) {
        H(r0, r1, r2);
    }

    private final void setAvatar(final com.yy.hiyo.bbs.base.bean.sectioninfo.a r10) {
        int r1 = r10.g();
        String r2 = null;
        if (r1 != 1) goto L5;
        this.d.h.setVisibility(8);
        this.d.g.setVisibility(0);
        this.d.i.setVisibility(8);
        com.yy.base.imageloader.g.R(this.d.c, r10.d() + x1.s(75), R.drawable.icon_default_photo);
        GameInfo r11 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r10.a());
        CircleImageView r0 = this.d.b;
        if (r11 == null) goto L32;
        r2 = r11.getIconUrl();
    L32:
        com.yy.base.imageloader.g.Q(r0, r2);
        return;
    L5:
        if (r1 == 2) goto L28;
        String r8 = "";
        if (r1 != 3) goto L9;
        this.d.h.setVisibility(8);
        this.d.g.setVisibility(8);
        this.d.i.setVisibility(0);
        GameInfo r12 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r10.a());
        if (r12 == null) goto L24;
        r2 = r12.getIconUrl();
    L24:
        if (r2 == null) goto L27;
        r8 = r2;
    L27:
        com.yy.base.imageloader.g.R(this.d.i, r8, R.drawable.icon_default_photo);
        return;
    L9:
        if (r1 != 4) goto L37;
        this.d.h.setVisibility(8);
        this.d.g.setVisibility(8);
        this.d.i.setVisibility(0);
        TagBean r13 = this.c;
        if (r13 == null) goto L18;
        String r14 = r13.getMIcon();
        if (r14 == null) goto L18;
        r8 = r14;
    L18:
        if (com.yy.base.utils.r.e(r8) == true) goto L20;
        r8 = r8 + x1.s(75);
    L20:
        com.yy.base.imageloader.g.S(this.d.i, r8, R.drawable.icon_default_photo, R.drawable.icon_default_photo);
        return;
    L37:
        return;
    L28:
        this.d.h.setVisibility(0);
        this.d.g.setVisibility(8);
        this.d.i.setVisibility(8);
        com.yy.base.imageloader.g.R(this.d.j, r10.d() + x1.s(75), R.drawable.icon_default_photo);
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).mc(new e(this, r10), true);
    }

    private final void setButton(final com.yy.hiyo.bbs.base.bean.sectioninfo.a r3) {
        int r0 = r3.g();
        if (r0 != 1) goto L5;
    L12:
        this.d.l.setText(x0.k(R.string.btn_bbs_banner_challenge));
        this.d.l.setBackgroundResource(R.drawable.shape_bbs_post_banner_challenge_btn);
        YYConstraintLayout r1 = this.d.d;
        View.OnClickListener r2 = new a(this, r3);
    L13:
        r1.setOnClickListener(r2);
        return;
    L5:
        if (r0 == 2) goto L12;
        if (r0 != 3) goto L9;
        this.d.l.setText(x0.k(R.string.btn_bbs_banner_play));
        this.d.l.setBackgroundResource(R.drawable.shape_bbs_post_banner_play_btn);
        r1 = this.d.d;
        r2 = new b(this, r3);
        goto L13
    L9:
        if (r0 == 4) goto L12;
    }

    private final void setGameDownload(com.yy.hiyo.bbs.base.bean.sectioninfo.a r3) {
        if (r3.g() == 4) goto L8;
        GameInfo r4 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r3.a());
        if (r4 == null) goto L9;
        this.d.f.setGameInfo(r4);
        return;
    L9:
        return;
    }

    private final void setTextContent(com.yy.hiyo.bbs.base.bean.sectioninfo.a r8) {
        int r0 = r8.g();
        if (r0 != 1) goto L5;
    L23:
        d0 r1 = d0.a;
        String r2 = x0.k(R.string.title_challenge_someone);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title_challenge_someone)");
        String r3 = String.format(r2, Arrays.copyOf(new Object[]{r8.c()}, 1));
        Intrinsics.checkNotNullExpressionValue(r3, "format(format, *args)");
        String r4 = x0.k(R.string.desc_challenge_number);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.desc_challenge_number)");
        String r9 = String.format(r4, Arrays.copyOf(new Object[]{Integer.valueOf(r8.f())}, 1));
        Intrinsics.checkNotNullExpressionValue(r9, "format(format, *args)");
        this.d.n.setText(r3);
        this.d.m.setText(r9);
        return;
    L5:
        if (r0 == 2) goto L23;
        String r5 = null;
        if (r0 != 3) goto L9;
        GameInfo r10 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r8.a());
        d0 r6 = d0.a;
        String r7 = x0.k(R.string.desc_bbs_banner_online_number);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.desc_bbs_banner_online_number)");
        String r11 = String.format(r7, Arrays.copyOf(new Object[]{Integer.valueOf(com.yy.hiyo.game.utils.a.a.a())}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        YYTextView r12 = this.d.n;
        if (r10 == null) goto L22;
        r5 = r10.getGname();
    L22:
        r12.setText(r5);
        this.d.m.setText(r11);
        return;
    L9:
        if (r0 != 4) goto L27;
        YYTextView r13 = this.d.n;
        TagBean r14 = this.c;
        if (r14 == null) goto L14;
        String r15 = r14.getMText();
    L15:
        r13.setText(r15);
        YYTextView r16 = this.d.m;
        TagBean r17 = this.c;
        if (r17 == null) goto L18;
        r5 = r17.getMDesc();
    L18:
        r16.setText(r5);
        return;
    L14:
        r15 = null;
        goto L15
    }

    public static /* synthetic */ void u(BannerSectionView r0, GameDownloadInfo.DownloadState r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void z(BannerSectionView r0, com.yy.hiyo.bbs.base.bean.sectioninfo.a r1, View r2) {
        F(r0, r1, r2);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if ((r3 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.a) == false) goto L16;
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r4 = (com.yy.hiyo.bbs.base.bean.sectioninfo.a) r3;
        this.b = r4;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = getMViewEventListener();
        if (r0 == null) goto L7;
        BasePostInfo r1 = r0.g4();
    L8:
        if (r1 == null) goto L14;
        ArrayList<TagBean> r2 = r1.getMTags();
        if (r2 == null) goto L14;
        if (r2.size() <= 0) goto L14;
        this.c = (TagBean) kotlin.collections.r.j0(r2);
    L14:
        J(r4);
        return;
    L7:
        r1 = null;
        goto L8
    }
}
