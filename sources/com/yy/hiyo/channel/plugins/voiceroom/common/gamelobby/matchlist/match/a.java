package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.match;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.match.memberlist.MemberListAdapter;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.teamBattle.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends BaseItemProvider<b, BaseViewHolder> implements BaseQuickAdapter.OnItemClickListener {

    @NotNull
    private final Context a;
    private final int b;
    private MemberListAdapter c;
    private RecyclerView d;

    @Nullable
    private GameDownloadingView f;

    @Nullable
    private YYTextView g;
    private boolean h;

    @Nullable
    private YYTextView i;

    @Nullable
    private YYView j;
    private final String k;

    @Nullable
    private String l;
    private int m;

    public a(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = r3;
        this.k = a.class.getSimpleName();
        this.l = "";
        this.m = -1;
    }

    private final void c(BaseViewHolder r5, String r6) {
        GameDownloadingView r1 = (GameDownloadingView) r5.getView(R.id.downloadingView);
        this.f = (GameDownloadingView) r5.getView(R.id.downloadingView);
        this.i = (YYTextView) r5.getView(R.id.tv_downloading);
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L7;
        i r8 = (i) r7.U(i.class);
        if (r8 == null) goto L7;
        GameInfo r9 = r8.getGameInfoByGid(r6);
    L8:
        r1.setVisibility(0);
        r1.setMarkBackground(-2631721);
        r1.setBgSrc(null);
        r1.setType(2);
        r1.setProgressBarWidth(w0.d(70.0f));
        r1.setProgressBarHeight(w0.d(17.0f));
        r1.setBorderRadius(2);
        r1.setDefaultProgressBarWidth(w0.d(70.0f));
        r1.setPauseImgSize(w0.d(17.0f));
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
        YYTextView r12 = this.i;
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
        this.j = r4;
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

    private final void e(BaseViewHolder r5, List<UserInfo> r6) {
        View r7 = r5.getView(R.id.rl_member);
        Intrinsics.checkNotNullExpressionValue(r7, "helper.getView(R.id.rl_member)");
        this.d = (RecyclerView) r7;
        this.c = new MemberListAdapter(r6);
        d.b(this.k, "userInfosList:" + r6, new Object[0]);
        RecyclerView r8 = this.d;
        MemberListAdapter r0 = null;
        if (r8 != null) goto L5;
        Intrinsics.x("memberRv");
        r8 = null;
    L5:
        r8.setLayoutManager(new GridLayoutManager(this.a, 7));
        MemberListAdapter r9 = this.c;
        if (r9 != null) goto L8;
        Intrinsics.x("memberListAdapter");
        r9 = null;
    L8:
        r9.setOnItemClickListener(this);
        RecyclerView r10 = this.d;
        if (r10 != null) goto L11;
        Intrinsics.x("memberRv");
        r10 = null;
    L11:
        MemberListAdapter r11 = this.c;
        if (r11 != null) goto L14;
        Intrinsics.x("memberListAdapter");
    L15:
        r10.setAdapter(r0);
        return;
    L14:
        r0 = r11;
        goto L15
    }

    private final void f(boolean r5, BaseViewHolder r6) {
        m.l(this.k, "hasJoined:" + r5, new Object[0]);
        if (r5 == true) goto L5;
        r6.setText(R.id.btn_join, R.string.join);
        r6.setGone(R.id.iv_close, false);
        return;
    L5:
        if (this.h == true) goto L7;
    L9:
        r6.setGone(R.id.iv_close, false);
        int r7 = R.string.btn_quit;
    L10:
        r6.setText(R.id.btn_join, r7);
        return;
    L7:
        if (1 != this.m) goto L9;
        r6.setGone(R.id.iv_close, true);
        r7 = R.string.multi_video_match_goto_match;
        goto L10
    }

    public void a(@NotNull BaseViewHolder r8, @Nullable b r9, int r10) {
        Intrinsics.checkNotNullParameter(r8, "helper");
        if (r9 != null) goto L5;
        return;
    L5:
        if (p1.G(r9.z()) == false) goto L20;
        c0 r0 = ServiceManagerProxy.d();
        String r1 = null;
        if (r0 == null) goto L11;
        i r2 = (i) r0.U(i.class);
        if (r2 == null) goto L11;
        GameInfo r3 = r2.getGameInfoByGid(r9.z());
    L12:
        ImageView r4 = (ImageView) r8.getView(R.id.iv_game_icon);
        if (r3 == null) goto L15;
        String r5 = r3.getIconUrl();
    L16:
        g.Q(r4, r5);
        if (r3 == null) goto L19;
        r1 = r3.getGname();
    L19:
        r8.setText(R.id.tv_game_name, r1);
        r8.setText(R.id.tv_table_id, String.valueOf(r9.e()));
        goto L20
    L15:
        r5 = null;
    L11:
        r3 = null;
    L20:
        c(r8, r9.z());
        if (com.yy.appbase.account.b.n() != r9.d()) goto L23;
        boolean r6 = true;
    L24:
        this.h = r6;
        this.m = r9.b();
        f(r9.c(), r8);
        r8.addOnClickListener(new int[]{R.id.btn_join});
        r8.addOnClickListener(new int[]{R.id.iv_close});
        this.g = (YYTextView) r8.getView(R.id.btn_join);
        e(r8, r9.f());
        this.l = r9.z();
        d(r8, r10);
        return;
    L23:
        r6 = false;
        goto L24
    }

    public void b(@NotNull BaseViewHolder r2, @Nullable b r3, int r4, @NotNull List<Object> r5) {
        Intrinsics.checkNotNullParameter(r2, "helper");
        Intrinsics.checkNotNullParameter(r5, "payloads");
        super.convertPayloads(r2, r3, r4, r5);
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L14;
        Object r7 = r6.next();
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Int");
        int r8 = ((Integer) r7).intValue();
        if (r8 != 100) goto L8;
        if (r3 == null) goto L4;
        f(r3.c(), r2);
        goto L4
    L8:
        if (r8 != 102) goto L4;
        if (r3 == null) goto L4;
        e(r2, r3.f());
        goto L4
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, b r2, int r3) {
        a(r1, r2, r3);
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public /* bridge */ /* synthetic */ void convertPayloads(BaseViewHolder r1, b r2, int r3, List r4) {
        b(r1, r2, r3, r4);
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        if (this.b != 1) goto L5;
        return R.layout.item_game_lobby_match_big;
    L5:
        return R.layout.item_game_lobby_match;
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
        YYTextView r6 = this.i;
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
        YYTextView r9 = this.i;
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

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(@Nullable BaseQuickAdapter<?, ?> r5, @Nullable View r6, int r7) {
        String r8 = this.k;
        StringBuilder r0 = new StringBuilder();
        r0.append("onMemberItemClick,position:");
        r0.append(r7);
        r0.append(",uid:");
        Object r1 = null;
        if (r5 == null) goto L7;
        List<?> r2 = r5.getData();
        if (r2 == null) goto L7;
        Object r3 = r2.get(r7);
    L8:
        r0.append(r3);
        d.b(r8, r0.toString(), new Object[0]);
        if (r5 == null) goto L13;
        List<?> r9 = r5.getData();
        if (r9 == null) goto L13;
        r1 = r9.get(r7);
    L13:
        Intrinsics.f(r1, "null cannot be cast to non-null type net.ihago.channel.srv.teamBattle.UserInfo");
        UserInfo r4 = (UserInfo) r1;
        Long r10 = r4.uid;
        Intrinsics.checkNotNullExpressionValue(r10, "userInfo.uid");
        if (r10.longValue() <= 0) goto L17;
        ProfileReportBean r11 = new ProfileReportBean();
        r11.setUid(r4.uid);
        r11.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.u()));
        r11.setSource(12);
        r11.setGid(this.l);
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r11);
        return;
    L17:
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 2;
    }
}
