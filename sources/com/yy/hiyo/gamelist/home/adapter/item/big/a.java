package com.yy.hiyo.gamelist.home.adapter.item.big;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.ui.widget.FlagIconWrapper;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseGameHolder<GameItemData> {
    private static final int A = 0;

    @NotNull
    private static final C1880a w = null;

    @NotNull
    private static final String x = null;
    private static final int y = 0;
    private static final int z = 0;

    @NotNull
    private final FlagIconWrapper q;

    @NotNull
    private final NewGameDownloadingLayout r;

    @NotNull
    private final YYTextView s;

    @NotNull
    private final YYTextView t;

    @NotNull
    private final RoundImageView u;

    @NotNull
    private final b v;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.big.a$a, reason: collision with other inner class name */
    private static final class C1880a {
        private C1880a() {
        }

        public /* synthetic */ C1880a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function1<GameDownloadInfo.DownloadState, Unit> {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.big.a$b$a, reason: collision with other inner class name */
        public /* synthetic */ class C1881a {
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

        public void a(@Nullable GameDownloadInfo.DownloadState r2) {
            if (r2 != null) goto L4;
            int r3 = -1;
        L6:
            if (r3 != 1) goto L8;
        L14:
            k.Y(a.X(this.a));
            k.E(a.Y(this.a));
            return;
        L8:
            if (r3 == 2) goto L14;
            if (r3 == 3) goto L14;
            if (r3 == 4) goto L14;
            k.E(a.X(this.a));
            k.Y(a.Y(this.a));
            return;
        L4:
            r3 = C1881a.a[r2.ordinal()];
            goto L6
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GameDownloadInfo.DownloadState r1) {
            a(r1);
            return Unit.a;
        }
    }

    static {
        w = new C1880a(null);
        String r0 = x1.v(CommonExtensionsKt.d(320).intValue(), CommonExtensionsKt.d(160).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r0, "getThumbnailPostfixPx(32…2Px(), 160.dp2Px(), true)");
        x = r0;
        int r1 = (com.yy.hiyo.gamelist.home.ui.k.d() * 300) / 360;
        y = r1;
        z = (r1 - CommonExtensionsKt.d(10).intValue()) / 2;
        A = (com.yy.hiyo.gamelist.home.ui.k.d() - CommonExtensionsKt.d(30).intValue()) / 2;
    }

    public a(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4, CommonExtensionsKt.d(100).intValue());
        View r1 = r4.findViewById(R.id.flagIconHolder);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.flagIconHolder)");
        this.q = new FlagIconWrapper((YYPlaceHolderView) r1);
        View r0 = r4.findViewById(R.id.layoutGameDownloading);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.layoutGameDownloading)");
        this.r = (NewGameDownloadingLayout) r0;
        View r2 = r4.findViewById(R.id.playBtn);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.playBtn)");
        this.s = (YYTextView) r2;
        View r3 = r4.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tv_desc)");
        this.t = (YYTextView) r3;
        View r5 = r4.findViewById(R.id.icon_card_bg);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.icon_card_bg)");
        this.u = (RoundImageView) r5;
        k.z(r4, 0.4f, CommonExtensionsKt.d(4).floatValue(), CommonExtensionsKt.d(8).floatValue());
        S(false, false, false, false);
        this.v = new b(this);
    }

    public static final /* synthetic */ NewGameDownloadingLayout X(a r0) {
        return r0.r;
    }

    public static final /* synthetic */ YYTextView Y(a r0) {
        return r0.s;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        a0((GameItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        Z(r1, (GameItemData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        a0((GameItemData) r1);
    }

    protected void Z(@NotNull RoundImageView r2, @NotNull GameItemData r3) {
        Intrinsics.checkNotNullParameter(r2, "bgImageView");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        k.s(r2, r3.rectangleCover + x);
    }

    protected void a0(@NotNull GameItemData r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.Q(r12);
        AModuleData r0 = r12.moduleData;
        if (r0 == null) goto L7;
        List<AItemData> r1 = r0.itemList;
        if (r1 == null) goto L7;
        Integer r2 = Integer.valueOf(r1.size());
    L8:
        boolean r3 = false;
        if (CommonExtensionsKt.o(r2) <= 1) goto L11;
        boolean r4 = true;
    L12:
        View r5 = this.itemView;
        if (r4 == false) goto L15;
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        r6.width = y;
        ViewGroup.LayoutParams r7 = this.u.getLayoutParams();
        int r8 = z;
    L16:
        r7.height = r8;
        r5.requestLayout();
        YYTextView r9 = this.t;
        if (r12.desc.length() != 0) goto L19;
        r3 = true;
    L19:
        if (r3 == false) goto L21;
        String r10 = r12.title;
    L22:
        r9.setText(r10);
        FlagIconWrapper.e(this.q, r12.getFlagIcon(), false, 0.0f, 0.0f, 0.0f, CommonExtensionsKt.d(10).floatValue(), 30, null);
        this.r.setData(r12);
        this.r.setMDownloadStateChangeListener(this.v);
        return;
    L21:
        r10 = r12.desc;
        goto L22
    L15:
        r5.getLayoutParams().width = -1;
        r7 = this.u.getLayoutParams();
        r8 = A;
        goto L16
    L11:
        r4 = false;
    L7:
        r2 = null;
        goto L8
    }
}
