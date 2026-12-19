package com.yy.hiyo.moduleloader.fakeModules.im;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.base.interfaces.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ImSessionFakeModuleLoader$afterEnvInit$4$1$getDiscoverTab$1 extends BaseTab {
    private final int defaultIconRes;

    @NotNull
    private final BaseTab.Type type;

    public static final class a implements g {
        final /* synthetic */ Context a;

        a(Context r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.base.interfaces.g
        public void H8(int r1) {
            g.a.a(this, r1);
        }

        @Override // com.yy.hiyo.im.session.base.interfaces.g
        public void Q5(boolean r1) {
        }

        @Override // com.yy.hiyo.im.session.base.interfaces.g
        @NotNull
        public View getView() {
            return new View(this.a);
        }

        @Override // com.yy.hiyo.im.session.base.interfaces.g
        public void onDestroy() {
        }

        @Override // com.yy.hiyo.im.session.base.interfaces.g
        public void y1(boolean r1) {
        }
    }

    ImSessionFakeModuleLoader$afterEnvInit$4$1$getDiscoverTab$1() {
        this.defaultIconRes = R.drawable.icon_close_circle;
        this.type = BaseTab.Type.CHAT;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public g createPageView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new a(r2);
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    public int getDefaultIconRes() {
        return this.defaultIconRes;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public BaseTab.Type getType() {
        return this.type;
    }
}
