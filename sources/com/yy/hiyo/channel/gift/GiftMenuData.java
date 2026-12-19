package com.yy.hiyo.channel.gift;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class GiftMenuData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_gift_list")
    @NotNull
    private List<PackageGiftInfo> giftList;
    private boolean isReportLongClick;

    /* JADX INFO: renamed from: switch, reason: not valid java name */
    @KvoFieldAnnotation(name = "key_kvo_switch")
    private boolean f796switch;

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

    public GiftMenuData() {
        this.giftList = new ArrayList();
        this.isReportLongClick = true;
    }

    @NotNull
    public final List<PackageGiftInfo> getGiftList() {
        return this.giftList;
    }

    public final boolean getSwitch() {
        return this.f796switch;
    }

    public final boolean isReportLongClick() {
        return this.isReportLongClick;
    }

    public final void reset() {
        setSwitch(false);
        this.isReportLongClick = true;
        setGiftList(new ArrayList());
    }

    public final void setGiftList(@NotNull List<PackageGiftInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_gift_list", r2);
    }

    public final void setReportLongClick(boolean r1) {
        this.isReportLongClick = r1;
    }

    public final void setSwitch(boolean r2) {
        setValue("key_kvo_switch", Boolean.valueOf(r2));
    }
}
