package com.yy.game.main.moudle.source;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.game.main.moudle.source.filter.FilterView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.weight.recyclerview.MaxHeightRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameSourceWindow extends DefaultWindow {

    @NotNull
    private final SimpleTitleBar a;

    @NotNull
    private final RecyclerView b;

    @NotNull
    private final TextView c;

    @NotNull
    private final FilterView d;

    @NotNull
    private final View f;

    @NotNull
    private final YYImageView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    @Nullable
    private q j;
    private float k;
    private float l;
    private int m;
    private int n;

    @NotNull
    private final YYConstraintLayout o;

    @NotNull
    private final MaxHeightRecyclerView p;

    @NotNull
    private k q;

    @NotNull
    private d r;

    @NotNull
    private c s;

    @NotNull
    private List<com.yy.game.main.moudle.gameinfo.data.a> t;

    @NotNull
    private List<String> u;

    public static final class a implements com.yy.game.main.moudle.source.filter.b {
        final /* synthetic */ GameSourceWindow a;

        a(GameSourceWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.game.main.moudle.source.filter.b
        public void ez(@NotNull SourceFilterType r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "type");
            q r0 = GameSourceWindow.Ec(this.a);
            if (r0 == null) goto L5;
            r0.ez(r2, r3);
        L5:
            GameSourceWindow.Nc(this.a);
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ GameSourceWindow a;

        b(GameSourceWindow r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r3 == 0) goto L5;
            return;
        L5:
            if (GameSourceWindow.Fc(this.a) >= 0) goto L9;
            TextView r4 = GameSourceWindow.Kc(this.a);
            float r5 = GameSourceWindow.Mc(this.a);
        L7:
            r4.setTranslationY(r5);
            return;
        L9:
            if (GameSourceWindow.Fc(this.a) <= 0) goto L13;
            r4 = GameSourceWindow.Kc(this.a);
            r5 = GameSourceWindow.Jc(this.a);
            goto L7
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrolled(r2, r3, r4);
            if (GameSourceWindow.Kc(this.a).getTranslationY() < GameSourceWindow.Jc(this.a)) goto L9;
            if (GameSourceWindow.Fc(this.a) <= 0) goto L9;
            if (r4 >= 0) goto L9;
        L7:
            GameSourceWindow.Sc(this.a, r4);
        L14:
            GameSourceWindow.Oc(this.a, r4);
            GameSourceWindow r5 = this.a;
            GameSourceWindow.Sc(r5, GameSourceWindow.Ic(r5) + r4);
            float r6 = GameSourceWindow.Ic(this.a) + GameSourceWindow.Kc(this.a).getTranslationY();
            if (r6 >= GameSourceWindow.Mc(this.a)) goto L18;
            r6 = GameSourceWindow.Mc(this.a);
        L20:
            GameSourceWindow.Kc(this.a).setTranslationY(r6);
            return;
        L18:
            if (r6 <= GameSourceWindow.Jc(this.a)) goto L20;
            r6 = GameSourceWindow.Jc(this.a);
        L9:
            if (GameSourceWindow.Kc(this.a).getTranslationY() > GameSourceWindow.Mc(this.a)) goto L14;
            if (GameSourceWindow.Fc(this.a) >= 0) goto L14;
            if (r4 <= 0) goto L14;
            goto L14
        }
    }

    public static final class c implements p {
        final /* synthetic */ GameSourceWindow a;

        c(GameSourceWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.game.main.moudle.source.p
        public void a(@Nullable String r3) {
            GameSourceWindow.hd(this.a, null, 1, null);
            q r4 = GameSourceWindow.Ec(this.a);
            if (r4 == null) goto L6;
            r4.Hn();
            return;
        }
    }

    public GameSourceWindow(@NotNull Context r6, @NotNull g0 r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "callBacks");
        Intrinsics.checkNotNullParameter(r8, "name");
        super(r6, r7, r8);
        this.s = new c(this);
        this.t = new ArrayList();
        this.u = new ArrayList();
        if ((r7 instanceof q) == false) goto L5;
        this.j = (q) r7;
    L5:
        View r9 = LayoutInflater.from(r6).inflate(R.layout.layout_game_source_page, getBaseLayer(), true);
        View r10 = r9.findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(r10, "rootView.findViewById(R.id.title_bar)");
        this.a = (SimpleTitleBar) r10;
        View r11 = r9.findViewById(R.id.list_view);
        Intrinsics.checkNotNullExpressionValue(r11, "rootView.findViewById(R.id.list_view)");
        RecyclerView r12 = (RecyclerView) r11;
        this.b = r12;
        View r0 = r9.findViewById(R.id.bottom_tips);
        Intrinsics.checkNotNullExpressionValue(r0, "rootView.findViewById(R.id.bottom_tips)");
        TextView r1 = (TextView) r0;
        this.c = r1;
        View r2 = r9.findViewById(R.id.filter_view);
        Intrinsics.checkNotNullExpressionValue(r2, "rootView.findViewById(R.id.filter_view)");
        FilterView r3 = (FilterView) r2;
        this.d = r3;
        View r4 = r9.findViewById(R.id.filter_mark);
        Intrinsics.checkNotNullExpressionValue(r4, "rootView.findViewById(R.id.filter_mark)");
        this.f = r4;
        View r5 = r9.findViewById(R.id.filter_bt);
        Intrinsics.checkNotNullExpressionValue(r5, "rootView.findViewById(R.id.filter_bt)");
        this.g = (YYImageView) r5;
        View r13 = r9.findViewById(R.id.total_count_tv);
        Intrinsics.checkNotNullExpressionValue(r13, "rootView.findViewById(R.id.total_count_tv)");
        this.h = (YYTextView) r13;
        View r14 = r9.findViewById(R.id.total_download_count_tv);
        Intrinsics.checkNotNullExpressionValue(r14, "rootView.findViewById(R.….total_download_count_tv)");
        this.i = (YYTextView) r14;
        r12.setLayoutManager(new LinearLayoutManager(r6));
        r1.post(new l(this));
        Vc();
        q r15 = this.j;
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.game.main.moudle.source.IHolderListener");
        k r16 = new k(r15);
        this.q = r16;
        r12.setAdapter(r16);
        View r17 = r9.findViewById(R.id.forceDownloadGameLy);
        Intrinsics.checkNotNullExpressionValue(r17, "rootView.findViewById(R.id.forceDownloadGameLy)");
        this.o = (YYConstraintLayout) r17;
        View r18 = r9.findViewById(R.id.downloadList);
        Intrinsics.checkNotNullExpressionValue(r18, "rootView.findViewById(R.id.downloadList)");
        MaxHeightRecyclerView r19 = (MaxHeightRecyclerView) r18;
        this.p = r19;
        r19.setLayoutManager(new LinearLayoutManager(r6));
        r19.setMaxHeight(CommonExtensionsKt.d(210).intValue());
        d r20 = new d(this.s);
        this.r = r20;
        q r21 = this.j;
        String r22 = "";
        if (r21 == null) goto L9;
        String r23 = r21.getSource();
        if (r23 == null) goto L9;
    L10:
        r20.t(r23);
        r19.setAdapter(this.r);
        r4.setOnClickListener(new m(this));
        r3.setListener(new a(this));
        r12.addOnScrollListener(new b(this));
        q r24 = this.j;
        if (r24 == null) goto L16;
        String r25 = r24.B6();
        if (r25 == null) goto L16;
        r22 = r25;
    L16:
        gd(r22);
        return;
    L9:
        r23 = "";
        goto L10
    }

    public static /* synthetic */ void Ac(GameSourceWindow r0, View r1) {
        Yc(r0, r1);
    }

    private static final void Bc(GameSourceWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        float r0 = r2.c.getTranslationY();
        r2.k = r0;
        r2.l = r0 + r2.c.getHeight();
    }

    private static final void Cc(GameSourceWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Uc();
    }

    public static final /* synthetic */ q Ec(GameSourceWindow r0) {
        return r0.j;
    }

    public static final /* synthetic */ int Fc(GameSourceWindow r0) {
        return r0.n;
    }

    public static final /* synthetic */ int Ic(GameSourceWindow r0) {
        return r0.m;
    }

    public static final /* synthetic */ float Jc(GameSourceWindow r0) {
        return r0.l;
    }

    public static final /* synthetic */ TextView Kc(GameSourceWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ float Mc(GameSourceWindow r0) {
        return r0.k;
    }

    public static final /* synthetic */ void Nc(GameSourceWindow r0) {
        r0.Uc();
    }

    public static final /* synthetic */ void Oc(GameSourceWindow r0, int r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void Sc(GameSourceWindow r0, int r1) {
        r0.m = r1;
    }

    private final void Tc() {
        List<com.yy.game.main.moudle.gameinfo.data.a> r0 = this.t;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if (this.u.contains(((com.yy.game.main.moudle.gameinfo.data.a) r3).b()) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        this.t.removeAll(r1);
    }

    private final void Uc() {
        this.f.setVisibility(8);
        this.d.setVisibility(8);
    }

    private final void Vc() {
        this.a.setLeftTitle(x0.k(R.string.title_source_manager));
        this.a.C3(R.drawable.icon_nav_back, new n(this));
        this.g.setOnClickListener(new o(this));
    }

    private static final void Yc(GameSourceWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        q r2 = r0.j;
        if (r2 == null) goto L6;
        r2.goBack();
        return;
    }

    private static final void ad(GameSourceWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.ed();
    }

    private final void bd(GameInfo r11) {
        ArrayList r9 = new ArrayList();
        List<String> r12 = r11.getComDependGids();
        if (r12 == null) goto L11;
        Iterator<T> r13 = r12.iterator();
    L6:
        if (r13.hasNext() == false) goto L11;
        String r0 = (String) r13.next();
        if (this.u.contains(r0) == true) goto L6;
        Intrinsics.checkNotNullExpressionValue(r0, "it");
        r9.add(r0);
    L11:
        if ((!r9.isEmpty()) == false) goto L19;
        com.yy.base.logger.m.l("GameSourceWindow", "saveComGame list: " + kotlin.collections.r.r0(r9, ", ", null, null, 0, null, null, 62, null), new Object[0]);
        this.u.addAll(r9);
        return;
    }

    private final void ed() {
        this.f.setVisibility(0);
        this.d.setVisibility(0);
    }

    public static /* synthetic */ void hd(GameSourceWindow r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        r0.gd(r1);
    }

    public static /* synthetic */ void uc(GameSourceWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void wc(GameSourceWindow r0) {
        Bc(r0);
    }

    public static /* synthetic */ void xc(GameSourceWindow r0, View r1) {
        ad(r0, r1);
    }

    public final void cd(@NotNull SourceFilterType r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.d.A(r2, r3);
    }

    public final void dd(@NotNull SourceFilterType r6, @NotNull List<GameSourceInfo> r7) {
        Intrinsics.checkNotNullParameter(r6, "type");
        Intrinsics.checkNotNullParameter(r7, "list");
        List<GameInfo> r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).get3DSceneGameInfoList();
        Intrinsics.checkNotNullExpressionValue(r1, "serviceOf<IGameInfoServi….get3DSceneGameInfoList()");
        Iterator<T> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        GameInfo r3 = (GameInfo) r2.next();
        if (r3 == null) goto L4;
        bd(r3);
        goto L4
    L8:
        ArrayList r4 = new ArrayList();
        Iterator<T> r8 = r7.iterator();
    L10:
        if (r8.hasNext() == false) goto L18;
        GameSourceInfo r5 = (GameSourceInfo) r8.next();
        GameInfo r9 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).get3DSceneGameInfoByGid(r5.getGid());
        if (r9 == null) goto L17;
        if (r9.is3DParty() == false) goto L17;
        if (r9.isUnityGame() == false) goto L10;
    L17:
        r4.add(r5);
        goto L10
    L18:
        ArrayList r10 = new ArrayList();
        Iterator r0 = r4.iterator();
    L20:
        if (r0.hasNext() == false) goto L24;
        Object r11 = r0.next();
        if (this.u.contains(((GameSourceInfo) r11).getGid()) == false) goto L20;
        r10.add(r11);
        goto L20
    L24:
        r4.removeAll(r10);
        this.q.t(r6, r4);
        this.h.setText(x0.l(R.string.tips_download_game_count, new Object[]{Integer.valueOf(this.q.getItemCount())}));
    }

    public final void gd(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "autoDownloadGid");
        this.t.clear();
        List<GameInfo> r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).get3DSceneGameInfoList();
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IGameInfoServi….get3DSceneGameInfoList()");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L37;
        GameInfo r2 = (GameInfo) r1.next();
        GameVersion r4 = GameVersion.a;
        String r5 = r2.gid;
        Intrinsics.checkNotNullExpressionValue(r5, "it.gid");
        com.yy.hiyo.game.framework.download.version.g r6 = r4.E(r5);
        Intrinsics.checkNotNullExpressionValue(r2, "it");     // Catch: Exception -> L35
        bd(r2);     // Catch: Exception -> L35
        StringBuilder r7 = new StringBuilder();     // Catch: Exception -> L35
        r7.append(r2.gid);     // Catch: Exception -> L35
        r7.append(" min:");     // Catch: Exception -> L35
        r7.append(r2.getMinCompatibleVer());     // Catch: Exception -> L35
        r7.append(" localGameNull:");     // Catch: Exception -> L35
        if (r6 != null) goto L9;
        boolean r8 = true;
    L10:
        r7.append(r8);     // Catch: Exception -> L35
        r7.append(", localGameVersion: ");     // Catch: Exception -> L35
        if (r6 == null) goto L14;
        String r9 = r6.o();     // Catch: Exception -> L35
        if (r9 == null) goto L14;
    L15:
        r7.append(r9);     // Catch: Exception -> L35
        r7.append(", gameV:");     // Catch: Exception -> L35
        r7.append(r2.getModulerVer());     // Catch: Exception -> L35
        com.yy.base.logger.m.l("GameSourceWindow", r7.toString(), new Object[0]);     // Catch: Exception -> L35
        if (r6 == null) goto L29;
        if (TextUtils.isEmpty(r6.o()) == true) goto L29;
        if (TextUtils.isEmpty(r6.o()) == true) goto L4;
        if (TextUtils.isEmpty(r2.getModulerVer()) == true) goto L4;
        String r10 = r6.o();     // Catch: Exception -> L35
        if (r10 != null) goto L26;
        r10 = "0";
    L26:
        Integer r12 = Integer.valueOf(r10);     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r12, "valueOf(localStorageGameInfo.getVersion() ?: \"0\")");     // Catch: Exception -> L35
        int r13 = r12.intValue();     // Catch: Exception -> L35
        Integer r14 = Integer.valueOf(r2.getModulerVer());     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r14, "valueOf(it.modulerVer)");     // Catch: Exception -> L35
        if (r13 >= r14.intValue()) goto L4;
    L29:
        if (r2.isUnityGame() == false) goto L4;
        if (Intrinsics.c(r11, r2.gid) == false) goto L32;
        List<com.yy.game.main.moudle.gameinfo.data.a> r3 = this.t;     // Catch: Exception -> L35
        String r15 = r2.gid;     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r15, "it.gid");     // Catch: Exception -> L35
        r3.add(new com.yy.game.main.moudle.gameinfo.data.a(r15, true));     // Catch: Exception -> L35
        goto L4
    L32:
        List<com.yy.game.main.moudle.gameinfo.data.a> r16 = this.t;     // Catch: Exception -> L35
        String r17 = r2.gid;     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r17, "it.gid");     // Catch: Exception -> L35
        r16.add(new com.yy.game.main.moudle.gameinfo.data.a(r17, false, 2, null));     // Catch: Exception -> L35
    L14:
        r9 = "not found";
        goto L15
    L9:
        r8 = false;
    L35:
        e = move-exception;
        e.printStackTrace();
        goto L4
    L37:
        Tc();
        if ((!this.t.isEmpty()) == false) goto L40;
        this.o.setVisibility(0);
    L41:
        this.r.setData(this.t);
        this.i.setText(x0.l(R.string.tips_not_download_game_count, new Object[]{Integer.valueOf(this.t.size())}));
        return;
    L40:
        this.o.setVisibility(8);
        goto L41
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setBackgroundToNull();
    }
}
