package com.yy.hiyo.gamelist.home.adapter.item.rank;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseGameHolder<RankItemData> {
    private static final int A = 0;

    @NotNull
    private static final C1896a y = null;

    @NotNull
    private static final String z = null;
    private final YYTextView q;
    private final YYTextView r;
    private final YYTextView s;
    private final RecycleImageView t;
    private final YYLinearLayout u;
    private final YYTextView v;
    private final NewGameDownloadingLayout w;

    @NotNull
    private final b x;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.rank.a$a, reason: collision with other inner class name */
    private static final class C1896a {
        private C1896a() {
        }

        public /* synthetic */ C1896a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function1<GameDownloadInfo.DownloadState, Unit> {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.rank.a$b$a, reason: collision with other inner class name */
        public /* synthetic */ class C1897a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[GameDownloadInfo.DownloadState.values().length];
                r0[GameDownloadInfo.DownloadState.downloading.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
            L13:
                r0[GameDownloadInfo.DownloadState.download_wait.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
            L19:
                r0[GameDownloadInfo.DownloadState.wait_in_line.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
            L15:
                r0[GameDownloadInfo.DownloadState.download_start.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
            L7:
                a = r0;
            }
        }

        b(a r1) {
            this.a = r1;
        }

        public void a(@Nullable GameDownloadInfo.DownloadState r4) {
            if (r4 != null) goto L4;
            int r5 = -1;
        L6:
            if (r5 != 1) goto L8;
        L14:
            NewGameDownloadingLayout r6 = a.X(this.a);
            Intrinsics.checkNotNullExpressionValue(r6, "layoutGameDownloading");
            k.Y(r6);
            YYTextView r7 = a.Y(this.a);
            Intrinsics.checkNotNullExpressionValue(r7, "playBtn");
            k.E(r7);
            return;
        L8:
            if (r5 == 2) goto L14;
            if (r5 == 3) goto L14;
            if (r5 == 4) goto L14;
            NewGameDownloadingLayout r8 = a.X(this.a);
            Intrinsics.checkNotNullExpressionValue(r8, "layoutGameDownloading");
            k.E(r8);
            YYTextView r9 = a.Y(this.a);
            Intrinsics.checkNotNullExpressionValue(r9, "playBtn");
            k.Y(r9);
            return;
        L4:
            r5 = C1897a.a[r4.ordinal()];
            goto L6
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GameDownloadInfo.DownloadState r1) {
            a(r1);
            return Unit.a;
        }
    }

    static {
        y = new C1896a(null);
        String r0 = x1.s(52);
        Intrinsics.checkNotNullExpressionValue(r0, "getThumbnailPostfix(52)");
        z = r0;
        A = (int) (com.yy.hiyo.gamelist.home.ui.k.d() * 0.8333333f);
    }

    public a(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4, 0, 2, null);
        this.q = (YYTextView) r4.findViewById(R.id.rank);
        this.r = (YYTextView) r4.findViewById(R.id.rankChange);
        this.s = (YYTextView) r4.findViewById(R.id.playBtn);
        this.t = (RecycleImageView) r4.findViewById(R.id.rankChangeIcon);
        this.u = (YYLinearLayout) r4.findViewById(R.id.rankChangeLayout);
        this.v = (YYTextView) r4.findViewById(R.id.tv_desc);
        this.w = (NewGameDownloadingLayout) r4.findViewById(R.id.layoutGameDownloading);
        this.x = new b(this);
    }

    public static final /* synthetic */ NewGameDownloadingLayout X(a r0) {
        return r0.w;
    }

    public static final /* synthetic */ YYTextView Y(a r0) {
        return r0.s;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        a0((RankItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        Z(r1, (RankItemData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        a0((RankItemData) r1);
    }

    protected void Z(@NotNull RoundImageView r2, @NotNull RankItemData r3) {
        Intrinsics.checkNotNullParameter(r2, "bgImageView");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        k.s(r2, r3.squareCover + z);
    }

    protected void a0(@NotNull RankItemData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.Q(r6);
        View r0 = this.itemView;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        r1.width = ((Number) CommonExtensionsKt.y(r6.isHorizonGrid(), Integer.valueOf(A), -1)).intValue();
        r0.requestLayout();
        YYTextView r2 = this.v;
        boolean r3 = false;
        if (r6.desc.length() != 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L8;
        String r5 = r6.title;
    L9:
        r2.setText(r5);
        this.q.setText(String.valueOf(r6.getRank() + 1));
        YYTextView r7 = this.q;
        Intrinsics.checkNotNullExpressionValue(r7, "rank");
        FontUtils.FontType r8 = FontUtils.FontType.HagoNumber;
        k.D(r7, r8);
        if (r6.getRankChange() != 0) goto L12;
        YYLinearLayout r9 = this.u;
        Intrinsics.checkNotNullExpressionValue(r9, "rankChangeLayout");
        k.E(r9);
    L16:
        this.w.setData(r6);
        this.w.setMDownloadStateChangeListener(this.x);
        return;
    L12:
        if (r6.getRankChange() <= 0) goto L14;
        r3 = true;
    L14:
        YYLinearLayout r10 = this.u;
        Intrinsics.checkNotNullExpressionValue(r10, "rankChangeLayout");
        k.Y(r10);
        this.r.setText(String.valueOf(Math.abs(r6.getRankChange())));
        YYTextView r11 = this.r;
        Intrinsics.checkNotNullExpressionValue(r11, "rankChange");
        k.D(r11, r8);
        this.t.setBackgroundResource(((Number) CommonExtensionsKt.y(r3, Integer.valueOf(R.drawable.home_icon_up), Integer.valueOf(R.drawable.home_icon_down))).intValue());
        this.u.setBackgroundResource(R.drawable.home_rank_item);
        this.u.setActivated(r3);
        goto L16
    L8:
        r5 = r6.desc;
        goto L9
    L5:
        r4 = false;
        goto L6
    }
}
