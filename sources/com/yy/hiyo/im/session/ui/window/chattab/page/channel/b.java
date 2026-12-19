package com.yy.hiyo.im.session.ui.window.chattab.page.channel;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.transition.AutoTransition;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.gridview.MultipleCoverContainer;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.hiyo.im.session.ui.window.chattab.tab.ChannelTab;
import com.yy.weight.image.RoundScaleImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.IndexedValue;
import kotlin.collections.h0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b implements f {

    @NotNull
    private final ChannelTab a;
    private ViewGroup b;
    private RoundScaleImageView c;
    private MultipleCoverContainer d;
    private YYTextView e;
    private YYTextView f;
    private TextSwitcher g;
    private YYTextView h;
    private View i;
    private View j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;

    @NotNull
    private CharSequence l;

    @NotNull
    private String m;

    @NotNull
    private List<Pair<String, Integer>> n;

    @NotNull
    private LinkedList<RecycleImageView> o;

    public b(@NotNull ChannelTab r2) {
        Intrinsics.checkNotNullParameter(r2, "channelTab");
        this.a = r2;
        this.k = new com.yy.base.event.kvo.helper.a(this);
        this.l = "";
        this.m = "";
        this.n = kotlin.collections.r.m();
        this.o = new LinkedList();
    }

    public static /* synthetic */ void b(b r0, View r1) {
        c(r0, r1);
    }

    private static final void c(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.enterChannel(false, 2);
        d1.w("key_enterance_times_from_im_preview_page", d1.l("key_enterance_times_from_im_preview_page", 0) + 1);
    }

    private final void d() {
        ChannelInfoComponent2Data r0 = this.a.getChannelInfoComponent2Service().getData();
        List<UserInfoKS> r1 = r0.getChannelMember();
        int r6 = 0;
        if (this.a.getChannelItem().roleCount > 1) goto L5;
        List r2 = kotlin.collections.r.e(kotlin.o.a(CommonExtensionsKt.C(r0.getChannelCover(), 0, 0, false, 7, null), Integer.valueOf(R.drawable.ico_default_channel_cover)));
    L27:
        if (r2.isEmpty() == false) goto L29;
        return;
    L29:
        if (r2.size() != this.n.size()) goto L43;
        Iterable r3 = kotlin.collections.r.a1(r2);
        if ((r3 instanceof Collection) == true) goto L33;
    L35:
        Iterator r4 = r3.iterator();
    L37:
        if (r4.hasNext() == false) goto L34;
        IndexedValue r5 = (IndexedValue) r4.next();
        if (Intrinsics.c(r5.b(), this.n.get(r5.a())) == true) goto L37;
        boolean r7 = false;
    L41:
        if (r7 == false) goto L43;
        return;
    L34:
        r7 = true;
        goto L41
    L33:
        if (((Collection) r3).isEmpty() == false) goto L35;
    L43:
        MultipleCoverContainer r8 = this.d;
        if (r8 != null) goto L46;
        Intrinsics.x("coverView");
        r8 = null;
    L46:
        int r9 = r8.getChildCount();
    L47:
        if (r6 >= r9) goto L55;
        MultipleCoverContainer r10 = this.d;
        if (r10 != null) goto L51;
        Intrinsics.x("coverView");
        r10 = null;
    L51:
        View r11 = r10.getChildAt(r6);
        if ((r11 instanceof RecycleImageView) == false) goto L54;
        this.o.add((RecycleImageView) r11);
    L54:
        r6 = r6 + 1;
        goto L47
    L55:
        MultipleCoverContainer r12 = this.d;
        if (r12 != null) goto L58;
        Intrinsics.x("coverView");
        r12 = null;
    L58:
        r12.removeAllViews();
        Iterator r13 = r2.iterator();
    L60:
        if (r13.hasNext() == false) goto L86;
        Pair r14 = (Pair) r13.next();
        String r15 = (String) r14.component1();
        int r16 = ((Number) r14.component2()).intValue();
        RecycleImageView r17 = this.o.poll();
        if (r17 != null) goto L67;
        ViewGroup r18 = this.b;
        if (r18 != null) goto L66;
        Intrinsics.x("root");
        r18 = null;
    L66:
        r17 = new RecycleImageView(r18.getContext());
    L67:
        com.yy.base.imageloader.g.s0(r17, r15).w(true).y(CommonExtensionsKt.d(100).intValue(), CommonExtensionsKt.d(100).intValue()).p(r16).m();
        MultipleCoverContainer r19 = this.d;
        if (r19 != null) goto L70;
        Intrinsics.x("coverView");
        r19 = null;
    L70:
        r19.addView(r17);
        goto L60
    L86:
        return;
    L5:
        if (r1 != null) goto L7;
    L10:
        boolean r20 = true;
    L12:
        if (r20 == false) goto L18;
        kotlin.ranges.k r21 = new kotlin.ranges.k(1, kotlin.ranges.l.g(this.a.getChannelItem().roleCount, 9));
        ArrayList r22 = new ArrayList(kotlin.collections.r.w(r21, 10));
        Iterator<Long> r23 = r21.iterator();
    L15:
        if (r23.hasNext() == false) goto L17;
        ((h0) r23).nextLong();
        r22.add(kotlin.o.a("", Integer.valueOf(R.drawable.icon_avatar_default_female)));
        goto L15
    L17:
        r2 = r22;
        goto L27
    L18:
        r2 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator<T> r24 = r1.iterator();
    L20:
        if (r24.hasNext() == false) goto L27;
        UserInfoKS r25 = (UserInfoKS) r24.next();
        String r26 = CommonExtensionsKt.C(r25.avatar, 0, 0, false, 7, null);
        if (r25.sex != 0) goto L24;
        int r27 = R.drawable.icon_avatar_default_female;
    L25:
        r2.add(kotlin.o.a(r26, Integer.valueOf(r27)));
        goto L20
    L24:
        r27 = R.drawable.icon_avatar_default_male;
        goto L25
    L7:
        if (r1.isEmpty() == true) goto L10;
        r20 = false;
        goto L12
    }

    @Override // com.yy.hiyo.im.session.ui.window.chattab.page.channel.f
    @NotNull
    public View a(@NotNull ViewStub r21) {
        Intrinsics.checkNotNullParameter(r21, "stub");
        r21.setLayoutResource(R.layout.im_channel_info_component_2);
        View r1 = r21.inflate();
        View r2 = r1.findViewById(R.id.im_channel_info_bg);
        RoundScaleImageView r3 = (RoundScaleImageView) r2;
        r3.setRecycleWhenDetach(false);
        r3.setCanRecycleWhenWindowInvisible(false);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById<RoundScaleI…ible(false)\n            }");
        this.c = r3;
        View r4 = r1.findViewById(R.id.im_channel_info_multi_cover);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.im_channel_info_multi_cover)");
        this.d = (MultipleCoverContainer) r4;
        View r5 = r1.findViewById(R.id.im_channel_info_title);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.im_channel_info_title)");
        this.e = (YYTextView) r5;
        View r6 = r1.findViewById(R.id.im_channel_info_content_switcher);
        TextSwitcher r7 = (TextSwitcher) r6;
        AnimationSet r8 = new AnimationSet(true);
        r8.addAnimation(new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f));
        r8.addAnimation(new AlphaAnimation(0.0f, 1.0f));
        r8.setDuration(680);
        r7.setInAnimation(r8);
        AnimationSet r9 = new AnimationSet(true);
        r9.addAnimation(new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f));
        r9.addAnimation(new AlphaAnimation(1.0f, 0.0f));
        r9.setDuration(680);
        r7.setOutAnimation(r9);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById<TextSwitche…      }\n                }");
        this.g = r7;
        View r10 = r1.findViewById(R.id.im_channel_info_content_tag);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.im_channel_info_content_tag)");
        this.f = (YYTextView) r10;
        View r11 = r1.findViewById(R.id.im_channel_info_unread_num);
        YYTextView r12 = (YYTextView) r11;
        Intrinsics.checkNotNullExpressionValue(r12, "inflate$lambda$7$lambda$5");
        com.yy.weight.extensions.k.H(r12);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById<YYTextView>…umberFont()\n            }");
        this.h = r12;
        View r13 = r1.findViewById(R.id.im_channel_info_do_not_disturb);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.im_channel_info_do_not_disturb)");
        this.i = r13;
        View r14 = r1.findViewById(R.id.im_channel_info_red_dot);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.im_channel_info_red_dot)");
        this.j = r14;
        r1.setOnClickListener(new a(this));
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r15 = (ViewGroup) r1;
        this.b = r15;
        return r15;
    }

    @KvoMethodAnnotation(name = "channel_cover", sourceClass = ChannelInfoComponent2Data.class)
    public final void channelCover(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "eventIntent");
        String r8 = CommonExtensionsKt.C((String) r7.o(), 0, 0, false, 7, null);
        if (Intrinsics.c(this.m, r8) == true) goto L9;
        d();
        RoundScaleImageView r0 = this.c;
        if (r0 != null) goto L7;
        Intrinsics.x("bgView");
        r0 = null;
    L7:
        com.yy.base.imageloader.g.M(r0, r8, R.drawable.ico_default_channel_cover);
        this.m = r8;
        return;
    }

    @KvoMethodAnnotation(name = "channel_member", sourceClass = ChannelInfoComponent2Data.class)
    public final void channelMemberList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        d();
    }

    @KvoMethodAnnotation(name = "channel_name", sourceClass = ChannelInfoComponent2Data.class)
    public final void channelNameChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        YYTextView r0 = this.e;
        if (r0 != null) goto L5;
        Intrinsics.x("titleView");
        r0 = null;
    L5:
        String r3 = (String) r2.o();
        if (r3 != null) goto L9;
        r3 = "";
    L9:
        r0.setText(r3);
    }

    @KvoMethodAnnotation(name = "do_not_disturb", sourceClass = ChannelInfoComponent2Data.class)
    public final void doNotDisturbChanged(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "eventIntent");
        Boolean r9 = (Boolean) r8.o();
        if (r9 != null) goto L5;
        r9 = Boolean.FALSE;
    L5:
        boolean r1 = true;
        int r4 = 0;
        View r6 = null;
        if (r9.booleanValue() == false) goto L25;
        View r10 = this.i;
        if (r10 != null) goto L10;
        Intrinsics.x("doNotDisturbView");
        r10 = null;
    L10:
        r10.setVisibility(0);
        YYTextView r11 = this.h;
        if (r11 != null) goto L13;
        Intrinsics.x("unreadNumView");
        r11 = null;
    L13:
        r11.setVisibility(8);
        View r12 = this.j;
        if (r12 != null) goto L16;
        Intrinsics.x("redDotView");
    L18:
        if (this.a.getChannelInfoComponent2Service().getData().getUnreadNumber() != 0) goto L21;
        r1 = false;
    L21:
        if (r1 == true) goto L24;
        r4 = 8;
    L24:
        r6.setVisibility(r4);
        return;
    L16:
        r6 = r12;
        goto L18
    L25:
        View r13 = this.i;
        if (r13 != null) goto L28;
        Intrinsics.x("doNotDisturbView");
        r13 = null;
    L28:
        r13.setVisibility(8);
        YYTextView r14 = this.h;
        if (r14 != null) goto L32;
        Intrinsics.x("unreadNumView");
        r14 = null;
    L32:
        if (this.a.getChannelInfoComponent2Service().getData().getUnreadNumber() != 0) goto L35;
        r1 = false;
    L35:
        if (r1 == true) goto L38;
        r4 = 8;
    L38:
        r14.setVisibility(r4);
        View r15 = this.j;
        if (r15 != null) goto L41;
        Intrinsics.x("redDotView");
    L42:
        r6.setVisibility(8);
        return;
    L41:
        r6 = r15;
        goto L42
    }

    @KvoMethodAnnotation(name = "msg_content", sourceClass = ChannelInfoComponent2Data.class)
    public final void msgContentChanged(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        CharSequence r6 = (CharSequence) r5.o();
        boolean r0 = false;
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        return;
    L12:
        if (Intrinsics.c(r6, this.l) == false) goto L15;
        return;
    L15:
        if (this.l.length() != 0) goto L17;
        r0 = true;
    L17:
        TextSwitcher r1 = null;
        if (r0 == false) goto L20;
    L27:
        TextSwitcher r3 = this.g;
        if (r3 != null) goto L30;
        Intrinsics.x("contentViewSwitcher");
    L31:
        r1.setCurrentText(r6);
    L32:
        this.l = r6;
        return;
    L30:
        r1 = r3;
        goto L31
    L20:
        if (Intrinsics.c(this.l.toString(), r6.toString()) == true) goto L27;
        TextSwitcher r4 = this.g;
        if (r4 != null) goto L25;
        Intrinsics.x("contentViewSwitcher");
    L26:
        r1.setText(r6);
        goto L32
    L25:
        r1 = r4;
        goto L26
    L5:
        if (r6.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @KvoMethodAnnotation(name = "msg_tag", sourceClass = ChannelInfoComponent2Data.class)
    public final void msgTagChanged(@NotNull com.yy.base.event.kvo.b r11) {
        Intrinsics.checkNotNullParameter(r11, "eventIntent");
        CharSequence r12 = (CharSequence) r11.o();
        TextSwitcher r0 = this.g;
        YYTextView r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("contentViewSwitcher");
        r0 = null;
    L5:
        int r3 = 0;
        if (r0.getChildCount() != 0) goto L9;
        com.yy.base.logger.m.d("ChannelInfoComponent2", "child count equal 0, something is wrong!!", new Object[0]);
        return;
    L9:
        TextSwitcher r1 = this.g;
        if (r1 != null) goto L12;
        Intrinsics.x("contentViewSwitcher");
        r1 = null;
    L12:
        View r4 = r1.getChildAt(0);
        Intrinsics.f(r4, "null cannot be cast to non-null type android.widget.TextView");
        int r5 = ((TextView) r4).getMaxLines();
        if (r12 != null) goto L15;
    L18:
        boolean r6 = true;
    L20:
        if (r6 == false) goto L62;
        YYTextView r7 = this.f;
        if (r7 != null) goto L25;
        Intrinsics.x("contentTagView");
        r7 = null;
    L25:
        if (r7.getVisibility() != 0) goto L27;
        boolean r8 = true;
    L29:
        if (r8 == true) goto L31;
        if (r5 == 2) goto L62;
    L31:
        ViewGroup r9 = this.b;
        if (r9 != null) goto L34;
        Intrinsics.x("root");
        r9 = null;
    L34:
        androidx.transition.x.b(r9);
        ViewGroup r10 = this.b;
        if (r10 != null) goto L37;
        Intrinsics.x("root");
        r10 = null;
    L37:
        AutoTransition r13 = new AutoTransition();
        TextSwitcher r14 = this.g;
        if (r14 != null) goto L40;
        Intrinsics.x("contentViewSwitcher");
        r14 = null;
    L40:
        r13.e(r14);
        YYTextView r15 = this.f;
        if (r15 != null) goto L43;
        Intrinsics.x("contentTagView");
        r15 = null;
    L43:
        r13.e(r15);
        androidx.transition.x.a(r10, r13);
        YYTextView r16 = this.f;
        if (r16 != null) goto L46;
        Intrinsics.x("contentTagView");
        r16 = null;
    L46:
        ViewGroup.LayoutParams r17 = r16.getLayoutParams();
        if (r17 == null) goto L50;
        r17.height = w0.d(1);
    L50:
        YYTextView r18 = this.f;
        if (r18 != null) goto L53;
        Intrinsics.x("contentTagView");
        r18 = null;
    L53:
        r18.setVisibility(4);
        TextSwitcher r19 = this.g;
        if (r19 != null) goto L56;
        Intrinsics.x("contentViewSwitcher");
        r19 = null;
    L56:
        int r20 = r19.getChildCount();
    L57:
        if (r3 >= r20) goto L109;
        TextSwitcher r21 = this.g;
        if (r21 != null) goto L61;
        Intrinsics.x("contentViewSwitcher");
        r21 = null;
    L61:
        View r22 = r21.getChildAt(r3);
        Intrinsics.f(r22, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) r22).setMaxLines(2);
        r3 = r3 + 1;
    L109:
        YYTextView r23 = this.f;
        if (r23 != null) goto L112;
        Intrinsics.x("contentTagView");
    L113:
        if (r12 != null) goto L115;
        r12 = "";
    L115:
        r2.setText(r12);
        return;
    L112:
        r2 = r23;
        goto L113
    L27:
        r8 = false;
    L62:
        if (r12 != null) goto L64;
    L67:
        boolean r24 = true;
    L68:
        if (r24 == true) goto L109;
        YYTextView r25 = this.f;
        if (r25 != null) goto L73;
        Intrinsics.x("contentTagView");
        r25 = null;
    L73:
        if (r25.getVisibility() != 0) goto L75;
        boolean r26 = true;
    L76:
        if (r26 == false) goto L78;
        if (r5 == 1) goto L109;
    L78:
        ViewGroup r27 = this.b;
        if (r27 != null) goto L81;
        Intrinsics.x("root");
        r27 = null;
    L81:
        androidx.transition.x.b(r27);
        ViewGroup r28 = this.b;
        if (r28 != null) goto L84;
        Intrinsics.x("root");
        r28 = null;
    L84:
        AutoTransition r29 = new AutoTransition();
        TextSwitcher r30 = this.g;
        if (r30 != null) goto L87;
        Intrinsics.x("contentViewSwitcher");
        r30 = null;
    L87:
        r29.e(r30);
        YYTextView r31 = this.f;
        if (r31 != null) goto L90;
        Intrinsics.x("contentTagView");
        r31 = null;
    L90:
        r29.e(r31);
        androidx.transition.x.a(r28, r29);
        YYTextView r32 = this.f;
        if (r32 != null) goto L93;
        Intrinsics.x("contentTagView");
        r32 = null;
    L93:
        ViewGroup.LayoutParams r33 = r32.getLayoutParams();
        if (r33 == null) goto L97;
        r33.height = -2;
    L97:
        YYTextView r34 = this.f;
        if (r34 != null) goto L100;
        Intrinsics.x("contentTagView");
        r34 = null;
    L100:
        r34.setVisibility(0);
        TextSwitcher r35 = this.g;
        if (r35 != null) goto L103;
        Intrinsics.x("contentViewSwitcher");
        r35 = null;
    L103:
        int r36 = r35.getChildCount();
    L104:
        if (r3 >= r36) goto L109;
        TextSwitcher r37 = this.g;
        if (r37 != null) goto L108;
        Intrinsics.x("contentViewSwitcher");
        r37 = null;
    L108:
        View r38 = r37.getChildAt(r3);
        Intrinsics.f(r38, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) r38).setMaxLines(1);
        r3 = r3 + 1;
        goto L104
    L75:
        r26 = false;
        goto L76
    L64:
        if (r12.length() == 0) goto L67;
        r24 = false;
        goto L68
    L15:
        if (r12.length() == 0) goto L18;
        r6 = false;
        goto L20
    }

    @Override // com.yy.hiyo.im.session.ui.window.chattab.page.channel.f
    public void onHide() {
        this.k.a();
    }

    @Override // com.yy.hiyo.im.session.ui.window.chattab.page.channel.f
    public void onShow() {
        this.k.d(this.a.getChannelInfoComponent2Service().getData());
        this.a.getChannelInfoComponent2Service().a();
    }

    @KvoMethodAnnotation(name = "unread_number", sourceClass = ChannelInfoComponent2Data.class)
    public final void unreadNumChanged(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "eventIntent");
        Integer r9 = (Integer) r8.o();
        if (r9 != null) goto L5;
    L11:
        String r10 = "";
    L12:
        YYTextView r0 = this.h;
        YYTextView r2 = null;
        if (r0 != null) goto L15;
        Intrinsics.x("unreadNumView");
        r0 = null;
    L15:
        r0.setText(r10);
        boolean r3 = true;
        int r5 = 0;
        if (this.a.getChannelInfoComponent2Service().getData().getDoNotDisturb() == false) goto L32;
        View r1 = this.j;
        if (r1 != null) goto L21;
        Intrinsics.x("redDotView");
        r1 = null;
    L21:
        if (r10.length() > 0) goto L24;
        r3 = false;
    L24:
        if (r3 == true) goto L27;
        r5 = 8;
    L27:
        r1.setVisibility(r5);
        YYTextView r11 = this.h;
        if (r11 != null) goto L30;
        Intrinsics.x("unreadNumView");
    L31:
        r2.setVisibility(8);
        return;
    L30:
        r2 = r11;
        goto L31
    L32:
        View r4 = this.j;
        if (r4 != null) goto L35;
        Intrinsics.x("redDotView");
        r4 = null;
    L35:
        r4.setVisibility(8);
        YYTextView r6 = this.h;
        if (r6 != null) goto L38;
        Intrinsics.x("unreadNumView");
    L40:
        if (r10.length() > 0) goto L43;
        r3 = false;
    L43:
        if (r3 == true) goto L46;
        r5 = 8;
    L46:
        r2.setVisibility(r5);
        return;
    L38:
        r2 = r6;
        goto L40
    L5:
        if (r9.intValue() <= 0) goto L11;
        if (r9.intValue() <= 99) goto L10;
        r10 = "99+";
        goto L12
    L10:
        r10 = String.valueOf(r9);
        goto L12
    }
}
