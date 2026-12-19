package com.yy.hiyo.teamup.list.viewholder;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.cc;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.webservice.WebEnvSettings;
import common.ESex;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.teamupmatch.GameFieldValue;
import net.ihago.room.srv.teamupmatch.GangUpPlayer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class p extends BaseItemBinder.ViewHolder<GangUpPlayer> {

    @NotNull
    public static final a t = null;

    @NotNull
    private final YYImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final View f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final View h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final View j;

    @NotNull
    private final View k;

    @NotNull
    private final RecycleImageView l;

    @NotNull
    private final YYTextView m;

    @NotNull
    private final List<YYTextView> n;

    @NotNull
    private final List<YYTextView> o;

    @NotNull
    private final List<View> p;

    @NotNull
    private final View q;

    @NotNull
    private final YYLinearLayout r;

    @NotNull
    private final List<YYTextView> s;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.viewholder.p$a$a, reason: collision with other inner class name */
        public static final class C2360a extends BaseItemBinder<GangUpPlayer, p> {
            C2360a() {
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
            protected p q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.teamup_item_master_card, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…ster_card, parent, false)");
                return new p(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<GangUpPlayer, p> a() {
            return new C2360a();
        }
    }

    static {
        t = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p(@NotNull View r9) {
        Intrinsics.checkNotNullParameter(r9, "itemView");
        super(r9);
        View r0 = r9.findViewById(R.id.master_card_avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.master_card_avatar)");
        this.b = (YYImageView) r0;
        View r1 = r9.findViewById(R.id.master_card_nick);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.master_card_nick)");
        this.c = (YYTextView) r1;
        View r2 = r9.findViewById(R.id.master_card_gender);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.master_card_gender)");
        this.d = (YYTextView) r2;
        View r3 = r9.findViewById(R.id.master_card_announcement_quote);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.…_card_announcement_quote)");
        this.f = r3;
        View r4 = r9.findViewById(R.id.master_card_announcement);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.…master_card_announcement)");
        this.g = (YYTextView) r4;
        View r5 = r9.findViewById(R.id.master_card_online);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.master_card_online)");
        this.h = r5;
        View r6 = r9.findViewById(R.id.master_card_online_tv);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.master_card_online_tv)");
        this.i = (YYTextView) r6;
        View r7 = r9.findViewById(R.id.master_card_split);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.master_card_split)");
        this.j = r7;
        View r8 = r9.findViewById(R.id.master_card_team_up_btn);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.….master_card_team_up_btn)");
        this.k = r8;
        View r10 = r9.findViewById(R.id.master_card_game_icon);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.master_card_game_icon)");
        this.l = (RecycleImageView) r10;
        View r11 = r9.findViewById(R.id.master_card_achievement);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.….master_card_achievement)");
        this.m = (YYTextView) r11;
        View r12 = r9.findViewById(R.id.master_card_achievement_1);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.…aster_card_achievement_1)");
        View r13 = r9.findViewById(R.id.master_card_achievement_2);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.…aster_card_achievement_2)");
        View r14 = r9.findViewById(R.id.master_card_achievement_3);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.…aster_card_achievement_3)");
        this.n = kotlin.collections.r.p(new YYTextView[]{r12, r13, r14});
        View r15 = r9.findViewById(R.id.master_card_achievement_data_1);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.…_card_achievement_data_1)");
        View r16 = r9.findViewById(R.id.master_card_achievement_data_2);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.…_card_achievement_data_2)");
        View r17 = r9.findViewById(R.id.master_card_achievement_data_3);
        Intrinsics.checkNotNullExpressionValue(r17, "itemView.findViewById(R.…_card_achievement_data_3)");
        this.o = kotlin.collections.r.p(new YYTextView[]{r15, r16, r17});
        View r18 = r9.findViewById(R.id.master_card_decorate_1);
        Intrinsics.checkNotNullExpressionValue(r18, "itemView.findViewById(R.id.master_card_decorate_1)");
        View r19 = r9.findViewById(R.id.master_card_decorate_2);
        Intrinsics.checkNotNullExpressionValue(r19, "itemView.findViewById(R.id.master_card_decorate_2)");
        View r20 = r9.findViewById(R.id.master_card_decorate_3);
        Intrinsics.checkNotNullExpressionValue(r20, "itemView.findViewById(R.id.master_card_decorate_3)");
        this.p = kotlin.collections.r.p(new View[]{r18, r19, r20});
        View r21 = r9.findViewById(R.id.master_card_split_3);
        Intrinsics.checkNotNullExpressionValue(r21, "itemView.findViewById(R.id.master_card_split_3)");
        this.q = r21;
        View r22 = r9.findViewById(R.id.master_card_extra_info);
        Intrinsics.checkNotNullExpressionValue(r22, "itemView.findViewById(R.id.master_card_extra_info)");
        this.r = (YYLinearLayout) r22;
        this.s = new ArrayList();
        r9.setOnClickListener(new n(this));
        r8.setOnClickListener(new o(this));
    }

    public static /* synthetic */ void s(p r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void t(p r0, View r1) {
        u(r0, r1);
    }

    private static final void u(p r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        GangUpPlayer r7 = r5.getData();
        if (r7 != null) goto L5;
        return;
    L5:
        h0 r0 = (h0) ServiceManagerProxy.getService(h0.class);
        if (r0 == null) goto L8;
        WebEnvSettings r1 = new WebEnvSettings();
        String r2 = r7.gid;
        Long r8 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r8, "player.uid");
        r1.url = UriProvider.g0(r2, r8.longValue());
        r1.backBtnResId = R.drawable.nav_back_white;
        r1.usePageTitle = false;
        r1.isFullScreen = true;
        r1.disablePullRefresh = true;
        r0.loadUrl(r1);
    L8:
        com.yy.hiyo.teamup.list.o r9 = com.yy.hiyo.teamup.list.o.a;
        String r3 = r5.getData().gid;
        Boolean r10 = r5.getData().online;
        Intrinsics.checkNotNullExpressionValue(r10, "data.online");
        r9.r(r3, r10.booleanValue());
    }

    private static final void v(p r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        GangUpPlayer r6 = r4.getData();
        if (r6 != null) goto L5;
        return;
    L5:
        m1 r0 = (m1) ServiceManagerProxy.getService(m1.class);
        String r1 = r6.gid;
        Intrinsics.checkNotNullExpressionValue(r1, "player.gid");
        Long r7 = r6.uid;
        Intrinsics.checkNotNullExpressionValue(r7, "player.uid");
        r0.p6(r1, r7.longValue(), true);
        com.yy.hiyo.teamup.list.o r8 = com.yy.hiyo.teamup.list.o.a;
        String r2 = r4.getData().gid;
        Boolean r9 = r4.getData().online;
        Intrinsics.checkNotNullExpressionValue(r9, "data.online");
        r8.t(r2, r9.booleanValue());
    }

    private static final YYTextView x(p r4) {
        YYTextView r0 = (YYTextView) kotlin.collections.r.j0(r4.s);
        if (r0 != null) goto L6;
        YYTextView r1 = new YYTextView(r4.itemView.getContext());
        r1.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        r1.setTextColor(com.yy.base.utils.i.e("#66FFFFFF"));
        r1.setTextSize(10.0f);
        Drawable r5 = x0.e(R.drawable.shape_teamup_mater_card_blue_point);
        float r2 = 4;
        r5.setBounds(0, 0, w0.d(r2), w0.d(r2));
        r1.setCompoundDrawables(r5, null, null, null);
        r1.setCompoundDrawablePadding(w0.d(5));
        r1.setMaxLines(1);
        r1.setGravity(8388611);
        r1.setTextAlignment(1);
        return r1;
    L6:
        return r0;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(GangUpPlayer r1) {
        w(r1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void w(@NotNull GangUpPlayer r18) {
        Intrinsics.checkNotNullParameter(r18, RemoteMessageConst.DATA);
        super.setData(r18);
        float r3 = 56;
        ImageData.Builder<Drawable> r2 = com.yy.base.imageloader.g.s0(this.b, r18.avatar).y(w0.d(r3), w0.d(r3));
        Long r4 = r18.sex;
        ESex r5 = ESex.kSexMale;
        long r6 = r5.getValue();
        if (r4 != null) goto L6;
    L8:
        int r7 = R.drawable.icon_avatar_default_female;
    L9:
        r2.p(r7).m();
        this.c.setText(r18.nickname);
        this.d.setText(String.valueOf(r18.age));
        YYTextView r8 = this.d;
        Long r9 = r18.sex;
        long r10 = r5.getValue();
        if (r9 != null) goto L13;
    L15:
        int r11 = R.drawable.master_card_gender_female;
    L16:
        Drawable r12 = x0.e(r11);
        float r13 = 12;
        r12.setBounds(0, 0, w0.d(r13), w0.d(r13));
        r8.setCompoundDrawables(r12, null, null, null);
        this.d.setCompoundDrawablePadding(w0.d(1));
        View r14 = this.h;
        Boolean r15 = r18.online;
        Intrinsics.checkNotNullExpressionValue(r15, "player.online");
        int r16 = 8;
        if (r15.booleanValue() == false) goto L19;
        int r17 = 0;
    L20:
        r14.setVisibility(r17);
        View r19 = this.j;
        Boolean r20 = r18.online;
        Intrinsics.checkNotNullExpressionValue(r20, "player.online");
        if (r20.booleanValue() == false) goto L23;
        int r21 = 0;
    L24:
        r19.setVisibility(r21);
        YYTextView r22 = this.i;
        Boolean r23 = r18.online;
        Intrinsics.checkNotNullExpressionValue(r23, "player.online");
        if (r23.booleanValue() == false) goto L27;
        r16 = 0;
    L27:
        r22.setVisibility(r16);
        RecycleImageView r24 = this.l;
        cc.a r25 = cc.b;
        String r26 = r18.gid;
        Intrinsics.checkNotNullExpressionValue(r26, "player.gid");
        com.yy.base.imageloader.g.C(r24, r25.a(r26), 50, 50);
        GameInfo r27 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByIdWithType(r18.gid, GameInfoSource.IN_VOICE_ROOM);
        if (r27 == null) goto L30;
        this.m.setText(x0.l(R.string.teamup_master_record, new Object[]{r27.getGname()}));
    L32:
        if (r27 != null) goto L34;
        this.m.setText("");
    L34:
        net.ihago.room.srv.teamupmatch.GameInfo r28 = r18.game_info;
        if (r28 == null) goto L37;
        String r29 = r28.declaration;
    L38:
        if (r29 != null) goto L40;
    L43:
        boolean r30 = true;
    L44:
        if (r30 == false) goto L47;
        YYTextView r31 = this.g;
        String r32 = x0.k(R.string.tips_master_defalut_announcement);
    L46:
        r31.setText(r32);
        Iterator<T> r33 = this.n.iterator();
    L53:
        if (r33.hasNext() == false) goto L55;
        ((YYTextView) r33.next()).setVisibility(4);
        goto L53
    L55:
        Iterator<T> r34 = this.o.iterator();
    L57:
        if (r34.hasNext() == false) goto L59;
        ((YYTextView) r34.next()).setVisibility(4);
        goto L57
    L59:
        Iterator<T> r35 = this.p.iterator();
    L61:
        if (r35.hasNext() == false) goto L63;
        ((View) r35.next()).setVisibility(4);
        goto L61
    L63:
        net.ihago.room.srv.teamupmatch.GameInfo r36 = r18.game_info;
        if (r36 == null) goto L104;
        List<GameFieldValue> r37 = r36.info;
        if (r37 == null) goto L104;
        List r38 = kotlin.collections.r.N0(r37, 3);
        if (r38 == null) goto L104;
        Iterator r39 = r38.iterator();
        int r40 = 0;
    L71:
        if (r39.hasNext() == false) goto L104;
        Object r41 = r39.next();
        int r110 = r40 + 1;
        if (r40 >= 0) goto L75;
        kotlin.collections.r.v();
    L75:
        GameFieldValue r42 = (GameFieldValue) r41;
        YYTextView r111 = this.n.get(r40);
        String r112 = r42.field_text;
        if (r112 != null) goto L79;
        r112 = "";
    L79:
        r111.setText(r112);
        YYTextView r113 = this.o.get(r40);
        List<String> r43 = r42.value_texts;
        Intrinsics.checkNotNullExpressionValue(r43, "gameFieldValue.value_texts");
        Iterator<T> r44 = r43.iterator();
        String r114 = null;
    L81:
        if (r44.hasNext() == false) goto L100;
        String r115 = (String) r44.next();
        if (r115 != null) goto L85;
    L88:
        boolean r116 = true;
    L89:
        if (r116 == true) goto L81;
        if (r114 != null) goto L93;
    L96:
        boolean r117 = true;
    L97:
        if (r117 == true) goto L98;
        r114 = r115 + '/' + r114;
        goto L81
    L98:
        r114 = r115;
        goto L81
    L93:
        if (r114.length() == 0) goto L96;
        r117 = false;
        goto L97
    L85:
        if (r115.length() == 0) goto L88;
        r116 = false;
        goto L89
    L100:
        if (r114 != null) goto L103;
        r114 = "";
    L103:
        r113.setText(r114);
        this.n.get(r40).setVisibility(0);
        this.o.get(r40).setVisibility(0);
        this.p.get(r40).setVisibility(0);
        com.yy.weight.extensions.k.H(this.o.get(r40));
        this.o.get(r40).setEllipsize(TextUtils.TruncateAt.END);
        r40 = r110;
    L104:
        this.q.setVisibility(4);
        this.r.setVisibility(4);
        int r45 = this.r.getChildCount();
        int r46 = 0;
    L105:
        if (r46 >= r45) goto L113;
        View r47 = this.r.getChildAt(r46);
        if ((r47 instanceof YYTextView) == false) goto L109;
        YYTextView r48 = (YYTextView) r47;
    L110:
        if (r48 == null) goto L112;
        this.s.add(r48);
    L112:
        r46 = r46 + 1;
        goto L105
    L109:
        r48 = null;
        goto L110
    L113:
        this.r.removeAllViews();
        Integer r49 = r18.recent_play_time;
        Intrinsics.checkNotNullExpressionValue(r49, "player.recent_play_time");
        if (r49.intValue() <= 0) goto L121;
        this.q.setVisibility(0);
        this.r.setVisibility(0);
        YYTextView r50 = x(this);
        String r51 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((double) r18.recent_play_time.intValue()) / 60.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(r51, "format(this, *args)");
        String r118 = x0.l(R.string.tip_teamup_master_holder_play_time_in_seven_day, new Object[]{r51});
        Intrinsics.checkNotNullExpressionValue(r118, "s");
        int r119 = kotlin.text.h.h0(r118, r51, 0, false, 6, null);
        CharSequence r120 = r118;
        if (r119 < 0) goto L120;
        int r121 = r51.length() + r119;
        int r122 = r118.length();
        r120 = r118;
        if (r121 > r122) goto L120;
        SpannableString r123 = new SpannableString(r118);
        r123.setSpan(new ForegroundColorSpan(-1), r119, r51.length() + r119, 33);
        r120 = r123;
    L120:
        r50.setText(r120);
        this.r.addView(r50);
    L121:
        Integer r52 = r18.recent_reserved_count;
        Intrinsics.checkNotNullExpressionValue(r52, "player.recent_reserved_count");
        if (r52.intValue() <= 0) goto L147;
        this.q.setVisibility(0);
        this.r.setVisibility(0);
        YYTextView r53 = x(this);
        String r1 = String.format("%d", Arrays.copyOf(new Object[]{r18.recent_reserved_count}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "format(this, *args)");
        String r54 = x0.l(R.string.tip_teamup_master_holder_be_reserved_times_in_seven_day, new Object[]{r1});
        Intrinsics.checkNotNullExpressionValue(r54, "s");
        int r55 = kotlin.text.h.h0(r54, r1, 0, false, 6, null);
        CharSequence r56 = r54;
        if (r55 < 0) goto L128;
        int r57 = r1.length() + r55;
        int r58 = r54.length();
        r56 = r54;
        if (r57 > r58) goto L128;
        SpannableString r59 = new SpannableString(r54);
        r59.setSpan(new ForegroundColorSpan(-1), r55, r1.length() + r55, 33);
        r56 = r59;
    L128:
        r53.setText(r56);
        this.r.addView(r53);
        return;
    L147:
        return;
    L47:
        r31 = this.g;
        net.ihago.room.srv.teamupmatch.GameInfo r60 = r18.game_info;
        if (r60 == null) goto L50;
        r32 = r60.declaration;
        goto L46
    L50:
        r32 = null;
        goto L46
    L40:
        if (r29.length() == 0) goto L43;
        r30 = false;
        goto L44
    L37:
        r29 = null;
        goto L38
    L30:
        r27 = null;
        goto L32
    L23:
        r21 = 8;
        goto L24
    L19:
        r17 = 8;
        goto L20
    L13:
        if (r9.longValue() != r10) goto L15;
        r11 = R.drawable.master_card_gender_male;
        goto L16
    L6:
        if (r4.longValue() != r6) goto L8;
        r7 = R.drawable.icon_avatar_default_male;
        goto L9
    }
}
