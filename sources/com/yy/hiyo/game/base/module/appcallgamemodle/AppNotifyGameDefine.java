package com.yy.hiyo.game.base.module.appcallgamemodle;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final enum AppNotifyGameDefine extends Enum<AppNotifyGameDefine> {
    private static final /* synthetic */ AppNotifyGameDefine[] $VALUES = null;
    public static final AppNotifyGameDefine BgmStateChangeNotify = null;
    public static final AppNotifyGameDefine CampChangeVisionNotify = null;
    public static final AppNotifyGameDefine CampFootballPlayerChangeNotify = null;
    public static final AppNotifyGameDefine CampFootballScoreChangeNotify = null;
    public static final AppNotifyGameDefine CampGetCurrentVision = null;
    public static final AppNotifyGameDefine CampGetShowScoreboard = null;
    public static final AppNotifyGameDefine ChangeFashionViewStateNotify = null;
    public static final AppNotifyGameDefine DRESS_CHANGE_GENDER = null;
    public static final AppNotifyGameDefine DRESS_GET_SPACE_AVATAR = null;
    public static final AppNotifyGameDefine DRESS_ROLLBACK = null;
    public static final AppNotifyGameDefine DRESS_TAKEOFF = null;
    public static final AppNotifyGameDefine DRESS_WEAR = null;
    public static final AppNotifyGameDefine DRESS_WEAR_LIST = null;
    public static final AppNotifyGameDefine DressChangedNotify = null;
    public static final AppNotifyGameDefine EnableSpaceSoundNotify = null;
    public static final AppNotifyGameDefine ErrorVideo = null;
    public static final AppNotifyGameDefine GET_ROLE_STATE_FOR_STAT = null;
    public static final AppNotifyGameDefine GoldChangeNotify = null;
    public static final AppNotifyGameDefine GroupMsgNotify = null;
    public static final AppNotifyGameDefine KtvPopularLvChangeNotify = null;
    public static final AppNotifyGameDefine KtvSingerEndNotify = null;
    public static final AppNotifyGameDefine KtvSingerReadyNotify = null;
    public static final AppNotifyGameDefine KtvSingerSingingNotify = null;
    public static final AppNotifyGameDefine LipSyncNotify = null;
    public static final AppNotifyGameDefine LoadingVideo = null;
    public static final AppNotifyGameDefine MakeDiyColor = null;
    public static final AppNotifyGameDefine MakeupColor = null;
    public static final AppNotifyGameDefine MeTabGameNotify = null;
    public static final AppNotifyGameDefine NotifyComboVisible = null;
    public static final AppNotifyGameDefine NotifyCurrencyChanged = null;
    public static final AppNotifyGameDefine NotifyFirstSendOtherGift = null;
    public static final AppNotifyGameDefine NotifyFollowStatusChange = null;
    public static final AppNotifyGameDefine NotifyFurnitureChanged = null;
    public static final AppNotifyGameDefine NotifyGameRpcNotify = null;
    public static final AppNotifyGameDefine NotifyGameViewChange = null;
    public static final AppNotifyGameDefine NotifyH5toGame = null;
    public static final AppNotifyGameDefine NotifyInvitation = null;
    public static final AppNotifyGameDefine NotifyMediaExtInfoChange = null;
    public static final AppNotifyGameDefine NotifyOpenFurnitureUpgradePage = null;
    public static final AppNotifyGameDefine NotifyPropGuideStep = null;
    public static final AppNotifyGameDefine NotifyReEnterChannel = null;
    public static final AppNotifyGameDefine NotifyReceiveMulPropNotify = null;
    public static final AppNotifyGameDefine NotifyReceivePropNotify = null;
    public static final AppNotifyGameDefine NotifyRechargeWindowClose = null;
    public static final AppNotifyGameDefine NotifyRoomMasterPreClose = null;
    public static final AppNotifyGameDefine NotifyRoomMicState = null;
    public static final AppNotifyGameDefine NotifyRoomSpeaking = null;
    public static final AppNotifyGameDefine NotifyRoomUserInfo = null;
    public static final AppNotifyGameDefine NotifyTransmitPropInfo = null;
    public static final AppNotifyGameDefine NotifyTransmitPropPanelInfo = null;
    public static final AppNotifyGameDefine NotifyVoiceRoomGiftAnim = null;
    public static final AppNotifyGameDefine NotifyVoiceRoomPreMinimize = null;
    public static final AppNotifyGameDefine OnBackKeyPressed = null;
    public static final AppNotifyGameDefine OnDownLoadStatusChangeNotify = null;
    public static final AppNotifyGameDefine OnDressCategoryChangedNotify = null;
    public static final AppNotifyGameDefine OnDressCustomizationCommand = null;
    public static final AppNotifyGameDefine OnDressFaceAngleChangedNotify = null;
    public static final AppNotifyGameDefine OnDressFaceApparatusChangedNotify = null;
    public static final AppNotifyGameDefine OnDressGetCurrentCustomizationInfo = null;
    public static final AppNotifyGameDefine OnMicStatusChangeNotify = null;
    public static final AppNotifyGameDefine OnPlayRecordStatusChangeNotify = null;
    public static final AppNotifyGameDefine OnPvpVoucherChange = null;
    public static final AppNotifyGameDefine OnRecordStatusChangeNotify = null;
    public static final AppNotifyGameDefine OnSpeakStatusChangeNotify = null;
    public static final AppNotifyGameDefine OnUpLoadStatusChangeNotify = null;
    public static final AppNotifyGameDefine OpenAssetsShowNotify = null;
    public static final AppNotifyGameDefine OpenDressPageNotify = null;
    public static final AppNotifyGameDefine OpenFashionShowNotify = null;
    public static final AppNotifyGameDefine OpenPhotoPageNotify = null;
    public static final AppNotifyGameDefine OpenPvpNotify = null;
    public static final AppNotifyGameDefine PauseVideo = null;
    public static final AppNotifyGameDefine PlayActionNotify = null;
    public static final AppNotifyGameDefine PlayEnterShowNotify = null;
    public static final AppNotifyGameDefine PlayVirtualActionListNotify = null;
    public static final AppNotifyGameDefine PreViewComplete = null;
    public static final AppNotifyGameDefine PreViewError = null;
    public static final AppNotifyGameDefine ResetLipSyncNotify = null;
    public static final AppNotifyGameDefine ResumeVideo = null;
    public static final AppNotifyGameDefine RewardADClose = null;
    public static final AppNotifyGameDefine RewardBoxPlayNotify = null;
    public static final AppNotifyGameDefine SitDown3DNotify = null;
    public static final AppNotifyGameDefine StartVideo = null;
    public static final AppNotifyGameDefine StopVideo = null;
    public static final AppNotifyGameDefine UnMakeupColor = null;
    public static final AppNotifyGameDefine VideoRecordERROR = null;
    public static final AppNotifyGameDefine VideoRecordEnd = null;
    public static final AppNotifyGameDefine VideoRecordProgressNotify = null;
    public static final AppNotifyGameDefine WebSocketChangeNotify = null;
    public static final AppNotifyGameDefine WorldFightingMatchFail = null;
    public static final AppNotifyGameDefine WorldFightingMatchStart = null;
    public static final AppNotifyGameDefine WorldFightingMatchSuccess = null;
    public static final AppNotifyGameDefine WorldFightingPlayControllerChanged = null;
    public static final AppNotifyGameDefine WorldFightingSendBarrage = null;
    public static final AppNotifyGameDefine WorldFightingSendTroops = null;
    public static final AppNotifyGameDefine diyMaterialsRollback = null;
    public static final AppNotifyGameDefine exitDiyMaterials = null;
    public static final AppNotifyGameDefine makeDiyMaterials = null;
    public static final AppNotifyGameDefine openDiyMain = null;
    public static final AppNotifyGameDefine saveDiyMaterials = null;
    public static final AppNotifyGameDefine uploadGameDiyResource = null;

    @Nullable
    private CocosProxyType event;

    @Nullable
    private String type;

    private static final /* synthetic */ AppNotifyGameDefine[] $values() {
        return new AppNotifyGameDefine[]{OnRecordStatusChangeNotify, OnSpeakStatusChangeNotify, OnMicStatusChangeNotify, OnDownLoadStatusChangeNotify, OnUpLoadStatusChangeNotify, OnPlayRecordStatusChangeNotify, GoldChangeNotify, PauseVideo, StartVideo, StopVideo, ErrorVideo, LoadingVideo, ResumeVideo, VideoRecordProgressNotify, VideoRecordEnd, VideoRecordERROR, PreViewComplete, PreViewError, GroupMsgNotify, NotifyInvitation, RewardADClose, NotifyRoomUserInfo, NotifyRoomSpeaking, NotifyRoomMicState, NotifyRoomMasterPreClose, NotifyGameViewChange, NotifyFollowStatusChange, NotifyH5toGame, NotifyVoiceRoomPreMinimize, NotifyVoiceRoomGiftAnim, NotifyGameRpcNotify, NotifyCurrencyChanged, NotifyRechargeWindowClose, NotifyReceivePropNotify, NotifyReceiveMulPropNotify, DRESS_WEAR, DRESS_WEAR_LIST, DRESS_TAKEOFF, DRESS_GET_SPACE_AVATAR, GET_ROLE_STATE_FOR_STAT, DRESS_CHANGE_GENDER, DRESS_ROLLBACK, OpenDressPageNotify, OnDressCategoryChangedNotify, OnDressFaceAngleChangedNotify, OnDressFaceApparatusChangedNotify, OnDressCustomizationCommand, OnDressGetCurrentCustomizationInfo, OpenFashionShowNotify, ChangeFashionViewStateNotify, OpenAssetsShowNotify, PlayEnterShowNotify, DressChangedNotify, WebSocketChangeNotify, OpenPhotoPageNotify, OpenPvpNotify, NotifyReEnterChannel, NotifyPropGuideStep, NotifyComboVisible, NotifyOpenFurnitureUpgradePage, NotifyFurnitureChanged, NotifyFirstSendOtherGift, MakeupColor, UnMakeupColor, NotifyMediaExtInfoChange, NotifyTransmitPropInfo, NotifyTransmitPropPanelInfo, KtvSingerReadyNotify, KtvSingerSingingNotify, KtvSingerEndNotify, KtvPopularLvChangeNotify, PlayActionNotify, OnBackKeyPressed, OnPvpVoucherChange, RewardBoxPlayNotify, BgmStateChangeNotify, LipSyncNotify, ResetLipSyncNotify, EnableSpaceSoundNotify, PlayVirtualActionListNotify, MeTabGameNotify, MakeDiyColor, makeDiyMaterials, diyMaterialsRollback, saveDiyMaterials, exitDiyMaterials, openDiyMain, uploadGameDiyResource, CampGetShowScoreboard, CampChangeVisionNotify, CampFootballPlayerChangeNotify, CampFootballScoreChangeNotify, CampGetCurrentVision, SitDown3DNotify, WorldFightingMatchStart, WorldFightingMatchSuccess, WorldFightingMatchFail, WorldFightingSendTroops, WorldFightingSendBarrage, WorldFightingPlayControllerChanged};
    }

    static {
        OnRecordStatusChangeNotify = new AppNotifyGameDefine("OnRecordStatusChangeNotify", 0, "hg.startVoiceRecord.callback", CocosProxyType.onRecordStatus);
        CocosProxyType r1 = CocosProxyType.appStateSpeaking;
        OnSpeakStatusChangeNotify = new AppNotifyGameDefine("OnSpeakStatusChangeNotify", 1, "hg.channel.speakState.callback", r1);
        CocosProxyType r2 = CocosProxyType.onMicStatusChange;
        OnMicStatusChangeNotify = new AppNotifyGameDefine("OnMicStatusChangeNotify", 2, "hg.channel.micState.callback", r2);
        OnDownLoadStatusChangeNotify = new AppNotifyGameDefine("OnDownLoadStatusChangeNotify", 3, "hg.downLoadVoiceRecord.callback", CocosProxyType.onDownloadStatus);
        OnUpLoadStatusChangeNotify = new AppNotifyGameDefine("OnUpLoadStatusChangeNotify", 4, "hg.uploadVoiceRecord.callback", CocosProxyType.onUpLoadStatus);
        OnPlayRecordStatusChangeNotify = new AppNotifyGameDefine("OnPlayRecordStatusChangeNotify", 5, "hg.playVoiceRecord.callback", CocosProxyType.onPlayRecordStatus);
        GoldChangeNotify = new AppNotifyGameDefine("GoldChangeNotify", 6, "hg.roomListenCoinChange.notify", CocosProxyType.notifyGoldChange);
        PauseVideo = new AppNotifyGameDefine("PauseVideo", 7, "hg.createVideo.onPause", null);
        StartVideo = new AppNotifyGameDefine("StartVideo", 8, "hg.createVideo.onStart", null);
        StopVideo = new AppNotifyGameDefine("StopVideo", 9, "hg.createVideo.onFinish", null);
        ErrorVideo = new AppNotifyGameDefine("ErrorVideo", 10, "hg.createVideo.onError", null);
        LoadingVideo = new AppNotifyGameDefine("LoadingVideo", 11, "hg.createVideo.onLoading", null);
        ResumeVideo = new AppNotifyGameDefine("ResumeVideo", 12, "hg.createVideo.onResume", null);
        VideoRecordProgressNotify = new AppNotifyGameDefine("VideoRecordProgressNotify", 13, "hg.onRecordProgress.callback", null);
        VideoRecordEnd = new AppNotifyGameDefine("VideoRecordEnd", 14, "hg.onRecordEnd.callback", null);
        VideoRecordERROR = new AppNotifyGameDefine("VideoRecordERROR", 15, "hg.onRecordError.callback", null);
        PreViewComplete = new AppNotifyGameDefine("PreViewComplete", 16, "hg.onPreviewPlayComplete.callback", null);
        PreViewError = new AppNotifyGameDefine("PreViewError", 17, "hg.onPreviewPlayError.callback", null);
        GroupMsgNotify = new AppNotifyGameDefine("GroupMsgNotify", 18, "hg.sendGroupReq.callback", CocosProxyType.onGroupInterfaceCallback);
        NotifyInvitation = new AppNotifyGameDefine("NotifyInvitation", 19, "hg.receiveInvitation.callback", CocosProxyType.onGameInviteReceived);
        RewardADClose = new AppNotifyGameDefine("RewardADClose", 20, "hg.rewardedVideoAd.close", CocosProxyType.showAdCallback);
        NotifyRoomUserInfo = new AppNotifyGameDefine("NotifyRoomUserInfo", 21, "hg.roomUserChange.notify", CocosProxyType.getRoomUserInfoCallBack);
        NotifyRoomSpeaking = new AppNotifyGameDefine("NotifyRoomSpeaking", 22, "hg.roomStateSpeaking.notify", r1);
        NotifyRoomMicState = new AppNotifyGameDefine("NotifyRoomMicState", 23, "hg.roomMicStatusChange.notify", r2);
        NotifyRoomMasterPreClose = new AppNotifyGameDefine("NotifyRoomMasterPreClose", 24, "hg.onMasterPreCloseGame.notify", CocosProxyType.onMasterPreCloseGame);
        NotifyGameViewChange = new AppNotifyGameDefine("NotifyGameViewChange", 25, "hg.AssistGameChangeViewSize.notify", CocosProxyType.notifyAssistGameChangeViewSize);
        NotifyFollowStatusChange = new AppNotifyGameDefine("NotifyFollowStatusChange", 26, "hg.onFollowStatusChange.notify", CocosProxyType.onFollowStatusChangeNotify);
        NotifyH5toGame = new AppNotifyGameDefine("NotifyH5toGame", 27, "hg.H5ToGame.notify", CocosProxyType.notifyToGameFromH5);
        NotifyVoiceRoomPreMinimize = new AppNotifyGameDefine("NotifyVoiceRoomPreMinimize", 28, "hg.onVoiceRoomPreMinimize.notify", CocosProxyType.onVoiceRoomPreMinimize);
        NotifyVoiceRoomGiftAnim = new AppNotifyGameDefine("NotifyVoiceRoomGiftAnim", 29, "hg.onVoiceRoomGiftAnimation.notify", CocosProxyType.onVoiceRoomGiftAnimation);
        NotifyGameRpcNotify = new AppNotifyGameDefine("NotifyGameRpcNotify", 30, "hg.bizWeb.notify", null);
        NotifyCurrencyChanged = new AppNotifyGameDefine("NotifyCurrencyChanged", 31, "hg.currencyChanged.notify", CocosProxyType.onCurrencyChangedNotify);
        NotifyRechargeWindowClose = new AppNotifyGameDefine("NotifyRechargeWindowClose", 32, "hg.onRechargeWindowClose.notify", CocosProxyType.onRechargeWindowCloseNotify);
        NotifyReceivePropNotify = new AppNotifyGameDefine("NotifyReceivePropNotify", 33, "hg.receiveProp.notify", null);
        NotifyReceiveMulPropNotify = new AppNotifyGameDefine("NotifyReceiveMulPropNotify", 34, "hg.receiveMulProp.notify", null);
        DRESS_WEAR = new AppNotifyGameDefine("DRESS_WEAR", 35, "hg.dressWearNew", null);
        DRESS_WEAR_LIST = new AppNotifyGameDefine("DRESS_WEAR_LIST", 36, "hg.dressWearList", null);
        DRESS_TAKEOFF = new AppNotifyGameDefine("DRESS_TAKEOFF", 37, "hg.dressOffNew", null);
        DRESS_GET_SPACE_AVATAR = new AppNotifyGameDefine("DRESS_GET_SPACE_AVATAR", 38, "hg.getMySpaceModelImage", null);
        GET_ROLE_STATE_FOR_STAT = new AppNotifyGameDefine("GET_ROLE_STATE_FOR_STAT", 39, "hg.GetRoleStateForStat", null);
        DRESS_CHANGE_GENDER = new AppNotifyGameDefine("DRESS_CHANGE_GENDER", 40, "hg.dressChangeGenderNew", null);
        DRESS_ROLLBACK = new AppNotifyGameDefine("DRESS_ROLLBACK", 41, "hg.dressRollbackNew", null);
        OpenDressPageNotify = new AppNotifyGameDefine("OpenDressPageNotify", 42, "hg.openDressPage.notify", null);
        OnDressCategoryChangedNotify = new AppNotifyGameDefine("OnDressCategoryChangedNotify", 43, "hg.onDressCategoryChanged.notify", null);
        OnDressFaceAngleChangedNotify = new AppNotifyGameDefine("OnDressFaceAngleChangedNotify", 44, "hg.changeFaceAngle.notify", null);
        OnDressFaceApparatusChangedNotify = new AppNotifyGameDefine("OnDressFaceApparatusChangedNotify", 45, "hg.changeFaceApparatus.notify", null);
        OnDressCustomizationCommand = new AppNotifyGameDefine("OnDressCustomizationCommand", 46, "hg.customizationCommand", null);
        OnDressGetCurrentCustomizationInfo = new AppNotifyGameDefine("OnDressGetCurrentCustomizationInfo", 47, "hg.getCurrentBsInfo", null);
        OpenFashionShowNotify = new AppNotifyGameDefine("OpenFashionShowNotify", 48, "hg.openFashionShow.notify", null);
        ChangeFashionViewStateNotify = new AppNotifyGameDefine("ChangeFashionViewStateNotify", 49, "hg.changeFashionViewState.notify", null);
        OpenAssetsShowNotify = new AppNotifyGameDefine("OpenAssetsShowNotify", 50, "hg.openAssetsShow.notify", null);
        PlayEnterShowNotify = new AppNotifyGameDefine("PlayEnterShowNotify", 51, "hg.playEnterShow.notify", null);
        DressChangedNotify = new AppNotifyGameDefine("DressChangedNotify", 52, "hg.dressChanged.notify", null);
        WebSocketChangeNotify = new AppNotifyGameDefine("WebSocketChangeNotify", 53, "hg.onAppWebSocketChange.notify", null);
        OpenPhotoPageNotify = new AppNotifyGameDefine("OpenPhotoPageNotify", 54, "hg.openTakePhotoPage.notify", null);
        OpenPvpNotify = new AppNotifyGameDefine("OpenPvpNotify", 55, "hg.openPvp.notify", null);
        NotifyReEnterChannel = new AppNotifyGameDefine("NotifyReEnterChannel", 56, "hg.reEnterChannel.notify", null);
        NotifyPropGuideStep = new AppNotifyGameDefine("NotifyPropGuideStep", 57, "hg.guideStep.notify", null);
        NotifyComboVisible = new AppNotifyGameDefine("NotifyComboVisible", 58, "hg.comboVisible.notify", null);
        NotifyOpenFurnitureUpgradePage = new AppNotifyGameDefine("NotifyOpenFurnitureUpgradePage", 59, "hg.openFurnitureUpgradePage.notify", CocosProxyType.notifyOpenFurnitureUpgradePage);
        NotifyFurnitureChanged = new AppNotifyGameDefine("NotifyFurnitureChanged", 60, "hg.furnitureChanged.notify", CocosProxyType.notifyFurnitureChanged);
        NotifyFirstSendOtherGift = new AppNotifyGameDefine("NotifyFirstSendOtherGift", 61, "hg.onFirstSendOtherGift.notify", null);
        MakeupColor = new AppNotifyGameDefine("MakeupColor", 62, "hg.makeupColor", null);
        UnMakeupColor = new AppNotifyGameDefine("UnMakeupColor", 63, "hg.unMakeupColor", null);
        NotifyMediaExtInfoChange = new AppNotifyGameDefine("NotifyMediaExtInfoChange", 64, "hg.mediaExtInfoChange.notify", null);
        NotifyTransmitPropInfo = new AppNotifyGameDefine("NotifyTransmitPropInfo", 65, "hg.transmitPropInfo.notify", CocosProxyType.notifyTransmitPropInfo);
        NotifyTransmitPropPanelInfo = new AppNotifyGameDefine("NotifyTransmitPropPanelInfo", 66, "hg.transmitPropPanelInfo.notify", CocosProxyType.notifyTransmitPropPanelInfo);
        KtvSingerReadyNotify = new AppNotifyGameDefine("KtvSingerReadyNotify", 67, "hg.ktvSingerReady.notify", null);
        KtvSingerSingingNotify = new AppNotifyGameDefine("KtvSingerSingingNotify", 68, "hg.ktvSingerSinging.notify", null);
        KtvSingerEndNotify = new AppNotifyGameDefine("KtvSingerEndNotify", 69, "hg.ktvSingerEnd.notify", null);
        KtvPopularLvChangeNotify = new AppNotifyGameDefine("KtvPopularLvChangeNotify", 70, "hg.ktvPopularLvChange.notify", null);
        PlayActionNotify = new AppNotifyGameDefine("PlayActionNotify", 71, "hg.playAction.notify", null);
        OnBackKeyPressed = new AppNotifyGameDefine("OnBackKeyPressed", 72, "hg.onBackKeyPressed.notify", null);
        OnPvpVoucherChange = new AppNotifyGameDefine("OnPvpVoucherChange", 73, "hg.pvpVoucherChange.notify", null);
        RewardBoxPlayNotify = new AppNotifyGameDefine("RewardBoxPlayNotify", 74, "hg.rewardBox.notify", null);
        BgmStateChangeNotify = new AppNotifyGameDefine("BgmStateChangeNotify", 75, "hg.bgMusicStateChange.notify", null);
        LipSyncNotify = new AppNotifyGameDefine("LipSyncNotify", 76, "hg.playLipsync.notify", null);
        ResetLipSyncNotify = new AppNotifyGameDefine("ResetLipSyncNotify", 77, "hg.resetLipsync.notify", null);
        EnableSpaceSoundNotify = new AppNotifyGameDefine("EnableSpaceSoundNotify", 78, "hg.enable3DSoundEffect.notify", null);
        PlayVirtualActionListNotify = new AppNotifyGameDefine("PlayVirtualActionListNotify", 79, "hg.playVirtualActionList.notify", null);
        MeTabGameNotify = new AppNotifyGameDefine("MeTabGameNotify", 80, "hg.meTabGameAnim.notify", null);
        MakeDiyColor = new AppNotifyGameDefine("MakeDiyColor", 81, "hg.makeDiyColor", null);
        makeDiyMaterials = new AppNotifyGameDefine("makeDiyMaterials", 82, "hg.makeDiyMaterials", null);
        diyMaterialsRollback = new AppNotifyGameDefine("diyMaterialsRollback", 83, "hg.diyMaterialsRollback", null);
        saveDiyMaterials = new AppNotifyGameDefine("saveDiyMaterials", 84, "hg.saveDiyMaterials", null);
        exitDiyMaterials = new AppNotifyGameDefine("exitDiyMaterials", 85, "hg.exitDiyMaterials", null);
        openDiyMain = new AppNotifyGameDefine("openDiyMain", 86, "hg.openDiyMain.notify", null);
        uploadGameDiyResource = new AppNotifyGameDefine("uploadGameDiyResource", 87, "hg.uploadGameDiyResource", null);
        CampGetShowScoreboard = new AppNotifyGameDefine("CampGetShowScoreboard", 88, "hg.getShowScoreboard", null);
        CampChangeVisionNotify = new AppNotifyGameDefine("CampChangeVisionNotify", 89, "hg.changeVision.notify", null);
        CampFootballPlayerChangeNotify = new AppNotifyGameDefine("CampFootballPlayerChangeNotify", 90, "hg.footballUserChange.notify", null);
        CampFootballScoreChangeNotify = new AppNotifyGameDefine("CampFootballScoreChangeNotify", 91, "hg.footballScoreChange.notify", null);
        CampGetCurrentVision = new AppNotifyGameDefine("CampGetCurrentVision", 92, "hg.getCurrentVision", null);
        SitDown3DNotify = new AppNotifyGameDefine("SitDown3DNotify", 93, "hg.sitDown3DCallbackNotify.notify", null);
        WorldFightingMatchStart = new AppNotifyGameDefine("WorldFightingMatchStart", 94, "hg.interactiveGameMatch.onStart", null);
        WorldFightingMatchSuccess = new AppNotifyGameDefine("WorldFightingMatchSuccess", 95, "hg.interactiveGameMatch.onSuccess", null);
        WorldFightingMatchFail = new AppNotifyGameDefine("WorldFightingMatchFail", 96, "hg.interactiveGameMatch.onFail", null);
        WorldFightingSendTroops = new AppNotifyGameDefine("WorldFightingSendTroops", 97, "hg.interactiveGame.onSendTroops", null);
        WorldFightingSendBarrage = new AppNotifyGameDefine("WorldFightingSendBarrage", 98, "hg.interactiveGame.onSendBarrage", null);
        WorldFightingPlayControllerChanged = new AppNotifyGameDefine("WorldFightingPlayControllerChanged", 99, "hg.interactiveGame.onPlayControllerChanged", null);
        $VALUES = $values();
    }

    private AppNotifyGameDefine(String r1, int r2, String r3, CocosProxyType r4) {
        super(r1, r2);
        this.type = r3;
        this.event = r4;
    }

    public static AppNotifyGameDefine valueOf(String r1) {
        return (AppNotifyGameDefine) Enum.valueOf(AppNotifyGameDefine.class, r1);
    }

    public static AppNotifyGameDefine[] values() {
        return (AppNotifyGameDefine[]) $VALUES.clone();
    }

    @Nullable
    public final CocosProxyType getEvent() {
        return this.event;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public final void setEvent(@Nullable CocosProxyType r1) {
        this.event = r1;
    }

    public final void setType(@Nullable String r1) {
        this.type = r1;
    }
}
