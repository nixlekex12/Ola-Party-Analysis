package com.yy.hiyo.channel.component.act;

import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class BaseActWebPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @Nullable
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b h;

    @NotNull
    private com.yy.hiyo.channel.component.act.webact.data.b i;

    public static final class a implements com.yy.hiyo.channel.component.act.webact.data.b {
        final /* synthetic */ BaseActWebPresenter a;

        a(BaseActWebPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.web.b
        @Nullable
        public c0 getService() {
            return ServiceManagerProxy.d();
        }

        @Override // com.yy.hiyo.channel.component.act.webact.data.b
        public void lg(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r3, "webId");
            this.a.lf(r3, r2);
        }

        @Override // com.yy.appbase.web.b
        public boolean yl(@NotNull Message r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            v.r().v(r2);
            return true;
        }
    }

    public BaseActWebPresenter() {
        this.i = new a(this);
    }

    @NotNull
    public List<com.yy.hiyo.wallet.base.bean.c> jf(@Nullable List<? extends ActivityAction> r10) {
        ArrayList r0 = new ArrayList();
        if (r10 == null) goto L18;
        Iterator<? extends ActivityAction> r11 = r10.iterator();
    L6:
        if (r11.hasNext() == false) goto L18;
        ActivityAction r1 = r11.next();
        if (TextUtils.isEmpty(r1.tabIcon) == true) goto L12;
        String r2 = r1.tabIcon;
    L10:
        String r8 = r2;
        int r4 = r1.originType;
        String r5 = r1.linkUrl;
        Intrinsics.checkNotNullExpressionValue(r5, "activityAction.linkUrl");
        ActivityAction.LinkShowType r6 = r1.linkType;
        Intrinsics.checkNotNullExpressionValue(r6, "activityAction.linkType");
        Boolean r3 = r1.disableTab;
        Intrinsics.checkNotNullExpressionValue(r3, "activityAction.disableTab");
        r0.add(new com.yy.hiyo.channel.cbase.tools.actweb.data.a(r4, r5, r6, r3.booleanValue(), r8));
        goto L6
    L12:
        if (r1.pictureType == ActivityAction.PictureType.IMAGE) goto L14;
    L16:
        r2 = r1.lowEndUrl;
        goto L10
    L14:
        if (TextUtils.isEmpty(r1.iconUrl) == true) goto L16;
        r2 = r1.iconUrl;
    L18:
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b kf() {
        if (this.h != null) goto L12;
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r0 = new com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b(null);
        if (getChannel().t3().S1() == false) goto L7;
    L10:
        boolean r1 = true;
    L11:
        r0.f(r1);
        r0.g(this.i);
        this.h = r0;
        goto L12
    L7:
        if (getChannel().t3().N() == true) goto L10;
        r1 = false;
    L12:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r2 = this.h;
        Intrinsics.e(r2);
        return r2;
    }

    public void lf(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "webId");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        com.yy.hiyo.channel.cbase.tools.actweb.data.b r0 = new com.yy.hiyo.channel.cbase.tools.actweb.data.b();
        r0.c(r2);
        r0.d(r3);
        v.r().e(com.yy.hiyo.channel.cbase.d.y, r0);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.b r0 = this.h;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        this.h = null;
    }
}
