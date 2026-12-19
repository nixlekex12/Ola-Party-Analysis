package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.PostDetailUserInfoView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.FamilyGroupView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewVideoPostDetail;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.TextSectionView;

/* JADX INFO: loaded from: classes6.dex */
public final class i1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final FamilyGroupView d;

    @NonNull
    public final PostDetailUserInfoView f;

    @NonNull
    public final TagViewNewVideoPostDetail g;

    @NonNull
    public final TagView h;

    @NonNull
    public final TextSectionView i;

    private i1(@NonNull View r1, @NonNull YYView r2, @NonNull YYLinearLayout r3, @NonNull FamilyGroupView r4, @NonNull PostDetailUserInfoView r5, @NonNull TagViewNewVideoPostDetail r6, @NonNull TagView r7, @NonNull TextSectionView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static i1 a(@NonNull View r11) {
        int r0 = R.id.contentBg;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r11, R.id.contentBg);
        if (r4 == null) goto L19;
        r0 = R.id.contentLayout;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.contentLayout);
        if (r5 == null) goto L19;
        r0 = R.id.familyGroupView;
        FamilyGroupView r6 = (FamilyGroupView) androidx.viewbinding.b.a(r11, R.id.familyGroupView);
        if (r6 == null) goto L19;
        r0 = R.id.postDetailBottomUserView;
        PostDetailUserInfoView r7 = (PostDetailUserInfoView) androidx.viewbinding.b.a(r11, R.id.postDetailBottomUserView);
        if (r7 == null) goto L19;
        r0 = R.id.tagNewStyleView;
        TagViewNewVideoPostDetail r8 = (TagViewNewVideoPostDetail) androidx.viewbinding.b.a(r11, R.id.tagNewStyleView);
        if (r8 == null) goto L19;
        r0 = R.id.tagView;
        TagView r9 = (TagView) androidx.viewbinding.b.a(r11, R.id.tagView);
        if (r9 == null) goto L19;
        r0 = R.id.textSectionView;
        TextSectionView r10 = (TextSectionView) androidx.viewbinding.b.a(r11, R.id.textSectionView);
        if (r10 == null) goto L19;
        return new i1(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_post_detail_item_video_post_info, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
