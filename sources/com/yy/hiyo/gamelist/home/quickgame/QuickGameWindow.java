package com.yy.hiyo.gamelist.home.quickgame;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public final class QuickGameWindow extends DefaultWindow {

    @NotNull
    private a a;
    private RecyclerView b;

    @Nullable
    private com.yy.hiyo.gamelist.home.quickgame.b c;

    @Nullable
    private RecycleImageView d;

    @Nullable
    private YYEditText f;

    @Nullable
    private YYTextView g;

    @Nullable
    private CommonStatusLayout h;

    public interface a extends g0 {
        void bO(@NotNull String r1);

        void onBack();
    }

    public static final class b implements TextView.OnEditorActionListener {
        final /* synthetic */ QuickGameWindow a;

        b(QuickGameWindow r1) {
            this.a = r1;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(@Nullable TextView r1, int r2, @Nullable KeyEvent r3) {
            if (r2 != 0) goto L4;
        L7:
            YYEditText r4 = QuickGameWindow.xc(this.a);
            Editable r5 = null;
            if (r4 == null) goto L10;
            Editable r6 = r4.getText();
        L12:
            if (p1.G(String.valueOf(r6)) == false) goto L19;
            a r7 = this.a.getCallBacks();
            YYEditText r8 = QuickGameWindow.xc(this.a);
            if (r8 == null) goto L16;
            r5 = r8.getText();
        L16:
            r7.bO(String.valueOf(r5));
            return true;
        L19:
            return true;
        L10:
            r6 = null;
            goto L12
        L4:
            if (r2 == 3) goto L7;
            return false;
        }
    }

    public QuickGameWindow(@Nullable Context r2, @NotNull a r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "callBacks");
        super(r2, r3, r4);
        this.a = r3;
        initView();
    }

    private static final void Ac(QuickGameWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYEditText r3 = r1.f;
        Editable r0 = null;
        if (r3 == null) goto L5;
        Editable r4 = r3.getText();
    L7:
        if (p1.G(String.valueOf(r4)) == false) goto L13;
        a r5 = r1.a;
        YYEditText r6 = r1.f;
        if (r6 == null) goto L11;
        r0 = r6.getText();
    L11:
        r5.bO(String.valueOf(r0));
        return;
    L13:
        return;
    L5:
        r4 = null;
        goto L7
    }

    private static final void Bc(QuickGameWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    public static /* synthetic */ void uc(QuickGameWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void wc(QuickGameWindow r0, View r1) {
        Bc(r0, r1);
    }

    public static final /* synthetic */ YYEditText xc(QuickGameWindow r0) {
        return r0.f;
    }

    public final void Cc(@NotNull List<GameInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        com.yy.hiyo.gamelist.home.quickgame.b r0 = this.c;
        if (r0 == null) goto L6;
        r0.w(r2);
        return;
    }

    @NotNull
    public final a getCallBacks() {
        return this.a;
    }

    public final void hideNoData() {
        CommonStatusLayout r0 = this.h;
        if (r0 == null) goto L6;
        r0.hideNoData();
        return;
    }

    public final void initView() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.quick_game_layout, getBaseLayer(), true);
        View r1 = r0.findViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(r1, "viewGroup.findViewById(R.id.rv_list)");
        RecyclerView r2 = (RecyclerView) r1;
        this.b = r2;
        RecyclerView r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("mRecyclerView");
        r2 = null;
    L5:
        r2.setItemAnimator(null);
        RecyclerView r4 = this.b;
        if (r4 != null) goto L8;
        Intrinsics.x("mRecyclerView");
        r4 = null;
    L8:
        r4.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.d = (RecycleImageView) r0.findViewById(R.id.img_back);
        this.f = (YYEditText) r0.findViewById(R.id.ed_serch);
        this.g = (YYTextView) r0.findViewById(R.id.tv_serch);
        this.c = new com.yy.hiyo.gamelist.home.quickgame.b();
        RecyclerView r5 = this.b;
        if (r5 != null) goto L11;
        Intrinsics.x("mRecyclerView");
    L12:
        r3.setAdapter(this.c);
        YYTextView r6 = this.g;
        if (r6 == null) goto L15;
        r6.setOnClickListener(new d(this));
    L15:
        YYEditText r7 = this.f;
        if (r7 == null) goto L18;
        r7.setOnEditorActionListener(new b(this));
    L18:
        RecycleImageView r8 = this.d;
        if (r8 == null) goto L21;
        r8.setOnClickListener(new e(this));
    L21:
        this.h = (CommonStatusLayout) findViewById(R.id.ly_status);
        return;
    L11:
        r3 = r5;
        goto L12
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        String r0 = d1.p("key_quick_game_search", "");
        super.onAttach();
        YYEditText r1 = this.f;
        if (r1 == null) goto L5;
        r1.setText(r0);
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, "game");
        if (r0.length() <= 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        this.a.bO(r0);
        return;
    L12:
        return;
    L8:
        r2 = false;
        goto L9
    }

    public final void setCallBacks(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void setOnItemClick(@NotNull com.yy.hiyo.gamelist.home.quickgame.b.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        com.yy.hiyo.gamelist.home.quickgame.b r0 = this.c;
        if (r0 == null) goto L7;
        r0.v(r2);
        return;
    }

    public final void showNoData() {
        CommonStatusLayout r0 = this.h;
        if (r0 == null) goto L6;
        r0.showNoData(0, x0.k(R.string.no_result), null);
        return;
    }
}
