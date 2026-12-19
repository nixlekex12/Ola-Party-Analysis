package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.money.api.appconfigcenter.BubbleNotify;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGift;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGiftAndBubble;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerShake;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelBottomActBean extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private String boxToken;

    @KvoFieldAnnotation(name = "bubble")
    @Nullable
    private BubbleNotify bubble;

    @KvoFieldAnnotation(name = "isCloseBox")
    private boolean closeBox;

    @KvoFieldAnnotation(name = "kvo_floatAnim")
    @Nullable
    private RoomDynamicBannerGift floatAnim;

    @KvoFieldAnnotation(name = "kvo_float_gift_and_bubble")
    @Nullable
    private RoomDynamicBannerGiftAndBubble floatGiftAndBubbleData;

    @KvoFieldAnnotation(name = "dynaActList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<ActivityAction> list;

    @KvoFieldAnnotation(name = "bannerShake")
    @Nullable
    private RoomDynamicBannerShake shake;

    @KvoFieldAnnotation(name = "kvo_tools_act")
    @Nullable
    private ActivityAction toolsActData;
    private int visible;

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

    public ChannelBottomActBean() {
        this.list = new com.yy.base.event.kvo.list.a(this, "dynaActList");
        this.boxToken = "";
    }

    @Nullable
    public final String getBoxToken() {
        return this.boxToken;
    }

    @Nullable
    public final BubbleNotify getBubble() {
        return this.bubble;
    }

    public final boolean getCloseBox() {
        return this.closeBox;
    }

    @Nullable
    public final RoomDynamicBannerGift getFloatAnim() {
        return this.floatAnim;
    }

    @Nullable
    public final RoomDynamicBannerGiftAndBubble getFloatGiftAndBubbleData() {
        return this.floatGiftAndBubbleData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<ActivityAction> getList() {
        return this.list;
    }

    @Nullable
    public final RoomDynamicBannerShake getShake() {
        return this.shake;
    }

    @Nullable
    public final ActivityAction getToolsActData() {
        return this.toolsActData;
    }

    public final int getVisible() {
        return this.visible;
    }

    public final void reset() {
        this.visible = 0;
        this.boxToken = "";
        setCloseBox(false);
        setShake(null);
        setFloatGiftAndBubbleData(null);
        this.list.clear();
    }

    public final void setBoxToken(@Nullable String r1) {
        this.boxToken = r1;
    }

    public final void setBubble(@Nullable BubbleNotify r2) {
        setValue("bubble", r2);
    }

    public final void setCloseBox(boolean r2) {
        setValue("isCloseBox", Boolean.valueOf(r2));
    }

    public final void setFloatAnim(@Nullable RoomDynamicBannerGift r1) {
        this.floatAnim = r1;
        notifyKvoEvent("kvo_floatAnim");
    }

    public final void setFloatGiftAndBubbleData(@Nullable RoomDynamicBannerGiftAndBubble r1) {
        this.floatGiftAndBubbleData = r1;
        notifyKvoEvent("kvo_float_gift_and_bubble");
    }

    public final void setShake(@Nullable RoomDynamicBannerShake r1) {
        this.shake = r1;
        notifyKvoEvent("bannerShake");
    }

    public final void setToolsActData(@Nullable ActivityAction r2) {
        setValue("kvo_tools_act", r2);
    }

    public final void setVisible(int r1) {
        this.visible = r1;
    }
}
