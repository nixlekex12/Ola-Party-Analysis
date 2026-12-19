package com.yy.hiyo.wallet.base.expiration.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChangeFaceUserData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_gift_expiration")
    @NotNull
    private List<ChangeFaceGiftItemInfo> giftList;

    @NotNull
    private final UserInfoKS userInfo;

    @KvoFieldAnnotation(name = "key_gift_using")
    @Nullable
    private ChangeFaceGiftItemInfo using;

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

    public ChangeFaceUserData(@NotNull UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r2, "userInfo");
        this.userInfo = r2;
        this.giftList = new ArrayList();
    }

    @NotNull
    public final List<ChangeFaceGiftItemInfo> getGiftList() {
        return this.giftList;
    }

    @NotNull
    public final UserInfoKS getUserInfo() {
        return this.userInfo;
    }

    @Nullable
    public final ChangeFaceGiftItemInfo getUsing() {
        return this.using;
    }

    public final void setGiftList(@NotNull List<ChangeFaceGiftItemInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_gift_expiration", r2);
    }

    public final void setUsing(@Nullable ChangeFaceGiftItemInfo r2) {
        setValue("key_gift_using", r2);
    }
}
