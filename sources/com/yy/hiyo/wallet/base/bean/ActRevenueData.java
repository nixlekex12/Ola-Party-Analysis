package com.yy.hiyo.wallet.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.GiftPanelAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ActRevenueData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_act_revenue")
    @NotNull
    private List<c> actWebData;

    @NotNull
    private final GiftPanelAction rechargeActData;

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

    public ActRevenueData() {
        this.actWebData = new ArrayList();
        GiftPanelAction r0 = new GiftPanelAction();
        r0.id = 999999;
        r0.pictureType = ActivityAction.PictureType.IMAGE_TITLE;
        r0.iconUrl = com.yy.hiyo.wallet.base.a.b.f();
        this.rechargeActData = r0;
    }

    @NotNull
    public final List<c> getActWebData() {
        return this.actWebData;
    }

    @NotNull
    public final GiftPanelAction getRechargeActData() {
        return this.rechargeActData;
    }

    public final void reset() {
        this.actWebData.clear();
    }

    public final void setActWebData(@NotNull List<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_act_revenue", r2);
    }
}
