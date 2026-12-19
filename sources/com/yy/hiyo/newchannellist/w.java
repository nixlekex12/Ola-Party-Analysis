package com.yy.hiyo.newchannellist;

import android.text.TextUtils;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.b3;
import com.yy.appbase.unifyconfig.config.o5;
import com.yy.hiyo.newchannellist.v5.listui.holder.BannerExtData;
import com.yy.hiyo.proto.RoomBannerEntryType;
import com.yy.hiyo.proto.RoomBannerStyleType;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.hiyo.teamup.list.bean.FilterItemBean;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import net.ihago.room.api.rrec.ECategory;
import net.ihago.room.api.rrec.RoomTabItem;
import net.ihago.room.api.rrec.RoomTabItemExtra;
import net.ihago.room.api.rrec.RrecTagMeta;
import net.ihago.room.api.rrec.Tab;
import net.ihago.room.api.rrec.UserInfo;
import net.ihago.room.api.rrec.V5GangUpParam;
import net.ihago.room.api.rrec.V5GlobalTabItem;
import net.ihago.room.api.rrec.V5Label;
import net.ihago.room.api.rrec.V5RecReason;
import net.ihago.room.api.rrec.V5SortItem;
import net.ihago.room.api.rrec.V5SortItemType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class w {

    @Nullable
    private static List<String> a;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[V5SortItemType.values().length];
            r0[V5SortItemType.V5_SORT_ITEM_CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[V5SortItemType.V5_SORT_ITEM_BANNER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L6:
            a = r0;
            int[] r1 = new int[FilterItemBean.Type.values().length];
            r1[FilterItemBean.Type.GENDER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L29:
            r1[FilterItemBean.Type.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L23:
            r1[FilterItemBean.Type.MATCH.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L25:
            r1[FilterItemBean.Type.NONE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L18
        L11:
            b = r1;
        }
    }

    static {
    }

    private static final List<String> a() {
        List<String> r0 = a;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEFAULT_AVATAR_LIST);
        ArrayList r2 = new ArrayList();
        a = r2;
        if ((r1 instanceof b3) == false) goto L9;
        r2.addAll(((b3) r1).a());
    L9:
        List<String> r3 = a;
        Intrinsics.e(r3);
        return r3;
    }

    private static final b b(RoomBanner r1, long r2) {
        Integer r3 = r1.source_banner_location;
        List r4 = r.e(j(r1));
        Intrinsics.checkNotNullExpressionValue(r3, "location");
        return new b(r4, r3.intValue());
    }

    @NotNull
    public static final d c(@NotNull V5GlobalTabItem r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        String r1 = r4.country;
        Intrinsics.checkNotNullExpressionValue(r1, "country");
        String r2 = r4.msg;
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.MessageBody.MSG);
        String r5 = r4.icon;
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.Notification.ICON);
        return new d(r1, r2, r5);
    }

    @NotNull
    public static final V5GangUpParam d(@NotNull TeamUpFilter r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        V5GangUpParam.Builder r0 = new V5GangUpParam.Builder();
        Iterator<FilterItemBean> r5 = r4.getMDataList().iterator();
    L4:
        if (r5.hasNext() == false) goto L23;
        FilterItemBean r1 = r5.next();
        FilterItemBean.Type r2 = r1.getType();
        int r3 = a.b[r2.ordinal()];
        if (r3 != 1) goto L8;
        FilterContentBean r6 = r1.getSelectedItem();
        if (r6 == null) goto L21;
        String r7 = r6.getFiled();
    L22:
        r0.sex = r7;
        goto L4
    L21:
        r7 = null;
        goto L22
    L8:
        if (r3 != 2) goto L10;
        List<FilterContentBean> r8 = r1.getSelectedItems();
        ArrayList r9 = new ArrayList(r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L15:
        if (r10.hasNext() == false) goto L17;
        r9.add(((FilterContentBean) r10.next()).getFiled());
        goto L15
    L17:
        r0.gids = r9;
        goto L4
    L10:
        if (r3 != 3) goto L4;
        r0.convene_filters = r1.getSelectedMap();
        goto L4
    L23:
        V5GangUpParam r11 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r11, "builder.build()");
        return r11;
    }

    @NotNull
    public static final k e(@NotNull V5Label r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Long r1 = r8.id;
        Intrinsics.checkNotNullExpressionValue(r1, "id");
        long r2 = r1.longValue();
        Integer r3 = r8.style;
        Intrinsics.checkNotNullExpressionValue(r3, "style");
        int r4 = r3.intValue();
        String r5 = r8.url;
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.Notification.URL);
        String r6 = r8.background;
        Intrinsics.checkNotNullExpressionValue(r6, "background");
        String r7 = r8.msg;
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.MessageBody.MSG);
        return new k(r2, r4, r5, r6, r7);
    }

    @NotNull
    public static final b0 f(@Nullable V5RecReason r10) {
        if (r10 == null) goto L29;
        long r1 = CommonExtensionsKt.p(r10.id);
        String r0 = r10.icon;
        if (r0 != null) goto L7;
        String r4 = "";
    L8:
        String r2 = r10.msg;
        if (r2 != null) goto L11;
        String r5 = "";
    L12:
        String r3 = r10.background_color;
        if (r3 != null) goto L15;
        String r6 = "";
    L16:
        String r7 = r10.font_color;
        if (r7 != null) goto L19;
        String r8 = "";
    L20:
        String r9 = r10.video_background_color;
        if (r9 != null) goto L23;
        String r11 = "";
    L24:
        String r12 = r10.video_font_color;
        if (r12 != null) goto L28;
        r12 = "";
    L28:
        return new b0(r1, r4, r5, r6, r8, r11, r12);
    L23:
        r11 = r9;
        goto L24
    L19:
        r8 = r7;
        goto L20
    L15:
        r6 = r3;
        goto L16
    L11:
        r5 = r2;
        goto L12
    L7:
        r4 = r0;
        goto L8
    L29:
        return b0.j.a();
    }

    @NotNull
    public static final c0 g(@NotNull RrecTagMeta r14) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        Long r1 = r14.id;
        Intrinsics.checkNotNullExpressionValue(r1, "id");
        long r2 = r1.longValue();
        Map<String, String> r4 = r14.name;
        Intrinsics.checkNotNullExpressionValue(r4, "name");
        String r5 = r14.icon_url;
        Intrinsics.checkNotNullExpressionValue(r5, "icon_url");
        Map<String, String> r6 = r14.icon_msg;
        Intrinsics.checkNotNullExpressionValue(r6, "icon_msg");
        String r7 = r14.cover;
        Intrinsics.checkNotNullExpressionValue(r7, "cover");
        Map<String, String> r8 = r14.description;
        Intrinsics.checkNotNullExpressionValue(r8, "description");
        String r9 = r14.cover_border;
        Intrinsics.checkNotNullExpressionValue(r9, "cover_border");
        Boolean r3 = r14.show_light_sweep;
        Intrinsics.checkNotNullExpressionValue(r3, "show_light_sweep");
        boolean r10 = r3.booleanValue();
        Integer r11 = r14.style;
        Intrinsics.checkNotNullExpressionValue(r11, "style");
        int r12 = r11.intValue();
        String r13 = r14.description_color;
        Intrinsics.checkNotNullExpressionValue(r13, "description_color");
        Integer r15 = r14.tag_type;
        Intrinsics.checkNotNullExpressionValue(r15, "tag_type");
        return new c0(r2, r4, r5, r6, r7, r8, r9, r10, r12, r13, r15.intValue());
    }

    @NotNull
    public static final List<k> h(@NotNull List<V5Label> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        ArrayList r0 = new ArrayList();
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(e((V5Label) r3.next()));
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public static final List<c0> i(@NotNull List<RrecTagMeta> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        ArrayList r0 = new ArrayList();
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.add(g((RrecTagMeta) r3.next()));
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public static final com.yy.hiyo.newchannellist.a j(@NotNull RoomBanner r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        String r0 = r8.banner_pic;
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        if (r0.length() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L14;
        List<String> r1 = r8.list_images;
        Intrinsics.checkNotNullExpressionValue(r1, "list_images");
        if ((!r1.isEmpty()) == false) goto L13;
        List<String> r3 = r8.list_images;
        Intrinsics.checkNotNullExpressionValue(r3, "list_images");
        r0 = (String) r.C0(r3, Random.Default);
        goto L14
    L13:
        r0 = "";
    L14:
        String r4 = r0;
        Intrinsics.checkNotNullExpressionValue(r4, "banner_pic.orEmpty().ifE…_images.random() else \"\"}");
        String r5 = r8.jump_url;
        if (r5 != null) goto L17;
        String r6 = "";
    L18:
        String r7 = r8.list_entrance_title;
        if (r7 != null) goto L21;
        String r9 = "";
    L22:
        String r10 = r8.list_entrance_button;
        if (r10 != null) goto L25;
        String r11 = "";
    L26:
        Integer r12 = r8.id;
        Intrinsics.checkNotNullExpressionValue(r12, "id");
        return new com.yy.hiyo.newchannellist.a(r4, r6, r9, r11, r12.intValue());
    L25:
        r11 = r10;
        goto L26
    L21:
        r9 = r7;
        goto L22
    L17:
        r6 = r5;
        goto L18
    L8:
        r2 = false;
        goto L9
    }

    @NotNull
    public static final l k(@NotNull RoomTabItem r25, @NotNull String r26) {
        Intrinsics.checkNotNullParameter(r25, "<this>");
        Intrinsics.checkNotNullParameter(r26, "token");
        Integer r2 = r25.plugin_type;
        int r3 = PluginType.PT_MULTIVIDEO.getValue();
        boolean r4 = false;
        String r5 = "";
        if (r2 != null) goto L6;
    L26:
        int r6 = PluginType.PT_RADIO.getValue();
        int r7 = 2;
        if (r2 != null) goto L30;
    L76:
        Integer r8 = r25.cat_id;
        int r9 = ECategory.EBase.getValue();
        if (r8 != null) goto L80;
    L138:
        String r10 = r25.id;
        if (r10 != null) goto L141;
        String r11 = "";
    L142:
        String r12 = r25.owner_country;
        if (r12 != null) goto L145;
        String r13 = "";
    L146:
        long r14 = CommonExtensionsKt.p(r25.v5_label_id);
        long r15 = CommonExtensionsKt.p(r25.owner);
        long r16 = CommonExtensionsKt.p(r25.player_num);
        String r17 = r25.video_cover;
        if (r17 != null) goto L150;
        r17 = "";
    L150:
        if (r17.length() != 0) goto L152;
        boolean r18 = true;
    L153:
        if (r18 == false) goto L157;
        r17 = r25.url;
        if (r17 != null) goto L157;
        r17 = "";
    L157:
        String r19 = r17;
        String r20 = r25.name;
        if (r20 != null) goto L160;
        String r110 = "";
    L161:
        RoomTabItemExtra r21 = r25.extra;
        String r22 = null;
        if (r21 == null) goto L164;
        String r23 = r21.nearby_avatar;
    L165:
        if (r23 != null) goto L168;
        r23 = "";
    L168:
        if (r23.length() != 0) goto L170;
        boolean r24 = true;
    L171:
        if (r24 == false) goto L175;
        r23 = r25.url;
        if (r23 != null) goto L175;
        r23 = "";
    L175:
        String r111 = r23;
        RoomTabItemExtra r27 = r25.extra;
        if (r27 == null) goto L178;
        r22 = r27.nearby_nickname;
    L178:
        if (r22 != null) goto L181;
        r22 = "";
    L181:
        if (r22.length() != 0) goto L183;
        boolean r28 = true;
    L184:
        if (r28 == false) goto L189;
        String r29 = r25.nick_name;
        if (r29 != null) goto L188;
        r29 = "";
    L188:
        String r210 = r29;
    L190:
        b0 r211 = f(r25.rec_reason);
        String r30 = r25.svga_bg_url;
        if (r30 != null) goto L193;
        String r212 = "";
    L194:
        z r31 = new z(r11, r13, r14, r15, r19, r16, r110, r111, r210, r211, r212, o(r25.user_on_seat), !TextUtils.isEmpty(r25.video_cover));
        String r32 = r25.video_cover;
        if (r32 != null) goto L198;
        r32 = "";
    L198:
        if (r32.length() != 0) goto L200;
        boolean r33 = true;
    L201:
        if (r33 == true) goto L213;
        String r34 = r25.video_cover;
        if (r34 != null) goto L205;
        r34 = "";
    L205:
        String r35 = r25.backup_cover;
        if (r35 == null) goto L210;
        r5 = r35;
    L210:
        if (Intrinsics.c(r34, r5) == true) goto L213;
        int r36 = 1;
    L214:
        r31.C(r36);
        r31.B(r25, r26);
        Integer r0 = r25.cat_id;
        int r1 = ECategory.EV53D.getValue();
        if (r0 == null) goto L225;
        if (r0.intValue() != r1) goto L225;
        if (r31.i() != 2) goto L225;
        if (a().contains(r31.t()) == true) goto L225;
        r31.C(3);
        r31.P(r31.t());
    L225:
        if (r31.u() != 19) goto L227;
        boolean r37 = true;
    L228:
        o5.a r38 = o5.b;
        if (r38.b(r31.l()) == true) goto L231;
    L235:
        if (r4 == false) goto L246;
        if (r37 == false) goto L238;
        return r31;
    L238:
        if (r31.N().size() > r38.a()) goto L240;
        int r39 = r31.N().size();
    L241:
        r31.C(r39 + 4);
        return r31;
    L240:
        r39 = r38.a();
        goto L241
    L246:
        return r31;
    L231:
        if (r31.J() == true) goto L235;
        if (r31.N().isEmpty() == true) goto L235;
        r4 = true;
        goto L235
    L227:
        r37 = false;
    L213:
        r36 = 2;
        goto L214
    L200:
        r33 = false;
        goto L201
    L193:
        r212 = r30;
        goto L194
    L189:
        r210 = r22;
        goto L190
    L183:
        r28 = false;
        goto L184
    L170:
        r24 = false;
        goto L171
    L164:
        r23 = null;
        goto L165
    L160:
        r110 = r20;
        goto L161
    L152:
        r18 = false;
        goto L153
    L145:
        r13 = r12;
        goto L146
    L141:
        r11 = r10;
        goto L142
    L80:
        if (r8.intValue() != r9) goto L138;
        String r40 = r25.id;
        if (r40 != null) goto L84;
        String r41 = "";
    L85:
        String r42 = r25.owner_country;
        if (r42 != null) goto L88;
        String r112 = "";
    L89:
        long r113 = CommonExtensionsKt.p(r25.v5_label_id);
        Long r43 = r25.owner;
        long r114 = 0;
        if (r43 != null) goto L92;
        long r44 = 0;
    L93:
        String r45 = r25.cover;
        if (r45 != null) goto L97;
        r45 = "";
    L97:
        if (r45.length() != 0) goto L99;
        boolean r115 = true;
    L100:
        if (r115 == false) goto L105;
        r45 = r25.video_cover;
        if (r45 != null) goto L105;
        r45 = "";
    L105:
        if (r45.length() != 0) goto L107;
        boolean r116 = true;
    L108:
        if (r116 == false) goto L112;
        r45 = r25.url;
        if (r45 != null) goto L112;
        r45 = "";
    L112:
        String r117 = r45;
        Long r46 = r25.cmember_joined;
        if (r46 == null) goto L116;
        r114 = r46.longValue();
    L116:
        long r118 = r114;
        List<String> r47 = r25.cmember_avatars;
        if (r47 != null) goto L119;
        r47 = r.m();
    L119:
        List<String> r119 = r47;
        String r48 = r25.name;
        if (r48 != null) goto L122;
        String r120 = "";
    L123:
        f r49 = new f(r41, r112, r113, r44, r117, r118, r119, r120);
        String r50 = r25.video_cover;
        if (r50 != null) goto L126;
    L129:
        boolean r51 = true;
    L130:
        if (r51 == true) goto L132;
    L136:
        r7 = 1;
    L137:
        r49.C(r7);
        r49.B(r25, r26);
        return r49;
    L132:
        if (r49.I().length() != 0) goto L134;
        r4 = true;
    L134:
        if (r4 == false) goto L136;
    L126:
        if (r50.length() == 0) goto L129;
        r51 = false;
        goto L130
    L122:
        r120 = r48;
        goto L123
    L107:
        r116 = false;
        goto L108
    L99:
        r115 = false;
        goto L100
    L92:
        r44 = r43.longValue();
        goto L93
    L88:
        r112 = r42;
        goto L89
    L84:
        r41 = r40;
        goto L85
    L30:
        if (r2.intValue() != r6) goto L76;
        String r52 = r25.id;
        if (r52 != null) goto L34;
        String r53 = "";
    L35:
        String r54 = r25.owner_country;
        if (r54 != null) goto L38;
        String r121 = "";
    L39:
        long r122 = CommonExtensionsKt.p(r25.v5_label_id);
        long r123 = CommonExtensionsKt.p(r25.owner);
        long r124 = CommonExtensionsKt.p(r25.player_num);
        String r55 = r25.video_cover;
        if (r55 != null) goto L43;
        r55 = "";
    L43:
        if (r55.length() != 0) goto L45;
        boolean r56 = true;
    L46:
        if (r56 == false) goto L50;
        r55 = r25.url;
        if (r55 != null) goto L50;
        r55 = "";
    L50:
        String r125 = r55;
        String r57 = r25.name;
        if (r57 != null) goto L53;
        String r126 = "";
    L54:
        b0 r127 = f(r25.rec_reason);
        String r58 = r25.middleware_info;
        if (r58 != null) goto L57;
        String r213 = "";
    L58:
        int r214 = CommonExtensionsKt.o(r25.radio_rtc);
        Boolean r59 = r25.extra.is_paid_video;
        Intrinsics.checkNotNullExpressionValue(r59, "is_paid_video");
        m r60 = new m(r53, r121, r122, r123, r125, r124, r126, r127, r213, r214, r59.booleanValue());
        String r61 = r25.video_cover;
        if (r61 != null) goto L61;
    L62:
        r4 = true;
    L63:
        if (r4 == true) goto L75;
        String r62 = r25.video_cover;
        if (r62 != null) goto L67;
        r62 = "";
    L67:
        String r63 = r25.backup_cover;
        if (r63 == null) goto L72;
        r5 = r63;
    L72:
        if (Intrinsics.c(r62, r5) == true) goto L75;
        r7 = 1;
    L75:
        r60.C(r7);
        r60.B(r25, r26);
        return r60;
    L61:
        if (r61.length() != 0) goto L63;
    L57:
        r213 = r58;
        goto L58
    L53:
        r126 = r57;
        goto L54
    L45:
        r56 = false;
        goto L46
    L38:
        r121 = r54;
        goto L39
    L34:
        r53 = r52;
        goto L35
    L6:
        if (r2.intValue() != r3) goto L26;
        String r64 = r25.id;
        if (r64 != null) goto L10;
        String r65 = "";
    L11:
        String r66 = r25.owner_country;
        if (r66 != null) goto L14;
        String r67 = "";
    L15:
        long r128 = CommonExtensionsKt.p(r25.v5_label_id);
        b0 r129 = f(r25.rec_reason);
        long r130 = CommonExtensionsKt.p(r25.player_num);
        String r68 = r25.name;
        if (r68 != null) goto L18;
        String r131 = "";
    L19:
        List<String> r69 = r25.girls_avatar_on_seat;
        if (r69 != null) goto L22;
        r69 = r.m();
    L22:
        List<String> r132 = r69;
        List<String> r70 = r25.boys_avatar_on_seat;
        if (r70 != null) goto L25;
        r70 = r.m();
    L25:
        n r71 = new n(r65, r67, r128, r129, r130, r131, r132, r70);
        r71.C(0);
        r71.B(r25, r26);
        return r71;
    L18:
        r131 = r68;
        goto L19
    L14:
        r67 = r66;
        goto L15
    L10:
        r65 = r64;
        goto L11
    }

    @NotNull
    public static final l l(@NotNull V5SortItem r4, long r5, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r7, "token");
        V5SortItemType r0 = r4.item_type;
        if (r0 != null) goto L5;
        int r1 = -1;
    L7:
        if (r1 != 1) goto L9;
        RoomTabItem r6 = r4.room;
        Intrinsics.checkNotNullExpressionValue(r6, "room");
        l r8 = k(r6, r7);
    L38:
        r8.E(r5);
        r8.F(r7);
        return r8;
    L9:
        if (r1 == 2) goto L11;
        r8 = new g0();
        goto L38
    L11:
        Integer r2 = r4.room_banner.entry_type;
        int r3 = RoomBannerEntryType.ERBET_USER_HOLD_ACTIVITY.getValue();
        if (r2 != null) goto L15;
    L17:
        Integer r9 = r4.room_banner.style_type;
        int r10 = RoomBannerStyleType.ERBST_STYLE2.getValue();
        if (r9 != null) goto L21;
    L26:
        Integer r11 = r4.room_banner.style_type;
        RoomBannerStyleType r12 = RoomBannerStyleType.ERBST_STYLE3;
        int r13 = r12.getValue();
        if (r11 != null) goto L30;
    L36:
        RoomBanner r14 = r4.room_banner;
        Intrinsics.checkNotNullExpressionValue(r14, "room_banner");
        r8 = b(r14, r5);
        goto L38
    L30:
        if (r11.intValue() != r13) goto L36;
        BannerExtData r15 = BannerExtData.Companion.a(r12, r4.room_banner.extra_msg);
        if (r15 == null) goto L35;
        r8 = n(r15);
        if (r8 != null) goto L38;
    L35:
        r8 = new g0();
        goto L38
    L21:
        if (r9.intValue() != r10) goto L26;
        RoomBanner r16 = r4.room_banner;
        Intrinsics.checkNotNullExpressionValue(r16, "room_banner");
        r8 = com.yy.hiyo.newchannellist.v5.listui.holder.t.a(r16);
        if (r8 != null) goto L38;
        r8 = new g0();
        goto L38
    L15:
        if (r2.intValue() != r3) goto L17;
        RoomBanner r17 = r4.room_banner;
        Intrinsics.checkNotNullExpressionValue(r17, "room_banner");
        r8 = com.yy.hiyo.newchannellist.v5.listui.holder.f.d(r17);
        goto L38
    L5:
        r1 = a.a[r0.ordinal()];
        goto L7
    }

    @NotNull
    public static final ListTab m(@NotNull Tab r11) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Long r0 = r11.id;
        Intrinsics.checkNotNullExpressionValue(r0, "id");
        long r3 = r0.longValue();
        String r5 = r11.name;
        Intrinsics.checkNotNullExpressionValue(r5, "name");
        Integer r1 = r11.cat_id;
        Intrinsics.checkNotNullExpressionValue(r1, "cat_id");
        int r6 = r1.intValue();
        boolean r7 = com.yy.appbase.extension.a.a(r11.is_default);
        Integer r2 = r11.cat_id;
        int r4 = ECategory.EV5Global.getValue();
        boolean r8 = true;
        if (r2 != null) goto L6;
    L17:
        r8 = false;
    L19:
        return new ListTab(r3, r5, r6, r7, r8);
    L6:
        if (r2.intValue() != r4) goto L17;
        List<V5GlobalTabItem> r12 = r11.global_tab_seconds;
        Intrinsics.checkNotNullExpressionValue(r12, "global_tab_seconds");
        Iterator<V5GlobalTabItem> r13 = r12.iterator();
        int r9 = 0;
    L9:
        if (r13.hasNext() == false) goto L14;
        if (kotlin.text.h.z("live", r13.next().country, true) == true) goto L15;
        r9 = r9 + 1;
    L15:
        if (r9 <= (-1)) goto L17;
    L14:
        r9 = -1;
        goto L15
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final l n(BannerExtData r6) {
        if (r6.getGt() != null) goto L36;
        return null;
    L36:
        RoomTabItem.Builder r2 = r6.getGt().getCh();     // Catch: Exception -> L33
        if (r2 != null) goto L9;
        return null;
    L9:
        String r3 = r6.getGt().getNickName();     // Catch: Exception -> L33
        if (r3 != null) goto L13;
        r3 = "";
    L13:
        RoomTabItem.Builder r4 = r2.nick_name(r3);     // Catch: Exception -> L33
        String r5 = r6.getGt().getAvatar();     // Catch: Exception -> L33
        if (r5 != null) goto L16;
        r5 = "";
    L16:
        r4.url(r5);     // Catch: Exception -> L33
        RoomTabItemExtra r7 = r2.extra;     // Catch: Exception -> L33
        if (r7 == null) goto L19;
        String r8 = r7.nearby_avatar;     // Catch: Exception -> L33
    L21:
        if (r8 != null) goto L23;
    L26:
        boolean r9 = true;
    L27:
        if (r9 == true) goto L29;
        r2.extra(r2.extra.newBuilder().nearby_avatar("").nearby_nickname("").build());     // Catch: Exception -> L33
    L29:
        RoomTabItem r10 = r2.build();     // Catch: Exception -> L33
        Intrinsics.checkNotNullExpressionValue(r10, "item.build()");     // Catch: Exception -> L33
        l r11 = k(r10, "");     // Catch: Exception -> L33
        if ((r11 instanceof j) == false) goto L32;
        ((j) r11).a().j(true);     // Catch: Exception -> L33
        ((j) r11).a().k(CommonExtensionsKt.p(r6.getGt().getUid()));     // Catch: Exception -> L33
    L32:
        return r11;
    L23:
        if (r8.length() == 0) goto L26;
        r9 = false;
        goto L27
    L19:
        r8 = null;
    L33:
        e = move-exception;
        com.yy.base.logger.m.c("BannerExtData", "toRecommendRoomItem", e, new Object[0]);
        return null;
    }

    @NotNull
    public static final List<e0> o(@Nullable List<UserInfo> r5) {
        ArrayList r0 = new ArrayList();
        if (r5 == null) goto L8;
        Iterator<T> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        UserInfo r1 = (UserInfo) r6.next();
        Long r3 = r1.uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.uid");
        e0 r2 = new e0(r3.longValue());
        String r4 = r1.avatar;
        Intrinsics.checkNotNullExpressionValue(r4, "it.avatar");
        r2.b(r4);
        r0.add(r2);
    L8:
        return r0;
    }
}
