package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.widget.MaxHeightRecyclerView;
import com.yy.hiyo.bbs.widget.ScrollMentionEditText;
import com.yy.weight.bubble.BubbleTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class k2 implements androidx.viewbinding.a {

    @NonNull
    public final YYImageView A;

    @NonNull
    public final RecycleImageView B;

    @NonNull
    public final CardView C;

    @NonNull
    public final YYImageView D;

    @NonNull
    public final BubbleTextView E;

    @NonNull
    public final YYImageView F;

    @NonNull
    public final YYLinearLayout G;

    @NonNull
    public final YYTextView H;

    @NonNull
    public final CheckBox I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NonNull
    public final YYFrameLayout f915J;

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYScrollView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final MaxHeightRecyclerView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final ViewStub i;

    @NonNull
    public final ViewStub j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final ScrollMentionEditText o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final Group q;

    @NonNull
    public final YYImageView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYImageView t;

    @NonNull
    public final YYLinearLayout u;

    @NonNull
    public final YYFrameLayout v;

    @NonNull
    public final YYRecyclerView w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYTextView y;

    @NonNull
    public final Group z;

    private k2(@NonNull YYConstraintLayout r3, @NonNull YYScrollView r4, @NonNull YYTextView r5, @NonNull YYView r6, @NonNull YYView r7, @NonNull MaxHeightRecyclerView r8, @NonNull YYImageView r9, @NonNull ViewStub r10, @NonNull ViewStub r11, @NonNull YYConstraintLayout r12, @NonNull YYTextView r13, @NonNull YYImageView r14, @NonNull YYImageView r15, @NonNull ScrollMentionEditText r16, @NonNull YYTextView r17, @NonNull Group r18, @NonNull YYImageView r19, @NonNull YYTextView r20, @NonNull YYImageView r21, @NonNull YYLinearLayout r22, @NonNull YYFrameLayout r23, @NonNull YYRecyclerView r24, @NonNull YYTextView r25, @NonNull YYTextView r26, @NonNull Group r27, @NonNull YYImageView r28, @NonNull RecycleImageView r29, @NonNull CardView r30, @NonNull YYImageView r31, @NonNull BubbleTextView r32, @NonNull YYImageView r33, @NonNull YYLinearLayout r34, @NonNull YYTextView r35, @NonNull CheckBox r36, @NonNull YYFrameLayout r37) {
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
        this.y = r26;
        this.z = r27;
        this.A = r28;
        this.B = r29;
        this.C = r30;
        this.D = r31;
        this.E = r32;
        this.F = r33;
        this.G = r34;
        this.H = r35;
        this.I = r36;
        this.f915J = r37;
    }

    @NonNull
    public static k2 a(@NonNull View r39) {
        int r1 = R.id.contentSv;
        YYScrollView r5 = (YYScrollView) androidx.viewbinding.b.a(r39, R.id.contentSv);
        if (r5 == null) goto L71;
        r1 = R.id.mActivityTagGuide;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r39, R.id.mActivityTagGuide);
        if (r6 == null) goto L71;
        r1 = R.id.mDivider;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r39, R.id.mDivider);
        if (r7 == null) goto L71;
        r1 = R.id.mDivider3;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r39, R.id.mDivider3);
        if (r8 == null) goto L71;
        r1 = R.id.mHotTagList;
        MaxHeightRecyclerView r9 = (MaxHeightRecyclerView) androidx.viewbinding.b.a(r39, R.id.mHotTagList);
        if (r9 == null) goto L71;
        r1 = R.id.mPublishAt;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r39, R.id.mPublishAt);
        if (r10 == null) goto L71;
        r1 = R.id.mPublishAudioPreviewViewStub;
        ViewStub r11 = (ViewStub) androidx.viewbinding.b.a(r39, R.id.mPublishAudioPreviewViewStub);
        if (r11 == null) goto L71;
        r1 = R.id.mPublishAudioViewStub;
        ViewStub r12 = (ViewStub) androidx.viewbinding.b.a(r39, R.id.mPublishAudioViewStub);
        if (r12 == null) goto L71;
        YYConstraintLayout r13 = (YYConstraintLayout) r39;
        r1 = R.id.mPublishBBSTitle;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r39, R.id.mPublishBBSTitle);
        if (r14 == null) goto L71;
        r1 = R.id.mPublishBack;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r39, R.id.mPublishBack);
        if (r15 == null) goto L71;
        r1 = R.id.mPublishCloseIme;
        YYImageView r16 = (YYImageView) androidx.viewbinding.b.a(r39, R.id.mPublishCloseIme);
        if (r16 == null) goto L71;
        r1 = R.id.mPublishContent;
        ScrollMentionEditText r17 = (ScrollMentionEditText) androidx.viewbinding.b.a(r39, R.id.mPublishContent);
        if (r17 == null) goto L71;
        r1 = R.id.mPublishContentNumTextView;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r39, R.id.mPublishContentNumTextView);
        if (r18 == null) goto L71;
        r1 = R.id.mPublishEditTvGroup;
        Group r19 = (Group) androidx.viewbinding.b.a(r39, R.id.mPublishEditTvGroup);
        if (r19 == null) goto L71;
        r1 = R.id.mPublishImageIcon;
        YYImageView r20 = (YYImageView) androidx.viewbinding.b.a(r39, R.id.mPublishImageIcon);
        if (r20 == null) goto L71;
        r1 = R.id.mPublishLocation;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r39, R.id.mPublishLocation);
        if (r21 == null) goto L71;
        r1 = R.id.mPublishLocationClose;
        YYImageView r22 = (YYImageView) androidx.viewbinding.b.a(r39, R.id.mPublishLocationClose);
        if (r22 == null) goto L71;
        r1 = R.id.mPublishLocationLayout;
        YYLinearLayout r23 = (YYLinearLayout) androidx.viewbinding.b.a(r39, R.id.mPublishLocationLayout);
        if (r23 == null) goto L71;
        r1 = R.id.mPublishMediaLayout;
        YYFrameLayout r24 = (YYFrameLayout) androidx.viewbinding.b.a(r39, R.id.mPublishMediaLayout);
        if (r24 == null) goto L71;
        r1 = R.id.mPublishPhotos;
        YYRecyclerView r25 = (YYRecyclerView) androidx.viewbinding.b.a(r39, R.id.mPublishPhotos);
        if (r25 == null) goto L71;
        r1 = R.id.mPublishPost;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r39, R.id.mPublishPost);
        if (r26 == null) goto L71;
        r1 = R.id.mPublishSyncChannel;
        YYTextView r27 = (YYTextView) androidx.viewbinding.b.a(r39, R.id.mPublishSyncChannel);
        if (r27 == null) goto L71;
        r1 = R.id.mPublishSyncView;
        Group r28 = (Group) androidx.viewbinding.b.a(r39, R.id.mPublishSyncView);
        if (r28 == null) goto L71;
        r1 = R.id.mPublishTopic;
        YYImageView r29 = (YYImageView) androidx.viewbinding.b.a(r39, R.id.mPublishTopic);
        if (r29 == null) goto L71;
        r1 = R.id.mPublishVideo;
        RecycleImageView r30 = (RecycleImageView) androidx.viewbinding.b.a(r39, R.id.mPublishVideo);
        if (r30 == null) goto L71;
        r1 = R.id.mPublishVideoLayout;
        CardView r31 = (CardView) androidx.viewbinding.b.a(r39, R.id.mPublishVideoLayout);
        if (r31 == null) goto L71;
        r1 = R.id.mPublishVoice;
        YYImageView r32 = (YYImageView) androidx.viewbinding.b.a(r39, R.id.mPublishVoice);
        if (r32 == null) goto L71;
        r1 = R.id.mPublishWaringText;
        BubbleTextView r33 = (BubbleTextView) androidx.viewbinding.b.a(r39, R.id.mPublishWaringText);
        if (r33 == null) goto L71;
        r1 = R.id.mPublishWaringTextCloseBtn;
        YYImageView r34 = (YYImageView) androidx.viewbinding.b.a(r39, R.id.mPublishWaringTextCloseBtn);
        if (r34 == null) goto L71;
        r1 = R.id.mSelectCoverLayout;
        YYLinearLayout r35 = (YYLinearLayout) androidx.viewbinding.b.a(r39, R.id.mSelectCoverLayout);
        if (r35 == null) goto L71;
        r1 = R.id.mVideoCoverSelectTips;
        YYTextView r36 = (YYTextView) androidx.viewbinding.b.a(r39, R.id.mVideoCoverSelectTips);
        if (r36 == null) goto L71;
        r1 = R.id.onlySyncChannel;
        CheckBox r37 = (CheckBox) androidx.viewbinding.b.a(r39, R.id.onlySyncChannel);
        if (r37 == null) goto L71;
        r1 = R.id.publishWindowChannelShareContainer;
        YYFrameLayout r38 = (YYFrameLayout) androidx.viewbinding.b.a(r39, R.id.publishWindowChannelShareContainer);
        if (r38 == null) goto L71;
        return new k2(r13, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38);
    L71:
        throw new NullPointerException("Missing required view with ID: ".concat(r39.getResources().getResourceName(r1)));
    }

    @NonNull
    public static k2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.publish_bbs_main_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
