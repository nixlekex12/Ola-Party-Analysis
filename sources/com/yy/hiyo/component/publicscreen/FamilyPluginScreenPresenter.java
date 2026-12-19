package com.yy.hiyo.component.publicscreen;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FamilyPluginScreenPresenter extends BasicPublicScreenPresenter implements com.yy.hiyo.channel.cbase.publicscreen.callback.c {

    @NotNull
    public static final a N = null;

    @Nullable
    private static com.yy.hiyo.channel.base.service.e0 O;
    private boolean M;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@Nullable com.yy.hiyo.channel.base.service.e0 r1) {
            FamilyPluginScreenPresenter.Mh(r1);
        }
    }

    static {
        N = new a(null);
    }

    public FamilyPluginScreenPresenter() {
        this.M = true;
    }

    public static final /* synthetic */ void Mh(com.yy.hiyo.channel.base.service.e0 r0) {
        O = r0;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected boolean Gg() {
        return this.M;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.c
    public void Je(@NotNull String r2, @Nullable String r3, @Nullable String r4, long r5, @NotNull String r7, @Nullable BaseImMsg r8) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r7, "ext");
        ch(r2, r3, r4, r5, r7, r8);
    }

    public final void Nh(boolean r1) {
        this.M = r1;
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    public boolean Wf() {
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.publicscreen.callback.c
    @NotNull
    public com.yy.hiyo.channel.base.service.e0 getChannel() {
        com.yy.hiyo.channel.base.service.e0 r0 = O;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.c
    @Nullable
    public com.yy.hiyo.channel.base.service.j getChannel() {
        return getChannel();
    }

    @Override // com.yy.hiyo.component.publicscreen.BasicPublicScreenPresenter, com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    public int jg() {
        return 1;
    }

    @Override // com.yy.hiyo.component.publicscreen.BasicPublicScreenPresenter, com.yy.hiyo.component.publicscreen.PublicScreenPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        oh(null);
        super.onDestroy();
    }
}
