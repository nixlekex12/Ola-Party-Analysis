package com.yy.hiyo.linkmic;

import android.os.Bundle;
import android.os.Message;
import androidx.annotation.Keep;
import androidx.lifecycle.LiveData;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.linkmic.base.e;
import com.yy.hiyo.linkmic.base.f;
import com.yy.hiyo.linkmic.base.g;
import com.yy.hiyo.linkmic.data.LinkMicDataManager;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.channel.srv.mgr.Notify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@SourceDebugExtension
public final class LinkMicService implements com.yy.hiyo.linkmic.base.d {

    @NotNull
    public static final a Companion = null;

    @NotNull
    public static final String LINK_MIC_TAG = "FTLinkMic";

    @NotNull
    public static final String TAG = "LinkMicService";

    @Nullable
    private WeakReference<e> mCurrentLinkMicHandlerRef;

    @NotNull
    private final j mLinkMicDataManager$delegate;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public LinkMicService() {
        this.mLinkMicDataManager$delegate = k.b(LinkMicService$mLinkMicDataManager$2.INSTANCE);
    }

    private final LinkMicDataManager getMLinkMicDataManager() {
        return (LinkMicDataManager) this.mLinkMicDataManager$delegate.getValue();
    }

    @Override // com.yy.hiyo.linkmic.base.d
    public void cleanLinkMicHandler() {
        this.mCurrentLinkMicHandlerRef = null;
    }

    @Override // com.yy.hiyo.linkmic.base.d
    @NotNull
    public LiveData<Long> getAnchorLinkMicPrice(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        return getMLinkMicDataManager().b(r2).l();
    }

    @Override // com.yy.hiyo.linkmic.base.d
    @NotNull
    public LiveData<Long> getLatestWaitingUser(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        return getMLinkMicDataManager().b(r2).D();
    }

    @Override // com.yy.hiyo.linkmic.base.d
    @Nullable
    public e getLinkMicHandler(@NotNull com.yy.hiyo.linkmic.base.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        WeakReference<e> r0 = this.mCurrentLinkMicHandlerRef;
        if (r0 == null) goto L9;
        e r1 = r0.get();
        if (r1 == null) goto L9;
        if (Intrinsics.c(r1.B0(), r4.b()) == false) goto L9;
        return r1;
    L9:
        WeakReference<e> r2 = new WeakReference(new LinkMicHandler(getMLinkMicDataManager(), r4));
        this.mCurrentLinkMicHandlerRef = r2;
        return r2.get();
    }

    @Override // com.yy.hiyo.linkmic.base.d
    @NotNull
    public LiveData<Set<Long>> getWaitingListData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        return getMLinkMicDataManager().b(r2).r();
    }

    @Override // com.yy.hiyo.linkmic.base.d
    @NotNull
    public List<Long> getWaitingUsers(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        return getMLinkMicDataManager().b(r2).k();
    }

    @Override // com.yy.hiyo.linkmic.base.d
    public void handleLeaveRoomNotify(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        WeakReference<e> r0 = this.mCurrentLinkMicHandlerRef;
        if (r0 == null) goto L8;
        if (r0 == null) goto L6;
        e r1 = r0.get();
    L7:
        if (r1 == null) goto L8;
    L9:
        WeakReference<e> r2 = this.mCurrentLinkMicHandlerRef;
        if (r2 == null) goto L18;
        e r3 = r2.get();
        if (r3 != null) goto L14;
        return;
    L14:
        if (Intrinsics.c(r3.B0(), r5) == false) goto L16;
        getMLinkMicDataManager().d(r5, r6);
        return;
    L16:
        m.d(TAG, "LinkMicHandler not exist, cid:" + r5, new Object[0]);
        return;
    L18:
        return;
    L6:
        r1 = null;
    L8:
        m.d(TAG, "LinkMicHandler not exist", new Object[0]);
        goto L9
    }

    @Override // com.yy.hiyo.linkmic.base.d
    public void handleNotify(@NotNull String r5, int r6, @NotNull Notify r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r7, "notify");
        WeakReference<e> r0 = this.mCurrentLinkMicHandlerRef;
        if (r0 == null) goto L8;
        if (r0 == null) goto L6;
        e r1 = r0.get();
    L7:
        if (r1 == null) goto L8;
    L9:
        WeakReference<e> r2 = this.mCurrentLinkMicHandlerRef;
        if (r2 == null) goto L18;
        e r3 = r2.get();
        if (r3 != null) goto L14;
        return;
    L14:
        if (Intrinsics.c(r3.B0(), r5) == false) goto L16;
        getMLinkMicDataManager().e(r5, r6, r7);
        return;
    L16:
        m.d(TAG, "LinkMicHandler not exist, cid:" + r5, new Object[0]);
        return;
    L18:
        return;
    L6:
        r1 = null;
    L8:
        m.d(TAG, "LinkMicHandler not exist", new Object[0]);
        goto L9
    }

    public void isCurrentLinkingMic(@NotNull String r3, @NotNull final g r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        getMLinkMicDataManager().b(r3).d(r3, new AnonymousClass1(r4));
    }

    @Override // com.yy.hiyo.linkmic.base.d
    public void isSupportLinkMic(long r1, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (com.yy.base.env.a.c() == false) goto L5;
        String r2 = "key_isSupportLinkMicHago";
    L6:
        r3.a(d1.g(r2, false), 0);
        return;
    L5:
        r2 = "key_isSupportLinkMic";
        goto L6
    }

    @Override // com.yy.hiyo.linkmic.base.d
    public boolean isSupportLinkMic() {
        return true;
    }

    @Override // com.yy.hiyo.linkmic.base.d
    public void openRechargeDialog(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        com.yy.hiyo.channel.base.service.j r0 = ((l) ServiceManagerProxy.getService(l.class)).tm(r6);
        if (r0 != null) goto L6;
        m.d(TAG, "openRechargeDialog return!", new Object[0]);
        return;
    L6:
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        String r3 = r0.R2().yf().getPluginId();
        r2.putString("gid", r3);
        r2.putString("gameId", r3);
        r2.putString("roomId", r6);
        r2.putInt("plugin_type", r0.R2().yf().mode);
        r2.putBoolean("is_on_seat", r0.T2().W8());
        r2.putInt("fromType", AdError.CACHE_ERROR_CODE);
        r2.putInt("recharge_dialog_act_type", 1);
        r1.setData(r2);
        r1.what = com.yy.appbase.a.a;
        v.r().v(r1);
    }

    @Override // com.yy.hiyo.linkmic.base.d
    public void showPayErrorToast(boolean r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        m.l(TAG, "showPayErrorToast: " + r5, new Object[0]);
        if (r4 == false) goto L5;
        ToastUtils.n(com.yy.base.g.b, x0.k(R.string.tips_link_mic_pay_anchor_link_error));
        return;
    L5:
        ToastUtils.n(com.yy.base.g.b, x0.k(R.string.tips_link_mic_pay_link_error));
        openRechargeDialog(r5);
    }
}
