package com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.BaseRoomGameData;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundConerImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends YYLinearLayout {

    @NotNull
    private final g a;

    @Nullable
    private me.drakeet.multitype.f b;

    @Nullable
    private me.drakeet.multitype.f c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.a$a, reason: collision with other inner class name */
    public final class C1366a extends me.drakeet.multitype.d<com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.c, b> {
        final /* synthetic */ a b;

        public C1366a(a r1) {
            this.b = r1;
        }

        @Override // me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.c r2) {
            k((b) r1, r2);
        }

        @Override // me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return l(r1, r2);
        }

        protected void k(@NotNull b r2, @NotNull com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.c r3) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            Intrinsics.checkNotNullParameter(r3, "p1");
            r2.s().U(r3);
        }

        @NotNull
        protected b l(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            a r7 = this.b;
            a r1 = this.b;
            Context r2 = r1.getContext();
            Intrinsics.checkNotNullExpressionValue(r2, "context");
            c r0 = new c(r1, r2);
            Context r3 = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(r3, "context");
            return new b(r7, r0, r3);
        }
    }

    public final class b extends RecyclerView.a0 {

        @NotNull
        private final c b;
        final /* synthetic */ a c;

        public b(@NotNull a r2, @NotNull c r3, Context r4) {
            Intrinsics.checkNotNullParameter(r3, "game");
            Intrinsics.checkNotNullParameter(r4, "context");
            this.c = r2;
            super(r3);
            this.b = r3;
        }

        @NotNull
        public final c s() {
            return this.b;
        }
    }

    public final class c extends YYRelativeLayout {

        @Nullable
        private RecycleImageView a;

        @Nullable
        private YYTextView b;

        @Nullable
        private com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.c c;
        final /* synthetic */ a d;

        /* JADX WARN: Type inference failed for: r7v1, types: [T, android.view.ViewGroup$MarginLayoutParams, android.widget.RelativeLayout$LayoutParams] */
        public c(@NotNull final a r6, Context r7) {
            Intrinsics.checkNotNullParameter(r7, "context");
            this.d = r6;
            super(r7);
            RoundConerImageView r0 = new RoundConerImageView(r7);
            r0.setRoundConerRadius(w0.d(6.0f));
            this.a = r0;
            addView(r0, new RelativeLayout.LayoutParams(w0.d(160.0f), w0.d(60.0f)));
            Ref$ObjectRef r1 = new Ref$ObjectRef();
            YYTextView r2 = new YYTextView(r7);
            ?? r8 = new RelativeLayout.LayoutParams(w0.d(95.0f), -2);
            r8.addRule(20);
            r8.addRule(10);
            r8.setMargins(w0.d(13.5f), w0.d(15.0f), 0, 0);
            r2.setTextColor(x0.b(R.color.white));
            r2.setTypeface(Typeface.DEFAULT_BOLD);
            r1.element = r8;
            this.b = r2;
            addView(r2, (ViewGroup.LayoutParams) r8);
            com.yy.weight.press.d.d(this, true);
            setOnClickListener(new com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.b(this, r6));
        }

        public static /* synthetic */ void S(c r0, a r1, View r2) {
            T(r0, r1, r2);
        }

        private static final void T(c r1, a r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "this$1");
            com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.c r4 = r1.c;
            GameInfo r5 = null;
            if (r4 == null) goto L7;
            BaseRoomGameData.b r6 = r4.a();
            if (r6 == null) goto L7;
            Object r7 = r6.a();
        L9:
            if ((r7 instanceof GameInfo) == false) goto L11;
            r5 = (GameInfo) r7;
        L11:
            if (r5 == null) goto L14;
            r2.getGameInterface().b(r5);
            return;
        L14:
            return;
        L7:
            r7 = null;
            goto L9
        }

        public final void U(@NotNull com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.c r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            this.c = r4;
            String r0 = null;
            if (r4 == null) goto L7;
            BaseRoomGameData.b r1 = r4.a();
            if (r1 == null) goto L7;
            Object r2 = r1.a();
        L9:
            if ((r2 instanceof GameInfo) == false) goto L11;
            GameInfo r3 = (GameInfo) r2;
        L12:
            com.yy.base.imageloader.g.Q(this.a, r4.a().b());
            YYTextView r5 = this.b;
            if (r5 == null) goto L19;
            if (r3 == null) goto L17;
            r0 = r3.getGname();
        L17:
            r5.setText(r0);
            return;
        L19:
            return;
        L11:
            r3 = null;
        L7:
            r2 = null;
            goto L9
        }

        @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
        public /* bridge */ /* synthetic */ String getWindowName() {
            return com.yy.base.memoryrecycle.views.e.b(this);
        }
    }

    public static final class d {
        private final boolean a;
        private final boolean b;

        public d(boolean r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        public final boolean a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof d) == true) goto L8;
            return false;
        L8:
            d r6 = (d) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L14;
            return false;
        L14:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = r2 * 31;
            boolean r4 = this.b;
            if (r4 == true) goto L10;
            r1 = r4;
        L10:
            return r3 + r1;
        }

        @NotNull
        public String toString() {
            return "PluginConfig(hasKtv=" + this.a + ", hasPickMe=" + this.b + ')';
        }
    }

    public static final class e extends RecyclerView.l {
        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.set(0, 0, w0.d(10.0f), 0);
        }
    }

    public a(@NotNull g r4, @NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r4, "gameInterface");
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.a = r4;
        setOrientation(1);
        if (r4.a() == false) goto L6;
        int r6 = w0.d(15.0f);
        setPadding(r6, 0, r6, 0);
        RecyclerView r7 = getRecycleView();
        this.b = r(r7);
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(-1, w0.d(60.0f));
        r0.setMargins(0, 0, 0, w0.d(18.0f));
        Unit r8 = Unit.a;
        addView(r7, r0);
        return;
    }

    private final RecyclerView getRecycleView() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        YYRecyclerView r0 = new YYRecyclerView(r1, "BaseGameContainer");
        LinearLayoutManager r2 = new LinearLayoutManager(getContext(), 0, false);
        r0.addItemDecoration(new e());
        r0.setLayoutManager(r2);
        return r0;
    }

    private final YYTextView getTextView() {
        YYTextView r0 = new YYTextView(getContext());
        r0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        r0.setTextSize(14.0f);
        r0.setTextColor(x0.b(R.color.black_333333));
        return r0;
    }

    private final me.drakeet.multitype.f r(RecyclerView r4) {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        r0.w(com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.c.class, new C1366a(this));
        r4.setAdapter(r0);
        return r0;
    }

    @NotNull
    public final g getGameInterface() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s(@NotNull List<BaseRoomGameData.b> r4) {
        Intrinsics.checkNotNullParameter(r4, "games");
        ArrayList r0 = new ArrayList(r.w(r4, 10));
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(new com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.c((BaseRoomGameData.b) r5.next()));
        goto L4
    L6:
        me.drakeet.multitype.f r6 = this.b;
        if (r6 == null) goto L10;
        r6.y(r0);
    L10:
        me.drakeet.multitype.f r7 = this.b;
        if (r7 == null) goto L15;
        r7.notifyDataSetChanged();
        return;
    }

    public final void u(@Nullable ChannelPermissionData r18, @NotNull d r19) {
        Intrinsics.checkNotNullParameter(r19, "pluginConfig");
        ArrayList r1 = new ArrayList();
        if (r18 == null) goto L17;
        if (r18.getChatPermission() == false) goto L8;
        String r10 = x0.k(R.string.room_type_chat);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string\n     …         .room_type_chat)");
        r1.add(new h(R.drawable.icon_party_chat, r10, 10));
    L8:
        if (r19.b() == false) goto L11;
        String r9 = x0.k(R.string.title_channel_plugin_type_pick_me);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string\n     …nnel_plugin_type_pick_me)");
        r1.add(new h(R.drawable.icon_party_date, r9, 13));
    L11:
        if (r19.a() == false) goto L13;
        String r5 = x0.k(R.string.new_page_room_type_ktv);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string\n     … .new_page_room_type_ktv)");
        r1.add(new h(R.drawable.icon_party_ktv, r5, 11));
    L13:
        String r3 = x0.k(R.string.short_tips_game);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string\n     …        .short_tips_game)");
        r1.add(new h(R.drawable.icon_party_game, r3, CrashConfig.DEFAULT_MAX_NO_OF_LINES));
        if (r18.getMultiVideoPermission() == false) goto L24;
        String r4 = x0.k(R.string.multi_video_main_page_title);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string\n     …ti_video_main_page_title)");
        h r2 = new h(R.drawable.icon_party_multi_video, r4, 15);
    L23:
        r1.add(r2);
    L24:
        me.drakeet.multitype.f r6 = this.c;
        if (r6 == null) goto L28;
        r6.y(r1);
    L28:
        me.drakeet.multitype.f r7 = this.c;
        if (r7 == null) goto L32;
        r7.notifyDataSetChanged();
        return;
    L32:
        return;
    L17:
        if (r19.b() == false) goto L20;
        String r11 = x0.k(R.string.title_channel_plugin_type_pick_me);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string\n     …nnel_plugin_type_pick_me)");
        r1.add(new h(R.drawable.icon_party_date, r11, 13));
    L20:
        if (r19.a() == false) goto L22;
        String r8 = x0.k(R.string.new_page_room_type_ktv);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string\n     … .new_page_room_type_ktv)");
        r1.add(new h(R.drawable.icon_party_ktv, r8, 11));
    L22:
        String r12 = x0.k(R.string.short_tips_game);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string\n     …        .short_tips_game)");
        r2 = new h(R.drawable.icon_party_game, r12, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        goto L23
    }
}
