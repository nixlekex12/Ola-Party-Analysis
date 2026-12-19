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
public final class MultiVideoRoomViewHolder extends com.yy.hiyo.gamelist.home.adapter.item.b<RoomCategoryItemData> {

    @NotNull
    public static final a o = null;

    @NotNull
    private static final kotlin.j<Integer> p = null;

    @NotNull
    private static final kotlin.j<Integer> q = null;

    @NotNull
    private final RecycleImageView f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private final RecycleImageView i;

    @NotNull
    private final RecycleImageView j;

    @NotNull
    private final RecycleImageView k;

    @NotNull
    private final RecycleImageView l;

    @NotNull
    private final TextView m;

    @NotNull
    private ImageView n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return ((Number) MultiVideoRoomViewHolder.I().getValue()).intValue();
        }

        public final int b() {
            return ((Number) MultiVideoRoomViewHolder.J().getValue()).intValue();
        }
    }

    static {
        o = new a(null);
        p = kotlin.k.b(MultiVideoRoomViewHolder$Companion$FULL_SIZE$2.INSTANCE);
        q = kotlin.k.b(MultiVideoRoomViewHolder$Companion$PART_SIZE$2.INSTANCE);
    }

    public MultiVideoRoomViewHolder(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.ivAvatarFull);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById<Re…eView>(R.id.ivAvatarFull)");
        this.f = (RecycleImageView) r0;
        View r1 = r3.findViewById(R.id.ivAvatarLeft);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById<Re…eView>(R.id.ivAvatarLeft)");
        this.g = (RecycleImageView) r1;
        View r2 = r3.findViewById(R.id.ivAvatarRight);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById<Re…View>(R.id.ivAvatarRight)");
        this.h = (RecycleImageView) r2;
        View r4 = r3.findViewById(R.id.ivAvatarOne);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById<Re…geView>(R.id.ivAvatarOne)");
        this.i = (RecycleImageView) r4;
        View r5 = r3.findViewById(R.id.ivAvatarTwo);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById<Re…geView>(R.id.ivAvatarTwo)");
        this.j = (RecycleImageView) r5;
        View r6 = r3.findViewById(R.id.ivAvatarThree);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById<Re…View>(R.id.ivAvatarThree)");
        this.k = (RecycleImageView) r6;
        View r7 = r3.findViewById(R.id.ivAvatarFour);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById<Re…eView>(R.id.ivAvatarFour)");
        this.l = (RecycleImageView) r7;
        View r8 = r3.findViewById(R.id.tvItemName);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById<TextView>(R.id.tvItemName)");
        this.m = (TextView) r8;
        View r9 = r3.findViewById(R.id.ivItemFlag);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.ivItemFlag)");
        this.n = (ImageView) r9;
        com.yy.weight.press.d.d(r3, true);
    }

    public static final /* synthetic */ kotlin.j I() {
        return p;
    }

    public static final /* synthetic */ kotlin.j J() {
        return q;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        K((RoomCategoryItemData) r1);
    }

    protected void K(@NotNull RoomCategoryItemData r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.A(r11);
        this.m.setText(r11.name);
        int r0 = com.yy.appbase.ui.utils.b.a(r11.getOwnerSex());
        List<String> r1 = r11.avatarList;
        if (r1 == null) goto L5;
        int r2 = r1.size();
    L7:
        if (r2 == 0) goto L56;
        String r4 = null;
        if (r2 != 1) goto L11;
        StringBuilder r3 = new StringBuilder();
        List<String> r12 = r11.avatarList;
        if (r12 == null) goto L55;
        r4 = (String) kotlin.collections.r.h0(r12);
    L55:
        r3.append(r4);
    L57:
        a r13 = o;
        r3.append(x1.v(r13.a(), r13.a(), true));
        com.yy.base.imageloader.g.R(this.f, r3.toString(), r0);
        com.yy.weight.extensions.k.Y(this.f);
        com.yy.weight.extensions.k.J(this.g);
        com.yy.weight.extensions.k.J(this.h);
        com.yy.weight.extensions.k.J(this.i);
        com.yy.weight.extensions.k.J(this.j);
        com.yy.weight.extensions.k.J(this.k);
        com.yy.weight.extensions.k.J(this.l);
        com.yy.weight.extensions.k.J(this.n);
        return;
    L11:
        if (r2 != 2) goto L13;
        RecycleImageView r5 = this.g;
        StringBuilder r6 = new StringBuilder();
        List<String> r7 = r11.avatarList;
        if (r7 == null) goto L46;
        String r8 = (String) kotlin.collections.r.h0(r7);
    L47:
        r6.append(r8);
        a r9 = o;
        r6.append(x1.v(r9.b(), r9.a(), true));
        com.yy.base.imageloader.g.R(r5, r6.toString(), r0);
        RecycleImageView r10 = this.h;
        StringBuilder r14 = new StringBuilder();
        List<String> r15 = r11.avatarList;
        if (r15 == null) goto L50;
        r4 = r15.get(1);
    L50:
        r14.append(r4);
        r14.append(x1.v(r9.b(), r9.a(), true));
        com.yy.base.imageloader.g.R(r10, r14.toString(), r0);
        com.yy.weight.extensions.k.J(this.f);
        com.yy.weight.extensions.k.Y(this.g);
        com.yy.weight.extensions.k.Y(this.h);
        com.yy.weight.extensions.k.J(this.i);
        com.yy.weight.extensions.k.J(this.j);
        com.yy.weight.extensions.k.J(this.k);
        com.yy.weight.extensions.k.J(this.l);
    L51:
        com.yy.weight.extensions.k.Y(this.n);
        return;
    L46:
        r8 = null;
        goto L47
    L13:
        if (r2 == 3) goto L30;
        RecycleImageView r16 = this.i;
        StringBuilder r17 = new StringBuilder();
        List<String> r18 = r11.avatarList;
        if (r18 == null) goto L17;
        String r19 = r18.get(0);
    L18:
        r17.append(r19);
        a r20 = o;
        r17.append(x1.v(r20.b(), r20.b(), true));
        com.yy.base.imageloader.g.R(r16, r17.toString(), r0);
        RecycleImageView r21 = this.j;
        StringBuilder r22 = new StringBuilder();
        List<String> r23 = r11.avatarList;
        if (r23 == null) goto L21;
        String r24 = r23.get(1);
    L22:
        r22.append(r24);
        r22.append(x1.v(r20.b(), r20.b(), true));
        com.yy.base.imageloader.g.R(r21, r22.toString(), r0);
        RecycleImageView r25 = this.k;
        StringBuilder r26 = new StringBuilder();
        List<String> r27 = r11.avatarList;
        if (r27 == null) goto L25;
        String r28 = r27.get(2);
    L26:
        r26.append(r28);
        r26.append(x1.v(r20.b(), r20.b(), true));
        com.yy.base.imageloader.g.R(r25, r26.toString(), r0);
        RecycleImageView r29 = this.l;
        StringBuilder r30 = new StringBuilder();
        List<String> r110 = r11.avatarList;
        if (r110 == null) goto L29;
        r4 = r110.get(3);
    L29:
        r30.append(r4);
        r30.append(x1.v(r20.b(), r20.b(), true));
        com.yy.base.imageloader.g.R(r29, r30.toString(), r0);
        com.yy.weight.extensions.k.J(this.f);
        com.yy.weight.extensions.k.J(this.g);
        com.yy.weight.extensions.k.J(this.h);
        com.yy.weight.extensions.k.Y(this.i);
        com.yy.weight.extensions.k.Y(this.j);
        com.yy.weight.extensions.k.Y(this.k);
    L42:
        com.yy.weight.extensions.k.Y(this.l);
        goto L51
    L25:
        r28 = null;
        goto L26
    L21:
        r24 = null;
        goto L22
    L17:
        r19 = null;
        goto L18
    L30:
        RecycleImageView r31 = this.g;
        StringBuilder r32 = new StringBuilder();
        List<String> r33 = r11.avatarList;
        if (r33 == null) goto L33;
        String r34 = (String) kotlin.collections.r.h0(r33);
    L34:
        r32.append(r34);
        a r35 = o;
        r32.append(x1.v(r35.b(), r35.a(), true));
        com.yy.base.imageloader.g.R(r31, r32.toString(), r0);
        RecycleImageView r36 = this.j;
        StringBuilder r37 = new StringBuilder();
        List<String> r38 = r11.avatarList;
        if (r38 == null) goto L37;
        String r39 = r38.get(1);
    L38:
        r37.append(r39);
        r37.append(x1.v(r35.b(), r35.b(), true));
        com.yy.base.imageloader.g.R(r36, r37.toString(), r0);
        RecycleImageView r40 = this.l;
        StringBuilder r41 = new StringBuilder();
        List<String> r111 = r11.avatarList;
        if (r111 == null) goto L41;
        r4 = r111.get(2);
    L41:
        r41.append(r4);
        r41.append(x1.v(r35.b(), r35.b(), true));
        com.yy.base.imageloader.g.R(r40, r41.toString(), r0);
        com.yy.weight.extensions.k.J(this.f);
        com.yy.weight.extensions.k.Y(this.g);
        com.yy.weight.extensions.k.J(this.h);
        com.yy.weight.extensions.k.J(this.i);
        com.yy.weight.extensions.k.Y(this.j);
        com.yy.weight.extensions.k.J(this.k);
        goto L42
    L37:
        r39 = null;
        goto L38
    L33:
        r34 = null;
        goto L34
    L56:
        r3 = new StringBuilder();
        r3.append(r11.avatar);
        goto L57
    L5:
        r2 = 0;
        goto L7
    }
}
