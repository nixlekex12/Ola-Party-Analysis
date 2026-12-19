package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.challenge;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.live.party.R;
import com.yy.appbase.extensions.b;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.challenge.winstreak.WinStreakListAdapter;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.i;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends BaseItemProvider<com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a, BaseViewHolder> {

    @NotNull
    private final Context a;
    private final int b;
    private WinStreakListAdapter c;
    private RecyclerView d;

    @Nullable
    private GameDownloadingView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;

    @Nullable
    private YYView i;

    public a(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = r3;
    }

    private final void c(BaseViewHolder r5, String r6) {
        GameDownloadingView r1 = (GameDownloadingView) r5.getView(R.id.downloadingView);
        this.f = (GameDownloadingView) r5.getView(R.id.downloadingView);
        this.h = (YYTextView) r5.getView(R.id.tv_downloading);
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L7;
        i r8 = (i) r7.U(i.class);
        if (r8 == null) goto L7;
        GameInfo r9 = r8.getGameInfoByGid(r6);
    L8:
        r1.setMarkBackground(-2631721);
        r1.setBgSrc(null);
        r1.setType(2);
        r1.setProgressBarWidth(w0.d(80.0f));
        r1.setProgressBarHeight(w0.d(18.0f));
        r1.setBorderRadius(2);
        r1.setDefaultProgressBarWidth(w0.d(80.0f));
        r1.setPauseImgSize(w0.d(18.0f));
        r1.setProgressBarDrawable(R.drawable.download_progress_drawable_ffc102_d7d7d7);
        r1.setPauseTextVisibility(8);
        r1.setProgressShow(true);
        r1.setDownloadViewType(2);
        if (r9 == null) goto L25;
        com.yy.base.event.kvo.a.c(r9.downloadInfo, this);
        r1.setGameInfo(r9);
        if (r1.isDownloading() == false) goto L26;
        GameDownloadingView r10 = this.f;
        if (r10 == null) goto L15;
        k.Y(r10);
    L15:
        GameDownloadingView r11 = this.f;
        if (r11 == null) goto L18;
        r11.setProgressShow(true);
    L18:
        YYTextView r12 = this.h;
        if (r12 == null) goto L21;
        k.Y(r12);
    L21:
        YYTextView r13 = this.g;
        if (r13 == null) goto L27;
        k.J(r13);
        return;
    L27:
        return;
    L26:
        return;
    L25:
        return;
    L7:
        r9 = null;
        goto L8
    }

    private final void d(BaseViewHolder r2, int r3) {
        YYView r4 = (YYView) r2.getView(R.id.topLine);
        this.i = r4;
        if (r4 == null) goto L10;
        if (r3 != 0) goto L7;
        int r5 = 8;
    L8:
        r4.setVisibility(r5);
        return;
    L7:
        r5 = 0;
        goto L8
    }

    private final void e(BaseViewHolder r6, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r7) {
        ArrayList r0 = new ArrayList();
        int r1 = r7.h();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r3 >= r7.g()) goto L7;
        boolean r4 = true;
    L8:
        r0.add(Boolean.valueOf(r4));
        r3 = r3 + 1;
        goto L3
    L7:
        r4 = false;
        goto L8
    L9:
        d.b(b.a(this), "winStreakAll:" + r7.h(), new Object[0]);
        d.b(b.a(this), "winStreak:" + r7.g(), new Object[0]);
        r6.setText(R.id.tv_win_streak, r7.g() + ' ' + x0.k(R.string.winning_streak));
        this.c = new WinStreakListAdapter(r0);
        if (r7.g() < 5) goto L14;
        r6.setTextColor(R.id.tv_win_streak, Color.parseColor("#c47b2c"));
        int r8 = R.drawable.bg_less_than_seven_win_streak;
    L12:
        r6.setBackgroundRes(R.id.tv_win_streak, r8);
        View r9 = r6.getView(R.id.rl_medal);
        Intrinsics.checkNotNullExpressionValue(r9, "helper.getView(R.id.rl_medal)");
        RecyclerView r10 = (RecyclerView) r9;
        this.d = r10;
        WinStreakListAdapter r2 = null;
        if (r10 != null) goto L20;
        Intrinsics.x("winStreakRv");
        r10 = null;
    L20:
        r10.setLayoutManager(new GridLayoutManager(this.a, 7));
        RecyclerView r11 = this.d;
        if (r11 != null) goto L23;
        Intrinsics.x("winStreakRv");
        r11 = null;
    L23:
        WinStreakListAdapter r12 = this.c;
        if (r12 != null) goto L26;
        Intrinsics.x("winStreakListAdapter");
    L27:
        r11.setAdapter(r2);
        return;
    L26:
        r2 = r12;
        goto L27
    L14:
        if (r7.g() < 3) goto L16;
        r6.setTextColor(R.id.tv_win_streak, Color.parseColor("#cd6951"));
        r8 = R.drawable.bg_less_than_five_win_streak;
        goto L12
    L16:
        r6.setTextColor(R.id.tv_win_streak, Color.parseColor("#3598fc"));
        r8 = R.drawable.bg_less_than_three_win_streak;
        goto L12
    }

    private final void f(BaseViewHolder r17, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r18) {
        if (r18.d() != 1) goto L22;
        View r1 = r17.getView(R.id.group_challenging_info);
        Intrinsics.checkNotNullExpressionValue(r1, "helper.getView<Group>(R.id.group_challenging_info)");
        k.Y(r1);
        View r2 = r17.getView(R.id.rl_medal);
        Intrinsics.checkNotNullExpressionValue(r2, "helper.getView<RecyclerView>(R.id.rl_medal)");
        k.E(r2);
        g.Q((ImageView) r17.getView(R.id.defender_avatar), r18.f().avatar);
        Integer r8 = r18.f().sex;
        int r9 = UserInfoKS.MALE;
        int r10 = R.drawable.bg_circle_4098ff;
        if (r8 != null) goto L8;
    L10:
        int r11 = R.drawable.bg_circle_ff4a6d;
    L11:
        r17.setImageResource(R.id.defender_bg, r11);
        g.Q((ImageView) r17.getView(R.id.challenger_avatar), r18.b().avatar);
        Integer r12 = r18.b().sex;
        if (r12 != null) goto L15;
    L17:
        r10 = R.drawable.bg_circle_ff4a6d;
    L18:
        r17.setImageResource(R.id.challenger_bg, r10);
        if (r18.c() == com.yy.appbase.account.b.n()) goto L24;
        View r3 = r17.getView(R.id.btn_challenge);
        Intrinsics.checkNotNullExpressionValue(r3, "helper.getView<YYTextView>(R.id.btn_challenge)");
        k.E(r3);
    L26:
        r17.setTextColor(R.id.btn_challenge, x0.b(R.color.white));
        r17.setText(R.id.btn_challenge, R.string.short_tips_challenge);
        r17.setBackgroundRes(R.id.btn_challenge, R.drawable.bg_game_lobby_item_btn_join);
        return;
    L24:
        View r4 = r17.getView(R.id.btn_challenge);
        Intrinsics.checkNotNullExpressionValue(r4, "helper.getView<YYTextView>(R.id.btn_challenge)");
        k.Y(r4);
        r17.setTextColor(R.id.btn_challenge, x0.b(R.color.color_FFC102));
        r17.setText(R.id.btn_challenge, R.string.short_tips_cancel_challenge);
        r17.setBackgroundRes(R.id.btn_challenge, R.drawable.bg_game_lobby_item_btn_quit);
        return;
    L15:
        if (r12.intValue() != r9) goto L17;
    L8:
        if (r8.intValue() != r9) goto L10;
        r11 = R.drawable.bg_circle_4098ff;
        goto L11
    L22:
        View r5 = r17.getView(R.id.group_challenging_info);
        Intrinsics.checkNotNullExpressionValue(r5, "helper.getView<Group>(R.id.group_challenging_info)");
        k.E(r5);
        View r6 = r17.getView(R.id.rl_medal);
        Intrinsics.checkNotNullExpressionValue(r6, "helper.getView<RecyclerView>(R.id.rl_medal)");
        k.Y(r6);
        g.Q((ImageView) r17.getView(R.id.defender_avatar), r18.f().avatar);
        if (r18.c() == com.yy.appbase.account.b.n()) goto L24;
        View r7 = r17.getView(R.id.btn_challenge);
        Intrinsics.checkNotNullExpressionValue(r7, "helper.getView<YYTextView>(R.id.btn_challenge)");
        k.Y(r7);
        goto L26
    }

    public void a(@NotNull BaseViewHolder r4, @Nullable com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "helper");
        if (r5 == null) goto L6;
        f(r4, r5);
        this.g = (YYTextView) r4.getView(R.id.btn_challenge);
        r4.addOnClickListener(new int[]{R.id.btn_challenge});
        r4.setText(R.id.tv_table_id, String.valueOf(r5.e()));
        c(r4, r5.z());
        e(r4, r5);
        d(r4, r6);
        return;
    }

    public void b(@NotNull BaseViewHolder r2, @Nullable com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r3, int r4, @NotNull List<Object> r5) {
        Intrinsics.checkNotNullParameter(r2, "helper");
        Intrinsics.checkNotNullParameter(r5, "payloads");
        super.convertPayloads(r2, r3, r4, r5);
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L14;
        Object r7 = r6.next();
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Int");
        int r8 = ((Integer) r7).intValue();
        if (r8 != 103) goto L8;
        if (r3 == null) goto L4;
        e(r2, r3);
        goto L4
    L8:
        if (r8 != 104) goto L4;
        if (r3 == null) goto L4;
        f(r2, r3);
        goto L4
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r2, int r3) {
        a(r1, r2, r3);
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public /* bridge */ /* synthetic */ void convertPayloads(BaseViewHolder r1, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r2, int r3, List r4) {
        b(r1, r2, r3, r4);
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        if (this.b != 1) goto L5;
        return R.layout.item_game_lobby_challenge_big;
    L5:
        return R.layout.item_game_lobby_challenge;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onDownloadStateChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3.i() == false) goto L6;
        return;
    L6:
        if (r3.o() != GameDownloadInfo.DownloadState.download_start) goto L20;
        GameDownloadingView r4 = this.f;
        if (r4 == null) goto L10;
        k.Y(r4);
    L10:
        GameDownloadingView r5 = this.f;
        if (r5 == null) goto L13;
        r5.setProgressShow(true);
    L13:
        YYTextView r6 = this.h;
        if (r6 == null) goto L16;
        k.Y(r6);
    L16:
        YYTextView r7 = this.g;
        if (r7 == null) goto L31;
        k.J(r7);
        return;
    L31:
        return;
    L20:
        if (r3.o() != GameDownloadInfo.DownloadState.download_finish) goto L33;
        GameDownloadingView r8 = this.f;
        if (r8 == null) goto L24;
        k.E(r8);
    L24:
        YYTextView r9 = this.h;
        if (r9 == null) goto L27;
        k.E(r9);
    L27:
        YYTextView r10 = this.g;
        if (r10 == null) goto L34;
        k.Y(r10);
        return;
    L34:
        return;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }
}
