package com.yy.hiyo.gamelist.home.quickgame;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends RecyclerView.Adapter<C1918b> {

    @Nullable
    private a i;

    @NotNull
    private final ArrayList<GameInfo> j;

    public interface a {
        void f7(@NotNull GameInfo r1);
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.quickgame.b$b, reason: collision with other inner class name */
    public static final class C1918b extends RecyclerView.a0 {

        @NotNull
        private final YYTextView b;

        @NotNull
        private final YYTextView c;

        @NotNull
        private final YYTextView d;

        @NotNull
        private final GameDownloadingView f;

        public C1918b(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            View r0 = r3.findViewById(R.id.tv_game_name);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tv_game_name)");
            this.b = (YYTextView) r0;
            View r1 = r3.findViewById(R.id.tv_game_Id);
            Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_game_Id)");
            this.c = (YYTextView) r1;
            View r2 = r3.findViewById(R.id.tv_game_version);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_game_version)");
            this.d = (YYTextView) r2;
            View r4 = r3.findViewById(R.id.game_download_view);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.game_download_view)");
            GameDownloadingView r5 = (GameDownloadingView) r4;
            this.f = r5;
            r5.setType(2);
            r5.setMarkBackground(-1291845632);
        }

        @NotNull
        public final GameDownloadingView s() {
            return this.f;
        }

        @NotNull
        public final YYTextView t() {
            return this.c;
        }

        @NotNull
        public final YYTextView u() {
            return this.b;
        }

        @NotNull
        public final YYTextView v() {
            return this.d;
        }
    }

    public b() {
        this.j = new ArrayList();
    }

    public static /* synthetic */ void r(b r0, GameInfo r1, View r2) {
        t(r0, r1, r2);
    }

    private static final void t(b r0, GameInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        a r3 = r0.i;
        if (r3 == null) goto L6;
        r3.f7(r1);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        s((C1918b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    public void s(@NotNull C1918b r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "holder");
        GameInfo r6 = this.j.get(r5);
        Intrinsics.checkNotNullExpressionValue(r6, "mDataList[position]");
        final GameInfo r7 = r6;
        r4.s().setGameInfo(r7);
        r4.u().setText(r7.getGname());
        r4.t().setText(r7.gid);
        r4.v().setText(p1.o("Ver." + r7.getModulerVer(), new Object[0]));
        r4.itemView.setOnClickListener(new com.yy.hiyo.gamelist.home.quickgame.a(this, r7));
    }

    @NotNull
    public C1918b u(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.layout_quickgame_item, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        return new C1918b(r5);
    }

    public final void v(@Nullable a r1) {
        this.i = r1;
    }

    public final void w(@Nullable List<GameInfo> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.j.clear();
        this.j.addAll(r2);
        notifyDataSetChanged();
    }
}
