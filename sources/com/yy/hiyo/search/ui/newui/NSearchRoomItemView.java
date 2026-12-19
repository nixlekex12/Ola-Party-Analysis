package com.yy.hiyo.search.ui.newui;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.csearch.ChannelResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NSearchRoomItemView extends YYRelativeLayout {

    @NotNull
    private final YYTextView a;

    @NotNull
    private final RoundImageView b;

    @NotNull
    private final View c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYSvgaImageView h;

    @NotNull
    private final View i;

    @Nullable
    private ChannelResult j;
    private int k;
    private boolean l;

    public NSearchRoomItemView(@Nullable Context r3) {
        super(r3);
        com.yy.hiyo.aab.b r4 = com.yy.hiyo.aab.b.a;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        r4.a(r0, R.layout.n_search_room_item, this);
        View r5 = findViewById(R.id.nsri_name);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById<YYTextView>(R.id.nsri_name)");
        this.a = (YYTextView) r5;
        View r6 = findViewById(R.id.nsri_logo);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById<RoundImageView>(R.id.nsri_logo)");
        this.b = (RoundImageView) r6;
        View r7 = findViewById(R.id.nsri_type);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById<View>(R.id.nsri_type)");
        this.c = r7;
        View r8 = findViewById(R.id.nsri_member_count);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById<YYTextView>(R.id.nsri_member_count)");
        this.d = (YYTextView) r8;
        View r9 = findViewById(R.id.nsri_id);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById<YYTextView>(R.id.nsri_id)");
        this.f = (YYTextView) r9;
        View r10 = findViewById(R.id.nsri_content);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById<YYTextView>(R.id.nsri_content)");
        this.g = (YYTextView) r10;
        View r11 = findViewById(R.id.nsri_open);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById<YYSvgaImageView>(R.id.nsri_open)");
        this.h = (YYSvgaImageView) r11;
        View r12 = findViewById(R.id.nsri_not_open);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById<View>(R.id.nsri_not_open)");
        this.i = r12;
        setOnClickListener(new h1(this));
    }

    public NSearchRoomItemView(@Nullable Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        com.yy.hiyo.aab.b r4 = com.yy.hiyo.aab.b.a;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        r4.a(r5, R.layout.n_search_room_item, this);
        View r6 = findViewById(R.id.nsri_name);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById<YYTextView>(R.id.nsri_name)");
        this.a = (YYTextView) r6;
        View r7 = findViewById(R.id.nsri_logo);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById<RoundImageView>(R.id.nsri_logo)");
        this.b = (RoundImageView) r7;
        View r8 = findViewById(R.id.nsri_type);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById<View>(R.id.nsri_type)");
        this.c = r8;
        View r9 = findViewById(R.id.nsri_member_count);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById<YYTextView>(R.id.nsri_member_count)");
        this.d = (YYTextView) r9;
        View r10 = findViewById(R.id.nsri_id);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById<YYTextView>(R.id.nsri_id)");
        this.f = (YYTextView) r10;
        View r11 = findViewById(R.id.nsri_content);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById<YYTextView>(R.id.nsri_content)");
        this.g = (YYTextView) r11;
        View r12 = findViewById(R.id.nsri_open);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById<YYSvgaImageView>(R.id.nsri_open)");
        this.h = (YYSvgaImageView) r12;
        View r13 = findViewById(R.id.nsri_not_open);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById<View>(R.id.nsri_not_open)");
        this.i = r13;
        setOnClickListener(new h1(this));
    }

    public NSearchRoomItemView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        com.yy.hiyo.aab.b r4 = com.yy.hiyo.aab.b.a;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        r4.a(r5, R.layout.n_search_room_item, this);
        View r6 = findViewById(R.id.nsri_name);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById<YYTextView>(R.id.nsri_name)");
        this.a = (YYTextView) r6;
        View r7 = findViewById(R.id.nsri_logo);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById<RoundImageView>(R.id.nsri_logo)");
        this.b = (RoundImageView) r7;
        View r8 = findViewById(R.id.nsri_type);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById<View>(R.id.nsri_type)");
        this.c = r8;
        View r9 = findViewById(R.id.nsri_member_count);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById<YYTextView>(R.id.nsri_member_count)");
        this.d = (YYTextView) r9;
        View r10 = findViewById(R.id.nsri_id);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById<YYTextView>(R.id.nsri_id)");
        this.f = (YYTextView) r10;
        View r11 = findViewById(R.id.nsri_content);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById<YYTextView>(R.id.nsri_content)");
        this.g = (YYTextView) r11;
        View r12 = findViewById(R.id.nsri_open);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById<YYSvgaImageView>(R.id.nsri_open)");
        this.h = (YYSvgaImageView) r12;
        View r13 = findViewById(R.id.nsri_not_open);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById<View>(R.id.nsri_not_open)");
        this.i = r13;
        setOnClickListener(new h1(this));
    }

    public static /* synthetic */ void S(NSearchRoomItemView r0, View r1) {
        T(r0, r1);
    }

    private static final void T(NSearchRoomItemView r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        ChannelResult r9 = r7.j;
        if (r9 == null) goto L6;
        EntryInfo r1 = new EntryInfo(FirstEntType.SEARCH, String.valueOf(r9.second_type), "1");
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.f;
        EnterParam r10 = EnterParam.obtain(r9.cid, 59);
        r10.joinChannel = false;
        r10.joinMemberFrom = "74";
        r10.entryInfo = r1;
        r2.obj = r10;
        com.yy.framework.core.v.r().v(r2);
    L6:
        if (r7.l == false) goto L8;
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click").p("business_type", "1").p("all_business_type", "4");
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("row_num", String.valueOf(r7.k)));
        return;
    L8:
        r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_module_click").p("business_type", "4");
        goto L9
    }

    public final void U(int r5, @NotNull ChannelResult r6, @NotNull String r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r7, "searchKeyWords");
        this.j = r6;
        this.k = r5;
        this.l = r8;
        YYTextView r9 = this.a;
        com.yy.hiyo.search.base.d r10 = com.yy.hiyo.search.base.d.a;
        String r0 = r6.name;
        Intrinsics.checkNotNullExpressionValue(r0, "data.name");
        r9.setText(r10.d(r0, r7, -16055035, com.yy.base.utils.x0.b(R.color.color_ffc102)));
        YYTextView r11 = this.f;
        String r1 = r6.vcid;
        Intrinsics.checkNotNullExpressionValue(r1, "data.vcid");
        r11.setText(r10.d(r1, r7, -6710887, com.yy.base.utils.x0.b(R.color.color_ffc102)));
        com.yy.base.imageloader.g.R(this.b, r6.avatar + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female);
        this.d.setText(String.valueOf(r6.onlines));
        boolean r12 = true;
        if (TextUtils.isEmpty(r6.top_name) == false) goto L5;
        this.g.setVisibility(8);
        YYTextView r13 = this.g;
        String r2 = "";
    L6:
        r13.setText(r2);
        Integer r14 = r6.plugin_type;
        Intrinsics.checkNotNullExpressionValue(r14, "data.plugin_type");
        if (ChannelDefine.e(r14.intValue()) == false) goto L10;
        this.c.setVisibility(0);
        this.c.setBackgroundResource(R.drawable.icon_search_room_type_game);
        return;
    L10:
        Integer r15 = r6.plugin_type;
        if (r15 == null) goto L17;
        if (r15.intValue() != 12) goto L17;
    L23:
        if (r12 == false) goto L27;
        this.c.setVisibility(0);
        View r16 = this.c;
        int r17 = R.drawable.icon_search_room_type_ktv;
    L25:
        r16.setBackgroundResource(r17);
        return;
    L27:
        if (r15 == null) goto L33;
        if (r15.intValue() != 10) goto L33;
        this.c.setVisibility(0);
        r16 = this.c;
        r17 = R.drawable.icon_search_room_type_chat;
    L33:
        if (r15 == null) goto L39;
        if (r15.intValue() != 13) goto L39;
        this.c.setVisibility(0);
        r16 = this.c;
        r17 = R.drawable.icon_search_room_type_date;
    L39:
        if (r15 == null) goto L45;
        if (r15.intValue() != 14) goto L45;
        this.c.setVisibility(0);
        r16 = this.c;
        r17 = R.drawable.icon_search_room_type_live;
    L45:
        if (r15 != null) goto L48;
    L50:
        this.c.setVisibility(8);
        return;
    L48:
        if (r15.intValue() != 15) goto L50;
        this.c.setVisibility(0);
        r16 = this.c;
        r17 = R.drawable.icon_search_room_type_multivideo;
    L17:
        if (r15 != null) goto L20;
    L22:
        r12 = false;
        goto L23
    L20:
        if (r15.intValue() != 11) goto L22;
    L5:
        this.g.setVisibility(0);
        r13 = this.g;
        r2 = com.yy.base.utils.x0.l(R.string.search_come_from_channel_format, new Object[]{r6.top_name});
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChannelResult r0 = this.j;
        if (r0 == null) goto L9;
        Integer r1 = r0.onlines;
        Intrinsics.checkNotNullExpressionValue(r1, "it.onlines");
        if (r1.intValue() <= 0) goto L7;
        this.h.setVisibility(0);
        this.i.setVisibility(8);
        DyResLoader r2 = DyResLoader.a;
        YYSvgaImageView r3 = this.h;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.channel.base.h.j;
        Intrinsics.checkNotNullExpressionValue(r4, "search_room_live");
        r2.m(r3, r4, true);
        return;
    L7:
        this.h.setVisibility(8);
        this.i.setVisibility(0);
        return;
    }
}
