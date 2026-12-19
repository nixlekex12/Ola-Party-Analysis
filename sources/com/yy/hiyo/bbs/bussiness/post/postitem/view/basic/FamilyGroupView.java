package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyGroupView extends YYConstraintLayout {

    @NotNull
    private final RoundConerImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final AvatarOverLayViews g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final RecycleImageView i;

    @NotNull
    private Style j;

    public static final enum Style extends Enum<Style> {
        private static final /* synthetic */ Style[] $VALUES = null;
        public static final Style DARK = null;
        public static final Style LIGHT = null;

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{LIGHT, DARK};
        }

        static {
            LIGHT = new Style("LIGHT", 0);
            DARK = new Style("DARK", 1);
            $VALUES = $values();
        }

        private Style(String r1, int r2) {
            super(r1, r2);
        }

        public static Style valueOf(String r1) {
            return (Style) Enum.valueOf(Style.class, r1);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }
    }

    @JvmOverloads
    public FamilyGroupView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FamilyGroupView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.j = Style.LIGHT;
        LayoutInflater.from(r2).inflate(R.layout.layout_friend_group_item, this, true);
        View r5 = findViewById(R.id.ivAvatar);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.ivAvatar)");
        this.d = (RoundConerImageView) r5;
        View r6 = findViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tvTitle)");
        this.f = (YYTextView) r6;
        View r7 = findViewById(R.id.avatars);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.avatars)");
        this.g = (AvatarOverLayViews) r7;
        View r8 = findViewById(R.id.tvDescPeople);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.tvDescPeople)");
        this.h = (YYTextView) r8;
        View r9 = findViewById(R.id.icon_more);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.icon_more)");
        this.i = (RecycleImageView) r9;
        r3(this.j);
    }

    public /* synthetic */ FamilyGroupView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3(@NotNull Style r4) {
        Intrinsics.checkNotNullParameter(r4, "style");
        this.j = r4;
        if (r4 != Style.LIGHT) goto L7;
        setBackground(x0.e(R.drawable.bbs_friend_group_white));
        ((YYTextView) findViewById(R.id.tvTitle)).setTextColor(x0.b(R.color.black_0b0505));
        RecycleImageView r5 = (RecycleImageView) findViewById(R.id.icon_more);
        int r0 = R.drawable.ic_friend_group_more_black;
    L5:
        r5.setImageDrawable(x0.e(r0));
        return;
    L7:
        if (r4 != Style.DARK) goto L10;
        setBackground(x0.e(R.drawable.bbs_friend_group_black));
        ((YYTextView) findViewById(R.id.tvTitle)).setTextColor(x0.b(R.color.white));
        r5 = (RecycleImageView) findViewById(R.id.icon_more);
        r0 = R.drawable.ic_friend_group_more_white;
        goto L5
    }

    public final void setData(@NotNull BasePostInfo.c r4) {
        Intrinsics.checkNotNullParameter(r4, "groupData");
        com.yy.base.imageloader.g.R(this.d, r4.a(), R.drawable.ico_default_channel_cover);
        this.f.setText(r4.c());
        this.h.setText(r4.d());
        this.g.setAvatarUrls(r4.e());
    }
}
