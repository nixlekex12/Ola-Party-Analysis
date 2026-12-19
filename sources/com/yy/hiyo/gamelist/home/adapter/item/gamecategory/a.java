package com.yy.hiyo.gamelist.home.adapter.item.gamecategory;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.b;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends b<GameCategoryItemData> {

    @NotNull
    private static final C1891a i = null;

    @NotNull
    private static final String j = null;

    @NotNull
    private final Function1<GameCategoryItemData, Unit> f;
    private final RecycleImageView g;
    private final YYTextView h;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.gamecategory.a$a, reason: collision with other inner class name */
    private static final class C1891a {
        private C1891a() {
        }

        public /* synthetic */ C1891a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new C1891a(null);
        String r0 = x1.s(30);
        Intrinsics.checkNotNullExpressionValue(r0, "getThumbnailPostfix(30)");
        j = r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull View r2, @NotNull Function1<? super GameCategoryItemData, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "onClickAction");
        super(r2);
        this.f = r3;
        this.g = (RecycleImageView) r2.findViewById(R.id.icon);
        this.h = (YYTextView) r2.findViewById(R.id.title);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((GameCategoryItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        J((GameCategoryItemData) r1);
    }

    protected void I(@NotNull GameCategoryItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.A(r4);
        this.itemView.setBackground(r4.getCardBgColor());
        int r0 = (this.itemView.getLayoutParams().width * 3) / 10;
        this.g.getLayoutParams().width = r0;
        this.g.getLayoutParams().height = r0;
        RecycleImageView r1 = this.g;
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.Notification.ICON);
        k.s(r1, r4.getIconUrl() + j);
        this.h.setText(r4.getTitle());
    }

    protected void J(@NotNull GameCategoryItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.C(r2);
        this.f.invoke(r2);
    }
}
