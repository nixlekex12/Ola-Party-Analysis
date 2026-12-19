package com.yy.hiyo.me.base.ola;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MineWalletData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "amount")
    private long amount;

    @KvoFieldAnnotation(name = RemoteMessageConst.DATA)
    @Nullable
    private GetActivityBannerInfoRsp data;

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

    public MineWalletData() {
        this.amount = -1;
    }

    public final long getAmount() {
        return this.amount;
    }

    @Nullable
    public final GetActivityBannerInfoRsp getData() {
        return this.data;
    }

    public final void setAmount(long r1) {
        this.amount = r1;
    }

    public final void setData(@Nullable GetActivityBannerInfoRsp r1) {
        this.data = r1;
    }
}
