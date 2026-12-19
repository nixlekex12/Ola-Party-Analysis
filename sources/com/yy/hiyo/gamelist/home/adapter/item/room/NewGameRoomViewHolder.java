package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class NewGameRoomViewHolder extends com.yy.hiyo.gamelist.home.adapter.item.b<RoomCategoryItemData> {

    @NotNull
    public static final a p = null;

    @NotNull
    private static final kotlin.j<Integer> q = null;

    @NotNull
    private static final kotlin.j<Integer> r = null;

    @NotNull
    private static final kotlin.j<Integer> s = null;

    @NotNull
    private final View f;

    @NotNull
    private final ImageView g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final TextView i;

    @NotNull
    private final TextView j;

    @NotNull
    private final RecycleImageView k;

    @NotNull
    private final RecycleImageView l;

    @NotNull
    private final RecycleImageView m;

    @NotNull
    private final RecycleImageView n;

    @NotNull
    private final List<RecycleImageView> o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return ((Number) NewGameRoomViewHolder.I().getValue()).intValue();
        }

        public final int b() {
            return ((Number) NewGameRoomViewHolder.J().getValue()).intValue();
        }

        public final int c() {
            return ((Number) NewGameRoomViewHolder.K().getValue()).intValue();
        }
    }

    static {
        p = new a(null);
        q = kotlin.k.b(NewGameRoomViewHolder$Companion$GAME_WIDTH$2.INSTANCE);
        r = kotlin.k.b(NewGameRoomViewHolder$Companion$GAME_HEIGHT$2.INSTANCE);
        s = kotlin.k.b(NewGameRoomViewHolder$Companion$AVATAR_SIZE$2.INSTANCE);
    }

    public NewGameRoomViewHolder(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8);
        View r0 = r8.findViewById(R.id.clRoot);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById<Re…leImageView>(R.id.clRoot)");
        this.f = r0;
        View r1 = r8.findViewById(R.id.ivMark);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById<Re…leImageView>(R.id.ivMark)");
        ImageView r2 = (ImageView) r1;
        this.g = r2;
        View r3 = r8.findViewById(R.id.ivItemCover);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById<Re…geView>(R.id.ivItemCover)");
        this.h = (RecycleImageView) r3;
        View r4 = r8.findViewById(R.id.tvItemName);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById<TextView>(R.id.tvItemName)");
        this.i = (TextView) r4;
        View r5 = r8.findViewById(R.id.tvItemOnline);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById<TextView>(R.id.tvItemOnline)");
        this.j = (TextView) r5;
        View r6 = r8.findViewById(R.id.ivAvatarOne);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById<Re…geView>(R.id.ivAvatarOne)");
        RecycleImageView r7 = (RecycleImageView) r6;
        this.k = r7;
        View r9 = r8.findViewById(R.id.ivAvatarTwo);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById<Re…geView>(R.id.ivAvatarTwo)");
        RecycleImageView r10 = (RecycleImageView) r9;
        this.l = r10;
        View r11 = r8.findViewById(R.id.ivAvatarThree);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById<Re…View>(R.id.ivAvatarThree)");
        RecycleImageView r12 = (RecycleImageView) r11;
        this.m = r12;
        View r13 = r8.findViewById(R.id.ivAvatarFour);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById<Re…eView>(R.id.ivAvatarFour)");
        RecycleImageView r14 = (RecycleImageView) r13;
        this.n = r14;
        this.o = kotlin.collections.r.p(new RecycleImageView[]{r7, r10, r12, r14});
        com.yy.weight.press.d.d(r8, true);
        r2.setVisibility(0);
    }

    public static final /* synthetic */ kotlin.j I() {
        return s;
    }

    public static final /* synthetic */ kotlin.j J() {
        return r;
    }

    public static final /* synthetic */ kotlin.j K() {
        return q;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        L((RoomCategoryItemData) r1);
    }

    protected void L(@NotNull RoomCategoryItemData r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.A(r9);
        StringBuilder r0 = new StringBuilder();
        r0.append(r9.avatar);
        a r1 = p;
        r0.append(x1.v(r1.c(), r1.b(), true));
        com.yy.base.imageloader.g.R(this.h, r0.toString(), R.drawable.bg_game_default);
        com.yy.weight.extensions.k.H(this.j);
        this.j.setText(r9.getOnSeatNum() + " / " + r9.getAllSeatNum());
        this.i.setText(r9.name);
        List<String> r2 = r9.avatarList;
        int r3 = 0;
        if (r2 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        if (r4 == false) goto L11;
        r2 = kotlin.collections.r.m();
    L11:
        int r10 = com.yy.appbase.ui.utils.b.a(r9.getOwnerSex());
        int r5 = this.o.size();
    L12:
        if (r3 >= r5) goto L18;
        if (r3 >= r2.size()) goto L16;
        com.yy.weight.extensions.k.Y(this.o.get(r3));
        RecycleImageView r6 = this.o.get(r3);
        StringBuilder r7 = new StringBuilder();
        r7.append(r2.get(r3));
        a r8 = p;
        r7.append(x1.v(r8.a(), r8.a(), true));
        com.yy.base.imageloader.g.R(r6, r7.toString(), r10);
    L17:
        r3 = r3 + 1;
        goto L12
    L16:
        com.yy.weight.extensions.k.E(this.o.get(r3));
        goto L17
    L18:
        return;
    L5:
        if (r2.isEmpty() == true) goto L8;
        r4 = false;
        goto L9
    }
}
