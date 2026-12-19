package com.yy.im.module.room.game.partygame;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.im.module.room.game.e;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends BaseItemBinder.ViewHolder<com.yy.im.module.room.game.partygame.a> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final YYFrameLayout b;

    @NotNull
    private final RoundImageView c;
    private final YYTextView d;
    private final int f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public static final /* synthetic */ YYFrameLayout s(c r0) {
        return r0.b;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        e.a.e(getData().b(), this.b);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        e.a.d(getData().b(), this.b, this.c);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.im.module.room.game.partygame.a r1) {
        t(r1);
    }

    public void t(@NotNull com.yy.im.module.room.game.partygame.a r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        g.R(this.c, CommonExtensionsKt.C(r8.a(), this.f, 0, false, 6, null), R.drawable.icon_default_photo);
        this.d.setText(r8.c());
    }
}
