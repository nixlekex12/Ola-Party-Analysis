package com.appsflyer.adrevenue.adnetworks;

/* JADX INFO: loaded from: classes.dex */
public final enum AFPayload extends Enum<AFPayload> {
    private static final /* synthetic */ AFPayload[] $VALUES = null;
    public static final AFPayload AdId = null;
    public static final AFPayload AdUnitId = null;
    public static final AFPayload ErrorCode = null;
    public static final AFPayload ErrorType = null;
    public static final AFPayload FinishState = null;
    public static final AFPayload Keywords = null;
    public static final AFPayload PlacementContentType = null;
    public static final AFPayload PlacementNewState = null;
    public static final AFPayload PlacementPreviousState = null;
    public static final AFPayload RewardAmount = null;
    public static final AFPayload RewardLabel = null;
    public static final AFPayload RewardSuccessful = null;
    public static final AFPayload RewardType = null;
    public static final AFPayload UserDataKeywords = null;
    public static final AFPayload adUnitId = null;
    public static final AFPayload af_currency = null;
    public static final AFPayload af_revenue = null;
    public static final AFPayload impressionLevelData = null;
    public static final AFPayload network = null;
    public static final AFPayload precision = null;

    private static /* synthetic */ AFPayload[] $values() {
        return new AFPayload[]{ErrorCode, RewardType, RewardAmount, AdId, PlacementPreviousState, PlacementNewState, FinishState, PlacementContentType, ErrorType, AdUnitId, Keywords, UserDataKeywords, RewardLabel, RewardSuccessful, impressionLevelData, af_revenue, af_currency, precision, adUnitId, network};
    }

    static {
        ErrorCode = new AFPayload("ErrorCode", 0);
        RewardType = new AFPayload("RewardType", 1);
        RewardAmount = new AFPayload("RewardAmount", 2);
        AdId = new AFPayload("AdId", 3);
        PlacementPreviousState = new AFPayload("PlacementPreviousState", 4);
        PlacementNewState = new AFPayload("PlacementNewState", 5);
        FinishState = new AFPayload("FinishState", 6);
        PlacementContentType = new AFPayload("PlacementContentType", 7);
        ErrorType = new AFPayload("ErrorType", 8);
        AdUnitId = new AFPayload("AdUnitId", 9);
        Keywords = new AFPayload("Keywords", 10);
        UserDataKeywords = new AFPayload("UserDataKeywords", 11);
        RewardLabel = new AFPayload("RewardLabel", 12);
        RewardSuccessful = new AFPayload("RewardSuccessful", 13);
        impressionLevelData = new AFPayload("impressionLevelData", 14);
        af_revenue = new AFPayload("af_revenue", 15);
        af_currency = new AFPayload("af_currency", 16);
        precision = new AFPayload("precision", 17);
        adUnitId = new AFPayload("adUnitId", 18);
        network = new AFPayload("network", 19);
        $VALUES = $values();
    }

    private AFPayload(String r1, int r2) {
        super(r1, r2);
    }

    public static AFPayload valueOf(String r1) {
        return (AFPayload) Enum.valueOf(AFPayload.class, r1);
    }

    public static AFPayload[] values() {
        return (AFPayload[]) $VALUES.clone();
    }
}
