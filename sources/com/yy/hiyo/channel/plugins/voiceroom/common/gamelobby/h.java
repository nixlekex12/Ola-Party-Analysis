package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.x1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class h implements IGameChannelFollowView {

    @NotNull
    private final IGameChannelFollowView.ViewType a;

    @Nullable
    private String b;

    @Nullable
    private x1 c;

    @Nullable
    private b0 d;

    @Nullable
    private GameDownloadingView e;

    @Nullable
    private YYTextView f;

    @Nullable
    private RoundImageView g;
    private View h;

    public h(@NotNull IGameChannelFollowView.ViewType r5) {
        Intrinsics.checkNotNullParameter(r5, "viewType");
        this.a = r5;
        RoundImageView r1 = null;
        View r6 = LayoutInflater.from(com.yy.base.g.b).inflate(R.layout.profile_card_channel_game_follow_view, null);
        this.h = r6;
        if (r6 == null) goto L5;
        r6.setOnClickListener(new g(this));
    L5:
        View r7 = this.h;
        if (r7 == null) goto L8;
        GameDownloadingView r8 = (GameDownloadingView) r7.findViewById(R.id.downloadingView);
    L9:
        this.e = r8;
        if (r8 == null) goto L12;
        r8.setMarkBackground(-2631721);
    L12:
        GameDownloadingView r9 = this.e;
        if (r9 == null) goto L15;
        r9.setBgSrc(null);
    L15:
        GameDownloadingView r10 = this.e;
        if (r10 == null) goto L18;
        r10.setType(2);
    L18:
        GameDownloadingView r11 = this.e;
        if (r11 == null) goto L21;
        r11.setBorderRadius(2);
    L21:
        GameDownloadingView r12 = this.e;
        if (r12 == null) goto L24;
        r12.setDefaultProgressBarWidth(w0.d(80.0f));
    L24:
        GameDownloadingView r13 = this.e;
        if (r13 == null) goto L27;
        r13.setPauseImgSize(w0.d(18.0f));
    L27:
        GameDownloadingView r14 = this.e;
        if (r14 == null) goto L30;
        r14.setProgressBarDrawable(R.drawable.download_progress_drawable_ffc102_4bffc102);
    L30:
        GameDownloadingView r15 = this.e;
        if (r15 == null) goto L33;
        r15.setPauseTextVisibility(8);
    L33:
        GameDownloadingView r16 = this.e;
        if (r16 == null) goto L36;
        r16.setProgressShow(false);
    L36:
        GameDownloadingView r17 = this.e;
        if (r17 == null) goto L39;
        r17.setDownloadViewType(2);
    L39:
        GameDownloadingView r18 = this.e;
        if (r18 == null) goto L43;
        r18.setVisibility(8);
    L43:
        View r19 = this.h;
        if (r19 == null) goto L46;
        YYTextView r20 = (YYTextView) r19.findViewById(R.id.tv_title);
    L47:
        this.f = r20;
        View r21 = this.h;
        if (r21 == null) goto L50;
        r1 = (RoundImageView) r21.findViewById(R.id.iv_icon);
    L50:
        this.g = r1;
        com.yy.weight.press.a.a(this.h);
        n();
        return;
    L46:
        r20 = null;
        goto L47
    L8:
        r8 = null;
        goto L9
    }

    public static /* synthetic */ void i(h r0, View r1) {
        j(r0, r1);
    }

    private static final void j(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (p1.G(r0.b) == false) goto L8;
        b0 r2 = r0.d;
        if (r2 == null) goto L13;
        r2.a();
        return;
    L13:
        return;
    L8:
        if (r0.c == null) goto L15;
        b0 r3 = r0.d;
        if (r3 == null) goto L16;
        r3.b();
        return;
    L16:
        return;
    }

    private final void o() {
        GameDownloadingView r0 = this.e;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
    L7:
        if (p1.G(this.b) == false) goto L24;
        View r1 = this.h;
        if (r1 == null) goto L12;
        r1.setBackground(x0.e(R.drawable.bg_follow_channel_user));
    L12:
        com.yy.base.imageloader.g.K(this.g, "", R.drawable.icon_channel_follow);
        if (this.a != IGameChannelFollowView.ViewType.ONLINE_LIST) goto L18;
        YYTextView r2 = this.f;
        if (r2 == null) goto L52;
        int r3 = R.string.btn_room;
    L22:
        r2.setText(x0.k(r3));
        return;
    L52:
        return;
    L18:
        r2 = this.f;
        if (r2 == null) goto L53;
        r3 = R.string.btn_track_to_room;
        goto L22
    L53:
        return;
    L24:
        if (this.c == null) goto L51;
        View r4 = this.h;
        if (r4 == null) goto L29;
        r4.setBackground(x0.e(R.drawable.shape_profile_card_gift_bg));
    L29:
        com.yy.hiyo.game.service.i r5 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        String r6 = null;
        if (r5 == null) goto L36;
        x1 r7 = this.c;
        if (r7 == null) goto L34;
        String r8 = r7.z();
    L35:
        GameInfo r9 = r5.getGameInfoByGid(r8);
    L37:
        RoundImageView r10 = this.g;
        if (r9 == null) goto L40;
        r6 = r9.getIconUrl();
    L40:
        com.yy.base.imageloader.g.K(r10, r6, R.drawable.icon_game_default);
        if ((this.c instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) == false) goto L46;
        r2 = this.f;
        if (r2 == null) goto L54;
        r3 = R.string.title_join_channel;
        goto L22
    L54:
        return;
    L46:
        r2 = this.f;
        if (r2 == null) goto L55;
        r3 = R.string.short_tips_tab_challenge;
        goto L22
    L55:
        return;
    L34:
        r8 = null;
        goto L35
    L36:
        r9 = null;
        goto L37
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView
    @NotNull
    public IGameChannelFollowView.EntryType a() {
        if (this.c == null) goto L7;
        return IGameChannelFollowView.EntryType.GAME;
    L7:
        if (p1.G(this.b) == false) goto L11;
        return IGameChannelFollowView.EntryType.ROOM;
    L11:
        return IGameChannelFollowView.EntryType.NONE;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView
    @NotNull
    public IGameChannelFollowView.ViewType b() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView
    public void c(@Nullable x1 r1, boolean r2) {
        this.c = r1;
        o();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView
    public void d(@NotNull b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.d = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView
    public void e() {
        GameDownloadingView r0 = this.e;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView
    public void f(@Nullable String r1, boolean r2) {
        this.b = r1;
        o();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView
    public void g(long r1, long r3) {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView
    @NotNull
    public View getView() {
        View r0 = this.h;
        Intrinsics.checkNotNullExpressionValue(r0, "mContentView");
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView
    public void h(@NotNull GameInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "gInfo");
        GameDownloadingView r0 = this.e;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        YYTextView r1 = this.f;
        if (r1 == null) goto L10;
        r1.setText(x0.k(R.string.title_game_loading));
    L10:
        GameDownloadingView r2 = this.e;
        if (r2 == null) goto L14;
        r2.setGameInfo(r3);
        return;
    }

    @Nullable
    protected final GameDownloadingView k() {
        return this.e;
    }

    @Nullable
    protected final RoundImageView l() {
        return this.g;
    }

    @Nullable
    protected final YYTextView m() {
        return this.f;
    }

    public void n() {
        GameDownloadingView r0 = this.e;
        if (r0 == null) goto L5;
        r0.setProgressBarWidth(w0.d(155.0f));
    L5:
        GameDownloadingView r1 = this.e;
        if (r1 == null) goto L8;
        r1.setProgressBarHeight(w0.d(40.0f));
    L8:
        RoundImageView r2 = this.g;
        if (r2 == null) goto L12;
        r2.setLayoutParams(new LinearLayout.LayoutParams(w0.d(20.0f), w0.d(20.0f)));
    L12:
        YYTextView r3 = this.f;
        if (r3 == null) goto L16;
        r3.setTextSize(12.0f);
    L16:
        YYTextView r4 = this.f;
        if (r4 == null) goto L20;
        r4.setTypeface(null, 1);
        return;
    }
}
