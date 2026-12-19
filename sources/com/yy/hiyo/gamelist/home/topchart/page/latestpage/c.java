package com.yy.hiyo.gamelist.home.topchart.page.latestpage;

import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.databinding.a0;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.ShowDate;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.TopChartGameItemData;
import com.yy.hiyo.gamelist.home.tag.m;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.RankType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends BaseVH<com.yy.hiyo.gamelist.home.adapter.item.topchart.b> {

    @NotNull
    public static final a k = null;

    @NotNull
    private static final String l = null;

    @NotNull
    private static final String m = null;

    @NotNull
    private final a0 d;

    @NotNull
    private final String f;

    @Nullable
    private String g;

    @NotNull
    private TopChartGameItemData h;
    private int i;

    @NotNull
    private final b j;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.topchart.page.latestpage.c$a$a, reason: collision with other inner class name */
        public static final class C1926a extends BaseItemBinder<com.yy.hiyo.gamelist.home.adapter.item.topchart.b, c> {
            final /* synthetic */ String b;

            C1926a(String r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected c q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                a0 r5 = a0.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new c(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.gamelist.home.adapter.item.topchart.b, c> a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "topEntranceGid");
            return new C1926a(r2);
        }
    }

    public static final class b implements Function1<GameDownloadInfo.DownloadState, Unit> {
        final /* synthetic */ c a;

        public /* synthetic */ class a {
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

        b(c r1) {
            this.a = r1;
        }

        public void a(@Nullable GameDownloadInfo.DownloadState r4) {
            if (r4 != null) goto L4;
            int r5 = -1;
        L6:
            if (r5 != 1) goto L8;
        L14:
            NewGameDownloadingLayout r6 = this.a.y().d;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.layoutGameDownloading");
            k.Y(r6);
            YYTextView r7 = this.a.y().f;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.tvBtnPlay");
            k.E(r7);
            return;
        L8:
            if (r5 == 2) goto L14;
            if (r5 == 3) goto L14;
            if (r5 == 4) goto L14;
            NewGameDownloadingLayout r8 = this.a.y().d;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.layoutGameDownloading");
            k.E(r8);
            YYTextView r9 = this.a.y().f;
            Intrinsics.checkNotNullExpressionValue(r9, "binding.tvBtnPlay");
            k.Y(r9);
            return;
        L4:
            r5 = a.a[r4.ordinal()];
            goto L6
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GameDownloadInfo.DownloadState r1) {
            a(r1);
            return Unit.a;
        }
    }

    static {
        k = new a(null);
        l = "LatestBigItemVH";
        String r0 = x1.v(495, 255, true);
        Intrinsics.checkNotNullExpressionValue(r0, "getThumbnailPostfixPx(\n …          495, 255, true)");
        m = r0;
    }

    public c(@NotNull a0 r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        Intrinsics.checkNotNullParameter(r5, "topEntranceGid");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = r5;
        this.h = new TopChartGameItemData();
        com.yy.weight.press.d.c(this.itemView);
        this.itemView.setOnClickListener(new com.yy.hiyo.gamelist.home.topchart.page.latestpage.b(this));
        this.j = new b(this);
    }

    private final void B(com.yy.hiyo.gamelist.home.adapter.item.topchart.b r3) {
        TopChartGameItemData r0 = this.h;
        r0.itemId = r3.f().getGid();
        TopChartGameItemData r1 = this.h;
        r1.bgColor = r3.f().bgColor;
        this.d.d.setData(this.h);
        this.d.d.setMDownloadStateChangeListener(this.j);
    }

    public static /* synthetic */ void w(c r0, View r1) {
        x(r0, r1);
    }

    private static final void x(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.z();
    }

    private final void z() {
        String r0 = this.g;
        if (r0 == null) goto L23;
        i r1 = (i) ServiceManagerProxy.getService(i.class);
        if (r1 == null) goto L7;
        GameInfo r2 = r1.getGameInfoByGid(getData().b().getGid());
    L8:
        boolean r3 = true;
        if (r2 == null) goto L15;
        GameDownloadInfo r4 = r2.downloadInfo;
        if (r4 == null) goto L15;
        if (r4.isDownloading() != true) goto L15;
    L16:
        if (r3 == false) goto L18;
        r2.downloadInfo.pause();
        return;
    L18:
        Message r5 = Message.obtain();
        r5.obj = r0;
        com.yy.hiyo.gamelist.base.service.a r6 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
        if (r6 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue(r5, CrashHianalyticsData.MESSAGE);
        r6.vL(r5);
    L21:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_click").p("topentrance_gid", this.f).p("topchart_tab_id", String.valueOf(RankType.RankType_Latest.getValue())).p("gid", this.g).p("row_id", String.valueOf(this.i)));
        return;
    L15:
        r3 = false;
        goto L16
    L7:
        r2 = null;
        goto L8
    }

    public void A(@NotNull com.yy.hiyo.gamelist.home.adapter.item.topchart.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        B(r6);
        this.g = r6.f().getGid();
        this.i = r6.d();
        YYTextView r0 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvDateTitle");
        k.D(r0, FontUtils.FontType.HagoTitle);
        YYTextView r1 = this.d.g;
        int r3 = 0;
        if (r6.g() != ShowDate.VISIBLE) goto L5;
        int r2 = 0;
    L6:
        r1.setVisibility(r2);
        com.yy.base.imageloader.g.Q(this.d.c, r6.f().rectangleCover + m);
        this.d.i.setText(r6.f().title);
        this.d.h.setText(r6.f().desc);
        if (TextUtils.isEmpty(r6.f().desc) == true) goto L9;
        this.d.h.setText(r6.f().desc);
        return;
    L9:
        Map<String, m> r4 = r6.b().tag;
        if (r4 != null) goto L12;
    L15:
        boolean r5 = true;
    L16:
        String r7 = "";
        if (r5 == true) goto L33;
        Map<String, m> r8 = r6.b().tag;
        if (r8 == null) goto L42;
        Iterator<String> r9 = r8.keySet().iterator();
    L22:
        if (r9.hasNext() == false) goto L33;
        String r10 = r9.next();
        if (r3 >= 3) goto L33;
        m r11 = r8.get(r10);
        if (r11 == null) goto L22;
        if (TextUtils.isEmpty(r7) == true) goto L31;
        r7 = r7 + ',' + r11.b();
    L32:
        r3 = r3 + 1;
        goto L22
    L31:
        r7 = r11.b();
        goto L32
    L42:
        return;
    L33:
        this.d.h.setText(r7);
        return;
    L12:
        if (r4.isEmpty() == true) goto L15;
        r5 = false;
        goto L16
    L5:
        r2 = 8;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.hiyo.gamelist.home.adapter.item.topchart.b) r1);
    }

    @NotNull
    public final a0 y() {
        return this.d;
    }
}
