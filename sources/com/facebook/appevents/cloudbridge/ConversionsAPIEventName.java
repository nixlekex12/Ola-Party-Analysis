package com.facebook.appevents.cloudbridge;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum ConversionsAPIEventName extends Enum<ConversionsAPIEventName> {
    private static final /* synthetic */ ConversionsAPIEventName[] $VALUES = null;
    public static final ConversionsAPIEventName ACHIEVED_LEVEL = null;
    public static final ConversionsAPIEventName ACTIVATED_APP = null;
    public static final ConversionsAPIEventName ADDED_PAYMENT_INFO = null;
    public static final ConversionsAPIEventName ADDED_TO_CART = null;
    public static final ConversionsAPIEventName ADDED_TO_WISHLIST = null;
    public static final ConversionsAPIEventName COMPLETED_REGISTRATION = null;
    public static final ConversionsAPIEventName COMPLETED_TUTORIAL = null;
    public static final ConversionsAPIEventName INITIATED_CHECKOUT = null;
    public static final ConversionsAPIEventName PURCHASED = null;
    public static final ConversionsAPIEventName RATED = null;
    public static final ConversionsAPIEventName SEARCHED = null;
    public static final ConversionsAPIEventName SPENT_CREDITS = null;
    public static final ConversionsAPIEventName UNLOCKED_ACHIEVEMENT = null;
    public static final ConversionsAPIEventName VIEWED_CONTENT = null;

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ ConversionsAPIEventName[] $values() {
        return new ConversionsAPIEventName[]{UNLOCKED_ACHIEVEMENT, ACTIVATED_APP, ADDED_PAYMENT_INFO, ADDED_TO_CART, ADDED_TO_WISHLIST, COMPLETED_REGISTRATION, VIEWED_CONTENT, INITIATED_CHECKOUT, ACHIEVED_LEVEL, PURCHASED, RATED, SEARCHED, SPENT_CREDITS, COMPLETED_TUTORIAL};
    }

    static {
        UNLOCKED_ACHIEVEMENT = new ConversionsAPIEventName("UNLOCKED_ACHIEVEMENT", 0, "AchievementUnlocked");
        ACTIVATED_APP = new ConversionsAPIEventName("ACTIVATED_APP", 1, "ActivateApp");
        ADDED_PAYMENT_INFO = new ConversionsAPIEventName("ADDED_PAYMENT_INFO", 2, "AddPaymentInfo");
        ADDED_TO_CART = new ConversionsAPIEventName("ADDED_TO_CART", 3, "AddToCart");
        ADDED_TO_WISHLIST = new ConversionsAPIEventName("ADDED_TO_WISHLIST", 4, "AddToWishlist");
        COMPLETED_REGISTRATION = new ConversionsAPIEventName("COMPLETED_REGISTRATION", 5, "CompleteRegistration");
        VIEWED_CONTENT = new ConversionsAPIEventName("VIEWED_CONTENT", 6, "ViewContent");
        INITIATED_CHECKOUT = new ConversionsAPIEventName("INITIATED_CHECKOUT", 7, "InitiateCheckout");
        ACHIEVED_LEVEL = new ConversionsAPIEventName("ACHIEVED_LEVEL", 8, "LevelAchieved");
        PURCHASED = new ConversionsAPIEventName("PURCHASED", 9, "Purchase");
        RATED = new ConversionsAPIEventName("RATED", 10, "Rate");
        SEARCHED = new ConversionsAPIEventName("SEARCHED", 11, "Search");
        SPENT_CREDITS = new ConversionsAPIEventName("SPENT_CREDITS", 12, "SpentCredits");
        COMPLETED_TUTORIAL = new ConversionsAPIEventName("COMPLETED_TUTORIAL", 13, "TutorialCompletion");
        $VALUES = $values();
    }

    private ConversionsAPIEventName(String r1, int r2, String r3) {
        super(r1, r2);
        this.rawValue = r3;
    }

    public static ConversionsAPIEventName valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (ConversionsAPIEventName) Enum.valueOf(ConversionsAPIEventName.class, r1);
    }

    public static ConversionsAPIEventName[] values() {
        ConversionsAPIEventName[] r0 = $VALUES;
        return (ConversionsAPIEventName[]) Arrays.copyOf(r0, r0.length);
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
