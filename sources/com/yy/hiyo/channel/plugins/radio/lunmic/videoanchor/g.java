package com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.carousel.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends com.yy.framework.core.k implements com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.b {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @Nullable
    private SearchUserWindow c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;
    private final f f;

    @NotNull
    private final a g;

    public static final class a implements e {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e
        public void onError(int r1, @Nullable String r2) {
            SearchUserWindow r3 = g.uO(this.a);
            if (r3 == null) goto L6;
            r3.Fc();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e
        public void onSuccess() {
            SearchUserWindow r0 = g.uO(this.a);
            if (r0 == null) goto L6;
            r0.Fc();
            return;
        }
    }

    public static final class b implements e {
        final /* synthetic */ g a;
        final /* synthetic */ UserInfoKS b;

        b(g r1, UserInfoKS r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(g r0, UserInfoKS r1) {
            b(r0, r1);
        }

        private static final void b(g r2, UserInfoKS r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$userInfo");
            ToastUtils.q(g.tO(r2), x0.l(R.string.tips_set_role_success, new Object[]{r3.nick}), 0);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e
        public void onError(int r4, @Nullable String r5) {
            if (r4 != ECode.ERR_NOT_VIDEO_PERMISSION.getValue()) goto L7;
            Context r6 = g.tO(this.a);
            int r7 = R.string.tips_no_video_permission_for_video_anchor;
        L5:
            ToastUtils.m(r6, r7, 0);
            return;
        L7:
            if (r4 != ECode.ERR_DUPLICATE_ANCHOR.getValue()) goto L9;
            r6 = g.tO(this.a);
            r7 = R.string.toast_already_video_anchor;
            goto L5
        L9:
            ToastUtils.q(g.tO(this.a), x0.l(R.string.tips_set_failed, new Object[]{this.b.nick}), 0);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e
        public void onSuccess() {
            final g r0 = this.a;
            final UserInfoKS r1 = this.b;
            u.X(new h(r0, r1), 500);
            this.a.n();
        }
    }

    public g(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.a = "";
        this.b = "";
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.f = (f) getServiceManager().U(f.class);
        this.g = new a(this);
    }

    public static final /* synthetic */ Context tO(g r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ SearchUserWindow uO(g r0) {
        return r0.c;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.b
    public void Hf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        this.b = r4;
        this.f.x5(true, r4, this.g);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.b
    public void N8(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "userInfo");
        this.f.X5(this.a, r4, new b(this, r4));
        RoomTrack.INSTANCE.anchorListSearchAddMemberClick();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.b
    public void Ok() {
        this.f.x5(false, this.b, this.g);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L14;
        String r6 = r5.getData().getString("cid", "");
        Intrinsics.checkNotNullExpressionValue(r6, "bundle.getString(Appbase…ntant.KEY_CHANNEL_ID, \"\")");
        this.a = r6;
        SearchUserWindow r7 = this.c;
        if (r7 == null) goto L12;
        this.mWindowMgr.p(false, r7);
    L12:
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.c = new SearchUserWindow(r1, this);
        this.d.d(this.f.a());
        this.mWindowMgr.r(this.c, true);
        return;
    L14:
        return;
    L5:
        if (r5.what != com.yy.appbase.a.d.A0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.b
    public void n() {
        this.mWindowMgr.p(true, this.c);
        this.c = null;
        this.f.WA();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.d.a();
        if (Intrinsics.c(this.c, r2) == false) goto L6;
        this.c = null;
        return;
    }

    @KvoMethodAnnotation(name = "searchUserResult", sourceClass = VideoAnchorModuleData.class)
    public final void updateSearchResult(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 == null) goto L8;
        SearchUserWindow r0 = this.c;
        if (r0 == null) goto L9;
        r0.setData(r3);
        return;
    L9:
        return;
    }
}
