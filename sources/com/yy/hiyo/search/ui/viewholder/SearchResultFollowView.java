package com.yy.hiyo.search.ui.viewholder;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.x0;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SearchResultFollowView extends FollowView {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Relation.values().length];
            r0[Relation.FOLLOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[Relation.FRIEND.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public SearchResultFollowView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    public void Ec(@NotNull Relation r2) {
        Intrinsics.checkNotNullParameter(r2, "followStatus");
        Ic(r2);
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    public void Ic(@NotNull Relation r7) {
        Intrinsics.checkNotNullParameter(r7, "followStatus");
        YYImageView r0 = (YYImageView) findViewById(R.id.icon_search_img);
        if (getTextStatus() == 2) goto L5;
    L15:
        r0.setVisibility(8);
        getFollowTv().setVisibility(0);
        getFollowImg().setVisibility(0);
        Bc(getFollowBg(), getFollowImgDrawable(), R.drawable.select_ffc102_bg, R.drawable.ico_follow);
    L16:
        getFollowTv().setText(x0.k(R.string.btn_profile_card_follow));
        return;
    L5:
        if (r7 != Relation.FOLLOW) goto L7;
    L8:
        getFollowImg().setVisibility(4);
        getFollowTv().setVisibility(4);
        r0.setVisibility(0);
        Bc(getFollowEachBg(), getFollowEachImgDrawable(), R.drawable.select_99d3d3d3_bg, R.drawable.ico_follow);
        int r8 = a.a[r7.ordinal()];
        if (r8 == 1) goto L13;
        if (r8 != 2) goto L16;
        int r9 = R.drawable.icon_follow_each_gray;
    L14:
        r0.setImageResource(r9);
        goto L16
    L13:
        r9 = R.drawable.icon_followed_gray;
        goto L14
    L7:
        if (r7 != Relation.FRIEND) goto L15;
        goto L8
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    public int getLayoutId() {
        return R.layout.layout_search_follow_view;
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void updateFollowStatus(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        super.updateFollowStatus(r2);
        if (getMIsNewUi() == false) goto L6;
        ((YYImageView) findViewById(R.id.icon_search_img)).setVisibility(8);
        return;
    }
}
