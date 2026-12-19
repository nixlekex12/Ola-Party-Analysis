package com.yy.hiyo.channel.component.bottombar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.dd;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.proto.RoomPluginType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class AddVH extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.base.bean.e> {

    @NotNull
    public static final a m = null;
    private final int b;

    @NotNull
    private final com.yy.hiyo.channel.base.service.e0 c;

    @NotNull
    private YYTextView d;

    @NotNull
    private RecycleImageView f;

    @Nullable
    private RecycleImageView g;

    @NotNull
    private RecycleImageView h;

    @Nullable
    private RecycleImageView i;

    @Nullable
    private YYTextView j;

    @NotNull
    private YYTextView k;

    @NotNull
    private View l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.AddVH$a$a, reason: collision with other inner class name */
        public static final class C1259a extends BaseItemBinder<com.yy.hiyo.channel.base.bean.e, AddVH> {
            final /* synthetic */ int b;
            final /* synthetic */ com.yy.hiyo.channel.base.service.e0 c;

            C1259a(int r1, com.yy.hiyo.channel.base.service.e0 r2) {
                this.b = r1;
                this.c = r2;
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
            protected AddVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                int r0 = this.b;
                if (r0 != 1) goto L5;
            L8:
                int r1 = R.layout.item_bottom_add;
            L9:
                View r5 = r3.inflate(r1, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new AddVH(r5, this.b, this.c);
            L5:
                if (r0 == 15) goto L8;
                r1 = R.layout.item_bottom_add_v2;
                goto L9
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.base.bean.e, AddVH> a(@NotNull com.yy.hiyo.channel.base.service.e0 r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            return new C1259a(r3, r2);
        }
    }

    static {
        m = new a(null);
    }

    public AddVH(@NotNull View r2, int r3, @NotNull com.yy.hiyo.channel.base.service.e0 r4) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r4, "channel");
        super(r2);
        this.b = r3;
        this.c = r4;
        View r5 = r2.findViewById(R.id.itemTv);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.itemTv)");
        this.d = (YYTextView) r5;
        View r6 = r2.findViewById(R.id.itemIv);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.itemIv)");
        this.f = (RecycleImageView) r6;
        this.g = (RecycleImageView) r2.findViewById(R.id.itemCloseIv);
        View r7 = r2.findViewById(R.id.itemRed);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.itemRed)");
        this.h = (RecycleImageView) r7;
        this.i = (RecycleImageView) r2.findViewById(R.id.itemRedIcon);
        this.j = (YYTextView) r2.findViewById(R.id.itemEndTipsTv);
        View r8 = r2.findViewById(R.id.tvRedCount);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tvRedCount)");
        this.k = (YYTextView) r8;
        View r9 = r2.findViewById(R.id.itemBg);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.itemBg)");
        this.l = r9;
    }

    @NotNull
    public final com.yy.hiyo.channel.base.service.e0 s() {
        return this.c;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.base.bean.e r1) {
        w(r1);
    }

    @NotNull
    public final View t() {
        return this.l;
    }

    @NotNull
    public final RecycleImageView u() {
        return this.f;
    }

    public final int v() {
        return this.b;
    }

    public void w(@NotNull final com.yy.hiyo.channel.base.bean.e r15) {
        Intrinsics.checkNotNullParameter(r15, "bottomItemBean");
        super.setData(getData());
        String r0 = r15.e();
        this.d.setText(r15.o());
        this.d.setTextColor(r15.p());
        boolean r4 = false;
        if (r15.f() != ToolsID.AUDIO_PK) goto L17;
        dd r1 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r1 == null) goto L7;
        boolean r2 = r1.d();
    L8:
        RecycleImageView r3 = this.i;
        if (r3 == null) goto L20;
        if (r2 == false) goto L15;
        if (r3.getVisibility() == 0) goto L20;
        r3.setVisibility(0);
        goto L20
    L15:
        if (r3.getVisibility() == 8) goto L20;
        r3.setVisibility(8);
    L20:
        RecycleImageView r5 = this.g;
        String r6 = null;
        if (r5 == null) goto L31;
        Object r7 = r15.b().get("key_play_tool_playing");
        if ((r7 instanceof Integer) == false) goto L25;
        Integer r8 = (Integer) r7;
    L26:
        if (r8 == null) goto L28;
        int r9 = r8.intValue();
    L29:
        r5.setImageResource(r9);
        goto L31
    L28:
        r9 = -1;
        goto L29
    L25:
        r8 = null;
    L31:
        if (r15.h() <= 0) goto L38;
        YYTextView r10 = this.k;
        if (r15.h() <= 99) goto L35;
        String r11 = "99+";
    L36:
        r10.setText(r11);
        com.yy.weight.extensions.k.Y(this.k);
        View r12 = this.h;
    L37:
        com.yy.weight.extensions.k.E(r12);
        RecycleImageView r13 = this.h;
        if (r15.g() == false) goto L55;
        if (r13.getVisibility() == 0) goto L57;
        r13.setVisibility(0);
    L57:
        com.yy.weight.extensions.k.k(this.itemView, 0, new AddVH$setData$1$2(r15, this), 1, null);
        if (r0 != null) goto L60;
    L61:
        r4 = true;
    L62:
        if (r4 == false) goto L64;
        this.f.setImageDrawable(null);
        this.f.setImageResource(r15.d());
    L66:
        if (CommonExtensionsKt.k(r15.i()) == true) goto L68;
    L72:
        YYTextView r14 = this.j;
        if (r14 == null) goto L76;
        com.yy.weight.extensions.k.E(r14);
    L76:
        if (r15.l() != RoomPluginType.RPT_CLOUDGAMING.getValue()) goto L96;
        com.yy.yylite.commonbase.hiido.a r16 = com.yy.yylite.commonbase.hiido.a.o().d("60133303").p("function_id", "Cloud_game_entrance_show").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        int r17 = this.b;
        if (r17 != 14) goto L80;
        String r18 = "1";
    L86:
        com.yy.yylite.commonbase.hiido.a r19 = r16.p("scence", r18).p("roomid", this.c.e());
        String r20 = r15.c();
        if (r20 != null) goto L94;
        Object r110 = r15.b().get("key_play_tools_url");
        if ((r110 instanceof String) == false) goto L91;
        r6 = (String) r110;
    L91:
        if (r6 != null) goto L93;
        r20 = "";
        goto L94
    L93:
        r20 = r6;
    L94:
        com.yy.yylite.commonbase.hiido.i.O(r19.p("game_type", r20));
        return;
    L80:
        if (r17 != 1) goto L82;
    L85:
        r18 = "3";
        goto L86
    L82:
        if (r17 == 15) goto L85;
        r18 = "2";
        goto L86
    L96:
        return;
    L68:
        if (r15.j() == (-1)) goto L72;
        YYTextView r21 = this.j;
        if (r21 == null) goto L76;
        com.yy.weight.extensions.k.Y(r21);
        r21.setText(r15.i());
        r21.setTextColor(r15.k());
        r21.setBackgroundResource(r15.j());
        goto L76
    L64:
        com.yy.base.imageloader.g.R(this.f, r0 + x1.s(75), r15.d());
        goto L66
    L60:
        if (kotlin.text.h.C(r0) == false) goto L62;
    L55:
        if (r13.getVisibility() == 8) goto L57;
        r13.setVisibility(8);
        goto L57
    L35:
        r11 = String.valueOf(r15.h());
        goto L36
    L38:
        RecycleImageView r22 = this.h;
        if (r15.g() == false) goto L41;
    L44:
        boolean r23 = true;
    L45:
        if (r23 == false) goto L47;
        int r24 = 0;
    L48:
        r22.setVisibility(r24);
        r12 = this.k;
        goto L37
    L47:
        r24 = 8;
        goto L48
    L41:
        if (r15.h() == 0) goto L44;
        r23 = false;
        goto L45
    L7:
        r2 = false;
        goto L8
    L17:
        RecycleImageView r25 = this.i;
        if (r25 == null) goto L20;
        com.yy.weight.extensions.k.E(r25);
        goto L20
    }
}
