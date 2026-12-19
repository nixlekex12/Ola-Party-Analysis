package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class KtvSectionView extends BaseSectionView {

    @Nullable
    private KtvSectionInfo b;

    @Nullable
    private String c;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h d;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postitem.view.widget.b f;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.operatordata.a.InterfaceC1089a g;

    @Nullable
    private Integer h;

    @Nullable
    private String i;
    private boolean j;

    @Nullable
    private RecycleImageView k;

    @Nullable
    private RecycleImageView l;

    @Nullable
    private RecycleImageView m;

    @NotNull
    private final String n;

    @NotNull
    private final String o;

    public KtvSectionView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.n = "20036879";
        this.o = "function_id";
    }

    public KtvSectionView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.n = "20036879";
        this.o = "function_id";
    }

    public KtvSectionView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.n = "20036879";
        this.o = "function_id";
    }

    public static /* synthetic */ void A(KtvSectionView r0, View r1) {
        J(r0, r1);
    }

    public static /* synthetic */ void B(KtvSectionView r0, View r1) {
        H(r0, r1);
    }

    public static /* synthetic */ void C(KtvSectionView r0) {
        K(r0);
    }

    private static final void D(KtvSectionView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2 = r0.getMViewEventListener();
        if (r2 == null) goto L6;
        r2.C5(r0.b);
        return;
    }

    private static final void E(KtvSectionView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2 = r0.getMViewEventListener();
        if (r2 == null) goto L6;
        r2.C5(r0.b);
        return;
    }

    private static final void F(KtvSectionView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2 = r0.getMViewEventListener();
        if (r2 == null) goto L6;
        r2.y7(r0.b);
        return;
    }

    private static final void H(KtvSectionView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "single_rank_enter_click").p("token", r2.c));
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r4 = r2.getMViewEventListener();
        if (r4 == null) goto L6;
        r4.T1(r2.b);
        return;
    }

    private static final void J(KtvSectionView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        String r3 = r1.i;
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r1.L("music_more_click", r3);
        com.yy.hiyo.bbs.bussiness.post.postitem.view.widget.b r4 = r1.f;
        if (r4 == null) goto L12;
        KtvSectionInfo r0 = r1.b;
        if (r0 == null) goto L10;
        String r5 = r0.getMSongName();
    L11:
        r4.c(r5);
        goto L12
    L10:
        r5 = null;
    L12:
        com.yy.framework.core.ui.dialog.frame.h r6 = r1.d;
        if (r6 == null) goto L16;
        r6.x(r1.f);
        return;
    }

    private static final void K(KtvSectionView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        String r0 = r4.i;
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        r4.L("music_delete_click", r0);
        com.yy.framework.core.ui.dialog.frame.h r1 = r4.d;
        if (r1 == null) goto L8;
        r1.a();
    L8:
        com.yy.hiyo.bbs.bussiness.operatordata.a r2 = com.yy.hiyo.bbs.bussiness.operatordata.a.a;
        KtvSectionInfo r3 = r4.b;
        if (r3 == null) goto L11;
        String r5 = r3.getMSongId();
    L12:
        r2.a(r5, r4.i, r4.g, r4.h);
        return;
    L11:
        r5 = null;
        goto L12
    }

    private final void L(String r3, String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d(this.n).p(this.o, r3).p("post_id", r4));
    }

    private final void initView() {
        if (this.j == false) goto L5;
        return;
    L5:
        RecycleImageView r2 = null;
        if (getAttachPage() != 14) goto L8;
        View.inflate(getContext(), R.layout.view_post_ktv_new, this);
    L14:
        if ((getLayoutParams() instanceof ConstraintLayout.LayoutParams) == false) goto L16;
    L18:
        this.m = (RecycleImageView) findViewById(R.id.bandBgIv);
        View r0 = findViewById(R.id.coverIv);
        if ((r0 instanceof RecycleImageView) == false) goto L21;
        RecycleImageView r1 = (RecycleImageView) r0;
    L22:
        this.k = r1;
        if (r1 == null) goto L25;
        r1.setOnClickListener(new k(this));
    L25:
        View r3 = findViewById(R.id.playIv);
        if ((r3 instanceof RecycleImageView) == false) goto L28;
        r2 = (RecycleImageView) r3;
    L28:
        this.l = r2;
        if (r2 == null) goto L31;
        r2.setOnClickListener(new l(this));
    L31:
        setOnClickListener(new m(this));
        View r4 = findViewById(R.id.tvMusicBand);
        if (r4 == null) goto L34;
        r4.setOnClickListener(new n(this));
    L34:
        if (r4 == null) goto L37;
        r4.setVisibility(0);
    L37:
        this.f = new com.yy.hiyo.bbs.bussiness.post.postitem.view.widget.b();
        this.d = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        View r5 = findViewById(R.id.moreIv);
        if (r5 == null) goto L40;
        r5.setOnClickListener(new o(this));
    L40:
        com.yy.hiyo.bbs.bussiness.post.postitem.view.widget.b r6 = this.f;
        if (r6 == null) goto L43;
        r6.d(new p(this));
    L43:
        this.j = true;
        return;
    L21:
        r1 = null;
        goto L22
    L16:
        if (getLayoutParams() != null) goto L18;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        goto L18
    L8:
        View.inflate(getContext(), R.layout.view_post_ktv, this);
        DyResLoader r7 = DyResLoader.a;
        View r8 = findViewById(R.id.songBgIv);
        if ((r8 instanceof RecycleImageView) == false) goto L11;
        RecycleImageView r9 = (RecycleImageView) r8;
    L12:
        com.yy.hiyo.dyres.inner.d r10 = e1.m;
        Intrinsics.checkNotNullExpressionValue(r10, "ktv_post_bg");
        r7.f(r9, r10);
        goto L14
    L11:
        r9 = null;
        goto L12
    }

    public static /* synthetic */ void s(KtvSectionView r0, View r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void u(KtvSectionView r0, View r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void z(KtvSectionView r0, View r1) {
        E(r0, r1);
    }

    public final void M() {
        RecycleImageView r0 = this.m;
        if (r0 == null) goto L6;
        r0.setBackgroundResource(R.drawable.ktv_post_band_bg);
        return;
    }

    public final void N() {
        RecycleImageView r0 = this.m;
        if (r0 == null) goto L6;
        r0.setBackgroundResource(R.drawable.bg_ktv_band_no_corner);
        return;
    }

    public final void O(long r5) {
        View r0 = findViewById(R.id.tvMusicBand);
        if ((r0 instanceof YYTextView) == false) goto L5;
        YYTextView r1 = (YYTextView) r0;
    L6:
        if (r1 == null) goto L10;
        r1.setText(x0.l(R.string.short_tips_music_band_rank, new Object[]{Long.valueOf(r5)}));
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final RecycleImageView getBandBgIv() {
        return this.m;
    }

    @Nullable
    public final RecycleImageView getCoverIv() {
        return this.k;
    }

    @Nullable
    public final com.yy.hiyo.bbs.bussiness.operatordata.a.InterfaceC1089a getMDeleteMusicListener() {
        return this.g;
    }

    public final boolean getMHadInitView() {
        return this.j;
    }

    @Nullable
    public final Integer getMPosition() {
        return this.h;
    }

    @Nullable
    public final String getMPostId() {
        return this.i;
    }

    @Nullable
    public final RecycleImageView getPlayIv() {
        return this.l;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setBandBgIv(@Nullable RecycleImageView r1) {
        this.m = r1;
    }

    public final void setCoverIv(@Nullable RecycleImageView r1) {
        this.k = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.b r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        initView();
        if ((r7 instanceof KtvSectionInfo) == false) goto L18;
        KtvSectionInfo r8 = (KtvSectionInfo) r7;
        this.b = r8;
        ((YYTextView) findViewById(R.id.songTv)).setText(r8.getMSongName());
        ((YYTextView) findViewById(R.id.singerTv)).setText(r8.getMOriginSinger());
        View r0 = findViewById(R.id.moreIv);
        Long r1 = r8.getMUid();
        long r2 = com.yy.appbase.account.b.n();
        if (r1 != null) goto L8;
    L12:
        if (r0 == null) goto L16;
        int r3 = 8;
    L15:
        r0.setVisibility(r3);
    L16:
        com.yy.base.imageloader.g.s0(this.k, r8.getMCoverThumbnail()).q(x0.e(R.drawable.icon_song_cover_default)).J(true).m();
        return;
    L8:
        if (r1.longValue() != r2) goto L12;
        if (r0 == null) goto L16;
        r3 = 0;
        goto L15
    }

    public final void setKtvPlayView(boolean r6) {
        String r3 = "";
        if (getAttachPage() != 14) goto L19;
        if (r6 == false) goto L12;
        String r7 = this.i;
        if (r7 == null) goto L9;
        r3 = r7;
    L9:
        L("music_play_click", r3);
        RecycleImageView r8 = this.l;
        if (r8 == null) goto L36;
        int r0 = R.drawable.btn_ktv_record_playing_new;
    L34:
        r8.setImageResource(r0);
        return;
    L36:
        return;
    L12:
        String r9 = this.i;
        if (r9 == null) goto L16;
        r3 = r9;
    L16:
        L("music_pause_click", r3);
        r8 = this.l;
        if (r8 == null) goto L37;
        r0 = R.drawable.btn_ktv_record_pause_new;
        goto L34
    L37:
        return;
    L19:
        if (r6 == false) goto L27;
        String r10 = this.i;
        if (r10 == null) goto L24;
        r3 = r10;
    L24:
        L("music_play_click", r3);
        r8 = this.l;
        if (r8 == null) goto L38;
        r0 = R.drawable.icon_ktv_record_complete_pause;
        goto L34
    L38:
        return;
    L27:
        String r11 = this.i;
        if (r11 == null) goto L31;
        r3 = r11;
    L31:
        L("music_pause_click", r3);
        r8 = this.l;
        if (r8 == null) goto L39;
        r0 = R.drawable.icon_ktv_record_complete_play;
        goto L34
    }

    public final void setMDeleteMusicListener(@Nullable com.yy.hiyo.bbs.bussiness.operatordata.a.InterfaceC1089a r1) {
        this.g = r1;
    }

    public final void setMHadInitView(boolean r1) {
        this.j = r1;
    }

    public final void setMPosition(@Nullable Integer r1) {
        this.h = r1;
    }

    public final void setMPostId(@Nullable String r1) {
        this.i = r1;
    }

    public final void setPlayIv(@Nullable RecycleImageView r1) {
        this.l = r1;
    }

    public final void setToken(@Nullable String r3) {
        this.c = r3;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "single_rank_enter_show").p("token", this.c));
    }
}
