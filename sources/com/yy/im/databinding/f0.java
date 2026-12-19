package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.im.chatim.ui.VirtualGameContainer;
import com.yy.im.module.room.InputLayout;
import com.yy.im.module.room.SingleUserIMTitleLayout;
import com.yy.im.module.room.post.PostQuoteView;
import com.yy.im.module.room.widget.AiFreeView;
import com.yy.im.module.room.widget.ChatBottomEmotionGuideLayout;
import com.yy.im.ui.widget.PlaceHolderView;

/* JADX INFO: loaded from: classes9.dex */
public final class f0 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final AiFreeView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYFrameLayout d;

    @NonNull
    public final YYRelativeLayout f;

    @NonNull
    public final VirtualGameContainer g;

    @NonNull
    public final YYFrameLayout h;

    @NonNull
    public final YYFrameLayout i;

    @NonNull
    public final YYConstraintLayout j;

    @NonNull
    public final YYView k;

    @NonNull
    public final YYFrameLayout l;

    @NonNull
    public final SingleUserIMTitleLayout m;

    @NonNull
    public final InputLayout n;

    @NonNull
    public final YYLinearLayout o;

    @NonNull
    public final ViewStub p;

    @NonNull
    public final PlaceHolderView q;

    @NonNull
    public final YYFrameLayout r;

    @NonNull
    public final YYRecyclerView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYView u;

    @NonNull
    public final ChatBottomEmotionGuideLayout v;

    @NonNull
    public final PostQuoteView w;

    @NonNull
    public final YYView x;

    private f0(@NonNull YYRelativeLayout r3, @NonNull AiFreeView r4, @NonNull YYImageView r5, @NonNull YYFrameLayout r6, @NonNull YYRelativeLayout r7, @NonNull VirtualGameContainer r8, @NonNull YYFrameLayout r9, @NonNull YYFrameLayout r10, @NonNull YYConstraintLayout r11, @NonNull YYView r12, @NonNull YYFrameLayout r13, @NonNull SingleUserIMTitleLayout r14, @NonNull InputLayout r15, @NonNull YYLinearLayout r16, @NonNull ViewStub r17, @NonNull PlaceHolderView r18, @NonNull YYFrameLayout r19, @NonNull YYRecyclerView r20, @NonNull YYTextView r21, @NonNull YYView r22, @NonNull ChatBottomEmotionGuideLayout r23, @NonNull PostQuoteView r24, @NonNull YYView r25) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
        this.s = r20;
        this.t = r21;
        this.u = r22;
        this.v = r23;
        this.w = r24;
        this.x = r25;
    }

    @NonNull
    public static f0 a(@NonNull View r27) {
        int r1 = R.id.aiFreeView;
        AiFreeView r5 = (AiFreeView) androidx.viewbinding.b.a(r27, R.id.aiFreeView);
        if (r5 == null) goto L47;
        r1 = R.id.btnHiGuide;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r27, R.id.btnHiGuide);
        if (r6 == null) goto L47;
        r1 = R.id.flGameGuide;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r27, R.id.flGameGuide);
        if (r7 == null) goto L47;
        YYRelativeLayout r8 = (YYRelativeLayout) r27;
        r1 = R.id.gameContainer;
        VirtualGameContainer r9 = (VirtualGameContainer) androidx.viewbinding.b.a(r27, R.id.gameContainer);
        if (r9 == null) goto L47;
        r1 = R.id.giftBigEffectLayer;
        YYFrameLayout r10 = (YYFrameLayout) androidx.viewbinding.b.a(r27, R.id.giftBigEffectLayer);
        if (r10 == null) goto L47;
        r1 = R.id.giftLayer;
        YYFrameLayout r11 = (YYFrameLayout) androidx.viewbinding.b.a(r27, R.id.giftLayer);
        if (r11 == null) goto L47;
        r1 = R.id.giftSmallEffectLayer;
        YYConstraintLayout r12 = (YYConstraintLayout) androidx.viewbinding.b.a(r27, R.id.giftSmallEffectLayer);
        if (r12 == null) goto L47;
        r1 = R.id.im_input_line;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r27, R.id.im_input_line);
        if (r13 == null) goto L47;
        r1 = R.id.im_see_more_layout;
        YYFrameLayout r14 = (YYFrameLayout) androidx.viewbinding.b.a(r27, R.id.im_see_more_layout);
        if (r14 == null) goto L47;
        r1 = R.id.im_title_layout;
        SingleUserIMTitleLayout r15 = (SingleUserIMTitleLayout) androidx.viewbinding.b.a(r27, R.id.im_title_layout);
        if (r15 == null) goto L47;
        r1 = R.id.input_layout;
        InputLayout r16 = (InputLayout) androidx.viewbinding.b.a(r27, R.id.input_layout);
        if (r16 == null) goto L47;
        r1 = R.id.llyt_im_bottom;
        YYLinearLayout r17 = (YYLinearLayout) androidx.viewbinding.b.a(r27, R.id.llyt_im_bottom);
        if (r17 == null) goto L47;
        r1 = R.id.mGameIconGuide;
        ViewStub r18 = (ViewStub) androidx.viewbinding.b.a(r27, R.id.mGameIconGuide);
        if (r18 == null) goto L47;
        r1 = R.id.placeholder_in_chatroom;
        PlaceHolderView r19 = (PlaceHolderView) androidx.viewbinding.b.a(r27, R.id.placeholder_in_chatroom);
        if (r19 == null) goto L47;
        r1 = R.id.recordLayer;
        YYFrameLayout r20 = (YYFrameLayout) androidx.viewbinding.b.a(r27, R.id.recordLayer);
        if (r20 == null) goto L47;
        r1 = R.id.rv_chat;
        YYRecyclerView r21 = (YYRecyclerView) androidx.viewbinding.b.a(r27, R.id.rv_chat);
        if (r21 == null) goto L47;
        r1 = R.id.tv_unread_counts;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r27, R.id.tv_unread_counts);
        if (r22 == null) goto L47;
        r1 = R.id.view_click;
        YYView r23 = (YYView) androidx.viewbinding.b.a(r27, R.id.view_click);
        if (r23 == null) goto L47;
        r1 = R.id.view_emotion_guide;
        ChatBottomEmotionGuideLayout r24 = (ChatBottomEmotionGuideLayout) androidx.viewbinding.b.a(r27, R.id.view_emotion_guide);
        if (r24 == null) goto L47;
        r1 = R.id.view_post_quote;
        PostQuoteView r25 = (PostQuoteView) androidx.viewbinding.b.a(r27, R.id.view_post_quote);
        if (r25 == null) goto L47;
        r1 = R.id.view_space_shadow;
        YYView r26 = (YYView) androidx.viewbinding.b.a(r27, R.id.view_space_shadow);
        if (r26 == null) goto L47;
        return new f0(r8, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
    L47:
        throw new NullPointerException("Missing required view with ID: ".concat(r27.getResources().getResourceName(r1)));
    }

    @NonNull
    public static f0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_main_im_room_new, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
