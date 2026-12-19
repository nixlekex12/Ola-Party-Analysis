package com.yy.hiyo.gamelist.home.adapter.item.gameevaluate;

import android.text.Layout;
import android.text.Spannable;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.press.d;
import com.yy.weight.span.ChainSpan;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GameEvaluateItemHolder extends BaseGameHolder<GameEvaluateItemData> {

    @NotNull
    public static final a E = null;
    private final Group A;

    @NotNull
    private final View B;

    @NotNull
    private final List<RecycleImageView> C;

    @NotNull
    private final j D;

    @NotNull
    private final View q;
    private final CircleImageView r;
    private final YYTextView s;
    private final YYTextView t;
    private final YYTextView u;
    private final RecycleImageView v;
    private final RecycleImageView w;
    private final RecycleImageView x;
    private final RecycleImageView y;
    private final RecycleImageView z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        E = new a(null);
    }

    public GameEvaluateItemHolder(@NotNull View r12) {
        Intrinsics.checkNotNullParameter(r12, "itemLayout");
        super(r12, 0, 2, null);
        this.q = r12;
        this.r = (CircleImageView) r12.findViewById(R.id.civ_user_avatar);
        this.s = (YYTextView) r12.findViewById(R.id.tv_user_name);
        YYTextView r2 = (YYTextView) r12.findViewById(R.id.tv_score);
        this.t = r2;
        this.u = (YYTextView) r12.findViewById(R.id.tv_comment);
        RecycleImageView r3 = (RecycleImageView) r12.findViewById(R.id.ric_start_1);
        this.v = r3;
        RecycleImageView r4 = (RecycleImageView) r12.findViewById(R.id.ric_start_2);
        this.w = r4;
        RecycleImageView r5 = (RecycleImageView) r12.findViewById(R.id.ric_start_3);
        this.x = r5;
        RecycleImageView r6 = (RecycleImageView) r12.findViewById(R.id.ric_start_4);
        this.y = r6;
        RecycleImageView r7 = (RecycleImageView) r12.findViewById(R.id.ric_start_5);
        this.z = r7;
        this.A = (Group) r12.findViewById(R.id.group);
        View r8 = r12.findViewById(R.id.mask);
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.View");
        this.B = r8;
        Intrinsics.checkNotNullExpressionValue(r3, "mRivStar1");
        Intrinsics.checkNotNullExpressionValue(r4, "mRivStar2");
        Intrinsics.checkNotNullExpressionValue(r5, "mRivStar3");
        Intrinsics.checkNotNullExpressionValue(r6, "mRivStar4");
        Intrinsics.checkNotNullExpressionValue(r7, "mRivStar5");
        this.C = r.r(new RecycleImageView[]{r3, r4, r5, r6, r7});
        this.D = k.b(new GameEvaluateItemHolder$mDownloadViewListener$2(this));
        r8.setVisibility(0);
        d.c(r12);
        R(8);
        S(true, true, false, false);
        T(a0());
        Intrinsics.checkNotNullExpressionValue(r2, "mTvScore");
        com.yy.weight.extensions.k.H(r2);
    }

    public static final /* synthetic */ Group X(GameEvaluateItemHolder r0) {
        return r0.A;
    }

    public static final /* synthetic */ YYTextView Y(GameEvaluateItemHolder r0) {
        return r0.u;
    }

    public static final /* synthetic */ void Z(GameEvaluateItemHolder r0, Spannable r1) {
        r0.d0(r1);
    }

    private final GameDownloadingView.IDownloadViewListener a0() {
        return (GameDownloadingView.IDownloadViewListener) this.D.getValue();
    }

    private final void d0(Spannable r5) {
        Layout r0 = this.u.getLayout();
        if (r0 == null) goto L5;
        int r1 = r0.getEllipsisCount(this.u.getLineCount() - 1);
    L6:
        if (r1 <= 0) goto L9;
        ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r5.subSequence(0, (r5.length() - r1) - 3)).append("... ").o(R.drawable.icon_colon_right, com.yy.weight.span.d.a(w0.d(12.0f), w0.d(12.0f))).a(new GameEvaluateItemHolder$setCommentStyle$1(this)).build();
        return;
    L9:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    private final void e0(String r8) {
        List r1 = h.J0(r8, new String[]{"."}, false, 0, 6, null);
        int r2 = 0;
        if (h.U(r8, ".", false, 2, null) == true) goto L6;
        int r9 = p1.V(r8);
    L12:
        int r0 = 0;
    L13:
        if (r9 <= 0) goto L18;
        int r3 = 0;
    L15:
        if (r3 >= r9) goto L17;
        g.Z(R.drawable.icon_star_light, this.C.get(r3), com.yy.base.imageloader.d.a());
        r3 = r3 + 1;
        goto L15
    L17:
        r2 = 0 + r9;
    L18:
        if (r0 <= 0) goto L20;
        g.Z(R.drawable.icon_star_half_light, this.C.get(r2), com.yy.base.imageloader.d.a());
        r2 = r2 + 1;
    L20:
        if (r2 >= 5) goto L23;
    L21:
        if (r2 >= 5) goto L26;
        g.Z(R.drawable.icon_star_gray, this.C.get(r2), com.yy.base.imageloader.d.a());
        r2 = r2 + 1;
        goto L21
    L26:
        return;
    L23:
        return;
    L6:
        if (com.yy.base.utils.r.t(r1) < 2) goto L11;
        r9 = p1.V((String) r1.get(0));
        if (r9 <= 5) goto L10;
        r9 = 5;
    L10:
        r0 = p1.V((String) r1.get(1));
        goto L13
    L11:
        r9 = 0;
        goto L12
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        c0((GameEvaluateItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        b0(r1, (GameEvaluateItemData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        c0((GameEvaluateItemData) r1);
    }

    protected void b0(@NotNull RoundImageView r8, @NotNull GameEvaluateItemData r9) {
        Intrinsics.checkNotNullParameter(r8, "bgImageView");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        g.R(r8, CommonExtensionsKt.C(r9.getTopImage(), 216, 120, false, 4, null), R.drawable.home_video_game_download_video_default_cover);
    }

    protected void c0(@NotNull GameEvaluateItemData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.Q(r5);
        g.R(this.r, r5.getUserAvatar() + x1.s(75), R.drawable.icon_default_photo);
        this.s.setText(r5.getUserName());
        ChainSpan.b.c(ChainSpan.h, null, 1, null).o(R.drawable.icon_colon_left, com.yy.weight.span.d.a(w0.d(12.0f), w0.d(12.0f))).append(" ").append(r5.getComment()).append(" ").o(R.drawable.icon_colon_right, com.yy.weight.span.d.a(w0.d(12.0f), w0.d(12.0f))).a(new GameEvaluateItemHolder$onBindView$1(this)).build();
        this.t.setText(r5.getScore());
        e0(r5.getScore());
    }
}
