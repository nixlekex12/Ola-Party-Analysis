package com.yy.hiyo.proto.rpc;

import androidx.annotation.NonNull;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import java.util.HashMap;
import java.util.Map;
import net.ihago.abtest.srv.info.GetGroupInfoByUIDReq;
import net.ihago.abtest.srv.info.GetGroupInfoByUIDResp;
import net.ihago.act.api.cointaskcenter.AddSpecialTaskCoinReq;
import net.ihago.act.api.cointaskcenter.AddSpecialTaskCoinRsp;
import net.ihago.act.api.cointaskcenter.GetSpecialTaskInfoReq;
import net.ihago.act.api.cointaskcenter.GetSpecialTaskInfoRsp;
import net.ihago.act.api.cointaskcenter.GetTaskFinishInfoReq;
import net.ihago.act.api.cointaskcenter.GetTaskFinishInfoRsp;
import net.ihago.act.api.goldcoingame.AddActivityConfigReq;
import net.ihago.act.api.goldcoingame.AddActivityConfigRsp;
import net.ihago.act.api.goldcoingame.AddActivityJoinNumReq;
import net.ihago.act.api.goldcoingame.AddActivityJoinNumRsp;
import net.ihago.act.api.goldcoingame.AddAwardUserReq;
import net.ihago.act.api.goldcoingame.AddAwardUserRsp;
import net.ihago.act.api.goldcoingame.AddLottoNumberReq;
import net.ihago.act.api.goldcoingame.AddLottoNumberRsp;
import net.ihago.act.api.goldcoingame.AddLudoBarrageReq;
import net.ihago.act.api.goldcoingame.AddLudoBarrageRsp;
import net.ihago.act.api.goldcoingame.AddMallInfoConfigReq;
import net.ihago.act.api.goldcoingame.AddMallInfoConfigRsp;
import net.ihago.act.api.goldcoingame.AddMoreCoinReq;
import net.ihago.act.api.goldcoingame.AddMoreCoinRsp;
import net.ihago.act.api.goldcoingame.AddOfflineCoinsReq;
import net.ihago.act.api.goldcoingame.AddOfflineCoinsRsp;
import net.ihago.act.api.goldcoingame.AddRedeemCodeReq;
import net.ihago.act.api.goldcoingame.AddRedeemCodeRsp;
import net.ihago.act.api.goldcoingame.AddTaskRecordReq;
import net.ihago.act.api.goldcoingame.AddTaskRecordRsp;
import net.ihago.act.api.goldcoingame.AddTreasureConfigReq;
import net.ihago.act.api.goldcoingame.AddTreasureConfigRsp;
import net.ihago.act.api.goldcoingame.AddTreasureTicketReq;
import net.ihago.act.api.goldcoingame.AddTreasureTicketRsp;
import net.ihago.act.api.goldcoingame.AwardWinnerInfoReq;
import net.ihago.act.api.goldcoingame.AwardWinnerInfoRsp;
import net.ihago.act.api.goldcoingame.BatchGetUserCoinInfoReq;
import net.ihago.act.api.goldcoingame.BatchGetUserCoinInfoRsp;
import net.ihago.act.api.goldcoingame.BatchGetUserCoinInfoV2Req;
import net.ihago.act.api.goldcoingame.CheckSimplePhoneVeifyCodeReq;
import net.ihago.act.api.goldcoingame.CheckSimplePhoneVeifyCodeRsp;
import net.ihago.act.api.goldcoingame.CheckUserAccountReq;
import net.ihago.act.api.goldcoingame.CheckUserAccountRsp;
import net.ihago.act.api.goldcoingame.ClickPopupMallReq;
import net.ihago.act.api.goldcoingame.ClickPopupMallRsp;
import net.ihago.act.api.goldcoingame.DecrUserCoinReq;
import net.ihago.act.api.goldcoingame.DecrUserCoinRsp;
import net.ihago.act.api.goldcoingame.DelActivityConfigReq;
import net.ihago.act.api.goldcoingame.DelActivityConfigRsp;
import net.ihago.act.api.goldcoingame.ExchangeItemReq;
import net.ihago.act.api.goldcoingame.ExchangeItemRsp;
import net.ihago.act.api.goldcoingame.GetActivityConfigByIDReq;
import net.ihago.act.api.goldcoingame.GetActivityConfigByIDRsp;
import net.ihago.act.api.goldcoingame.GetActivityConfigReq;
import net.ihago.act.api.goldcoingame.GetActivityConfigRsp;
import net.ihago.act.api.goldcoingame.GetActivityReq;
import net.ihago.act.api.goldcoingame.GetActivityRsp;
import net.ihago.act.api.goldcoingame.GetAwardUserRep;
import net.ihago.act.api.goldcoingame.GetAwardUserRsp;
import net.ihago.act.api.goldcoingame.GetBeanBubbleMallReq;
import net.ihago.act.api.goldcoingame.GetBeanBubbleMallRsp;
import net.ihago.act.api.goldcoingame.GetCoinConfigReq;
import net.ihago.act.api.goldcoingame.GetCoinConfigRsp;
import net.ihago.act.api.goldcoingame.GetDoubleProcessStatusReq;
import net.ihago.act.api.goldcoingame.GetDoubleProcessStatusRsp;
import net.ihago.act.api.goldcoingame.GetExchangeRecordReq;
import net.ihago.act.api.goldcoingame.GetExchangeRecordRsp;
import net.ihago.act.api.goldcoingame.GetGlobalExchangeLogsReq;
import net.ihago.act.api.goldcoingame.GetGlobalExchangeLogsRsp;
import net.ihago.act.api.goldcoingame.GetGoldCoinGradeConfigReq;
import net.ihago.act.api.goldcoingame.GetGoldCoinGradeConfigRes;
import net.ihago.act.api.goldcoingame.GetGoldCoinWithdrawReq;
import net.ihago.act.api.goldcoingame.GetGoldCoinWithdrawRes;
import net.ihago.act.api.goldcoingame.GetGoldCoinWorthReq;
import net.ihago.act.api.goldcoingame.GetGoldCoinWorthRes;
import net.ihago.act.api.goldcoingame.GetLottoActivityInfoReq;
import net.ihago.act.api.goldcoingame.GetLottoActivityInfoRsp;
import net.ihago.act.api.goldcoingame.GetLottoBarrageReq;
import net.ihago.act.api.goldcoingame.GetLottoBarrageRsp;
import net.ihago.act.api.goldcoingame.GetLottoConfigReq;
import net.ihago.act.api.goldcoingame.GetLottoConfigRsp;
import net.ihago.act.api.goldcoingame.GetLottoEnterCardInfoReq;
import net.ihago.act.api.goldcoingame.GetLottoEnterCardInfoRsp;
import net.ihago.act.api.goldcoingame.GetLottoNumbersReq;
import net.ihago.act.api.goldcoingame.GetLottoNumbersRsp;
import net.ihago.act.api.goldcoingame.GetLottoUserRecordReq;
import net.ihago.act.api.goldcoingame.GetLottoUserRecordRsp;
import net.ihago.act.api.goldcoingame.GetMallInfoConfigReq;
import net.ihago.act.api.goldcoingame.GetMallInfoConfigRsp;
import net.ihago.act.api.goldcoingame.GetMallInfoReq;
import net.ihago.act.api.goldcoingame.GetMallInfoRsp;
import net.ihago.act.api.goldcoingame.GetMineCoinInfoReq;
import net.ihago.act.api.goldcoingame.GetMineCoinInfoRsp;
import net.ihago.act.api.goldcoingame.GetMineCoinLogsReq;
import net.ihago.act.api.goldcoingame.GetMineCoinLogsRsp;
import net.ihago.act.api.goldcoingame.GetMoreCoinReq;
import net.ihago.act.api.goldcoingame.GetMoreCoinRsp;
import net.ihago.act.api.goldcoingame.GetNewMallReq;
import net.ihago.act.api.goldcoingame.GetNewMallRes;
import net.ihago.act.api.goldcoingame.GetNewTagReq;
import net.ihago.act.api.goldcoingame.GetNewTagRsp;
import net.ihago.act.api.goldcoingame.GetPhoneVerifyCodeReq;
import net.ihago.act.api.goldcoingame.GetPhoneVerifyCodeRsp;
import net.ihago.act.api.goldcoingame.GetPlayGameCoinBubbleReq;
import net.ihago.act.api.goldcoingame.GetPlayGameCoinBubbleRsp;
import net.ihago.act.api.goldcoingame.GetPlayGameListReq;
import net.ihago.act.api.goldcoingame.GetPlayGameListRsp;
import net.ihago.act.api.goldcoingame.GetPopupMallReq;
import net.ihago.act.api.goldcoingame.GetPopupMallRsp;
import net.ihago.act.api.goldcoingame.GetRechargePhoneRecordReq;
import net.ihago.act.api.goldcoingame.GetRechargePhoneRecordRsp;
import net.ihago.act.api.goldcoingame.GetRedeemCodeInfoReq;
import net.ihago.act.api.goldcoingame.GetRedeemCodeInfoRsp;
import net.ihago.act.api.goldcoingame.GetSimilarBalanceUsersReq;
import net.ihago.act.api.goldcoingame.GetSimilarBalanceUsersRsp;
import net.ihago.act.api.goldcoingame.GetSimplePhoneVerifyCodeReq;
import net.ihago.act.api.goldcoingame.GetSimplePhoneVerifyCodeRsp;
import net.ihago.act.api.goldcoingame.GetTaskRecordsReq;
import net.ihago.act.api.goldcoingame.GetTaskRecordsRsp;
import net.ihago.act.api.goldcoingame.GetTreasureConfigReq;
import net.ihago.act.api.goldcoingame.GetTreasureConfigRsp;
import net.ihago.act.api.goldcoingame.GetTreasureIdInfoReq;
import net.ihago.act.api.goldcoingame.GetTreasureIdInfoRsp;
import net.ihago.act.api.goldcoingame.GetTreasureInfoReq;
import net.ihago.act.api.goldcoingame.GetTreasureInfoRsp;
import net.ihago.act.api.goldcoingame.GetUpdateTipReq;
import net.ihago.act.api.goldcoingame.GetUpdateTipRsp;
import net.ihago.act.api.goldcoingame.GetUserCoinInfoReq;
import net.ihago.act.api.goldcoingame.GetUserCoinInfoRsp;
import net.ihago.act.api.goldcoingame.GetUserResultCoinInfoReq;
import net.ihago.act.api.goldcoingame.GetUserResultCoinInfoRsp;
import net.ihago.act.api.goldcoingame.HasFirstGoldReq;
import net.ihago.act.api.goldcoingame.HasFirstGoldRsp;
import net.ihago.act.api.goldcoingame.IncrUserCoinReq;
import net.ihago.act.api.goldcoingame.IncrUserCoinRsp;
import net.ihago.act.api.goldcoingame.IssueGoldCoinReq;
import net.ihago.act.api.goldcoingame.IssueGoldCoinRsp;
import net.ihago.act.api.goldcoingame.IssueUpdateCoinReq;
import net.ihago.act.api.goldcoingame.IssueUpdateCoinRsp;
import net.ihago.act.api.goldcoingame.ListActivityConfigReq;
import net.ihago.act.api.goldcoingame.ListActivityConfigRsp;
import net.ihago.act.api.goldcoingame.ListMallInfoConfigReq;
import net.ihago.act.api.goldcoingame.ListMallInfoConfigRsp;
import net.ihago.act.api.goldcoingame.ListTreasureConfigReq;
import net.ihago.act.api.goldcoingame.ListTreasureConfigRsp;
import net.ihago.act.api.goldcoingame.MallBatchSendIMMsgReq;
import net.ihago.act.api.goldcoingame.MallBatchSendIMMsgRsp;
import net.ihago.act.api.goldcoingame.PhoneVerifyCodeReq;
import net.ihago.act.api.goldcoingame.PhoneVerifyCodeRsp;
import net.ihago.act.api.goldcoingame.ReceiveLottoAwardReq;
import net.ihago.act.api.goldcoingame.ReceiveLottoAwardRsp;
import net.ihago.act.api.goldcoingame.ReportNormalQuitReq;
import net.ihago.act.api.goldcoingame.ReportNormalQuitRsp;
import net.ihago.act.api.goldcoingame.ReportUserLockStatusReq;
import net.ihago.act.api.goldcoingame.ReportUserLockStatusRsp;
import net.ihago.act.api.goldcoingame.ReportUserLoginReq;
import net.ihago.act.api.goldcoingame.ReportUserLoginRsp;
import net.ihago.act.api.goldcoingame.ResetPhoneNumberReq;
import net.ihago.act.api.goldcoingame.ResetPhoneNumberRsp;
import net.ihago.act.api.goldcoingame.StartDoubleProcessReq;
import net.ihago.act.api.goldcoingame.StartDoubleProcessRsp;
import net.ihago.act.api.goldcoingame.TestAwardLottoReq;
import net.ihago.act.api.goldcoingame.TestAwardLottoRsp;
import net.ihago.act.api.goldcoingame.TestAwardTreasureReq;
import net.ihago.act.api.goldcoingame.TestAwardTreasureRsp;
import net.ihago.act.api.goldcoingame.TestDelDailyCoinsReq;
import net.ihago.act.api.goldcoingame.TestDelDailyCoinsRsp;
import net.ihago.act.api.goldcoingame.TestNewUserPushReq;
import net.ihago.act.api.goldcoingame.TestNewUserPushRsp;
import net.ihago.act.api.goldcoingame.TreasureCodeReq;
import net.ihago.act.api.goldcoingame.TreasureCodeRsp;
import net.ihago.act.api.goldcoingame.TreasureItemRecordReq;
import net.ihago.act.api.goldcoingame.TreasureItemRecordRsp;
import net.ihago.act.api.goldcoingame.TreasureItemReq;
import net.ihago.act.api.goldcoingame.TreasureItemRsp;
import net.ihago.act.api.goldcoingame.TreasureUserCodeReq;
import net.ihago.act.api.goldcoingame.TreasureUserCodeRsp;
import net.ihago.act.api.goldcoingame.TreasureWinnerReq;
import net.ihago.act.api.goldcoingame.TreasureWinnerRsp;
import net.ihago.act.api.goldcoingame.TryGetGuestAwardReq;
import net.ihago.act.api.goldcoingame.TryGetGuestAwardRsp;
import net.ihago.act.api.goldcoingame.TryGetSystemAwardReq;
import net.ihago.act.api.goldcoingame.TryGetSystemAwardRsp;
import net.ihago.act.api.goldcoingame.UpdateActivityConfigReq;
import net.ihago.act.api.goldcoingame.UpdateActivityConfigRsp;
import net.ihago.act.api.goldcoingame.UpdateDoubleProcessStatusReq;
import net.ihago.act.api.goldcoingame.UpdateDoubleProcessStatusRsp;
import net.ihago.act.api.goldcoingame.UpdateMallInfoConfigReq;
import net.ihago.act.api.goldcoingame.UpdateMallInfoConfigRsp;
import net.ihago.act.api.goldcoingame.UpdateTreasureConfigReq;
import net.ihago.act.api.goldcoingame.UpdateTreasureConfigRsp;
import net.ihago.act.api.lowactive.BlankReq;
import net.ihago.act.api.lowactive.BlankRsp;
import net.ihago.act.api.lowactive.DoPushNoBehaviorUserReq;
import net.ihago.act.api.lowactive.DoPushNoBehaviorUserRsp;
import net.ihago.act.api.lowactive.GetFacebookInfoReq;
import net.ihago.act.api.lowactive.GetFacebookInfoRsp;
import net.ihago.act.api.lowactive.GetFloatLayerReq;
import net.ihago.act.api.lowactive.GetFloatLayerRsp;
import net.ihago.act.api.lowactive.GetGoodRoomsReq;
import net.ihago.act.api.lowactive.GetGoodRoomsRsp;
import net.ihago.act.api.lowactive.GetRecommendChannelAfterGameReq;
import net.ihago.act.api.lowactive.GetRecommendChannelAfterGameRsp;
import net.ihago.act.api.lowactive.GetSocialPlayGamesReq;
import net.ihago.act.api.lowactive.GetSocialPlayGamesRsp;
import net.ihago.act.api.lowactive.GetUserTagsReq;
import net.ihago.act.api.lowactive.GetUserTagsRsp;
import net.ihago.act.api.lowactive.ReplyMessageReq;
import net.ihago.act.api.lowactive.ReportAtInfoReq;
import net.ihago.act.api.lowactive.ReportAtInfoRsp;
import net.ihago.act.api.lowactive.ReportCloseEventReq;
import net.ihago.act.api.lowactive.ReportCloseEventRsp;
import net.ihago.act.api.lowactive.ReportCloseLayerReq;
import net.ihago.act.api.lowactive.ReportCloseLayerRsp;
import net.ihago.act.api.lowactive.ReportLoginReq;
import net.ihago.act.api.lowactive.ReportLoginRsp;
import net.ihago.act.api.lowactive.SendPKAIInviteMsgReq;
import net.ihago.act.api.lowactive.SendPKAIInviteMsgRsp;
import net.ihago.act.api.lowactive.ToolsResetLayerReq;
import net.ihago.act.api.lowactive.ToolsResetLayerRsp;
import net.ihago.act.api.lowactive.ToolsResetLoginReq;
import net.ihago.act.api.lowactive.ToolsResetLoginRsp;
import net.ihago.act.api.lowactive.ToolsSendIMReq;
import net.ihago.act.api.lowactive.ToolsSendIMRsp;
import net.ihago.act.api.luckygift.GetPeriodPoolInfoReq;
import net.ihago.act.api.luckygift.GetPeriodPoolInfoRes;
import net.ihago.act.api.luckygift.GetPropLevelsReq;
import net.ihago.act.api.luckygift.GetPropLevelsRes;
import net.ihago.act.api.returnusers.GetAwardReq;
import net.ihago.act.api.returnusers.GetAwardRsp;
import net.ihago.active.api.activity.ActItemGetReq;
import net.ihago.active.api.activity.ActItemGetRes;
import net.ihago.active.api.activity.FreeGiftGetLimitReq;
import net.ihago.active.api.activity.FreeGiftGetLimitRes;
import net.ihago.active.api.activity.FreeGiftGetReq;
import net.ihago.active.api.activity.FreeGiftGetRes;
import net.ihago.active.api.activity.SendGiftNotifyGetReq;
import net.ihago.active.api.activity.SendGiftNotifyGetRes;
import net.ihago.activity.srv.baseactivity.ShareCallBackReq;
import net.ihago.activity.srv.baseactivity.ShareCallBackRes;
import net.ihago.activity.srv.mpl.IsMplValidReq;
import net.ihago.activity.srv.mpl.IsMplValidRes;
import net.ihago.activity.srv.mpl.ResultPageReq;
import net.ihago.activity.srv.mpl.ResultPageRes;
import net.ihago.ai.srv.chatagent.ChatFeedbackReq;
import net.ihago.anchor.api.broker2.GetEntranceConfigReq;
import net.ihago.anchor.api.broker2.GetEntranceConfigRes;
import net.ihago.base.api.accessrecords.AccessUserHomePageReq;
import net.ihago.base.api.accessrecords.AccessUserHomePageRsp;
import net.ihago.base.api.accessrecords.GetPkGameInfoReq;
import net.ihago.base.api.accessrecords.GetPkGameInfoRsp;
import net.ihago.base.api.accessrecords.GetUserHomePageAccessRecordsReq;
import net.ihago.base.api.accessrecords.GetUserHomePageAccessRecordsRsp;
import net.ihago.base.api.accessrecords.ToolDelTodayAccessRecordsReq;
import net.ihago.base.api.accessrecords.ToolDelTodayAccessRecordsRsp;
import net.ihago.base.api.entry.ExposeReq;
import net.ihago.base.api.entry.ExposeRes;
import net.ihago.base.api.entry.GetH5ListReq;
import net.ihago.base.api.entry.GetH5ListRes;
import net.ihago.base.api.entry.GetReq;
import net.ihago.base.api.entry.GetRes;
import net.ihago.base.api.gangup.GetPopupInfoReq;
import net.ihago.base.api.gangup.GetPopupInfoRes;
import net.ihago.base.api.redpoint.GetBBSRedPointsReq;
import net.ihago.base.api.redpoint.GetBBSRedPointsRsp;
import net.ihago.base.api.redpoint.PullFollowMostActiveRoomReq;
import net.ihago.base.api.redpoint.PullFollowMostActiveRoomRsp;
import net.ihago.base.api.redpoint.PullRedPointsReq;
import net.ihago.base.api.redpoint.PullRedPointsRsp;
import net.ihago.base.api.subaccount.BatchGetSAInfoReq;
import net.ihago.base.api.subaccount.BatchGetSAInfoResp;
import net.ihago.base.api.subaccount.DoNotDisturbReq;
import net.ihago.base.api.subaccount.DoNotDisturbResp;
import net.ihago.base.api.subaccount.GetMySubAccountInfoReq;
import net.ihago.base.api.subaccount.GetMySubAccountInfoResp;
import net.ihago.base.api.subaccount.GetMySubAccountsReq;
import net.ihago.base.api.subaccount.GetMySubAccountsResp;
import net.ihago.base.api.subaccount.GetSAInfoReq;
import net.ihago.base.api.subaccount.GetSAInfoResp;
import net.ihago.base.api.subaccount.SubReq;
import net.ihago.base.api.subaccount.SubResp;
import net.ihago.base.api.subaccount.UnSubReq;
import net.ihago.base.api.subaccount.UnSubResp;
import net.ihago.base.api.thirdpartyuserprofile.BatchGetTPInfoReq;
import net.ihago.base.api.thirdpartyuserprofile.BatchGetTPInfoResp;
import net.ihago.base.api.thirdpartyuserprofile.UpdateTPReq;
import net.ihago.base.api.thirdpartyuserprofile.UpdateTPResp;
import net.ihago.base.api.translate.TranslateReq;
import net.ihago.base.api.translate.TranslateRsp;
import net.ihago.base.api.userprofile.QueryRowReq;
import net.ihago.base.api.userprofile.QueryRowRes;
import net.ihago.base.srv.addrlist.GetConcatRedPointReq;
import net.ihago.base.srv.addrlist.GetConcatRedPointRsp;
import net.ihago.base.srv.addrlist.GetReccFriendsReq;
import net.ihago.base.srv.addrlist.GetReccFriendsRsp;
import net.ihago.base.srv.apigateway.GetFollowDataReq;
import net.ihago.base.srv.apigateway.GetFollowDataRes;
import net.ihago.base.srv.apigateway.GetPlayWithFriendReq;
import net.ihago.base.srv.apigateway.GetPlayWithFriendRes;
import net.ihago.base.srv.apigateway.IsHaveFriendOnlineReq;
import net.ihago.base.srv.apigateway.IsHaveFriendOnlineRes;
import net.ihago.base.srv.apigateway.ListAddrlistFriendNotRegisterReq;
import net.ihago.base.srv.apigateway.ListAddrlistFriendNotRegisterRes;
import net.ihago.base.srv.elastic.SearchRoomUserReq;
import net.ihago.base.srv.elastic.SearchRoomUserRes;
import net.ihago.base.srv.elastic.SearchUsersReq;
import net.ihago.base.srv.elastic.SearchUsersRes;
import net.ihago.base.srv.internalinvite.GetInviteCodeListReq;
import net.ihago.base.srv.internalinvite.GetInviteCodeListRes;
import net.ihago.base.srv.internalinvite.GetRedDotReq;
import net.ihago.base.srv.internalinvite.GetRedDotRes;
import net.ihago.base.srv.internalinvite.GetReleaseStatusReq;
import net.ihago.base.srv.internalinvite.GetReleaseStatusRes;
import net.ihago.base.srv.internalinvite.SetInviteCodeReq;
import net.ihago.base.srv.internalinvite.SetInviteCodeRes;
import net.ihago.base.srv.iplocation.GetClientIPReq;
import net.ihago.base.srv.iplocation.GetClientIPRes;
import net.ihago.base.srv.pubsubgroup.ClearGroupReq;
import net.ihago.base.srv.pubsubgroup.ClearGroupRes;
import net.ihago.base.srv.pubsubgroup.ListSubGroupsReq;
import net.ihago.base.srv.pubsubgroup.ListSubGroupsRes;
import net.ihago.base.srv.pubsubgroup.PubGroupMsgReq;
import net.ihago.base.srv.pubsubgroup.PubGroupMsgRes;
import net.ihago.base.srv.pubsubgroup.SubGroupReq;
import net.ihago.base.srv.pubsubgroup.SubGroupRes;
import net.ihago.base.srv.pubsubgroup.UnsubGroupReq;
import net.ihago.base.srv.pubsubgroup.UnsubGroupRes;
import net.ihago.base.srv.questionnaire.GetNpsReq;
import net.ihago.base.srv.questionnaire.GetNpsRes;
import net.ihago.base.srv.questionnaire.GetQAReq;
import net.ihago.base.srv.questionnaire.GetQARes;
import net.ihago.base.srv.questionnaire.SubmitReq;
import net.ihago.base.srv.questionnaire.SubmitRes;
import net.ihago.base.srv.splash.GetUserSplashListReq;
import net.ihago.base.srv.splash.GetUserSplashListRes;
import net.ihago.base.srv.strategy.AddBBSBeautyUserReq;
import net.ihago.base.srv.strategy.AddBBSBeautyUserRes;
import net.ihago.base.srv.strategy.AddStrategyUsersReq;
import net.ihago.base.srv.strategy.AddStrategyUsersRes;
import net.ihago.base.srv.strategy.DoAndCheckFuncReq;
import net.ihago.base.srv.strategy.DoAndCheckFuncRes;
import net.ihago.base.srv.strategy.GetPlayWithFriendsReq;
import net.ihago.base.srv.strategy.GetPlayWithFriendsRes;
import net.ihago.base.srv.strategy.GetPostAutoLikeInfoReq;
import net.ihago.base.srv.strategy.GetPostAutoLikeInfoRes;
import net.ihago.base.srv.strategy.GetSharedUsersReq;
import net.ihago.base.srv.strategy.GetSharedUsersRes;
import net.ihago.base.srv.strategy.GetUserStatusReq;
import net.ihago.base.srv.strategy.GetUserStatusRes;
import net.ihago.base.srv.strategy.PullDiscoverUsersReq;
import net.ihago.base.srv.strategy.PullDiscoverUsersRes;
import net.ihago.base.srv.strategy.ReadDiscoverReq;
import net.ihago.base.srv.strategy.ReadDiscoverRes;
import net.ihago.base.srv.strategy.RecomUser4IMBottonReq;
import net.ihago.base.srv.strategy.RecomUser4IMBottonRes;
import net.ihago.base.srv.strategy.ReportSharedRecordReq;
import net.ihago.base.srv.strategy.ReportSharedRecordRes;
import net.ihago.base.srv.strategy.TestAddDiscoverUserReq;
import net.ihago.base.srv.strategy.TestAddDiscoverUserRes;
import net.ihago.base.srv.switchs.GetUserSwitchReq;
import net.ihago.base.srv.switchs.GetUserSwitchRsp;
import net.ihago.base.srv.switchs.SetUserSwitchReq;
import net.ihago.base.srv.switchs.SetUserSwitchRsp;
import net.ihago.base.srv.ualbum.UpdateReq;
import net.ihago.base.srv.ualbum.UpdateRes;
import net.ihago.bbs.srv.mgr.AIVerifierCallBackNewReq;
import net.ihago.bbs.srv.mgr.AIVerifierCallBackNewRes;
import net.ihago.bbs.srv.mgr.AIVerifierCallBackReq;
import net.ihago.bbs.srv.mgr.AIVerifierCallBackRes;
import net.ihago.bbs.srv.mgr.AddVideoTranscodeJobReq;
import net.ihago.bbs.srv.mgr.AddVideoTranscodeJobRes;
import net.ihago.bbs.srv.mgr.ChallengeReq;
import net.ihago.bbs.srv.mgr.ChallengeRes;
import net.ihago.bbs.srv.mgr.CheckIsTagReq;
import net.ihago.bbs.srv.mgr.CheckIsTagRes;
import net.ihago.bbs.srv.mgr.ClickPushReq;
import net.ihago.bbs.srv.mgr.ClickPushRes;
import net.ihago.bbs.srv.mgr.DeleteKTVDraftReq;
import net.ihago.bbs.srv.mgr.DeleteKTVDraftRes;
import net.ihago.bbs.srv.mgr.DeleteReq;
import net.ihago.bbs.srv.mgr.DeleteRes;
import net.ihago.bbs.srv.mgr.DeleteSongPostReq;
import net.ihago.bbs.srv.mgr.DeleteSongPostRes;
import net.ihago.bbs.srv.mgr.DiscoverPeopleReq;
import net.ihago.bbs.srv.mgr.DiscoverPeopleRes;
import net.ihago.bbs.srv.mgr.FollowTagReq;
import net.ihago.bbs.srv.mgr.FollowTagRes;
import net.ihago.bbs.srv.mgr.ForeverBannedUserReq;
import net.ihago.bbs.srv.mgr.ForeverBannedUserRes;
import net.ihago.bbs.srv.mgr.GetActivityConfigRes;
import net.ihago.bbs.srv.mgr.GetActivityInfoReq;
import net.ihago.bbs.srv.mgr.GetActivityInfoRes;
import net.ihago.bbs.srv.mgr.GetActivityPersonalPageReq;
import net.ihago.bbs.srv.mgr.GetActivityPersonalPageRes;
import net.ihago.bbs.srv.mgr.GetAlbumInfoReq;
import net.ihago.bbs.srv.mgr.GetAlbumInfoRes;
import net.ihago.bbs.srv.mgr.GetBbsFlagReq;
import net.ihago.bbs.srv.mgr.GetBbsFlagRes;
import net.ihago.bbs.srv.mgr.GetBbsTalentsReq;
import net.ihago.bbs.srv.mgr.GetBbsTalentsRes;
import net.ihago.bbs.srv.mgr.GetChannelCoverReq;
import net.ihago.bbs.srv.mgr.GetChannelCoverRes;
import net.ihago.bbs.srv.mgr.GetChannelDigestPostsReq;
import net.ihago.bbs.srv.mgr.GetChannelDigestPostsRes;
import net.ihago.bbs.srv.mgr.GetChannelPostsReq;
import net.ihago.bbs.srv.mgr.GetChannelPostsRes;
import net.ihago.bbs.srv.mgr.GetChannelUnreadPostsReq;
import net.ihago.bbs.srv.mgr.GetChannelUnreadPostsRes;
import net.ihago.bbs.srv.mgr.GetCityPostsReq;
import net.ihago.bbs.srv.mgr.GetCityPostsRes;
import net.ihago.bbs.srv.mgr.GetCityUsersReq;
import net.ihago.bbs.srv.mgr.GetCityUsersRes;
import net.ihago.bbs.srv.mgr.GetDetailTagListReq;
import net.ihago.bbs.srv.mgr.GetDetailTagListRes;
import net.ihago.bbs.srv.mgr.GetFollowTabMoreReq;
import net.ihago.bbs.srv.mgr.GetFollowTabMoreRes;
import net.ihago.bbs.srv.mgr.GetFollowTagListReq;
import net.ihago.bbs.srv.mgr.GetFollowTagListRes;
import net.ihago.bbs.srv.mgr.GetGameTagPageReq;
import net.ihago.bbs.srv.mgr.GetGameTagPageRes;
import net.ihago.bbs.srv.mgr.GetGameVideoPageReq;
import net.ihago.bbs.srv.mgr.GetGameVideoPageRes;
import net.ihago.bbs.srv.mgr.GetHomePageHotPostReq;
import net.ihago.bbs.srv.mgr.GetHomePageHotPostRes;
import net.ihago.bbs.srv.mgr.GetHotTagsReq;
import net.ihago.bbs.srv.mgr.GetHotTagsRes;
import net.ihago.bbs.srv.mgr.GetIMNewPostReq;
import net.ihago.bbs.srv.mgr.GetIMNewPostRes;
import net.ihago.bbs.srv.mgr.GetKTVDraftListReq;
import net.ihago.bbs.srv.mgr.GetKTVDraftListRes;
import net.ihago.bbs.srv.mgr.GetKTVDraftNumReq;
import net.ihago.bbs.srv.mgr.GetKTVDraftNumRes;
import net.ihago.bbs.srv.mgr.GetLikePostInfoReq;
import net.ihago.bbs.srv.mgr.GetLikePostInfoRes;
import net.ihago.bbs.srv.mgr.GetLikeUserInfoReq;
import net.ihago.bbs.srv.mgr.GetLikeUserInfoRes;
import net.ihago.bbs.srv.mgr.GetMarqueeReq;
import net.ihago.bbs.srv.mgr.GetMarqueeRes;
import net.ihago.bbs.srv.mgr.GetNearbyTabReq;
import net.ihago.bbs.srv.mgr.GetNearbyTabRes;
import net.ihago.bbs.srv.mgr.GetNewPostsNoticeReq;
import net.ihago.bbs.srv.mgr.GetNewPostsNoticeRes;
import net.ihago.bbs.srv.mgr.GetOfficialAccountReq;
import net.ihago.bbs.srv.mgr.GetOfficialAccountRes;
import net.ihago.bbs.srv.mgr.GetOnlineChannelReq;
import net.ihago.bbs.srv.mgr.GetOnlineChannelRes;
import net.ihago.bbs.srv.mgr.GetOperationTopPostConfReq;
import net.ihago.bbs.srv.mgr.GetOperationTopPostConfRes;
import net.ihago.bbs.srv.mgr.GetPermissionStatusReq;
import net.ihago.bbs.srv.mgr.GetPermissionStatusRes;
import net.ihago.bbs.srv.mgr.GetPostIlluminationReq;
import net.ihago.bbs.srv.mgr.GetPostIlluminationRes;
import net.ihago.bbs.srv.mgr.GetPostInfoReq;
import net.ihago.bbs.srv.mgr.GetPostInfoRes;
import net.ihago.bbs.srv.mgr.GetPostToolGuideReq;
import net.ihago.bbs.srv.mgr.GetPostToolGuideRes;
import net.ihago.bbs.srv.mgr.GetRedDotNoticeReq;
import net.ihago.bbs.srv.mgr.GetRedDotNoticeRes;
import net.ihago.bbs.srv.mgr.GetSongRankReq;
import net.ihago.bbs.srv.mgr.GetSongRankRes;
import net.ihago.bbs.srv.mgr.GetSquarePostsReq;
import net.ihago.bbs.srv.mgr.GetSquarePostsRes;
import net.ihago.bbs.srv.mgr.GetSquareTagEnterReq;
import net.ihago.bbs.srv.mgr.GetSquareTagEnterRes;
import net.ihago.bbs.srv.mgr.GetSummaryReq;
import net.ihago.bbs.srv.mgr.GetSummaryRes;
import net.ihago.bbs.srv.mgr.GetTabPageReq;
import net.ihago.bbs.srv.mgr.GetTabPageRes;
import net.ihago.bbs.srv.mgr.GetTagChannelsReq;
import net.ihago.bbs.srv.mgr.GetTagChannelsRes;
import net.ihago.bbs.srv.mgr.GetTagListReq;
import net.ihago.bbs.srv.mgr.GetTagListRes;
import net.ihago.bbs.srv.mgr.GetTagPageReq;
import net.ihago.bbs.srv.mgr.GetTagPageRes;
import net.ihago.bbs.srv.mgr.GetTagSquareReq;
import net.ihago.bbs.srv.mgr.GetTagSquareRes;
import net.ihago.bbs.srv.mgr.GetThemePageReq;
import net.ihago.bbs.srv.mgr.GetThemePageRes;
import net.ihago.bbs.srv.mgr.GetTopCommentsReq;
import net.ihago.bbs.srv.mgr.GetTopCommentsRes;
import net.ihago.bbs.srv.mgr.GetTopTagsReq;
import net.ihago.bbs.srv.mgr.GetTopTagsRes;
import net.ihago.bbs.srv.mgr.GetTopicAndPageReq;
import net.ihago.bbs.srv.mgr.GetTopicAndPageRes;
import net.ihago.bbs.srv.mgr.GetTopicContributorsReq;
import net.ihago.bbs.srv.mgr.GetTopicContributorsRes;
import net.ihago.bbs.srv.mgr.GetTopicListReq;
import net.ihago.bbs.srv.mgr.GetTopicListRes;
import net.ihago.bbs.srv.mgr.GetTopicPageReq;
import net.ihago.bbs.srv.mgr.GetTopicPageRes;
import net.ihago.bbs.srv.mgr.GetTopicSqureReq;
import net.ihago.bbs.srv.mgr.GetTopicSqureRes;
import net.ihago.bbs.srv.mgr.GetUGCActivityInfoReq;
import net.ihago.bbs.srv.mgr.GetUGCActivityInfoRes;
import net.ihago.bbs.srv.mgr.GetUserLangReq;
import net.ihago.bbs.srv.mgr.GetUserLangRes;
import net.ihago.bbs.srv.mgr.GetUserPostInfoReq;
import net.ihago.bbs.srv.mgr.GetUserPostInfoRes;
import net.ihago.bbs.srv.mgr.GetUserUgcTagReq;
import net.ihago.bbs.srv.mgr.GetUserUgcTagRes;
import net.ihago.bbs.srv.mgr.GetWeMeetCityReq;
import net.ihago.bbs.srv.mgr.GetWeMeetCityRes;
import net.ihago.bbs.srv.mgr.IncrSongRequestCountReq;
import net.ihago.bbs.srv.mgr.IncrSongRequestCountRes;
import net.ihago.bbs.srv.mgr.IndexPostReq;
import net.ihago.bbs.srv.mgr.IndexPostRes;
import net.ihago.bbs.srv.mgr.LikeReq;
import net.ihago.bbs.srv.mgr.LikeRes;
import net.ihago.bbs.srv.mgr.ListHagoTVVideoReq;
import net.ihago.bbs.srv.mgr.ListHagoTVVideoRes;
import net.ihago.bbs.srv.mgr.ListHomePagePostReq;
import net.ihago.bbs.srv.mgr.ListHomePagePostRes;
import net.ihago.bbs.srv.mgr.ListHomePageTagReq;
import net.ihago.bbs.srv.mgr.ListHomePageTagRes;
import net.ihago.bbs.srv.mgr.ListSquareVideoReq;
import net.ihago.bbs.srv.mgr.ListSquareVideoRes;
import net.ihago.bbs.srv.mgr.NewUgcTagAndPostReq;
import net.ihago.bbs.srv.mgr.NewUgcTagAndPostRes;
import net.ihago.bbs.srv.mgr.PostCommentsAndViewsGetReq;
import net.ihago.bbs.srv.mgr.PostCommentsAndViewsGetRes;
import net.ihago.bbs.srv.mgr.PostMTVMusicEntranceReq;
import net.ihago.bbs.srv.mgr.PostMTVMusicEntranceRes;
import net.ihago.bbs.srv.mgr.PostMusicEntranceReq;
import net.ihago.bbs.srv.mgr.PostMusicEntranceRes;
import net.ihago.bbs.srv.mgr.PostReq;
import net.ihago.bbs.srv.mgr.PostRes;
import net.ihago.bbs.srv.mgr.PullFollowNoticeReq;
import net.ihago.bbs.srv.mgr.PullFollowNoticeRes;
import net.ihago.bbs.srv.mgr.PullPostingToolMTVMusicListReq;
import net.ihago.bbs.srv.mgr.PullPostingToolMTVMusicListRes;
import net.ihago.bbs.srv.mgr.PullPostingToolMTVMusicTypeReq;
import net.ihago.bbs.srv.mgr.PullPostingToolMTVMusicTypeRes;
import net.ihago.bbs.srv.mgr.PullPostingToolMusicListOfGenresReq;
import net.ihago.bbs.srv.mgr.PullPostingToolMusicListOfGenresRes;
import net.ihago.bbs.srv.mgr.PullPostingToolMusicTypeReq;
import net.ihago.bbs.srv.mgr.PullPostingToolMusicTypeRes;
import net.ihago.bbs.srv.mgr.PullReccUsersReq;
import net.ihago.bbs.srv.mgr.PullReccUsersRes;
import net.ihago.bbs.srv.mgr.PullTagBoardReq;
import net.ihago.bbs.srv.mgr.PullTagBoardRes;
import net.ihago.bbs.srv.mgr.PullTagMembersReq;
import net.ihago.bbs.srv.mgr.PullTagMembersRes;
import net.ihago.bbs.srv.mgr.ReadActMsgReq;
import net.ihago.bbs.srv.mgr.ReadActMsgRes;
import net.ihago.bbs.srv.mgr.ReadChannelPostsReq;
import net.ihago.bbs.srv.mgr.ReadChannelPostsRes;
import net.ihago.bbs.srv.mgr.RecoverPostsReq;
import net.ihago.bbs.srv.mgr.RecoverPostsRes;
import net.ihago.bbs.srv.mgr.RemoveChannelPostReq;
import net.ihago.bbs.srv.mgr.RemoveChannelPostRes;
import net.ihago.bbs.srv.mgr.RemovePostTagReq;
import net.ihago.bbs.srv.mgr.RemovePostTagRes;
import net.ihago.bbs.srv.mgr.RemoveQueueTagReq;
import net.ihago.bbs.srv.mgr.RemoveQueueTagRes;
import net.ihago.bbs.srv.mgr.ReportEventReq;
import net.ihago.bbs.srv.mgr.ReportEventRes;
import net.ihago.bbs.srv.mgr.SaveKTVDraftReq;
import net.ihago.bbs.srv.mgr.SaveKTVDraftRes;
import net.ihago.bbs.srv.mgr.SearchTagReq;
import net.ihago.bbs.srv.mgr.SearchTagRes;
import net.ihago.bbs.srv.mgr.SetBottomPostReq;
import net.ihago.bbs.srv.mgr.SetBottomPostRes;
import net.ihago.bbs.srv.mgr.SetChannelPostDigestReq;
import net.ihago.bbs.srv.mgr.SetChannelPostDigestRes;
import net.ihago.bbs.srv.mgr.SetChannelPostTopReq;
import net.ihago.bbs.srv.mgr.SetChannelPostTopRes;
import net.ihago.bbs.srv.mgr.SetDigestPostReq;
import net.ihago.bbs.srv.mgr.SetDigestPostRes;
import net.ihago.bbs.srv.mgr.SetTagBottomReq;
import net.ihago.bbs.srv.mgr.SetTagBottomRes;
import net.ihago.bbs.srv.mgr.SetTagPostDigestReq;
import net.ihago.bbs.srv.mgr.SetTagPostDigestRes;
import net.ihago.bbs.srv.mgr.SetTopPostReq;
import net.ihago.bbs.srv.mgr.SetTopPostRes;
import net.ihago.bbs.srv.mgr.SetUgcTagPassReq;
import net.ihago.bbs.srv.mgr.SetUgcTagPassRes;
import net.ihago.bbs.srv.mgr.SetUgcTagReq;
import net.ihago.bbs.srv.mgr.SetUgcTagRes;
import net.ihago.bbs.srv.mgr.ShareGameVideoReq;
import net.ihago.bbs.srv.mgr.ShareGameVideoRes;
import net.ihago.bbs.srv.mgr.ShareTagPostReq;
import net.ihago.bbs.srv.mgr.ShareTagPostRes;
import net.ihago.bbs.srv.mgr.SyncTagPostNumReq;
import net.ihago.bbs.srv.mgr.SyncTagPostNumRes;
import net.ihago.bbs.srv.mgr.UnsetDigestPostReq;
import net.ihago.bbs.srv.mgr.UnsetDigestPostRes;
import net.ihago.bbs.srv.mgr.UpdateBGMReportReq;
import net.ihago.bbs.srv.mgr.UpdateBGMReportRes;
import net.ihago.bbs.srv.mgr.UpdateTagReportReq;
import net.ihago.bbs.srv.mgr.UpdateTagReportRes;
import net.ihago.bbs.srv.mgr.ViewReplyReq;
import net.ihago.bbs.srv.mgr.ViewReplyRes;
import net.ihago.bbs.srv.mgr.ZhenYiYueReq;
import net.ihago.bbs.srv.mgr.ZhenYiYueRes;
import net.ihago.channel.srv.amongus.CreateMyChannelReq;
import net.ihago.channel.srv.amongus.CreateMyChannelRes;
import net.ihago.channel.srv.amongus.GetTeamUpAutoEnterChannelReq;
import net.ihago.channel.srv.amongus.GetTeamUpAutoEnterChannelRes;
import net.ihago.channel.srv.amongus.ReportSeatStatusReq;
import net.ihago.channel.srv.amongus.ReportSeatStatusRes;
import net.ihago.channel.srv.callact.AuditPassReq;
import net.ihago.channel.srv.callact.AuditPassRes;
import net.ihago.channel.srv.callact.BatchGetActInfoReq;
import net.ihago.channel.srv.callact.BatchGetActInfoRes;
import net.ihago.channel.srv.callact.BatchGetBookUsersReq;
import net.ihago.channel.srv.callact.BatchGetBookUsersRes;
import net.ihago.channel.srv.callact.BatchGetLatestCreateReq;
import net.ihago.channel.srv.callact.BatchGetLatestCreateRes;
import net.ihago.channel.srv.callact.BatchGetRoomCurrentActReq;
import net.ihago.channel.srv.callact.BatchGetRoomCurrentActRes;
import net.ihago.channel.srv.callact.BatchGetRoomLatestActsReq;
import net.ihago.channel.srv.callact.BatchGetRoomLatestActsRes;
import net.ihago.channel.srv.callact.BookCancelReq;
import net.ihago.channel.srv.callact.BookCancelRes;
import net.ihago.channel.srv.callact.BookReq;
import net.ihago.channel.srv.callact.BookRes;
import net.ihago.channel.srv.callact.CancelReq;
import net.ihago.channel.srv.callact.CancelRes;
import net.ihago.channel.srv.callact.CheckHomePageTabVisibleReq;
import net.ihago.channel.srv.callact.CheckHomePageTabVisibleRes;
import net.ihago.channel.srv.callact.CreateReq;
import net.ihago.channel.srv.callact.CreateRes;
import net.ihago.channel.srv.callact.FeedbackReq;
import net.ihago.channel.srv.callact.FeedbackRes;
import net.ihago.channel.srv.callact.GetActsByPidReq;
import net.ihago.channel.srv.callact.GetActsByPidRes;
import net.ihago.channel.srv.callact.GetAwardConfigReq;
import net.ihago.channel.srv.callact.GetAwardConfigRes;
import net.ihago.channel.srv.callact.GetAwardRankReq;
import net.ihago.channel.srv.callact.GetAwardRankRes;
import net.ihago.channel.srv.callact.GetBookOngoingInfoReq;
import net.ihago.channel.srv.callact.GetBookOngoingInfoRes;
import net.ihago.channel.srv.callact.GetBookUsersReq;
import net.ihago.channel.srv.callact.GetBookUsersRes;
import net.ihago.channel.srv.callact.GetBriefReq;
import net.ihago.channel.srv.callact.GetBriefRes;
import net.ihago.channel.srv.callact.GetFeedbackInfoReq;
import net.ihago.channel.srv.callact.GetFeedbackInfoRes;
import net.ihago.channel.srv.callact.GetForExternalReq;
import net.ihago.channel.srv.callact.GetForExternalRes;
import net.ihago.channel.srv.callact.GetHomePageTabRecommendReq;
import net.ihago.channel.srv.callact.GetHomePageTabRecommendRes;
import net.ihago.channel.srv.callact.GetInteractiveInfoReq;
import net.ihago.channel.srv.callact.GetInteractiveInfoRes;
import net.ihago.channel.srv.callact.GetMyActsReq;
import net.ihago.channel.srv.callact.GetMyActsRes;
import net.ihago.channel.srv.callact.GetMyBookActsReq;
import net.ihago.channel.srv.callact.GetMyBookActsRes;
import net.ihago.channel.srv.callact.GetMyCreateActsReq;
import net.ihago.channel.srv.callact.GetMyCreateActsRes;
import net.ihago.channel.srv.callact.GetPermitReq;
import net.ihago.channel.srv.callact.GetPermitRes;
import net.ihago.channel.srv.callact.GetRecommendListReq;
import net.ihago.channel.srv.callact.GetRecommendListRes;
import net.ihago.channel.srv.callact.GetRecommendTabsReq;
import net.ihago.channel.srv.callact.GetRecommendTabsRes;
import net.ihago.channel.srv.callact.GetRoomActsByTsReq;
import net.ihago.channel.srv.callact.GetRoomActsByTsRes;
import net.ihago.channel.srv.callact.GetRoomActsReq;
import net.ihago.channel.srv.callact.GetRoomActsRes;
import net.ihago.channel.srv.callact.GetRoomCurrentActReq;
import net.ihago.channel.srv.callact.GetRoomCurrentActRes;
import net.ihago.channel.srv.callact.GetRoomStatusReq;
import net.ihago.channel.srv.callact.GetRoomStatusRes;
import net.ihago.channel.srv.callact.GetWinAwardsReq;
import net.ihago.channel.srv.callact.GetWinAwardsRes;
import net.ihago.channel.srv.callact.ModifyReq;
import net.ihago.channel.srv.callact.ModifyRes;
import net.ihago.channel.srv.callact.ReceiveAwardReq;
import net.ihago.channel.srv.callact.ReceiveAwardRes;
import net.ihago.channel.srv.callact.SetBriefSwitchReq;
import net.ihago.channel.srv.callact.SetBriefSwitchRes;
import net.ihago.channel.srv.callact.TidyBookInfoReq;
import net.ihago.channel.srv.callact.TidyBookInfoRes;
import net.ihago.channel.srv.carousel.AddAnchorReq;
import net.ihago.channel.srv.carousel.AddAnchorRes;
import net.ihago.channel.srv.carousel.CloseShowReq;
import net.ihago.channel.srv.carousel.CloseShowRes;
import net.ihago.channel.srv.carousel.DelAnchorReq;
import net.ihago.channel.srv.carousel.DelAnchorRes;
import net.ihago.channel.srv.carousel.GetAnchorQueueReq;
import net.ihago.channel.srv.carousel.GetAnchorQueueRes;
import net.ihago.channel.srv.carousel.GetAnchorWaitCountReq;
import net.ihago.channel.srv.carousel.GetAnchorWaitCountRes;
import net.ihago.channel.srv.carousel.GetAnchorsReq;
import net.ihago.channel.srv.carousel.GetAnchorsRes;
import net.ihago.channel.srv.carousel.GetRoleReq;
import net.ihago.channel.srv.carousel.GetRoleRes;
import net.ihago.channel.srv.carousel.GetScheduleReq;
import net.ihago.channel.srv.carousel.GetScheduleRes;
import net.ihago.channel.srv.carousel.JoinAnchorQueueReq;
import net.ihago.channel.srv.carousel.JoinAnchorQueueRes;
import net.ihago.channel.srv.carousel.KickOffAnchorQueueReq;
import net.ihago.channel.srv.carousel.KickOffAnchorQueueRes;
import net.ihago.channel.srv.carousel.LeaveAnchorQueueReq;
import net.ihago.channel.srv.carousel.LeaveAnchorQueueRes;
import net.ihago.channel.srv.carousel.SortAnchorQueueReq;
import net.ihago.channel.srv.carousel.SortAnchorQueueRes;
import net.ihago.channel.srv.carousel.StartShowReq;
import net.ihago.channel.srv.carousel.StartShowRes;
import net.ihago.channel.srv.carousel.UpdateScheduleReq;
import net.ihago.channel.srv.carousel.UpdateScheduleRes;
import net.ihago.channel.srv.csearch.SearchChannelReq;
import net.ihago.channel.srv.csearch.SearchChannelRes;
import net.ihago.channel.srv.csearch.SearchWordReq;
import net.ihago.channel.srv.csearch.SearchWordRes;
import net.ihago.channel.srv.edge.BatchGetUserLabelReq;
import net.ihago.channel.srv.edge.BatchGetUserLabelRes;
import net.ihago.channel.srv.edge.GetAutoSayHiTemplateReq;
import net.ihago.channel.srv.edge.GetAutoSayHiTemplateRes;
import net.ihago.channel.srv.edge.GetFollowBubbleReq;
import net.ihago.channel.srv.edge.GetFollowBubbleRes;
import net.ihago.channel.srv.edge.GetHomePageReq;
import net.ihago.channel.srv.edge.GetHomePageRes;
import net.ihago.channel.srv.edge.GetInviteLinkValidReq;
import net.ihago.channel.srv.edge.GetInviteLinkValidRes;
import net.ihago.channel.srv.edge.GetOperatorReq;
import net.ihago.channel.srv.edge.GetOperatorRes;
import net.ihago.channel.srv.edge.GetPartyInfosReq;
import net.ihago.channel.srv.edge.GetPartyInfosRes;
import net.ihago.channel.srv.edge.GetRecentRecUserReq;
import net.ihago.channel.srv.edge.GetRecentRecUserRes;
import net.ihago.channel.srv.edge.GetScreenCaptureLimitReq;
import net.ihago.channel.srv.edge.GetScreenCaptureLimitRes;
import net.ihago.channel.srv.edge.GetStartUpNoticeReq;
import net.ihago.channel.srv.edge.GetStartUpNoticeRes;
import net.ihago.channel.srv.edge.IsOperatorReq;
import net.ihago.channel.srv.edge.IsOperatorRes;
import net.ihago.channel.srv.edge.NoticeReq;
import net.ihago.channel.srv.edge.NoticeRes;
import net.ihago.channel.srv.edge.PartyCancelToFrontReq;
import net.ihago.channel.srv.edge.PartyCancelToFrontRes;
import net.ihago.channel.srv.edge.PartyToFrontReq;
import net.ihago.channel.srv.edge.PartyToFrontRes;
import net.ihago.channel.srv.edge.PlayWithChannelListReq;
import net.ihago.channel.srv.edge.PlayWithChannelListRes;
import net.ihago.channel.srv.edge.SayHiReq;
import net.ihago.channel.srv.edge.SayHiRes;
import net.ihago.channel.srv.edge.SetAutoSayHiTemplateReq;
import net.ihago.channel.srv.edge.SetAutoSayHiTemplateRes;
import net.ihago.channel.srv.edge.SetScreenCaptureLimitReq;
import net.ihago.channel.srv.edge.SetScreenCaptureLimitRes;
import net.ihago.channel.srv.edge.TeamUpMicQueueJoinReq;
import net.ihago.channel.srv.edge.TeamUpMicQueueJoinRes;
import net.ihago.channel.srv.edge.TeamUpMicQueueLeaveReq;
import net.ihago.channel.srv.edge.TeamUpMicQueueLeaveRes;
import net.ihago.channel.srv.follow.FollowReq;
import net.ihago.channel.srv.follow.FollowRes;
import net.ihago.channel.srv.follow.GetFollowListReq;
import net.ihago.channel.srv.follow.GetFollowListRes;
import net.ihago.channel.srv.follow.IsFollowReq;
import net.ihago.channel.srv.follow.IsFollowRes;
import net.ihago.channel.srv.follow.UnFollowReq;
import net.ihago.channel.srv.follow.UnFollowRes;
import net.ihago.channel.srv.friendbcst.GetNewPublishCountReq;
import net.ihago.channel.srv.friendbcst.GetNewPublishCountRes;
import net.ihago.channel.srv.friendbcst.GetPublishedListReq;
import net.ihago.channel.srv.friendbcst.GetPublishedListRes;
import net.ihago.channel.srv.innerpk.ExitPkReq;
import net.ihago.channel.srv.innerpk.ExitPkRes;
import net.ihago.channel.srv.innerpk.GetStatusReq;
import net.ihago.channel.srv.innerpk.GetStatusRes;
import net.ihago.channel.srv.innerpk.JoinReq;
import net.ihago.channel.srv.innerpk.JoinRes;
import net.ihago.channel.srv.innerpk.StartPkReq;
import net.ihago.channel.srv.innerpk.StartPkRes;
import net.ihago.channel.srv.mgr.AcceptFamilyCreateTogetherInviteReq;
import net.ihago.channel.srv.mgr.AcceptFamilyCreateTogetherInviteRes;
import net.ihago.channel.srv.mgr.AcceptFreeSitdownApplyReq;
import net.ihago.channel.srv.mgr.AcceptFreeSitdownApplyRes;
import net.ihago.channel.srv.mgr.AcceptJoinMicReq;
import net.ihago.channel.srv.mgr.AcceptJoinMicRes;
import net.ihago.channel.srv.mgr.AcceptMemberInviteGuestReq;
import net.ihago.channel.srv.mgr.AcceptMemberInviteGuestRes;
import net.ihago.channel.srv.mgr.AcceptRoleReq;
import net.ihago.channel.srv.mgr.AcceptRoleRes;
import net.ihago.channel.srv.mgr.AcceptSitdownApplyReq;
import net.ihago.channel.srv.mgr.AcceptSitdownApplyRes;
import net.ihago.channel.srv.mgr.AcceptSitdownReq;
import net.ihago.channel.srv.mgr.AcceptSitdownRes;
import net.ihago.channel.srv.mgr.AckNoticeReq;
import net.ihago.channel.srv.mgr.AckNoticeRes;
import net.ihago.channel.srv.mgr.AddDiyPushPrivilegesReq;
import net.ihago.channel.srv.mgr.AddDiyPushPrivilegesRes;
import net.ihago.channel.srv.mgr.AddJoinMicQueueReq;
import net.ihago.channel.srv.mgr.AddJoinMicQueueRes;
import net.ihago.channel.srv.mgr.AddUserBackgroundReq;
import net.ihago.channel.srv.mgr.AddUserBackgroundRes;
import net.ihago.channel.srv.mgr.BannedReq;
import net.ihago.channel.srv.mgr.BannedRes;
import net.ihago.channel.srv.mgr.BatchSetRoleReq;
import net.ihago.channel.srv.mgr.BatchSetRoleRes;
import net.ihago.channel.srv.mgr.CanDIYPushReq;
import net.ihago.channel.srv.mgr.CanDIYPushRes;
import net.ihago.channel.srv.mgr.CancelFamilyCreateTogetherInviteReq;
import net.ihago.channel.srv.mgr.CancelFamilyCreateTogetherInviteRes;
import net.ihago.channel.srv.mgr.CancelSitdownApplyReq;
import net.ihago.channel.srv.mgr.CancelSitdownApplyRes;
import net.ihago.channel.srv.mgr.ChangeChannelOwnerReq;
import net.ihago.channel.srv.mgr.ChangeChannelOwnerRes;
import net.ihago.channel.srv.mgr.ChangeJoinMicTypeReq;
import net.ihago.channel.srv.mgr.ChangeJoinMicTypeRes;
import net.ihago.channel.srv.mgr.ChangeSeatReq;
import net.ihago.channel.srv.mgr.ChangeSeatRes;
import net.ihago.channel.srv.mgr.CheckChannelBlackWhiteListReq;
import net.ihago.channel.srv.mgr.CheckChannelBlackWhiteListRes;
import net.ihago.channel.srv.mgr.ClearNoticeReq;
import net.ihago.channel.srv.mgr.ClearNoticeRes;
import net.ihago.channel.srv.mgr.CloseRoomReq;
import net.ihago.channel.srv.mgr.CloseRoomRes;
import net.ihago.channel.srv.mgr.ColseJoinMicReq;
import net.ihago.channel.srv.mgr.ColseJoinMicRes;
import net.ihago.channel.srv.mgr.CreateRoomByShowInfoReq;
import net.ihago.channel.srv.mgr.CreateRoomByShowInfoRes;
import net.ihago.channel.srv.mgr.DeleteCoverReq;
import net.ihago.channel.srv.mgr.DeleteCoverRes;
import net.ihago.channel.srv.mgr.DisbandReq;
import net.ihago.channel.srv.mgr.DisbandRes;
import net.ihago.channel.srv.mgr.DoNotDisturbRes;
import net.ihago.channel.srv.mgr.EnterReq;
import net.ihago.channel.srv.mgr.EnterRes;
import net.ihago.channel.srv.mgr.FamilyCreateTogetherReq;
import net.ihago.channel.srv.mgr.FamilyCreateTogetherRes;
import net.ihago.channel.srv.mgr.FixZombieReq;
import net.ihago.channel.srv.mgr.FixZombieRes;
import net.ihago.channel.srv.mgr.FreeSitdownApplyReq;
import net.ihago.channel.srv.mgr.FreeSitdownApplyRes;
import net.ihago.channel.srv.mgr.FreezeSeatReq;
import net.ihago.channel.srv.mgr.FreezeSeatRes;
import net.ihago.channel.srv.mgr.GetBackgroundInfoReq;
import net.ihago.channel.srv.mgr.GetBackgroundInfoRes;
import net.ihago.channel.srv.mgr.GetBackgroundListReq;
import net.ihago.channel.srv.mgr.GetBackgroundListRes;
import net.ihago.channel.srv.mgr.GetBannedStatusReq;
import net.ihago.channel.srv.mgr.GetBannedStatusRes;
import net.ihago.channel.srv.mgr.GetBgMusicPlayUIDReq;
import net.ihago.channel.srv.mgr.GetBgMusicPlayUIDRes;
import net.ihago.channel.srv.mgr.GetBulletinPushInfoReq;
import net.ihago.channel.srv.mgr.GetBulletinPushInfoRes;
import net.ihago.channel.srv.mgr.GetCInfoDynamicReq;
import net.ihago.channel.srv.mgr.GetCInfoDynamicRes;
import net.ihago.channel.srv.mgr.GetCInfoListReq;
import net.ihago.channel.srv.mgr.GetCInfoListRes;
import net.ihago.channel.srv.mgr.GetCInfoReq;
import net.ihago.channel.srv.mgr.GetCInfoRes;
import net.ihago.channel.srv.mgr.GetChannelBlackListReq;
import net.ihago.channel.srv.mgr.GetChannelBlackListRes;
import net.ihago.channel.srv.mgr.GetChannelLimitInfoReq;
import net.ihago.channel.srv.mgr.GetChannelLimitInfoRsp;
import net.ihago.channel.srv.mgr.GetChannelOnlineCountsReq;
import net.ihago.channel.srv.mgr.GetChannelOnlineCountsRes;
import net.ihago.channel.srv.mgr.GetChannelPluginsReq;
import net.ihago.channel.srv.mgr.GetChannelPluginsRes;
import net.ihago.channel.srv.mgr.GetChannelRoomShowUIDReq;
import net.ihago.channel.srv.mgr.GetChannelRoomShowUIDRes;
import net.ihago.channel.srv.mgr.GetChannelSeatsReq;
import net.ihago.channel.srv.mgr.GetChannelSeatsRes;
import net.ihago.channel.srv.mgr.GetChannelShowRoomReq;
import net.ihago.channel.srv.mgr.GetChannelShowRoomRes;
import net.ihago.channel.srv.mgr.GetChannelTemplateReq;
import net.ihago.channel.srv.mgr.GetChannelTemplateRes;
import net.ihago.channel.srv.mgr.GetChannelWhiteListReq;
import net.ihago.channel.srv.mgr.GetChannelWhiteListRes;
import net.ihago.channel.srv.mgr.GetCinfoByVCIDReq;
import net.ihago.channel.srv.mgr.GetCinfoByVCIDRes;
import net.ihago.channel.srv.mgr.GetCreateFamilyPermitReq;
import net.ihago.channel.srv.mgr.GetCreateFamilyPermitRes;
import net.ihago.channel.srv.mgr.GetCurrentRoomInfoReq;
import net.ihago.channel.srv.mgr.GetCurrentRoomInfoRes;
import net.ihago.channel.srv.mgr.GetEnableFansCInfoReq;
import net.ihago.channel.srv.mgr.GetEnableFansCInfoRes;
import net.ihago.channel.srv.mgr.GetEndPageReq;
import net.ihago.channel.srv.mgr.GetEndPageRes;
import net.ihago.channel.srv.mgr.GetEnterTokenReq;
import net.ihago.channel.srv.mgr.GetEnterTokenRes;
import net.ihago.channel.srv.mgr.GetFakeOnlineNumReq;
import net.ihago.channel.srv.mgr.GetFakeOnlineNumRes;
import net.ihago.channel.srv.mgr.GetFamilyConditionReq;
import net.ihago.channel.srv.mgr.GetFamilyConditionRes;
import net.ihago.channel.srv.mgr.GetFamilyConfigReq;
import net.ihago.channel.srv.mgr.GetFamilyConfigRes;
import net.ihago.channel.srv.mgr.GetFamilyCreateTogetherInfoReq;
import net.ihago.channel.srv.mgr.GetFamilyCreateTogetherInfoRes;
import net.ihago.channel.srv.mgr.GetFamilyModifyLimitReq;
import net.ihago.channel.srv.mgr.GetFamilyModifyLimitRes;
import net.ihago.channel.srv.mgr.GetFamilyRoomListReq;
import net.ihago.channel.srv.mgr.GetFamilyRoomListRes;
import net.ihago.channel.srv.mgr.GetFamilyThemesReq;
import net.ihago.channel.srv.mgr.GetFamilyThemesRes;
import net.ihago.channel.srv.mgr.GetFastReplyReq;
import net.ihago.channel.srv.mgr.GetFastReplyRes;
import net.ihago.channel.srv.mgr.GetGameConfigReq;
import net.ihago.channel.srv.mgr.GetGameConfigRes;
import net.ihago.channel.srv.mgr.GetHistoryChannelReq;
import net.ihago.channel.srv.mgr.GetHistoryChannelRes;
import net.ihago.channel.srv.mgr.GetInviteIDReq;
import net.ihago.channel.srv.mgr.GetInviteIDRes;
import net.ihago.channel.srv.mgr.GetJoinApplyStatusReq;
import net.ihago.channel.srv.mgr.GetJoinApplyStatusRes;
import net.ihago.channel.srv.mgr.GetJoinMicConfigReq;
import net.ihago.channel.srv.mgr.GetJoinMicConfigRes;
import net.ihago.channel.srv.mgr.GetJoinMicQueueReq;
import net.ihago.channel.srv.mgr.GetJoinMicQueueRes;
import net.ihago.channel.srv.mgr.GetJoinMicStatusReq;
import net.ihago.channel.srv.mgr.GetJoinMicStatusRes;
import net.ihago.channel.srv.mgr.GetMediaTokenReq;
import net.ihago.channel.srv.mgr.GetMediaTokenRes;
import net.ihago.channel.srv.mgr.GetMemberConfigReq;
import net.ihago.channel.srv.mgr.GetMemberConfigRes;
import net.ihago.channel.srv.mgr.GetMemberListReq;
import net.ihago.channel.srv.mgr.GetMemberListRes;
import net.ihago.channel.srv.mgr.GetMemberListV2Req;
import net.ihago.channel.srv.mgr.GetMemberListV2Res;
import net.ihago.channel.srv.mgr.GetMemberWelcomeTextReq;
import net.ihago.channel.srv.mgr.GetMemberWelcomeTextRes;
import net.ihago.channel.srv.mgr.GetMembersReq;
import net.ihago.channel.srv.mgr.GetMembersRes;
import net.ihago.channel.srv.mgr.GetMoveMemberChannelReq;
import net.ihago.channel.srv.mgr.GetMoveMemberChannelRes;
import net.ihago.channel.srv.mgr.GetMsgUnreadReq;
import net.ihago.channel.srv.mgr.GetMsgUnreadRes;
import net.ihago.channel.srv.mgr.GetMultiVideoCInfoListReq;
import net.ihago.channel.srv.mgr.GetMultiVideoCInfoListRes;
import net.ihago.channel.srv.mgr.GetMyChannelStatusReq;
import net.ihago.channel.srv.mgr.GetMyChannelStatusRes;
import net.ihago.channel.srv.mgr.GetMyFamilyReq;
import net.ihago.channel.srv.mgr.GetMyFamilyRes;
import net.ihago.channel.srv.mgr.GetMyJoinedReq;
import net.ihago.channel.srv.mgr.GetMyJoinedRes;
import net.ihago.channel.srv.mgr.GetMyShowRoomReq;
import net.ihago.channel.srv.mgr.GetMyShowRoomRes;
import net.ihago.channel.srv.mgr.GetMyTopCInfoReq;
import net.ihago.channel.srv.mgr.GetMyTopCInfoRes;
import net.ihago.channel.srv.mgr.GetNewMemberImagesReq;
import net.ihago.channel.srv.mgr.GetNewMemberImagesRes;
import net.ihago.channel.srv.mgr.GetNoticeReq;
import net.ihago.channel.srv.mgr.GetNoticeRes;
import net.ihago.channel.srv.mgr.GetOnlinesReq;
import net.ihago.channel.srv.mgr.GetOnlinesRes;
import net.ihago.channel.srv.mgr.GetPartyBackgroundListReq;
import net.ihago.channel.srv.mgr.GetPartyBackgroundListRes;
import net.ihago.channel.srv.mgr.GetPartyInfoReq;
import net.ihago.channel.srv.mgr.GetPartyInfoRes;
import net.ihago.channel.srv.mgr.GetPartyOnlinesReq;
import net.ihago.channel.srv.mgr.GetPartyOnlinesRes;
import net.ihago.channel.srv.mgr.GetPartyOnlinesWithStatusReq;
import net.ihago.channel.srv.mgr.GetPartyOnlinesWithStatusRes;
import net.ihago.channel.srv.mgr.GetPlayBgMusicConfigReq;
import net.ihago.channel.srv.mgr.GetPlayBgMusicConfigRes;
import net.ihago.channel.srv.mgr.GetRelateChannelReq;
import net.ihago.channel.srv.mgr.GetRelateChannelRes;
import net.ihago.channel.srv.mgr.GetSetupConfigReq;
import net.ihago.channel.srv.mgr.GetSetupConfigRes;
import net.ihago.channel.srv.mgr.GetShowChannelsReq;
import net.ihago.channel.srv.mgr.GetShowChannelsRes;
import net.ihago.channel.srv.mgr.GetSitdownApplyListReq;
import net.ihago.channel.srv.mgr.GetSitdownApplyListRes;
import net.ihago.channel.srv.mgr.GetUnreadNoticeCountsReq;
import net.ihago.channel.srv.mgr.GetUnreadNoticeCountsRes;
import net.ihago.channel.srv.mgr.GetUserJoinedReq;
import net.ihago.channel.srv.mgr.GetUserJoinedRes;
import net.ihago.channel.srv.mgr.GetVideoShowConfigReq;
import net.ihago.channel.srv.mgr.GetVideoShowConfigRes;
import net.ihago.channel.srv.mgr.GetYoutuParamReq;
import net.ihago.channel.srv.mgr.GetYoutuParamRes;
import net.ihago.channel.srv.mgr.InviteJoinMicReq;
import net.ihago.channel.srv.mgr.InviteJoinMicRes;
import net.ihago.channel.srv.mgr.JoinApplyReq;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import net.ihago.channel.srv.mgr.JoinApproveReq;
import net.ihago.channel.srv.mgr.JoinApproveRes;
import net.ihago.channel.srv.mgr.KickOffReq;
import net.ihago.channel.srv.mgr.KickOffRes;
import net.ihago.channel.srv.mgr.LeaveReq;
import net.ihago.channel.srv.mgr.LeaveRes;
import net.ihago.channel.srv.mgr.LoadPluginConfirmReq;
import net.ihago.channel.srv.mgr.LoadPluginConfirmRes;
import net.ihago.channel.srv.mgr.LoadPluginReq;
import net.ihago.channel.srv.mgr.LoadPluginRes;
import net.ihago.channel.srv.mgr.LockAllSeatReq;
import net.ihago.channel.srv.mgr.LockAllSeatRes;
import net.ihago.channel.srv.mgr.LockSeatReq;
import net.ihago.channel.srv.mgr.LockSeatRes;
import net.ihago.channel.srv.mgr.OpenVoiceChatReq;
import net.ihago.channel.srv.mgr.OpenVoiceChatRes;
import net.ihago.channel.srv.mgr.PlayBgMusicReq;
import net.ihago.channel.srv.mgr.PlayBgMusicRes;
import net.ihago.channel.srv.mgr.ProcessNoticeReq;
import net.ihago.channel.srv.mgr.ProcessNoticeRes;
import net.ihago.channel.srv.mgr.ReadyReq;
import net.ihago.channel.srv.mgr.ReadyRes;
import net.ihago.channel.srv.mgr.RejectJoinMicReq;
import net.ihago.channel.srv.mgr.RejectJoinMicRes;
import net.ihago.channel.srv.mgr.RelateChannelReq;
import net.ihago.channel.srv.mgr.RelateChannelRes;
import net.ihago.channel.srv.mgr.RemoveJoinMicQueueReq;
import net.ihago.channel.srv.mgr.RemoveJoinMicQueueRes;
import net.ihago.channel.srv.mgr.ReportARGiftReq;
import net.ihago.channel.srv.mgr.ReportARGiftRes;
import net.ihago.channel.srv.mgr.ReportBlockChannelReq;
import net.ihago.channel.srv.mgr.ReportBlockChannelRes;
import net.ihago.channel.srv.mgr.ReportCallbackReq;
import net.ihago.channel.srv.mgr.ReportCallbackRes;
import net.ihago.channel.srv.mgr.ReportKTVStatusReq;
import net.ihago.channel.srv.mgr.ReportKTVStatusRes;
import net.ihago.channel.srv.mgr.ReportVideoStatusReq;
import net.ihago.channel.srv.mgr.ReportVideoStatusRes;
import net.ihago.channel.srv.mgr.ResetUserFromBlackListReq;
import net.ihago.channel.srv.mgr.ResetUserFromBlackListRes;
import net.ihago.channel.srv.mgr.SelectJoinMicQueueReq;
import net.ihago.channel.srv.mgr.SelectJoinMicQueueRes;
import net.ihago.channel.srv.mgr.SendAmongUsInviteMsgReq;
import net.ihago.channel.srv.mgr.SendAmongUsInviteMsgRes;
import net.ihago.channel.srv.mgr.SendDIYPushReq;
import net.ihago.channel.srv.mgr.SendDIYPushRes;
import net.ihago.channel.srv.mgr.SendFamilyCallMsgReq;
import net.ihago.channel.srv.mgr.SendFamilyCallMsgRes;
import net.ihago.channel.srv.mgr.SendFamilyCreateTogetherInviteReq;
import net.ihago.channel.srv.mgr.SendFamilyCreateTogetherInviteRes;
import net.ihago.channel.srv.mgr.SendMsgReq;
import net.ihago.channel.srv.mgr.SendMsgRes;
import net.ihago.channel.srv.mgr.ServerLeaveReq;
import net.ihago.channel.srv.mgr.ServerLeaveRes;
import net.ihago.channel.srv.mgr.SetBackgroundReq;
import net.ihago.channel.srv.mgr.SetBackgroundRes;
import net.ihago.channel.srv.mgr.SetChannelBGIMGReq;
import net.ihago.channel.srv.mgr.SetChannelBGIMGRes;
import net.ihago.channel.srv.mgr.SetEnterInfoReq;
import net.ihago.channel.srv.mgr.SetEnterInfoRes;
import net.ihago.channel.srv.mgr.SetFakeOnlineNumReq;
import net.ihago.channel.srv.mgr.SetFakeOnlineNumRes;
import net.ihago.channel.srv.mgr.SetFreeSeatCountReq;
import net.ihago.channel.srv.mgr.SetFreeSeatCountRes;
import net.ihago.channel.srv.mgr.SetGameMsgEntryReq;
import net.ihago.channel.srv.mgr.SetGameMsgEntryRes;
import net.ihago.channel.srv.mgr.SetJoinMicConfigReq;
import net.ihago.channel.srv.mgr.SetJoinMicConfigRes;
import net.ihago.channel.srv.mgr.SetLightEffectReq;
import net.ihago.channel.srv.mgr.SetLightEffectRes;
import net.ihago.channel.srv.mgr.SetMicReq;
import net.ihago.channel.srv.mgr.SetMicRes;
import net.ihago.channel.srv.mgr.SetPartyBackgroundReq;
import net.ihago.channel.srv.mgr.SetPartyBackgroundRes;
import net.ihago.channel.srv.mgr.SetRemarkReq;
import net.ihago.channel.srv.mgr.SetRemarkRes;
import net.ihago.channel.srv.mgr.SetRoleReq;
import net.ihago.channel.srv.mgr.SetRoleRes;
import net.ihago.channel.srv.mgr.SetSeatCountReq;
import net.ihago.channel.srv.mgr.SetSeatCountRes;
import net.ihago.channel.srv.mgr.SetSeatPatternReq;
import net.ihago.channel.srv.mgr.SetSeatPatternRes;
import net.ihago.channel.srv.mgr.SetUserToBlackListReq;
import net.ihago.channel.srv.mgr.SetUserToBlackListRes;
import net.ihago.channel.srv.mgr.SetVideoReq;
import net.ihago.channel.srv.mgr.SetVideoRes;
import net.ihago.channel.srv.mgr.SitdownApplyReq;
import net.ihago.channel.srv.mgr.SitdownApplyRes;
import net.ihago.channel.srv.mgr.SitdownPlzReq;
import net.ihago.channel.srv.mgr.SitdownPlzRes;
import net.ihago.channel.srv.mgr.SitdownReq;
import net.ihago.channel.srv.mgr.SitdownRes;
import net.ihago.channel.srv.mgr.StandupReq;
import net.ihago.channel.srv.mgr.StandupRes;
import net.ihago.channel.srv.mgr.StartGameReq;
import net.ihago.channel.srv.mgr.StartGameRes;
import net.ihago.channel.srv.mgr.StartRoomPkReq;
import net.ihago.channel.srv.mgr.StartRoomPkRes;
import net.ihago.channel.srv.mgr.StartShowPageReq;
import net.ihago.channel.srv.mgr.StartShowPageRes;
import net.ihago.channel.srv.mgr.UpdateChannelWhiteListReq;
import net.ihago.channel.srv.mgr.UpdateChannelWhiteListRes;
import net.ihago.channel.srv.paidshow.GetActivityPageReq;
import net.ihago.channel.srv.paidshow.GetActivityPageRes;
import net.ihago.channel.srv.paidshow.GetPaidStatusReq;
import net.ihago.channel.srv.paidshow.GetPaidStatusRes;
import net.ihago.channel.srv.paidshow.GetRankInviteLimitReq;
import net.ihago.channel.srv.paidshow.GetRankInviteLimitRes;
import net.ihago.channel.srv.paidshow.PayJoinMicReq;
import net.ihago.channel.srv.paidshow.PayJoinMicRes;
import net.ihago.channel.srv.paidshow.PayTicketReq;
import net.ihago.channel.srv.paidshow.PayTicketRes;
import net.ihago.channel.srv.paidshow.SetConfigReq;
import net.ihago.channel.srv.paidshow.SetConfigRes;
import net.ihago.channel.srv.paidshow.StartPaidShowReq;
import net.ihago.channel.srv.paidshow.StartPaidShowRes;
import net.ihago.channel.srv.robot.AddRobotReq;
import net.ihago.channel.srv.robot.AddRobotRes;
import net.ihago.channel.srv.robot.GetRobotInsListReq;
import net.ihago.channel.srv.robot.GetRobotInsListRes;
import net.ihago.channel.srv.robot.GetRobotTemplatesReq;
import net.ihago.channel.srv.robot.GetRobotTemplatesRes;
import net.ihago.channel.srv.roompk.AcceptReq;
import net.ihago.channel.srv.roompk.AcceptRes;
import net.ihago.channel.srv.roompk.AcceptSurrenderReq;
import net.ihago.channel.srv.roompk.AcceptSurrenderRes;
import net.ihago.channel.srv.roompk.CancelInviteReq;
import net.ihago.channel.srv.roompk.CancelInviteRes;
import net.ihago.channel.srv.roompk.CancelMatchReq;
import net.ihago.channel.srv.roompk.CancelMatchRes;
import net.ihago.channel.srv.roompk.GetEntryReq;
import net.ihago.channel.srv.roompk.GetEntryRes;
import net.ihago.channel.srv.roompk.InviteListReq;
import net.ihago.channel.srv.roompk.InviteListRes;
import net.ihago.channel.srv.roompk.InviteReq;
import net.ihago.channel.srv.roompk.InviteRes;
import net.ihago.channel.srv.roompk.MatchReq;
import net.ihago.channel.srv.roompk.MatchRes;
import net.ihago.channel.srv.roompk.RejectReq;
import net.ihago.channel.srv.roompk.RejectRes;
import net.ihago.channel.srv.roompk.RejectSurrenderReq;
import net.ihago.channel.srv.roompk.RejectSurrenderRes;
import net.ihago.channel.srv.roompk.SearchUserReq;
import net.ihago.channel.srv.roompk.SearchUserRes;
import net.ihago.channel.srv.roompk.SetMatchInviteSwitchReq;
import net.ihago.channel.srv.roompk.SetMatchInviteSwitchRes;
import net.ihago.channel.srv.roompk.SurrenderReq;
import net.ihago.channel.srv.roompk.SurrenderRes;
import net.ihago.channel.srv.secretcall.AcceptInviteReq;
import net.ihago.channel.srv.secretcall.AcceptInviteRes;
import net.ihago.channel.srv.secretcall.EndCallReq;
import net.ihago.channel.srv.secretcall.EndCallRes;
import net.ihago.channel.srv.secretcall.RefuseInviteReq;
import net.ihago.channel.srv.secretcall.RefuseInviteRes;
import net.ihago.channel.srv.secretcall.ReportUsersForEntReq;
import net.ihago.channel.srv.secretcall.ReportUsersForEntRes;
import net.ihago.channel.srv.share.ContinueReq;
import net.ihago.channel.srv.share.ContinueRes;
import net.ihago.channel.srv.share.PauseReq;
import net.ihago.channel.srv.share.PauseRes;
import net.ihago.channel.srv.share.StartReq;
import net.ihago.channel.srv.share.StartRes;
import net.ihago.channel.srv.share.StopReq;
import net.ihago.channel.srv.share.StopRes;
import net.ihago.channel.srv.teamBattle.CancleChallengeReq;
import net.ihago.channel.srv.teamBattle.CancleChallengeRes;
import net.ihago.channel.srv.teamBattle.CreateTeamReq;
import net.ihago.channel.srv.teamBattle.CreateTeamRes;
import net.ihago.channel.srv.teamBattle.ExitGameResultPageReq;
import net.ihago.channel.srv.teamBattle.ExitGameResultPageRes;
import net.ihago.channel.srv.teamBattle.GameInviteReq;
import net.ihago.channel.srv.teamBattle.GameInviteRes;
import net.ihago.channel.srv.teamBattle.GetChallengeConfigReq;
import net.ihago.channel.srv.teamBattle.GetChallengeConfigRes;
import net.ihago.channel.srv.teamBattle.GetChannelTeamNumReq;
import net.ihago.channel.srv.teamBattle.GetChannelTeamNumRes;
import net.ihago.channel.srv.teamBattle.GetChannelTeamsReq;
import net.ihago.channel.srv.teamBattle.GetChannelTeamsRes;
import net.ihago.channel.srv.teamBattle.GetIndieGameListReq;
import net.ihago.channel.srv.teamBattle.GetIndieGameListRes;
import net.ihago.channel.srv.teamBattle.GetRankFirstPersonReq;
import net.ihago.channel.srv.teamBattle.GetRankFirstPersonRes;
import net.ihago.channel.srv.teamBattle.GetTeamBattleABReq;
import net.ihago.channel.srv.teamBattle.GetTeamBattleABRes;
import net.ihago.channel.srv.teamBattle.GetTeamGameFromReconnectReq;
import net.ihago.channel.srv.teamBattle.GetTeamGameFromReconnectRes;
import net.ihago.channel.srv.teamBattle.GetUserRankScoreYesterdayReq;
import net.ihago.channel.srv.teamBattle.GetUserRankScoreYesterdayRes;
import net.ihago.channel.srv.teamBattle.JoinTeamReq;
import net.ihago.channel.srv.teamBattle.JoinTeamRes;
import net.ihago.channel.srv.teamBattle.MakeChallengeReq;
import net.ihago.channel.srv.teamBattle.MakeChallengeRes;
import net.ihago.channel.srv.teamBattle.QuitTeamReq;
import net.ihago.channel.srv.teamBattle.QuitTeamRes;
import net.ihago.channel.srv.teamBattle.ReportChallengerStatusReq;
import net.ihago.channel.srv.teamBattle.ReportChallengerStatusRes;
import net.ihago.channel.srv.teamBattle.RequestChallengeReq;
import net.ihago.channel.srv.teamBattle.RequestChallengeRes;
import net.ihago.channel.srv.teamBattle.SendWinStreakCardReq;
import net.ihago.channel.srv.teamBattle.SendWinStreakCardRes;
import net.ihago.channel.srv.themeroom.ActiveCoThemeTaskReq;
import net.ihago.channel.srv.themeroom.ActiveCoThemeTaskRes;
import net.ihago.channel.srv.themeroom.AddThemeCntReq;
import net.ihago.channel.srv.themeroom.AddThemeCntRes;
import net.ihago.channel.srv.themeroom.BatchAddThemeCntReq;
import net.ihago.channel.srv.themeroom.BatchAddThemeCntRes;
import net.ihago.channel.srv.themeroom.CloseThemeReq;
import net.ihago.channel.srv.themeroom.CloseThemeRes;
import net.ihago.channel.srv.themeroom.GetEmojiTaskStatusReq;
import net.ihago.channel.srv.themeroom.GetEmojiTaskStatusRes;
import net.ihago.channel.srv.themeroom.GetRoomConfigReq;
import net.ihago.channel.srv.themeroom.GetRoomConfigRes;
import net.ihago.channel.srv.themeroom.GetRoomInfoReq;
import net.ihago.channel.srv.themeroom.GetRoomInfoRes;
import net.ihago.channel.srv.themeroom.GetRoomListReq;
import net.ihago.channel.srv.themeroom.GetRoomListRes;
import net.ihago.channel.srv.themeroom.GetThemeCntsReq;
import net.ihago.channel.srv.themeroom.GetThemeCntsRes;
import net.ihago.channel.srv.themeroom.GetThemeConfigReq;
import net.ihago.channel.srv.themeroom.GetThemeConfigRes;
import net.ihago.channel.srv.themeroom.OpenThemeReq;
import net.ihago.channel.srv.themeroom.OpenThemeRes;
import net.ihago.channel.srv.themeroom.UpdateThemeOwnerReq;
import net.ihago.channel.srv.themeroom.UpdateThemeOwnerRes;
import net.ihago.chatroom.srv.gameplugin.ChatRoomEndGameReq;
import net.ihago.chatroom.srv.gameplugin.ChatRoomEndGameRes;
import net.ihago.chatroom.srv.gameplugin.ChatRoomGameStatusInfoReq;
import net.ihago.chatroom.srv.gameplugin.ChatRoomGameStatusInfoRes;
import net.ihago.chatroom.srv.gameplugin.ChatRoomStartGameReq;
import net.ihago.chatroom.srv.gameplugin.ChatRoomStartGameRes;
import net.ihago.chatroom.srv.gameplugin.GetHomeGameResultConfigReq;
import net.ihago.chatroom.srv.gameplugin.GetHomeGameResultConfigRes;
import net.ihago.chatroom.srv.gameplugin.GetUserGameResultReq;
import net.ihago.chatroom.srv.gameplugin.GetUserGameResultRes;
import net.ihago.chatroom.srv.gameplugin.RoomPluginStatusReq;
import net.ihago.chatroom.srv.gameplugin.RoomPluginStatusRes;
import net.ihago.diamond.srv.share.CheckDiamondNotifyReq;
import net.ihago.diamond.srv.share.CheckDiamondNotifyRes;
import net.ihago.diamond.srv.share.GetCurrencyReq;
import net.ihago.diamond.srv.share.GetCurrencyRes;
import net.ihago.game.api.growthtask.GetActBannerReq;
import net.ihago.game.api.growthtask.GetActBannerRes;
import net.ihago.game.api.growthtask.ReportInviteFriendTaskReq;
import net.ihago.game.api.growthtask.ReportInviteFriendTaskRes;
import net.ihago.game.api.recommend.GetGameConfReq;
import net.ihago.game.api.recommend.GetGameConfRsp;
import net.ihago.game.api.recommend.GetRecommendGamesReq;
import net.ihago.game.api.recommend.GetRecommendGamesRsp;
import net.ihago.game.srv.gameinfo.BatchGetRecentlyPlayedReq;
import net.ihago.game.srv.gameinfo.BatchGetRecentlyPlayedRes;
import net.ihago.game.srv.gameinfo.GetHotGamesReq;
import net.ihago.game.srv.gameinfo.GetHotGamesRes;
import net.ihago.game.srv.gameinfo.GetOperateGamesReq;
import net.ihago.game.srv.gameinfo.GetOperateGamesRes;
import net.ihago.game.srv.gameinfo.GetPlayTogetherUsersReq;
import net.ihago.game.srv.gameinfo.GetPlayTogetherUsersRes;
import net.ihago.game.srv.gameinfo.GetRecentlyPlayedReq;
import net.ihago.game.srv.gameinfo.GetRecentlyPlayedRes;
import net.ihago.game.srv.gameinfo.GetUserLastGameExtraInfoReq;
import net.ihago.game.srv.gameinfo.GetUserLastGameExtraInfoRes;
import net.ihago.game.srv.result.GameMatchReportReq;
import net.ihago.game.srv.result.GameMatchReportRes;
import net.ihago.game.srv.result.GetGameStatusFromChannelReq;
import net.ihago.game.srv.result.GetGameStatusFromChannelReqRes;
import net.ihago.game.srv.result.GetRecentlyOppositeReq;
import net.ihago.game.srv.result.GetRecentlyOppositeRes;
import net.ihago.game.srv.result.GetUserPlayedTagsReq;
import net.ihago.game.srv.result.GetUserPlayedTagsRes;
import net.ihago.game.srv.result.GetUserWinStreakReq;
import net.ihago.game.srv.result.GetUserWinStreakRes;
import net.ihago.game.srv.result.GetWinStreakUsersByGIDReq;
import net.ihago.game.srv.result.GetWinStreakUsersByGIDRes;
import net.ihago.game.srv.result.RecomGameUsersReq;
import net.ihago.game.srv.result.RecomGameUsersRes;
import net.ihago.game.srv.result.ReportGameInnerStatusReq;
import net.ihago.game.srv.result.ReportGameInnerStatusRes;
import net.ihago.game.srv.result.ReportPKInvitationReq;
import net.ihago.game.srv.result.ReportPKInvitationRes;
import net.ihago.game.srv.result.ResultReportReq;
import net.ihago.game.srv.result.ResultReportRes;
import net.ihago.game.srv.result.SendGameResultToKafkaReq;
import net.ihago.game.srv.result.SendGameResultToKafkaRes;
import net.ihago.google.api.conversion.AppReq;
import net.ihago.google.api.conversion.AppResp;
import net.ihago.growth.srv.influence.GetMePageAchieveReq;
import net.ihago.growth.srv.influence.GetMePageAchieveRes;
import net.ihago.hagox.srv.tag.CheckMultiWhitelistReq;
import net.ihago.hagox.srv.tag.CheckMultiWhitelistRes;
import net.ihago.ikxd.srv.like.CancelLikeReq;
import net.ihago.ikxd.srv.like.CancelLikeRes;
import net.ihago.im.api.imcheck.CheckUseCimRequest;
import net.ihago.im.api.imcheck.CheckUseCimResponse;
import net.ihago.im.srv.emoji.AddFavorReq;
import net.ihago.im.srv.emoji.AddFavorRes;
import net.ihago.im.srv.emoji.CreateFavorReq;
import net.ihago.im.srv.emoji.CreateFavorRes;
import net.ihago.im.srv.emoji.GetFavorsReq;
import net.ihago.im.srv.emoji.GetFavorsRes;
import net.ihago.im.srv.emoji.GetHotEmojReq;
import net.ihago.im.srv.emoji.GetHotEmojRes;
import net.ihago.im.srv.emoji.RemFavorsReq;
import net.ihago.im.srv.emoji.RemFavorsRes;
import net.ihago.inform.srv.mgr.AddFeedbackUIDReq;
import net.ihago.inform.srv.mgr.AddFeedbackUIDRes;
import net.ihago.inform.srv.mgr.AddRoomScoreReq;
import net.ihago.inform.srv.mgr.AddRoomScoreRes;
import net.ihago.inform.srv.mgr.CReportRegisterReq;
import net.ihago.inform.srv.mgr.CReportRegisterRes;
import net.ihago.inform.srv.mgr.CheckUnsealFriendReq;
import net.ihago.inform.srv.mgr.CheckUnsealFriendRes;
import net.ihago.inform.srv.mgr.ClearBanedCacheReq;
import net.ihago.inform.srv.mgr.ClearBanedCacheRes;
import net.ihago.inform.srv.mgr.ClearCacheReq;
import net.ihago.inform.srv.mgr.ClearCacheRes;
import net.ihago.inform.srv.mgr.GetBBSInfringementRecordReq;
import net.ihago.inform.srv.mgr.GetBBSInfringementRecordRes;
import net.ihago.inform.srv.mgr.GetBanInfoForCProxyReq;
import net.ihago.inform.srv.mgr.GetBanInfoForCProxyRes;
import net.ihago.inform.srv.mgr.GetBanInfoForTokenReq;
import net.ihago.inform.srv.mgr.GetBanInfoForTokenRes;
import net.ihago.inform.srv.mgr.GetBanInfoReq;
import net.ihago.inform.srv.mgr.GetBanInfoRes;
import net.ihago.inform.srv.mgr.GetBgmInfringedPostInfoReq;
import net.ihago.inform.srv.mgr.GetBgmInfringedPostInfoRes;
import net.ihago.inform.srv.mgr.GetClearUserScoreRecordReq;
import net.ihago.inform.srv.mgr.GetClearUserScoreRecordRes;
import net.ihago.inform.srv.mgr.GetFriendForUnsealReq;
import net.ihago.inform.srv.mgr.GetFriendForUnsealRes;
import net.ihago.inform.srv.mgr.GetLastIllTimeReq;
import net.ihago.inform.srv.mgr.GetLastIllTimeRes;
import net.ihago.inform.srv.mgr.GetPunishTypeTextReq;
import net.ihago.inform.srv.mgr.GetPunishTypeTextRes;
import net.ihago.inform.srv.mgr.GetReportDetailReq;
import net.ihago.inform.srv.mgr.GetReportDetailRes;
import net.ihago.inform.srv.mgr.GetReportRecordReq;
import net.ihago.inform.srv.mgr.GetReportRecordRes;
import net.ihago.inform.srv.mgr.GetRoomOperateReq;
import net.ihago.inform.srv.mgr.GetRoomOperateRes;
import net.ihago.inform.srv.mgr.GetUnsealScoreReq;
import net.ihago.inform.srv.mgr.GetUnsealScoreRes;
import net.ihago.inform.srv.mgr.GetUserScoreReq;
import net.ihago.inform.srv.mgr.GetUserScoreRes;
import net.ihago.inform.srv.mgr.IsWhiteUIDPunishReq;
import net.ihago.inform.srv.mgr.IsWhiteUIDPunishRes;
import net.ihago.inform.srv.mgr.LiveRecoverReq;
import net.ihago.inform.srv.mgr.LiveRecoverRes;
import net.ihago.inform.srv.mgr.OperateRoomReq;
import net.ihago.inform.srv.mgr.OperateRoomRes;
import net.ihago.inform.srv.mgr.PunishReq;
import net.ihago.inform.srv.mgr.PunishRes;
import net.ihago.inform.srv.mgr.ReportReq;
import net.ihago.inform.srv.mgr.ReportRes;
import net.ihago.inform.srv.mgr.ScrollCleanRoomTimeReq;
import net.ihago.inform.srv.mgr.ScrollCleanRoomTimeRes;
import net.ihago.inform.srv.mgr.SendTriggerReq;
import net.ihago.inform.srv.mgr.SendTriggerRes;
import net.ihago.inform.srv.mgr.SpamChannelPunishReq;
import net.ihago.inform.srv.mgr.SpamChannelPunishRes;
import net.ihago.inform.srv.mgr.SpamUserPunishReq;
import net.ihago.inform.srv.mgr.SpamUserPunishRes;
import net.ihago.inform.srv.mgr.SubmitVoiceFilesReq;
import net.ihago.inform.srv.mgr.SubmitVoiceFilesRes;
import net.ihago.inform.srv.mgr.UnsealAbuseUserReq;
import net.ihago.inform.srv.mgr.UnsealAbuseUserRes;
import net.ihago.inform.srv.mgr.UnsealFriendReq;
import net.ihago.inform.srv.mgr.UnsealFriendRes;
import net.ihago.inform.srv.mgr.UnsealUserReq;
import net.ihago.inform.srv.mgr.UnsealUserRes;
import net.ihago.inform.srv.mgr.UpdateReportRecordMemoReq;
import net.ihago.inform.srv.mgr.UpdateReportRecordMemoRes;
import net.ihago.inform.srv.mgr.UserBanToolReq;
import net.ihago.inform.srv.mgr.UserBanToolRes;
import net.ihago.inform.srv.mgr.UsersIllegalActionReq;
import net.ihago.inform.srv.mgr.UsersIllegalActionRes;
import net.ihago.interact.api.room.ClearScoreReq;
import net.ihago.interact.api.room.ClearScoreRes;
import net.ihago.interact.api.room.LeaveTeamReq;
import net.ihago.interact.api.room.LeaveTeamRes;
import net.ihago.ktv.api.biz.BatchGetRoomSongReq;
import net.ihago.ktv.api.biz.BatchGetRoomSongRes;
import net.ihago.ktv.api.biz.BroadcastTransmissionReq;
import net.ihago.ktv.api.biz.BroadcastTransmissionRsp;
import net.ihago.ktv.api.biz.GetRoomKaraokeInfoReq;
import net.ihago.ktv.api.biz.GetRoomKaraokeInfoRsp;
import net.ihago.ktv.api.biz.KaraokeAddSongReq;
import net.ihago.ktv.api.biz.KaraokeAddSongRsp;
import net.ihago.ktv.api.biz.KaraokeDelSongReq;
import net.ihago.ktv.api.biz.KaraokeDelSongRsp;
import net.ihago.ktv.api.biz.KaraokePauseSongReq;
import net.ihago.ktv.api.biz.KaraokePauseSongRsp;
import net.ihago.ktv.api.biz.KaraokeSongDragSortReq;
import net.ihago.ktv.api.biz.KaraokeSongDragSortRes;
import net.ihago.ktv.api.biz.KaraokeSongSetTopReq;
import net.ihago.ktv.api.biz.KaraokeSongSetTopRsp;
import net.ihago.ktv.api.biz.KaraokeStartSingReq;
import net.ihago.ktv.api.biz.KaraokeStartSingRsp;
import net.ihago.ktv.api.biz.KaraokeTerminateSongReq;
import net.ihago.ktv.api.biz.KaraokeTerminateSongRsp;
import net.ihago.ktv.api.biz.QueryVideoAuthorityReq;
import net.ihago.ktv.api.biz.QueryVideoAuthorityRsp;
import net.ihago.ktv.api.biz.ReportAudioPositionReq;
import net.ihago.ktv.api.biz.ReportAudioPositionRsp;
import net.ihago.ktv.api.biz.SwitchAVModeReq;
import net.ihago.ktv.api.biz.SwitchAVModeRsp;
import net.ihago.ktv.api.biz.UserLevelMickReq;
import net.ihago.ktv.api.biz.UserLevelMickRes;
import net.ihago.ktv.api.biz.UserTermOwnConSongListReq;
import net.ihago.ktv.api.biz.UserTermOwnConSongListRes;
import net.ihago.ktv.api.search.DirectlySearchReq;
import net.ihago.ktv.api.search.DirectlySearchRsp;
import net.ihago.ktv.api.search.Get3DSongListReq;
import net.ihago.ktv.api.search.Get3DSongListRes;
import net.ihago.ktv.api.search.GetBucketReq;
import net.ihago.ktv.api.search.GetBucketRsp;
import net.ihago.ktv.api.search.GetHotRequest;
import net.ihago.ktv.api.search.GetHotResponse;
import net.ihago.ktv.api.search.GetRankingReq;
import net.ihago.ktv.api.search.GetRankingRsp;
import net.ihago.ktv.api.search.GetSingerReq;
import net.ihago.ktv.api.search.GetSingerRsp;
import net.ihago.ktv.api.search.GetSongBySingerReq;
import net.ihago.ktv.api.search.GetSongBySingerRsp;
import net.ihago.ktv.api.search.GetSuggestRequest;
import net.ihago.ktv.api.search.GetSuggestResponse;
import net.ihago.ktv.api.search.RepoGetRequest;
import net.ihago.ktv.api.search.RepoGetResponse;
import net.ihago.ktv.api.search.SearchRequest;
import net.ihago.ktv.api.search.SearchResponse;
import net.ihago.ktv.srv.popularity.GetKtvPopConfigsReq;
import net.ihago.ktv.srv.popularity.GetKtvPopConfigsRes;
import net.ihago.ktv.srv.popularity.GetRoomPopInfoReq;
import net.ihago.ktv.srv.popularity.GetRoomPopInfoRes;
import net.ihago.ktv.srv.popularity.GetUserCurrentPopLevelReq;
import net.ihago.ktv.srv.popularity.GetUserCurrentPopLevelRes;
import net.ihago.medal.srv.mgr.BatchGetMedalReq;
import net.ihago.medal.srv.mgr.BatchGetMedalRes;
import net.ihago.money.api.activitycenter.ListBasePrizeReq;
import net.ihago.money.api.activitycenter.ListBasePrizeRes;
import net.ihago.money.api.ad3d.GetBoxTaskReq;
import net.ihago.money.api.ad3d.GetBoxTaskRes;
import net.ihago.money.api.ad3d.GetMotionReq;
import net.ihago.money.api.ad3d.GetMotionRes;
import net.ihago.money.api.ad3d.GetSeatReq;
import net.ihago.money.api.ad3d.GetSeatRes;
import net.ihago.money.api.ad3d.GetTryOnReq;
import net.ihago.money.api.ad3d.GetTryOnRes;
import net.ihago.money.api.ad3d.TryOnReq;
import net.ihago.money.api.ad3d.TryOnRes;
import net.ihago.money.api.adsleaderboard.AdPlayReportReq;
import net.ihago.money.api.adsleaderboard.AdPlayReportRes;
import net.ihago.money.api.adsleaderboard.ExchangePrivilegeReq;
import net.ihago.money.api.adsleaderboard.ExchangePrivilegeRes;
import net.ihago.money.api.adsleaderboard.GetEntryAndScoreTipsReq;
import net.ihago.money.api.adsleaderboard.GetEntryAndScoreTipsRes;
import net.ihago.money.api.adsleaderboard.GetPrivilegeListReq;
import net.ihago.money.api.adsleaderboard.GetPrivilegeListRes;
import net.ihago.money.api.adsleaderboard.ListScoreRecordsReq;
import net.ihago.money.api.adsleaderboard.ListScoreRecordsRes;
import net.ihago.money.api.aipack.GetPackInfoReq;
import net.ihago.money.api.aipack.GetPackInfoRes;
import net.ihago.money.api.aipack.GetUserAIDetailReq;
import net.ihago.money.api.aipack.GetUserAIDetailRes;
import net.ihago.money.api.aipack.GetUserChatStatReq;
import net.ihago.money.api.aipack.GetUserChatStatRes;
import net.ihago.money.api.anchorlevel.GetAnchorLevelByUIDReq;
import net.ihago.money.api.anchorlevel.GetAnchorLevelByUIDRes;
import net.ihago.money.api.anchorlevel.GetAnchorLevelUpgradeReq;
import net.ihago.money.api.anchorlevel.GetAnchorLevelUpgradeRes;
import net.ihago.money.api.anchorlevel.GetIncomeNoticeConfigReq;
import net.ihago.money.api.anchorlevel.GetIncomeNoticeConfigRes;
import net.ihago.money.api.anchorlevel.GetLiveInfoForCloseReq;
import net.ihago.money.api.anchorlevel.GetLiveInfoForCloseRes;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmReq;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import net.ihago.money.api.anchorlevel.GetShowAnchorHistoryCharmReq;
import net.ihago.money.api.anchorlevel.GetShowAnchorHistoryCharmRes;
import net.ihago.money.api.anchorlevel.GetShowRankLocalRegionReq;
import net.ihago.money.api.anchorlevel.GetShowRankLocalRegionRes;
import net.ihago.money.api.anchorlevel.GetTodayRoomDataReq;
import net.ihago.money.api.anchorlevel.GetTodayRoomDataRes;
import net.ihago.money.api.anchorlevel.GetUserBeansInfoReq;
import net.ihago.money.api.anchorlevel.GetUserBeansInfoRes;
import net.ihago.money.api.anchortask.GetHappyGameReq;
import net.ihago.money.api.anchortask.GetHappyGameRes;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoReq;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoV2Req;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoV2Rsp;
import net.ihago.money.api.appconfigcenter.GetAdvertiseConfigReq;
import net.ihago.money.api.appconfigcenter.GetAdvertiseConfigRsp;
import net.ihago.money.api.appconfigcenter.GetBannerInfoByActIdReq;
import net.ihago.money.api.appconfigcenter.GetBannerInfoByActIdRsp;
import net.ihago.money.api.appconfigcenter.GetExclusionPluginsReq;
import net.ihago.money.api.appconfigcenter.GetExclusionPluginsRsp;
import net.ihago.money.api.appconfigcenter.GetFirstRehargePacketInfoReq;
import net.ihago.money.api.appconfigcenter.GetFirstRehargePacketInfoRsp;
import net.ihago.money.api.appconfigcenter.GetGiftPanelBannerInfoReq;
import net.ihago.money.api.appconfigcenter.GetGiftPanelBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.GetRedPointBannerIdsReq;
import net.ihago.money.api.appconfigcenter.GetRedPointBannerIdsRes;
import net.ihago.money.api.appconfigcenter.GetRoomBannerAttrsReq;
import net.ihago.money.api.appconfigcenter.GetRoomBannerAttrsRes;
import net.ihago.money.api.appconfigcenter.GetRoomBannersByLocationReq;
import net.ihago.money.api.appconfigcenter.GetRoomBannersByLocationRsp;
import net.ihago.money.api.appconfigcenter.GetRoomBannersConfigReq;
import net.ihago.money.api.appconfigcenter.GetRoomBannersConfigRsp;
import net.ihago.money.api.appconfigcenter.GetRoomRightBannerInfoReq;
import net.ihago.money.api.appconfigcenter.GetRoomRightBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.GetSpinachListBannersReq;
import net.ihago.money.api.appconfigcenter.GetSpinachListBannersRsp;
import net.ihago.money.api.appconfigcenter.GetTabBannersForActivityReq;
import net.ihago.money.api.appconfigcenter.GetTabBannersForActivityRes;
import net.ihago.money.api.appconfigcenter.GetTabBannersReq;
import net.ihago.money.api.appconfigcenter.GetTabBannersRes;
import net.ihago.money.api.appconfigcenter.GetTransmitSnameReq;
import net.ihago.money.api.appconfigcenter.GetTransmitSnameRsp;
import net.ihago.money.api.appconfigcenter.GetUserBannersByIdsReq;
import net.ihago.money.api.appconfigcenter.GetUserBannersByIdsRes;
import net.ihago.money.api.appconfigcenter.GetWalletBannerInfoReq;
import net.ihago.money.api.appconfigcenter.GetWalletBannerInfoRsp;
import net.ihago.money.api.appconfigcenter.IsActUidFromClientReq;
import net.ihago.money.api.appconfigcenter.IsActUidFromClientRsp;
import net.ihago.money.api.appconfigcenter.IsActUidFromServerReq;
import net.ihago.money.api.appconfigcenter.IsActUidFromServerRsp;
import net.ihago.money.api.appconfigcenter.SendActivityConfigPushReq;
import net.ihago.money.api.appconfigcenter.SendActivityConfigPushRsp;
import net.ihago.money.api.appconfigcenter.SetChannelActivityInfoReq;
import net.ihago.money.api.appconfigcenter.SetChannelActivityInfoRsp;
import net.ihago.money.api.appconfigcenter.SyncCmdReq;
import net.ihago.money.api.appconfigcenter.SyncCmdRsp;
import net.ihago.money.api.busitask.GetResourceConfigReq;
import net.ihago.money.api.busitask.GetResourceConfigRes;
import net.ihago.money.api.busitask.GetRoomTaskReq;
import net.ihago.money.api.busitask.GetRoomTaskRes;
import net.ihago.money.api.busitask.ListRewardLogReq;
import net.ihago.money.api.busitask.ListRewardLogRes;
import net.ihago.money.api.cevent.BatchPublishReq;
import net.ihago.money.api.cevent.BatchPublishRes;
import net.ihago.money.api.cevent.PublishReq;
import net.ihago.money.api.cevent.PublishRes;
import net.ihago.money.api.changeface.ListRoomCFReq;
import net.ihago.money.api.changeface.ListRoomCFRes;
import net.ihago.money.api.changeface.ListUserCFReq;
import net.ihago.money.api.changeface.ListUserCFRes;
import net.ihago.money.api.charm.GetCharmConfigReq;
import net.ihago.money.api.charm.GetCharmConfigRes;
import net.ihago.money.api.charm.GetCharmHistoryRankReq;
import net.ihago.money.api.charm.GetCharmHistoryRankRes;
import net.ihago.money.api.charm.GetCharmMonthStarReq;
import net.ihago.money.api.charm.GetCharmMonthStarRes;
import net.ihago.money.api.charm.GetCharmPropRankReq;
import net.ihago.money.api.charm.GetCharmPropRankRes;
import net.ihago.money.api.charm.GetCharmRankReq;
import net.ihago.money.api.charm.GetCharmRankRes;
import net.ihago.money.api.charm.GetContributionHistoryRankReq;
import net.ihago.money.api.charm.GetContributionHistoryRankRes;
import net.ihago.money.api.charm.GetContributionMonthStarReq;
import net.ihago.money.api.charm.GetContributionMonthStarRes;
import net.ihago.money.api.charm.GetContributionRankReq;
import net.ihago.money.api.charm.GetContributionRankRes;
import net.ihago.money.api.charm.GetEnterRankInfoReq;
import net.ihago.money.api.charm.GetEnterRankInfoRes;
import net.ihago.money.api.charm.GetLabelConfigReq;
import net.ihago.money.api.charm.GetLabelConfigRes;
import net.ihago.money.api.charm.GetPartyRankAwardReq;
import net.ihago.money.api.charm.GetPartyRankAwardRes;
import net.ihago.money.api.charm.GetPartyRankReq;
import net.ihago.money.api.charm.GetPartyRankRes;
import net.ihago.money.api.charm.GetUserCharmContributionReq;
import net.ihago.money.api.charm.GetUserCharmContributionRes;
import net.ihago.money.api.chatbubble.GetChatbubbleConfsReq;
import net.ihago.money.api.chatbubble.GetChatbubbleConfsRes;
import net.ihago.money.api.chatbubble.GetWearingChatbubbleReq;
import net.ihago.money.api.chatbubble.GetWearingChatbubbleRes;
import net.ihago.money.api.comnotify.AckNotifyReq;
import net.ihago.money.api.comnotify.AckNotifyRes;
import net.ihago.money.api.contribrank.GetContribInfoReq;
import net.ihago.money.api.contribrank.GetContribInfoRes;
import net.ihago.money.api.contribrank.GetDayRanksReq;
import net.ihago.money.api.contribrank.GetDayRanksRes;
import net.ihago.money.api.contribrank.GetTopConfReq;
import net.ihago.money.api.contribrank.GetTopConfRes;
import net.ihago.money.api.contribrank.GetWeekContributionsReq;
import net.ihago.money.api.contribrank.GetWeekContributionsRes;
import net.ihago.money.api.couples.ApplyCoupleReq;
import net.ihago.money.api.couples.ApplyCoupleRes;
import net.ihago.money.api.couples.ApplyListReq;
import net.ihago.money.api.couples.ApplyListRes;
import net.ihago.money.api.couples.CpHugReq;
import net.ihago.money.api.couples.CpHugRes;
import net.ihago.money.api.couples.DataCardReq;
import net.ihago.money.api.couples.DataCardRes;
import net.ihago.money.api.couples.DeletePriceInfoReq;
import net.ihago.money.api.couples.DeletePriceInfoRes;
import net.ihago.money.api.couples.GetAdminCpInfosReq;
import net.ihago.money.api.couples.GetAdminCpInfosRes;
import net.ihago.money.api.couples.GetApplyCountReq;
import net.ihago.money.api.couples.GetApplyCountRes;
import net.ihago.money.api.couples.GetCpGiftReq;
import net.ihago.money.api.couples.GetCpGiftRes;
import net.ihago.money.api.couples.GetCpListReq;
import net.ihago.money.api.couples.GetCpListRes;
import net.ihago.money.api.couples.GetCpStatusReq;
import net.ihago.money.api.couples.GetCpStatusRes;
import net.ihago.money.api.couples.GetGiftPanelReq;
import net.ihago.money.api.couples.GetGiftPanelRes;
import net.ihago.money.api.couples.GetMeCpListReq;
import net.ihago.money.api.couples.GetMeCpListRes;
import net.ihago.money.api.couples.GetPriceInfoReq;
import net.ihago.money.api.couples.GetPriceInfoRes;
import net.ihago.money.api.couples.GetPriceListReq;
import net.ihago.money.api.couples.GetPriceListRes;
import net.ihago.money.api.couples.GetRuleInfoReq;
import net.ihago.money.api.couples.GetRuleInfoRes;
import net.ihago.money.api.couples.GetSeatPrivilegeCouplesReq;
import net.ihago.money.api.couples.GetSeatPrivilegeCouplesRes;
import net.ihago.money.api.couples.GetUserCpCountReq;
import net.ihago.money.api.couples.GetUserCpCountRes;
import net.ihago.money.api.couples.GetUserCpInfoReq;
import net.ihago.money.api.couples.GetUserCpInfoRes;
import net.ihago.money.api.couples.GetUserCpListReq;
import net.ihago.money.api.couples.GetUserCpListRes;
import net.ihago.money.api.couples.HasCouplesReq;
import net.ihago.money.api.couples.HasCouplesRes;
import net.ihago.money.api.couples.HideCpInfoReq;
import net.ihago.money.api.couples.HideCpInfoRes;
import net.ihago.money.api.couples.IsCpLimitReq;
import net.ihago.money.api.couples.IsCpLimitRes;
import net.ihago.money.api.couples.ProcessApplicationReq;
import net.ihago.money.api.couples.ProcessApplicationRes;
import net.ihago.money.api.couples.RemoveCoupleReq;
import net.ihago.money.api.couples.RemoveCoupleRes;
import net.ihago.money.api.couples.SetPriceInfoReq;
import net.ihago.money.api.couples.SetPriceInfoRes;
import net.ihago.money.api.diyshirt.BuyGoodsReq;
import net.ihago.money.api.diyshirt.BuyGoodsRes;
import net.ihago.money.api.diyshirt.GetBuyRecordsReq;
import net.ihago.money.api.diyshirt.GetBuyRecordsRes;
import net.ihago.money.api.diyshirt.GetGoodsInfoReq;
import net.ihago.money.api.diyshirt.GetGoodsInfoRes;
import net.ihago.money.api.diyshirt.GetGoodsListReq;
import net.ihago.money.api.diyshirt.GetGoodsListRes;
import net.ihago.money.api.diyshirt.GetMaterialReq;
import net.ihago.money.api.diyshirt.GetMaterialRes;
import net.ihago.money.api.diyshirt.GetMyWorksReq;
import net.ihago.money.api.diyshirt.GetMyWorksRes;
import net.ihago.money.api.diyshirt.UploadConfigReq;
import net.ihago.money.api.diyshirt.UploadConfigRes;
import net.ihago.money.api.diyshirt.UploadReq;
import net.ihago.money.api.diyshirt.UploadRes;
import net.ihago.money.api.dressup.AddWishItemsReq;
import net.ihago.money.api.dressup.AddWishItemsRes;
import net.ihago.money.api.dressup.BatchGetMallItemsReq;
import net.ihago.money.api.dressup.BatchGetMallItemsRes;
import net.ihago.money.api.dressup.BatchGetUserDressingReq;
import net.ihago.money.api.dressup.BatchGetUserDressingRes;
import net.ihago.money.api.dressup.BatchGetWishInfoReq;
import net.ihago.money.api.dressup.BatchGetWishInfoRes;
import net.ihago.money.api.dressup.BatchGiftReq;
import net.ihago.money.api.dressup.BatchGiftRes;
import net.ihago.money.api.dressup.BatchPurchaseReq;
import net.ihago.money.api.dressup.BatchPurchaseRes;
import net.ihago.money.api.dressup.BuildTurnoverExpandReq;
import net.ihago.money.api.dressup.BuildTurnoverExpandRes;
import net.ihago.money.api.dressup.CheckUserReq;
import net.ihago.money.api.dressup.CheckUserRes;
import net.ihago.money.api.dressup.GetCurProductReq;
import net.ihago.money.api.dressup.GetCurProductRes;
import net.ihago.money.api.dressup.GetDeepLinkRecListReq;
import net.ihago.money.api.dressup.GetDeepLinkRecListRes;
import net.ihago.money.api.dressup.GetLatestRecvReq;
import net.ihago.money.api.dressup.GetLatestRecvRes;
import net.ihago.money.api.dressup.GetMyCouponsReq;
import net.ihago.money.api.dressup.GetMyCouponsRes;
import net.ihago.money.api.dressup.GetMyDressLogReq;
import net.ihago.money.api.dressup.GetMyDressLogRes;
import net.ihago.money.api.dressup.GetPaletteInfoReq;
import net.ihago.money.api.dressup.GetPaletteInfoRes;
import net.ihago.money.api.dressup.GetRecommendedDressupReq;
import net.ihago.money.api.dressup.GetRecommendedDressupRes;
import net.ihago.money.api.dressup.GetSuitRecListReq;
import net.ihago.money.api.dressup.GetSuitRecListRes;
import net.ihago.money.api.dressup.GetTabsReq;
import net.ihago.money.api.dressup.GetTabsRes;
import net.ihago.money.api.dressup.IsGenerateDressReq;
import net.ihago.money.api.dressup.IsGenerateDressRes;
import net.ihago.money.api.dressup.ListEditPartReq;
import net.ihago.money.api.dressup.ListEditPartRes;
import net.ihago.money.api.dressup.ListUserBagReq;
import net.ihago.money.api.dressup.ListUserBagRes;
import net.ihago.money.api.dressup.ListUserPriceBagReq;
import net.ihago.money.api.dressup.ListUserPriceBagRes;
import net.ihago.money.api.dressup.ListWishItemReq;
import net.ihago.money.api.dressup.ListWishItemRes;
import net.ihago.money.api.dressup.RecvCouponsReq;
import net.ihago.money.api.dressup.RecvCouponsRes;
import net.ihago.money.api.dressup.RemWishItemsReq;
import net.ihago.money.api.dressup.RemWishItemsRes;
import net.ihago.money.api.dressup.SetDressupColorReq;
import net.ihago.money.api.dressup.SetDressupColorRes;
import net.ihago.money.api.dressup.SetUserReq;
import net.ihago.money.api.dressup.SetUserRes;
import net.ihago.money.api.dressup.UpdateUserDressupReq;
import net.ihago.money.api.dressup.UpdateUserDressupRes;
import net.ihago.money.api.dressup.UpdateUserGenderReq;
import net.ihago.money.api.dressup.UpdateUserGenderRes;
import net.ihago.money.api.dressup.UseItemReq;
import net.ihago.money.api.dressup.UseItemRes;
import net.ihago.money.api.family.BatchGetRecFamilyReq;
import net.ihago.money.api.family.BatchGetRecFamilyRes;
import net.ihago.money.api.family.CallJoinAlreadyRoomReq;
import net.ihago.money.api.family.CallJoinAlreadyRoomRes;
import net.ihago.money.api.family.CleanBlacklistScoreReq;
import net.ihago.money.api.family.CleanBlacklistScoreRes;
import net.ihago.money.api.family.EmptyReq;
import net.ihago.money.api.family.GainReq;
import net.ihago.money.api.family.GainRsp;
import net.ihago.money.api.family.GetAllFamilyIDsReq;
import net.ihago.money.api.family.GetAllFamilyIDsRes;
import net.ihago.money.api.family.GetAllMonthRanksReq;
import net.ihago.money.api.family.GetAllMonthRanksRes;
import net.ihago.money.api.family.GetChannelLimitReq;
import net.ihago.money.api.family.GetChannelLimitRes;
import net.ihago.money.api.family.GetCoffersRecordsReq;
import net.ihago.money.api.family.GetCoffersRecordsRes;
import net.ihago.money.api.family.GetCoffersReq;
import net.ihago.money.api.family.GetCoffersRes;
import net.ihago.money.api.family.GetCoffersTaskReq;
import net.ihago.money.api.family.GetCoffersTaskRes;
import net.ihago.money.api.family.GetConfRsp;
import net.ihago.money.api.family.GetContributeRecordReq;
import net.ihago.money.api.family.GetContributeRecordRes;
import net.ihago.money.api.family.GetDailyScoreTaskInfoReq;
import net.ihago.money.api.family.GetDailyScoreTaskInfoRes;
import net.ihago.money.api.family.GetDisbandInfoReq;
import net.ihago.money.api.family.GetDisbandInfoRes;
import net.ihago.money.api.family.GetEnterRankReq;
import net.ihago.money.api.family.GetEnterRankRes;
import net.ihago.money.api.family.GetFamilyAllLvConfReq;
import net.ihago.money.api.family.GetFamilyAllLvConfRes;
import net.ihago.money.api.family.GetFamilyBaseInfoReq;
import net.ihago.money.api.family.GetFamilyBaseInfoRes;
import net.ihago.money.api.family.GetFamilyBaseInfosReq;
import net.ihago.money.api.family.GetFamilyBaseInfosRes;
import net.ihago.money.api.family.GetFamilyInfoReq;
import net.ihago.money.api.family.GetFamilyInfoRes;
import net.ihago.money.api.family.GetFamilyLcConfsRes;
import net.ihago.money.api.family.GetFamilyLvConfsReq;
import net.ihago.money.api.family.GetFamilyLvInfosReq;
import net.ihago.money.api.family.GetFamilyLvInfosRes;
import net.ihago.money.api.family.GetFamilyLvLimitInfosReq;
import net.ihago.money.api.family.GetFamilyLvLimitInfosRes;
import net.ihago.money.api.family.GetFamilyMembersReq;
import net.ihago.money.api.family.GetFamilyMembersRes;
import net.ihago.money.api.family.GetFamilyMonthRanksReq;
import net.ihago.money.api.family.GetFamilyMonthRanksRes;
import net.ihago.money.api.family.GetFamilyProfile4AppReq;
import net.ihago.money.api.family.GetFamilyProfile4AppRes;
import net.ihago.money.api.family.GetFamilyProfileReq;
import net.ihago.money.api.family.GetFamilyProfileRes;
import net.ihago.money.api.family.GetFamilyRewardReq;
import net.ihago.money.api.family.GetFamilyRewardRes;
import net.ihago.money.api.family.GetFamilyTimeMembersReq;
import net.ihago.money.api.family.GetFamilyTimeMembersRes;
import net.ihago.money.api.family.GetHighContributorsReq;
import net.ihago.money.api.family.GetHighContributorsRes;
import net.ihago.money.api.family.GetHonorReq;
import net.ihago.money.api.family.GetHonorRes;
import net.ihago.money.api.family.GetInfoByFidReq;
import net.ihago.money.api.family.GetInfoByFidRsp;
import net.ihago.money.api.family.GetLatestNewsReq;
import net.ihago.money.api.family.GetLatestNewsRes;
import net.ihago.money.api.family.GetMemberInfoRes;
import net.ihago.money.api.family.GetMemberInfoRsp;
import net.ihago.money.api.family.GetMemberLabelReq;
import net.ihago.money.api.family.GetMemberLabelRes;
import net.ihago.money.api.family.GetMemberLvInfoReq;
import net.ihago.money.api.family.GetMemberLvInfoRes;
import net.ihago.money.api.family.GetMemberLvStatisticsInfoReq;
import net.ihago.money.api.family.GetMemberLvStatisticsInfoRes;
import net.ihago.money.api.family.GetMonthRankRewardConfsReq;
import net.ihago.money.api.family.GetMonthRankRewardConfsRes;
import net.ihago.money.api.family.GetPersonalTaskReq;
import net.ihago.money.api.family.GetPersonalTaskRes;
import net.ihago.money.api.family.GetRankReq;
import net.ihago.money.api.family.GetRankRes;
import net.ihago.money.api.family.GetRecFamiliesReq;
import net.ihago.money.api.family.GetRecFamiliesRes;
import net.ihago.money.api.family.GetTasksReq;
import net.ihago.money.api.family.GetTasksRsp;
import net.ihago.money.api.family.GetTimeRanksReq;
import net.ihago.money.api.family.GetTimeRansRes;
import net.ihago.money.api.family.GetTopFamiliesReq;
import net.ihago.money.api.family.GetTopFamiliesRes;
import net.ihago.money.api.family.GetTopMembersReq;
import net.ihago.money.api.family.GetTopMembersRes;
import net.ihago.money.api.family.GetUpgradeRewardReq;
import net.ihago.money.api.family.GetUpgradeRewardRes;
import net.ihago.money.api.family.GetWeekRankRewardConfsReq;
import net.ihago.money.api.family.GetWeekRankRewardConfsRes;
import net.ihago.money.api.family.GetWeekRanksReq;
import net.ihago.money.api.family.GetWeekRanksRes;
import net.ihago.money.api.family.GetWeekTopFamiliesReq;
import net.ihago.money.api.family.GetWeekTopFamiliesRes;
import net.ihago.money.api.family.GetWeeklyRanksReq;
import net.ihago.money.api.family.GetWeeklyRanksRes;
import net.ihago.money.api.family.IsAlmostDisbandReq;
import net.ihago.money.api.family.IsAlmostDisbandRes;
import net.ihago.money.api.family.IsDividingReq;
import net.ihago.money.api.family.IsDividingRsp;
import net.ihago.money.api.family.IsPreparingReq;
import net.ihago.money.api.family.IsPreparingRsp;
import net.ihago.money.api.family.IsTodaySignInReq;
import net.ihago.money.api.family.IsTodaySignInRes;
import net.ihago.money.api.family.PayHonorReq;
import net.ihago.money.api.family.PayHonorRes;
import net.ihago.money.api.family.SetMemberLabelReq;
import net.ihago.money.api.family.SetMemberLabelRes;
import net.ihago.money.api.family.SignInReq;
import net.ihago.money.api.family.SignInRes;
import net.ihago.money.api.familymall.GetEntryInfoReq;
import net.ihago.money.api.familymall.GetEntryInfoRes;
import net.ihago.money.api.familyparty.BookingPartyReq;
import net.ihago.money.api.familyparty.BookingPartyRes;
import net.ihago.money.api.familyparty.CancelPartyReq;
import net.ihago.money.api.familyparty.CancelPartyRes;
import net.ihago.money.api.familyparty.CreatePartyReq;
import net.ihago.money.api.familyparty.CreatePartyRes;
import net.ihago.money.api.familyparty.CurrentPartyReq;
import net.ihago.money.api.familyparty.CurrentPartyRes;
import net.ihago.money.api.familyparty.FamilyPartyConfigReq;
import net.ihago.money.api.familyparty.FamilyPartyConfigRes;
import net.ihago.money.api.familyparty.GetWeeklyPartyTimesReq;
import net.ihago.money.api.familyparty.GetWeeklyPartyTimesRes;
import net.ihago.money.api.fans.GetLvConfsReq;
import net.ihago.money.api.fans.GetLvConfsRes;
import net.ihago.money.api.fans.GetTypeConfsReq;
import net.ihago.money.api.fans.GetTypeConfsRes;
import net.ihago.money.api.fans.GetWearingFansGroupInfoReq;
import net.ihago.money.api.fans.GetWearingFansGroupInfoRes;
import net.ihago.money.api.fans_club.BadgeAttachReq;
import net.ihago.money.api.fans_club.BadgeAttachRsp;
import net.ihago.money.api.fans_club.BadgeConfigReq;
import net.ihago.money.api.fans_club.BadgeConfigRsp;
import net.ihago.money.api.fans_club.FansInfoReq;
import net.ihago.money.api.fans_club.FansInfoRsp;
import net.ihago.money.api.fans_club.GetAllBadgesByUIDV2Req;
import net.ihago.money.api.fans_club.GetAllBadgesByUIDV2Rsp;
import net.ihago.money.api.fans_club.GetBadgesAttachedReq;
import net.ihago.money.api.fans_club.GetBadgesAttachedRsp;
import net.ihago.money.api.fans_club.LiveInfoReq;
import net.ihago.money.api.fans_club.LiveInfoRsp;
import net.ihago.money.api.fans_club.LvConfigReq;
import net.ihago.money.api.fans_club.LvConfigRsp;
import net.ihago.money.api.fans_club.ProfileReq;
import net.ihago.money.api.fans_club.ProfileRsp;
import net.ihago.money.api.fans_club.UCenterReq;
import net.ihago.money.api.fans_club.UCenterRsp;
import net.ihago.money.api.financecenter.GetBagCommodityReq;
import net.ihago.money.api.financecenter.GetBagCommodityRes;
import net.ihago.money.api.firstrechargeac.GetGiftInfosReq;
import net.ihago.money.api.firstrechargeac.GetGiftInfosRes;
import net.ihago.money.api.fleettask.AuditTeamReq;
import net.ihago.money.api.fleettask.AuditTeamRes;
import net.ihago.money.api.fleettask.DisbandTeamReq;
import net.ihago.money.api.fleettask.DisbandTeamRes;
import net.ihago.money.api.fleettask.GetEntranceInfoReq;
import net.ihago.money.api.fleettask.GetEntranceInfoRes;
import net.ihago.money.api.fleettask.GetFleetInfoReq;
import net.ihago.money.api.fleettask.GetFleetInfoRes;
import net.ihago.money.api.fleettask.KickTeamUserReq;
import net.ihago.money.api.fleettask.KickTeamUserRes;
import net.ihago.money.api.floatingwindow.ReportUserCloseReq;
import net.ihago.money.api.floatingwindow.ReportUserCloseRes;
import net.ihago.money.api.floatingwindow.ReportUserMinimizeReq;
import net.ihago.money.api.floatingwindow.ReportUserMinimizeRes;
import net.ihago.money.api.gamecoin.GetGiveCoinReq;
import net.ihago.money.api.gamecoin.GetGiveCoinRes;
import net.ihago.money.api.gamecoin.GetJoinCoinReq;
import net.ihago.money.api.gamecoin.GetJoinCoinRes;
import net.ihago.money.api.gameuser.GetGameInfoReq;
import net.ihago.money.api.gameuser.GetGameInfoRes;
import net.ihago.money.api.giftpanel.GetGiftDescriptionReq;
import net.ihago.money.api.giftpanel.GetGiftDescriptionRes;
import net.ihago.money.api.giftwall.GetGiftRankReq;
import net.ihago.money.api.giftwall.GetGiftRankRes;
import net.ihago.money.api.giftwall.GetGiftwallEntranceReq;
import net.ihago.money.api.giftwall.GetGiftwallEntranceRes;
import net.ihago.money.api.giftwall.GetGiftwallReq;
import net.ihago.money.api.giftwall.GetGiftwallRes;
import net.ihago.money.api.giftwall.GetTabCardGiftReq;
import net.ihago.money.api.giftwall.GetTabCardGiftRes;
import net.ihago.money.api.giftwall.MgrAddGiftCardReq;
import net.ihago.money.api.giftwall.MgrAddGiftCardRes;
import net.ihago.money.api.giftwall.MgrEditCardReq;
import net.ihago.money.api.giftwall.MgrEditCardRes;
import net.ihago.money.api.giftwall.MgrEditGiftReq;
import net.ihago.money.api.giftwall.MgrEditGiftRes;
import net.ihago.money.api.giftwall.MgrEditTabReq;
import net.ihago.money.api.giftwall.MgrEditTabRes;
import net.ihago.money.api.giftwall.MgrGetCardReq;
import net.ihago.money.api.giftwall.MgrGetCardRes;
import net.ihago.money.api.giftwall.MgrGetGiftReq;
import net.ihago.money.api.giftwall.MgrGetGiftRes;
import net.ihago.money.api.giftwall.MgrGetTabReq;
import net.ihago.money.api.giftwall.MgrGetTabRes;
import net.ihago.money.api.giftwall.ThanksReq;
import net.ihago.money.api.giftwall.ThanksRes;
import net.ihago.money.api.giftwish.GetWishReq;
import net.ihago.money.api.giftwish.GetWishRes;
import net.ihago.money.api.giftwish.SetWishEnableReq;
import net.ihago.money.api.giftwish.SetWishEnableRes;
import net.ihago.money.api.giftwish.SetWishReq;
import net.ihago.money.api.giftwish.SetWishRes;
import net.ihago.money.api.giftwish.UpdateWishReq;
import net.ihago.money.api.giftwish.UpdateWishRes;
import net.ihago.money.api.globalmetadata.BatchGetCommodityTabReq;
import net.ihago.money.api.globalmetadata.BatchGetCommodityTabRes;
import net.ihago.money.api.globalmetadata.BatchSyncCommodityTabReq;
import net.ihago.money.api.globalmetadata.BatchSyncCommodityTabRes;
import net.ihago.money.api.globalmetadata.CreateCommodityTabReq;
import net.ihago.money.api.globalmetadata.CreateCommodityTabRes;
import net.ihago.money.api.globalmetadata.CreateUGCCommodityReq;
import net.ihago.money.api.globalmetadata.CreateUGCCommodityRes;
import net.ihago.money.api.globalmetadata.DeleteCommodityTabReq;
import net.ihago.money.api.globalmetadata.DeleteCommodityTabRes;
import net.ihago.money.api.globalmetadata.ListCommodityTabReq;
import net.ihago.money.api.globalmetadata.ListCommodityTabRes;
import net.ihago.money.api.globalmetadata.UpdateCommodityTabReq;
import net.ihago.money.api.globalmetadata.UpdateCommodityTabRes;
import net.ihago.money.api.hitbymouth.CloseGameReq;
import net.ihago.money.api.hitbymouth.CloseGameRes;
import net.ihago.money.api.hitbymouth.PublishAnswerReq;
import net.ihago.money.api.hitbymouth.PublishAnswerRes;
import net.ihago.money.api.hitbymouth.RandomWordReq;
import net.ihago.money.api.hitbymouth.RandomWordRes;
import net.ihago.money.api.inshow.AddInshowBySecsReq;
import net.ihago.money.api.inshow.AddInshowBySescRes;
import net.ihago.money.api.inshow.AddInshowReq;
import net.ihago.money.api.inshow.AddInshowRes;
import net.ihago.money.api.inshow.DelInshowReq;
import net.ihago.money.api.inshow.DelInshowRes;
import net.ihago.money.api.inshow.DelInshowsReq;
import net.ihago.money.api.inshow.DelInshowsRes;
import net.ihago.money.api.inshow.GetInshowConfsReq;
import net.ihago.money.api.inshow.GetInshowConfsRes;
import net.ihago.money.api.inshow.GetInshowInfosReq;
import net.ihago.money.api.inshow.GetInshowInfosRes;
import net.ihago.money.api.inshow.GetInshowsReq;
import net.ihago.money.api.inshow.GetInshowsRes;
import net.ihago.money.api.inshow.GetWearingInshowReq;
import net.ihago.money.api.inshow.GetWearingInshowRes;
import net.ihago.money.api.inshow.TakeOffCurShowReq;
import net.ihago.money.api.inshow.TakeOffCurShowRes;
import net.ihago.money.api.inshow.TakeOffReq;
import net.ihago.money.api.inshow.TakeOffRes;
import net.ihago.money.api.inshow.WearInshowReq;
import net.ihago.money.api.inshow.WearInshowRes;
import net.ihago.money.api.interact.GetFlyQuickEntryInfoReq;
import net.ihago.money.api.interact.GetFlyQuickEntryInfoRes;
import net.ihago.money.api.interact.GetQuickEntryInfoReq;
import net.ihago.money.api.interact.GetQuickEntryInfoRes;
import net.ihago.money.api.interact.HoldSeatReq;
import net.ihago.money.api.interact.HoldSeatRes;
import net.ihago.money.api.itemguide.ClickItemEntryReq;
import net.ihago.money.api.itemguide.ClickItemEntryRes;
import net.ihago.money.api.mask.GetMasksReq;
import net.ihago.money.api.mask.GetMasksRes;
import net.ihago.money.api.matchpoint.GrabReq;
import net.ihago.money.api.matchpoint.GrabRes;
import net.ihago.money.api.medal.GetMedalConfsReq;
import net.ihago.money.api.medal.GetMedalConfsRes;
import net.ihago.money.api.medal.GetMedalsReq;
import net.ihago.money.api.medal.GetMedalsRes;
import net.ihago.money.api.medal.GetMiniCardMedalsReq;
import net.ihago.money.api.medal.GetMiniCardMedalsRes;
import net.ihago.money.api.medal.GetWearingInfosReq;
import net.ihago.money.api.medal.GetWearingInfosRes;
import net.ihago.money.api.metadata.BatchGetCommoditiesReq;
import net.ihago.money.api.metadata.BatchGetCommoditiesRes;
import net.ihago.money.api.metadata.GetCommodityReq;
import net.ihago.money.api.metadata.GetCommodityRes;
import net.ihago.money.api.metadata.ListPreloadCommoditiesReq;
import net.ihago.money.api.metadata.ListPreloadCommoditiesRes;
import net.ihago.money.api.mgrstat.GetUserRoomRoleReq;
import net.ihago.money.api.mgrstat.GetUserRoomRoleRes;
import net.ihago.money.api.micwave.AddCpMicwaveReq;
import net.ihago.money.api.micwave.AddCpMicwaveRsp;
import net.ihago.money.api.micwave.DelCpMicwaveReq;
import net.ihago.money.api.micwave.DelCpMicwaveRsp;
import net.ihago.money.api.micwave.GetCpMicEffectConfigReq;
import net.ihago.money.api.micwave.GetCpMicEffectConfigRes;
import net.ihago.money.api.micwave.GetMicwaveConfReq;
import net.ihago.money.api.micwave.GetMicwaveConfRsp;
import net.ihago.money.api.micwave.GetRoomCpMicEffectReq;
import net.ihago.money.api.micwave.GetRoomCpMicEffectRes;
import net.ihago.money.api.micwave.GetUserMicwaveReq;
import net.ihago.money.api.micwave.GetUserMicwaveRsp;
import net.ihago.money.api.mpl.GetUserVitalityRupeeRes;
import net.ihago.money.api.mpl.GetVitalityRupeeReq;
import net.ihago.money.api.newcomerguide.NewComerEnterRoomReq;
import net.ihago.money.api.newcomerguide.NewComerEnterRoomRes;
import net.ihago.money.api.newcomerguide.SendPropDoneReq;
import net.ihago.money.api.newcomerguide.SendPropDoneRes;
import net.ihago.money.api.newcomerguide.WhiteUserLabelReq;
import net.ihago.money.api.newcomerguide.WhiteUserLabelRes;
import net.ihago.money.api.newuserlabel.GetMicGiftReq;
import net.ihago.money.api.newuserlabel.GetMicGiftRes;
import net.ihago.money.api.newuserlabel.InquireLabelReq;
import net.ihago.money.api.newuserlabel.InquireLabelRes;
import net.ihago.money.api.noble.GetUserNobleReq;
import net.ihago.money.api.noble.GetUserNobleRes;
import net.ihago.money.api.nobleprize.GetUserCardBgReq;
import net.ihago.money.api.nobleprize.GetUserCardBgRes;
import net.ihago.money.api.nobleprize.GetUserShoutInfoReq;
import net.ihago.money.api.nobleprize.GetUserShoutInfoRes;
import net.ihago.money.api.nobleprize.SendShoutReq;
import net.ihago.money.api.nobleprize.SendShoutRes;
import net.ihago.money.api.noblerebate.GetGuideInfoReq;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;
import net.ihago.money.api.orderbox.FinishOrderReq;
import net.ihago.money.api.orderbox.FinishOrderRes;
import net.ihago.money.api.pay.ConsumeProductRequest;
import net.ihago.money.api.pay.ConsumeProductResponse;
import net.ihago.money.api.pay.GetCharmValueRequest;
import net.ihago.money.api.pay.GetCharmValueResponse;
import net.ihago.money.api.pay.GetUserRevenueRequest;
import net.ihago.money.api.pay.GetUserRevenueResponse;
import net.ihago.money.api.paylevel.GetCommonDescForPayLevelReq;
import net.ihago.money.api.paylevel.GetCommonDescForPayLevelRes;
import net.ihago.money.api.paylevel.GetPayLevelAndPrivilegeReq;
import net.ihago.money.api.paylevel.GetPayLevelAndPrivilegeRes;
import net.ihago.money.api.paylevel.GetPayLevelSimpleByUidReq;
import net.ihago.money.api.paylevel.GetPayLevelSimpleByUidRes;
import net.ihago.money.api.paylevel.ListRechargeTabInfoReq;
import net.ihago.money.api.paylevel.ListRechargeTabInfoRes;
import net.ihago.money.api.pkreward.GetUserRewardInfoReq;
import net.ihago.money.api.pkreward.GetUserRewardInfoRes;
import net.ihago.money.api.pksys.AnchorInfoReq;
import net.ihago.money.api.pksys.AnchorInfoRes;
import net.ihago.money.api.pksys.BatchGetStageInfoReq;
import net.ihago.money.api.pksys.BatchGetStageInfoRes;
import net.ihago.money.api.pksys.PkExplainReq;
import net.ihago.money.api.pksys.PkExplainRes;
import net.ihago.money.api.pksys.PkRecordReq;
import net.ihago.money.api.pksys.PkRecordRes;
import net.ihago.money.api.pksys.StageRewardsReq;
import net.ihago.money.api.pksys.StageRewardsRes;
import net.ihago.money.api.privilege.BatchGetRoomFrameReq;
import net.ihago.money.api.privilege.BatchGetRoomFrameRes;
import net.ihago.money.api.privilege.GetGiftEffectConfsReq;
import net.ihago.money.api.privilege.GetGiftEffectConfsRes;
import net.ihago.money.api.privilege.GetGiftEffectsReq;
import net.ihago.money.api.privilege.GetGiftEffectsRes;
import net.ihago.money.api.privilege.GetHatCfgReq;
import net.ihago.money.api.privilege.GetHatCfgRes;
import net.ihago.money.api.privilege.GetRoomSeatHatsReq;
import net.ihago.money.api.privilege.GetRoomSeatHatsRes;
import net.ihago.money.api.privilege.GetRoomSeatWheatsReq;
import net.ihago.money.api.privilege.GetRoomSeatWheatsRes;
import net.ihago.money.api.privilege.GetUserWheatReq;
import net.ihago.money.api.privilege.GetUserWheatRes;
import net.ihago.money.api.privilege.GetWheatCfgReq;
import net.ihago.money.api.privilege.GetWheatCfgRes;
import net.ihago.money.api.privilege.HavePrivilegeReq;
import net.ihago.money.api.privilege.HavePrivilegeRes;
import net.ihago.money.api.privilegemall.GetBigEmojiGoodListReq;
import net.ihago.money.api.privilegemall.GetBigEmojiGoodListRes;
import net.ihago.money.api.rechargepage.GetUserRechargeURLReq;
import net.ihago.money.api.rechargepage.GetUserRechargeURLRes;
import net.ihago.money.api.redpacket.GetPacketInfoReq;
import net.ihago.money.api.redpacket.GetPacketInfoRes;
import net.ihago.money.api.redpacket.GetSendConfigReq;
import net.ihago.money.api.redpacket.GetSendConfigRes;
import net.ihago.money.api.redpacket.GrabPacketReq;
import net.ihago.money.api.redpacket.GrabPacketRes;
import net.ihago.money.api.redpacket.SendPacketReq;
import net.ihago.money.api.redpacket.SendPacketRes;
import net.ihago.money.api.renew.GetRenewReq;
import net.ihago.money.api.renew.GetRenewRes;
import net.ihago.money.api.renew.MgrCloseRenewReq;
import net.ihago.money.api.renew.MgrCloseRenewRes;
import net.ihago.money.api.renew.MgrGetRenewReq;
import net.ihago.money.api.renew.MgrGetRenewRes;
import net.ihago.money.api.renew.MgrOpenRenewReq;
import net.ihago.money.api.renew.MgrOpenRenewRes;
import net.ihago.money.api.renew.OpenRenewReq;
import net.ihago.money.api.renew.OpenRenewRes;
import net.ihago.money.api.renew.ResetOpenRenewReq;
import net.ihago.money.api.renew.ResetOpenRenewRes;
import net.ihago.money.api.report.OpenViewEventReq;
import net.ihago.money.api.report.OpenViewEventRes;
import net.ihago.money.api.roomnotify.GetDressUpPopReq;
import net.ihago.money.api.roomnotify.GetDressUpPopRes;
import net.ihago.money.api.spinach.CloseReq;
import net.ihago.money.api.spinach.CloseRes;
import net.ihago.money.api.spinach.GetConfsReq;
import net.ihago.money.api.spinach.GetConfsRes;
import net.ihago.money.api.spinach.GetInfoReq;
import net.ihago.money.api.spinach.GetInfoRes;
import net.ihago.money.api.spinach.GetWinRecordsReq;
import net.ihago.money.api.spinach.GetWinRecordsRes;
import net.ihago.money.api.spinach.OpenReq;
import net.ihago.money.api.spinach.OpenRes;
import net.ihago.money.api.starry.GetAnchorInfoReq;
import net.ihago.money.api.starry.GetAnchorInfoRes;
import net.ihago.money.api.starry.GetLiveResultReq;
import net.ihago.money.api.starry.GetLiveResultRes;
import net.ihago.money.api.starry.GetStarryInfoReq;
import net.ihago.money.api.starry.GetStarryInfoRes;
import net.ihago.money.api.starry.GetTaskInfoReq;
import net.ihago.money.api.starry.GetTaskInfoRes;
import net.ihago.money.api.starry.ShareRoomReq;
import net.ihago.money.api.starry.ShareRoomRes;
import net.ihago.money.api.theme3d.BuyThemeReq;
import net.ihago.money.api.theme3d.BuyThemeRes;
import net.ihago.money.api.theme3d.BuyTicketReq;
import net.ihago.money.api.theme3d.BuyTicketRes;
import net.ihago.money.api.theme3d.CheckUserThemeRightReq;
import net.ihago.money.api.theme3d.CheckUserThemeRightRes;
import net.ihago.money.api.theme3d.GetRoomLevelReq;
import net.ihago.money.api.theme3d.GetRoomLevelRes;
import net.ihago.money.api.theme3d.GetRoomLvInfoReq;
import net.ihago.money.api.theme3d.GetRoomLvInfoRes;
import net.ihago.money.api.theme3d.GetThemeSummaryReq;
import net.ihago.money.api.theme3d.GetThemeSummaryRes;
import net.ihago.money.api.theme3d.GetThemesReq;
import net.ihago.money.api.theme3d.GetThemesRes;
import net.ihago.money.api.theme3d.ListAllRoomLvCfgReq;
import net.ihago.money.api.theme3d.ListAllRoomLvCfgRes;
import net.ihago.money.api.theme3d.ListThemeAllFurnitureStatusReq;
import net.ihago.money.api.theme3d.ListThemeAllFurnitureStatusRes;
import net.ihago.money.api.theme3d.ListThemeFurnitureStatusReq;
import net.ihago.money.api.theme3d.ListThemeFurnitureStatusRes;
import net.ihago.money.api.theme3d.SetFurnitureLvShowReq;
import net.ihago.money.api.theme3d.SetFurnitureLvShowRes;
import net.ihago.money.api.theme3d.UpgradeQuickReq;
import net.ihago.money.api.theme3d.UpgradeQuickRes;
import net.ihago.money.api.theme3d.UpgradeStartReq;
import net.ihago.money.api.theme3d.UpgradeStartRes;
import net.ihago.money.api.throwthunder.EndGameReq;
import net.ihago.money.api.throwthunder.EndGameRes;
import net.ihago.money.api.throwthunder.GetGameMicsReq;
import net.ihago.money.api.throwthunder.GetGameMicsRes;
import net.ihago.money.api.throwthunder.GetMicThunderReq;
import net.ihago.money.api.throwthunder.GetMicThunderRes;
import net.ihago.money.api.throwthunder.GetPgInfoReq;
import net.ihago.money.api.throwthunder.GetPgInfoRes;
import net.ihago.money.api.touchbubble.ClaimFreeGiftReq;
import net.ihago.money.api.touchbubble.ClaimFreeGiftRes;
import net.ihago.money.api.touchbubble.SendBubbleReq;
import net.ihago.money.api.touchbubble.SendBubbleRes;
import net.ihago.money.api.truthordare.GetGameInfoRsp;
import net.ihago.money.api.truthordare.PlayGameReq;
import net.ihago.money.api.truthordare.PlayGameRsp;
import net.ihago.money.api.truthordare.ReportEndReq;
import net.ihago.money.api.truthordare.ReportEndRsp;
import net.ihago.money.api.truthordare.SetSeatsReq;
import net.ihago.money.api.truthordare.SetSeatsRsp;
import net.ihago.money.api.turntableclg.CheckEntryReq;
import net.ihago.money.api.turntableclg.CheckEntryRes;
import net.ihago.money.api.usercard.BatchGetNobleBaseInfoReq;
import net.ihago.money.api.usercard.BatchGetNobleBaseInfoRes;
import net.ihago.money.api.usercard.GetIdentifyCardConfigReq;
import net.ihago.money.api.usercard.GetIdentifyCardConfigRes;
import net.ihago.money.api.usercard.GetUserIdentifyCardReq;
import net.ihago.money.api.usercard.GetUserIdentifyCardRes;
import net.ihago.money.api.usercard.GetVipBrandAndAuthReq;
import net.ihago.money.api.usercard.GetVipBrandAndAuthRes;
import net.ihago.money.api.userlevel.GetPersonalCenterInfoReq;
import net.ihago.money.api.userlevel.GetPersonalCenterInfoRes;
import net.ihago.money.api.vipid.GetLevelConfReq;
import net.ihago.money.api.vipid.GetLevelConfRes;
import net.ihago.money.api.vote.CloseVoteReq;
import net.ihago.money.api.vote.CloseVoteRes;
import net.ihago.money.api.vote.CreateVoteReq;
import net.ihago.money.api.vote.CreateVoteRes;
import net.ihago.money.api.vote.GetVoteReq;
import net.ihago.money.api.vote.GetVoteRes;
import net.ihago.money.api.vote.SettleVoteReq;
import net.ihago.money.api.vote.SettleVoteRes;
import net.ihago.money.api.vote.VoteReq;
import net.ihago.money.api.vote.VoteRes;
import net.ihago.msg.api.msg.BatchSetDisturbSwitchReq;
import net.ihago.msg.api.msg.BatchSetDisturbSwitchRsp;
import net.ihago.msg.api.msg.SetDisturbSwitchReq;
import net.ihago.msg.api.msg.SetDisturbSwitchRes;
import net.ihago.official.srv.group.GetGroupInfoByGidReq;
import net.ihago.official.srv.group.GetGroupInfoByGidRes;
import net.ihago.official.srv.group.JoinGroupReq;
import net.ihago.official.srv.group.JoinGroupRes;
import net.ihago.omega.api.gamelead.SendOfficialIMReq;
import net.ihago.omega.api.gamelead.SendOfficialIMRes;
import net.ihago.omega.api.socialmedia.GetAddFriendsEntryReq;
import net.ihago.omega.api.socialmedia.GetAddFriendsEntryRsp;
import net.ihago.omega.api.socialmedia.GetHomePageBarReq;
import net.ihago.omega.api.socialmedia.GetHomePageBarRsp;
import net.ihago.omega.api.socialmedia.GetPersonalCenterReq;
import net.ihago.omega.api.socialmedia.GetPersonalCenterRsp;
import net.ihago.omega.api.socialmedia.GetVideoConfigReq;
import net.ihago.omega.api.socialmedia.GetVideoConfigRes;
import net.ihago.omega.api.socialmedia.SendOfficialIMRsp;
import net.ihago.omega.api.stickies.ApplyStickyReq;
import net.ihago.omega.api.stickies.ApplyStickyRes;
import net.ihago.omega.api.stickies.GetAllStickiesReq;
import net.ihago.omega.api.stickies.GetAllStickiesRes;
import net.ihago.omega.api.stickies.GetNowStickiesReq;
import net.ihago.omega.api.stickies.GetNowStickiesRes;
import net.ihago.omega.api.stickies.RemoveStickyReq;
import net.ihago.omega.api.stickies.RemoveStickyRes;
import net.ihago.online.srv.online.GetOnlineStatusReq;
import net.ihago.online.srv.online.GetOnlineStatusRes;
import net.ihago.online.srv.online.RandomGetOnlineUserReq;
import net.ihago.online.srv.online.RandomGetOnlineUserRes;
import net.ihago.oss.api.upload.BlobInfoFromURLReq;
import net.ihago.oss.api.upload.BlobInfoFromURLRsp;
import net.ihago.oss.api.upload.UploadTokenForAppReq;
import net.ihago.oss.api.upload.UploadTokenForAppRsp;
import net.ihago.oss.api.upload.UploadTokenReq;
import net.ihago.oss.api.upload.UploadTokenRsp;
import net.ihago.policy.srv.minors.GetAgeLevelReq;
import net.ihago.policy.srv.minors.GetAgeLevelRes;
import net.ihago.rec.srv.home.GetAllTagReq;
import net.ihago.rec.srv.home.GetAllTagRes;
import net.ihago.rec.srv.home.GetAutoRefreshTabGamesReq;
import net.ihago.rec.srv.home.GetAutoRefreshTabGamesRes;
import net.ihago.rec.srv.home.GetCoinGamesReq;
import net.ihago.rec.srv.home.GetCoinGamesRes;
import net.ihago.rec.srv.home.GetCollectedGameReq;
import net.ihago.rec.srv.home.GetCollectedGameRes;
import net.ihago.rec.srv.home.GetFriendStatusReq;
import net.ihago.rec.srv.home.GetFriendStatusRes;
import net.ihago.rec.srv.home.GetGameBriefInfoReq;
import net.ihago.rec.srv.home.GetGameBriefInfoRes;
import net.ihago.rec.srv.home.GetGameExitPopReq;
import net.ihago.rec.srv.home.GetGameExitPopRes;
import net.ihago.rec.srv.home.GetGameExtIconReq;
import net.ihago.rec.srv.home.GetGameExtIconRes;
import net.ihago.rec.srv.home.GetGameIconReq;
import net.ihago.rec.srv.home.GetGameIconRes;
import net.ihago.rec.srv.home.GetGameIdsByActiveReq;
import net.ihago.rec.srv.home.GetGameIdsByActiveRes;
import net.ihago.rec.srv.home.GetGameListByChatReq;
import net.ihago.rec.srv.home.GetGameListByChatRes;
import net.ihago.rec.srv.home.GetGameMetaReq;
import net.ihago.rec.srv.home.GetGameMetaRes;
import net.ihago.rec.srv.home.GetGameNameReq;
import net.ihago.rec.srv.home.GetGameNameRes;
import net.ihago.rec.srv.home.GetGameNotifyInfoReq;
import net.ihago.rec.srv.home.GetGameNotifyInfoRes;
import net.ihago.rec.srv.home.GetGameStatics4LudoisleReq;
import net.ihago.rec.srv.home.GetGameStatics4LudoisleRes;
import net.ihago.rec.srv.home.GetGameStaticsReq;
import net.ihago.rec.srv.home.GetGameStaticsRes;
import net.ihago.rec.srv.home.GetGameTabsReq;
import net.ihago.rec.srv.home.GetGameTabsRes;
import net.ihago.rec.srv.home.GetGoldCoinWithGradeTypeReq;
import net.ihago.rec.srv.home.GetGoldCoinWithGradeTypeRes;
import net.ihago.rec.srv.home.GetGrayReq;
import net.ihago.rec.srv.home.GetGrayRes;
import net.ihago.rec.srv.home.GetHomePageV2Req;
import net.ihago.rec.srv.home.GetHomePageV2Res;
import net.ihago.rec.srv.home.GetIMGameListReq;
import net.ihago.rec.srv.home.GetIMGameListRes;
import net.ihago.rec.srv.home.GetIMGameListV2Req;
import net.ihago.rec.srv.home.GetIMGameListV2Res;
import net.ihago.rec.srv.home.GetPopupsReq;
import net.ihago.rec.srv.home.GetPopupsRes;
import net.ihago.rec.srv.home.GetPreLoadGameReq;
import net.ihago.rec.srv.home.GetPreLoadGameRes;
import net.ihago.rec.srv.home.GetRanksGamesReq;
import net.ihago.rec.srv.home.GetRanksGamesRes;
import net.ihago.rec.srv.home.GetRecommandGamesFor33700Req;
import net.ihago.rec.srv.home.GetRecommandGamesFor33700Res;
import net.ihago.rec.srv.home.GetRedGemStoneHorseRacesReq;
import net.ihago.rec.srv.home.GetRedGemStoneHorseRacesRes;
import net.ihago.rec.srv.home.GetResembleGameReq;
import net.ihago.rec.srv.home.GetResembleGameRes;
import net.ihago.rec.srv.home.GetRoomGamesReq;
import net.ihago.rec.srv.home.GetRoomGamesRes;
import net.ihago.rec.srv.home.GetRoomPopupsGIDSReq;
import net.ihago.rec.srv.home.GetRoomPopupsGIDSRes;
import net.ihago.rec.srv.home.GetSpecialTabContentReq;
import net.ihago.rec.srv.home.GetSpecialTabContentRes;
import net.ihago.rec.srv.home.ListAlgoRecomGamesReq;
import net.ihago.rec.srv.home.ListAlgoRecomGamesRes;
import net.ihago.rec.srv.home.ReserveReq;
import net.ihago.rec.srv.home.ReserveRes;
import net.ihago.rec.srv.home.SearchGamesReq;
import net.ihago.rec.srv.home.SearchGamesRes;
import net.ihago.rec.srv.home.ServerFindAllInnerGameReq;
import net.ihago.rec.srv.home.ServerFindAllInnerGameRes;
import net.ihago.rec.srv.home.ServerFindValidGameReq;
import net.ihago.rec.srv.home.ServerFindValidGameRes;
import net.ihago.rec.srv.home.ServerGetActInfoReq;
import net.ihago.rec.srv.home.ServerGetActInfoRes;
import net.ihago.rec.srv.home.ServerGetAllGamesMultiLangsReq;
import net.ihago.rec.srv.home.ServerGetAllGamesMultiLangsRes;
import net.ihago.rec.srv.home.ServerGetAllLangCodesReq;
import net.ihago.rec.srv.home.ServerGetAllLangCodesRes;
import net.ihago.rec.srv.home.ServerGetChannelTagIconReq;
import net.ihago.rec.srv.home.ServerGetChannelTagIconRes;
import net.ihago.rec.srv.home.ServerGetGameInfoByGidsReq;
import net.ihago.rec.srv.home.ServerGetGameInfoByGidsRes;
import net.ihago.rec.srv.home.ServerGetGameServerInfoReq;
import net.ihago.rec.srv.home.ServerGetGameServerInfoRes;
import net.ihago.rec.srv.home.ServerGetGangupGamesReq;
import net.ihago.rec.srv.home.ServerGetGangupGamesRes;
import net.ihago.rec.srv.home.ServerGetOutterGameReq;
import net.ihago.rec.srv.home.ServerGetOutterGameRes;
import net.ihago.rec.srv.home.ServerGetValidBizInfoForMatchReq;
import net.ihago.rec.srv.home.ServerGetValidBizInfoForMatchRes;
import net.ihago.rec.srv.home.ServerIsRadioReq;
import net.ihago.rec.srv.home.ServerIsRadioRes;
import net.ihago.rec.srv.home.UpdateCollectedGameReq;
import net.ihago.rec.srv.home.UpdateCollectedGameRes;
import net.ihago.rec.srv.userlevel.GetUserLevelInfoReq;
import net.ihago.rec.srv.userlevel.GetUserLevelInfoRes;
import net.ihago.rec.srv.userlevel.GetUserLevelStaticDataReq;
import net.ihago.rec.srv.userlevel.GetUserLevelStaticDataRes;
import net.ihago.rec.srv.usertag.AdminDeleteUserTagReq;
import net.ihago.rec.srv.usertag.AdminDeleteUserTagRes;
import net.ihago.rec.srv.usertag.AdminGetEnumReq;
import net.ihago.rec.srv.usertag.AdminGetEnumRes;
import net.ihago.rec.srv.usertag.AdminTagListReq;
import net.ihago.rec.srv.usertag.AdminTagListRes;
import net.ihago.rec.srv.usertag.AdminUpsertTagReq;
import net.ihago.rec.srv.usertag.AdminUpsertTagRes;
import net.ihago.rec.srv.usertag.GetAllTagListReq;
import net.ihago.rec.srv.usertag.GetAllTagListRes;
import net.ihago.rec.srv.usertag.GetGameTagsWithGameIDsReq;
import net.ihago.rec.srv.usertag.GetGameTagsWithGameIDsRes;
import net.ihago.rec.srv.usertag.GetUserTagsRes;
import net.ihago.rec.srv.usertag.UpdateUserTagsReq;
import net.ihago.rec.srv.usertag.UpdateUserTagsRes;
import net.ihago.recommend.api.discovery.GetFirstPageMastersReq;
import net.ihago.recommend.api.discovery.GetFirstPageMastersRes;
import net.ihago.recommend.api.discovery.GetFirstPageRankListsReq;
import net.ihago.recommend.api.discovery.GetFirstPageRankListsRes;
import net.ihago.recommend.api.discovery.GetGameMastersReq;
import net.ihago.recommend.api.discovery.GetGameMastersRes;
import net.ihago.recommend.api.discovery.GetKtvMastersReq;
import net.ihago.recommend.api.discovery.GetKtvMastersRes;
import net.ihago.recommend.api.discovery.GetPartyMastersReq;
import net.ihago.recommend.api.discovery.GetPartyMastersRes;
import net.ihago.recommend.api.discovery.GetRankListReq;
import net.ihago.recommend.api.discovery.GetRankListRes;
import net.ihago.recommend.api.discovery.GetUserRankReq;
import net.ihago.recommend.api.discovery.GetUserRankRes;
import net.ihago.recommend.api.family.GetAllFamilyTabsReq;
import net.ihago.recommend.api.family.GetAllFamilyTabsRes;
import net.ihago.recommend.api.family.GetLabelsReq;
import net.ihago.recommend.api.family.GetLabelsRes;
import net.ihago.recommend.api.family.GetTabFamilyReq;
import net.ihago.recommend.api.family.GetTabFamilyRes;
import net.ihago.recommend.api.family.ListRecommendedFamiliesReq;
import net.ihago.recommend.api.family.ListRecommendedFamiliesRes;
import net.ihago.recommend.api.family.NotifySendGiftReq;
import net.ihago.recommend.api.family.NotifySendGiftRes;
import net.ihago.room.api.bigemoji.GetRouletteConfigRequest;
import net.ihago.room.api.bigemoji.GetRouletteConfigResponse;
import net.ihago.room.api.bigemoji.GetTabListReq;
import net.ihago.room.api.bigemoji.GetTabListRes;
import net.ihago.room.api.bigemoji.GetTabTipsReq;
import net.ihago.room.api.bigemoji.GetTabTipsRes;
import net.ihago.room.api.bigemoji.SendRequest;
import net.ihago.room.api.bigemoji.SendResponse;
import net.ihago.room.api.bigemoji.SendRouletteRequest;
import net.ihago.room.api.bigemoji.SendRouletteResponse;
import net.ihago.room.api.calculator.BatchForceRestartCalculatorReq;
import net.ihago.room.api.calculator.BatchForceRestartCalculatorRes;
import net.ihago.room.api.calculator.CloseRoomCalculatorReq;
import net.ihago.room.api.calculator.CloseRoomCalculatorRes;
import net.ihago.room.api.calculator.ForceRestartCalculatorReq;
import net.ihago.room.api.calculator.ForceRestartCalculatorRes;
import net.ihago.room.api.calculator.GetAnchorShowDataReq;
import net.ihago.room.api.calculator.GetAnchorShowDataRes;
import net.ihago.room.api.calculator.GetCharmContributorsRankReq;
import net.ihago.room.api.calculator.GetCharmContributorsRankRes;
import net.ihago.room.api.calculator.GetPickMeCharmValueReq;
import net.ihago.room.api.calculator.GetPickMeCharmValueRes;
import net.ihago.room.api.calculator.GetRoomCalculatorConfigReq;
import net.ihago.room.api.calculator.GetRoomCalculatorConfigRes;
import net.ihago.room.api.calculator.GetRoomCalculatorReq;
import net.ihago.room.api.calculator.GetRoomCalculatorRes;
import net.ihago.room.api.calculator.GetRoomCalculatorTypeReq;
import net.ihago.room.api.calculator.GetRoomCalculatorTypeRes;
import net.ihago.room.api.calculator.ListSpinDataReq;
import net.ihago.room.api.calculator.ListSpinDataRes;
import net.ihago.room.api.calculator.ListSpinGameReq;
import net.ihago.room.api.calculator.ListSpinGameRes;
import net.ihago.room.api.calculator.NotifyPickMeCycleResetReq;
import net.ihago.room.api.calculator.NotifyPickMeCycleResetRes;
import net.ihago.room.api.calculator.OpenRoomCalculatorReq;
import net.ihago.room.api.calculator.OpenRoomCalculatorRes;
import net.ihago.room.api.calculator.ResetRoomCalculatorReq;
import net.ihago.room.api.calculator.ResetRoomCalculatorRes;
import net.ihago.room.api.calculator.ResetRoomJinDouNotifyReq;
import net.ihago.room.api.calculator.ResetRoomJinDouNotifyRes;
import net.ihago.room.api.relationchainrrec.GetActiveHotGroupsReq;
import net.ihago.room.api.relationchainrrec.GetActiveHotGroupsRes;
import net.ihago.room.api.relationchainrrec.GetAllGroupTabsReq;
import net.ihago.room.api.relationchainrrec.GetAllGroupTabsRes;
import net.ihago.room.api.relationchainrrec.GetCommonGroupReq;
import net.ihago.room.api.relationchainrrec.GetCommonGroupRes;
import net.ihago.room.api.relationchainrrec.GetGroupTabReq;
import net.ihago.room.api.relationchainrrec.GetGroupTabRes;
import net.ihago.room.api.relationchainrrec.GetGroups4NewUserReq;
import net.ihago.room.api.relationchainrrec.GetGroups4NewUserRes;
import net.ihago.room.api.relationchainrrec.GetHomeChannelsReq;
import net.ihago.room.api.relationchainrrec.GetHomeChannelsRes;
import net.ihago.room.api.relationchainrrec.GetHomeRecGroupsReq;
import net.ihago.room.api.relationchainrrec.GetHomeRecGroupsRes;
import net.ihago.room.api.relationchainrrec.GetLabelMetasReq;
import net.ihago.room.api.relationchainrrec.GetLabelMetasRes;
import net.ihago.room.api.relationchainrrec.GetRecGroupReq;
import net.ihago.room.api.relationchainrrec.GetRecGroupRes;
import net.ihago.room.api.relationchainrrec.GetRoomByDeeplinkReq;
import net.ihago.room.api.relationchainrrec.GetRoomByDeeplinkRes;
import net.ihago.room.api.relationchainrrec.GetSuperiorGroupsReq;
import net.ihago.room.api.relationchainrrec.GetSuperiorGroupsRes;
import net.ihago.room.api.relationchainrrec.GetYouMayLikeReq;
import net.ihago.room.api.relationchainrrec.GetYouMayLikeRes;
import net.ihago.room.api.relationchainrrec.RecGroup4GameFinishedReq;
import net.ihago.room.api.relationchainrrec.RecGroup4GameFinishedRes;
import net.ihago.room.api.relationchainrrec.RecGroup4GamePageReq;
import net.ihago.room.api.relationchainrrec.RecGroup4GamePageRes;
import net.ihago.room.api.rrec.AcrossRecomReq;
import net.ihago.room.api.rrec.AcrossRecomRes;
import net.ihago.room.api.rrec.AddFixedPosChReq;
import net.ihago.room.api.rrec.AddFixedPosChRes;
import net.ihago.room.api.rrec.AlgorithmRecomReq;
import net.ihago.room.api.rrec.AlgorithmRecomRsp;
import net.ihago.room.api.rrec.AlgorithmRecomV2Req;
import net.ihago.room.api.rrec.AlgorithmRecomV2Rsp;
import net.ihago.room.api.rrec.ChRecom4DeepLinkReq;
import net.ihago.room.api.rrec.ChRecom4DeepLinkRes;
import net.ihago.room.api.rrec.ChRecom4SchemeReq;
import net.ihago.room.api.rrec.ChRecom4SchemeRes;
import net.ihago.room.api.rrec.ChannelRecom4GameHomePageReq;
import net.ihago.room.api.rrec.ChannelRecom4GameHomePageRes;
import net.ihago.room.api.rrec.DelDeliveredChannelsReq;
import net.ihago.room.api.rrec.DelDeliveredChannelsRes;
import net.ihago.room.api.rrec.DeliverChannelsReq;
import net.ihago.room.api.rrec.DeliverChannelsRes;
import net.ihago.room.api.rrec.DeliverUsersReq;
import net.ihago.room.api.rrec.DeliverUsersRes;
import net.ihago.room.api.rrec.DiscoverGroupReq;
import net.ihago.room.api.rrec.DiscoverGroupRes;
import net.ihago.room.api.rrec.FoundPartyMasterReq;
import net.ihago.room.api.rrec.FoundPartyMasterRes;
import net.ihago.room.api.rrec.GetActChannelsReq;
import net.ihago.room.api.rrec.GetActChannelsRes;
import net.ihago.room.api.rrec.GetActiveTabAndModulesReq;
import net.ihago.room.api.rrec.GetActiveTabAndModulesRes;
import net.ihago.room.api.rrec.GetAllCategoryChannelsReq;
import net.ihago.room.api.rrec.GetAllCategoryChannelsRes;
import net.ihago.room.api.rrec.GetAllChannels4RecommendReq;
import net.ihago.room.api.rrec.GetAllChannels4RecommendRes;
import net.ihago.room.api.rrec.GetAllChannelsReq;
import net.ihago.room.api.rrec.GetAllChannelsRes;
import net.ihago.room.api.rrec.GetAllLabelMetasReq;
import net.ihago.room.api.rrec.GetAllLabelMetasRes;
import net.ihago.room.api.rrec.GetAllRoomsReq;
import net.ihago.room.api.rrec.GetAllRoomsRes;
import net.ihago.room.api.rrec.GetAllTabs4BBSReq;
import net.ihago.room.api.rrec.GetAllTabs4BBSRes;
import net.ihago.room.api.rrec.GetAllTabsReq;
import net.ihago.room.api.rrec.GetAllTabsRes;
import net.ihago.room.api.rrec.GetAllTopTabsReq;
import net.ihago.room.api.rrec.GetAllTopTabsRes;
import net.ihago.room.api.rrec.GetBatchChannelList4ChatRoomReq;
import net.ihago.room.api.rrec.GetBatchChannelList4ChatRoomRes;
import net.ihago.room.api.rrec.GetCategoryChannelsReq;
import net.ihago.room.api.rrec.GetCategoryChannelsRes;
import net.ihago.room.api.rrec.GetChannelListAvatarsReq;
import net.ihago.room.api.rrec.GetChannelListAvatarsRes;
import net.ihago.room.api.rrec.GetChannels4GameHomePageReq;
import net.ihago.room.api.rrec.GetChannels4GameHomePageRes;
import net.ihago.room.api.rrec.GetChannelsByCategoryReq;
import net.ihago.room.api.rrec.GetChannelsByCategoryRes;
import net.ihago.room.api.rrec.GetChannelsByContentTagReq;
import net.ihago.room.api.rrec.GetChannelsByContentTagRes;
import net.ihago.room.api.rrec.GetChannelsInGoodAnchorPoolReq;
import net.ihago.room.api.rrec.GetChannelsInGoodAnchorPoolRes;
import net.ihago.room.api.rrec.GetChannelsReq;
import net.ihago.room.api.rrec.GetChannelsRes;
import net.ihago.room.api.rrec.GetCurrentChannelsReq;
import net.ihago.room.api.rrec.GetCurrentChannelsRes;
import net.ihago.room.api.rrec.GetDiscoverPeopleTabItemsReq;
import net.ihago.room.api.rrec.GetDiscoverPeopleTabItemsRes;
import net.ihago.room.api.rrec.GetDressUp3DRoomListReq;
import net.ihago.room.api.rrec.GetDressUp3DRoomListRes;
import net.ihago.room.api.rrec.GetEntranceChannelListReq;
import net.ihago.room.api.rrec.GetEntranceChannelListRes;
import net.ihago.room.api.rrec.GetEntranceRoomListReq;
import net.ihago.room.api.rrec.GetEntranceRoomListRes;
import net.ihago.room.api.rrec.GetFrontPageMoreReq;
import net.ihago.room.api.rrec.GetFrontPageMoreResp;
import net.ihago.room.api.rrec.GetFrontPageMoreV2Req;
import net.ihago.room.api.rrec.GetFrontPageMoreV2Resp;
import net.ihago.room.api.rrec.GetFrontPageRoomSummaryReq;
import net.ihago.room.api.rrec.GetFrontPageRoomSummaryResp;
import net.ihago.room.api.rrec.GetFrontPageRoomSummaryV2Req;
import net.ihago.room.api.rrec.GetFrontPageRoomSummaryV2Resp;
import net.ihago.room.api.rrec.GetGameConveneStatusReq;
import net.ihago.room.api.rrec.GetGameConveneStatusRes;
import net.ihago.room.api.rrec.GetGangUpHallChannelsReq;
import net.ihago.room.api.rrec.GetGangUpHallChannelsRes;
import net.ihago.room.api.rrec.GetGangupRoomListReq;
import net.ihago.room.api.rrec.GetGangupRoomListRes;
import net.ihago.room.api.rrec.GetGangupRoomPanelReq;
import net.ihago.room.api.rrec.GetGangupRoomPanelRes;
import net.ihago.room.api.rrec.GetGangupTabReq;
import net.ihago.room.api.rrec.GetGangupTabRes;
import net.ihago.room.api.rrec.GetGlobalTabCountryListReq;
import net.ihago.room.api.rrec.GetGlobalTabCountryListRes;
import net.ihago.room.api.rrec.GetGoodChannels4IncreaseReq;
import net.ihago.room.api.rrec.GetGoodChannels4IncreaseRes;
import net.ihago.room.api.rrec.GetGroupChannelsByTagIDReq;
import net.ihago.room.api.rrec.GetGroupChannelsByTagIDRes;
import net.ihago.room.api.rrec.GetKTVChannelListReq;
import net.ihago.room.api.rrec.GetKTVChannelListResp;
import net.ihago.room.api.rrec.GetKTVChannelPanelReq;
import net.ihago.room.api.rrec.GetKTVChannelPanelResp;
import net.ihago.room.api.rrec.GetKTVRoomBySongReq;
import net.ihago.room.api.rrec.GetKTVRoomBySongRes;
import net.ihago.room.api.rrec.GetKTVRoomListReq;
import net.ihago.room.api.rrec.GetKTVRoomListResp;
import net.ihago.room.api.rrec.GetKTVRoomPanelReq;
import net.ihago.room.api.rrec.GetKTVRoomPanelResp;
import net.ihago.room.api.rrec.GetLiveRecTabChannelsReq;
import net.ihago.room.api.rrec.GetLiveRecTabChannelsRes;
import net.ihago.room.api.rrec.GetLiveRoomMiddleInfosReq;
import net.ihago.room.api.rrec.GetLiveRoomMiddleInfosRes;
import net.ihago.room.api.rrec.GetLudoGameInfoReq;
import net.ihago.room.api.rrec.GetLudoGameInfoRes;
import net.ihago.room.api.rrec.GetModule4GhpReq;
import net.ihago.room.api.rrec.GetModule4GhpRes;
import net.ihago.room.api.rrec.GetModuleChannels4FrontEndReq;
import net.ihago.room.api.rrec.GetModuleChannels4FrontEndRes;
import net.ihago.room.api.rrec.GetModuleChannelsReq;
import net.ihago.room.api.rrec.GetModuleChannelsRes;
import net.ihago.room.api.rrec.GetMultiVideoMainPageReq;
import net.ihago.room.api.rrec.GetMultiVideoMainPageRes;
import net.ihago.room.api.rrec.GetMultiVideoRoomsReq;
import net.ihago.room.api.rrec.GetMultiVideoRoomsRes;
import net.ihago.room.api.rrec.GetNTRoomsReq;
import net.ihago.room.api.rrec.GetNTRoomsRes;
import net.ihago.room.api.rrec.GetNTYouMightLikeRoomsReq;
import net.ihago.room.api.rrec.GetNTYouMightLikeRoomsRes;
import net.ihago.room.api.rrec.GetNearbyChannelListReq;
import net.ihago.room.api.rrec.GetNearbyChannelListResp;
import net.ihago.room.api.rrec.GetNearbyChannelPanelReq;
import net.ihago.room.api.rrec.GetNearbyChannelPanelResp;
import net.ihago.room.api.rrec.GetNearbyRoomListReq;
import net.ihago.room.api.rrec.GetNearbyRoomListResp;
import net.ihago.room.api.rrec.GetNearbyRoomPanelReq;
import net.ihago.room.api.rrec.GetNearbyRoomPanelResp;
import net.ihago.room.api.rrec.GetOpChannelListReq;
import net.ihago.room.api.rrec.GetOpChannelListResp;
import net.ihago.room.api.rrec.GetOpChannelPanelReq;
import net.ihago.room.api.rrec.GetOpChannelPanelResp;
import net.ihago.room.api.rrec.GetOpRoomListReq;
import net.ihago.room.api.rrec.GetOpRoomListResp;
import net.ihago.room.api.rrec.GetOpRoomPanelReq;
import net.ihago.room.api.rrec.GetOpRoomPanelResp;
import net.ihago.room.api.rrec.GetPartyMasterReq;
import net.ihago.room.api.rrec.GetPartyMasterRes;
import net.ihago.room.api.rrec.GetPeopleReq;
import net.ihago.room.api.rrec.GetPeopleRes;
import net.ihago.room.api.rrec.GetPersonalizedRecomInfoReq;
import net.ihago.room.api.rrec.GetPersonalizedRecomInfoRes;
import net.ihago.room.api.rrec.GetPlaymateReq;
import net.ihago.room.api.rrec.GetPlaymateRes;
import net.ihago.room.api.rrec.GetPreviewRoomListReq;
import net.ihago.room.api.rrec.GetPreviewRoomListRes;
import net.ihago.room.api.rrec.GetRadioChannelReq;
import net.ihago.room.api.rrec.GetRadioChannelRes;
import net.ihago.room.api.rrec.GetRadioPostReq;
import net.ihago.room.api.rrec.GetRadioPostRes;
import net.ihago.room.api.rrec.GetRadioRoomReq;
import net.ihago.room.api.rrec.GetRadioRoomRes;
import net.ihago.room.api.rrec.GetRankInfoReq;
import net.ihago.room.api.rrec.GetRankInfoRes;
import net.ihago.room.api.rrec.GetRoomTabItems4RealTimeReq;
import net.ihago.room.api.rrec.GetRoomTabItems4RealTimeRes;
import net.ihago.room.api.rrec.GetRoomTabItemsReq;
import net.ihago.room.api.rrec.GetRoomTabItemsRes;
import net.ihago.room.api.rrec.GetRoomsReq;
import net.ihago.room.api.rrec.GetRoomsRes;
import net.ihago.room.api.rrec.GetSearchRecommendChannelsReq;
import net.ihago.room.api.rrec.GetSearchRecommendChannelsRes;
import net.ihago.room.api.rrec.GetSongChannelsReq;
import net.ihago.room.api.rrec.GetSongChannelsRes;
import net.ihago.room.api.rrec.GetTabByCatIdReq;
import net.ihago.room.api.rrec.GetTabByCatIdRes;
import net.ihago.room.api.rrec.GetTabChannelsReq;
import net.ihago.room.api.rrec.GetTabChannelsRes;
import net.ihago.room.api.rrec.GetTabReq;
import net.ihago.room.api.rrec.GetTabRes;
import net.ihago.room.api.rrec.GetTopImChannelsRequest;
import net.ihago.room.api.rrec.GetTopImChannelsResponse;
import net.ihago.room.api.rrec.GetUserRecentlyHistoryReq;
import net.ihago.room.api.rrec.GetUserRecentlyHistoryRes;
import net.ihago.room.api.rrec.GetV5AllLabelsReq;
import net.ihago.room.api.rrec.GetV5AllLabelsRes;
import net.ihago.room.api.rrec.GetVoiceChatInviteMsgReq;
import net.ihago.room.api.rrec.GetVoiceChatInviteMsgResp;
import net.ihago.room.api.rrec.GoodChRecomReq;
import net.ihago.room.api.rrec.GoodChRecomRes;
import net.ihago.room.api.rrec.ImRecomReq;
import net.ihago.room.api.rrec.ImRecomRes;
import net.ihago.room.api.rrec.IncrSyncLabelReq;
import net.ihago.room.api.rrec.IncrSyncLabelRes;
import net.ihago.room.api.rrec.InitChannelsReq;
import net.ihago.room.api.rrec.InitChannelsRes;
import net.ihago.room.api.rrec.InitRoomsReq;
import net.ihago.room.api.rrec.InitRoomsRes;
import net.ihago.room.api.rrec.MultiVideoMatchReq;
import net.ihago.room.api.rrec.MultiVideoMatchRes;
import net.ihago.room.api.rrec.NotifyKTVSongChangeReq;
import net.ihago.room.api.rrec.NotifyKTVSongChangeResp;
import net.ihago.room.api.rrec.NtAudioMatchReq;
import net.ihago.room.api.rrec.NtAudioMatchRes;
import net.ihago.room.api.rrec.NtStoryTabAggregateEntranceReq;
import net.ihago.room.api.rrec.NtStoryTabAggregateEntranceRes;
import net.ihago.room.api.rrec.PopupRecomReq;
import net.ihago.room.api.rrec.PopupRecomRes;
import net.ihago.room.api.rrec.QuickMatchOne4ClientReq;
import net.ihago.room.api.rrec.QuickMatchOne4ClientRes;
import net.ihago.room.api.rrec.QuickMatchOneReq;
import net.ihago.room.api.rrec.QuickMatchOneRes;
import net.ihago.room.api.rrec.QuickSwitchInnerRoomReq;
import net.ihago.room.api.rrec.QuickSwitchInnerRoomRes;
import net.ihago.room.api.rrec.RandomRecomReq;
import net.ihago.room.api.rrec.RandomRecomRes;
import net.ihago.room.api.rrec.RecomRoomsForMeReq;
import net.ihago.room.api.rrec.RecomRoomsForMeRes;
import net.ihago.room.api.rrec.RecordActChannelReq;
import net.ihago.room.api.rrec.RecordActChannelRes;
import net.ihago.room.api.rrec.ReportChannelRealTimeInfoReq;
import net.ihago.room.api.rrec.ReportChannelRealTimeInfoRes;
import net.ihago.room.api.rrec.ReportChannelSongReq;
import net.ihago.room.api.rrec.ReportChannelSongRes;
import net.ihago.room.api.rrec.ReportGameConveneStatusReq;
import net.ihago.room.api.rrec.ReportGameConveneStatusRes;
import net.ihago.room.api.rrec.SetGangupStatusReq;
import net.ihago.room.api.rrec.SetGangupStatusRes;
import net.ihago.room.api.rrec.ShowPartyFrameAtBottomReq;
import net.ihago.room.api.rrec.ShowPartyFrameAtBottomRes;
import net.ihago.room.api.rrec.UpdatePersonalizedRecomInfoReq;
import net.ihago.room.api.rrec.UpdatePersonalizedRecomInfoRes;
import net.ihago.room.api.rrec.UpdateRoomRecomInfoReq;
import net.ihago.room.api.rrec.UpdateRoomRecomInfoRes;
import net.ihago.room.srv.celebration.BuyCustomizedBackgroundPackageReq;
import net.ihago.room.srv.celebration.BuyCustomizedBackgroundPackageRes;
import net.ihago.room.srv.celebration.DeleteRoomBackgroundListReq;
import net.ihago.room.srv.celebration.DeleteRoomBackgroundListRes;
import net.ihago.room.srv.celebration.GetRoomBackgroundListReq;
import net.ihago.room.srv.celebration.GetRoomBackgroundListRes;
import net.ihago.room.srv.celebration.GetRoomEasyAtmosphereGiftReq;
import net.ihago.room.srv.celebration.GetRoomEasyAtmosphereGiftRes;
import net.ihago.room.srv.celebration.GetRoomPrivilegeConfReq;
import net.ihago.room.srv.celebration.GetRoomPrivilegeConfRes;
import net.ihago.room.srv.celebration.GetUserEasySwitchFaceGiftAndStatusReq;
import net.ihago.room.srv.celebration.GetUserEasySwitchFaceGiftAndStatusRes;
import net.ihago.room.srv.celebration.SetCustomizedBackgroundImageInvalidReq;
import net.ihago.room.srv.celebration.SetCustomizedBackgroundImageInvalidRes;
import net.ihago.room.srv.celebration.SetRoomConfReq;
import net.ihago.room.srv.celebration.SetRoomConfRes;
import net.ihago.room.srv.celebration.UploadCustomizedBackgroundReq;
import net.ihago.room.srv.celebration.UploadCustomizedBackgroundRes;
import net.ihago.room.srv.discover_players.DiscoverPlayersReq;
import net.ihago.room.srv.discover_players.DiscoverPlayersRes;
import net.ihago.room.srv.follow.AddBlackReq;
import net.ihago.room.srv.follow.AddBlackRes;
import net.ihago.room.srv.follow.AddFakeFansReq;
import net.ihago.room.srv.follow.AddFakeFansRes;
import net.ihago.room.srv.follow.AddFriendReq;
import net.ihago.room.srv.follow.AddFriendRes;
import net.ihago.room.srv.follow.BatchFollowReq;
import net.ihago.room.srv.follow.BatchFollowRes;
import net.ihago.room.srv.follow.BatchGetBlackListReq;
import net.ihago.room.srv.follow.BatchGetBlackListRes;
import net.ihago.room.srv.follow.BatchGetFansNumReq;
import net.ihago.room.srv.follow.BatchGetFansNumRes;
import net.ihago.room.srv.follow.CheckInBlackReq;
import net.ihago.room.srv.follow.CheckInBlackRes;
import net.ihago.room.srv.follow.ClearAllFansReq;
import net.ihago.room.srv.follow.ClearAllFansRes;
import net.ihago.room.srv.follow.GetBlackListReq;
import net.ihago.room.srv.follow.GetBlackListRes;
import net.ihago.room.srv.follow.GetCommonFollowListReq;
import net.ihago.room.srv.follow.GetCommonFollowListRes;
import net.ihago.room.srv.follow.GetEntranceNoticeReq;
import net.ihago.room.srv.follow.GetEntranceNoticeRes;
import net.ihago.room.srv.follow.GetFriendRequestReq;
import net.ihago.room.srv.follow.GetFriendRequestRes;
import net.ihago.room.srv.follow.GetFullRelationsReq;
import net.ihago.room.srv.follow.GetFullRelationsRes;
import net.ihago.room.srv.follow.GetInviteByUIDReq;
import net.ihago.room.srv.follow.GetInviteByUIDRes;
import net.ihago.room.srv.follow.GetInviteUIDReq;
import net.ihago.room.srv.follow.GetInviteUIDRes;
import net.ihago.room.srv.follow.GetNoticeUserChannelInfoReq;
import net.ihago.room.srv.follow.GetNoticeUserChannelInfoRes;
import net.ihago.room.srv.follow.GetNoticeUserInfoReq;
import net.ihago.room.srv.follow.GetNoticeUserInfoRes;
import net.ihago.room.srv.follow.GetRelationReq;
import net.ihago.room.srv.follow.GetRelationRes;
import net.ihago.room.srv.follow.GetSecondaryRelationReq;
import net.ihago.room.srv.follow.GetSecondaryRelationRes;
import net.ihago.room.srv.follow.GetUserDataCardReq;
import net.ihago.room.srv.follow.GetUserDtaCardRes;
import net.ihago.room.srv.follow.InviteFansReq;
import net.ihago.room.srv.follow.InviteFansRes;
import net.ihago.room.srv.follow.IsEverUnFollowedReq;
import net.ihago.room.srv.follow.IsEverUnFollowedRes;
import net.ihago.room.srv.follow.IsUpgradeReq;
import net.ihago.room.srv.follow.IsUpgradeRes;
import net.ihago.room.srv.follow.MakeFriendReq;
import net.ihago.room.srv.follow.MakeFriendRes;
import net.ihago.room.srv.follow.ManuallyUpgradeReq;
import net.ihago.room.srv.follow.ManuallyUpgradeRes;
import net.ihago.room.srv.follow.PullBifollowListReq;
import net.ihago.room.srv.follow.PullBifollowListRes;
import net.ihago.room.srv.follow.PullFansListReq;
import net.ihago.room.srv.follow.PullFansListRes;
import net.ihago.room.srv.follow.PullFansRangeReq;
import net.ihago.room.srv.follow.PullFansRangeRes;
import net.ihago.room.srv.follow.PullFollowListReq;
import net.ihago.room.srv.follow.PullFollowListRes;
import net.ihago.room.srv.follow.PullFollowRangeReq;
import net.ihago.room.srv.follow.PullFollowRangeRes;
import net.ihago.room.srv.follow.PullFriendsRangeReq;
import net.ihago.room.srv.follow.PullFriendsRangeRes;
import net.ihago.room.srv.follow.PullFriendsReq;
import net.ihago.room.srv.follow.PullFriendsRes;
import net.ihago.room.srv.follow.PullNewFansAndFriendsReq;
import net.ihago.room.srv.follow.PullNewFansAndFriendsRes;
import net.ihago.room.srv.follow.PullNewFansReq;
import net.ihago.room.srv.follow.PullNewFansRes;
import net.ihago.room.srv.follow.PullNoticeChannelListReq;
import net.ihago.room.srv.follow.PullNoticeChannelListRes;
import net.ihago.room.srv.follow.PullNoticeListReq;
import net.ihago.room.srv.follow.PullNoticeListRes;
import net.ihago.room.srv.follow.RemoveBlackReq;
import net.ihago.room.srv.follow.RemoveBlackRes;
import net.ihago.room.srv.follow.SetFollowReq;
import net.ihago.room.srv.follow.SetFollowRes;
import net.ihago.room.srv.makefriend.ChangeToShowAnimationStageReq;
import net.ihago.room.srv.makefriend.ChangeToShowAnimationStageRes;
import net.ihago.room.srv.makefriend.GetConfigReq;
import net.ihago.room.srv.makefriend.GetConfigRes;
import net.ihago.room.srv.makefriend.GetRoundInfoReq;
import net.ihago.room.srv.makefriend.GetRoundInfoRes;
import net.ihago.room.srv.makefriend.GetVipSeatGiftDataReq;
import net.ihago.room.srv.makefriend.GetVipSeatGiftDataRes;
import net.ihago.room.srv.makefriend.NewRoundReq;
import net.ihago.room.srv.makefriend.NewRoundRes;
import net.ihago.room.srv.makefriend.PublishResultReq;
import net.ihago.room.srv.makefriend.PublishResultRes;
import net.ihago.room.srv.makefriend.SelectFriendReq;
import net.ihago.room.srv.makefriend.SelectFriendRes;
import net.ihago.room.srv.makefriend.StartPublishResultReq;
import net.ihago.room.srv.makefriend.StartPublishResultRes;
import net.ihago.room.srv.makefriend.StartSelectFriendReq;
import net.ihago.room.srv.makefriend.StartSelectFriendRes;
import net.ihago.room.srv.micqueue.QueueGetReq;
import net.ihago.room.srv.micqueue.QueueGetRes;
import net.ihago.room.srv.micqueue.QueueJoinReq;
import net.ihago.room.srv.micqueue.QueueJoinRes;
import net.ihago.room.srv.micqueue.QueueMemberDelReq;
import net.ihago.room.srv.micqueue.QueueMemberDelRes;
import net.ihago.room.srv.micqueue.QueueResortReq;
import net.ihago.room.srv.micqueue.QueueResortRes;
import net.ihago.room.srv.micqueue.SetAutomaticOnMicReq;
import net.ihago.room.srv.micqueue.SetAutomaticOnMicRes;
import net.ihago.room.srv.micqueue.TurnOnOffRoomMicQueueReq;
import net.ihago.room.srv.micqueue.TurnOnOffRoomMicQueueRes;
import net.ihago.room.srv.micup.ChooseSongLibReq;
import net.ihago.room.srv.micup.ChooseSongLibRes;
import net.ihago.room.srv.micup.DeterminationReq;
import net.ihago.room.srv.micup.DeterminationRes;
import net.ihago.room.srv.micup.GetBoardReq;
import net.ihago.room.srv.micup.GetBoardRes;
import net.ihago.room.srv.micup.GetResultsReq;
import net.ihago.room.srv.micup.GetResultsRes;
import net.ihago.room.srv.micup.GetSongLibTypeReq;
import net.ihago.room.srv.micup.GetSongLibTypeRes;
import net.ihago.room.srv.micup.GetSongListReq;
import net.ihago.room.srv.micup.GetSongListRes;
import net.ihago.room.srv.micup.GetTheChanceReq;
import net.ihago.room.srv.micup.GetTheChanceRes;
import net.ihago.room.srv.navigationbar.BossAddActivityReq;
import net.ihago.room.srv.navigationbar.BossAddActivityRes;
import net.ihago.room.srv.navigationbar.BossDelActivityReq;
import net.ihago.room.srv.navigationbar.BossDelActivityRes;
import net.ihago.room.srv.navigationbar.BossEditActivityReq;
import net.ihago.room.srv.navigationbar.BossEditActivityRes;
import net.ihago.room.srv.navigationbar.BossGetActivityReq;
import net.ihago.room.srv.navigationbar.BossGetActivityRes;
import net.ihago.room.srv.navigationbar.GetValidActivityReq;
import net.ihago.room.srv.navigationbar.GetValidActivityRes;
import net.ihago.room.srv.teamupmatch.BatchGetGameInfosReq;
import net.ihago.room.srv.teamupmatch.BatchGetGameInfosRes;
import net.ihago.room.srv.teamupmatch.ConveneReq;
import net.ihago.room.srv.teamupmatch.ConveneRes;
import net.ihago.room.srv.teamupmatch.DelGameInfoReq;
import net.ihago.room.srv.teamupmatch.DelGameInfoRes;
import net.ihago.room.srv.teamupmatch.DismissTeamReq;
import net.ihago.room.srv.teamupmatch.DismissTeamRes;
import net.ihago.room.srv.teamupmatch.FinishTeamReq;
import net.ihago.room.srv.teamupmatch.FinishTeamRes;
import net.ihago.room.srv.teamupmatch.GetConveneInfoReq;
import net.ihago.room.srv.teamupmatch.GetConveneInfoRes;
import net.ihago.room.srv.teamupmatch.GetFollowRoomsReq;
import net.ihago.room.srv.teamupmatch.GetFollowRoomsRes;
import net.ihago.room.srv.teamupmatch.GetGameConveneConfigReq;
import net.ihago.room.srv.teamupmatch.GetGameConveneConfigRes;
import net.ihago.room.srv.teamupmatch.GetGangUpPlayersReq;
import net.ihago.room.srv.teamupmatch.GetGangUpPlayersRes;
import net.ihago.room.srv.teamupmatch.GetRecommendRoomReq;
import net.ihago.room.srv.teamupmatch.GetRecommendRoomRes;
import net.ihago.room.srv.teamupmatch.GetRecommendTeamReq;
import net.ihago.room.srv.teamupmatch.GetRecommendTeamRes;
import net.ihago.room.srv.teamupmatch.GetTeamUpRoomStatusReq;
import net.ihago.room.srv.teamupmatch.GetTeamUpRoomStatusRes;
import net.ihago.room.srv.teamupmatch.GetTeamsReq;
import net.ihago.room.srv.teamupmatch.GetTeamsRes;
import net.ihago.room.srv.teamupmatch.GetUserOptionReq;
import net.ihago.room.srv.teamupmatch.GetUserOptionRes;
import net.ihago.room.srv.teamupmatch.IncReservedCountReq;
import net.ihago.room.srv.teamupmatch.IncReservedCountRes;
import net.ihago.room.srv.teamupmatch.SummonTeamReq;
import net.ihago.room.srv.teamupmatch.SummonTeamRes;
import net.ihago.room.srv.teamupmatch.TeamUpMatchReq;
import net.ihago.room.srv.teamupmatch.TeamUpMatchRes;
import net.ihago.room.srv.teamupmatch.UpdateGameInfoReq;
import net.ihago.room.srv.teamupmatch.UpdateGameInfoRes;
import net.ihago.room.srv.teamupmatch.UpdateTeamReq;
import net.ihago.room.srv.teamupmatch.UpdateTeamRes;
import net.ihago.show.api.pk.AcceptPkReq;
import net.ihago.show.api.pk.AcceptPkRes;
import net.ihago.show.api.pk.GetAnchorEntranceReq;
import net.ihago.show.api.pk.GetAnchorEntranceRes;
import net.ihago.show.api.pk.GetOtherMediaStatusReq;
import net.ihago.show.api.pk.GetOtherMediaStatusRes;
import net.ihago.show.api.pk.GetPkConfigReq;
import net.ihago.show.api.pk.GetPkConfigRes;
import net.ihago.show.api.pk.GetPkInfoReq;
import net.ihago.show.api.pk.GetPkInfoRes;
import net.ihago.show.api.pk.InvitePkReq;
import net.ihago.show.api.pk.InvitePkRes;
import net.ihago.show.api.pk.RejectPkReq;
import net.ihago.show.api.pk.RejectPkRes;
import net.ihago.show.api.pk.SetOtherSideMediaStatusReq;
import net.ihago.show.api.pk.SetOtherSideMediaStatusRes;
import net.ihago.show.api.pk.SwitchMatchInviteReq;
import net.ihago.show.api.pk.SwitchMatchInviteRes;
import net.ihago.social.api.aiencourage.InvokeAiMsgReq;
import net.ihago.social.api.aiencourage.InvokeAiMsgRsp;
import net.ihago.social.api.aiencourage.InvokePushGameReq;
import net.ihago.social.api.aiencourage.InvokePushGameRsp;
import net.ihago.space.ktv.popularity.GetRoomPopRankSimpleInfoReq;
import net.ihago.space.ktv.popularity.GetRoomPopRankSimpleInfoRes;
import net.ihago.space.ktv.popularity.GetUserPopDetailPageReq;
import net.ihago.space.ktv.popularity.GetUserPopDetailPageRes;
import net.ihago.space.ktv.popularity.GetUserPopInfoAndConfigReq;
import net.ihago.space.ktv.popularity.GetUserPopInfoAndConfigRes;
import net.ihago.space.ktv.popularity.GetUserPopSubRankPageReq;
import net.ihago.space.ktv.popularity.GetUserPopSubRankPageRes;
import net.ihago.space.ktv.popularity.GetUserRankPageReq;
import net.ihago.space.ktv.popularity.GetUserRankPageRes;
import net.ihago.uinfo.api.uinfo.GetUinfoByVerReq;
import net.ihago.uinfo.api.uinfo.GetUinfoByVerRes;
import net.ihago.uinfo.api.uinfo.GetUinfoByVidVerReq;
import net.ihago.uinfo.api.uinfo.GetUinfoByVidVerRes;
import net.ihago.uinfo.api.uinfo.SetLabelReq;
import net.ihago.uinfo.api.uinfo.SetLabelRes;
import net.ihago.uinfo.api.uinfo.UpdateAvatarReq;
import net.ihago.uinfo.api.uinfo.UpdateAvatarRes;
import net.ihago.uinfo.api.uinfo.UpdateUinfoReq;
import net.ihago.uinfo.api.uinfo.UpdateUinfoRes;
import net.ihago.user.api.recall.GetRedPointDataReq;
import net.ihago.user.api.recall.GetRedPointDataRes;
import net.ihago.ymicro.api.hmmatch.BuyGiftPackageReq;
import net.ihago.ymicro.api.hmmatch.BuyGiftPackageRes;
import net.ihago.ymicro.api.hmmatch.BuyMatchCountReq;
import net.ihago.ymicro.api.hmmatch.BuyMatchCountRes;
import net.ihago.ymicro.api.hmmatch.CheckUsersMatchHistoryReq;
import net.ihago.ymicro.api.hmmatch.CheckUsersMatchHistoryRes;
import net.ihago.ymicro.api.hmmatch.ConsumeVoiceMatchTimeRequest;
import net.ihago.ymicro.api.hmmatch.ConsumeVoiceMatchTimeResponse;
import net.ihago.ymicro.api.hmmatch.GetAllMatchTimesReq;
import net.ihago.ymicro.api.hmmatch.GetAllMatchTimesRes;
import net.ihago.ymicro.api.hmmatch.GetBuyHistoryReq;
import net.ihago.ymicro.api.hmmatch.GetBuyHistoryRes;
import net.ihago.ymicro.api.hmmatch.GetGuideRoomRequest;
import net.ihago.ymicro.api.hmmatch.GetGuideRoomResponse;
import net.ihago.ymicro.api.hmmatch.GetMatchHistoryRequest;
import net.ihago.ymicro.api.hmmatch.GetMatchHistoryResponse;
import net.ihago.ymicro.api.hmmatch.GetMatchInfoRequest;
import net.ihago.ymicro.api.hmmatch.GetMatchInfoResponse;
import net.ihago.ymicro.api.hmmatch.GetMatchPriceReq;
import net.ihago.ymicro.api.hmmatch.GetMatchPriceRes;
import net.ihago.ymicro.api.hmmatch.GetRecommendFilterConfReq;
import net.ihago.ymicro.api.hmmatch.GetRecommendFilterConfRes;
import net.ihago.ymicro.api.hmmatch.GetRecommendListRequest;
import net.ihago.ymicro.api.hmmatch.GetRecommendListResponse;
import net.ihago.ymicro.api.hmmatch.GetUserMatchHistoryReq;
import net.ihago.ymicro.api.hmmatch.GetUserMatchHistoryRes;
import net.ihago.ymicro.api.hmmatch.GetUserTwoWayMatchHistoryReq;
import net.ihago.ymicro.api.hmmatch.GetUserTwoWayMatchHistoryRes;
import net.ihago.ymicro.api.hmmatch.MatchByMaskRequest;
import net.ihago.ymicro.api.hmmatch.MatchByMaskResponse;
import net.ihago.ymicro.api.hmmatch.MatchByNearResponse;
import net.ihago.ymicro.api.hmmatch.MatchByNearbyRequest;
import net.ihago.ymicro.api.hmmatch.MatchBySoulRequest;
import net.ihago.ymicro.api.hmmatch.MatchBySoulResponse;
import net.ihago.ymicro.api.hmmatch.ThrowMessageBottleRequest;
import net.ihago.ymicro.api.hmmatch.ThrowMessageBottleResponse;
import net.ihago.ymicro.api.hmtagmgr.BatchGetUserTagsReq;
import net.ihago.ymicro.api.hmtagmgr.BatchGetUserTagsRes;
import net.ihago.ymicro.api.hmtagmgr.GetIMCardReq;
import net.ihago.ymicro.api.hmtagmgr.GetIMCardRes;
import net.ihago.ymicro.api.hmtagmgr.GetMTIMCardReq;
import net.ihago.ymicro.api.hmtagmgr.GetMTIMCardRes;
import net.ihago.ymicro.api.hmtagmgr.GetMultiLangTagConfReq;
import net.ihago.ymicro.api.hmtagmgr.GetMultiLangTagConfRes;
import net.ihago.ymicro.api.hmtagmgr.GetQuestionnaireInfoReq;
import net.ihago.ymicro.api.hmtagmgr.GetQuestionnaireInfoRes;
import net.ihago.ymicro.api.hmtagmgr.GetQuestionnaireResultReq;
import net.ihago.ymicro.api.hmtagmgr.GetQuestionnaireResultRes;
import net.ihago.ymicro.api.hmtagmgr.GetTagConfReq;
import net.ihago.ymicro.api.hmtagmgr.GetTagConfRes;
import net.ihago.ymicro.api.hmtagmgr.ReportQuestionnaireReq;
import net.ihago.ymicro.api.hmtagmgr.ReportQuestionnaireRes;
import net.ihago.ymicro.api.hmtagmgr.SetUserTagReq;
import net.ihago.ymicro.api.hmtagmgr.SetUserTagRes;
import net.ihago.ymicro.api.hmtagmgr.UpdateMTTagsReq;
import net.ihago.ymicro.api.hmtagmgr.UpdateMTTagsRes;
import net.ihago.ymicro.api.interactivegamematch.AcceptInvitationReq;
import net.ihago.ymicro.api.interactivegamematch.AcceptInvitationRes;
import net.ihago.ymicro.api.interactivegamematch.CancelInvitationReq;
import net.ihago.ymicro.api.interactivegamematch.CancelInvitationRes;
import net.ihago.ymicro.api.interactivegamematch.CancelRandomMatchReq;
import net.ihago.ymicro.api.interactivegamematch.CancelRandomMatchRes;
import net.ihago.ymicro.api.interactivegamematch.GetBarrageConfReq;
import net.ihago.ymicro.api.interactivegamematch.GetBarrageConfRes;
import net.ihago.ymicro.api.interactivegamematch.GetFriendsReq;
import net.ihago.ymicro.api.interactivegamematch.GetFriendsRes;
import net.ihago.ymicro.api.interactivegamematch.GetGiftConfReq;
import net.ihago.ymicro.api.interactivegamematch.GetGiftConfRes;
import net.ihago.ymicro.api.interactivegamematch.GetMyRoomStateReq;
import net.ihago.ymicro.api.interactivegamematch.GetMyRoomStateRes;
import net.ihago.ymicro.api.interactivegamematch.GetRecomRoomReq;
import net.ihago.ymicro.api.interactivegamematch.GetRecomRoomRes;
import net.ihago.ymicro.api.interactivegamematch.GetRoomStateReq;
import net.ihago.ymicro.api.interactivegamematch.GetRoomStateRes;
import net.ihago.ymicro.api.interactivegamematch.GetUserReadyInfoReq;
import net.ihago.ymicro.api.interactivegamematch.GetUserReadyInfoRes;
import net.ihago.ymicro.api.interactivegamematch.InviteFriendReq;
import net.ihago.ymicro.api.interactivegamematch.InviteFriendRes;
import net.ihago.ymicro.api.interactivegamematch.RandomMatchReq;
import net.ihago.ymicro.api.interactivegamematch.RandomMatchRes;
import net.ihago.ymicro.api.interactivegamematch.RejectInvitationReq;
import net.ihago.ymicro.api.interactivegamematch.RejectInvitationRes;
import net.ihago.ymicro.api.interactivegamematch.ReportGameStateReq;
import net.ihago.ymicro.api.interactivegamematch.ReportGameStateRes;
import net.ihago.ymicro.api.pkgameactivity.BatchGetUserDanReq;
import net.ihago.ymicro.api.pkgameactivity.BatchGetUserDanRes;
import net.ihago.ymicro.api.pkgameactivity.CheckDropPropsReq;
import net.ihago.ymicro.api.pkgameactivity.CheckDropPropsRes;
import net.ihago.ymicro.api.pkgameactivity.FinishTaskReq;
import net.ihago.ymicro.api.pkgameactivity.FinishTaskRes;
import net.ihago.ymicro.api.pkgameactivity.GetDanConfReq;
import net.ihago.ymicro.api.pkgameactivity.GetDanConfRes;
import net.ihago.ymicro.api.pkgameactivity.GetDropPropsReq;
import net.ihago.ymicro.api.pkgameactivity.GetDropPropsRes;
import net.ihago.ymicro.api.pkgameactivity.GetGameResultReq;
import net.ihago.ymicro.api.pkgameactivity.GetGameResultRes;
import net.ihago.ymicro.api.pkgameactivity.GetIntegralRecordsReq;
import net.ihago.ymicro.api.pkgameactivity.GetIntegralRecordsRes;
import net.ihago.ymicro.api.pkgameactivity.GetMatchPageInfoReq;
import net.ihago.ymicro.api.pkgameactivity.GetMatchPageInfoRes;
import net.ihago.ymicro.api.pkgameactivity.GetRewardReq;
import net.ihago.ymicro.api.pkgameactivity.GetRewardRes;
import net.ihago.ymicro.api.pkgameactivity.GetUserActivityInfoReq;
import net.ihago.ymicro.api.pkgameactivity.GetUserActivityInfoRes;
import net.ihago.ymicro.api.pkgameactivity.GetUserDanInfoReq;
import net.ihago.ymicro.api.pkgameactivity.GetUserDanInfoRes;
import net.ihago.ymicro.api.pkgameactivity.GetUserTasksReq;
import net.ihago.ymicro.api.pkgameactivity.GetUserTasksRes;
import net.ihago.ymicro.api.pkgameactivity.PayForPKGameReq;
import net.ihago.ymicro.api.pkgameactivity.PayForPKGameRes;
import net.ihago.ymicro.srv.adstrategy.GetJointOpGameAdStategyReq;
import net.ihago.ymicro.srv.adstrategy.GetJointOpGameAdStategyRes;
import net.ihago.ymicro.srv.adstrategy.GetUserEventInfoReq;
import net.ihago.ymicro.srv.adstrategy.GetUserEventInfoRes;
import net.ihago.ymicro.srv.cloudgaming.GetRoomGameStatusReq;
import net.ihago.ymicro.srv.cloudgaming.GetRoomGameStatusRes;
import net.ihago.ymicro.srv.cloudgaming.LaunchGameReq;
import net.ihago.ymicro.srv.cloudgaming.LaunchGameRes;
import net.ihago.ymicro.srv.cpadvanced.BatchGetCurrentFriendSignReq;
import net.ihago.ymicro.srv.cpadvanced.BatchGetCurrentFriendSignRes;
import net.ihago.ymicro.srv.cpadvanced.GetCurrentFriendSignReq;
import net.ihago.ymicro.srv.cpadvanced.GetCurrentFriendSignRes;
import net.ihago.ymicro.srv.cpadvanced.GetUserFriendSignConfReq;
import net.ihago.ymicro.srv.cpadvanced.GetUserFriendSignConfRes;
import net.ihago.ymicro.srv.cpadvanced.GetUserFriendSignDetailReq;
import net.ihago.ymicro.srv.cpadvanced.GetUserFriendSignDetailRes;
import net.ihago.ymicro.srv.cpadvanced.SelectAFriendSignReq;
import net.ihago.ymicro.srv.cpadvanced.SelectAFriendSignRes;
import net.ihago.ymicro.srv.fmgrowup.GetFamilyGrowUpInfoReq;
import net.ihago.ymicro.srv.fmgrowup.GetFamilyGrowUpInfoRes;
import net.ihago.ymicro.srv.fmgrowup.GetFmOfficialAttestationTagReq;
import net.ihago.ymicro.srv.fmgrowup.GetFmOfficialAttestationTagRes;
import net.ihago.ymicro.srv.gamemall.BuyGameSkinReq;
import net.ihago.ymicro.srv.gamemall.BuyGameSkinRes;
import net.ihago.ymicro.srv.gamemall.CheckFakeStrategyReq;
import net.ihago.ymicro.srv.gamemall.CheckFakeStrategyRes;
import net.ihago.ymicro.srv.gamemall.GetGamePropsConfReq;
import net.ihago.ymicro.srv.gamemall.GetGamePropsConfRes;
import net.ihago.ymicro.srv.gamemall.GetGameSkinConfReq;
import net.ihago.ymicro.srv.gamemall.GetGameSkinConfRes;
import net.ihago.ymicro.srv.gamemall.GetSampleSkinConfReq;
import net.ihago.ymicro.srv.gamemall.GetSampleSkinConfRes;
import net.ihago.ymicro.srv.gamemall.ReceiveSampleSkinReq;
import net.ihago.ymicro.srv.gamemall.ReceiveSampleSkinRes;
import net.ihago.ymicro.srv.gamemall.UseGamePropReq;
import net.ihago.ymicro.srv.gamemall.UseGamePropRes;
import net.ihago.ymicro.srv.greetchat.GetUserGreetChatCondReq;
import net.ihago.ymicro.srv.greetchat.GetUserGreetChatCondRes;
import net.ihago.ymicro.srv.greetchat.ReportSceneEntryStageOneReq;
import net.ihago.ymicro.srv.greetchat.ReportSceneEntryStageOneRes;
import net.ihago.ymicro.srv.greetchat.ReportSceneEntryStageTwoReq;
import net.ihago.ymicro.srv.greetchat.ReportSceneEntryStageTwoRes;
import net.ihago.ymicro.srv.uaasadmin.CheckAccountReq;
import net.ihago.ymicro.srv.uaasadmin.CheckAccountResp;
import net.ihago.ymicro.srv.uaasadmin.CreateAccountClaimReq;
import net.ihago.ymicro.srv.uaasadmin.CreateAccountClaimResp;
import net.ihago.ymicro.srv.uaasadmin.QueryAccountClaimReq;
import net.ihago.ymicro.srv.uaasadmin.QueryAccountClaimResp;
import net.ihago.ymicro.srv.uaasadmin.SendCodeReq;
import net.ihago.ymicro.srv.uaasadmin.SendCodeResp;
import net.matrix.advert.api.mgr.ListAdConfReq;
import net.matrix.advert.api.mgr.ListAdConfRes;
import net.matrix.advert.api.mgr.ListAllLocationIdsReq;
import net.matrix.advert.api.mgr.ListAllLocationIdsRes;
import net.matrix.money.api.adreward.CheckADEmojiPermissionReq;
import net.matrix.money.api.adreward.CheckADEmojiPermissionRes;
import net.matrix.money.api.adreward.GetViewsByLocationReq;
import net.matrix.money.api.adreward.GetViewsByLocationRes;
import net.matrix.money.api.adsfree.GetAdsfreeReq;
import net.matrix.money.api.adsfree.GetAdsfreeRes;
import net.matrix.money.api.adsfree.GetEntranceReq;
import net.matrix.money.api.adsfree.GetEntranceRes;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private static final Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> a = null;
    private static int b;

    static {
        a = new HashMap(64);
        b = 0;
    }

    private static void A() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(AcceptPkReq.class, new a("net.ihago.show.api.pk", "Pk", "AcceptPk", AcceptPkReq.class, AcceptPkRes.class, 21000));
        r0.put(GetGroupInfoByGidReq.class, new a("net.ihago.official.srv.group", "OfficialGroup", "GetGroupInfoByGid", GetGroupInfoByGidReq.class, GetGroupInfoByGidRes.class, 21000));
        r0.put(ListSpinGameReq.class, new a("net.ihago.room.api.calculator", "Calculator", "ListSpinGame", ListSpinGameReq.class, ListSpinGameRes.class, 21000));
        r0.put(GetOnlineChannelReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetOnlineChannel", GetOnlineChannelReq.class, GetOnlineChannelRes.class, 21000));
        r0.put(AddRedeemCodeReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddRedeemCode", AddRedeemCodeReq.class, AddRedeemCodeRsp.class, 20000));
        r0.put(GetMallInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetMallInfo", GetMallInfoReq.class, GetMallInfoRsp.class, 20000));
        r0.put(ClearNoticeReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ClearNotice", ClearNoticeReq.class, ClearNoticeRes.class, 21000));
        r0.put(GetRoomPrivilegeConfReq.class, new a("net.ihago.room.srv.celebration", "Celebration", "GetRoomPrivilegeConf", GetRoomPrivilegeConfReq.class, GetRoomPrivilegeConfRes.class, 21000));
        r0.put(GetSquareTagEnterReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetSquareTagEnter", GetSquareTagEnterReq.class, GetSquareTagEnterRes.class, 21000));
        r0.put(DeliverUsersReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "DeliverUsers", DeliverUsersReq.class, DeliverUsersRes.class, 21000));
    }

    private static void A0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SendTriggerReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "SendTrigger", SendTriggerReq.class, SendTriggerRes.class, 21000));
        r0.put(ListTreasureConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "ListTreasureConfig", ListTreasureConfigReq.class, ListTreasureConfigRsp.class, 20000));
        r0.put(PayForPKGameReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "PayForPKGame", PayForPKGameReq.class, PayForPKGameRes.class, 21000));
        r0.put(GetOperationTopPostConfReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetOperationTopPostConf", GetOperationTopPostConfReq.class, GetOperationTopPostConfRes.class, 21000));
        r0.put(ConveneReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "ReportConvene", ConveneReq.class, ConveneRes.class, 21000));
        r0.put(CancelLikeReq.class, new a("net.ihago.ikxd.srv.like", "LikeUser", "CancelLike", CancelLikeReq.class, CancelLikeRes.class, 21000));
        r0.put(GetGameExitPopReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameExitPop", GetGameExitPopReq.class, GetGameExitPopRes.class, 21000));
        r0.put(CreateRoomByShowInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "CreateRoomByShowInfo", CreateRoomByShowInfoReq.class, CreateRoomByShowInfoRes.class, 21000));
        r0.put(JoinGroupReq.class, new a("net.ihago.official.srv.group", "OfficialGroup", "JoinGroup", JoinGroupReq.class, JoinGroupRes.class, 21000));
        r0.put(GetPopupsReq.class, new a("net.ihago.rec.srv.home", "Home", "GetPopups", GetPopupsReq.class, GetPopupsRes.class, 21000));
        r0.put(MatchByMaskRequest.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "MatchByMask", MatchByMaskRequest.class, MatchByMaskResponse.class, 21000));
        r0.put(GetVitalityRupeeReq.class, new a("net.ihago.money.api.mpl", "Mpl", "GetUserVitalityRupee", GetVitalityRupeeReq.class, GetUserVitalityRupeeRes.class, 21000));
        r0.put(GetModuleChannels4FrontEndReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetSpModuleChannels4FrontEnd", GetModuleChannels4FrontEndReq.class, GetModuleChannels4FrontEndRes.class, 21000));
    }

    private static void B() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetGangupRoomPanelReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetGangupRoomPanel", GetGangupRoomPanelReq.class, GetGangupRoomPanelRes.class, 21000));
        r0.put(SetUgcTagPassReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SetUgcTagPass", SetUgcTagPassReq.class, SetUgcTagPassRes.class, 21000));
        r0.put(GetTaskFinishInfoReq.class, new a("net.ihago.act.api.cointaskcenter", "CoinTaskCenterService", "GetTaskFinishInfo", GetTaskFinishInfoReq.class, GetTaskFinishInfoRsp.class, 21000));
        r0.put(SetLightEffectReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetLightEffect", SetLightEffectReq.class, SetLightEffectRes.class, 21000));
        r0.put(GetRoomOperateReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetRoomOperate", GetRoomOperateReq.class, GetRoomOperateRes.class, 21000));
        r0.put(UpdateTPReq.class, new a("net.ihago.base.api.thirdpartyuserprofile", "Thirdpartyuserprofile", "UpdateTPInfo", UpdateTPReq.class, UpdateTPResp.class, 21000));
        r0.put(GetPaidStatusReq.class, new a("net.ihago.channel.srv.paidshow", "Paidshow", "GetPaidStatus", GetPaidStatusReq.class, GetPaidStatusRes.class, 21000));
        r0.put(TryOnReq.class, new a("net.ihago.money.api.ad3d", "Ad3D", "TryOn", TryOnReq.class, TryOnRes.class, 21000));
        r0.put(LoadPluginConfirmReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "LoadPluginConfirm", LoadPluginConfirmReq.class, LoadPluginConfirmRes.class, 21000));
        r0.put(GetCurrentChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetCurrentChannels", GetCurrentChannelsReq.class, GetCurrentChannelsRes.class, 21000));
        r0.put(GetDayRanksReq.class, new a("net.ihago.money.api.contribrank", "ContribRank", "GetDayRanks", GetDayRanksReq.class, GetDayRanksRes.class, 21000));
    }

    private static void B0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetWeekContributionsReq.class, new a("net.ihago.money.api.contribrank", "ContribRank", "GetWeekContributions", GetWeekContributionsReq.class, GetWeekContributionsRes.class, 21000));
        r0.put(IsHaveFriendOnlineReq.class, new a("net.ihago.base.srv.apigateway", "Apigateway", "IsHaveFriendOnline", IsHaveFriendOnlineReq.class, IsHaveFriendOnlineRes.class, 21000));
        r0.put(TestAddDiscoverUserReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "TestAddDiscoverUser", TestAddDiscoverUserReq.class, TestAddDiscoverUserRes.class, 21000));
        r0.put(SetUserTagReq.class, new a("net.ihago.ymicro.api.hmtagmgr", "Hmtagmgr", "SetUserTag", SetUserTagReq.class, SetUserTagRes.class, 21000));
        r0.put(IncrSongRequestCountReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "IncrSongRequestCount", IncrSongRequestCountReq.class, IncrSongRequestCountRes.class, 21000));
        r0.put(SignInReq.class, new a("net.ihago.money.api.family", "DailyScoreTask", "SignIn", SignInReq.class, SignInRes.class, 21000));
        r0.put(MgrGetCardReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "MgrGetCard", MgrGetCardReq.class, MgrGetCardRes.class, 21000));
        r0.put(IsOperatorReq.class, new a("net.ihago.channel.srv.edge", "Edge", "IsOperator", IsOperatorReq.class, IsOperatorRes.class, 21000));
        r0.put(ListScoreRecordsReq.class, new a("net.ihago.money.api.adsleaderboard", "Adsleaderboard", "ListScoreRecords", ListScoreRecordsReq.class, ListScoreRecordsRes.class, 21000));
        r0.put(GetGameNameReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameName", GetGameNameReq.class, GetGameNameRes.class, 21000));
        r0.put(GetPkGameInfoReq.class, new a("net.ihago.base.api.accessrecords", "AccessRecords", "GetPkGameInfo", GetPkGameInfoReq.class, GetPkGameInfoRsp.class, 21000));
    }

    private static void C() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetUserMatchHistoryReq.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetUserMatchHistory", GetUserMatchHistoryReq.class, GetUserMatchHistoryRes.class, 21000));
        r0.put(ChatFeedbackReq.class, new a("net.ihago.ai.srv.chatagent", "Chatagent", "ChatFeedback", ChatFeedbackReq.class, ChatFeedbackReq.class, 20000));
        r0.put(ReportAtInfoReq.class, new a("net.ihago.act.api.lowactive", "LowActiveService", "ReportAtInfo", ReportAtInfoReq.class, ReportAtInfoRsp.class, 21000));
        r0.put(ReportInviteFriendTaskReq.class, new a("net.ihago.game.api.growthtask", "Growthtask", "ReportInviteFriendTask", ReportInviteFriendTaskReq.class, ReportInviteFriendTaskRes.class, 21000));
        r0.put(GetV5AllLabelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetV5AllLabels", GetV5AllLabelsReq.class, GetV5AllLabelsRes.class, 21000));
        r0.put(GetCommonGroupReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetCommonGroup", GetCommonGroupReq.class, GetCommonGroupRes.class, 21000));
        r0.put(ProcessApplicationReq.class, new a("net.ihago.money.api.couples", "Couples", "ProcessApplication", ProcessApplicationReq.class, ProcessApplicationRes.class, 21000));
        r0.put(PhoneVerifyCodeReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "PhoneVerifyCode", PhoneVerifyCodeReq.class, PhoneVerifyCodeRsp.class, 20000));
        r0.put(GetChannelOnlineCountsReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetChannelOnlineCounts", GetChannelOnlineCountsReq.class, GetChannelOnlineCountsRes.class, 21000));
        r0.put(ServerGetActInfoReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerGetActInfo", ServerGetActInfoReq.class, ServerGetActInfoRes.class, 21000));
        r0.put(GetUGCActivityInfoReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetUGCActivityInfo", GetUGCActivityInfoReq.class, GetUGCActivityInfoRes.class, 21000));
        r0.put(ListUserCFReq.class, new a("net.ihago.money.api.changeface", "Changeface", "ListUserCF", ListUserCFReq.class, ListUserCFRes.class, 21000));
    }

    private static void C0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SearchGamesReq.class, new a("net.ihago.rec.srv.home", "Home", "SearchGames", SearchGamesReq.class, SearchGamesRes.class, 21000));
        r0.put(ShowPartyFrameAtBottomReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "ShowPartyFrameAtBottom", ShowPartyFrameAtBottomReq.class, ShowPartyFrameAtBottomRes.class, 21000));
        r0.put(GetSpecialTabContentReq.class, new a("net.ihago.rec.srv.home", "Home", "GetSpecialTabContent", GetSpecialTabContentReq.class, GetSpecialTabContentRes.class, 21000));
        r0.put(GetMultiVideoCInfoListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMultiVideoCInfoList", GetMultiVideoCInfoListReq.class, GetMultiVideoCInfoListRes.class, 21000));
        r0.put(ListRoomCFReq.class, new a("net.ihago.money.api.changeface", "Changeface", "ListRoomCF", ListRoomCFReq.class, ListRoomCFRes.class, 21000));
        r0.put(UpdatePersonalizedRecomInfoReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "UpdatePersonalizedRecomInfo", UpdatePersonalizedRecomInfoReq.class, UpdatePersonalizedRecomInfoRes.class, 21000));
        r0.put(ReportGameInnerStatusReq.class, new a("net.ihago.game.srv.result", "GameResult", "ReportGameInnerStatus", ReportGameInnerStatusReq.class, ReportGameInnerStatusRes.class, 21000));
        r0.put(GetMasksReq.class, new a("net.ihago.money.api.mask", "Mask", "GetMasks", GetMasksReq.class, GetMasksRes.class, 21000));
        r0.put(GetMyDressLogReq.class, new a("net.ihago.money.api.dressup", "Dressup", "GetMyDressLog", GetMyDressLogReq.class, GetMyDressLogRes.class, 21000));
        r0.put(ActItemGetReq.class, new a("net.ihago.active.api.activity", "Active", "ActItemGet", ActItemGetReq.class, ActItemGetRes.class, 20000));
    }

    private static void D() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(CloseShowReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "CloseShow", CloseShowReq.class, CloseShowRes.class, 21000));
        r0.put(GetAgeLevelReq.class, new a("net.ihago.policy.srv.minors", "Minors", "GetAgeLevel", GetAgeLevelReq.class, GetAgeLevelRes.class, 21000));
        r0.put(GetIncomeNoticeConfigReq.class, new a("net.ihago.money.api.anchorlevel", "RoomData", "GetIncomeNoticeConfig", GetIncomeNoticeConfigReq.class, GetIncomeNoticeConfigRes.class, 21000));
        r0.put(GetGameSkinConfReq.class, new a("net.ihago.ymicro.srv.gamemall", "GameMallConf", "GetGameSkinConf", GetGameSkinConfReq.class, GetGameSkinConfRes.class, 21000));
        r0.put(DismissTeamReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "DismissTeam", DismissTeamReq.class, DismissTeamRes.class, 21000));
        r0.put(SetUserToBlackListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetUserToBlackList", SetUserToBlackListReq.class, SetUserToBlackListRes.class, 21000));
        r0.put(GetChannelTeamsReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "GetChannelTeams", GetChannelTeamsReq.class, GetChannelTeamsRes.class, 21000));
        r0.put(ReportCloseEventReq.class, new a("net.ihago.act.api.lowactive", "LowActiveService", "ReportCloseEvent", ReportCloseEventReq.class, ReportCloseEventRsp.class, 21000));
        r0.put(AddFixedPosChReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "AddFixedPosCh", AddFixedPosChReq.class, AddFixedPosChRes.class, 21000));
        r0.put(GetRoomTabItemsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetRoomTabItems", GetRoomTabItemsReq.class, GetRoomTabItemsRes.class, 21000));
        r0.put(GetRecentRecUserReq.class, new a("net.ihago.channel.srv.edge", "Edge", "GetRecentRecUser", GetRecentRecUserReq.class, GetRecentRecUserRes.class, 21000));
        r0.put(GetSuitRecListReq.class, new a("net.ihago.money.api.dressup", "Dressup", "GetSuitRecList", GetSuitRecListReq.class, GetSuitRecListRes.class, 21000));
        r0.put(GrabPacketReq.class, new a("net.ihago.money.api.redpacket", "Redpacket", "GrabPacket", GrabPacketReq.class, GrabPacketRes.class, 21000));
        r0.put(GetUserSwitchReq.class, new a("net.ihago.base.srv.switchs", "SwitchService", "GetUserSwitch", GetUserSwitchReq.class, GetUserSwitchRsp.class, 21000));
    }

    private static void D0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(UpdateUinfoReq.class, new a("net.ihago.uinfo.api.uinfo", "Uinfo", "UpdateUinfo", UpdateUinfoReq.class, UpdateUinfoRes.class, 21000));
        r0.put(SitdownReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "Sitdown", SitdownReq.class, SitdownRes.class, 21000));
        r0.put(GetHomePageBarReq.class, new a("net.ihago.omega.api.socialmedia", "SocialMedia", "GetHomePageBar", GetHomePageBarReq.class, GetHomePageBarRsp.class, 21000));
        r0.put(GetMemberConfigReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMemberConfig", GetMemberConfigReq.class, GetMemberConfigRes.class, 21000));
        r0.put(GetGrayReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGray", GetGrayReq.class, GetGrayRes.class, 21000));
        r0.put(DeterminationReq.class, new a("net.ihago.room.srv.micup", "MicUP", "Determination", DeterminationReq.class, DeterminationRes.class, 21000));
        r0.put(GetUserScoreReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetUserScore", GetUserScoreReq.class, GetUserScoreRes.class, 21000));
        r0.put(SyncCmdReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "SyncCmd", SyncCmdReq.class, SyncCmdRsp.class, 21000));
        r0.put(GetUserRankPageReq.class, new a("net.ihago.space.ktv.popularity", "Popularity", "GetUserRankPage", GetUserRankPageReq.class, GetUserRankPageRes.class, 21000));
        r0.put(PullPostingToolMTVMusicTypeReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "PullPostingToolMTVMusicType", PullPostingToolMTVMusicTypeReq.class, PullPostingToolMTVMusicTypeRes.class, 21000));
    }

    private static void E() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetDressUpPopReq.class, new a("net.ihago.money.api.roomnotify", "Roomnotify", "GetDressUpPop", GetDressUpPopReq.class, GetDressUpPopRes.class, 21000));
        r0.put(GetRoomPopInfoReq.class, new a("net.ihago.ktv.srv.popularity", "Popularity", "GetRoomPopInfo", GetRoomPopInfoReq.class, GetRoomPopInfoRes.class, 21000));
        r0.put(GetRedPointDataReq.class, new a("net.ihago.user.api.recall", "Recall", "GetRedPointData", GetRedPointDataReq.class, GetRedPointDataRes.class, 21000));
        r0.put(GetPersonalizedRecomInfoReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetPersonalizedRecomInfo", GetPersonalizedRecomInfoReq.class, GetPersonalizedRecomInfoRes.class, 21000));
        r0.put(GetUserCpCountReq.class, new a("net.ihago.money.api.couples", "Couples", "GetUserCpCount", GetUserCpCountReq.class, GetUserCpCountRes.class, 21000));
        r0.put(GetRobotTemplatesReq.class, new a("net.ihago.channel.srv.robot", "Robot", "GetRobotTemplates", GetRobotTemplatesReq.class, GetRobotTemplatesRes.class, 21000));
        r0.put(GetNTYouMightLikeRoomsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetNTYouMightLikeRooms", GetNTYouMightLikeRoomsReq.class, GetNTYouMightLikeRoomsRes.class, 21000));
        r0.put(GetUserCpListReq.class, new a("net.ihago.money.api.couples", "Couples", "GetUserCpList", GetUserCpListReq.class, GetUserCpListRes.class, 21000));
        r0.put(BatchGetNobleBaseInfoReq.class, new a("net.ihago.money.api.usercard", "UserCard", "BatchGetNobleBaseInfo", BatchGetNobleBaseInfoReq.class, BatchGetNobleBaseInfoRes.class, 21000));
        r0.put(LoadPluginReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "LoadPlugin", LoadPluginReq.class, LoadPluginRes.class, 21000));
        r0.put(GetChannelsInGoodAnchorPoolReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetChannelsInGoodAnchorPool", GetChannelsInGoodAnchorPoolReq.class, GetChannelsInGoodAnchorPoolRes.class, 21000));
        r0.put(ResultReportReq.class, new a("net.ihago.game.srv.result", "GameResult", "ResultReport", ResultReportReq.class, ResultReportRes.class, 21000));
        r0.put(GetUserDanInfoReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetUserDanInfo", GetUserDanInfoReq.class, GetUserDanInfoRes.class, 21000));
        r0.put(GetWishReq.class, new a("net.ihago.money.api.giftwish", "Giftwish", "GetWish", GetWishReq.class, GetWishRes.class, 21000));
        r0.put(FamilyCreateTogetherReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "FamilyCreateTogether", FamilyCreateTogetherReq.class, FamilyCreateTogetherRes.class, 21000));
    }

    private static void E0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetGoldCoinWorthReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetGoldCoinWorth", GetGoldCoinWorthReq.class, GetGoldCoinWorthRes.class, 21000));
        r0.put(OpenRenewReq.class, new a("net.ihago.money.api.renew", "Renew", "OpenRenew", OpenRenewReq.class, OpenRenewRes.class, 21000));
        r0.put(GetTeamGameFromReconnectReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "GetTeamGameFromReconnect", GetTeamGameFromReconnectReq.class, GetTeamGameFromReconnectRes.class, 21000));
        r0.put(ListRewardLogReq.class, new a("net.ihago.money.api.busitask", "Busitask", "ListRewardLog", ListRewardLogReq.class, ListRewardLogRes.class, 21000));
        r0.put(GetCharmMonthStarReq.class, new a("net.ihago.money.api.charm", "Charm", "GetCharmMonthStar", GetCharmMonthStarReq.class, GetCharmMonthStarRes.class, 21000));
        r0.put(CreateAccountClaimReq.class, new a("net.ihago.ymicro.srv.uaasadmin", "UaasCSClient", "CreateAccountClaim", CreateAccountClaimReq.class, CreateAccountClaimResp.class, 21000));
        r0.put(AddInshowReq.class, new a("net.ihago.money.api.inshow", "Inshow", "AddInshow", AddInshowReq.class, AddInshowRes.class, 21000));
        r0.put(GetChannelWhiteListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetChannelWhiteList", GetChannelWhiteListReq.class, GetChannelWhiteListRes.class, 21000));
        r0.put(GetKTVChannelListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetKTVChannelList", GetKTVChannelListReq.class, GetKTVChannelListResp.class, 21000));
        r0.put(SetInviteCodeReq.class, new a("net.ihago.base.srv.internalinvite", "Internalinvite", "SetInviteCode", SetInviteCodeReq.class, SetInviteCodeRes.class, 21000));
        r0.put(GetLastIllTimeReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetLastIllTime", GetLastIllTimeReq.class, GetLastIllTimeRes.class, 21000));
        r0.put(ChannelRecom4GameHomePageReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "ChannelRecom4GameHomePage", ChannelRecom4GameHomePageReq.class, ChannelRecom4GameHomePageRes.class, 21000));
        r0.put(GetGamePropsConfReq.class, new a("net.ihago.ymicro.srv.gamemall", "GameMallConf", "GetGamePropsConf", GetGamePropsConfReq.class, GetGamePropsConfRes.class, 21000));
        r0.put(ScrollCleanRoomTimeReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "ScrollCleanRoomTime", ScrollCleanRoomTimeReq.class, ScrollCleanRoomTimeRes.class, 21000));
        r0.put(LockAllSeatReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "LockAllSeat", LockAllSeatReq.class, LockAllSeatRes.class, 21000));
    }

    private static void F() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ClearGroupReq.class, new a("net.ihago.base.srv.pubsubgroup", "Pubsubgroup", "ClearGroup", ClearGroupReq.class, ClearGroupRes.class, 21000));
        r0.put(UserBanToolReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "UserBanTool", UserBanToolReq.class, UserBanToolRes.class, 21000));
        r0.put(GetDiscoverPeopleTabItemsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetDiscoverPeopleTabItems", GetDiscoverPeopleTabItemsReq.class, GetDiscoverPeopleTabItemsRes.class, 21000));
        r0.put(FinishTaskReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "FinishTask", FinishTaskReq.class, FinishTaskRes.class, 21000));
        r0.put(FeedbackReq.class, new a("net.ihago.channel.srv.callact", "Callact", "Feedback", FeedbackReq.class, FeedbackRes.class, 21000));
        r0.put(net.ihago.inform.srv.mgr.FeedbackReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "Feedback", net.ihago.inform.srv.mgr.FeedbackReq.class, net.ihago.inform.srv.mgr.FeedbackRes.class, 21000));
        r0.put(GetAllTabsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetAllTabs", GetAllTabsReq.class, GetAllTabsRes.class, 21000));
        r0.put(GetSeatReq.class, new a("net.ihago.money.api.ad3d", "Ad3D", "GetSeat", GetSeatReq.class, GetSeatRes.class, 21000));
        r0.put(GetAutoSayHiTemplateReq.class, new a("net.ihago.channel.srv.edge", "HighPotential", "GetAutoSayHiTemplate", GetAutoSayHiTemplateReq.class, GetAutoSayHiTemplateRes.class, 21000));
        r0.put(BatchGetRoomSongReq.class, new a("net.ihago.ktv.api.biz", "Biz", "BatchGetRoomSong", BatchGetRoomSongReq.class, BatchGetRoomSongRes.class, 21000));
        r0.put(SetPriceInfoReq.class, new a("net.ihago.money.api.couples", "Couples", "SetPriceInfo", SetPriceInfoReq.class, SetPriceInfoRes.class, 21000));
        r0.put(SetMemberLabelReq.class, new a("net.ihago.money.api.family", "Family", "SetMemberLabel", SetMemberLabelReq.class, SetMemberLabelRes.class, 21000));
        r0.put(GetTeamUpAutoEnterChannelReq.class, new a("net.ihago.channel.srv.amongus", "Amongus", "GetTeamUpAutoEnterChannel", GetTeamUpAutoEnterChannelReq.class, GetTeamUpAutoEnterChannelRes.class, 21000));
        r0.put(GetOpChannelPanelReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetOpChannelPanel", GetOpChannelPanelReq.class, GetOpChannelPanelResp.class, 21000));
        r0.put(AdminDeleteUserTagReq.class, new a("net.ihago.rec.srv.usertag", "UserTag", "AdminDeleteUserTag", AdminDeleteUserTagReq.class, AdminDeleteUserTagRes.class, 21000));
    }

    private static void F0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SyncTagPostNumReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SyncTagPostNum", SyncTagPostNumReq.class, SyncTagPostNumRes.class, 21000));
        r0.put(PayTicketReq.class, new a("net.ihago.channel.srv.paidshow", "Paidshow", "PayTicket", PayTicketReq.class, PayTicketRes.class, 21000));
        r0.put(RejectSurrenderReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "RejectSurrender", RejectSurrenderReq.class, RejectSurrenderRes.class, 21000));
        r0.put(ReadDiscoverReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "ReadDiscover", ReadDiscoverReq.class, ReadDiscoverRes.class, 21000));
        r0.put(net.ihago.bbs.srv.mgr.ReadDiscoverReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ReadDiscover", net.ihago.bbs.srv.mgr.ReadDiscoverReq.class, net.ihago.bbs.srv.mgr.ReadDiscoverRes.class, 21000));
        r0.put(AcrossRecomReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "AcrossRecom", AcrossRecomReq.class, AcrossRecomRes.class, 21000));
        r0.put(GetGoldCoinGradeConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetGoldCoinGradeConfig", GetGoldCoinGradeConfigReq.class, GetGoldCoinGradeConfigRes.class, 20000));
        r0.put(SetChannelBGIMGReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetChannelBGIMG", SetChannelBGIMGReq.class, SetChannelBGIMGRes.class, 21000));
        r0.put(GetUpdateTipReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetUpdateTip", GetUpdateTipReq.class, GetUpdateTipRsp.class, 20000));
        r0.put(GetTasksReq.class, new a("net.ihago.money.api.family", "Coffers", "GetTasks", GetTasksReq.class, GetTasksRsp.class, 21000));
        r0.put(SetEnterInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetEnterInfo", SetEnterInfoReq.class, SetEnterInfoRes.class, 21000));
        r0.put(GetHomeRecGroupsReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetHomeRecGroups", GetHomeRecGroupsReq.class, GetHomeRecGroupsRes.class, 21000));
    }

    private static void G() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetGoodChannels4IncreaseReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetGoodChannels4Increase", GetGoodChannels4IncreaseReq.class, GetGoodChannels4IncreaseRes.class, 21000));
        r0.put(SetLabelReq.class, new a("net.ihago.uinfo.api.uinfo", "Uinfo", "SetLabel", SetLabelReq.class, SetLabelRes.class, 21000));
        r0.put(GetJoinCoinReq.class, new a("net.ihago.money.api.gamecoin", "Gamecoin", "GetJoinCoin", GetJoinCoinReq.class, GetJoinCoinRes.class, 21000));
        r0.put(GetChannelDigestPostsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetChannelDigestPosts", GetChannelDigestPostsReq.class, GetChannelDigestPostsRes.class, 21000));
        r0.put(GetInteractiveInfoReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetInteractiveInfo", GetInteractiveInfoReq.class, GetInteractiveInfoRes.class, 21000));
        r0.put(SetSeatsReq.class, new a("net.ihago.money.api.truthordare", "Truthordare", "SetSeats", SetSeatsReq.class, SetSeatsRsp.class, 21000));
        r0.put(GetTopicPageReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTopicPage", GetTopicPageReq.class, GetTopicPageRes.class, 21000));
        r0.put(GetActivityPageReq.class, new a("net.ihago.channel.srv.paidshow", "Paidshow", "GetActivityPage", GetActivityPageReq.class, GetActivityPageRes.class, 21000));
        r0.put(ReceiveSampleSkinReq.class, new a("net.ihago.ymicro.srv.gamemall", "GameMallConf", "ReceiveSampleSkin", ReceiveSampleSkinReq.class, ReceiveSampleSkinRes.class, 21000));
        r0.put(UploadTokenForAppReq.class, new a("net.ihago.oss.api.upload", "Upload", "UploadTokenForApp", UploadTokenForAppReq.class, UploadTokenForAppRsp.class, 21000));
    }

    private static void G0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetHappyGameReq.class, new a("net.ihago.money.api.anchortask", "Anchortask", "GetHappyGame", GetHappyGameReq.class, GetHappyGameRes.class, 21000));
        r0.put(GetFamilyLvConfsReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyLvConfs", GetFamilyLvConfsReq.class, GetFamilyLcConfsRes.class, 21000));
        r0.put(GetFamilyConfigReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetFamilyConfig", GetFamilyConfigReq.class, GetFamilyConfigRes.class, 21000));
        r0.put(GetFamilyBaseInfoReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyBaseInfo", GetFamilyBaseInfoReq.class, GetFamilyBaseInfoRes.class, 21000));
        r0.put(GetActivityConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetActivityConfig", GetActivityConfigReq.class, GetActivityConfigRsp.class, 20000));
        r0.put(net.ihago.bbs.srv.mgr.GetActivityConfigReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetActivityConfig", net.ihago.bbs.srv.mgr.GetActivityConfigReq.class, GetActivityConfigRes.class, 21000));
        r0.put(GetHatCfgReq.class, new a("net.ihago.money.api.privilege", "Hat", "GetHatCfg", GetHatCfgReq.class, GetHatCfgRes.class, 21000));
        r0.put(GetRoomSeatHatsReq.class, new a("net.ihago.money.api.privilege", "Hat", "GetRoomSeatHats", GetRoomSeatHatsReq.class, GetRoomSeatHatsRes.class, 21000));
        r0.put(GetThemeConfigReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "GetThemeConfig", GetThemeConfigReq.class, GetThemeConfigRes.class, 21000));
        r0.put(GetWearingChatbubbleReq.class, new a("net.ihago.money.api.chatbubble", "Chatbubble", "GetWearingChatbubble", GetWearingChatbubbleReq.class, GetWearingChatbubbleRes.class, 21000));
        r0.put(GetUserMicwaveReq.class, new a("net.ihago.money.api.micwave", "Micwave", "GetUserMicwave", GetUserMicwaveReq.class, GetUserMicwaveRsp.class, 21000));
        r0.put(GetRoomSeatWheatsReq.class, new a("net.ihago.money.api.privilege", "Wheat", "GetRoomSeatWheats", GetRoomSeatWheatsReq.class, GetRoomSeatWheatsRes.class, 21000));
        r0.put(CurrentPartyReq.class, new a("net.ihago.money.api.familyparty", "FamilyParty", "CurrentParty", CurrentPartyReq.class, CurrentPartyRes.class, 21000));
        r0.put(GetUserShoutInfoReq.class, new a("net.ihago.money.api.nobleprize", "NoblePrize", "GetUserShoutInfo", GetUserShoutInfoReq.class, GetUserShoutInfoRes.class, 21000));
    }

    private static void H() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ReportBlockChannelReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ReportBlockChannel", ReportBlockChannelReq.class, ReportBlockChannelRes.class, 21000));
        r0.put(HideCpInfoReq.class, new a("net.ihago.money.api.couples", "Couples", "HideCpInfo", HideCpInfoReq.class, HideCpInfoRes.class, 21000));
        r0.put(ListThemeFurnitureStatusReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "ListThemeFurnitureStatus", ListThemeFurnitureStatusReq.class, ListThemeFurnitureStatusRes.class, 21000));
        r0.put(PlayWithChannelListReq.class, new a("net.ihago.channel.srv.edge", "Edge", "PlayWithChannelList", PlayWithChannelListReq.class, PlayWithChannelListRes.class, 21000));
        r0.put(GetPublishedListReq.class, new a("net.ihago.channel.srv.friendbcst", "Friendbcst", "GetPublishedList", GetPublishedListReq.class, GetPublishedListRes.class, 21000));
        r0.put(IncrUserCoinReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "IncrUserCoin", IncrUserCoinReq.class, IncrUserCoinRsp.class, 20000));
        r0.put(AddJoinMicQueueReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AddJoinMicQueue", AddJoinMicQueueReq.class, AddJoinMicQueueRes.class, 21000));
        r0.put(AddFakeFansReq.class, new a("net.ihago.room.srv.follow", "Follow", "AddFakeFans", AddFakeFansReq.class, AddFakeFansRes.class, 21000));
        r0.put(OpenVoiceChatReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "OpenVoiceChat", OpenVoiceChatReq.class, OpenVoiceChatRes.class, 21000));
        r0.put(GetUserCurrentPopLevelReq.class, new a("net.ihago.ktv.srv.popularity", "Popularity", "GetUserCurrentPopLevel", GetUserCurrentPopLevelReq.class, GetUserCurrentPopLevelRes.class, 21000));
        r0.put(GetTransmitSnameReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetTransmitSname", GetTransmitSnameReq.class, GetTransmitSnameRsp.class, 21000));
        r0.put(BatchGetFansNumReq.class, new a("net.ihago.room.srv.follow", "Follow", "BatchGetFansNum", BatchGetFansNumReq.class, BatchGetFansNumRes.class, 21000));
        r0.put(GetGoodRoomsReq.class, new a("net.ihago.act.api.lowactive", "LowActiveService", "GetGoodRooms", GetGoodRoomsReq.class, GetGoodRoomsRsp.class, 21000));
    }

    private static void H0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ForeverBannedUserReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ForeverBannedUser", ForeverBannedUserReq.class, ForeverBannedUserRes.class, 21000));
        r0.put(GetEntranceNoticeReq.class, new a("net.ihago.room.srv.follow", "Follow", "GetEntranceNotice", GetEntranceNoticeReq.class, GetEntranceNoticeRes.class, 20000));
        r0.put(MgrGetTabReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "MgrGetTab", MgrGetTabReq.class, MgrGetTabRes.class, 21000));
        r0.put(CheckHomePageTabVisibleReq.class, new a("net.ihago.channel.srv.callact", "Callact", "CheckHomePageTabVisible", CheckHomePageTabVisibleReq.class, CheckHomePageTabVisibleRes.class, 21000));
        r0.put(GetSecondaryRelationReq.class, new a("net.ihago.room.srv.follow", "Follow", "GetSecondaryRelation", GetSecondaryRelationReq.class, GetSecondaryRelationRes.class, 21000));
        r0.put(GetPlayWithFriendReq.class, new a("net.ihago.base.srv.apigateway", "Apigateway", "GetPlayWithFriend", GetPlayWithFriendReq.class, GetPlayWithFriendRes.class, 21000));
        r0.put(ListAllRoomLvCfgReq.class, new a("net.ihago.money.api.theme3d", "RoomLv", "ListAllRoomLvCfg", ListAllRoomLvCfgReq.class, ListAllRoomLvCfgRes.class, 21000));
        r0.put(GetTabBannersReq.class, new a("net.ihago.money.api.appconfigcenter", "AdvertiseConfigService", "GetTabBanners", GetTabBannersReq.class, GetTabBannersRes.class, 20000));
        r0.put(PublishAnswerReq.class, new a("net.ihago.money.api.hitbymouth", "Hitbymouth", "PublishAnswer", PublishAnswerReq.class, PublishAnswerRes.class, 21000));
        r0.put(CloseVoteReq.class, new a("net.ihago.money.api.vote", "Vote", "CloseVote", CloseVoteReq.class, CloseVoteRes.class, 21000));
        r0.put(GameInviteReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "GameInvite", GameInviteReq.class, GameInviteRes.class, 21000));
        r0.put(ListMallInfoConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "ListMallInfoConfig", ListMallInfoConfigReq.class, ListMallInfoConfigRsp.class, 20000));
    }

    private static void I() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(BatchGetStageInfoReq.class, new a("net.ihago.money.api.pksys", "Pksys", "BatchGetStageInfo", BatchGetStageInfoReq.class, BatchGetStageInfoRes.class, 21000));
        r0.put(GetOpChannelListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetOpChannelList", GetOpChannelListReq.class, GetOpChannelListResp.class, 21000));
        r0.put(ServerGetGameInfoByGidsReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerGetGameInfoByGids", ServerGetGameInfoByGidsReq.class, ServerGetGameInfoByGidsRes.class, 21000));
        r0.put(BossEditActivityReq.class, new a("net.ihago.room.srv.navigationbar", "Navigationbar", "BossEditActivity", BossEditActivityReq.class, BossEditActivityRes.class, 21000));
        r0.put(GetDetailTagListReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetDetailTagList", GetDetailTagListReq.class, GetDetailTagListRes.class, 21000));
        r0.put(ListThemeAllFurnitureStatusReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "ListThemeAllFurnitureStatus", ListThemeAllFurnitureStatusReq.class, ListThemeAllFurnitureStatusRes.class, 21000));
        r0.put(AdminUpsertTagReq.class, new a("net.ihago.rec.srv.usertag", "UserTag", "AdminUpsertTag", AdminUpsertTagReq.class, AdminUpsertTagRes.class, 21000));
        r0.put(GetAllTopTabsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetAllTopTabs", GetAllTopTabsReq.class, GetAllTopTabsRes.class, 21000));
        r0.put(PullNoticeChannelListReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullNoticeChannelList", PullNoticeChannelListReq.class, PullNoticeChannelListRes.class, 21000));
        r0.put(ListEditPartReq.class, new a("net.ihago.money.api.dressup", "Dressup", "ListEditPart", ListEditPartReq.class, ListEditPartRes.class, 21000));
        r0.put(ListCommodityTabReq.class, new a("net.ihago.money.api.globalmetadata", "CommodityTabApi", "ListCommodityTab", ListCommodityTabReq.class, ListCommodityTabRes.class, 21000));
        r0.put(GetAnchorWaitCountReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "GetAnchorWaitCount", GetAnchorWaitCountReq.class, GetAnchorWaitCountRes.class, 21000));
        r0.put(GetEntranceReq.class, new a("net.matrix.money.api.adsfree", "Adsfree", "GetEntrance", GetEntranceReq.class, GetEntranceRes.class, 21000));
        r0.put(SetSeatPatternReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetSeatPattern", SetSeatPatternReq.class, SetSeatPatternRes.class, 21000));
    }

    private static void I0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(WearInshowReq.class, new a("net.ihago.money.api.inshow", "Inshow", "WearInshow", WearInshowReq.class, WearInshowRes.class, 21000));
        r0.put(GetTopTagsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTopTags", GetTopTagsReq.class, GetTopTagsRes.class, 21000));
        r0.put(AuditPassReq.class, new a("net.ihago.channel.srv.callact", "Callact", "AuditPass", AuditPassReq.class, AuditPassRes.class, 21000));
        r0.put(SetRoomConfReq.class, new a("net.ihago.room.srv.celebration", "Celebration", "SetRoomConf", SetRoomConfReq.class, SetRoomConfRes.class, 21000));
        r0.put(GetOpRoomListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetOpRoomList", GetOpRoomListReq.class, GetOpRoomListResp.class, 21000));
        r0.put(InitRoomsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "InitRooms", InitRoomsReq.class, InitRoomsRes.class, 20000));
        r0.put(BuyTicketReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "BuyTicket", BuyTicketReq.class, BuyTicketRes.class, 21000));
        r0.put(CancelPartyReq.class, new a("net.ihago.money.api.familyparty", "FamilyParty", "CancelParty", CancelPartyReq.class, CancelPartyRes.class, 21000));
        r0.put(GetNearbyChannelListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetNearbyChannelList", GetNearbyChannelListReq.class, GetNearbyChannelListResp.class, 21000));
        r0.put(TurnOnOffRoomMicQueueReq.class, new a("net.ihago.room.srv.micqueue", "Micqueue", "TurnOnOffRoomMicQueue", TurnOnOffRoomMicQueueReq.class, TurnOnOffRoomMicQueueRes.class, 21000));
        r0.put(GetFamilyLvLimitInfosReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyLvLimitInfos", GetFamilyLvLimitInfosReq.class, GetFamilyLvLimitInfosRes.class, 21000));
        r0.put(ReadActMsgReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ReadActivityMsg", ReadActMsgReq.class, ReadActMsgRes.class, 21000));
        r0.put(UpdateScheduleReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "UpdateSchedule", UpdateScheduleReq.class, UpdateScheduleRes.class, 21000));
        r0.put(GetMineCoinLogsReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetMineCoinLogs", GetMineCoinLogsReq.class, GetMineCoinLogsRsp.class, 20000));
    }

    private static void J() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(UpdateTeamReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "UpdateTeam", UpdateTeamReq.class, UpdateTeamRes.class, 21000));
        r0.put(ClearAllFansReq.class, new a("net.ihago.room.srv.follow", "Follow", "ClearAllFans", ClearAllFansReq.class, ClearAllFansRes.class, 21000));
        r0.put(GetPostIlluminationReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetPostIllumination", GetPostIlluminationReq.class, GetPostIlluminationRes.class, 21000));
        r0.put(SettleVoteReq.class, new a("net.ihago.money.api.vote", "Vote", "SettleVote", SettleVoteReq.class, SettleVoteRes.class, 21000));
        r0.put(UploadCustomizedBackgroundReq.class, new a("net.ihago.room.srv.celebration", "Celebration", "UploadCustomizedBackground", UploadCustomizedBackgroundReq.class, UploadCustomizedBackgroundRes.class, 21000));
        r0.put(LiveInfoReq.class, new a("net.ihago.money.api.fans_club", "FansClub", "LiveInfo", LiveInfoReq.class, LiveInfoRsp.class, 21000));
        r0.put(GetGameTagsWithGameIDsReq.class, new a("net.ihago.rec.srv.usertag", "UserTag", "GetGameTagsWithGameIDs", GetGameTagsWithGameIDsReq.class, GetGameTagsWithGameIDsRes.class, 21000));
        r0.put(GetUserRankReq.class, new a("net.ihago.recommend.api.discovery", "Discovery", "GetUserRank", GetUserRankReq.class, GetUserRankRes.class, 21000));
        r0.put(UploadConfigReq.class, new a("net.ihago.money.api.diyshirt", "Diyshirt", "UploadConfig", UploadConfigReq.class, UploadConfigRes.class, 21000));
        r0.put(GetQuestionnaireInfoReq.class, new a("net.ihago.ymicro.api.hmtagmgr", "Hmtagmgr", "GetQuestionnaireInfo", GetQuestionnaireInfoReq.class, GetQuestionnaireInfoRes.class, 21000));
    }

    private static void J0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetRedPointBannerIdsReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetRedPointBannerIds", GetRedPointBannerIdsReq.class, GetRedPointBannerIdsRes.class, 21000));
        r0.put(AlgorithmRecomReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "AlgorithmRecom", AlgorithmRecomReq.class, AlgorithmRecomRsp.class, 20000));
        r0.put(GetClientIPReq.class, new a("net.ihago.base.srv.iplocation", "IPLocation", "GetClientIP", GetClientIPReq.class, GetClientIPRes.class, 21000));
        r0.put(PullRedPointsReq.class, new a("net.ihago.base.api.redpoint", "Redpoint", "PullRedPoints", PullRedPointsReq.class, PullRedPointsRsp.class, 21000));
        r0.put(GetMotionReq.class, new a("net.ihago.money.api.ad3d", "Ad3D", "GetMotion", GetMotionReq.class, GetMotionRes.class, 21000));
        r0.put(GetFrontPageRoomSummaryV2Req.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetFrontpageRoomSummaryV2", GetFrontPageRoomSummaryV2Req.class, GetFrontPageRoomSummaryV2Resp.class, 21000));
        r0.put(GetRoomGamesReq.class, new a("net.ihago.rec.srv.home", "Home", "GetRoomGames", GetRoomGamesReq.class, GetRoomGamesRes.class, 21000));
        r0.put(GetFamilyMembersReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyMembers", GetFamilyMembersReq.class, GetFamilyMembersRes.class, 21000));
        r0.put(ListPreloadCommoditiesReq.class, new a("net.ihago.money.api.metadata", "CommodityApi", "ListPreloadCommodities", ListPreloadCommoditiesReq.class, ListPreloadCommoditiesRes.class, 21000));
        r0.put(GetChannelUnreadPostsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetChannelUnreadPosts", GetChannelUnreadPostsReq.class, GetChannelUnreadPostsRes.class, 21000));
        r0.put(ResetRoomJinDouNotifyReq.class, new a("net.ihago.room.api.calculator", "Calculator", "ResetRoomJinDouNotify", ResetRoomJinDouNotifyReq.class, ResetRoomJinDouNotifyRes.class, 21000));
    }

    private static void K() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(WhiteUserLabelReq.class, new a("net.ihago.money.api.newcomerguide", "Newcomerguide", "WhiteUserLabel", WhiteUserLabelReq.class, WhiteUserLabelRes.class, 21000));
        r0.put(GetInviteCodeListReq.class, new a("net.ihago.base.srv.internalinvite", "Internalinvite", "GetInviteCodeList", GetInviteCodeListReq.class, GetInviteCodeListRes.class, 21000));
        r0.put(GetShowChannelsReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetShowChannels", GetShowChannelsReq.class, GetShowChannelsRes.class, 21000));
        r0.put(GetYouMayLikeReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetYouMayLike", GetYouMayLikeReq.class, GetYouMayLikeRes.class, 21000));
        r0.put(SetGangupStatusReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "SetGangupStatus", SetGangupStatusReq.class, SetGangupStatusRes.class, 21000));
        r0.put(PublishReq.class, new a("net.ihago.money.api.cevent", "Publisher", "Publish", PublishReq.class, PublishRes.class, 21000));
        r0.put(GameMatchReportReq.class, new a("net.ihago.game.srv.result", "GameResult", "GameMatchReport", GameMatchReportReq.class, GameMatchReportRes.class, 21000));
        r0.put(KaraokePauseSongReq.class, new a("net.ihago.ktv.api.biz", "Biz", "KaraokePauseSong", KaraokePauseSongReq.class, KaraokePauseSongRsp.class, 20000));
        r0.put(OpenRoomCalculatorReq.class, new a("net.ihago.room.api.calculator", "Calculator", "OpenRoomCalculator", OpenRoomCalculatorReq.class, OpenRoomCalculatorRes.class, 21000));
        r0.put(GetMoreCoinReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetMoreCoin", GetMoreCoinReq.class, GetMoreCoinRsp.class, 20000));
    }

    private static void K0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetUserChatStatReq.class, new a("net.ihago.money.api.aipack", "Aipack", "GetUserChatStat", GetUserChatStatReq.class, GetUserChatStatRes.class, 21000));
        r0.put(ClearCacheReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "ClearCache", ClearCacheReq.class, ClearCacheRes.class, 21000));
        r0.put(GetThemePageReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetThemePage", GetThemePageReq.class, GetThemePageRes.class, 21000));
        r0.put(GetShowRankLocalRegionReq.class, new a("net.ihago.money.api.anchorlevel", "Anchorlevel", "GetShowRankLocalRegion", GetShowRankLocalRegionReq.class, GetShowRankLocalRegionRes.class, 21000));
        r0.put(GetLudoGameInfoReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetLudoGameInfo", GetLudoGameInfoReq.class, GetLudoGameInfoRes.class, 21000));
        r0.put(CreateVoteReq.class, new a("net.ihago.money.api.vote", "Vote", "CreateVote", CreateVoteReq.class, CreateVoteRes.class, 21000));
        r0.put(GetTagPageReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTagPage", GetTagPageReq.class, GetTagPageRes.class, 21000));
        r0.put(GetHonorReq.class, new a("net.ihago.money.api.family", "Family", "GetHonor", GetHonorReq.class, GetHonorRes.class, 21000));
        r0.put(ReportChannelSongReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "ReportChannelSong", ReportChannelSongReq.class, ReportChannelSongRes.class, 21000));
        r0.put(GetTabChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetTabChannels", GetTabChannelsReq.class, GetTabChannelsRes.class, 21000));
        r0.put(ReportChallengerStatusReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "ReportChallengerStatus", ReportChallengerStatusReq.class, ReportChallengerStatusRes.class, 21000));
        r0.put(SetRemarkReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetRemark", SetRemarkReq.class, SetRemarkRes.class, 21000));
        r0.put(AddLudoBarrageReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddLudoBarrage", AddLudoBarrageReq.class, AddLudoBarrageRsp.class, 20000));
    }

    private static void L() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(CallJoinAlreadyRoomReq.class, new a("net.ihago.money.api.family", "FamilyCall", "CallJoinAlreadyRoom", CallJoinAlreadyRoomReq.class, CallJoinAlreadyRoomRes.class, 21000));
        r0.put(EndCallReq.class, new a("net.ihago.channel.srv.secretcall", "Secretcall", "EndCall", EndCallReq.class, EndCallRes.class, 21000));
        r0.put(MatchBySoulRequest.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "MatchBySoul", MatchBySoulRequest.class, MatchBySoulResponse.class, 21000));
        r0.put(GetGoldCoinWithdrawReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetGoldCoinWithdraw", GetGoldCoinWithdrawReq.class, GetGoldCoinWithdrawRes.class, 20000));
        r0.put(GetWeekRanksReq.class, new a("net.ihago.money.api.family", "Family", "GetWeekRanks", GetWeekRanksReq.class, GetWeekRanksRes.class, 21000));
        r0.put(ReportAudioPositionReq.class, new a("net.ihago.ktv.api.biz", "Biz", "ReportAudioPosition", ReportAudioPositionReq.class, ReportAudioPositionRsp.class, 20000));
        r0.put(ServerGetValidBizInfoForMatchReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerGetValidBizInfoForMatch", ServerGetValidBizInfoForMatchReq.class, ServerGetValidBizInfoForMatchRes.class, 21000));
        r0.put(ActiveCoThemeTaskReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "ActiveCoThemeTask", ActiveCoThemeTaskReq.class, ActiveCoThemeTaskRes.class, 21000));
        r0.put(AckNotifyReq.class, new a("net.ihago.money.api.comnotify", "ComNotify", "AckNotify", AckNotifyReq.class, AckNotifyRes.class, 21000));
        r0.put(GetJoinMicQueueReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetJoinMicQueue", GetJoinMicQueueReq.class, GetJoinMicQueueRes.class, 21000));
        r0.put(InviteFriendReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "InviteFriend", InviteFriendReq.class, InviteFriendRes.class, 21000));
        r0.put(GetSAInfoReq.class, new a("net.ihago.base.api.subaccount", "SubAccount", "GetSAInfo", GetSAInfoReq.class, GetSAInfoResp.class, 21000));
    }

    private static void L0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(BatchSetRoleReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "BatchSetRole", BatchSetRoleReq.class, BatchSetRoleRes.class, 21000));
        r0.put(GetQuestionnaireResultReq.class, new a("net.ihago.ymicro.api.hmtagmgr", "Hmtagmgr", "GetQuestionnaireResult", GetQuestionnaireResultReq.class, GetQuestionnaireResultRes.class, 21000));
        r0.put(GetChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetChannels", GetChannelsReq.class, GetChannelsRes.class, 20000));
        r0.put(GetGameMicsReq.class, new a("net.ihago.money.api.throwthunder", "Throwthunder", "GetGameMics", GetGameMicsReq.class, GetGameMicsRes.class, 21000));
        r0.put(GetRoomTabItems4RealTimeReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetRoomTabItems4RealTime", GetRoomTabItems4RealTimeReq.class, GetRoomTabItems4RealTimeRes.class, 21000));
        r0.put(GetBoxTaskReq.class, new a("net.ihago.money.api.ad3d", "Ad3D", "GetBoxTask", GetBoxTaskReq.class, GetBoxTaskRes.class, 21000));
        r0.put(GetRoomBannerAttrsReq.class, new a("net.ihago.money.api.appconfigcenter", "AdvertiseConfigService", "GetRoomBannerAttrs", GetRoomBannerAttrsReq.class, GetRoomBannerAttrsRes.class, 21000));
        r0.put(LaunchGameReq.class, new a("net.ihago.ymicro.srv.cloudgaming", "Cloudgaming", "LaunchGame", LaunchGameReq.class, LaunchGameRes.class, 21000));
        r0.put(GetActiveHotGroupsReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetActiveHotGroups", GetActiveHotGroupsReq.class, GetActiveHotGroupsRes.class, 21000));
        r0.put(GetUserLevelInfoReq.class, new a("net.ihago.rec.srv.userlevel", "UserLevel", "GetUserLevelInfo", GetUserLevelInfoReq.class, GetUserLevelInfoRes.class, 21000));
        r0.put(GetRadioPostReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetRadioPost", GetRadioPostReq.class, GetRadioPostRes.class, 21000));
        r0.put(CreateUGCCommodityReq.class, new a("net.ihago.money.api.globalmetadata", "CommodityApi", "CreateUGCCommodity", CreateUGCCommodityReq.class, CreateUGCCommodityRes.class, 21000));
        r0.put(RecvCouponsReq.class, new a("net.ihago.money.api.dressup", "Dressup", "RecvCoupons", RecvCouponsReq.class, RecvCouponsRes.class, 21000));
    }

    private static void M() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetSocialPlayGamesReq.class, new a("net.ihago.act.api.lowactive", "NewUserPath", "GetSocialPlayGames", GetSocialPlayGamesReq.class, GetSocialPlayGamesRsp.class, 21000));
        r0.put(ListBasePrizeReq.class, new a("net.ihago.money.api.activitycenter", "Activitycenter", "ListBasePrize", ListBasePrizeReq.class, ListBasePrizeRes.class, 21000));
        r0.put(GetLikePostInfoReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetLikePostInfo", GetLikePostInfoReq.class, GetLikePostInfoRes.class, 21000));
        r0.put(GetNearbyRoomPanelReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetNearbyRoomPanel", GetNearbyRoomPanelReq.class, GetNearbyRoomPanelResp.class, 21000));
        r0.put(GetPartyInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetPartyInfo", GetPartyInfoReq.class, GetPartyInfoRes.class, 21000));
        r0.put(UseItemReq.class, new a("net.ihago.money.api.dressup", "Dressup", "UseItem", UseItemReq.class, UseItemRes.class, 21000));
    }

    private static void M0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetBanInfoForTokenReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetBanInfoForToken", GetBanInfoForTokenReq.class, GetBanInfoForTokenRes.class, 21000));
        r0.put(ReportNormalQuitReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "ReportNormalQuit", ReportNormalQuitReq.class, ReportNormalQuitRsp.class, 20000));
        r0.put(GetReportRecordReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetReportRecord", GetReportRecordReq.class, GetReportRecordRes.class, 21000));
        r0.put(GetUserLevelStaticDataReq.class, new a("net.ihago.rec.srv.userlevel", "UserLevel", "GetUserLevelStaticData", GetUserLevelStaticDataReq.class, GetUserLevelStaticDataRes.class, 21000));
        r0.put(PullTagMembersReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "PullTagMembers", PullTagMembersReq.class, PullTagMembersRes.class, 21000));
        r0.put(PullFollowNoticeReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "PullFollowNotice", PullFollowNoticeReq.class, PullFollowNoticeRes.class, 21000));
        r0.put(GetCharmContributorsRankReq.class, new a("net.ihago.room.api.calculator", "Calculator", "GetCharmContributorsRank", GetCharmContributorsRankReq.class, GetCharmContributorsRankRes.class, 21000));
        r0.put(GetMyBookActsReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetMyBookActs", GetMyBookActsReq.class, GetMyBookActsRes.class, 21000));
        r0.put(ManuallyUpgradeReq.class, new a("net.ihago.room.srv.follow", "Follow", "ManuallyUpgrade", ManuallyUpgradeReq.class, ManuallyUpgradeRes.class, 21000));
        r0.put(SendOfficialIMReq.class, new a("net.ihago.omega.api.gamelead", "Gamelead", "SendOfficialIM", SendOfficialIMReq.class, SendOfficialIMRes.class, 21000));
        r0.put(net.ihago.omega.api.socialmedia.SendOfficialIMReq.class, new a("net.ihago.omega.api.socialmedia", "SocialMedia", "SendOfficialIM", net.ihago.omega.api.socialmedia.SendOfficialIMReq.class, SendOfficialIMRsp.class, 21000));
        r0.put(BlankReq.class, new a("net.ihago.act.api.lowactive", "NewUserPath", "ReturnIMPage", BlankReq.class, BlankRsp.class, 21000));
        r0.put(SetMatchInviteSwitchReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "SetMatchInviteSwitch", SetMatchInviteSwitchReq.class, SetMatchInviteSwitchRes.class, 21000));
        r0.put(GetMyCreateActsReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetMyCreateActs", GetMyCreateActsReq.class, GetMyCreateActsRes.class, 21000));
    }

    private static void N() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetPaletteInfoReq.class, new a("net.ihago.money.api.dressup", "Dressup", "GetPaletteInfo", GetPaletteInfoReq.class, GetPaletteInfoRes.class, 21000));
        r0.put(SetTagBottomReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SetTagBottom", SetTagBottomReq.class, SetTagBottomRes.class, 21000));
        r0.put(GetKTVDraftListReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetKTVDraftList", GetKTVDraftListReq.class, GetKTVDraftListRes.class, 21000));
        r0.put(GetRecommendFilterConfReq.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetRecommendFilterConf", GetRecommendFilterConfReq.class, GetRecommendFilterConfRes.class, 21000));
        r0.put(GetChannelLimitInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetChannelLimitInfo", GetChannelLimitInfoReq.class, GetChannelLimitInfoRsp.class, 21000));
        r0.put(net.ihago.money.api.family.GetFamilyConfigReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyConfig", net.ihago.money.api.family.GetFamilyConfigReq.class, net.ihago.money.api.family.GetFamilyConfigRes.class, 21000));
        r0.put(SurrenderReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "Surrender", SurrenderReq.class, SurrenderRes.class, 21000));
        r0.put(GetPackInfoReq.class, new a("net.ihago.money.api.aipack", "CPack", "GetPackInfo", GetPackInfoReq.class, GetPackInfoRes.class, 21000));
        r0.put(CloseRoomCalculatorReq.class, new a("net.ihago.room.api.calculator", "Calculator", "CloseRoomCalculator", CloseRoomCalculatorReq.class, CloseRoomCalculatorRes.class, 21000));
        r0.put(ResetOpenRenewReq.class, new a("net.ihago.money.api.renew", "Renew", "ResetOpenRenew", ResetOpenRenewReq.class, ResetOpenRenewRes.class, 21000));
        r0.put(GetBuyHistoryReq.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetBuyHistory", GetBuyHistoryReq.class, GetBuyHistoryRes.class, 21000));
        r0.put(GetPostAutoLikeInfoReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "GetPostAutoLikeInfo", GetPostAutoLikeInfoReq.class, GetPostAutoLikeInfoRes.class, 21000));
        r0.put(NtAudioMatchReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "NtAudioMatch", NtAudioMatchReq.class, NtAudioMatchRes.class, 21000));
        r0.put(GetWeeklyPartyTimesReq.class, new a("net.ihago.money.api.familyparty", "FamilyParty", "GetWeeklyPartyTimes", GetWeeklyPartyTimesReq.class, GetWeeklyPartyTimesRes.class, 21000));
        r0.put(GetRanksGamesReq.class, new a("net.ihago.rec.srv.home", "Home", "GetRanksGames", GetRanksGamesReq.class, GetRanksGamesRes.class, 21000));
    }

    private static void N0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(AcceptFreeSitdownApplyReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AcceptFreeSitdownApply", AcceptFreeSitdownApplyReq.class, AcceptFreeSitdownApplyRes.class, 21000));
        r0.put(KaraokeTerminateSongReq.class, new a("net.ihago.ktv.api.biz", "Biz", "KaraokeTerminateSong", KaraokeTerminateSongReq.class, KaraokeTerminateSongRsp.class, 20000));
        r0.put(QueueJoinReq.class, new a("net.ihago.room.srv.micqueue", "Micqueue", "QueueJoin", QueueJoinReq.class, QueueJoinRes.class, 21000));
        r0.put(LiveRecoverReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "LiveRecover", LiveRecoverReq.class, LiveRecoverRes.class, 21000));
        r0.put(GetRankingReq.class, new a("net.ihago.ktv.api.search", "Search", "GetRanking", GetRankingReq.class, GetRankingRsp.class, 20000));
        r0.put(GetUinfoByVerReq.class, new a("net.ihago.uinfo.api.uinfo", "Uinfo", "GetUinfoByVer", GetUinfoByVerReq.class, GetUinfoByVerRes.class, 21000));
        r0.put(ShareGameVideoReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ShareGameVideo", ShareGameVideoReq.class, ShareGameVideoRes.class, 21000));
        r0.put(TestAwardTreasureReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TestAwardTreasure", TestAwardTreasureReq.class, TestAwardTreasureRsp.class, 20000));
        r0.put(GetWeekRankRewardConfsReq.class, new a("net.ihago.money.api.family", "Family", "GetWeekRankRewardConfs", GetWeekRankRewardConfsReq.class, GetWeekRankRewardConfsRes.class, 21000));
        r0.put(GetDailyScoreTaskInfoReq.class, new a("net.ihago.money.api.family", "DailyScoreTask", "GetDailyScoreTaskInfo", GetDailyScoreTaskInfoReq.class, GetDailyScoreTaskInfoRes.class, 21000));
        r0.put(ClickItemEntryReq.class, new a("net.ihago.money.api.itemguide", "Itemguide", "ClickItemEntry", ClickItemEntryReq.class, ClickItemEntryRes.class, 21000));
        r0.put(GetGameStatics4LudoisleReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameStatics4Ludoisle", GetGameStatics4LudoisleReq.class, GetGameStatics4LudoisleRes.class, 21000));
        r0.put(GetUserCpInfoReq.class, new a("net.ihago.money.api.couples", "Couples", "GetUserCpInfo", GetUserCpInfoReq.class, GetUserCpInfoRes.class, 21000));
    }

    private static void O() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetUserOptionReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "GetUserOption", GetUserOptionReq.class, GetUserOptionRes.class, 21000));
        r0.put(GetUserRechargeURLReq.class, new a("net.ihago.money.api.rechargepage", "Rechargepage", "GetUserRechargeURL", GetUserRechargeURLReq.class, GetUserRechargeURLRes.class, 21000));
        r0.put(GetCreateFamilyPermitReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetCreateFamilyPermit", GetCreateFamilyPermitReq.class, GetCreateFamilyPermitRes.class, 21000));
        r0.put(GetCInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetCInfo", GetCInfoReq.class, GetCInfoRes.class, 21000));
        r0.put(ImRecomReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "ImRecom", ImRecomReq.class, ImRecomRes.class, 21000));
        r0.put(RoomPluginStatusReq.class, new a("net.ihago.chatroom.srv.gameplugin", "Gameplugin", "RoomPluginStatus", RoomPluginStatusReq.class, RoomPluginStatusRes.class, 21000));
        r0.put(EnterReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "Enter", EnterReq.class, EnterRes.class, 21000));
        r0.put(GetNewPostsNoticeReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetNewPostsNotice", GetNewPostsNoticeReq.class, GetNewPostsNoticeRes.class, 21000));
        r0.put(PullNewFansAndFriendsReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullNewFansAndFriends", PullNewFansAndFriendsReq.class, PullNewFansAndFriendsRes.class, 21000));
        r0.put(ReportUserLoginReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "ReportUserLogin", ReportUserLoginReq.class, ReportUserLoginRsp.class, 20000));
        r0.put(AppReq.class, new a("net.ihago.google.api.conversion", "Conversion", "App", AppReq.class, AppResp.class, 21000));
        r0.put(GetActivityBannerInfoV2Req.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetActivityBannerInfoV2", GetActivityBannerInfoV2Req.class, GetActivityBannerInfoV2Rsp.class, 21000));
        r0.put(GetGameStaticsReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameStatics", GetGameStaticsReq.class, GetGameStaticsRes.class, 21000));
        r0.put(GetTabBannersForActivityReq.class, new a("net.ihago.money.api.appconfigcenter", "AdvertiseConfigService", "GetTabBannersForActivity", GetTabBannersForActivityReq.class, GetTabBannersForActivityRes.class, 21000));
        r0.put(GetHomePageV2Req.class, new a("net.ihago.rec.srv.home", "Home", "GetHomePageV2", GetHomePageV2Req.class, GetHomePageV2Res.class, 21000));
    }

    private static void O0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(CheckUserReq.class, new a("net.ihago.money.api.dressup", "Dressup", "CheckUser", CheckUserReq.class, CheckUserRes.class, 21000));
        r0.put(UpdateAvatarReq.class, new a("net.ihago.uinfo.api.uinfo", "Uinfo", "UpdateAvatar", UpdateAvatarReq.class, UpdateAvatarRes.class, 21000));
        r0.put(GetWinAwardsReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetWinAwards", GetWinAwardsReq.class, GetWinAwardsRes.class, 21000));
        r0.put(GetFamilyGrowUpInfoReq.class, new a("net.ihago.ymicro.srv.fmgrowup", "Fmgrowup", "GetFamilyGrowUpInfo", GetFamilyGrowUpInfoReq.class, GetFamilyGrowUpInfoRes.class, 21000));
        r0.put(PayJoinMicReq.class, new a("net.ihago.channel.srv.paidshow", "Paidshow", "PayJoinMic", PayJoinMicReq.class, PayJoinMicRes.class, 21000));
        r0.put(ChRecom4DeepLinkReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "ChRecom4DeepLink", ChRecom4DeepLinkReq.class, ChRecom4DeepLinkRes.class, 21000));
        r0.put(PullNoticeListReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullNoticeList", PullNoticeListReq.class, PullNoticeListRes.class, 20000));
        r0.put(BatchGetTPInfoReq.class, new a("net.ihago.base.api.thirdpartyuserprofile", "Thirdpartyuserprofile", "BatchGetTPInfo", BatchGetTPInfoReq.class, BatchGetTPInfoResp.class, 21000));
        r0.put(GetLabelsReq.class, new a("net.ihago.recommend.api.family", "RecFamily", "GetLabels", GetLabelsReq.class, GetLabelsRes.class, 21000));
        r0.put(GetMoveMemberChannelReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMoveMemberChannel", GetMoveMemberChannelReq.class, GetMoveMemberChannelRes.class, 21000));
    }

    private static void P() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetUserEasySwitchFaceGiftAndStatusReq.class, new a("net.ihago.room.srv.celebration", "Celebration", "GetUserEasySwitchFaceGiftAndStatus", GetUserEasySwitchFaceGiftAndStatusReq.class, GetUserEasySwitchFaceGiftAndStatusRes.class, 21000));
        r0.put(GetFirstRehargePacketInfoReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetFirstRehargePacketInfo", GetFirstRehargePacketInfoReq.class, GetFirstRehargePacketInfoRsp.class, 20000));
        r0.put(FreeSitdownApplyReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "FreeSitdownApply", FreeSitdownApplyReq.class, FreeSitdownApplyRes.class, 21000));
        r0.put(GetChannelLimitReq.class, new a("net.ihago.money.api.family", "Family", "GetChannelLimit", GetChannelLimitReq.class, GetChannelLimitRes.class, 21000));
        r0.put(RecGroup4GameFinishedReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "RecGroup4GameFinished", RecGroup4GameFinishedReq.class, RecGroup4GameFinishedRes.class, 21000));
        r0.put(TreasureUserCodeReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TreasureUserCode", TreasureUserCodeReq.class, TreasureUserCodeRsp.class, 20000));
        r0.put(SearchRoomUserReq.class, new a("net.ihago.base.srv.elastic", "Elastic", "SearchRoomUser", SearchRoomUserReq.class, SearchRoomUserRes.class, 21000));
        r0.put(GetGroupTabReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetGroupTab", GetGroupTabReq.class, GetGroupTabRes.class, 21000));
        r0.put(net.ihago.room.api.rrec.GetGroupTabReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetGroupTab", net.ihago.room.api.rrec.GetGroupTabReq.class, net.ihago.room.api.rrec.GetGroupTabRes.class, 21000));
        r0.put(GetResultsReq.class, new a("net.ihago.room.srv.micup", "MicUP", "GetResults", GetResultsReq.class, GetResultsRes.class, 21000));
        r0.put(GoodChRecomReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GoodChRecom", GoodChRecomReq.class, GoodChRecomRes.class, 21000));
        r0.put(KaraokeAddSongReq.class, new a("net.ihago.ktv.api.biz", "Biz", "KaraokeAddSong", KaraokeAddSongReq.class, KaraokeAddSongRsp.class, 20000));
        r0.put(SetGameMsgEntryReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetGameMsgEntry", SetGameMsgEntryReq.class, SetGameMsgEntryRes.class, 21000));
        r0.put(NewUgcTagAndPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "NewUgcTagAndPost", NewUgcTagAndPostReq.class, NewUgcTagAndPostRes.class, 21000));
    }

    private static void P0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetSuperiorGroupsReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetSuperiorGroups", GetSuperiorGroupsReq.class, GetSuperiorGroupsRes.class, 21000));
        r0.put(GetPartyRankReq.class, new a("net.ihago.money.api.charm", "Charm", "GetPartyRank", GetPartyRankReq.class, GetPartyRankRes.class, 21000));
        r0.put(BatchGetCurrentFriendSignReq.class, new a("net.ihago.ymicro.srv.cpadvanced", "Cpadvanced", "BatchGetCurrentFriendSign", BatchGetCurrentFriendSignReq.class, BatchGetCurrentFriendSignRes.class, 21000));
        r0.put(BatchGetUserTagsReq.class, new a("net.ihago.ymicro.api.hmtagmgr", "Hmtagmgr", "BatchGetUserTags", BatchGetUserTagsReq.class, BatchGetUserTagsRes.class, 21000));
        r0.put(RemoveChannelPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "RemoveChannelPost", RemoveChannelPostReq.class, RemoveChannelPostRes.class, 21000));
        r0.put(SetMicReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetMic", SetMicReq.class, SetMicRes.class, 21000));
        r0.put(GetMembersReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMembers", GetMembersReq.class, GetMembersRes.class, 21000));
        r0.put(net.ihago.money.api.family.GetMembersReq.class, new a("net.ihago.money.api.family", "Family", "GetMembers", net.ihago.money.api.family.GetMembersReq.class, net.ihago.money.api.family.GetMembersRes.class, 21000));
        r0.put(GetWearingFansGroupInfoReq.class, new a("net.ihago.money.api.fans", "Fans", "GetWearingFansGroupInfo", GetWearingFansGroupInfoReq.class, GetWearingFansGroupInfoRes.class, 21000));
        r0.put(GetChannelListAvatarsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetChannelListAvatars", GetChannelListAvatarsReq.class, GetChannelListAvatarsRes.class, 21000));
        r0.put(GetInshowInfosReq.class, new a("net.ihago.money.api.inshow", "Inshow", "GetInshowInfos", GetInshowInfosReq.class, GetInshowInfosRes.class, 21000));
        r0.put(AddTreasureTicketReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddTreasureTicket", AddTreasureTicketReq.class, AddTreasureTicketRsp.class, 20000));
        r0.put(GetTabFamilyReq.class, new a("net.ihago.recommend.api.family", "RecFamily", "GetTabFamily", GetTabFamilyReq.class, GetTabFamilyRes.class, 21000));
        r0.put(GetFleetInfoReq.class, new a("net.ihago.money.api.fleettask", "Fleettask", "GetFleetInfo", GetFleetInfoReq.class, GetFleetInfoRes.class, 21000));
    }

    private static void Q() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetBeanBubbleMallReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetBeanBubbleMall", GetBeanBubbleMallReq.class, GetBeanBubbleMallRsp.class, 20000));
        r0.put(GetFavorsReq.class, new a("net.ihago.im.srv.emoji", "Emoji", "GetFavors", GetFavorsReq.class, GetFavorsRes.class, 21000));
        r0.put(GetPartyRankAwardReq.class, new a("net.ihago.money.api.charm", "Charm", "GetPartyRankAward", GetPartyRankAwardReq.class, GetPartyRankAwardRes.class, 21000));
        r0.put(AddTreasureConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddTreasureConfig", AddTreasureConfigReq.class, AddTreasureConfigRsp.class, 20000));
        r0.put(AddFriendReq.class, new a("net.ihago.room.srv.follow", "FRelation", "AddFriend", AddFriendReq.class, AddFriendRes.class, 21000));
        r0.put(GetRedeemCodeInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetRedeemCodeInfo", GetRedeemCodeInfoReq.class, GetRedeemCodeInfoRsp.class, 20000));
        r0.put(TryGetSystemAwardReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TryGetSystemAward", TryGetSystemAwardReq.class, TryGetSystemAwardRsp.class, 20000));
        r0.put(GetWeMeetCityReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetWeMeetCity", GetWeMeetCityReq.class, GetWeMeetCityRes.class, 21000));
        r0.put(GetUserUgcTagReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetUserUgcTag", GetUserUgcTagReq.class, GetUserUgcTagRes.class, 21000));
        r0.put(InviteJoinMicReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "InviteJoinMic", InviteJoinMicReq.class, InviteJoinMicRes.class, 21000));
        r0.put(RecomUser4IMBottonReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "RecomUser4IMBotton", RecomUser4IMBottonReq.class, RecomUser4IMBottonRes.class, 21000));
        r0.put(SetFreeSeatCountReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetFreeSeatCount", SetFreeSeatCountReq.class, SetFreeSeatCountRes.class, 21000));
        r0.put(MallBatchSendIMMsgReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "MallBatchSendIMMsg", MallBatchSendIMMsgReq.class, MallBatchSendIMMsgRsp.class, 20000));
    }

    private static void Q0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetPriceListReq.class, new a("net.ihago.money.api.couples", "Couples", "GetPriceList", GetPriceListReq.class, GetPriceListRes.class, 21000));
        r0.put(GetFamilyBaseInfosReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyBaseInfos", GetFamilyBaseInfosReq.class, GetFamilyBaseInfosRes.class, 21000));
        r0.put(GetAwardUserRep.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetAwardUserInfo", GetAwardUserRep.class, GetAwardUserRsp.class, 20000));
        r0.put(GetAnchorQueueReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "GetAnchorQueue", GetAnchorQueueReq.class, GetAnchorQueueRes.class, 21000));
        r0.put(BatchGetRoomCurrentActReq.class, new a("net.ihago.channel.srv.callact", "Callact", "BatchGetRoomCurrentAct", BatchGetRoomCurrentActReq.class, BatchGetRoomCurrentActRes.class, 21000));
        r0.put(GetTodayRoomDataReq.class, new a("net.ihago.money.api.anchorlevel", "RoomData", "GetTodayRoomData", GetTodayRoomDataReq.class, GetTodayRoomDataRes.class, 21000));
        r0.put(CancleChallengeReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "CancleChallenge", CancleChallengeReq.class, CancleChallengeRes.class, 21000));
        r0.put(BatchSyncCommodityTabReq.class, new a("net.ihago.money.api.globalmetadata", "CommodityTabApi", "BatchSyncCommodityTab", BatchSyncCommodityTabReq.class, BatchSyncCommodityTabRes.class, 21000));
        r0.put(GetAdsfreeReq.class, new a("net.matrix.money.api.adsfree", "Adsfree", "GetAdsfree", GetAdsfreeReq.class, GetAdsfreeRes.class, 21000));
        r0.put(CancelInviteReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "CancelInvite", CancelInviteReq.class, CancelInviteRes.class, 21000));
        r0.put(net.ihago.show.api.pk.CancelInviteReq.class, new a("net.ihago.show.api.pk", "Pk", "CancelInvite", net.ihago.show.api.pk.CancelInviteReq.class, net.ihago.show.api.pk.CancelInviteRes.class, 21000));
        r0.put(BatchGetUserCoinInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "BatchGetUserCoinInfo", BatchGetUserCoinInfoReq.class, BatchGetUserCoinInfoRsp.class, 20000));
    }

    private static void R() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ForceRestartCalculatorReq.class, new a("net.ihago.room.api.calculator", "Calculator", "ForceRestartRoomCalculator", ForceRestartCalculatorReq.class, ForceRestartCalculatorRes.class, 21000));
        r0.put(AddThemeCntReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "AddThemeCnt", AddThemeCntReq.class, AddThemeCntRes.class, 21000));
        r0.put(CloseThemeReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "CloseTheme", CloseThemeReq.class, CloseThemeRes.class, 21000));
        r0.put(GetUserCoinInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetUserCoinInfo", GetUserCoinInfoReq.class, GetUserCoinInfoRsp.class, 20000));
        r0.put(RelateChannelReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "RelateChannel", RelateChannelReq.class, RelateChannelRes.class, 21000));
        r0.put(PullTagBoardReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "PullTagBoard", PullTagBoardReq.class, PullTagBoardRes.class, 21000));
        r0.put(ReportVideoStatusReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ReportVideoStatus", ReportVideoStatusReq.class, ReportVideoStatusRes.class, 21000));
    }

    private static void R0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetFirstPageRankListsReq.class, new a("net.ihago.recommend.api.discovery", "Discovery", "GetFirstPageRankLists", GetFirstPageRankListsReq.class, GetFirstPageRankListsRes.class, 21000));
        r0.put(GetInshowConfsReq.class, new a("net.ihago.money.api.inshow", "Inshow", "GetInshowConfs", GetInshowConfsReq.class, GetInshowConfsRes.class, 21000));
        r0.put(GetTabListReq.class, new a("net.ihago.room.api.bigemoji", "BigEmoji", "GetTabList", GetTabListReq.class, GetTabListRes.class, 21000));
        r0.put(GetScreenCaptureLimitReq.class, new a("net.ihago.channel.srv.edge", "Edge", "GetScreenCaptureLimit", GetScreenCaptureLimitReq.class, GetScreenCaptureLimitRes.class, 21000));
        r0.put(GetBigEmojiGoodListReq.class, new a("net.ihago.money.api.privilegemall", "PrivilegeMall", "GetBigEmojiGoodList", GetBigEmojiGoodListReq.class, GetBigEmojiGoodListRes.class, 21000));
        r0.put(GetPacketInfoReq.class, new a("net.ihago.money.api.redpacket", "Redpacket", "GetPacketInfo", GetPacketInfoReq.class, GetPacketInfoRes.class, 21000));
        r0.put(GetRoomInfoReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "GetRoomInfo", GetRoomInfoReq.class, GetRoomInfoRes.class, 21000));
        r0.put(GetConfigReq.class, new a("net.ihago.room.srv.makefriend", "Friend", "GetConfig", GetConfigReq.class, GetConfigRes.class, 21000));
        r0.put(GetFamilyProfile4AppReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyProfile4App", GetFamilyProfile4AppReq.class, GetFamilyProfile4AppRes.class, 21000));
        r0.put(IsTodaySignInReq.class, new a("net.ihago.money.api.family", "DailyScoreTask", "IsTodaySignIn", IsTodaySignInReq.class, IsTodaySignInRes.class, 21000));
        r0.put(BossGetActivityReq.class, new a("net.ihago.room.srv.navigationbar", "Navigationbar", "BossGetActivity", BossGetActivityReq.class, BossGetActivityRes.class, 21000));
        r0.put(EmptyReq.class, new a("net.ihago.money.api.family", "Coffers", "GetConf", EmptyReq.class, GetConfRsp.class, 21000));
        r0.put(GetGameConveneStatusReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetGameConveneStatus", GetGameConveneStatusReq.class, GetGameConveneStatusRes.class, 21000));
        r0.put(GetRoundInfoReq.class, new a("net.ihago.room.srv.makefriend", "Friend", "GetRoundInfo", GetRoundInfoReq.class, GetRoundInfoRes.class, 21000));
        r0.put(GetInfoByFidReq.class, new a("net.ihago.money.api.family", "Coffers", "GetInfoByFid", GetInfoByFidReq.class, GetInfoByFidRsp.class, 21000));
        r0.put(GetFlyQuickEntryInfoReq.class, new a("net.ihago.money.api.interact", "Interact", "GetFlyQuickEntryInfo", GetFlyQuickEntryInfoReq.class, GetFlyQuickEntryInfoRes.class, 21000));
    }

    private static void S() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(BatchGetRecentlyPlayedReq.class, new a("net.ihago.game.srv.gameinfo", "GameInfo", "BatchGetRecentlyPlayed", BatchGetRecentlyPlayedReq.class, BatchGetRecentlyPlayedRes.class, 21000));
        r0.put(UpdateMallInfoConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "UpdateMallInfoConfig", UpdateMallInfoConfigReq.class, UpdateMallInfoConfigRsp.class, 20000));
        r0.put(GetEntryInfoReq.class, new a("net.ihago.money.api.familymall", "Familymall", "GetEntryInfo", GetEntryInfoReq.class, GetEntryInfoRes.class, 21000));
        r0.put(CheckUserThemeRightReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "CheckUserThemeRight", CheckUserThemeRightReq.class, CheckUserThemeRightRes.class, 21000));
        r0.put(OpenThemeReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "OpenTheme", OpenThemeReq.class, OpenThemeRes.class, 21000));
        r0.put(RandomGetOnlineUserReq.class, new a("net.ihago.online.srv.online", "Online", "RandomGetOnlineUser", RandomGetOnlineUserReq.class, RandomGetOnlineUserRes.class, 20000));
        r0.put(GetMsgUnreadReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMsgUnread", GetMsgUnreadReq.class, GetMsgUnreadRes.class, 21000));
        r0.put(ChatRoomGameStatusInfoReq.class, new a("net.ihago.chatroom.srv.gameplugin", "Gameplugin", "ChatRoomGameStatusInfo", ChatRoomGameStatusInfoReq.class, ChatRoomGameStatusInfoRes.class, 21000));
        r0.put(GetHomePageHotPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetHomePageHotPost", GetHomePageHotPostReq.class, GetHomePageHotPostRes.class, 21000));
        r0.put(RecordActChannelReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "RecordActChannel", RecordActChannelReq.class, RecordActChannelRes.class, 21000));
        r0.put(AddMoreCoinReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddMoreCoin", AddMoreCoinReq.class, AddMoreCoinRsp.class, 20000));
        r0.put(GetMemberWelcomeTextReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMemberWelcomeText", GetMemberWelcomeTextReq.class, GetMemberWelcomeTextRes.class, 21000));
    }

    private static void S0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetCharmPropRankReq.class, new a("net.ihago.money.api.charm", "Charm", "GetCharmPropRank", GetCharmPropRankReq.class, GetCharmPropRankRes.class, 21000));
        r0.put(JoinReq.class, new a("net.ihago.channel.srv.innerpk", "Innerpk", "Join", JoinReq.class, JoinRes.class, 21000));
        r0.put(net.ihago.channel.srv.roompk.JoinReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "Join", net.ihago.channel.srv.roompk.JoinReq.class, net.ihago.channel.srv.roompk.JoinRes.class, 21000));
        r0.put(net.ihago.money.api.spinach.JoinReq.class, new a("net.ihago.money.api.spinach", "Spinach", "Join", net.ihago.money.api.spinach.JoinReq.class, net.ihago.money.api.spinach.JoinRes.class, 21000));
        r0.put(GetActivityConfigByIDReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetActivityConfigByID", GetActivityConfigByIDReq.class, GetActivityConfigByIDRsp.class, 20000));
        r0.put(GetLatestNewsReq.class, new a("net.ihago.money.api.family", "Family", "GetLatestNews", GetLatestNewsReq.class, GetLatestNewsRes.class, 21000));
        r0.put(DelDeliveredChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "DelDeliveredChannels", DelDeliveredChannelsReq.class, DelDeliveredChannelsRes.class, 21000));
        r0.put(CheckUseCimRequest.class, new a("net.ihago.im.api.imcheck", "ImCheck", "CheckUseCim", CheckUseCimRequest.class, CheckUseCimResponse.class, 20000));
        r0.put(GetGangUpHallChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetGangUpHallChannels", GetGangUpHallChannelsReq.class, GetGangUpHallChannelsRes.class, 21000));
        r0.put(GetCpStatusReq.class, new a("net.ihago.money.api.couples", "Couples", "GetCpStatus", GetCpStatusReq.class, GetCpStatusRes.class, 21000));
        r0.put(CreateCommodityTabReq.class, new a("net.ihago.money.api.globalmetadata", "CommodityTabApi", "CreateCommodityTab", CreateCommodityTabReq.class, CreateCommodityTabRes.class, 21000));
        r0.put(PullReccUsersReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "PullReccUsers", PullReccUsersReq.class, PullReccUsersRes.class, 21000));
        r0.put(ModifyReq.class, new a("net.ihago.channel.srv.callact", "Callact", "Modify", ModifyReq.class, ModifyRes.class, 21000));
        r0.put(net.ihago.channel.srv.mgr.ModifyReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "Modify", net.ihago.channel.srv.mgr.ModifyReq.class, net.ihago.channel.srv.mgr.ModifyRes.class, 21000));
    }

    private static void T() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SetOtherSideMediaStatusReq.class, new a("net.ihago.show.api.pk", "Pk", "SetOtherSideMediaStatus", SetOtherSideMediaStatusReq.class, SetOtherSideMediaStatusRes.class, 21000));
        r0.put(GetHotGamesReq.class, new a("net.ihago.game.srv.gameinfo", "GameInfo", "GetHotGames", GetHotGamesReq.class, GetHotGamesRes.class, 21000));
        r0.put(QuickSwitchInnerRoomReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "QuickSwitchInnerRoom", QuickSwitchInnerRoomReq.class, QuickSwitchInnerRoomRes.class, 21000));
        r0.put(GetNTRoomsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetNTRooms", GetNTRoomsReq.class, GetNTRoomsRes.class, 21000));
        r0.put(AIVerifierCallBackReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "AIVerifierCallBack", AIVerifierCallBackReq.class, AIVerifierCallBackRes.class, 21000));
        r0.put(GetUserSplashListReq.class, new a("net.ihago.base.srv.splash", "Splash", "GetUserSplashList", GetUserSplashListReq.class, GetUserSplashListRes.class, 21000));
        r0.put(GetCharmConfigReq.class, new a("net.ihago.money.api.charm", "Charm", "GetCharmConfig", GetCharmConfigReq.class, GetCharmConfigRes.class, 21000));
        r0.put(ListUserBagReq.class, new a("net.ihago.money.api.dressup", "Dressup", "ListUserBag", ListUserBagReq.class, ListUserBagRes.class, 21000));
        r0.put(DirectlySearchReq.class, new a("net.ihago.ktv.api.search", "Search", "DirectlySearch", DirectlySearchReq.class, DirectlySearchRsp.class, 20000));
        r0.put(GetAllMonthRanksReq.class, new a("net.ihago.money.api.family", "Family", "GetAllMonthRanks", GetAllMonthRanksReq.class, GetAllMonthRanksRes.class, 21000));
        r0.put(GetTopCommentsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTopComments", GetTopCommentsReq.class, GetTopCommentsRes.class, 21000));
        r0.put(net.ihago.bbs.srv.mgr.GetConfigReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetConfig", net.ihago.bbs.srv.mgr.GetConfigReq.class, net.ihago.bbs.srv.mgr.GetConfigRes.class, 21000));
    }

    private static void T0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ResetRoomCalculatorReq.class, new a("net.ihago.room.api.calculator", "Calculator", "ResetRoomCalculator", ResetRoomCalculatorReq.class, ResetRoomCalculatorRes.class, 21000));
        r0.put(AddRobotReq.class, new a("net.ihago.channel.srv.robot", "Robot", "AddRobot", AddRobotReq.class, AddRobotRes.class, 21000));
        r0.put(GetDisbandInfoReq.class, new a("net.ihago.money.api.family", "FamilyDisband", "GetDisbandInfo", GetDisbandInfoReq.class, GetDisbandInfoRes.class, 21000));
        r0.put(RemoveQueueTagReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "RemoveQueueTag", RemoveQueueTagReq.class, RemoveQueueTagRes.class, 21000));
        r0.put(SendAmongUsInviteMsgReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SendAmongUsInviteMsg", SendAmongUsInviteMsgReq.class, SendAmongUsInviteMsgRes.class, 21000));
        r0.put(PkExplainReq.class, new a("net.ihago.money.api.pksys", "Pksys", "PkExplain", PkExplainReq.class, PkExplainRes.class, 21000));
        r0.put(MgrEditCardReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "MgrEditCard", MgrEditCardReq.class, MgrEditCardRes.class, 21000));
        r0.put(GetUserNobleReq.class, new a("net.ihago.money.api.noble", "Noble", "GetUserNoble", GetUserNobleReq.class, GetUserNobleRes.class, 21000));
        r0.put(GetTopFamiliesReq.class, new a("net.ihago.money.api.family", "Family", "GetTopFamilies", GetTopFamiliesReq.class, GetTopFamiliesRes.class, 21000));
        r0.put(GetChannelBlackListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetChannelBlackList", GetChannelBlackListReq.class, GetChannelBlackListRes.class, 21000));
        r0.put(GetTabsReq.class, new a("net.ihago.money.api.dressup", "Dressup", "GetTabs", GetTabsReq.class, GetTabsRes.class, 21000));
        r0.put(GetGameStatusFromChannelReq.class, new a("net.ihago.game.srv.result", "GameResult", "GetGameStatusFromChannel", GetGameStatusFromChannelReq.class, GetGameStatusFromChannelReqRes.class, 21000));
        r0.put(BatchGetRecFamilyReq.class, new a("net.ihago.money.api.family", "Family", "BatchGetRecFamily", BatchGetRecFamilyReq.class, BatchGetRecFamilyRes.class, 21000));
    }

    private static void U() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(net.ihago.channel.srv.callact.GetConfigReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetConfig", net.ihago.channel.srv.callact.GetConfigReq.class, net.ihago.channel.srv.callact.GetConfigRes.class, 21000));
        r0.put(net.ihago.channel.srv.csearch.GetConfigReq.class, new a("net.ihago.channel.srv.csearch", "Csearch", "GetConfig", net.ihago.channel.srv.csearch.GetConfigReq.class, net.ihago.channel.srv.csearch.GetConfigRes.class, 21000));
        r0.put(net.ihago.channel.srv.innerpk.GetConfigReq.class, new a("net.ihago.channel.srv.innerpk", "Innerpk", "GetConfig", net.ihago.channel.srv.innerpk.GetConfigReq.class, net.ihago.channel.srv.innerpk.GetConfigRes.class, 21000));
        r0.put(net.ihago.channel.srv.paidshow.GetConfigReq.class, new a("net.ihago.channel.srv.paidshow", "Paidshow", "GetConfig", net.ihago.channel.srv.paidshow.GetConfigReq.class, net.ihago.channel.srv.paidshow.GetConfigRes.class, 21000));
        r0.put(net.ihago.channel.srv.robot.GetConfigReq.class, new a("net.ihago.channel.srv.robot", "Robot", "GetConfig", net.ihago.channel.srv.robot.GetConfigReq.class, net.ihago.channel.srv.robot.GetConfigRes.class, 21000));
        r0.put(net.ihago.channel.srv.roompk.GetConfigReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "GetConfig", net.ihago.channel.srv.roompk.GetConfigReq.class, net.ihago.channel.srv.roompk.GetConfigRes.class, 21000));
        r0.put(net.ihago.game.api.lianyunshare.GetConfigReq.class, new a("net.ihago.game.api.lianyunshare", "LianyunShareApi", "GetConfig", net.ihago.game.api.lianyunshare.GetConfigReq.class, net.ihago.game.api.lianyunshare.GetConfigRes.class, 21000));
        r0.put(net.ihago.ktv.api.biz.GetConfigReq.class, new a("net.ihago.ktv.api.biz", "Biz", "GetConfig", net.ihago.ktv.api.biz.GetConfigReq.class, net.ihago.ktv.api.biz.GetConfigRes.class, 21000));
        r0.put(net.ihago.money.api.adsleaderboard.GetConfigReq.class, new a("net.ihago.money.api.adsleaderboard", "Adsleaderboard", "GetConfig", net.ihago.money.api.adsleaderboard.GetConfigReq.class, net.ihago.money.api.adsleaderboard.GetConfigRes.class, 21000));
        r0.put(net.ihago.money.api.aipack.GetConfigReq.class, new a("net.ihago.money.api.aipack", "Aipack", "GetConfig", net.ihago.money.api.aipack.GetConfigReq.class, net.ihago.money.api.aipack.GetConfigRes.class, 21000));
        r0.put(net.ihago.money.api.busitask.GetConfigReq.class, new a("net.ihago.money.api.busitask", "Busitask", "GetConfig", net.ihago.money.api.busitask.GetConfigReq.class, net.ihago.money.api.busitask.GetConfigRes.class, 21000));
        r0.put(net.ihago.money.api.dressup.GetConfigReq.class, new a("net.ihago.money.api.dressup", "Dressup", "GetConfig", net.ihago.money.api.dressup.GetConfigReq.class, net.ihago.money.api.dressup.GetConfigRes.class, 21000));
        r0.put(net.ihago.money.api.floatingwindow.GetConfigReq.class, new a("net.ihago.money.api.floatingwindow", "FloatingWindow", "GetConfig", net.ihago.money.api.floatingwindow.GetConfigReq.class, net.ihago.money.api.floatingwindow.GetConfigRes.class, 21000));
    }

    private static void U0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetCharmRankReq.class, new a("net.ihago.money.api.charm", "Charm", "GetCharmRank", GetCharmRankReq.class, GetCharmRankRes.class, 21000));
        r0.put(RemWishItemsReq.class, new a("net.ihago.money.api.dressup", "Dressup", "RemWishItems", RemWishItemsReq.class, RemWishItemsRes.class, 21000));
        r0.put(IsMplValidReq.class, new a("net.ihago.activity.srv.mpl", "MPL", "IsMplValid", IsMplValidReq.class, IsMplValidRes.class, 21000));
        r0.put(ProcessNoticeReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ProcessNotice", ProcessNoticeReq.class, ProcessNoticeRes.class, 21000));
        r0.put(GetNearbyRoomListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetNearbyRoomList", GetNearbyRoomListReq.class, GetNearbyRoomListResp.class, 21000));
        r0.put(BlobInfoFromURLReq.class, new a("net.ihago.oss.api.upload", "Upload", "BlobInfoFromURL", BlobInfoFromURLReq.class, BlobInfoFromURLRsp.class, 21000));
        r0.put(GetMicThunderReq.class, new a("net.ihago.money.api.throwthunder", "Throwthunder", "GetMicThunder", GetMicThunderReq.class, GetMicThunderRes.class, 21000));
        r0.put(CancelInvitationReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "CancelInvitation", CancelInvitationReq.class, CancelInvitationRes.class, 21000));
        r0.put(ChangeSeatReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ChangeSeat", ChangeSeatReq.class, ChangeSeatRes.class, 21000));
        r0.put(EndGameReq.class, new a("net.ihago.money.api.throwthunder", "Throwthunder", "EndGame", EndGameReq.class, EndGameRes.class, 21000));
        r0.put(GetMemberLvInfoReq.class, new a("net.ihago.money.api.family", "Family", "GetMemberLvInfo", GetMemberLvInfoReq.class, GetMemberLvInfoRes.class, 21000));
        r0.put(DeletePriceInfoReq.class, new a("net.ihago.money.api.couples", "Couples", "DeletePriceInfo", DeletePriceInfoReq.class, DeletePriceInfoRes.class, 21000));
    }

    private static void V() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(net.ihago.money.api.giftwish.GetConfigReq.class, new a("net.ihago.money.api.giftwish", "Giftwish", "GetConfig", net.ihago.money.api.giftwish.GetConfigReq.class, net.ihago.money.api.giftwish.GetConfigRes.class, 21000));
        r0.put(net.ihago.money.api.partylive.GetConfigReq.class, new a("net.ihago.money.api.partylive", "Partylive", "GetConfig", net.ihago.money.api.partylive.GetConfigReq.class, net.ihago.money.api.partylive.GetConfigRes.class, 21000));
        r0.put(net.ihago.money.api.renew.GetConfigReq.class, new a("net.ihago.money.api.renew", "Renew", "GetConfig", net.ihago.money.api.renew.GetConfigReq.class, net.ihago.money.api.renew.GetConfigRes.class, 21000));
        r0.put(net.ihago.money.api.starry.GetConfigReq.class, new a("net.ihago.money.api.starry", "Starry", "GetConfig", net.ihago.money.api.starry.GetConfigReq.class, net.ihago.money.api.starry.GetConfigRes.class, 21000));
        r0.put(net.ihago.money.api.vote.GetConfigReq.class, new a("net.ihago.money.api.vote", "Vote", "GetConfig", net.ihago.money.api.vote.GetConfigReq.class, net.ihago.money.api.vote.GetConfigRes.class, 21000));
        r0.put(net.ihago.recommend.api.discovery.GetConfigReq.class, new a("net.ihago.recommend.api.discovery", "Discovery", "GetConfig", net.ihago.recommend.api.discovery.GetConfigReq.class, net.ihago.recommend.api.discovery.GetConfigRes.class, 21000));
        r0.put(net.ihago.share.api.promoter.GetConfigReq.class, new a("net.ihago.share.api.promoter", "Promoter", "GetConfig", net.ihago.share.api.promoter.GetConfigReq.class, net.ihago.share.api.promoter.GetConfigRes.class, 21000));
        r0.put(UpdateCommodityTabReq.class, new a("net.ihago.money.api.globalmetadata", "CommodityTabApi", "UpdateCommodityTab", UpdateCommodityTabReq.class, UpdateCommodityTabRes.class, 21000));
        r0.put(AddOfflineCoinsReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddOfflineCoins", AddOfflineCoinsReq.class, AddOfflineCoinsRsp.class, 20000));
        r0.put(GetAllChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetAllChannels", GetAllChannelsReq.class, GetAllChannelsRes.class, 20000));
        r0.put(GetPunishTypeTextReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetPunishTypeText", GetPunishTypeTextReq.class, GetPunishTypeTextRes.class, 21000));
        r0.put(GetWearingInshowReq.class, new a("net.ihago.money.api.inshow", "Inshow", "GetWearingInshow", GetWearingInshowReq.class, GetWearingInshowRes.class, 21000));
    }

    private static void V0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetTopConfReq.class, new a("net.ihago.money.api.contribrank", "ContribRank", "GetTopConf", GetTopConfReq.class, GetTopConfRes.class, 21000));
        r0.put(GetPreLoadGameReq.class, new a("net.ihago.rec.srv.home", "Home", "GetPreLoadGame", GetPreLoadGameReq.class, GetPreLoadGameRes.class, 21000));
        r0.put(ClaimFreeGiftReq.class, new a("net.ihago.money.api.touchbubble", "TouchBubble", "ClaimFreeGift", ClaimFreeGiftReq.class, ClaimFreeGiftRes.class, 21000));
        r0.put(GetRecommendListRequest.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetRecommendList", GetRecommendListRequest.class, GetRecommendListResponse.class, 21000));
        r0.put(GetCommonFollowListReq.class, new a("net.ihago.room.srv.follow", "Follow", "GetCommonFollowList", GetCommonFollowListReq.class, GetCommonFollowListRes.class, 21000));
        r0.put(GetOtherMediaStatusReq.class, new a("net.ihago.show.api.pk", "Pk", "GetOtherMediaStatus", GetOtherMediaStatusReq.class, GetOtherMediaStatusRes.class, 21000));
        r0.put(DeleteCommodityTabReq.class, new a("net.ihago.money.api.globalmetadata", "CommodityTabApi", "DeleteCommodityTab", DeleteCommodityTabReq.class, DeleteCommodityTabRes.class, 21000));
        r0.put(BannedReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "Banned", BannedReq.class, BannedRes.class, 21000));
        r0.put(BatchGetRoomFrameReq.class, new a("net.ihago.money.api.privilege", "RoomFrame", "BatchGetRoomFrame", BatchGetRoomFrameReq.class, BatchGetRoomFrameRes.class, 21000));
        r0.put(GetHomePageReq.class, new a("net.ihago.channel.srv.edge", "HighPotential", "GetHomePage", GetHomePageReq.class, GetHomePageRes.class, 21000));
        r0.put(net.ihago.rec.srv.home.GetHomePageReq.class, new a("net.ihago.rec.srv.home", "Home", "GetHomePage", net.ihago.rec.srv.home.GetHomePageReq.class, net.ihago.rec.srv.home.GetHomePageRes.class, 21000));
        r0.put(GetEntranceRoomListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetEntranceRoomList", GetEntranceRoomListReq.class, GetEntranceRoomListRes.class, 21000));
        r0.put(GetAllCategoryChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetAllCategoryChannels", GetAllCategoryChannelsReq.class, GetAllCategoryChannelsRes.class, 21000));
    }

    private static void W() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(CloseGameReq.class, new a("net.ihago.money.api.hitbymouth", "Hitbymouth", "CloseGame", CloseGameReq.class, CloseGameRes.class, 21000));
        r0.put(net.ihago.ymicro.srv.cloudgaming.CloseGameReq.class, new a("net.ihago.ymicro.srv.cloudgaming", "Cloudgaming", "CloseGame", net.ihago.ymicro.srv.cloudgaming.CloseGameReq.class, net.ihago.ymicro.srv.cloudgaming.CloseGameRes.class, 21000));
        r0.put(BuyCustomizedBackgroundPackageReq.class, new a("net.ihago.room.srv.celebration", "Celebration", "BuyCustomizedBackgroundPackage", BuyCustomizedBackgroundPackageReq.class, BuyCustomizedBackgroundPackageRes.class, 21000));
        r0.put(GetEnterRankInfoReq.class, new a("net.ihago.money.api.charm", "Charm", "GetEnterRankInfo", GetEnterRankInfoReq.class, GetEnterRankInfoRes.class, 21000));
        r0.put(CheckIsTagReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "CheckIsTag", CheckIsTagReq.class, CheckIsTagRes.class, 21000));
        r0.put(GetUpgradeRewardReq.class, new a("net.ihago.money.api.family", "Family", "GetUpgradeReward", GetUpgradeRewardReq.class, GetUpgradeRewardRes.class, 21000));
        r0.put(GetPlayBgMusicConfigReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetPlayBgMusicConfig", GetPlayBgMusicConfigReq.class, GetPlayBgMusicConfigRes.class, 21000));
        r0.put(RejectJoinMicReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "RejectJoinMic", RejectJoinMicReq.class, RejectJoinMicRes.class, 21000));
        r0.put(CheckADEmojiPermissionReq.class, new a("net.matrix.money.api.adreward", "Adreward", "CheckADEmojiPermission", CheckADEmojiPermissionReq.class, CheckADEmojiPermissionRes.class, 21000));
        r0.put(KickOffAnchorQueueReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "KickOffAnchorQueue", KickOffAnchorQueueReq.class, KickOffAnchorQueueRes.class, 21000));
        r0.put(GetKTVRoomListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetKTVRoomList", GetKTVRoomListReq.class, GetKTVRoomListResp.class, 21000));
        r0.put(GetScheduleReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "GetSchedule", GetScheduleReq.class, GetScheduleRes.class, 21000));
        r0.put(AwardWinnerInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AwardWinnerInfo", AwardWinnerInfoReq.class, AwardWinnerInfoRsp.class, 20000));
        r0.put(GetUserJoinedReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetUserJoined", GetUserJoinedReq.class, GetUserJoinedRes.class, 21000));
        r0.put(GetUserAIDetailReq.class, new a("net.ihago.money.api.aipack", "Aipack", "GetUserAIDetail", GetUserAIDetailReq.class, GetUserAIDetailRes.class, 21000));
    }

    private static void W0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetGameTabsReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameTabs", GetGameTabsReq.class, GetGameTabsRes.class, 21000));
        r0.put(TreasureCodeReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TreasureCode", TreasureCodeReq.class, TreasureCodeRsp.class, 20000));
        r0.put(ListAllLocationIdsReq.class, new a("net.matrix.advert.api.mgr", "Mgr", "ListAllLocationIds", ListAllLocationIdsReq.class, ListAllLocationIdsRes.class, 21000));
        r0.put(ReportChannelRealTimeInfoReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "ReportChannelRealTimeInfo", ReportChannelRealTimeInfoReq.class, ReportChannelRealTimeInfoRes.class, 21000));
        r0.put(GetUserPlayedTagsReq.class, new a("net.ihago.game.srv.result", "GameResult", "GetUserPlayedTags", GetUserPlayedTagsReq.class, GetUserPlayedTagsRes.class, 21000));
        r0.put(GetBuyRecordsReq.class, new a("net.ihago.money.api.diyshirt", "Diyshirt", "GetBuyRecords", GetBuyRecordsReq.class, GetBuyRecordsRes.class, 21000));
        r0.put(GetDressUp3DRoomListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetDressUp3DRoomList", GetDressUp3DRoomListReq.class, GetDressUp3DRoomListRes.class, 21000));
        r0.put(UpdateBGMReportReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "UpdateBGMReport", UpdateBGMReportReq.class, UpdateBGMReportRes.class, 21000));
        r0.put(GetMediaTokenReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMediaToken", GetMediaTokenReq.class, GetMediaTokenRes.class, 21000));
        r0.put(AddBBSBeautyUserReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "AddBBSBeautyUser", AddBBSBeautyUserReq.class, AddBBSBeautyUserRes.class, 21000));
        r0.put(GetAddFriendsEntryReq.class, new a("net.ihago.omega.api.socialmedia", "SocialMedia", "GetAddFriendsEntry", GetAddFriendsEntryReq.class, GetAddFriendsEntryRsp.class, 21000));
        r0.put(InviteReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "Invite", InviteReq.class, InviteRes.class, 21000));
        r0.put(net.ihago.room.srv.follow.InviteReq.class, new a("net.ihago.room.srv.follow", "FRelation", "Invite", net.ihago.room.srv.follow.InviteReq.class, net.ihago.room.srv.follow.InviteRes.class, 21000));
    }

    private static void X() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetFriendStatusReq.class, new a("net.ihago.rec.srv.home", "Home", "GetFriendStatus", GetFriendStatusReq.class, GetFriendStatusRes.class, 21000));
        r0.put(MgrGetGiftReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "MgrGetGift", MgrGetGiftReq.class, MgrGetGiftRes.class, 21000));
        r0.put(GetGameConveneConfigReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "GetGameConveneConfig", GetGameConveneConfigReq.class, GetGameConveneConfigRes.class, 21000));
        r0.put(GetPeopleReq.class, new a("net.ihago.room.api.rrec", "Meetup", "GetPeople", GetPeopleReq.class, GetPeopleRes.class, 21000));
        r0.put(ZhenYiYueReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ZhenYiYue", ZhenYiYueReq.class, ZhenYiYueRes.class, 21000));
        r0.put(AddMallInfoConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddMallInfoConfig", AddMallInfoConfigReq.class, AddMallInfoConfigRsp.class, 20000));
        r0.put(GetUinfoByVidVerReq.class, new a("net.ihago.uinfo.api.uinfo", "Uinfo", "GetUinfoByVidVer", GetUinfoByVidVerReq.class, GetUinfoByVidVerRes.class, 21000));
        r0.put(GetTaskInfoReq.class, new a("net.ihago.money.api.starry", "Starry", "GetTaskInfo", GetTaskInfoReq.class, GetTaskInfoRes.class, 21000));
        r0.put(NewRoundReq.class, new a("net.ihago.room.srv.makefriend", "Friend", "NewRound", NewRoundReq.class, NewRoundRes.class, 21000));
        r0.put(ListHomePagePostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ListHomePagePost", ListHomePagePostReq.class, ListHomePagePostRes.class, 21000));
    }

    private static void X0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(AcceptJoinMicReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AcceptJoinMic", AcceptJoinMicReq.class, AcceptJoinMicRes.class, 21000));
        r0.put(GetRoomEasyAtmosphereGiftReq.class, new a("net.ihago.room.srv.celebration", "Celebration", "GetRoomEasyAtmosphereGift", GetRoomEasyAtmosphereGiftReq.class, GetRoomEasyAtmosphereGiftRes.class, 21000));
        r0.put(GetRecomRoomReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetRecomRoom", GetRecomRoomReq.class, GetRecomRoomRes.class, 21000));
        r0.put(GetGoldCoinWithGradeTypeReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGoldCoinWithGradeType", GetGoldCoinWithGradeTypeReq.class, GetGoldCoinWithGradeTypeRes.class, 21000));
        r0.put(GetContributionHistoryRankReq.class, new a("net.ihago.money.api.charm", "Charm", "GetContributionHistoryRank", GetContributionHistoryRankReq.class, GetContributionHistoryRankRes.class, 21000));
        r0.put(GetRankInviteLimitReq.class, new a("net.ihago.channel.srv.paidshow", "Paidshow", "GetRankInviteLimit", GetRankInviteLimitReq.class, GetRankInviteLimitRes.class, 21000));
        r0.put(SaveKTVDraftReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SaveKTVDraft", SaveKTVDraftReq.class, SaveKTVDraftRes.class, 21000));
        r0.put(SetAutomaticOnMicReq.class, new a("net.ihago.room.srv.micqueue", "Micqueue", "SetAutomaticOnMic", SetAutomaticOnMicReq.class, SetAutomaticOnMicRes.class, 21000));
        r0.put(ReserveReq.class, new a("net.ihago.rec.srv.home", "Home", "Reserve", ReserveReq.class, ReserveRes.class, 21000));
    }

    private static void Y() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(UsersIllegalActionReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "UsersIllegalAction", UsersIllegalActionReq.class, UsersIllegalActionRes.class, 21000));
        r0.put(GetFriendsReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetFriends", GetFriendsReq.class, GetFriendsRes.class, 21000));
        r0.put(GetFriendForUnsealReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetFriendForUnseal", GetFriendForUnsealReq.class, GetFriendForUnsealRes.class, 21000));
        r0.put(CheckInBlackReq.class, new a("net.ihago.room.srv.follow", "FRelation", "CheckInBlack", CheckInBlackReq.class, CheckInBlackRes.class, 21000));
        r0.put(GetRecommendRoomReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "GetRecommendRoom", GetRecommendRoomReq.class, GetRecommendRoomRes.class, 21000));
        r0.put(SetBottomPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SetBottomPost", SetBottomPostReq.class, SetBottomPostRes.class, 21000));
        r0.put(SendRequest.class, new a("net.ihago.room.api.bigemoji", "BigEmoji", "Send", SendRequest.class, SendResponse.class, 20000));
        r0.put(GetRadioChannelReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetRadioChannel", GetRadioChannelReq.class, GetRadioChannelRes.class, 21000));
        r0.put(BuyGameSkinReq.class, new a("net.ihago.ymicro.srv.gamemall", "GameMallConf", "BuyGameSkin", BuyGameSkinReq.class, BuyGameSkinRes.class, 21000));
        r0.put(PartyToFrontReq.class, new a("net.ihago.channel.srv.edge", "Edge", "PartyToFront", PartyToFrontReq.class, PartyToFrontRes.class, 21000));
        r0.put(NotifySendGiftReq.class, new a("net.ihago.recommend.api.family", "RecFamily", "NotifySendGift", NotifySendGiftReq.class, NotifySendGiftRes.class, 21000));
        r0.put(DeleteSongPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "DeleteSongPost", DeleteSongPostReq.class, DeleteSongPostRes.class, 21000));
        r0.put(BatchGetMedalReq.class, new a("net.ihago.medal.srv.mgr", "Medal", "BatchGetMedal", BatchGetMedalReq.class, BatchGetMedalRes.class, 21000));
        r0.put(VoteReq.class, new a("net.ihago.money.api.vote", "Vote", "Vote", VoteReq.class, VoteRes.class, 21000));
    }

    private static void Y0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(AcceptInviteReq.class, new a("net.ihago.channel.srv.secretcall", "Secretcall", "AcceptInvite", AcceptInviteReq.class, AcceptInviteRes.class, 21000));
        r0.put(GetChannelCoverReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetChannelCover", GetChannelCoverReq.class, GetChannelCoverRes.class, 21000));
        r0.put(SendWinStreakCardReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "SendWinStreakCard", SendWinStreakCardReq.class, SendWinStreakCardRes.class, 21000));
        r0.put(GetFamilyConditionReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetFamilyCondition", GetFamilyConditionReq.class, GetFamilyConditionRes.class, 21000));
        r0.put(GetNoticeReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetNotice", GetNoticeReq.class, GetNoticeRes.class, 21000));
        r0.put(GetUserGameResultReq.class, new a("net.ihago.chatroom.srv.gameplugin", "GameResult", "GetUserGameResult", GetUserGameResultReq.class, GetUserGameResultRes.class, 21000));
        r0.put(RepoGetRequest.class, new a("net.ihago.ktv.api.search", "Repository", "Get", RepoGetRequest.class, RepoGetResponse.class, 20000));
        r0.put(BossAddActivityReq.class, new a("net.ihago.room.srv.navigationbar", "Navigationbar", "BossAddActivity", BossAddActivityReq.class, BossAddActivityRes.class, 21000));
        r0.put(PullFansListReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullFansList", PullFansListReq.class, PullFansListRes.class, 20000));
        r0.put(AcceptSitdownApplyReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AcceptSitdownApply", AcceptSitdownApplyReq.class, AcceptSitdownApplyRes.class, 21000));
        r0.put(GetKTVRoomPanelReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetKTVRoomPanel", GetKTVRoomPanelReq.class, GetKTVRoomPanelResp.class, 21000));
    }

    private static void Z() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(net.ihago.channel.srv.mgr.GetConfigReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetConfig", net.ihago.channel.srv.mgr.GetConfigReq.class, net.ihago.channel.srv.mgr.GetConfigRes.class, 21000));
        r0.put(GetEntryReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "GetEntry", GetEntryReq.class, GetEntryRes.class, 21000));
        r0.put(GetCollectedGameReq.class, new a("net.ihago.rec.srv.home", "Home", "GetCollectedGame", GetCollectedGameReq.class, GetCollectedGameRes.class, 21000));
        r0.put(UnsubGroupReq.class, new a("net.ihago.base.srv.pubsubgroup", "Pubsubgroup", "UnsubGroup", UnsubGroupReq.class, UnsubGroupRes.class, 21000));
        r0.put(GetFamilyAllLvConfReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyAllLvConf", GetFamilyAllLvConfReq.class, GetFamilyAllLvConfRes.class, 21000));
        r0.put(ListHomePageTagReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ListHomePageTag", ListHomePageTagReq.class, ListHomePageTagRes.class, 21000));
        r0.put(GetSongChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetSongChannels", GetSongChannelsReq.class, GetSongChannelsRes.class, 21000));
        r0.put(GetFollowDataReq.class, new a("net.ihago.base.srv.apigateway", "Apigateway", "GetFollowData", GetFollowDataReq.class, GetFollowDataRes.class, 21000));
        r0.put(GetModule4GhpReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetModule4Ghp", GetModule4GhpReq.class, GetModule4GhpRes.class, 21000));
        r0.put(GetIMGameListReq.class, new a("net.ihago.rec.srv.home", "Home", "GetIMGameList", GetIMGameListReq.class, GetIMGameListRes.class, 21000));
        r0.put(GetAllTagReq.class, new a("net.ihago.rec.srv.home", "Home", "GetAllTag", GetAllTagReq.class, GetAllTagRes.class, 21000));
        r0.put(GetRedDotNoticeReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetRedDotNotice", GetRedDotNoticeReq.class, GetRedDotNoticeRes.class, 21000));
        r0.put(GetAutoRefreshTabGamesReq.class, new a("net.ihago.rec.srv.home", "Home", "GetAutoRefreshTabGames", GetAutoRefreshTabGamesReq.class, GetAutoRefreshTabGamesRes.class, 21000));
        r0.put(GetNewTagReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetNewTag", GetNewTagReq.class, GetNewTagRsp.class, 20000));
        r0.put(net.ihago.room.srv.discover_players.GetEntranceReq.class, new a("net.ihago.room.srv.discover_players", "DiscoverPlayers", "GetEntrance", net.ihago.room.srv.discover_players.GetEntranceReq.class, net.ihago.room.srv.discover_players.GetEntranceRes.class, 21000));
        r0.put(GetMicwaveConfReq.class, new a("net.ihago.money.api.micwave", "Micwave", "GetMicwaveConf", GetMicwaveConfReq.class, GetMicwaveConfRsp.class, 21000));
    }

    private static void Z0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(StartShowReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "StartShow", StartShowReq.class, StartShowRes.class, 21000));
        r0.put(ColseJoinMicReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "CloseJoinMic", ColseJoinMicReq.class, ColseJoinMicRes.class, 21000));
        r0.put(AcceptSurrenderReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "AcceptSurrender", AcceptSurrenderReq.class, AcceptSurrenderRes.class, 21000));
        r0.put(SetDressupColorReq.class, new a("net.ihago.money.api.dressup", "Dressup", "SetDressupColor", SetDressupColorReq.class, SetDressupColorRes.class, 21000));
        r0.put(StandupReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "Standup", StandupReq.class, StandupRes.class, 21000));
        r0.put(ReportSceneEntryStageOneReq.class, new a("net.ihago.ymicro.srv.greetchat", "Greetchat", "ReportSceneEntryStageOne", ReportSceneEntryStageOneReq.class, ReportSceneEntryStageOneRes.class, 21000));
        r0.put(LikeReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "Like", LikeReq.class, LikeRes.class, 21000));
        r0.put(net.matrix.room.api.like.LikeReq.class, new a("net.matrix.room.api.like", "RoomLike", "Like", net.matrix.room.api.like.LikeReq.class, net.matrix.room.api.like.LikeRes.class, 21000));
        r0.put(SetBriefSwitchReq.class, new a("net.ihago.channel.srv.callact", "Callact", "SetBriefSwitch", SetBriefSwitchReq.class, SetBriefSwitchRes.class, 21000));
        r0.put(DelCpMicwaveReq.class, new a("net.ihago.money.api.micwave", "Micwave", "DelCpMicwave", DelCpMicwaveReq.class, DelCpMicwaveRsp.class, 21000));
        r0.put(ToolDelTodayAccessRecordsReq.class, new a("net.ihago.base.api.accessrecords", "AccessRecords", "ToolDelTodayAccessRecords", ToolDelTodayAccessRecordsReq.class, ToolDelTodayAccessRecordsRsp.class, 21000));
        r0.put(GetCpGiftReq.class, new a("net.ihago.money.api.couples", "Couples", "GetCpGift", GetCpGiftReq.class, GetCpGiftRes.class, 21000));
        r0.put(CancelSitdownApplyReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "CancelSitdownApply", CancelSitdownApplyReq.class, CancelSitdownApplyRes.class, 21000));
        r0.put(ReportSeatStatusReq.class, new a("net.ihago.channel.srv.amongus", "Amongus", "ReportSeatStatus", ReportSeatStatusReq.class, ReportSeatStatusRes.class, 21000));
    }

    private static synchronized boolean a() {
        monitor-enter(b.class);
    L389:
        th = move-exception;
        throw th;
    L5:
        if (b >= 126) goto L387;
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L389
        if (b != 0) goto L10;
        c();     // Catch: Throwable -> L389
    L10:
        if (b != 1) goto L13;
        d();     // Catch: Throwable -> L389
    L13:
        if (b != 2) goto L16;
        O();     // Catch: Throwable -> L389
    L16:
        if (b != 3) goto L19;
        Z();     // Catch: Throwable -> L389
    L19:
        if (b != 4) goto L22;
        k0();     // Catch: Throwable -> L389
    L22:
        if (b != 5) goto L25;
        v0();     // Catch: Throwable -> L389
    L25:
        if (b != 6) goto L28;
        G0();     // Catch: Throwable -> L389
    L28:
        if (b != 7) goto L31;
        R0();     // Catch: Throwable -> L389
    L31:
        if (b != 8) goto L34;
        c1();     // Catch: Throwable -> L389
    L34:
        if (b != 9) goto L37;
        n1();     // Catch: Throwable -> L389
    L37:
        if (b != 10) goto L40;
        e();     // Catch: Throwable -> L389
    L40:
        if (b != 11) goto L43;
        p();     // Catch: Throwable -> L389
    L43:
        if (b != 12) goto L46;
        A();     // Catch: Throwable -> L389
    L46:
        if (b != 13) goto L49;
        H();     // Catch: Throwable -> L389
    L49:
        if (b != 14) goto L52;
        I();     // Catch: Throwable -> L389
    L52:
        if (b != 15) goto L55;
        J();     // Catch: Throwable -> L389
    L55:
        if (b != 16) goto L58;
        K();     // Catch: Throwable -> L389
    L58:
        if (b != 17) goto L61;
        L();     // Catch: Throwable -> L389
    L61:
        if (b != 18) goto L64;
        M();     // Catch: Throwable -> L389
    L64:
        if (b != 19) goto L67;
        N();     // Catch: Throwable -> L389
    L67:
        if (b != 20) goto L70;
        P();     // Catch: Throwable -> L389
    L70:
        if (b != 21) goto L73;
        Q();     // Catch: Throwable -> L389
    L73:
        if (b != 22) goto L76;
        R();     // Catch: Throwable -> L389
    L76:
        if (b != 23) goto L79;
        S();     // Catch: Throwable -> L389
    L79:
        if (b != 24) goto L82;
        T();     // Catch: Throwable -> L389
    L82:
        if (b != 25) goto L85;
        U();     // Catch: Throwable -> L389
    L85:
        if (b != 26) goto L88;
        V();     // Catch: Throwable -> L389
    L88:
        if (b != 27) goto L91;
        W();     // Catch: Throwable -> L389
    L91:
        if (b != 28) goto L94;
        X();     // Catch: Throwable -> L389
    L94:
        if (b != 29) goto L97;
        Y();     // Catch: Throwable -> L389
    L97:
        if (b != 30) goto L100;
        a0();     // Catch: Throwable -> L389
    L100:
        if (b != 31) goto L103;
        b0();     // Catch: Throwable -> L389
    L103:
        if (b != 32) goto L106;
        c0();     // Catch: Throwable -> L389
    L106:
        if (b != 33) goto L109;
        d0();     // Catch: Throwable -> L389
    L109:
        if (b != 34) goto L112;
        e0();     // Catch: Throwable -> L389
    L112:
        if (b != 35) goto L115;
        f0();     // Catch: Throwable -> L389
    L115:
        if (b != 36) goto L118;
        g0();     // Catch: Throwable -> L389
    L118:
        if (b != 37) goto L121;
        h0();     // Catch: Throwable -> L389
    L121:
        if (b != 38) goto L124;
        i0();     // Catch: Throwable -> L389
    L124:
        if (b != 39) goto L127;
        j0();     // Catch: Throwable -> L389
    L127:
        if (b != 40) goto L130;
        l0();     // Catch: Throwable -> L389
    L130:
        if (b != 41) goto L133;
        m0();     // Catch: Throwable -> L389
    L133:
        if (b != 42) goto L136;
        n0();     // Catch: Throwable -> L389
    L136:
        if (b != 43) goto L139;
        o0();     // Catch: Throwable -> L389
    L139:
        if (b != 44) goto L142;
        p0();     // Catch: Throwable -> L389
    L142:
        if (b != 45) goto L145;
        q0();     // Catch: Throwable -> L389
    L145:
        if (b != 46) goto L148;
        r0();     // Catch: Throwable -> L389
    L148:
        if (b != 47) goto L151;
        s0();     // Catch: Throwable -> L389
    L151:
        if (b != 48) goto L154;
        t0();     // Catch: Throwable -> L389
    L154:
        if (b != 49) goto L157;
        u0();     // Catch: Throwable -> L389
    L157:
        if (b != 50) goto L160;
        w0();     // Catch: Throwable -> L389
    L160:
        if (b != 51) goto L163;
        x0();     // Catch: Throwable -> L389
    L163:
        if (b != 52) goto L166;
        y0();     // Catch: Throwable -> L389
    L166:
        if (b != 53) goto L169;
        z0();     // Catch: Throwable -> L389
    L169:
        if (b != 54) goto L172;
        A0();     // Catch: Throwable -> L389
    L172:
        if (b != 55) goto L175;
        B0();     // Catch: Throwable -> L389
    L175:
        if (b != 56) goto L178;
        C0();     // Catch: Throwable -> L389
    L178:
        if (b != 57) goto L181;
        D0();     // Catch: Throwable -> L389
    L181:
        if (b != 58) goto L184;
        E0();     // Catch: Throwable -> L389
    L184:
        if (b != 59) goto L187;
        F0();     // Catch: Throwable -> L389
    L187:
        if (b != 60) goto L190;
        H0();     // Catch: Throwable -> L389
    L190:
        if (b != 61) goto L193;
        I0();     // Catch: Throwable -> L389
    L193:
        if (b != 62) goto L196;
        J0();     // Catch: Throwable -> L389
    L196:
        if (b != 63) goto L199;
        K0();     // Catch: Throwable -> L389
    L199:
        if (b != 64) goto L202;
        L0();     // Catch: Throwable -> L389
    L202:
        if (b != 65) goto L205;
        M0();     // Catch: Throwable -> L389
    L205:
        if (b != 66) goto L208;
        N0();     // Catch: Throwable -> L389
    L208:
        if (b != 67) goto L211;
        O0();     // Catch: Throwable -> L389
    L211:
        if (b != 68) goto L214;
        P0();     // Catch: Throwable -> L389
    L214:
        if (b != 69) goto L217;
        Q0();     // Catch: Throwable -> L389
    L217:
        if (b != 70) goto L220;
        S0();     // Catch: Throwable -> L389
    L220:
        if (b != 71) goto L223;
        T0();     // Catch: Throwable -> L389
    L223:
        if (b != 72) goto L226;
        U0();     // Catch: Throwable -> L389
    L226:
        if (b != 73) goto L229;
        V0();     // Catch: Throwable -> L389
    L229:
        if (b != 74) goto L232;
        W0();     // Catch: Throwable -> L389
    L232:
        if (b != 75) goto L235;
        X0();     // Catch: Throwable -> L389
    L235:
        if (b != 76) goto L238;
        Y0();     // Catch: Throwable -> L389
    L238:
        if (b != 77) goto L241;
        Z0();     // Catch: Throwable -> L389
    L241:
        if (b != 78) goto L244;
        a1();     // Catch: Throwable -> L389
    L244:
        if (b != 79) goto L247;
        b1();     // Catch: Throwable -> L389
    L247:
        if (b != 80) goto L250;
        d1();     // Catch: Throwable -> L389
    L250:
        if (b != 81) goto L253;
        e1();     // Catch: Throwable -> L389
    L253:
        if (b != 82) goto L256;
        f1();     // Catch: Throwable -> L389
    L256:
        if (b != 83) goto L259;
        g1();     // Catch: Throwable -> L389
    L259:
        if (b != 84) goto L262;
        h1();     // Catch: Throwable -> L389
    L262:
        if (b != 85) goto L265;
        i1();     // Catch: Throwable -> L389
    L265:
        if (b != 86) goto L268;
        j1();     // Catch: Throwable -> L389
    L268:
        if (b != 87) goto L271;
        k1();     // Catch: Throwable -> L389
    L271:
        if (b != 88) goto L274;
        l1();     // Catch: Throwable -> L389
    L274:
        if (b != 89) goto L277;
        m1();     // Catch: Throwable -> L389
    L277:
        if (b != 90) goto L280;
        o1();     // Catch: Throwable -> L389
    L280:
        if (b != 91) goto L283;
        p1();     // Catch: Throwable -> L389
    L283:
        if (b != 92) goto L286;
        q1();     // Catch: Throwable -> L389
    L286:
        if (b != 93) goto L289;
        r1();     // Catch: Throwable -> L389
    L289:
        if (b != 94) goto L292;
        s1();     // Catch: Throwable -> L389
    L292:
        if (b != 95) goto L295;
        t1();     // Catch: Throwable -> L389
    L295:
        if (b != 96) goto L298;
        u1();     // Catch: Throwable -> L389
    L298:
        if (b != 97) goto L301;
        v1();     // Catch: Throwable -> L389
    L301:
        if (b != 98) goto L304;
        w1();     // Catch: Throwable -> L389
    L304:
        if (b != 99) goto L307;
        x1();     // Catch: Throwable -> L389
    L307:
        if (b != 100) goto L310;
        f();     // Catch: Throwable -> L389
    L310:
        if (b != 101) goto L313;
        g();     // Catch: Throwable -> L389
    L313:
        if (b != 102) goto L316;
        h();     // Catch: Throwable -> L389
    L316:
        if (b != 103) goto L319;
        i();     // Catch: Throwable -> L389
    L319:
        if (b != 104) goto L322;
        j();     // Catch: Throwable -> L389
    L322:
        if (b != 105) goto L325;
        k();     // Catch: Throwable -> L389
    L325:
        if (b != 106) goto L328;
        l();     // Catch: Throwable -> L389
    L328:
        if (b != 107) goto L331;
        m();     // Catch: Throwable -> L389
    L331:
        if (b != 108) goto L334;
        n();     // Catch: Throwable -> L389
    L334:
        if (b != 109) goto L337;
        o();     // Catch: Throwable -> L389
    L337:
        if (b != 110) goto L340;
        q();     // Catch: Throwable -> L389
    L340:
        if (b != 111) goto L343;
        r();     // Catch: Throwable -> L389
    L343:
        if (b != 112) goto L346;
        s();     // Catch: Throwable -> L389
    L346:
        if (b != 113) goto L349;
        t();     // Catch: Throwable -> L389
    L349:
        if (b != 114) goto L352;
        u();     // Catch: Throwable -> L389
    L352:
        if (b != 115) goto L355;
        v();     // Catch: Throwable -> L389
    L355:
        if (b != 116) goto L358;
        w();     // Catch: Throwable -> L389
    L358:
        if (b != 117) goto L361;
        x();     // Catch: Throwable -> L389
    L361:
        if (b != 118) goto L364;
        y();     // Catch: Throwable -> L389
    L364:
        if (b != 119) goto L367;
        z();     // Catch: Throwable -> L389
    L367:
        if (b != 120) goto L370;
        B();     // Catch: Throwable -> L389
    L370:
        if (b != 121) goto L373;
        C();     // Catch: Throwable -> L389
    L373:
        if (b != 122) goto L376;
        D();     // Catch: Throwable -> L389
    L376:
        if (b != 123) goto L379;
        E();     // Catch: Throwable -> L389
    L379:
        if (b != 124) goto L382;
        F();     // Catch: Throwable -> L389
    L382:
        if (b != 125) goto L384;
        G();     // Catch: Throwable -> L389
    L384:
        m.l("RpcSet", "doLazyInit init" + b + "():" + (System.currentTimeMillis() - r1) + " ms", new Object[0]);     // Catch: Throwable -> L389
        b = b + 1;     // Catch: Throwable -> L389
        monitor-exit(b.class);
        return true;
    L387:
        monitor-exit(b.class);
        return false;
    }

    private static void a0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetRoomStateReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetRoomState", GetRoomStateReq.class, GetRoomStateRes.class, 21000));
        r0.put(GetTabReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetTab", GetTabReq.class, GetTabRes.class, 21000));
        r0.put(ReportCallbackReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ReportCallback", ReportCallbackReq.class, ReportCallbackRes.class, 21000));
        r0.put(SetBackgroundReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetBackground", SetBackgroundReq.class, SetBackgroundRes.class, 21000));
        r0.put(CanDIYPushReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "CanDIYPush", CanDIYPushReq.class, CanDIYPushRes.class, 21000));
        r0.put(GetRoomCurrentActReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetRoomCurrentAct", GetRoomCurrentActReq.class, GetRoomCurrentActRes.class, 21000));
        r0.put(GetLabelConfigReq.class, new a("net.ihago.money.api.charm", "Charm", "GetLabelConfig", GetLabelConfigReq.class, GetLabelConfigRes.class, 21000));
        r0.put(net.ihago.money.api.partylive.GetLabelConfigReq.class, new a("net.ihago.money.api.partylive", "Partylive", "GetLabelConfig", net.ihago.money.api.partylive.GetLabelConfigReq.class, net.ihago.money.api.partylive.GetLabelConfigRes.class, 21000));
        r0.put(AddAwardUserReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddAwardUserInfo", AddAwardUserReq.class, AddAwardUserRsp.class, 20000));
        r0.put(GetBackgroundInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetBackgroundInfo", GetBackgroundInfoReq.class, GetBackgroundInfoRes.class, 21000));
        r0.put(GetChannelsByContentTagReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetChannelsByContentTag", GetChannelsByContentTagReq.class, GetChannelsByContentTagRes.class, 21000));
        r0.put(GetPgInfoReq.class, new a("net.ihago.money.api.throwthunder", "Throwthunder", "GetPgInfo", GetPgInfoReq.class, GetPgInfoRes.class, 21000));
        r0.put(GetFamilyInfoReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyInfo", GetFamilyInfoReq.class, GetFamilyInfoRes.class, 21000));
        r0.put(GetRoomListReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "GetRoomList", GetRoomListReq.class, GetRoomListRes.class, 21000));
    }

    private static void a1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetEnterRankReq.class, new a("net.ihago.money.api.family", "Family", "GetEnterRank", GetEnterRankReq.class, GetEnterRankRes.class, 21000));
        r0.put(GetIMGameListV2Req.class, new a("net.ihago.rec.srv.home", "Home", "GetIMGameListV2", GetIMGameListV2Req.class, GetIMGameListV2Res.class, 21000));
        r0.put(ToolsResetLoginReq.class, new a("net.ihago.act.api.lowactive", "LowActiveService", "ToolsResetLogin", ToolsResetLoginReq.class, ToolsResetLoginRsp.class, 21000));
        r0.put(GetYoutuParamReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetYoutuParam", GetYoutuParamReq.class, GetYoutuParamRes.class, 21000));
        r0.put(GetKtvMastersReq.class, new a("net.ihago.recommend.api.discovery", "Discovery", "GetKtvMasters", GetKtvMastersReq.class, GetKtvMastersRes.class, 21000));
        r0.put(GetSongBySingerReq.class, new a("net.ihago.ktv.api.search", "Search", "GetSongBySinger", GetSongBySingerReq.class, GetSongBySingerRsp.class, 20000));
        r0.put(GetUserTagsReq.class, new a("net.ihago.act.api.lowactive", "NewUserPath", "GetUserTags", GetUserTagsReq.class, GetUserTagsRsp.class, 21000));
        r0.put(net.ihago.rec.srv.usertag.GetUserTagsReq.class, new a("net.ihago.rec.srv.usertag", "UserTag", "GetUserTags", net.ihago.rec.srv.usertag.GetUserTagsReq.class, GetUserTagsRes.class, 21000));
        r0.put(GetMePageAchieveReq.class, new a("net.ihago.growth.srv.influence", "Influence", "GetMePageAchieve", GetMePageAchieveReq.class, GetMePageAchieveRes.class, 21000));
        r0.put(GetWeeklyRanksReq.class, new a("net.ihago.money.api.family", "Family", "GetWeeklyRanks", GetWeeklyRanksReq.class, GetWeeklyRanksRes.class, 21000));
        r0.put(AcceptRoleReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AcceptRole", AcceptRoleReq.class, AcceptRoleRes.class, 21000));
        r0.put(GetMultiLangTagConfReq.class, new a("net.ihago.ymicro.api.hmtagmgr", "Hmtagmgr", "GetMultiLangTagConf", GetMultiLangTagConfReq.class, GetMultiLangTagConfRes.class, 21000));
        r0.put(CloseRoomReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "CloseRoom", CloseRoomReq.class, CloseRoomRes.class, 21000));
        r0.put(ToolsResetLayerReq.class, new a("net.ihago.act.api.lowactive", "NewUserPath", "ToolsResetLayer", ToolsResetLayerReq.class, ToolsResetLayerRsp.class, 21000));
        r0.put(SendFamilyCreateTogetherInviteReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SendFamilyCreateTogetherInvite", SendFamilyCreateTogetherInviteReq.class, SendFamilyCreateTogetherInviteRes.class, 21000));
    }

    @NonNull
    public static <REQ extends AndroidMessage, RES extends AndroidMessage> a<REQ, RES> b(Class<REQ> r3) {
        if (r3 == null) goto L12;
    L3:
        a<REQ, RES> r0 = (a) a.get(r3);
        if (r0 != null) goto L5;
        m.l("RpcSet", "call doLazyInit by " + r3.getName(), new Object[0]);
        if (a() == true) goto L3;
        throw new IllegalArgumentException("check your rpc request class again, maybe req is not right, or the format of .proto is illegal, req: " + r3.getCanonicalName());
    L5:
        return r0;
    L12:
        throw new IllegalArgumentException("the request class of rpc can not be null");
    }

    private static void b0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(net.ihago.room.api.rrec.GetRoomListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetRoomList", net.ihago.room.api.rrec.GetRoomListReq.class, net.ihago.room.api.rrec.GetRoomListRes.class, 20000));
        r0.put(GetMineCoinInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetMineCoinInfo", GetMineCoinInfoReq.class, GetMineCoinInfoRsp.class, 20000));
        r0.put(QueryVideoAuthorityReq.class, new a("net.ihago.ktv.api.biz", "Biz", "QueryVideoAuthority", QueryVideoAuthorityReq.class, QueryVideoAuthorityRsp.class, 20000));
        r0.put(GetCurrentRoomInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetCurrentRoomInfo", GetCurrentRoomInfoReq.class, GetCurrentRoomInfoRes.class, 21000));
        r0.put(UnSubReq.class, new a("net.ihago.base.api.subaccount", "SubAccount", "UnSub", UnSubReq.class, UnSubResp.class, 21000));
        r0.put(GetGameConfReq.class, new a("net.ihago.game.api.recommend", "Recommend", "GetGameConf", GetGameConfReq.class, GetGameConfRsp.class, 21000));
        r0.put(UpgradeStartReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "UpgradeStart", UpgradeStartReq.class, UpgradeStartRes.class, 21000));
        r0.put(GetFamilyProfileReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyProfile", GetFamilyProfileReq.class, GetFamilyProfileRes.class, 21000));
        r0.put(GetUserPopInfoAndConfigReq.class, new a("net.ihago.space.ktv.popularity", "Popularity", "GetUserPopInfoAndConfig", GetUserPopInfoAndConfigReq.class, GetUserPopInfoAndConfigRes.class, 21000));
        r0.put(GetPersonalCenterReq.class, new a("net.ihago.omega.api.socialmedia", "SocialMedia", "GetPersonalCenter", GetPersonalCenterReq.class, GetPersonalCenterRsp.class, 21000));
        r0.put(HavePrivilegeReq.class, new a("net.ihago.money.api.privilege", "Privilege", "HavePrivilege", HavePrivilegeReq.class, HavePrivilegeRes.class, 21000));
        r0.put(DeleteRoomBackgroundListReq.class, new a("net.ihago.room.srv.celebration", "Celebration", "DeleteRoomBackgroundList", DeleteRoomBackgroundListReq.class, DeleteRoomBackgroundListRes.class, 21000));
    }

    private static void b1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetCoinGamesReq.class, new a("net.ihago.rec.srv.home", "Home", "GetCoinGames", GetCoinGamesReq.class, GetCoinGamesRes.class, 21000));
        r0.put(ListSpinDataReq.class, new a("net.ihago.room.api.calculator", "Calculator", "ListSpinData", ListSpinDataReq.class, ListSpinDataRes.class, 21000));
        r0.put(GetMeCpListReq.class, new a("net.ihago.money.api.couples", "Couples", "GetMeCpList", GetMeCpListReq.class, GetMeCpListRes.class, 21000));
        r0.put(GetTopicSqureReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTopicSqure", GetTopicSqureReq.class, GetTopicSqureRes.class, 21000));
        r0.put(GetLvConfsReq.class, new a("net.ihago.money.api.fans", "Fans", "GetLvConfs", GetLvConfsReq.class, GetLvConfsRes.class, 21000));
        r0.put(UploadTokenReq.class, new a("net.ihago.oss.api.upload", "Upload", "UploadToken", UploadTokenReq.class, UploadTokenRsp.class, 21000));
        r0.put(GetPhoneVerifyCodeReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetPhoneVerifyCode", GetPhoneVerifyCodeReq.class, GetPhoneVerifyCodeRsp.class, 20000));
        r0.put(AddWishItemsReq.class, new a("net.ihago.money.api.dressup", "Dressup", "AddWishItems", AddWishItemsReq.class, AddWishItemsRes.class, 21000));
        r0.put(GetMySubAccountsReq.class, new a("net.ihago.base.api.subaccount", "SubAccount", "GetMySubAccounts", GetMySubAccountsReq.class, GetMySubAccountsResp.class, 21000));
        r0.put(GetGameResultReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetGameResult", GetGameResultReq.class, GetGameResultRes.class, 21000));
        r0.put(DelAnchorReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "DelAnchor", DelAnchorReq.class, DelAnchorRes.class, 21000));
        r0.put(GetBbsFlagReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetBbsFlag", GetBbsFlagReq.class, GetBbsFlagRes.class, 21000));
        r0.put(GetBookUsersReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetBookUsers", GetBookUsersReq.class, GetBookUsersRes.class, 21000));
    }

    private static void c() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(net.ihago.channel.srv.edge.GetConfigReq.class, new a("net.ihago.channel.srv.edge", "HighPotential", "GetConfig", net.ihago.channel.srv.edge.GetConfigReq.class, net.ihago.channel.srv.edge.GetConfigRes.class, 21000));
        r0.put(ReportLoginReq.class, new a("net.ihago.act.api.lowactive", "LowActiveService", "ReportLogin", ReportLoginReq.class, ReportLoginRsp.class, 21000));
        r0.put(SubGroupReq.class, new a("net.ihago.base.srv.pubsubgroup", "Pubsubgroup", "SubGroup", SubGroupReq.class, SubGroupRes.class, 21000));
        r0.put(net.ihago.act.api.returnusers.ReportLoginReq.class, new a("net.ihago.act.api.returnusers", "ReturnUsersServices", "ReportLogin", net.ihago.act.api.returnusers.ReportLoginReq.class, net.ihago.act.api.returnusers.ReportLoginRsp.class, 21000));
        r0.put(GetUserDataCardReq.class, new a("net.ihago.room.srv.follow", "Follow", "GetUserDataCard", GetUserDataCardReq.class, GetUserDtaCardRes.class, 20000));
        r0.put(GetAdvertiseConfigReq.class, new a("net.ihago.money.api.appconfigcenter", "AdvertiseConfigService", "GetAdvertiseConfig", GetAdvertiseConfigReq.class, GetAdvertiseConfigRsp.class, 20000));
        r0.put(GetHistoryChannelReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetHistoryChannel", GetHistoryChannelReq.class, GetHistoryChannelRes.class, 21000));
        r0.put(IsDividingReq.class, new a("net.ihago.money.api.family", "LuckyBag", "IsDividing", IsDividingReq.class, IsDividingRsp.class, 21000));
    }

    private static void c0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(UploadReq.class, new a("net.ihago.money.api.diyshirt", "Diyshirt", "Upload", UploadReq.class, UploadRes.class, 21000));
        r0.put(TidyBookInfoReq.class, new a("net.ihago.channel.srv.callact", "Callact", "TidyBookInfo", TidyBookInfoReq.class, TidyBookInfoRes.class, 21000));
        r0.put(GetOperateGamesReq.class, new a("net.ihago.game.srv.gameinfo", "GameInfo", "GetOperateGames", GetOperateGamesReq.class, GetOperateGamesRes.class, 21000));
        r0.put(CheckAccountReq.class, new a("net.ihago.ymicro.srv.uaasadmin", "UaasCSClient", "CheckAccount", CheckAccountReq.class, CheckAccountResp.class, 21000));
        r0.put(SetUgcTagReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SetUgcTag", SetUgcTagReq.class, SetUgcTagRes.class, 21000));
        r0.put(GetEntranceInfoReq.class, new a("net.ihago.money.api.fleettask", "Fleettask", "GetEntranceInfo", GetEntranceInfoReq.class, GetEntranceInfoRes.class, 21000));
        r0.put(net.ihago.money.api.partylive.GetEntranceInfoReq.class, new a("net.ihago.money.api.partylive", "Partylive", "GetEntranceInfo", net.ihago.money.api.partylive.GetEntranceInfoReq.class, net.ihago.money.api.partylive.GetEntranceInfoRes.class, 21000));
        r0.put(GetMultiVideoRoomsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetMultiVideoRooms", GetMultiVideoRoomsReq.class, GetMultiVideoRoomsRes.class, 21000));
        r0.put(AIVerifierCallBackNewReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "AIVerifierCallBackNew", AIVerifierCallBackNewReq.class, AIVerifierCallBackNewRes.class, 21000));
        r0.put(GetEnterTokenReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetEnterToken", GetEnterTokenReq.class, GetEnterTokenRes.class, 21000));
        r0.put(InviteListReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "InviteList", InviteListReq.class, InviteListRes.class, 21000));
        r0.put(AddUserBackgroundReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AddUserBackground", AddUserBackgroundReq.class, AddUserBackgroundRes.class, 21000));
    }

    private static void c1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetFastReplyReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetFastReplyList", GetFastReplyReq.class, GetFastReplyRes.class, 21000));
        r0.put(GetTabTipsReq.class, new a("net.ihago.room.api.bigemoji", "BigEmoji", "GetTabTips", GetTabTipsReq.class, GetTabTipsRes.class, 21000));
        r0.put(GetFollowBubbleReq.class, new a("net.ihago.channel.srv.edge", "Edge", "GetFollowBubble", GetFollowBubbleReq.class, GetFollowBubbleRes.class, 21000));
        r0.put(GetPartyInfosReq.class, new a("net.ihago.channel.srv.edge", "Edge", "GetPartyInfos", GetPartyInfosReq.class, GetPartyInfosRes.class, 21000));
        r0.put(GetGroupInfoByUIDReq.class, new a("net.ihago.abtest.srv.info", "Info", "GetGroupInfoByUID", GetGroupInfoByUIDReq.class, GetGroupInfoByUIDResp.class, 21000));
        r0.put(GetPartyOnlinesWithStatusReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetPartyOnlinesWithStatus", GetPartyOnlinesWithStatusReq.class, GetPartyOnlinesWithStatusRes.class, 21000));
        r0.put(GetUserTasksReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetUserTasks", GetUserTasksReq.class, GetUserTasksRes.class, 21000));
        r0.put(GetRelationReq.class, new a("net.ihago.room.srv.follow", "Follow", "GetRelation", GetRelationReq.class, GetRelationRes.class, 20000));
        r0.put(GetSetupConfigReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetSetupConfig", GetSetupConfigReq.class, GetSetupConfigRes.class, 21000));
        r0.put(PullFansRangeReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullFansRange", PullFansRangeReq.class, PullFansRangeRes.class, 21000));
        r0.put(PullFollowRangeReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullFollowRange", PullFollowRangeReq.class, PullFollowRangeRes.class, 21000));
        r0.put(GetGiftPanelBannerInfoReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetGiftPanelBannerInfo", GetGiftPanelBannerInfoReq.class, GetGiftPanelBannerInfoRsp.class, 20000));
        r0.put(GetGiftPanelReq.class, new a("net.ihago.money.api.couples", "Couples", "GetGiftPanel", GetGiftPanelReq.class, GetGiftPanelRes.class, 21000));
        r0.put(GetVipBrandAndAuthReq.class, new a("net.ihago.money.api.usercard", "UserCard", "GetVipBrandAndAuth", GetVipBrandAndAuthReq.class, GetVipBrandAndAuthRes.class, 21000));
        r0.put(GetGiftInfosReq.class, new a("net.ihago.money.api.firstrechargeac", "Firstrechargeac", "GetGiftInfos", GetGiftInfosReq.class, GetGiftInfosRes.class, 21000));
        r0.put(CheckMultiWhitelistReq.class, new a("net.ihago.hagox.srv.tag", "WhitelistService", "CheckMultiWhitelist", CheckMultiWhitelistReq.class, CheckMultiWhitelistRes.class, 21000));
    }

    private static void d() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(PullFollowListReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullFollowList", PullFollowListReq.class, PullFollowListRes.class, 20000));
        r0.put(BatchSetDisturbSwitchReq.class, new a("net.ihago.msg.api.msg", "Msg", "BatchSetDisturbSwitch", BatchSetDisturbSwitchReq.class, BatchSetDisturbSwitchRsp.class, 21000));
        r0.put(IsPreparingReq.class, new a("net.ihago.money.api.family", "LuckyBag", "IsPreparing", IsPreparingReq.class, IsPreparingRsp.class, 21000));
        r0.put(GetUserPostInfoReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetUserPostInfo", GetUserPostInfoReq.class, GetUserPostInfoRes.class, 21000));
        r0.put(PostMTVMusicEntranceReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "PostMTVMusicEntrance", PostMTVMusicEntranceReq.class, PostMTVMusicEntranceRes.class, 21000));
        r0.put(GetMyJoinedReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMyJoined", GetMyJoinedReq.class, GetMyJoinedRes.class, 21000));
        r0.put(PostMusicEntranceReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "PostMusicEntrance", PostMusicEntranceReq.class, PostMusicEntranceRes.class, 21000));
        r0.put(GetUnreadNoticeCountsReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetUnreadNoticeCounts", GetUnreadNoticeCountsReq.class, GetUnreadNoticeCountsRes.class, 21000));
        r0.put(PullFriendsReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullFriendsList", PullFriendsReq.class, PullFriendsRes.class, 21000));
        r0.put(GetTabPageReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTabPage", GetTabPageReq.class, GetTabPageRes.class, 21000));
        r0.put(BatchGetLatestCreateReq.class, new a("net.ihago.channel.srv.callact", "Callact", "BatchGetLatestCreate", BatchGetLatestCreateReq.class, BatchGetLatestCreateRes.class, 21000));
        r0.put(RecomRoomsForMeReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "RecomRoomsForMe", RecomRoomsForMeReq.class, RecomRoomsForMeRes.class, 21000));
        r0.put(GetOnlineStatusReq.class, new a("net.ihago.online.srv.online", "Online", "GetOnlineStatus", GetOnlineStatusReq.class, GetOnlineStatusRes.class, 21000));
        r0.put(StartShowPageReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "StartShowPage", StartShowPageReq.class, StartShowPageRes.class, 21000));
        r0.put(GetRecommendTeamReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "GetRecommendTeam", GetRecommendTeamReq.class, GetRecommendTeamRes.class, 21000));
    }

    private static void d0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SetWishEnableReq.class, new a("net.ihago.money.api.giftwish", "Giftwish", "SetWishEnable", SetWishEnableReq.class, SetWishEnableRes.class, 21000));
        r0.put(GetPersonalTaskReq.class, new a("net.ihago.money.api.family", "Family", "GetPersonalTask", GetPersonalTaskReq.class, GetPersonalTaskRes.class, 21000));
        r0.put(IncReservedCountReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "IncReservedCount", IncReservedCountReq.class, IncReservedCountRes.class, 21000));
        r0.put(GetBlackListReq.class, new a("net.ihago.room.srv.follow", "FRelation", "GetBlackList", GetBlackListReq.class, GetBlackListRes.class, 21000));
        r0.put(AcceptMemberInviteGuestReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AcceptMemberInviteGuest", AcceptMemberInviteGuestReq.class, AcceptMemberInviteGuestRes.class, 21000));
        r0.put(GetMatchHistoryRequest.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetMatchHistory", GetMatchHistoryRequest.class, GetMatchHistoryResponse.class, 21000));
        r0.put(GetRelateChannelReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetRelateChannel", GetRelateChannelReq.class, GetRelateChannelRes.class, 21000));
        r0.put(GetMicGiftReq.class, new a("net.ihago.money.api.newuserlabel", "Newuserlabel", "GetMicGift", GetMicGiftReq.class, GetMicGiftRes.class, 21000));
        r0.put(AddInshowBySecsReq.class, new a("net.ihago.money.api.inshow", "Inshow", "AddInshowBySecs", AddInshowBySecsReq.class, AddInshowBySescRes.class, 21000));
        r0.put(GetStatusReq.class, new a("net.ihago.channel.srv.innerpk", "Innerpk", "GetStatus", GetStatusReq.class, GetStatusRes.class, 21000));
        r0.put(net.ihago.channel.srv.mgr.GetStatusReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetStatus", net.ihago.channel.srv.mgr.GetStatusReq.class, net.ihago.channel.srv.mgr.GetStatusRes.class, 21000));
        r0.put(net.ihago.channel.srv.roompk.GetStatusReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "GetStatus", net.ihago.channel.srv.roompk.GetStatusReq.class, net.ihago.channel.srv.roompk.GetStatusRes.class, 21000));
        r0.put(net.ihago.channel.srv.share.GetStatusReq.class, new a("net.ihago.channel.srv.share", "Share", "GetStatus", net.ihago.channel.srv.share.GetStatusReq.class, net.ihago.channel.srv.share.GetStatusRes.class, 21000));
        r0.put(GetFirstPageMastersReq.class, new a("net.ihago.recommend.api.discovery", "Discovery", "GetFirstPageMasters", GetFirstPageMastersReq.class, GetFirstPageMastersRes.class, 21000));
        r0.put(GetBgMusicPlayUIDReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetBgMusicPlayUID", GetBgMusicPlayUIDReq.class, GetBgMusicPlayUIDRes.class, 21000));
    }

    private static void d1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(UnFollowReq.class, new a("net.ihago.channel.srv.follow", "Follow", "UnFollow", UnFollowReq.class, UnFollowRes.class, 21000));
        r0.put(net.ihago.room.srv.follow.UnFollowReq.class, new a("net.ihago.room.srv.follow", "Follow", "UnFollow", net.ihago.room.srv.follow.UnFollowReq.class, net.ihago.room.srv.follow.UnFollowRes.class, 20000));
        r0.put(AddTaskRecordReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddTaskRecord", AddTaskRecordReq.class, AddTaskRecordRsp.class, 20000));
        r0.put(ListAddrlistFriendNotRegisterReq.class, new a("net.ihago.base.srv.apigateway", "Apigateway", "ListAddrlistFriendNotRegister", ListAddrlistFriendNotRegisterReq.class, ListAddrlistFriendNotRegisterRes.class, 21000));
        r0.put(AdminGetEnumReq.class, new a("net.ihago.rec.srv.usertag", "UserTag", "AdminGetEnum", AdminGetEnumReq.class, AdminGetEnumRes.class, 21000));
        r0.put(ListAdConfReq.class, new a("net.matrix.advert.api.mgr", "Mgr", "ListAdConf", ListAdConfReq.class, ListAdConfRes.class, 21000));
        r0.put(GetConveneInfoReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "GetConveneInfo", GetConveneInfoReq.class, GetConveneInfoRes.class, 21000));
        r0.put(SitdownPlzReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SitdownPlz", SitdownPlzReq.class, SitdownPlzRes.class, 21000));
        r0.put(FinishOrderReq.class, new a("net.ihago.money.api.orderbox", "Orderbox", "FinishOrder", FinishOrderReq.class, FinishOrderRes.class, 21000));
        r0.put(GetGoodsInfoReq.class, new a("net.ihago.money.api.diyshirt", "Diyshirt", "GetGoodsInfo", GetGoodsInfoReq.class, GetGoodsInfoRes.class, 21000));
        r0.put(PayHonorReq.class, new a("net.ihago.money.api.family", "Family", "PayHonor", PayHonorReq.class, PayHonorRes.class, 21000));
    }

    private static void e() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetChannelPluginsReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetChannelPlugins", GetChannelPluginsReq.class, GetChannelPluginsRes.class, 21000));
        r0.put(GetShowAnchorHistoryCharmReq.class, new a("net.ihago.money.api.anchorlevel", "Anchorlevel", "GetShowAnchorHistoryCharm", GetShowAnchorHistoryCharmReq.class, GetShowAnchorHistoryCharmRes.class, 21000));
        r0.put(GetIMNewPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetIMNewPost", GetIMNewPostReq.class, GetIMNewPostRes.class, 21000));
        r0.put(GetPkInfoReq.class, new a("net.ihago.show.api.pk", "Pk", "GetPkInfo", GetPkInfoReq.class, GetPkInfoRes.class, 21000));
        r0.put(BadgeConfigReq.class, new a("net.ihago.money.api.fans_club", "FansClub", "BadgeConfig", BadgeConfigReq.class, BadgeConfigRsp.class, 21000));
        r0.put(LvConfigReq.class, new a("net.ihago.money.api.fans_club", "FansClub", "LvConfig", LvConfigReq.class, LvConfigRsp.class, 21000));
        r0.put(ProfileReq.class, new a("net.ihago.money.api.fans_club", "FansClub", "Profile", ProfileReq.class, ProfileRsp.class, 21000));
        r0.put(GetUserResultCoinInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetUserResultCoinInfo", GetUserResultCoinInfoReq.class, GetUserResultCoinInfoRsp.class, 20000));
        r0.put(GetPeriodPoolInfoReq.class, new a("net.ihago.act.api.luckygift", "AppLuckyGift", "GetPeriodPoolInfo", GetPeriodPoolInfoReq.class, GetPeriodPoolInfoRes.class, 21000));
        r0.put(GetAllBadgesByUIDV2Req.class, new a("net.ihago.money.api.fans_club", "FansClub", "GetAllBadgesByUIDV2", GetAllBadgesByUIDV2Req.class, GetAllBadgesByUIDV2Rsp.class, 21000));
        r0.put(GetBadgesAttachedReq.class, new a("net.ihago.money.api.fans_club", "FansClub", "GetBadgesAttached", GetBadgesAttachedReq.class, GetBadgesAttachedRsp.class, 21000));
        r0.put(FansInfoReq.class, new a("net.ihago.money.api.fans_club", "FansClub", "FansInfo", FansInfoReq.class, FansInfoRsp.class, 21000));
        r0.put(net.ihago.channel.srv.edge.PullNoticeChannelListReq.class, new a("net.ihago.channel.srv.edge", "Edge", "PullNoticeChannelList", net.ihago.channel.srv.edge.PullNoticeChannelListReq.class, net.ihago.channel.srv.edge.PullNoticeChannelListRes.class, 21000));
        r0.put(GetLiveRoomMiddleInfosReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetLiveRoomMiddleInfos", GetLiveRoomMiddleInfosReq.class, GetLiveRoomMiddleInfosRes.class, 21000));
        r0.put(GetWearingInfosReq.class, new a("net.ihago.money.api.medal", "Medal", "GetWearingInfos", GetWearingInfosReq.class, GetWearingInfosRes.class, 21000));
        r0.put(GetRoleReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "GetRole", GetRoleReq.class, GetRoleRes.class, 21000));
    }

    private static void e0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetPartyMasterReq.class, new a("net.ihago.room.api.rrec", "Meetup", "GetPartyMaster", GetPartyMasterReq.class, GetPartyMasterRes.class, 21000));
        r0.put(GetChannelSeatsReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetChannelSeats", GetChannelSeatsReq.class, GetChannelSeatsRes.class, 21000));
        r0.put(UpdateTagReportReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "UpdateTagReport", UpdateTagReportReq.class, UpdateTagReportRes.class, 21000));
        r0.put(DiscoverPlayersReq.class, new a("net.ihago.room.srv.discover_players", "DiscoverPlayers", "DiscoverPlayers", DiscoverPlayersReq.class, DiscoverPlayersRes.class, 21000));
        r0.put(GetUserPopDetailPageReq.class, new a("net.ihago.space.ktv.popularity", "Popularity", "GetUserPopDetailPage", GetUserPopDetailPageReq.class, GetUserPopDetailPageRes.class, 21000));
        r0.put(BatchGetRoomLatestActsReq.class, new a("net.ihago.channel.srv.callact", "Callact", "BatchGetRoomLatestActs", BatchGetRoomLatestActsReq.class, BatchGetRoomLatestActsRes.class, 21000));
        r0.put(MatchByNearbyRequest.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "MatchByNearby", MatchByNearbyRequest.class, MatchByNearResponse.class, 21000));
        r0.put(StageRewardsReq.class, new a("net.ihago.money.api.pksys", "Pksys", "StageRewards", StageRewardsReq.class, StageRewardsRes.class, 21000));
        r0.put(OperateRoomReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "OperateRoom", OperateRoomReq.class, OperateRoomRes.class, 21000));
        r0.put(ServerIsRadioReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerIsRadio", ServerIsRadioReq.class, ServerIsRadioRes.class, 21000));
        r0.put(RefuseInviteReq.class, new a("net.ihago.channel.srv.secretcall", "Secretcall", "RefuseInvite", RefuseInviteReq.class, RefuseInviteRes.class, 21000));
        r0.put(CpHugReq.class, new a("net.ihago.money.api.couples", "Couples", "CpHug", CpHugReq.class, CpHugRes.class, 21000));
    }

    private static void e1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(CancelRandomMatchReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "CancelRandomMatch", CancelRandomMatchReq.class, CancelRandomMatchRes.class, 21000));
        r0.put(SendDIYPushReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SendDIYPush", SendDIYPushReq.class, SendDIYPushRes.class, 21000));
        r0.put(GetUserRecentlyHistoryReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetUserRecentlyHistory", GetUserRecentlyHistoryReq.class, GetUserRecentlyHistoryRes.class, 21000));
        r0.put(GetCoffersTaskReq.class, new a("net.ihago.money.api.family", "Coffers", "GetCoffersTask", GetCoffersTaskReq.class, GetCoffersTaskRes.class, 21000));
        r0.put(RemoveStickyReq.class, new a("net.ihago.omega.api.stickies", "Stickies", "RemoveSticky", RemoveStickyReq.class, RemoveStickyRes.class, 21000));
        r0.put(SendRouletteRequest.class, new a("net.ihago.room.api.bigemoji", "BigEmoji", "SendRoulette", SendRouletteRequest.class, SendRouletteResponse.class, 20000));
        r0.put(TestAwardLottoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TestAwardLotto", TestAwardLottoReq.class, TestAwardLottoRsp.class, 20000));
        r0.put(ListWishItemReq.class, new a("net.ihago.money.api.dressup", "Dressup", "ListWishItem", ListWishItemReq.class, ListWishItemRes.class, 21000));
        r0.put(DisbandTeamReq.class, new a("net.ihago.money.api.fleettask", "Fleettask", "DisbandTeam", DisbandTeamReq.class, DisbandTeamRes.class, 21000));
        r0.put(ShareRoomReq.class, new a("net.ihago.money.api.starry", "Starry", "ShareRoom", ShareRoomReq.class, ShareRoomRes.class, 21000));
        r0.put(TreasureItemRecordReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TreasureItemRecord", TreasureItemRecordReq.class, TreasureItemRecordRsp.class, 20000));
        r0.put(GetRecentlyPlayedReq.class, new a("net.ihago.game.srv.gameinfo", "GameInfo", "GetRecentlyPlayed", GetRecentlyPlayedReq.class, GetRecentlyPlayedRes.class, 21000));
        r0.put(FinishTeamReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "FinishTeam", FinishTeamReq.class, FinishTeamRes.class, 21000));
        r0.put(DisbandReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "Disband", DisbandReq.class, DisbandRes.class, 21000));
        r0.put(GetGameNotifyInfoReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameNotifyInfo", GetGameNotifyInfoReq.class, GetGameNotifyInfoRes.class, 21000));
    }

    private static void f() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetCityPostsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetCityPosts", GetCityPostsReq.class, GetCityPostsRes.class, 21000));
        r0.put(MgrEditGiftReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "MgrEditGift", MgrEditGiftReq.class, MgrEditGiftRes.class, 21000));
        r0.put(SwitchAVModeReq.class, new a("net.ihago.ktv.api.biz", "Biz", "SwitchAVMode", SwitchAVModeReq.class, SwitchAVModeRsp.class, 20000));
        r0.put(ReportUsersForEntReq.class, new a("net.ihago.channel.srv.secretcall", "Secretcall", "ReportUsersForEnt", ReportUsersForEntReq.class, ReportUsersForEntRes.class, 21000));
        r0.put(SearchUsersReq.class, new a("net.ihago.base.srv.elastic", "Elastic", "SearchUsers", SearchUsersReq.class, SearchUsersRes.class, 21000));
        r0.put(DeleteCoverReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "DeleteCover", DeleteCoverReq.class, DeleteCoverRes.class, 21000));
        r0.put(GetPlayGameCoinBubbleReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetPlayGameCoinBubble", GetPlayGameCoinBubbleReq.class, GetPlayGameCoinBubbleRsp.class, 20000));
        r0.put(CReportRegisterReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "CReportRegister", CReportRegisterReq.class, CReportRegisterRes.class, 21000));
        r0.put(MgrGetRenewReq.class, new a("net.ihago.money.api.renew", "Renew", "MgrGetRenew", MgrGetRenewReq.class, MgrGetRenewRes.class, 21000));
        r0.put(GetLiveResultReq.class, new a("net.ihago.money.api.starry", "Starry", "GetLiveResult", GetLiveResultReq.class, GetLiveResultRes.class, 21000));
        r0.put(HasCouplesReq.class, new a("net.ihago.money.api.couples", "Couples", "HasCouples", HasCouplesReq.class, HasCouplesRes.class, 21000));
        r0.put(GetExclusionPluginsReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetExclusionPlugins", GetExclusionPluginsReq.class, GetExclusionPluginsRsp.class, 21000));
        r0.put(GetFollowRoomsReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "GetFollowRooms", GetFollowRoomsReq.class, GetFollowRoomsRes.class, 21000));
    }

    private static void f0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetFriendRequestReq.class, new a("net.ihago.room.srv.follow", "FRelation", "GetFriendRequest", GetFriendRequestReq.class, GetFriendRequestRes.class, 21000));
        r0.put(GetActChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetActChannels", GetActChannelsReq.class, GetActChannelsRes.class, 21000));
        r0.put(GetSitdownApplyListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetSitdownApplyList", GetSitdownApplyListReq.class, GetSitdownApplyListRes.class, 21000));
        r0.put(GetHotEmojReq.class, new a("net.ihago.im.srv.emoji", "Emoji", "GetHotEmoji", GetHotEmojReq.class, GetHotEmojRes.class, 21000));
        r0.put(GetMemberLvStatisticsInfoReq.class, new a("net.ihago.money.api.family", "Family", "GetMemberLvStatisticsInfo", GetMemberLvStatisticsInfoReq.class, GetMemberLvStatisticsInfoRes.class, 21000));
        r0.put(GetRadioRoomReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetRadioRoom", GetRadioRoomReq.class, GetRadioRoomRes.class, 21000));
        r0.put(CancelReq.class, new a("net.ihago.channel.srv.callact", "Callact", "Cancel", CancelReq.class, CancelRes.class, 21000));
        r0.put(net.ihago.money.api.spinach.CancelReq.class, new a("net.ihago.money.api.spinach", "Spinach", "Cancel", net.ihago.money.api.spinach.CancelReq.class, net.ihago.money.api.spinach.CancelRes.class, 21000));
        r0.put(GetGlobalTabCountryListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetGlobalTabCountryList", GetGlobalTabCountryListReq.class, GetGlobalTabCountryListRes.class, 21000));
        r0.put(ReceiveAwardReq.class, new a("net.ihago.channel.srv.callact", "Callact", "ReceiveAward", ReceiveAwardReq.class, ReceiveAwardRes.class, 21000));
        r0.put(ThanksReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "Thanks", ThanksReq.class, ThanksRes.class, 21000));
        r0.put(FollowReq.class, new a("net.ihago.channel.srv.follow", "Follow", "Follow", FollowReq.class, FollowRes.class, 21000));
        r0.put(LeaveAnchorQueueReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "LeaveAnchorQueue", LeaveAnchorQueueReq.class, LeaveAnchorQueueRes.class, 21000));
    }

    private static void f1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetBookOngoingInfoReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetBookOngoingInfo", GetBookOngoingInfoReq.class, GetBookOngoingInfoRes.class, 21000));
        r0.put(QueryAccountClaimReq.class, new a("net.ihago.ymicro.srv.uaasadmin", "UaasCSClient", "QueryAccountClaim", QueryAccountClaimReq.class, QueryAccountClaimResp.class, 21000));
        r0.put(GetSpecialTaskInfoReq.class, new a("net.ihago.act.api.cointaskcenter", "CoinTaskCenterService", "GetSpecialTaskInfo", GetSpecialTaskInfoReq.class, GetSpecialTaskInfoRsp.class, 21000));
        r0.put(GetFamilyModifyLimitReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetFamilyModifyLimit", GetFamilyModifyLimitReq.class, GetFamilyModifyLimitRes.class, 21000));
        r0.put(ReportSharedRecordReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "ReportSharedRecord", ReportSharedRecordReq.class, ReportSharedRecordRes.class, 21000));
        r0.put(GetCoinConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetCoinConfig", GetCoinConfigReq.class, GetCoinConfigRsp.class, 20000));
        r0.put(SpamUserPunishReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "SpamUserPunish", SpamUserPunishReq.class, SpamUserPunishRes.class, 21000));
        r0.put(GetApplyCountReq.class, new a("net.ihago.money.api.couples", "Couples", "GetApplyCount", GetApplyCountReq.class, GetApplyCountRes.class, 21000));
        r0.put(SetTopPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SetTopPost", SetTopPostReq.class, SetTopPostRes.class, 21000));
        r0.put(PullFollowMostActiveRoomReq.class, new a("net.ihago.base.api.redpoint", "Redpoint", "PullFollowActiveRoom", PullFollowMostActiveRoomReq.class, PullFollowMostActiveRoomRsp.class, 21000));
        r0.put(GetMemberLabelReq.class, new a("net.ihago.money.api.family", "Family", "GetMemberLabel", GetMemberLabelReq.class, GetMemberLabelRes.class, 21000));
        r0.put(MakeFriendReq.class, new a("net.ihago.room.srv.follow", "FRelation", "MakeFriend", MakeFriendReq.class, MakeFriendRes.class, 21000));
        r0.put(GetNearbyChannelPanelReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetNearbyChannelPanel", GetNearbyChannelPanelReq.class, GetNearbyChannelPanelResp.class, 21000));
    }

    private static void g() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(AddActivityConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddActivityConfig", AddActivityConfigReq.class, AddActivityConfigRsp.class, 20000));
        r0.put(GetTypeConfsReq.class, new a("net.ihago.money.api.fans", "Fans", "GetTypeConfs", GetTypeConfsReq.class, GetTypeConfsRes.class, 21000));
        r0.put(GetMaterialReq.class, new a("net.ihago.money.api.diyshirt", "Diyshirt", "GetMaterial", GetMaterialReq.class, GetMaterialRes.class, 21000));
        r0.put(FreezeSeatReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "FreezeSeat", FreezeSeatReq.class, FreezeSeatRes.class, 21000));
        r0.put(CheckUserAccountReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "CheckUserAccount", CheckUserAccountReq.class, CheckUserAccountRsp.class, 21000));
        r0.put(GetKTVChannelPanelReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetKTVChannelPanel", GetKTVChannelPanelReq.class, GetKTVChannelPanelResp.class, 21000));
        r0.put(GetBannerInfoByActIdReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetBannerInfoByActId", GetBannerInfoByActIdReq.class, GetBannerInfoByActIdRsp.class, 21000));
        r0.put(UpgradeQuickReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "UpgradeQuick", UpgradeQuickReq.class, UpgradeQuickRes.class, 21000));
        r0.put(ListSquareVideoReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ListSquareVideo", ListSquareVideoReq.class, ListSquareVideoRes.class, 21000));
        r0.put(GetQAReq.class, new a("net.ihago.base.srv.questionnaire", "Question", "GetQA", GetQAReq.class, GetQARes.class, 21000));
        r0.put(RandomMatchReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "RandomMatch", RandomMatchReq.class, RandomMatchRes.class, 21000));
        r0.put(ReportEndReq.class, new a("net.ihago.money.api.truthordare", "Truthordare", "ReportEnd", ReportEndReq.class, ReportEndRsp.class, 21000));
    }

    private static void g0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ReportGameConveneStatusReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "ReportGameConveneStatus", ReportGameConveneStatusReq.class, ReportGameConveneStatusRes.class, 21000));
        r0.put(GetTabByCatIdReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetTabByCatId", GetTabByCatIdReq.class, GetTabByCatIdRes.class, 21000));
        r0.put(GetSearchRecommendChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetSearchRecommendChannels", GetSearchRecommendChannelsReq.class, GetSearchRecommendChannelsRes.class, 21000));
        r0.put(GetLottoBarrageReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetLottoBarrage", GetLottoBarrageReq.class, GetLottoBarrageRsp.class, 20000));
        r0.put(GetHomeChannelsReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetHomeChannels", GetHomeChannelsReq.class, GetHomeChannelsRes.class, 21000));
        r0.put(BuyMatchCountReq.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "BuyMatchCount", BuyMatchCountReq.class, BuyMatchCountRes.class, 21000));
        r0.put(DeleteKTVDraftReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "DeleteKTVDraft", DeleteKTVDraftReq.class, DeleteKTVDraftRes.class, 21000));
        r0.put(GetTopImChannelsRequest.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetTopImChannels", GetTopImChannelsRequest.class, GetTopImChannelsResponse.class, 21000));
        r0.put(GetLiveRecTabChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetLiveRecTabChannels", GetLiveRecTabChannelsReq.class, GetLiveRecTabChannelsRes.class, 21000));
        r0.put(GetTaskRecordsReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetTaskRecords", GetTaskRecordsReq.class, GetTaskRecordsRsp.class, 20000));
        r0.put(ResultPageReq.class, new a("net.ihago.activity.srv.mpl", "MPL", "ResultPage", ResultPageReq.class, ResultPageRes.class, 21000));
        r0.put(GetBriefReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetBrief", GetBriefReq.class, GetBriefRes.class, 21000));
        r0.put(HoldSeatReq.class, new a("net.ihago.money.api.interact", "Interact", "HoldSeat", HoldSeatReq.class, HoldSeatRes.class, 21000));
        r0.put(ListActivityConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "ListActivityConfig", ListActivityConfigReq.class, ListActivityConfigRsp.class, 20000));
        r0.put(BossDelActivityReq.class, new a("net.ihago.room.srv.navigationbar", "Navigationbar", "BossDelActivity", BossDelActivityReq.class, BossDelActivityRes.class, 21000));
    }

    private static void g1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SendActivityConfigPushReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "SendActivityConfigPush", SendActivityConfigPushReq.class, SendActivityConfigPushRsp.class, 20000));
        r0.put(AddDiyPushPrivilegesReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AddDiyPushPrivileges", AddDiyPushPrivilegesReq.class, AddDiyPushPrivilegesRes.class, 21000));
        r0.put(GetTagChannelsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTagChannels", GetTagChannelsReq.class, GetTagChannelsRes.class, 21000));
        r0.put(DiscoverPeopleReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "DiscoverPeople", DiscoverPeopleReq.class, DiscoverPeopleRes.class, 21000));
        r0.put(BatchPublishReq.class, new a("net.ihago.money.api.cevent", "Publisher", "BatchPublish", BatchPublishReq.class, BatchPublishRes.class, 21000));
        r0.put(PullFriendsRangeReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullFriendsRange", PullFriendsRangeReq.class, PullFriendsRangeRes.class, 21000));
        r0.put(ApplyListReq.class, new a("net.ihago.money.api.couples", "Couples", "ApplyList", ApplyListReq.class, ApplyListRes.class, 21000));
        r0.put(UserTermOwnConSongListReq.class, new a("net.ihago.ktv.api.biz", "Biz", "UserTermOwnConSongList", UserTermOwnConSongListReq.class, UserTermOwnConSongListRes.class, 21000));
        r0.put(GetDeepLinkRecListReq.class, new a("net.ihago.money.api.dressup", "Dressup", "GetDeepLinkRecList", GetDeepLinkRecListReq.class, GetDeepLinkRecListRes.class, 21000));
        r0.put(PullPostingToolMusicListOfGenresReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "PullPostingToolMusicListOfGenres", PullPostingToolMusicListOfGenresReq.class, PullPostingToolMusicListOfGenresRes.class, 21000));
        r0.put(GetUserBannersByIdsReq.class, new a("net.ihago.money.api.appconfigcenter", "AdvertiseConfigService", "GetUserBannersByIds", GetUserBannersByIdsReq.class, GetUserBannersByIdsRes.class, 20000));
        r0.put(ServerGetGameServerInfoReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerGetGameServerInfo", ServerGetGameServerInfoReq.class, ServerGetGameServerInfoRes.class, 21000));
        r0.put(GetRedGemStoneHorseRacesReq.class, new a("net.ihago.rec.srv.home", "Home", "GetRedGemStoneHorseRaces", GetRedGemStoneHorseRacesReq.class, GetRedGemStoneHorseRacesRes.class, 21000));
        r0.put(GetPermitReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetPermit", GetPermitReq.class, GetPermitRes.class, 21000));
    }

    private static void h() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetFollowTabMoreReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetFollowTabMore", GetFollowTabMoreReq.class, GetFollowTabMoreRes.class, 21000));
        r0.put(GetThemesReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "GetThemes", GetThemesReq.class, GetThemesRes.class, 21000));
        r0.put(GetAllChannels4RecommendReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetAllChannels4Recommend", GetAllChannels4RecommendReq.class, GetAllChannels4RecommendRes.class, 21000));
        r0.put(GetRankListReq.class, new a("net.ihago.recommend.api.discovery", "Discovery", "GetRankList", GetRankListReq.class, GetRankListRes.class, 21000));
        r0.put(net.ihago.ymicro.api.pkgameactivity.GetRankListReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetRankList", net.ihago.ymicro.api.pkgameactivity.GetRankListReq.class, net.ihago.ymicro.api.pkgameactivity.GetRankListRes.class, 21000));
        r0.put(ListRecommendedFamiliesReq.class, new a("net.ihago.recommend.api.family", "RecFamily", "ListRecommendedFamilies", ListRecommendedFamiliesReq.class, ListRecommendedFamiliesRes.class, 21000));
        r0.put(GetAlbumInfoReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetAlbumInfo", GetAlbumInfoReq.class, GetAlbumInfoRes.class, 21000));
        r0.put(GetRankFirstPersonReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "GetRankFirstPerson", GetRankFirstPersonReq.class, GetRankFirstPersonRes.class, 21000));
        r0.put(StartPkReq.class, new a("net.ihago.channel.srv.innerpk", "Innerpk", "StartPk", StartPkReq.class, StartPkRes.class, 21000));
        r0.put(RandomRecomReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "RandomRecom", RandomRecomReq.class, RandomRecomRes.class, 21000));
        r0.put(GetResourceConfigReq.class, new a("net.ihago.money.api.busitask", "Busitask", "GetResourceConfig", GetResourceConfigReq.class, GetResourceConfigRes.class, 21000));
        r0.put(DeleteReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "Delete", DeleteReq.class, DeleteRes.class, 21000));
        r0.put(net.ihago.channel.srv.callact.DeleteReq.class, new a("net.ihago.channel.srv.callact", "Callact", "Delete", net.ihago.channel.srv.callact.DeleteReq.class, net.ihago.channel.srv.callact.DeleteRes.class, 21000));
    }

    private static void h0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SetFollowReq.class, new a("net.ihago.room.srv.follow", "Follow", "SetFollow", SetFollowReq.class, SetFollowRes.class, 20000));
        r0.put(GetMultiVideoMainPageReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetMultiVideoMainPage", GetMultiVideoMainPageReq.class, GetMultiVideoMainPageRes.class, 21000));
        r0.put(BookingPartyReq.class, new a("net.ihago.money.api.familyparty", "FamilyParty", "BookingParty", BookingPartyReq.class, BookingPartyRes.class, 21000));
        r0.put(ShareCallBackReq.class, new a("net.ihago.activity.srv.baseactivity", "BaseActivity", "ShareCallBack", ShareCallBackReq.class, ShareCallBackRes.class, 21000));
        r0.put(GetGangupRoomListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetGangupRoomList", GetGangupRoomListReq.class, GetGangupRoomListRes.class, 21000));
        r0.put(SetDigestPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SetDigestPost", SetDigestPostReq.class, SetDigestPostRes.class, 21000));
        r0.put(SetAutoSayHiTemplateReq.class, new a("net.ihago.channel.srv.edge", "HighPotential", "SetAutoSayHiTemplate", SetAutoSayHiTemplateReq.class, SetAutoSayHiTemplateRes.class, 21000));
        r0.put(GetQuickEntryInfoReq.class, new a("net.ihago.money.api.interact", "Interact", "GetQuickEntryInfo", GetQuickEntryInfoReq.class, GetQuickEntryInfoRes.class, 21000));
        r0.put(GetChallengeConfigReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "GetChallengeConfig", GetChallengeConfigReq.class, GetChallengeConfigRes.class, 21000));
        r0.put(GetLottoEnterCardInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetLottoEnterCardInfo", GetLottoEnterCardInfoReq.class, GetLottoEnterCardInfoRsp.class, 20000));
        r0.put(GetRecommandGamesFor33700Req.class, new a("net.ihago.rec.srv.home", "Home", "GetRecommandGamesFor33700", GetRecommandGamesFor33700Req.class, GetRecommandGamesFor33700Res.class, 21000));
        r0.put(ServerGetAllGamesMultiLangsReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerGetAllGamesMultiLangs", ServerGetAllGamesMultiLangsReq.class, ServerGetAllGamesMultiLangsRes.class, 21000));
    }

    private static void h1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(net.ihago.channel.srv.paidshow.GetPermitReq.class, new a("net.ihago.channel.srv.paidshow", "Paidshow", "GetPermit", net.ihago.channel.srv.paidshow.GetPermitReq.class, net.ihago.channel.srv.paidshow.GetPermitRes.class, 21000));
        r0.put(UpdateWishReq.class, new a("net.ihago.money.api.giftwish", "Giftwish", "UpdateWish", UpdateWishReq.class, UpdateWishRes.class, 21000));
        r0.put(GetGameMastersReq.class, new a("net.ihago.recommend.api.discovery", "Discovery", "GetGameMasters", GetGameMastersReq.class, GetGameMastersRes.class, 21000));
        r0.put(GetBagCommodityReq.class, new a("net.ihago.money.api.financecenter", "BagApi", "GetBagCommodity", GetBagCommodityReq.class, GetBagCommodityRes.class, 21000));
        r0.put(SendFamilyCallMsgReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SendFamilyCallMsg", SendFamilyCallMsgReq.class, SendFamilyCallMsgRes.class, 21000));
        r0.put(AcceptInvitationReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "AcceptInvitation", AcceptInvitationReq.class, AcceptInvitationRes.class, 21000));
        r0.put(GetMatchPageInfoReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetMatchPageInfo", GetMatchPageInfoReq.class, GetMatchPageInfoRes.class, 21000));
        r0.put(SetScreenCaptureLimitReq.class, new a("net.ihago.channel.srv.edge", "Edge", "SetScreenCaptureLimit", SetScreenCaptureLimitReq.class, SetScreenCaptureLimitRes.class, 21000));
        r0.put(net.ihago.channel.srv.innerpk.GetEntryReq.class, new a("net.ihago.channel.srv.innerpk", "Innerpk", "GetEntry", net.ihago.channel.srv.innerpk.GetEntryReq.class, net.ihago.channel.srv.innerpk.GetEntryRes.class, 21000));
        r0.put(net.ihago.gangup.api.mission.GetEntryReq.class, new a("net.ihago.gangup.api.mission", "GupMission", "GetEntry", net.ihago.gangup.api.mission.GetEntryReq.class, net.ihago.gangup.api.mission.GetEntryRes.class, 21000));
        r0.put(net.ihago.money.api.busitask.GetEntryReq.class, new a("net.ihago.money.api.busitask", "Busitask", "GetEntry", net.ihago.money.api.busitask.GetEntryReq.class, net.ihago.money.api.busitask.GetEntryRes.class, 21000));
        r0.put(net.ihago.share.api.promoter.GetEntryReq.class, new a("net.ihago.share.api.promoter", "Promoter", "GetEntry", net.ihago.share.api.promoter.GetEntryReq.class, net.ihago.share.api.promoter.GetEntryRes.class, 21000));
        r0.put(GetClearUserScoreRecordReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetClearUserScoreRecord", GetClearUserScoreRecordReq.class, GetClearUserScoreRecordRes.class, 21000));
        r0.put(BatchPurchaseReq.class, new a("net.ihago.money.api.dressup", "Dressup", "BatchPurchase", BatchPurchaseReq.class, BatchPurchaseRes.class, 21000));
    }

    private static void i() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetTimeRanksReq.class, new a("net.ihago.money.api.family", "Family", "GetTimeRanks", GetTimeRanksReq.class, GetTimeRansRes.class, 21000));
        r0.put(KickTeamUserReq.class, new a("net.ihago.money.api.fleettask", "Fleettask", "KickTeamUser", KickTeamUserReq.class, KickTeamUserRes.class, 21000));
        r0.put(GetH5ListReq.class, new a("net.ihago.base.api.entry", "Entry", "GetH5List", GetH5ListReq.class, GetH5ListRes.class, 21000));
        r0.put(GetRecommendedDressupReq.class, new a("net.ihago.money.api.dressup", "Dressup", "GetRecommendedDressup", GetRecommendedDressupReq.class, GetRecommendedDressupRes.class, 21000));
        r0.put(StartPaidShowReq.class, new a("net.ihago.channel.srv.paidshow", "Paidshow", "StartPaidShow", StartPaidShowReq.class, StartPaidShowRes.class, 21000));
        r0.put(GetSongListReq.class, new a("net.ihago.room.srv.micup", "MicUP", "GetSongList", GetSongListReq.class, GetSongListRes.class, 21000));
        r0.put(ReportReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "Report", ReportReq.class, ReportRes.class, 21000));
        r0.put(GetRoomKaraokeInfoReq.class, new a("net.ihago.ktv.api.biz", "Biz", "GetRoomKaraokeInfo", GetRoomKaraokeInfoReq.class, GetRoomKaraokeInfoRsp.class, 20000));
        r0.put(RemFavorsReq.class, new a("net.ihago.im.srv.emoji", "Emoji", "RemFavors", RemFavorsReq.class, RemFavorsRes.class, 21000));
        r0.put(CancelFamilyCreateTogetherInviteReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "CancelFamilyCreateTogetherInvite", CancelFamilyCreateTogetherInviteReq.class, CancelFamilyCreateTogetherInviteRes.class, 21000));
        r0.put(GetMyCouponsReq.class, new a("net.ihago.money.api.dressup", "Dressup", "GetMyCoupons", GetMyCouponsReq.class, GetMyCouponsRes.class, 21000));
        r0.put(SelectFriendReq.class, new a("net.ihago.room.srv.makefriend", "Friend", "SelectFriend", SelectFriendReq.class, SelectFriendRes.class, 21000));
    }

    private static void i0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SayHiReq.class, new a("net.ihago.channel.srv.edge", "HighPotential", "SayHi", SayHiReq.class, SayHiRes.class, 21000));
        r0.put(net.ihago.room.srv.micup.GetRoundInfoReq.class, new a("net.ihago.room.srv.micup", "MicUP", "GetRoundInfo", net.ihago.room.srv.micup.GetRoundInfoReq.class, net.ihago.room.srv.micup.GetRoundInfoRes.class, 21000));
        r0.put(ReadyReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "Ready", ReadyReq.class, ReadyRes.class, 21000));
        r0.put(GetSquarePostsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetSquarePosts", GetSquarePostsReq.class, GetSquarePostsRes.class, 21000));
        r0.put(UpdateChannelWhiteListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "UpdateChannelWhiteList", UpdateChannelWhiteListReq.class, UpdateChannelWhiteListRes.class, 21000));
        r0.put(ChangeChannelOwnerReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ChangeChannelOwner", ChangeChannelOwnerReq.class, ChangeChannelOwnerRes.class, 21000));
        r0.put(GetActivityPersonalPageReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetActivityPersonalPage", GetActivityPersonalPageReq.class, GetActivityPersonalPageRes.class, 21000));
        r0.put(StartGameReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "StartGame", StartGameReq.class, StartGameRes.class, 21000));
        r0.put(net.ihago.money.api.hitbymouth.StartGameReq.class, new a("net.ihago.money.api.hitbymouth", "Hitbymouth", "StartGame", net.ihago.money.api.hitbymouth.StartGameReq.class, net.ihago.money.api.hitbymouth.StartGameRes.class, 21000));
        r0.put(net.ihago.money.api.throwthunder.StartGameReq.class, new a("net.ihago.money.api.throwthunder", "Throwthunder", "StartGame", net.ihago.money.api.throwthunder.StartGameReq.class, net.ihago.money.api.throwthunder.StartGameRes.class, 21000));
        r0.put(RemoveCoupleReq.class, new a("net.ihago.money.api.couples", "Couples", "RemoveCouple", RemoveCoupleReq.class, RemoveCoupleRes.class, 21000));
        r0.put(AddActivityJoinNumReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddActivityJoinNum", AddActivityJoinNumReq.class, AddActivityJoinNumRsp.class, 20000));
        r0.put(MgrCloseRenewReq.class, new a("net.ihago.money.api.renew", "Renew", "MgrCloseRenew", MgrCloseRenewReq.class, MgrCloseRenewRes.class, 21000));
        r0.put(GetRoomActsByTsReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetRoomActsByTs", GetRoomActsByTsReq.class, GetRoomActsByTsRes.class, 21000));
    }

    private static void i1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(DelGameInfoReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "DelGameInfo", DelGameInfoReq.class, DelGameInfoRes.class, 21000));
        r0.put(BatchGetSAInfoReq.class, new a("net.ihago.base.api.subaccount", "SubAccount", "BatchGetSAInfo", BatchGetSAInfoReq.class, BatchGetSAInfoResp.class, 21000));
        r0.put(GetInviteLinkValidReq.class, new a("net.ihago.channel.srv.edge", "InviteLink", "GetInviteLinkValid", GetInviteLinkValidReq.class, GetInviteLinkValidRes.class, 21000));
        r0.put(DoAndCheckFuncReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "DoAndCheckFunc", DoAndCheckFuncReq.class, DoAndCheckFuncRes.class, 21000));
        r0.put(ServerFindAllInnerGameReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerFindAllInnerGame", ServerFindAllInnerGameReq.class, ServerFindAllInnerGameRes.class, 21000));
        r0.put(GetPayLevelAndPrivilegeReq.class, new a("net.ihago.money.api.paylevel", "Paylevel", "GetPayLevelAndPrivilege", GetPayLevelAndPrivilegeReq.class, GetPayLevelAndPrivilegeRes.class, 21000));
        r0.put(GetBBSInfringementRecordReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetBBSInfringementRecord", GetBBSInfringementRecordReq.class, GetBBSInfringementRecordRes.class, 21000));
        r0.put(GetFamilyLvInfosReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyLvInfos", GetFamilyLvInfosReq.class, GetFamilyLvInfosRes.class, 21000));
        r0.put(GetPostInfoReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetPostInfo", GetPostInfoReq.class, GetPostInfoRes.class, 21000));
        r0.put(GetReq.class, new a("net.ihago.base.api.entry", "Entry", "Get", GetReq.class, GetRes.class, 21000));
        r0.put(net.ihago.base.srv.questionnaire.GetReq.class, new a("net.ihago.base.srv.questionnaire", "Question", "Get", net.ihago.base.srv.questionnaire.GetReq.class, net.ihago.base.srv.questionnaire.GetRes.class, 21000));
        r0.put(net.ihago.base.srv.ualbum.GetReq.class, new a("net.ihago.base.srv.ualbum", "Ualbum", "Get", net.ihago.base.srv.ualbum.GetReq.class, net.ihago.base.srv.ualbum.GetRes.class, 21000));
        r0.put(net.ihago.channel.srv.callact.GetReq.class, new a("net.ihago.channel.srv.callact", "Callact", "Get", net.ihago.channel.srv.callact.GetReq.class, net.ihago.channel.srv.callact.GetRes.class, 21000));
        r0.put(BatchForceRestartCalculatorReq.class, new a("net.ihago.room.api.calculator", "Calculator", "BatchForceRestartRoomCalculator", BatchForceRestartCalculatorReq.class, BatchForceRestartCalculatorRes.class, 21000));
    }

    private static void j() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SetJoinMicConfigReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetJoinMicConfig", SetJoinMicConfigReq.class, SetJoinMicConfigRes.class, 21000));
        r0.put(DecrUserCoinReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "DecrUserCoin", DecrUserCoinReq.class, DecrUserCoinRsp.class, 20000));
        r0.put(GetMonthRankRewardConfsReq.class, new a("net.ihago.money.api.family", "Family", "GetMonthRankRewardConfs", GetMonthRankRewardConfsReq.class, GetMonthRankRewardConfsRes.class, 21000));
        r0.put(GetEnableFansCInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetEnableFansCInfo", GetEnableFansCInfoReq.class, GetEnableFansCInfoRes.class, 21000));
        r0.put(UpdateDoubleProcessStatusReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "UpdateDoubleProcessStatus", UpdateDoubleProcessStatusReq.class, UpdateDoubleProcessStatusRsp.class, 20000));
        r0.put(SetFurnitureLvShowReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "SetFurnitureLvShow", SetFurnitureLvShowReq.class, SetFurnitureLvShowRes.class, 21000));
        r0.put(GetSongLibTypeReq.class, new a("net.ihago.room.srv.micup", "MicUP", "GetSongLibType", GetSongLibTypeReq.class, GetSongLibTypeRes.class, 21000));
        r0.put(OpenReq.class, new a("net.ihago.money.api.spinach", "Spinach", "Open", OpenReq.class, OpenRes.class, 21000));
        r0.put(GetJoinApplyStatusReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetJoinApplyStatus", GetJoinApplyStatusReq.class, GetJoinApplyStatusRes.class, 21000));
        r0.put(GetNewPublishCountReq.class, new a("net.ihago.channel.srv.friendbcst", "Friendbcst", "GetNewPublishCount", GetNewPublishCountReq.class, GetNewPublishCountRes.class, 21000));
        r0.put(AlgorithmRecomV2Req.class, new a("net.ihago.room.api.rrec", "RoomRec", "AlgorithmRecomV2", AlgorithmRecomV2Req.class, AlgorithmRecomV2Rsp.class, 20000));
        r0.put(GetFamilyRewardReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyReward", GetFamilyRewardReq.class, GetFamilyRewardRes.class, 21000));
        r0.put(IncrSyncLabelReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "IncrSyncLabel", IncrSyncLabelReq.class, IncrSyncLabelRes.class, 21000));
    }

    private static void j0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(BuyGoodsReq.class, new a("net.ihago.money.api.diyshirt", "Diyshirt", "BuyGoods", BuyGoodsReq.class, BuyGoodsRes.class, 21000));
        r0.put(net.ihago.money.api.privilegemall.BuyGoodsReq.class, new a("net.ihago.money.api.privilegemall", "PrivilegeMall", "BuyGoods", net.ihago.money.api.privilegemall.BuyGoodsReq.class, net.ihago.money.api.privilegemall.BuyGoodsRes.class, 21000));
        r0.put(AckNoticeReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AckNotice", AckNoticeReq.class, AckNoticeRes.class, 21000));
        r0.put(UnsealFriendReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "UnsealFriend", UnsealFriendReq.class, UnsealFriendRes.class, 21000));
        r0.put(GetRoomConfigReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "GetRoomConfig", GetRoomConfigReq.class, GetRoomConfigRes.class, 21000));
        r0.put(GetForExternalReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetForExternal", GetForExternalReq.class, GetForExternalRes.class, 21000));
        r0.put(GetIndieGameListReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "GetIndieGameList", GetIndieGameListReq.class, GetIndieGameListRes.class, 21000));
        r0.put(GetChannelRoomShowUIDReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetChannelRoomShowUID", GetChannelRoomShowUIDReq.class, GetChannelRoomShowUIDRes.class, 21000));
        r0.put(GetTeamUpRoomStatusReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "GetTeamUpRoomStatus", GetTeamUpRoomStatusReq.class, GetTeamUpRoomStatusRes.class, 20000));
        r0.put(SelectAFriendSignReq.class, new a("net.ihago.ymicro.srv.cpadvanced", "Cpadvanced", "SelectAFriendSign", SelectAFriendSignReq.class, SelectAFriendSignRes.class, 21000));
        r0.put(NtStoryTabAggregateEntranceReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "NtStoryTabAggregateEntrance", NtStoryTabAggregateEntranceReq.class, NtStoryTabAggregateEntranceRes.class, 21000));
        r0.put(DiscoverGroupReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "DiscoverGroup", DiscoverGroupReq.class, DiscoverGroupRes.class, 21000));
        r0.put(GetRenewReq.class, new a("net.ihago.money.api.renew", "Renew", "GetRenew", GetRenewReq.class, GetRenewRes.class, 21000));
        r0.put(GetPopupInfoReq.class, new a("net.ihago.base.api.gangup", "Gangup", "GetPopupInfo", GetPopupInfoReq.class, GetPopupInfoRes.class, 21000));
        r0.put(GetModuleChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetModuleChannels", GetModuleChannelsReq.class, GetModuleChannelsRes.class, 21000));
        r0.put(GetSongRankReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetSongRank", GetSongRankReq.class, GetSongRankRes.class, 21000));
    }

    private static void j1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetGameConfigReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetGameConfig", GetGameConfigReq.class, GetGameConfigRes.class, 21000));
        r0.put(net.ihago.money.api.hitbymouth.GetGameConfigReq.class, new a("net.ihago.money.api.hitbymouth", "Hitbymouth", "GetGameConfig", net.ihago.money.api.hitbymouth.GetGameConfigReq.class, net.ihago.money.api.hitbymouth.GetGameConfigRes.class, 21000));
        r0.put(net.ihago.omega.api.gamelead.GetGameConfigReq.class, new a("net.ihago.omega.api.gamelead", "Gamelead", "GetGameConfig", net.ihago.omega.api.gamelead.GetGameConfigReq.class, net.ihago.omega.api.gamelead.GetGameConfigRes.class, 21000));
        r0.put(GetGiftConfReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetGiftConf", GetGiftConfReq.class, GetGiftConfRes.class, 21000));
        r0.put(net.ihago.ymicro.srv.cloudgaming.GetGiftConfReq.class, new a("net.ihago.ymicro.srv.cloudgaming", "Cloudgaming", "GetGiftConf", net.ihago.ymicro.srv.cloudgaming.GetGiftConfReq.class, net.ihago.ymicro.srv.cloudgaming.GetGiftConfRes.class, 21000));
        r0.put(GetFamilyTimeMembersReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyTimeMembers", GetFamilyTimeMembersReq.class, GetFamilyTimeMembersRes.class, 21000));
        r0.put(GetCategoryChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetCategoryChannels", GetCategoryChannelsReq.class, GetCategoryChannelsRes.class, 21000));
        r0.put(PunishReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "Punish", PunishReq.class, PunishRes.class, 21000));
        r0.put(GetBackgroundListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetBackgroundList", GetBackgroundListReq.class, GetBackgroundListRes.class, 21000));
        r0.put(GetRecommendListReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetRecommendList", GetRecommendListReq.class, GetRecommendListRes.class, 21000));
        r0.put(GetPostToolGuideReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetPostToolGuide", GetPostToolGuideReq.class, GetPostToolGuideRes.class, 21000));
        r0.put(IndexPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "IndexPost", IndexPostReq.class, IndexPostRes.class, 21000));
        r0.put(ReportUserMinimizeReq.class, new a("net.ihago.money.api.floatingwindow", "FloatingWindow", "ReportUserMinimize", ReportUserMinimizeReq.class, ReportUserMinimizeRes.class, 21000));
        r0.put(GetLottoUserRecordReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetLottoUserRecord", GetLottoUserRecordReq.class, GetLottoUserRecordRsp.class, 20000));
        r0.put(GetAwardConfigReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetAwardConfig", GetAwardConfigReq.class, GetAwardConfigRes.class, 21000));
    }

    private static void k() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(UpdateReportRecordMemoReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "UpdateReportRecordMemo", UpdateReportRecordMemoReq.class, UpdateReportRecordMemoRes.class, 21000));
        r0.put(GetTryOnReq.class, new a("net.ihago.money.api.ad3d", "Ad3D", "GetTryOn", GetTryOnReq.class, GetTryOnRes.class, 21000));
        r0.put(GetStarryInfoReq.class, new a("net.ihago.money.api.starry", "Starry", "GetStarryInfo", GetStarryInfoReq.class, GetStarryInfoRes.class, 21000));
        r0.put(TestNewUserPushReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TestNewUserPush", TestNewUserPushReq.class, TestNewUserPushRsp.class, 20000));
        r0.put(GetMemberListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMemberList", GetMemberListReq.class, GetMemberListRes.class, 21000));
        r0.put(ExchangeItemReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "ExchangeItem", ExchangeItemReq.class, ExchangeItemRsp.class, 20000));
        r0.put(GetAllLabelMetasReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetAllLabelMetas", GetAllLabelMetasReq.class, GetAllLabelMetasRes.class, 21000));
        r0.put(GetCoffersReq.class, new a("net.ihago.money.api.family", "Coffers", "GetCoffers", GetCoffersReq.class, GetCoffersRes.class, 21000));
        r0.put(GetUserGreetChatCondReq.class, new a("net.ihago.ymicro.srv.greetchat", "Greetchat", "GetUserGreetChatCond", GetUserGreetChatCondReq.class, GetUserGreetChatCondRes.class, 21000));
        r0.put(InquireLabelReq.class, new a("net.ihago.money.api.newuserlabel", "Newuserlabel", "InquireLabel", InquireLabelReq.class, InquireLabelRes.class, 21000));
        r0.put(KaraokeSongDragSortReq.class, new a("net.ihago.ktv.api.biz", "Biz", "KaraokeSongDragSort", KaraokeSongDragSortReq.class, KaraokeSongDragSortRes.class, 21000));
        r0.put(SetVideoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetVideo", SetVideoReq.class, SetVideoRes.class, 21000));
        r0.put(GetPlaymateReq.class, new a("net.ihago.room.api.rrec", "Meetup", "GetPlaymate", GetPlaymateReq.class, GetPlaymateRes.class, 21000));
        r0.put(GetMyTopCInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMyTopCInfo", GetMyTopCInfoReq.class, GetMyTopCInfoRes.class, 21000));
        r0.put(GetLatestRecvReq.class, new a("net.ihago.money.api.dressup", "Dressup", "GetLatestRecv", GetLatestRecvReq.class, GetLatestRecvRes.class, 21000));
    }

    private static void k0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetEntranceConfigReq.class, new a("net.ihago.anchor.api.broker2", "AppService", "GetEntranceConfig", GetEntranceConfigReq.class, GetEntranceConfigRes.class, 21000));
        r0.put(GetGiftEffectConfsReq.class, new a("net.ihago.money.api.privilege", "GiftEffect", "GetGiftEffectConfs", GetGiftEffectConfsReq.class, GetGiftEffectConfsRes.class, 21000));
        r0.put(net.ihago.money.api.privilegemall.GetEntranceConfigReq.class, new a("net.ihago.money.api.privilegemall", "PrivilegeMall", "GetEntranceConfig", net.ihago.money.api.privilegemall.GetEntranceConfigReq.class, net.ihago.money.api.privilegemall.GetEntranceConfigRes.class, 21000));
        r0.put(FreeGiftGetLimitReq.class, new a("net.ihago.active.api.activity", "Active", "FreeGiftGetLimit", FreeGiftGetLimitReq.class, FreeGiftGetLimitRes.class, 20000));
        r0.put(GetPersonalCenterInfoReq.class, new a("net.ihago.money.api.userlevel", "Userlevel", "GetPersonalCenterInfo", GetPersonalCenterInfoReq.class, GetPersonalCenterInfoRes.class, 21000));
        r0.put(GetPropLevelsReq.class, new a("net.ihago.act.api.luckygift", "AppLuckyGift", "GetPropLevels", GetPropLevelsReq.class, GetPropLevelsRes.class, 21000));
        r0.put(CheckDiamondNotifyReq.class, new a("net.ihago.diamond.srv.share", "DiamondShare", "CheckDiamondNotify", CheckDiamondNotifyReq.class, CheckDiamondNotifyRes.class, 21000));
        r0.put(GetGiftEffectsReq.class, new a("net.ihago.money.api.privilege", "GiftEffect", "GetGiftEffects", GetGiftEffectsReq.class, GetGiftEffectsRes.class, 21000));
        r0.put(GetCurrencyReq.class, new a("net.ihago.diamond.srv.share", "DiamondShare", "GetCurrency", GetCurrencyReq.class, GetCurrencyRes.class, 21000));
        r0.put(GetRoomCalculatorReq.class, new a("net.ihago.room.api.calculator", "Calculator", "GetRoomCalculator", GetRoomCalculatorReq.class, GetRoomCalculatorRes.class, 21000));
        r0.put(GetActivityBannerInfoReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetActivityBannerInfo", GetActivityBannerInfoReq.class, GetActivityBannerInfoRsp.class, 20000));
        r0.put(GetRoomCalculatorConfigReq.class, new a("net.ihago.room.api.calculator", "Calculator", "GetRoomCalculatorConfig", GetRoomCalculatorConfigReq.class, GetRoomCalculatorConfigRes.class, 21000));
        r0.put(GetRouletteConfigRequest.class, new a("net.ihago.room.api.bigemoji", "BigEmoji", "GetRouletteConfig", GetRouletteConfigRequest.class, GetRouletteConfigResponse.class, 20000));
        r0.put(net.ihago.money.api.redpacket.GetEntranceConfigReq.class, new a("net.ihago.money.api.redpacket", "Redpacket", "GetEntranceConfig", net.ihago.money.api.redpacket.GetEntranceConfigReq.class, net.ihago.money.api.redpacket.GetEntranceConfigRes.class, 21000));
        r0.put(GetSeatPrivilegeCouplesReq.class, new a("net.ihago.money.api.couples", "Couples", "GetSeatPrivilegeCouples", GetSeatPrivilegeCouplesReq.class, GetSeatPrivilegeCouplesRes.class, 21000));
        r0.put(net.ihago.room.srv.micqueue.GetConfigReq.class, new a("net.ihago.room.srv.micqueue", "Micqueue", "GetConfig", net.ihago.room.srv.micqueue.GetConfigReq.class, net.ihago.room.srv.micqueue.GetConfigRes.class, 21000));
    }

    private static void k1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ClickPushReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ClickPush", ClickPushReq.class, ClickPushRes.class, 21000));
        r0.put(GetUserHomePageAccessRecordsReq.class, new a("net.ihago.base.api.accessrecords", "AccessRecords", "GetUserHomePageAccessRecords", GetUserHomePageAccessRecordsReq.class, GetUserHomePageAccessRecordsRsp.class, 21000));
        r0.put(GetRankInfoReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetRankInfo", GetRankInfoReq.class, GetRankInfoRes.class, 21000));
        r0.put(PullDiscoverUsersReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "PullDiscoverUsers", PullDiscoverUsersReq.class, PullDiscoverUsersRes.class, 21000));
        r0.put(GetSampleSkinConfReq.class, new a("net.ihago.ymicro.srv.gamemall", "GameMallConf", "GetSampleSkinConf", GetSampleSkinConfReq.class, GetSampleSkinConfRes.class, 21000));
        r0.put(GetPartyMastersReq.class, new a("net.ihago.recommend.api.discovery", "Discovery", "GetPartyMasters", GetPartyMastersReq.class, GetPartyMastersRes.class, 21000));
        r0.put(GetAdminCpInfosReq.class, new a("net.ihago.money.api.couples", "Couples", "GetAdminCpInfos", GetAdminCpInfosReq.class, GetAdminCpInfosRes.class, 21000));
        r0.put(StartPublishResultReq.class, new a("net.ihago.room.srv.makefriend", "Friend", "StartPublishResult", StartPublishResultReq.class, StartPublishResultRes.class, 21000));
        r0.put(GetTreasureConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetTreasureConfig", GetTreasureConfigReq.class, GetTreasureConfigRsp.class, 20000));
        r0.put(SelectJoinMicQueueReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SelectJoinMicQueue", SelectJoinMicQueueReq.class, SelectJoinMicQueueRes.class, 21000));
        r0.put(GetRoomGameStatusReq.class, new a("net.ihago.ymicro.srv.cloudgaming", "Cloudgaming", "GetRoomGameStatus", GetRoomGameStatusReq.class, GetRoomGameStatusRes.class, 21000));
        r0.put(GetRoomActsReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetRoomActs", GetRoomActsReq.class, GetRoomActsRes.class, 21000));
        r0.put(GetBoardReq.class, new a("net.ihago.room.srv.micup", "MicUP", "GetBoard", GetBoardReq.class, GetBoardRes.class, 21000));
        r0.put(GetPickMeCharmValueReq.class, new a("net.ihago.room.api.calculator", "Calculator", "GetPickMeCharmValue", GetPickMeCharmValueReq.class, GetPickMeCharmValueRes.class, 21000));
        r0.put(GetThemeSummaryReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "GetThemeSummary", GetThemeSummaryReq.class, GetThemeSummaryRes.class, 21000));
        r0.put(GetNewMallReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetNewMall", GetNewMallReq.class, GetNewMallRes.class, 20000));
    }

    private static void l() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ReportPKInvitationReq.class, new a("net.ihago.game.srv.result", "GameResult", "ReportPKInvitation", ReportPKInvitationReq.class, ReportPKInvitationRes.class, 21000));
        r0.put(GetSummaryReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetSummary", GetSummaryReq.class, GetSummaryRes.class, 21000));
        r0.put(GetCpMicEffectConfigReq.class, new a("net.ihago.money.api.micwave", "Micwave", "GetCpMicEffectConfig", GetCpMicEffectConfigReq.class, GetCpMicEffectConfigRes.class, 21000));
        r0.put(SetChannelActivityInfoReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "SetChannelActivityInfo", SetChannelActivityInfoReq.class, SetChannelActivityInfoRsp.class, 21000));
        r0.put(BatchGetCommodityTabReq.class, new a("net.ihago.money.api.globalmetadata", "CommodityTabApi", "BatchGetCommodityTab", BatchGetCommodityTabReq.class, BatchGetCommodityTabRes.class, 21000));
        r0.put(AddFavorReq.class, new a("net.ihago.im.srv.emoji", "Emoji", "AddFavor", AddFavorReq.class, AddFavorRes.class, 21000));
        r0.put(GetOnlinesReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetOnlines", GetOnlinesReq.class, GetOnlinesRes.class, 21000));
        r0.put(GetAnchorLevelUpgradeReq.class, new a("net.ihago.money.api.anchorlevel", "Anchorlevel", "GetAnchorLevelUpgrade", GetAnchorLevelUpgradeReq.class, GetAnchorLevelUpgradeRes.class, 21000));
        r0.put(ChallengeReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "Challenge", ChallengeReq.class, ChallengeRes.class, 21000));
        r0.put(GetTagSquareReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTagSquare", GetTagSquareReq.class, GetTagSquareRes.class, 21000));
        r0.put(GetDropPropsReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetDropProps", GetDropPropsReq.class, GetDropPropsRes.class, 21000));
    }

    private static void l0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetRuleInfoReq.class, new a("net.ihago.money.api.couples", "Couples", "GetRuleInfo", GetRuleInfoReq.class, GetRuleInfoRes.class, 21000));
        r0.put(GetRoomCpMicEffectReq.class, new a("net.ihago.money.api.micwave", "Micwave", "GetRoomCpMicEffect", GetRoomCpMicEffectReq.class, GetRoomCpMicEffectRes.class, 21000));
        r0.put(LockSeatReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "LockSeat", LockSeatReq.class, LockSeatRes.class, 21000));
        r0.put(GetActivityInfoReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetActivityInfo", GetActivityInfoReq.class, GetActivityInfoRes.class, 21000));
        r0.put(GetDanConfReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetDanConf", GetDanConfReq.class, GetDanConfRes.class, 21000));
        r0.put(AcceptSitdownReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AcceptSitdown", AcceptSitdownReq.class, AcceptSitdownRes.class, 21000));
        r0.put(ServerFindValidGameReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerFindValidGame", ServerFindValidGameReq.class, ServerFindValidGameRes.class, 21000));
        r0.put(GetCityUsersReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetCityUsers", GetCityUsersReq.class, GetCityUsersRes.class, 21000));
        r0.put(GetIMCardReq.class, new a("net.ihago.ymicro.api.hmtagmgr", "Hmtagmgr", "GetIMCard", GetIMCardReq.class, GetIMCardRes.class, 21000));
        r0.put(GetFollowTagListReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetFollowTagList", GetFollowTagListReq.class, GetFollowTagListRes.class, 21000));
        r0.put(GetIntegralRecordsReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetIntegralRecords", GetIntegralRecordsReq.class, GetIntegralRecordsRes.class, 21000));
        r0.put(GetUserRevenueRequest.class, new a("net.ihago.money.api.pay", "Pay", "GetUserRevenue", GetUserRevenueRequest.class, GetUserRevenueResponse.class, 20000));
        r0.put(ApplyStickyReq.class, new a("net.ihago.omega.api.stickies", "Stickies", "ApplySticky", ApplyStickyReq.class, ApplyStickyRes.class, 21000));
    }

    private static void l1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(AdminTagListReq.class, new a("net.ihago.rec.srv.usertag", "UserTag", "AdminTagList", AdminTagListReq.class, AdminTagListRes.class, 21000));
        r0.put(PlayGameReq.class, new a("net.ihago.money.api.truthordare", "Truthordare", "PlayGame", PlayGameReq.class, PlayGameRsp.class, 21000));
        r0.put(CreateFavorReq.class, new a("net.ihago.im.srv.emoji", "Emoji", "CreateFavor", CreateFavorReq.class, CreateFavorRes.class, 21000));
        r0.put(ReportCloseLayerReq.class, new a("net.ihago.act.api.lowactive", "NewUserPath", "ReportCloseLayer", ReportCloseLayerReq.class, ReportCloseLayerRsp.class, 21000));
        r0.put(UnsealUserReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "UnsealUser", UnsealUserReq.class, UnsealUserRes.class, 21000));
        r0.put(CheckEntryReq.class, new a("net.ihago.money.api.turntableclg", "Turntableclg", "CheckEntry", CheckEntryReq.class, CheckEntryRes.class, 21000));
        r0.put(BatchGetUserDanReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "BatchGetUserDan", BatchGetUserDanReq.class, BatchGetUserDanRes.class, 21000));
        r0.put(GetFrontPageRoomSummaryReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetFrontpageRoomSummary", GetFrontPageRoomSummaryReq.class, GetFrontPageRoomSummaryResp.class, 21000));
        r0.put(QueueMemberDelReq.class, new a("net.ihago.room.srv.micqueue", "Micqueue", "QueueMemberDel", QueueMemberDelReq.class, QueueMemberDelRes.class, 21000));
        r0.put(ChatRoomEndGameReq.class, new a("net.ihago.chatroom.srv.gameplugin", "Gameplugin", "ChatRoomEndGame", ChatRoomEndGameReq.class, ChatRoomEndGameRes.class, 21000));
        r0.put(UCenterReq.class, new a("net.ihago.money.api.fans_club", "FansClub", "UCenter", UCenterReq.class, UCenterRsp.class, 21000));
        r0.put(PauseReq.class, new a("net.ihago.channel.srv.share", "Share", "Pause", PauseReq.class, PauseRes.class, 21000));
        r0.put(IsWhiteUIDPunishReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "IsWhiteUIDPunish", IsWhiteUIDPunishReq.class, IsWhiteUIDPunishRes.class, 21000));
    }

    private static void m() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ContinueReq.class, new a("net.ihago.channel.srv.share", "Share", "Continue", ContinueReq.class, ContinueRes.class, 21000));
        r0.put(CloseReq.class, new a("net.ihago.money.api.spinach", "Spinach", "Close", CloseReq.class, CloseRes.class, 21000));
        r0.put(UserLevelMickReq.class, new a("net.ihago.ktv.api.biz", "Biz", "UserLevelMick", UserLevelMickReq.class, UserLevelMickRes.class, 21000));
        r0.put(net.ihago.money.api.usercard.GetEntranceConfigReq.class, new a("net.ihago.money.api.usercard", "UserCard", "GetEntranceConfig", net.ihago.money.api.usercard.GetEntranceConfigReq.class, net.ihago.money.api.usercard.GetEntranceConfigRes.class, 21000));
        r0.put(GetRecommendGamesReq.class, new a("net.ihago.game.api.recommend", "Recommend", "GetRecommendGames", GetRecommendGamesReq.class, GetRecommendGamesRsp.class, 21000));
        r0.put(ReportSceneEntryStageTwoReq.class, new a("net.ihago.ymicro.srv.greetchat", "Greetchat", "ReportSceneEntryStageTwo", ReportSceneEntryStageTwoReq.class, ReportSceneEntryStageTwoRes.class, 21000));
        r0.put(InitChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "InitChannels", InitChannelsReq.class, InitChannelsRes.class, 20000));
        r0.put(GetUserFriendSignDetailReq.class, new a("net.ihago.ymicro.srv.cpadvanced", "Cpadvanced", "GetUserFriendSignDetail", GetUserFriendSignDetailReq.class, GetUserFriendSignDetailRes.class, 21000));
        r0.put(GetAllStickiesReq.class, new a("net.ihago.omega.api.stickies", "Stickies", "GetAllStickies", GetAllStickiesReq.class, GetAllStickiesRes.class, 21000));
        r0.put(GetUserPopSubRankPageReq.class, new a("net.ihago.space.ktv.popularity", "Popularity", "GetUserPopSubRankPage", GetUserPopSubRankPageReq.class, GetUserPopSubRankPageRes.class, 21000));
        r0.put(GetTopMembersReq.class, new a("net.ihago.money.api.family", "Family", "GetTopMembers", GetTopMembersReq.class, GetTopMembersRes.class, 21000));
        r0.put(GetMySubAccountInfoReq.class, new a("net.ihago.base.api.subaccount", "SubAccount", "GetMySubAccountInfo", GetMySubAccountInfoReq.class, GetMySubAccountInfoResp.class, 21000));
    }

    private static void m0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetTopicContributorsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTopicContributors", GetTopicContributorsReq.class, GetTopicContributorsRes.class, 21000));
        r0.put(IssueUpdateCoinReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "IssueUpdateCoin", IssueUpdateCoinReq.class, IssueUpdateCoinRsp.class, 20000));
        r0.put(GetPopupMallReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetPopupMall", GetPopupMallReq.class, GetPopupMallRsp.class, 20000));
        r0.put(GetChannelShowRoomReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetChannelShowRoom", GetChannelShowRoomReq.class, GetChannelShowRoomRes.class, 21000));
        r0.put(GetGiveCoinReq.class, new a("net.ihago.money.api.gamecoin", "Gamecoin", "GetGiveCoin", GetGiveCoinReq.class, GetGiveCoinRes.class, 21000));
        r0.put(GetGoodsListReq.class, new a("net.ihago.money.api.diyshirt", "Diyshirt", "GetGoodsList", GetGoodsListReq.class, GetGoodsListRes.class, 21000));
        r0.put(net.ihago.money.api.privilegemall.GetGoodsListReq.class, new a("net.ihago.money.api.privilegemall", "PrivilegeMall", "GetGoodsList", net.ihago.money.api.privilegemall.GetGoodsListReq.class, net.ihago.money.api.privilegemall.GetGoodsListRes.class, 21000));
        r0.put(GetVoteReq.class, new a("net.ihago.money.api.vote", "Vote", "GetVote", GetVoteReq.class, GetVoteRes.class, 21000));
        r0.put(GetFamilyMonthRanksReq.class, new a("net.ihago.money.api.family", "Family", "GetFamilyMonthRanks", GetFamilyMonthRanksReq.class, GetFamilyMonthRanksRes.class, 21000));
        r0.put(GetPartyOnlinesReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetPartyOnlines", GetPartyOnlinesReq.class, GetPartyOnlinesRes.class, 21000));
        r0.put(GetCommonDescForPayLevelReq.class, new a("net.ihago.money.api.paylevel", "Paylevel", "GetCommonDescForPayLevel", GetCommonDescForPayLevelReq.class, GetCommonDescForPayLevelRes.class, 21000));
        r0.put(ExposeReq.class, new a("net.ihago.base.api.entry", "Entry", "Expose", ExposeReq.class, ExposeRes.class, 21000));
        r0.put(GetRoomsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetRooms", GetRoomsReq.class, GetRoomsRes.class, 20000));
        r0.put(ServerGetOutterGameReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerGetOutterGame", ServerGetOutterGameReq.class, ServerGetOutterGameRes.class, 21000));
    }

    private static void m1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(MgrEditTabReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "MgrEditTab", MgrEditTabReq.class, MgrEditTabRes.class, 21000));
        r0.put(UseGamePropReq.class, new a("net.ihago.ymicro.srv.gamemall", "GameMallConf", "UseGameProp", UseGamePropReq.class, UseGamePropRes.class, 21000));
        r0.put(GetCurProductReq.class, new a("net.ihago.money.api.dressup", "Dressup", "GetCurProduct", GetCurProductReq.class, GetCurProductRes.class, 21000));
        r0.put(GetGameExtIconReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameExtIcon", GetGameExtIconReq.class, GetGameExtIconRes.class, 21000));
        r0.put(GetRecommendChannelAfterGameReq.class, new a("net.ihago.act.api.lowactive", "LowActiveService", "GetRecommendChannelAfterGame", GetRecommendChannelAfterGameReq.class, GetRecommendChannelAfterGameRsp.class, 21000));
        r0.put(ReportUserLockStatusReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "ReportUserLockStatus", ReportUserLockStatusReq.class, ReportUserLockStatusRsp.class, 20000));
        r0.put(GetAnchorLevelByUIDReq.class, new a("net.ihago.money.api.anchorlevel", "Anchorlevel", "GetAnchorLevelByUID", GetAnchorLevelByUIDReq.class, GetAnchorLevelByUIDRes.class, 21000));
        r0.put(RecomGameUsersReq.class, new a("net.ihago.game.srv.result", "GameResult", "RecomGameUsers", RecomGameUsersReq.class, RecomGameUsersRes.class, 21000));
        r0.put(SendPKAIInviteMsgReq.class, new a("net.ihago.act.api.lowactive", "LowActiveService", "SendPKAIInviteMsg", SendPKAIInviteMsgReq.class, SendPKAIInviteMsgRsp.class, 21000));
        r0.put(MatchReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "Match", MatchReq.class, MatchRes.class, 21000));
        r0.put(net.ihago.channel.srv.secretcall.MatchReq.class, new a("net.ihago.channel.srv.secretcall", "Secretcall", "Match", net.ihago.channel.srv.secretcall.MatchReq.class, net.ihago.channel.srv.secretcall.MatchRes.class, 21000));
        r0.put(net.ihago.show.api.pk.MatchReq.class, new a("net.ihago.show.api.pk", "Pk", "Match", net.ihago.show.api.pk.MatchReq.class, net.ihago.show.api.pk.MatchRes.class, 21000));
        r0.put(UpdateCollectedGameReq.class, new a("net.ihago.rec.srv.home", "Home", "UpdateCollectedGame", UpdateCollectedGameReq.class, UpdateCollectedGameRes.class, 21000));
    }

    private static void n() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetFeedbackInfoReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetFeedbackInfo", GetFeedbackInfoReq.class, GetFeedbackInfoRes.class, 21000));
        r0.put(HasFirstGoldReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "HasFirstGold", HasFirstGoldReq.class, HasFirstGoldRsp.class, 20000));
        r0.put(AddFeedbackUIDReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "AddFeedbackUID", AddFeedbackUIDReq.class, AddFeedbackUIDRes.class, 21000));
        r0.put(GetRoomBannersConfigReq.class, new a("net.ihago.money.api.appconfigcenter", "AdvertiseConfigService", "GetRoomBannersConfig", GetRoomBannersConfigReq.class, GetRoomBannersConfigRsp.class, 20000));
        r0.put(BatchGetWishInfoReq.class, new a("net.ihago.money.api.dressup", "Dressup", "BatchGetWishInfo", BatchGetWishInfoReq.class, BatchGetWishInfoRes.class, 21000));
        r0.put(DoPushNoBehaviorUserReq.class, new a("net.ihago.act.api.lowactive", "LowActiveService", "DoPushNoBehaviorUser", DoPushNoBehaviorUserReq.class, DoPushNoBehaviorUserRsp.class, 21000));
        r0.put(BookReq.class, new a("net.ihago.channel.srv.callact", "Callact", "Book", BookReq.class, BookRes.class, 21000));
        r0.put(PkRecordReq.class, new a("net.ihago.money.api.pksys", "Pksys", "PkRecord", PkRecordReq.class, PkRecordRes.class, 21000));
        r0.put(CheckSimplePhoneVeifyCodeReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "CheckSimplePhoneVeifyCode", CheckSimplePhoneVeifyCodeReq.class, CheckSimplePhoneVeifyCodeRsp.class, 20000));
        r0.put(RejectReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "Reject", RejectReq.class, RejectRes.class, 21000));
        r0.put(UpdateReq.class, new a("net.ihago.base.srv.ualbum", "Ualbum", "Update", UpdateReq.class, UpdateRes.class, 21000));
        r0.put(PubGroupMsgReq.class, new a("net.ihago.base.srv.pubsubgroup", "Pubsubgroup", "PubGroupMsg", PubGroupMsgReq.class, PubGroupMsgRes.class, 21000));
    }

    private static void n0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(BuildTurnoverExpandReq.class, new a("net.ihago.money.api.dressup", "Dressup", "BuildTurnoverExpand", BuildTurnoverExpandReq.class, BuildTurnoverExpandRes.class, 21000));
        r0.put(AddStrategyUsersReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "AddStrategyUsers", AddStrategyUsersReq.class, AddStrategyUsersRes.class, 21000));
        r0.put(StopReq.class, new a("net.ihago.channel.srv.share", "Share", "Stop", StopReq.class, StopRes.class, 21000));
        r0.put(BroadcastTransmissionReq.class, new a("net.ihago.ktv.api.biz", "Biz", "BroadcastTransmission", BroadcastTransmissionReq.class, BroadcastTransmissionRsp.class, 20000));
        r0.put(GetRecFamiliesReq.class, new a("net.ihago.money.api.family", "Family", "GetRecFamilies", GetRecFamiliesReq.class, GetRecFamiliesRes.class, 21000));
        r0.put(CreateMyChannelReq.class, new a("net.ihago.channel.srv.amongus", "Amongus", "CreateMyChannel", CreateMyChannelReq.class, CreateMyChannelRes.class, 21000));
        r0.put(MgrOpenRenewReq.class, new a("net.ihago.money.api.renew", "Renew", "MgrOpenRenew", MgrOpenRenewReq.class, MgrOpenRenewRes.class, 21000));
        r0.put(GetRecommendTabsReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetRecommendTabs", GetRecommendTabsReq.class, GetRecommendTabsRes.class, 21000));
        r0.put(GetLevelConfReq.class, new a("net.ihago.money.api.vipid", "VipId", "GetLevelConf", GetLevelConfReq.class, GetLevelConfRes.class, 21000));
        r0.put(GetPartyBackgroundListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetPartyBackgroundList", GetPartyBackgroundListReq.class, GetPartyBackgroundListRes.class, 21000));
        r0.put(SpamChannelPunishReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "SpamChannelPunish", SpamChannelPunishReq.class, SpamChannelPunishRes.class, 21000));
        r0.put(GetUserWinStreakReq.class, new a("net.ihago.game.srv.result", "GameResult", "GetUserWinStreak", GetUserWinStreakReq.class, GetUserWinStreakRes.class, 21000));
        r0.put(GetKtvPopConfigsReq.class, new a("net.ihago.ktv.srv.popularity", "Popularity", "GetKtvPopConfigs", GetKtvPopConfigsReq.class, GetKtvPopConfigsRes.class, 21000));
    }

    private static void n1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(OpenViewEventReq.class, new a("net.ihago.money.api.report", "Report", "OpenViewEvent", OpenViewEventReq.class, OpenViewEventRes.class, 21000));
        r0.put(GetAnchorInfoReq.class, new a("net.ihago.money.api.starry", "Starry", "GetAnchorInfo", GetAnchorInfoReq.class, GetAnchorInfoRes.class, 21000));
        r0.put(GetGiftDescriptionReq.class, new a("net.ihago.money.api.giftpanel", "GiftPanel", "GetGiftDescription", GetGiftDescriptionReq.class, GetGiftDescriptionRes.class, 21000));
        r0.put(GetGameIconReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameIcon", GetGameIconReq.class, GetGameIconRes.class, 21000));
        r0.put(GetVideoShowConfigReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetVedioShowConfig", GetVideoShowConfigReq.class, GetVideoShowConfigRes.class, 21000));
        r0.put(GetTagConfReq.class, new a("net.ihago.ymicro.api.hmtagmgr", "Hmtagmgr", "GetTagConf", GetTagConfReq.class, GetTagConfRes.class, 21000));
        r0.put(GetVideoConfigReq.class, new a("net.ihago.omega.api.socialmedia", "VideoCapability", "GetVideoConfig", GetVideoConfigReq.class, GetVideoConfigRes.class, 21000));
        r0.put(GetNowStickiesReq.class, new a("net.ihago.omega.api.stickies", "Stickies", "GetNowStickies", GetNowStickiesReq.class, GetNowStickiesRes.class, 21000));
        r0.put(QueueGetReq.class, new a("net.ihago.room.srv.micqueue", "Micqueue", "QueueGet", QueueGetReq.class, QueueGetRes.class, 21000));
        r0.put(net.ihago.money.api.touchbubble.GetConfigReq.class, new a("net.ihago.money.api.touchbubble", "TouchBubble", "GetConfig", net.ihago.money.api.touchbubble.GetConfigReq.class, net.ihago.money.api.touchbubble.GetConfigRes.class, 21000));
        r0.put(GetFollowListReq.class, new a("net.ihago.channel.srv.follow", "Follow", "GetFollowList", GetFollowListReq.class, GetFollowListRes.class, 21000));
        r0.put(ReportARGiftReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ReportARGift", ReportARGiftReq.class, ReportARGiftRes.class, 21000));
        r0.put(net.ihago.channel.srv.mgr.GetCurrentChannelsReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetCurrentChannels", net.ihago.channel.srv.mgr.GetCurrentChannelsReq.class, net.ihago.channel.srv.mgr.GetCurrentChannelsRes.class, 21000));
        r0.put(GetUserStatusReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "GetUserStatus", GetUserStatusReq.class, GetUserStatusRes.class, 21000));
        r0.put(GetJoinMicStatusReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetJoinMicStatus", GetJoinMicStatusReq.class, GetJoinMicStatusRes.class, 21000));
        r0.put(GetJoinMicConfigReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetJoinMicConfig", GetJoinMicConfigReq.class, GetJoinMicConfigRes.class, 21000));
    }

    private static void o() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetActiveTabAndModulesReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetActiveTabAndModules", GetActiveTabAndModulesReq.class, GetActiveTabAndModulesRes.class, 21000));
        r0.put(GetTreasureIdInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetTreasureIdInfo", GetTreasureIdInfoReq.class, GetTreasureIdInfoRsp.class, 20000));
        r0.put(TakeOffReq.class, new a("net.ihago.money.api.inshow", "Inshow", "TakeOffInshow", TakeOffReq.class, TakeOffRes.class, 21000));
        r0.put(ReportUserCloseReq.class, new a("net.ihago.money.api.floatingwindow", "FloatingWindow", "ReportUserClose", ReportUserCloseReq.class, ReportUserCloseRes.class, 21000));
        r0.put(GetMyActsReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetMyActs", GetMyActsReq.class, GetMyActsRes.class, 21000));
        r0.put(GetTeamBattleABReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "GetTeamBattleAB", GetTeamBattleABReq.class, GetTeamBattleABRes.class, 21000));
        r0.put(CreatePartyReq.class, new a("net.ihago.money.api.familyparty", "FamilyParty", "CreateParty", CreatePartyReq.class, CreatePartyRes.class, 21000));
        r0.put(GetPriceInfoReq.class, new a("net.ihago.money.api.couples", "Couples", "GetPriceInfo", GetPriceInfoReq.class, GetPriceInfoRes.class, 21000));
        r0.put(ThrowMessageBottleRequest.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "ThrowMessageBottle", ThrowMessageBottleRequest.class, ThrowMessageBottleResponse.class, 21000));
        r0.put(AccessUserHomePageReq.class, new a("net.ihago.base.api.accessrecords", "AccessRecords", "AccessUserHomePage", AccessUserHomePageReq.class, AccessUserHomePageRsp.class, 21000));
        r0.put(BatchAddThemeCntReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "BatchAddThemeCnt", BatchAddThemeCntReq.class, BatchAddThemeCntRes.class, 21000));
    }

    private static void o0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(TranslateReq.class, new a("net.ihago.base.api.translate", "Translate", "Translate", TranslateReq.class, TranslateRsp.class, 21000));
        r0.put(ExchangePrivilegeReq.class, new a("net.ihago.money.api.adsleaderboard", "Adsleaderboard", "ExchangePrivilege", ExchangePrivilegeReq.class, ExchangePrivilegeRes.class, 21000));
        r0.put(GetDoubleProcessStatusReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetDoubleProcessStatus", GetDoubleProcessStatusReq.class, GetDoubleProcessStatusRsp.class, 20000));
        r0.put(BatchFollowReq.class, new a("net.ihago.room.srv.follow", "Follow", "BatchFollow", BatchFollowReq.class, BatchFollowRes.class, 21000));
        r0.put(GetRoomPopupsGIDSReq.class, new a("net.ihago.rec.srv.home", "Home", "GetRoomPopupsGIDS", GetRoomPopupsGIDSReq.class, GetRoomPopupsGIDSRes.class, 21000));
        r0.put(GetFamilyCreateTogetherInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetFamilyCreateTogetherInfo", GetFamilyCreateTogetherInfoReq.class, GetFamilyCreateTogetherInfoRes.class, 21000));
        r0.put(GetGameVideoPageReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetGameVideoPage", GetGameVideoPageReq.class, GetGameVideoPageRes.class, 21000));
        r0.put(ToolsSendIMReq.class, new a("net.ihago.act.api.lowactive", "NewUserPath", "ToolsSendIM", ToolsSendIMReq.class, ToolsSendIMRsp.class, 21000));
        r0.put(GetContributionRankReq.class, new a("net.ihago.money.api.charm", "Charm", "GetContributionRank", GetContributionRankReq.class, GetContributionRankRes.class, 21000));
        r0.put(AddBlackReq.class, new a("net.ihago.room.srv.follow", "FRelation", "AddBlack", AddBlackReq.class, AddBlackRes.class, 21000));
        r0.put(GetBanInfoForCProxyReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetBanInfoForCProxy", GetBanInfoForCProxyReq.class, GetBanInfoForCProxyRes.class, 21000));
        r0.put(GetAllMatchTimesReq.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetAllMatchTimes", GetAllMatchTimesReq.class, GetAllMatchTimesRes.class, 21000));
    }

    private static void o1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetActBannerReq.class, new a("net.ihago.game.api.growthtask", "Growthtask", "GetActBanner", GetActBannerReq.class, GetActBannerRes.class, 21000));
        r0.put(RequestChallengeReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "RequestChallenge", RequestChallengeReq.class, RequestChallengeRes.class, 21000));
        r0.put(BatchGetCommoditiesReq.class, new a("net.ihago.money.api.metadata", "CommodityApi", "BatchGetCommodities", BatchGetCommoditiesReq.class, BatchGetCommoditiesRes.class, 21000));
        r0.put(GetTagListReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTagList", GetTagListReq.class, GetTagListRes.class, 21000));
        r0.put(SetCustomizedBackgroundImageInvalidReq.class, new a("net.ihago.room.srv.celebration", "Celebration", "SetCustomizedBackgroundImageInvalid", SetCustomizedBackgroundImageInvalidReq.class, SetCustomizedBackgroundImageInvalidRes.class, 21000));
        r0.put(GetShowAnchorCurrentLiveCharmReq.class, new a("net.ihago.money.api.anchorlevel", "Anchorlevel", "GetShowAnchorCurrentLiveCharm", GetShowAnchorCurrentLiveCharmReq.class, GetShowAnchorCurrentLiveCharmRes.class, 21000));
        r0.put(GetWinStreakUsersByGIDReq.class, new a("net.ihago.game.srv.result", "GameResult", "GetWinStreakUsersByGID", GetWinStreakUsersByGIDReq.class, GetWinStreakUsersByGIDRes.class, 21000));
        r0.put(AddRoomScoreReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "AddRoomScore", AddRoomScoreReq.class, AddRoomScoreRes.class, 21000));
        r0.put(GetLottoActivityInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetLottoActivityInfo", GetLottoActivityInfoReq.class, GetLottoActivityInfoRsp.class, 20000));
        r0.put(GetActsByPidReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetActsByPid", GetActsByPidReq.class, GetActsByPidRes.class, 21000));
        r0.put(QueryRowReq.class, new a("net.ihago.base.api.userprofile", "UserProfile", "QueryRow", QueryRowReq.class, QueryRowRes.class, 21000));
        r0.put(BatchGetBlackListReq.class, new a("net.ihago.room.srv.follow", "FRelation", "BatchGetBlackList", BatchGetBlackListReq.class, BatchGetBlackListRes.class, 21000));
        r0.put(GetReccFriendsReq.class, new a("net.ihago.base.srv.addrlist", "Addrlist", "GetReccFriends", GetReccFriendsReq.class, GetReccFriendsRsp.class, 21000));
    }

    private static void p() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(IsFollowReq.class, new a("net.ihago.channel.srv.follow", "Follow", "IsFollow", IsFollowReq.class, IsFollowRes.class, 21000));
        r0.put(GetRoomRightBannerInfoReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetRoomRightBannerInfo", GetRoomRightBannerInfoReq.class, GetRoomRightBannerInfoRsp.class, 20000));
        r0.put(GetAnchorEntranceReq.class, new a("net.ihago.show.api.pk", "Pk", "GetAnchorEntrance", GetAnchorEntranceReq.class, GetAnchorEntranceRes.class, 21000));
        r0.put(net.ihago.money.api.pksys.GetPkInfoReq.class, new a("net.ihago.money.api.pksys", "Pksys", "GetPkInfo", net.ihago.money.api.pksys.GetPkInfoReq.class, net.ihago.money.api.pksys.GetPkInfoRes.class, 21000));
        r0.put(SendBubbleReq.class, new a("net.ihago.money.api.touchbubble", "TouchBubble", "SendBubble", SendBubbleReq.class, SendBubbleRes.class, 21000));
        r0.put(GetGiftwallEntranceReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "GetGiftwallEntrance", GetGiftwallEntranceReq.class, GetGiftwallEntranceRes.class, 21000));
        r0.put(GetMiniCardMedalsReq.class, new a("net.ihago.money.api.medal", "Medal", "GetMiniCardMedals", GetMiniCardMedalsReq.class, GetMiniCardMedalsRes.class, 21000));
        r0.put(GetUserCharmContributionReq.class, new a("net.ihago.money.api.charm", "Charm", "GetUserCharmContribution", GetUserCharmContributionReq.class, GetUserCharmContributionRes.class, 21000));
        r0.put(GetPayLevelSimpleByUidReq.class, new a("net.ihago.money.api.paylevel", "Paylevel", "GetPayLevelSimpleByUID", GetPayLevelSimpleByUidReq.class, GetPayLevelSimpleByUidRes.class, 21000));
        r0.put(GetUserCardBgReq.class, new a("net.ihago.money.api.nobleprize", "NoblePrize", "GetUserCardBg", GetUserCardBgReq.class, GetUserCardBgRes.class, 21000));
        r0.put(DataCardReq.class, new a("net.ihago.money.api.couples", "Couples", "DataCard", DataCardReq.class, DataCardRes.class, 21000));
        r0.put(BatchGetGameInfosReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "BatchGetGameInfos", BatchGetGameInfosReq.class, BatchGetGameInfosRes.class, 21000));
        r0.put(net.ihago.room.srv.teamupmatch.GetGameConfigReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "GetGameConfig", net.ihago.room.srv.teamupmatch.GetGameConfigReq.class, net.ihago.room.srv.teamupmatch.GetGameConfigRes.class, 21000));
        r0.put(JoinApproveReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "JoinApprove", JoinApproveReq.class, JoinApproveRes.class, 21000));
        r0.put(GetLottoConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetLottoConfig", GetLottoConfigReq.class, GetLottoConfigRsp.class, 20000));
    }

    private static void p0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ClearScoreReq.class, new a("net.ihago.interact.api.room", "GameFootballApi", "ClearScore", ClearScoreReq.class, ClearScoreRes.class, 21000));
        r0.put(GetTopicAndPageReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTopicAndPage", GetTopicAndPageReq.class, GetTopicAndPageRes.class, 21000));
        r0.put(BuyGiftPackageReq.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "BuyGiftPackage", BuyGiftPackageReq.class, BuyGiftPackageRes.class, 21000));
        r0.put(QuitTeamReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "QuitTeam", QuitTeamReq.class, QuitTeamRes.class, 21000));
        r0.put(GetCurrentFriendSignReq.class, new a("net.ihago.ymicro.srv.cpadvanced", "Cpadvanced", "GetCurrentFriendSign", GetCurrentFriendSignReq.class, GetCurrentFriendSignRes.class, 21000));
        r0.put(GetChannelTemplateReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetChannelTemplate", GetChannelTemplateReq.class, GetChannelTemplateRes.class, 21000));
        r0.put(JoinApplyReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "JoinApply", JoinApplyReq.class, JoinApplyRes.class, 21000));
        r0.put(GetSimilarBalanceUsersReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetSimilarBalanceUsers", GetSimilarBalanceUsersReq.class, GetSimilarBalanceUsersRsp.class, 20000));
        r0.put(SubReq.class, new a("net.ihago.base.api.subaccount", "SubAccount", "Sub", SubReq.class, SubResp.class, 21000));
        r0.put(SearchRequest.class, new a("net.ihago.ktv.api.search", "Search", "Search", SearchRequest.class, SearchResponse.class, 20000));
        r0.put(ChatRoomStartGameReq.class, new a("net.ihago.chatroom.srv.gameplugin", "Gameplugin", "ChatRoomStartGame", ChatRoomStartGameReq.class, ChatRoomStartGameRes.class, 21000));
        r0.put(RejectPkReq.class, new a("net.ihago.show.api.pk", "Pk", "RejectPk", RejectPkReq.class, RejectPkRes.class, 21000));
    }

    private static void p1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SummonTeamReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "SummonTeam", SummonTeamReq.class, SummonTeamRes.class, 21000));
        r0.put(GetRoomTaskReq.class, new a("net.ihago.money.api.busitask", "Busitask", "GetRoomTask", GetRoomTaskReq.class, GetRoomTaskRes.class, 21000));
        r0.put(GetFacebookInfoReq.class, new a("net.ihago.act.api.lowactive", "NewUserPath", "GetFacebookInfo", GetFacebookInfoReq.class, GetFacebookInfoRsp.class, 21000));
        r0.put(QuickMatchOneReq.class, new a("net.ihago.room.api.rrec", "Match", "QuickMatchOne", QuickMatchOneReq.class, QuickMatchOneRes.class, 21000));
        r0.put(PostCommentsAndViewsGetReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetPostCommentsAndViews", PostCommentsAndViewsGetReq.class, PostCommentsAndViewsGetRes.class, 21000));
        r0.put(AnchorInfoReq.class, new a("net.ihago.money.api.pksys", "Pksys", "AnchorInfo", AnchorInfoReq.class, AnchorInfoRes.class, 21000));
        r0.put(GetGameTagPageReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetGameTagPage", GetGameTagPageReq.class, GetGameTagPageRes.class, 21000));
        r0.put(GetCInfoListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetCInfoList", GetCInfoListReq.class, GetCInfoListRes.class, 21000));
        r0.put(DoNotDisturbReq.class, new a("net.ihago.base.api.subaccount", "SubAccount", "DoNotDisturb", DoNotDisturbReq.class, DoNotDisturbResp.class, 21000));
        r0.put(net.ihago.channel.srv.mgr.DoNotDisturbReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "DoNotDisturb", net.ihago.channel.srv.mgr.DoNotDisturbReq.class, DoNotDisturbRes.class, 21000));
        r0.put(ServerGetAllLangCodesReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerGetAllLangCodes", ServerGetAllLangCodesReq.class, ServerGetAllLangCodesRes.class, 21000));
        r0.put(JoinTeamReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "JoinTeam", JoinTeamReq.class, JoinTeamRes.class, 21000));
        r0.put(net.ihago.interact.api.room.JoinTeamReq.class, new a("net.ihago.interact.api.room", "GameFootballApi", "JoinTeam", net.ihago.interact.api.room.JoinTeamReq.class, net.ihago.interact.api.room.JoinTeamRes.class, 21000));
        r0.put(net.ihago.money.api.fleettask.JoinTeamReq.class, new a("net.ihago.money.api.fleettask", "Fleettask", "JoinTeam", net.ihago.money.api.fleettask.JoinTeamReq.class, net.ihago.money.api.fleettask.JoinTeamRes.class, 21000));
    }

    private static void q() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetReportDetailReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetReportDetail", GetReportDetailReq.class, GetReportDetailRes.class, 21000));
        r0.put(FollowTagReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "FollowTag", FollowTagReq.class, FollowTagRes.class, 21000));
        r0.put(GetRoomLvInfoReq.class, new a("net.ihago.money.api.theme3d", "RoomLv", "GetRoomLvInfo", GetRoomLvInfoReq.class, GetRoomLvInfoRes.class, 21000));
        r0.put(PopupRecomReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "PopupRecom", PopupRecomReq.class, PopupRecomRes.class, 21000));
        r0.put(GetReleaseStatusReq.class, new a("net.ihago.base.srv.internalinvite", "Internalinvite", "GetReleaseStatus", GetReleaseStatusReq.class, GetReleaseStatusRes.class, 21000));
        r0.put(GetMyChannelStatusReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMyChannelStatus", GetMyChannelStatusReq.class, GetMyChannelStatusRes.class, 21000));
        r0.put(GetGiftRankReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "GetGiftRank", GetGiftRankReq.class, GetGiftRankRes.class, 21000));
        r0.put(GetBucketReq.class, new a("net.ihago.ktv.api.search", "ABTest", "GetBucket", GetBucketReq.class, GetBucketRsp.class, 20000));
        r0.put(GetNewMemberImagesReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetNewMemberImages", GetNewMemberImagesReq.class, GetNewMemberImagesRes.class, 21000));
        r0.put(ReportEventReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ReportEvent", ReportEventReq.class, ReportEventRes.class, 21000));
        r0.put(net.ihago.channel.srv.amongus.ReportEventReq.class, new a("net.ihago.channel.srv.amongus", "Amongus", "ReportEvent", net.ihago.channel.srv.amongus.ReportEventReq.class, net.ihago.channel.srv.amongus.ReportEventRes.class, 21000));
        r0.put(UpdateThemeOwnerReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "UpdateThemeOwner", UpdateThemeOwnerReq.class, UpdateThemeOwnerRes.class, 21000));
        r0.put(GetUserRankScoreYesterdayReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "GetUserRankScoreYesterday", GetUserRankScoreYesterdayReq.class, GetUserRankScoreYesterdayRes.class, 21000));
        r0.put(GetSendConfigReq.class, new a("net.ihago.money.api.redpacket", "Redpacket", "GetSendConfig", GetSendConfigReq.class, GetSendConfigRes.class, 21000));
        r0.put(SwitchMatchInviteReq.class, new a("net.ihago.show.api.pk", "Pk", "SwitchMatchInvite", SwitchMatchInviteReq.class, SwitchMatchInviteRes.class, 21000));
    }

    private static void q0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetAnchorsReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "GetAnchors", GetAnchorsReq.class, GetAnchorsRes.class, 21000));
        r0.put(AcceptReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "Accept", AcceptReq.class, AcceptRes.class, 21000));
        r0.put(RecoverPostsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "RecoverPosts", RecoverPostsReq.class, RecoverPostsRes.class, 21000));
        r0.put(SendPropDoneReq.class, new a("net.ihago.money.api.newcomerguide", "Newcomerguide", "SendPropDone", SendPropDoneReq.class, SendPropDoneRes.class, 21000));
        r0.put(GetPreviewRoomListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetPreviewRoomList", GetPreviewRoomListReq.class, GetPreviewRoomListRes.class, 21000));
        r0.put(GetFakeOnlineNumReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetFakeOnlineNum", GetFakeOnlineNumReq.class, GetFakeOnlineNumRes.class, 21000));
        r0.put(PublishResultReq.class, new a("net.ihago.room.srv.makefriend", "Friend", "PublishResult", PublishResultReq.class, PublishResultRes.class, 21000));
        r0.put(SearchChannelReq.class, new a("net.ihago.channel.srv.csearch", "Csearch", "SearchChannel", SearchChannelReq.class, SearchChannelRes.class, 21000));
        r0.put(net.ihago.channel.srv.roompk.SearchChannelReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "SearchChannel", net.ihago.channel.srv.roompk.SearchChannelReq.class, net.ihago.channel.srv.roompk.SearchChannelRes.class, 21000));
        r0.put(CheckUnsealFriendReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "CheckUnsealFriend", CheckUnsealFriendReq.class, CheckUnsealFriendRes.class, 21000));
        r0.put(GetMatchInfoRequest.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetMatchInfo", GetMatchInfoRequest.class, GetMatchInfoResponse.class, 21000));
    }

    private static void q1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(net.ihago.room.srv.teamupmatch.JoinTeamReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "JoinTeam", net.ihago.room.srv.teamupmatch.JoinTeamReq.class, net.ihago.room.srv.teamupmatch.JoinTeamRes.class, 21000));
        r0.put(GetSuggestRequest.class, new a("net.ihago.ktv.api.search", "Search", "GetSuggestQueries", GetSuggestRequest.class, GetSuggestResponse.class, 20000));
        r0.put(GetUserReadyInfoReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetUserReadyInfo", GetUserReadyInfoReq.class, GetUserReadyInfoRes.class, 21000));
        r0.put(DelInshowReq.class, new a("net.ihago.money.api.inshow", "Inshow", "DelInshow", DelInshowReq.class, DelInshowRes.class, 21000));
        r0.put(StartRoomPkReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "StartRoomPk", StartRoomPkReq.class, StartRoomPkRes.class, 21000));
        r0.put(GetActivityReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetActivity", GetActivityReq.class, GetActivityRsp.class, 20000));
        r0.put(GetGuideRoomRequest.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetGuideRoom", GetGuideRoomRequest.class, GetGuideRoomResponse.class, 21000));
        r0.put(PullPostingToolMTVMusicListReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "PullPostingToolMTVMusicList", PullPostingToolMTVMusicListReq.class, PullPostingToolMTVMusicListRes.class, 21000));
        r0.put(GetTheChanceReq.class, new a("net.ihago.room.srv.micup", "MicUP", "GetTheChance", GetTheChanceReq.class, GetTheChanceRes.class, 21000));
        r0.put(CancelMatchReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "CancelMatch", CancelMatchReq.class, CancelMatchRes.class, 21000));
        r0.put(net.ihago.channel.srv.secretcall.CancelMatchReq.class, new a("net.ihago.channel.srv.secretcall", "Secretcall", "CancelMatch", net.ihago.channel.srv.secretcall.CancelMatchReq.class, net.ihago.channel.srv.secretcall.CancelMatchRes.class, 21000));
        r0.put(net.ihago.show.api.pk.CancelMatchReq.class, new a("net.ihago.show.api.pk", "Pk", "CancelMatch", net.ihago.show.api.pk.CancelMatchReq.class, net.ihago.show.api.pk.CancelMatchRes.class, 21000));
    }

    private static void r() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(TryGetGuestAwardReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TryGetGuestAward", TryGetGuestAwardReq.class, TryGetGuestAwardRsp.class, 20000));
        r0.put(GetRedDotReq.class, new a("net.ihago.base.srv.internalinvite", "Internalinvite", "GetRedDot", GetRedDotReq.class, GetRedDotRes.class, 21000));
        r0.put(GetRoomBackgroundListReq.class, new a("net.ihago.room.srv.celebration", "Celebration", "GetRoomBackgroundList", GetRoomBackgroundListReq.class, GetRoomBackgroundListRes.class, 21000));
        r0.put(UpdateRoomRecomInfoReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "UpdateRoomRecomInfo", UpdateRoomRecomInfoReq.class, UpdateRoomRecomInfoRes.class, 21000));
        r0.put(StartSelectFriendReq.class, new a("net.ihago.room.srv.makefriend", "Friend", "StartSelectFriend", StartSelectFriendReq.class, StartSelectFriendRes.class, 21000));
        r0.put(GetRewardReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetReward", GetRewardReq.class, GetRewardRes.class, 21000));
        r0.put(GetResembleGameReq.class, new a("net.ihago.rec.srv.home", "Home", "GetResembleGame", GetResembleGameReq.class, GetResembleGameRes.class, 21000));
        r0.put(GetAllTabs4BBSReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetAllTabs4BBS", GetAllTabs4BBSReq.class, GetAllTabs4BBSRes.class, 20000));
        r0.put(GetBanInfoReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetBanInfo", GetBanInfoReq.class, GetBanInfoRes.class, 21000));
        r0.put(BatchGiftReq.class, new a("net.ihago.money.api.dressup", "Dressup", "BatchGift", BatchGiftReq.class, BatchGiftRes.class, 21000));
        r0.put(GetHotRequest.class, new a("net.ihago.ktv.api.search", "Search", "GetHotQueries", GetHotRequest.class, GetHotResponse.class, 20000));
        r0.put(MakeChallengeReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "MakeChallenge", MakeChallengeReq.class, MakeChallengeRes.class, 21000));
        r0.put(GetSimplePhoneVerifyCodeReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetSimplePhoneVerifyCode", GetSimplePhoneVerifyCodeReq.class, GetSimplePhoneVerifyCodeRsp.class, 20000));
        r0.put(UnsealAbuseUserReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "UnsealAbuseUser", UnsealAbuseUserReq.class, UnsealAbuseUserRes.class, 21000));
    }

    private static void r0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetKTVDraftNumReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetKTVDraftNum", GetKTVDraftNumReq.class, GetKTVDraftNumRes.class, 21000));
        r0.put(GetPrivilegeListReq.class, new a("net.ihago.money.api.adsleaderboard", "Adsleaderboard", "GetPrivilegeList", GetPrivilegeListReq.class, GetPrivilegeListRes.class, 21000));
        r0.put(ListUserPriceBagReq.class, new a("net.ihago.money.api.dressup", "Dressup", "ListUserPriceBag", ListUserPriceBagReq.class, ListUserPriceBagRes.class, 21000));
        r0.put(GetBBSRedPointsReq.class, new a("net.ihago.base.api.redpoint", "Redpoint", "GetBBSRedPoints", GetBBSRedPointsReq.class, GetBBSRedPointsRsp.class, 21000));
        r0.put(IsEverUnFollowedReq.class, new a("net.ihago.room.srv.follow", "Follow", "IsEverUnFollowed", IsEverUnFollowedReq.class, IsEverUnFollowedRes.class, 21000));
        r0.put(TreasureItemReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TreasureItem", TreasureItemReq.class, TreasureItemRsp.class, 20000));
        r0.put(NewComerEnterRoomReq.class, new a("net.ihago.money.api.newcomerguide", "Newcomerguide", "NewComerEnterRoom", NewComerEnterRoomReq.class, NewComerEnterRoomRes.class, 21000));
        r0.put(GetRoomStatusReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetRoomStatus", GetRoomStatusReq.class, GetRoomStatusRes.class, 21000));
        r0.put(AddAnchorReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "AddAnchor", AddAnchorReq.class, AddAnchorRes.class, 21000));
        r0.put(TeamUpMatchReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "TeamUpMatch", TeamUpMatchReq.class, TeamUpMatchRes.class, 21000));
        r0.put(UpdateUserDressupReq.class, new a("net.ihago.money.api.dressup", "Dressup", "UpdateUserDressup", UpdateUserDressupReq.class, UpdateUserDressupRes.class, 21000));
        r0.put(GetContribInfoReq.class, new a("net.ihago.money.api.contribrank", "ContribRank", "GetContribInfo", GetContribInfoReq.class, GetContribInfoRes.class, 21000));
    }

    private static void r1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetRoomByDeeplinkReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetRoomByDeeplink", GetRoomByDeeplinkReq.class, GetRoomByDeeplinkRes.class, 21000));
        r0.put(GetInviteByUIDReq.class, new a("net.ihago.room.srv.follow", "FRelation", "GetInviteByUID", GetInviteByUIDReq.class, GetInviteByUIDRes.class, 21000));
        r0.put(GetCoffersRecordsReq.class, new a("net.ihago.money.api.family", "Coffers", "GetCoffersRecords", GetCoffersRecordsReq.class, GetCoffersRecordsRes.class, 21000));
        r0.put(UpdateMTTagsReq.class, new a("net.ihago.ymicro.api.hmtagmgr", "Hmtagmgr", "UpdateMTTags", UpdateMTTagsReq.class, UpdateMTTagsRes.class, 21000));
        r0.put(ApplyCoupleReq.class, new a("net.ihago.money.api.couples", "Couples", "ApplyCouple", ApplyCoupleReq.class, ApplyCoupleRes.class, 21000));
        r0.put(GetAllFamilyTabsReq.class, new a("net.ihago.recommend.api.family", "RecFamily", "GetAllFamilyTabs", GetAllFamilyTabsReq.class, GetAllFamilyTabsRes.class, 21000));
        r0.put(BuyThemeReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "BuyTheme", BuyThemeReq.class, BuyThemeRes.class, 21000));
        r0.put(CleanBlacklistScoreReq.class, new a("net.ihago.money.api.family", "Family", "CleanBlacklistScore", CleanBlacklistScoreReq.class, CleanBlacklistScoreRes.class, 21000));
        r0.put(GetViewsByLocationReq.class, new a("net.matrix.money.api.adreward", "Adreward", "GetViewsByLocation", GetViewsByLocationReq.class, GetViewsByLocationRes.class, 21000));
        r0.put(AddSpecialTaskCoinReq.class, new a("net.ihago.act.api.cointaskcenter", "CoinTaskCenterService", "AddSpecialTaskCoin", AddSpecialTaskCoinReq.class, AddSpecialTaskCoinRsp.class, 21000));
        r0.put(BatchGetUserLabelReq.class, new a("net.ihago.channel.srv.edge", "HighPotential", "BatchGetUserLabel", BatchGetUserLabelReq.class, BatchGetUserLabelRes.class, 21000));
        r0.put(GetMallInfoConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetMallInfoConfig", GetMallInfoConfigReq.class, GetMallInfoConfigRsp.class, 20000));
        r0.put(RejectInvitationReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "RejectInvitation", RejectInvitationReq.class, RejectInvitationRes.class, 21000));
    }

    private static void s() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(RemoveJoinMicQueueReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "RemoveJoinMicQueue", RemoveJoinMicQueueReq.class, RemoveJoinMicQueueRes.class, 21000));
        r0.put(GetLiveInfoForCloseReq.class, new a("net.ihago.money.api.anchorlevel", "Anchorlevel", "GetLiveInfoForClose", GetLiveInfoForCloseReq.class, GetLiveInfoForCloseRes.class, 21000));
        r0.put(FreeGiftGetReq.class, new a("net.ihago.active.api.activity", "Active", "FreeGiftGet", FreeGiftGetReq.class, FreeGiftGetRes.class, 20000));
        r0.put(GetUserEventInfoReq.class, new a("net.ihago.ymicro.srv.adstrategy", "AdStrategy", "GetUserEventInfo", GetUserEventInfoReq.class, GetUserEventInfoRes.class, 21000));
        r0.put(GetRecentlyOppositeReq.class, new a("net.ihago.game.srv.result", "GameResult", "GetRecentlyOpposite", GetRecentlyOppositeReq.class, GetRecentlyOppositeRes.class, 21000));
        r0.put(IsAlmostDisbandReq.class, new a("net.ihago.money.api.family", "FamilyDisband", "IsAlmostDisband", IsAlmostDisbandReq.class, IsAlmostDisbandRes.class, 21000));
        r0.put(GetLikeUserInfoReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetLikeUserInfo", GetLikeUserInfoReq.class, GetLikeUserInfoRes.class, 21000));
        r0.put(SetUserReq.class, new a("net.ihago.money.api.dressup", "Dressup", "SetUser", SetUserReq.class, SetUserRes.class, 21000));
        r0.put(InvitePkReq.class, new a("net.ihago.show.api.pk", "Pk", "InvitePk", InvitePkReq.class, InvitePkRes.class, 21000));
        r0.put(GetCommodityReq.class, new a("net.ihago.money.api.metadata", "CommodityApi", "GetCommodity", GetCommodityReq.class, GetCommodityRes.class, 21000));
    }

    private static void s0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ConsumeProductRequest.class, new a("net.ihago.money.api.pay", "Pay", "ConsumeProductForClients", ConsumeProductRequest.class, ConsumeProductResponse.class, 20000));
        r0.put(CreateReq.class, new a("net.ihago.channel.srv.callact", "Callact", "Create", CreateReq.class, CreateRes.class, 21000));
        r0.put(net.ihago.channel.srv.mgr.CreateReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "Create", net.ihago.channel.srv.mgr.CreateReq.class, net.ihago.channel.srv.mgr.CreateRes.class, 21000));
        r0.put(ClickPopupMallReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "ClickPopupMall", ClickPopupMallReq.class, ClickPopupMallRsp.class, 20000));
        r0.put(GetAllFamilyIDsReq.class, new a("net.ihago.money.api.family", "Family", "GetAllFamilyIDs", GetAllFamilyIDsReq.class, GetAllFamilyIDsRes.class, 21000));
        r0.put(ChRecom4SchemeReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "ChRecom4Scheme", ChRecom4SchemeReq.class, ChRecom4SchemeRes.class, 21000));
        r0.put(GetGameMetaReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameMeta", GetGameMetaReq.class, GetGameMetaRes.class, 21000));
        r0.put(GetRoomBannersByLocationReq.class, new a("net.ihago.money.api.appconfigcenter", "AdvertiseConfigService", "GetRoomBannersByLocation", GetRoomBannersByLocationReq.class, GetRoomBannersByLocationRsp.class, 21000));
        r0.put(GetAllTagListReq.class, new a("net.ihago.rec.srv.usertag", "UserTag", "GetAllTagList", GetAllTagListReq.class, GetAllTagListRes.class, 21000));
        r0.put(LeaveTeamReq.class, new a("net.ihago.interact.api.room", "GameFootballApi", "LeaveTeam", LeaveTeamReq.class, LeaveTeamRes.class, 21000));
        r0.put(net.ihago.room.srv.teamupmatch.LeaveTeamReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "LeaveTeam", net.ihago.room.srv.teamupmatch.LeaveTeamReq.class, net.ihago.room.srv.teamupmatch.LeaveTeamRes.class, 21000));
        r0.put(SendGameResultToKafkaReq.class, new a("net.ihago.game.srv.result", "GameResult", "SendGameResultToKafka", SendGameResultToKafkaReq.class, SendGameResultToKafkaRes.class, 21000));
        r0.put(PartyCancelToFrontReq.class, new a("net.ihago.channel.srv.edge", "Edge", "PartyCancelToFront", PartyCancelToFrontReq.class, PartyCancelToFrontRes.class, 21000));
    }

    private static void s1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetUserLastGameExtraInfoReq.class, new a("net.ihago.game.srv.gameinfo", "GameInfo", "GetUserLastGameExtraInfo", GetUserLastGameExtraInfoReq.class, GetUserLastGameExtraInfoRes.class, 21000));
        r0.put(GetGroups4NewUserReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetGroups4NewUser", GetGroups4NewUserReq.class, GetGroups4NewUserRes.class, 21000));
        r0.put(GetEntranceChannelListReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetEntranceChannelList", GetEntranceChannelListReq.class, GetEntranceChannelListRes.class, 21000));
        r0.put(GetInviteUIDReq.class, new a("net.ihago.room.srv.follow", "FRelation", "GetInviteUID", GetInviteUIDReq.class, GetInviteUIDRes.class, 21000));
        r0.put(SetTagPostDigestReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SetTagPostDigest", SetTagPostDigestReq.class, SetTagPostDigestRes.class, 21000));
        r0.put(GetGroupChannelsByTagIDReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetGroupChannelsByTagID", GetGroupChannelsByTagIDReq.class, GetGroupChannelsByTagIDRes.class, 21000));
        r0.put(FoundPartyMasterReq.class, new a("net.ihago.room.api.rrec", "Meetup", "FoundPartyMaster", FoundPartyMasterReq.class, FoundPartyMasterRes.class, 21000));
        r0.put(SearchUserReq.class, new a("net.ihago.channel.srv.roompk", "Roompk", "SearchUser", SearchUserReq.class, SearchUserRes.class, 21000));
        r0.put(GetContributeRecordReq.class, new a("net.ihago.money.api.family", "Family", "GetContributeRecord", GetContributeRecordReq.class, GetContributeRecordRes.class, 21000));
        r0.put(GetAnchorShowDataReq.class, new a("net.ihago.room.api.calculator", "Calculator", "GetAnchorShowData", GetAnchorShowDataReq.class, GetAnchorShowDataRes.class, 21000));
        r0.put(GetUserFriendSignConfReq.class, new a("net.ihago.ymicro.srv.cpadvanced", "Cpadvanced", "GetUserFriendSignConf", GetUserFriendSignConfReq.class, GetUserFriendSignConfRes.class, 21000));
        r0.put(GetUserRewardInfoReq.class, new a("net.ihago.money.api.pkreward", "Pkreward", "GetUserRewardInfo", GetUserRewardInfoReq.class, GetUserRewardInfoRes.class, 21000));
        r0.put(SetRoleReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetRole", SetRoleReq.class, SetRoleRes.class, 21000));
        r0.put(GetAwardRankReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetAwardRank", GetAwardRankReq.class, GetAwardRankRes.class, 21000));
        r0.put(InvokePushGameReq.class, new a("net.ihago.social.api.aiencourage", "AiEncourageService", "InvokePushGame", InvokePushGameReq.class, InvokePushGameRsp.class, 20000));
    }

    private static void t() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetBbsTalentsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetBbsTalents", GetBbsTalentsReq.class, GetBbsTalentsRes.class, 21000));
        r0.put(ReportKTVStatusReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ReportKTVStatus", ReportKTVStatusReq.class, ReportKTVStatusRes.class, 21000));
        r0.put(GetMTIMCardReq.class, new a("net.ihago.ymicro.api.hmtagmgr", "Hmtagmgr", "GetMTIMCard", GetMTIMCardReq.class, GetMTIMCardRes.class, 21000));
        r0.put(PullNewFansReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullNewFans", PullNewFansReq.class, PullNewFansRes.class, 21000));
        r0.put(ReportGameStateReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "ReportGameState", ReportGameStateReq.class, ReportGameStateRes.class, 21000));
        r0.put(ResetPhoneNumberReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "ResetPhoneNumber", ResetPhoneNumberReq.class, ResetPhoneNumberRsp.class, 20000));
        r0.put(GetGameListByChatReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameListByChat", GetGameListByChatReq.class, GetGameListByChatRes.class, 21000));
        r0.put(BatchGetUserCoinInfoV2Req.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "BatchGetUserCoinInfoV2", BatchGetUserCoinInfoV2Req.class, BatchGetUserCoinInfoRsp.class, 20000));
        r0.put(GetGiftwallReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "GetGiftwall", GetGiftwallReq.class, GetGiftwallRes.class, 21000));
    }

    private static void t0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetUnsealScoreReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetUnsealScore", GetUnsealScoreReq.class, GetUnsealScoreRes.class, 21000));
        r0.put(GetMyShowRoomReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMyShowRoom", GetMyShowRoomReq.class, GetMyShowRoomRes.class, 21000));
        r0.put(ViewReplyReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ViewReply", ViewReplyReq.class, ViewReplyRes.class, 21000));
        r0.put(GetRecGroupReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetRecGroup", GetRecGroupReq.class, GetRecGroupRes.class, 21000));
        r0.put(GetEndPageReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetEndPage", GetEndPageReq.class, GetEndPageRes.class, 21000));
        r0.put(GetHomePageTabRecommendReq.class, new a("net.ihago.channel.srv.callact", "Callact", "GetHomePageTabRecommend", GetHomePageTabRecommendReq.class, GetHomePageTabRecommendRes.class, 21000));
        r0.put(SubmitReq.class, new a("net.ihago.base.srv.questionnaire", "Question", "Submit", SubmitReq.class, SubmitRes.class, 21000));
        r0.put(ListAlgoRecomGamesReq.class, new a("net.ihago.rec.srv.home", "Home", "ListAlgoRecomGames", ListAlgoRecomGamesReq.class, ListAlgoRecomGamesRes.class, 21000));
        r0.put(AddLottoNumberReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "AddLottoNumber", AddLottoNumberReq.class, AddLottoNumberRsp.class, 20000));
        r0.put(ShareTagPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ShareTagPost", ShareTagPostReq.class, ShareTagPostRes.class, 21000));
    }

    private static void t1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(PlayBgMusicReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "PlayBgMusic", PlayBgMusicReq.class, PlayBgMusicRes.class, 21000));
        r0.put(GetTreasureInfoReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetTreasureInfo", GetTreasureInfoReq.class, GetTreasureInfoRsp.class, 20000));
        r0.put(GetTabCardGiftReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "GetTabCardGift", GetTabCardGiftReq.class, GetTabCardGiftRes.class, 21000));
        r0.put(ListHagoTVVideoReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ListHagoTVVideo", ListHagoTVVideoReq.class, ListHagoTVVideoRes.class, 21000));
        r0.put(CheckDropPropsReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "CheckDropProps", CheckDropPropsReq.class, CheckDropPropsRes.class, 21000));
        r0.put(GetThemeCntsReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "GetThemeCnts", GetThemeCntsReq.class, GetThemeCntsRes.class, 21000));
        r0.put(KaraokeDelSongReq.class, new a("net.ihago.ktv.api.biz", "Biz", "KaraokeDelSong", KaraokeDelSongReq.class, KaraokeDelSongRsp.class, 20000));
        r0.put(GetTopicListReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetTopicList", GetTopicListReq.class, GetTopicListRes.class, 21000));
        r0.put(ResetUserFromBlackListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ResetUserFromBlackList", ResetUserFromBlackListReq.class, ResetUserFromBlackListRes.class, 21000));
        r0.put(AddVideoTranscodeJobReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "AddVideoTranscodeJob", AddVideoTranscodeJobReq.class, AddVideoTranscodeJobRes.class, 21000));
        r0.put(ConsumeVoiceMatchTimeRequest.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "ConsumeVoiceMatchTime", ConsumeVoiceMatchTimeRequest.class, ConsumeVoiceMatchTimeResponse.class, 21000));
        r0.put(SetWishReq.class, new a("net.ihago.money.api.giftwish", "Giftwish", "SetWish", SetWishReq.class, SetWishRes.class, 21000));
        r0.put(QuickMatchOne4ClientReq.class, new a("net.ihago.room.api.rrec", "Match", "QuickMatchOne4Client", QuickMatchOne4ClientReq.class, QuickMatchOne4ClientRes.class, 21000));
    }

    private static void u() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(AuditTeamReq.class, new a("net.ihago.money.api.fleettask", "Fleettask", "AuditTeam", AuditTeamReq.class, AuditTeamRes.class, 21000));
        r0.put(GetGameIdsByActiveReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameIdsByActive", GetGameIdsByActiveReq.class, GetGameIdsByActiveRes.class, 21000));
        r0.put(GetFrontPageMoreV2Req.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetFrontpageMoreV2", GetFrontPageMoreV2Req.class, GetFrontPageMoreV2Resp.class, 21000));
        r0.put(GetGangUpPlayersReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "GetGangUpPlayers", GetGangUpPlayersReq.class, GetGangUpPlayersRes.class, 21000));
        r0.put(GetGangupTabReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetGangupTab", GetGangupTabReq.class, GetGangupTabRes.class, 21000));
        r0.put(UpdateUserTagsReq.class, new a("net.ihago.rec.srv.usertag", "UserTag", "UpdateUserTags", UpdateUserTagsReq.class, UpdateUserTagsRes.class, 21000));
        r0.put(GetCharmHistoryRankReq.class, new a("net.ihago.money.api.charm", "Charm", "GetCharmHistoryRank", GetCharmHistoryRankReq.class, GetCharmHistoryRankRes.class, 21000));
        r0.put(GetInviteIDReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetInviteID", GetInviteIDReq.class, GetInviteIDRes.class, 21000));
        r0.put(GetFmOfficialAttestationTagReq.class, new a("net.ihago.ymicro.srv.fmgrowup", "Fmgrowup", "GetFmOfficialAttestationTag", GetFmOfficialAttestationTagReq.class, GetFmOfficialAttestationTagRes.class, 21000));
    }

    private static void u0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ReportQuestionnaireReq.class, new a("net.ihago.ymicro.api.hmtagmgr", "Hmtagmgr", "ReportQuestionnaire", ReportQuestionnaireReq.class, ReportQuestionnaireRes.class, 21000));
        r0.put(GetMemberInfoRes.class, new a("net.ihago.money.api.family", "Coffers", "GetMemberInfo", GetMemberInfoRes.class, GetMemberInfoRsp.class, 21000));
        r0.put(GetEntryAndScoreTipsReq.class, new a("net.ihago.money.api.adsleaderboard", "Adsleaderboard", "GetEntryAndScoreTips", GetEntryAndScoreTipsReq.class, GetEntryAndScoreTipsRes.class, 21000));
        r0.put(NoticeReq.class, new a("net.ihago.channel.srv.edge", "Edge", "Notice", NoticeReq.class, NoticeRes.class, 21000));
        r0.put(GetMyFamilyReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMyFamily", GetMyFamilyReq.class, GetMyFamilyRes.class, 21000));
        r0.put(GetRobotInsListReq.class, new a("net.ihago.channel.srv.robot", "Robot", "GetRobotInsList", GetRobotInsListReq.class, GetRobotInsListRes.class, 21000));
        r0.put(KaraokeSongSetTopReq.class, new a("net.ihago.ktv.api.biz", "Biz", "KaraokeSongSetTop", KaraokeSongSetTopReq.class, KaraokeSongSetTopRsp.class, 20000));
        r0.put(GetFloatLayerReq.class, new a("net.ihago.act.api.lowactive", "NewUserPath", "GetFloatLayer", GetFloatLayerReq.class, GetFloatLayerRsp.class, 21000));
        r0.put(GetJointOpGameAdStategyReq.class, new a("net.ihago.ymicro.srv.adstrategy", "AdStrategy", "GetJointOpGameAdStategy", GetJointOpGameAdStategyReq.class, GetJointOpGameAdStategyRes.class, 21000));
        r0.put(GetChannelTeamNumReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "GetChannelTeamNum", GetChannelTeamNumReq.class, GetChannelTeamNumRes.class, 21000));
        r0.put(SendGiftNotifyGetReq.class, new a("net.ihago.active.api.activity", "Active", "SendGiftNotifyGet", SendGiftNotifyGetReq.class, SendGiftNotifyGetRes.class, 20000));
        r0.put(ClearBanedCacheReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "ClearBanedCache", ClearBanedCacheReq.class, ClearBanedCacheRes.class, 21000));
    }

    private static void u1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetMyWorksReq.class, new a("net.ihago.money.api.diyshirt", "Diyshirt", "GetMyWorks", GetMyWorksReq.class, GetMyWorksRes.class, 21000));
        r0.put(FamilyPartyConfigReq.class, new a("net.ihago.money.api.familyparty", "FamilyParty", "FamilyPartyConfig", FamilyPartyConfigReq.class, FamilyPartyConfigRes.class, 21000));
        r0.put(BatchGetMallItemsReq.class, new a("net.ihago.money.api.dressup", "Dressup", "BatchGetMallItems", BatchGetMallItemsReq.class, BatchGetMallItemsRes.class, 21000));
        r0.put(GetExchangeRecordReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetExchangeRecord", GetExchangeRecordReq.class, GetExchangeRecordRsp.class, 20000));
        r0.put(UpdateActivityConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "UpdateActivityConfig", UpdateActivityConfigReq.class, UpdateActivityConfigRsp.class, 20000));
        r0.put(DelInshowsReq.class, new a("net.ihago.money.api.inshow", "Inshow", "DelInshows", DelInshowsReq.class, DelInshowsRes.class, 21000));
        r0.put(NotifyPickMeCycleResetReq.class, new a("net.ihago.room.api.calculator", "Calculator", "NotifyPickMeCycleReset", NotifyPickMeCycleResetReq.class, NotifyPickMeCycleResetRes.class, 21000));
        r0.put(SetConfigReq.class, new a("net.ihago.channel.srv.paidshow", "Paidshow", "SetConfig", SetConfigReq.class, SetConfigRes.class, 21000));
        r0.put(GetFamilyThemesReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetFamilyThemes", GetFamilyThemesReq.class, GetFamilyThemesRes.class, 21000));
    }

    private static void v() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(IsCpLimitReq.class, new a("net.ihago.money.api.couples", "Couples", "IsCpLimit", IsCpLimitReq.class, IsCpLimitRes.class, 21000));
        r0.put(ServerLeaveReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ServerLeave", ServerLeaveReq.class, ServerLeaveRes.class, 21000));
        r0.put(BookCancelReq.class, new a("net.ihago.channel.srv.callact", "Callact", "BookCancel", BookCancelReq.class, BookCancelRes.class, 21000));
        r0.put(GrabReq.class, new a("net.ihago.money.api.matchpoint", "Matchpoint", "Grab", GrabReq.class, GrabRes.class, 21000));
        r0.put(GetPlayGameListReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetPlayGameList", GetPlayGameListReq.class, GetPlayGameListRsp.class, 20000));
        r0.put(GetWinRecordsReq.class, new a("net.ihago.money.api.spinach", "Spinach", "GetWinRecords", GetWinRecordsReq.class, GetWinRecordsRes.class, 21000));
        r0.put(GetBatchChannelList4ChatRoomReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetBatchChannelList4ChatRoom", GetBatchChannelList4ChatRoomReq.class, GetBatchChannelList4ChatRoomRes.class, 21000));
        r0.put(UpdateTreasureConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "UpdateTreasureConfig", UpdateTreasureConfigReq.class, UpdateTreasureConfigRsp.class, 20000));
        r0.put(GetPlayWithFriendsReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "GetPlayWithFriends", GetPlayWithFriendsReq.class, GetPlayWithFriendsRes.class, 21000));
        r0.put(GainReq.class, new a("net.ihago.money.api.family", "LuckyBag", "Gain", GainReq.class, GainRsp.class, 21000));
        r0.put(TeamUpMicQueueLeaveReq.class, new a("net.ihago.channel.srv.edge", "Edge", "TeamUpMicQueueLeave", TeamUpMicQueueLeaveReq.class, TeamUpMicQueueLeaveRes.class, 21000));
    }

    private static void v0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(LeaveReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "Leave", LeaveReq.class, LeaveRes.class, 21000));
        r0.put(GetConfsReq.class, new a("net.ihago.money.api.spinach", "Spinach", "GetConfs", GetConfsReq.class, GetConfsRes.class, 21000));
        r0.put(GetChatbubbleConfsReq.class, new a("net.ihago.money.api.chatbubble", "Chatbubble", "GetChatbubbleConfs", GetChatbubbleConfsReq.class, GetChatbubbleConfsRes.class, 21000));
        r0.put(GetWheatCfgReq.class, new a("net.ihago.money.api.privilege", "Wheat", "GetWheatCfg", GetWheatCfgReq.class, GetWheatCfgRes.class, 21000));
        r0.put(GetUserIdentifyCardReq.class, new a("net.ihago.money.api.usercard", "UserCard", "GetUserIdentifyCard", GetUserIdentifyCardReq.class, GetUserIdentifyCardRes.class, 21000));
        r0.put(GetMedalsReq.class, new a("net.ihago.money.api.medal", "Medal", "GetMedals", GetMedalsReq.class, GetMedalsRes.class, 21000));
        r0.put(SendCodeReq.class, new a("net.ihago.ymicro.srv.uaasadmin", "UaasCSClient", "SendCode", SendCodeReq.class, SendCodeResp.class, 21000));
        r0.put(GetMemberListV2Req.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetMemberListV2", GetMemberListV2Req.class, GetMemberListV2Res.class, 21000));
        r0.put(CheckChannelBlackWhiteListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "CheckChannelBlackWhiteList", CheckChannelBlackWhiteListReq.class, CheckChannelBlackWhiteListRes.class, 21000));
        r0.put(GetMedalConfsReq.class, new a("net.ihago.money.api.medal", "Medal", "GetMedalConfs", GetMedalConfsReq.class, GetMedalConfsRes.class, 21000));
        r0.put(GetIdentifyCardConfigReq.class, new a("net.ihago.money.api.usercard", "UserCard", "GetIdentifyCardConfig", GetIdentifyCardConfigReq.class, GetIdentifyCardConfigRes.class, 21000));
        r0.put(GetHighContributorsReq.class, new a("net.ihago.money.api.family", "Family", "GetHighContributors", GetHighContributorsReq.class, GetHighContributorsRes.class, 21000));
        r0.put(GetBannedStatusReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetBannedStatus", GetBannedStatusReq.class, GetBannedStatusRes.class, 21000));
        r0.put(GetSpinachListBannersReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetSpinachListBanners", GetSpinachListBannersReq.class, GetSpinachListBannersRsp.class, 21000));
        r0.put(GetGameInfoReq.class, new a("net.ihago.money.api.gameuser", "Gameuser", "GetGameInfo", GetGameInfoReq.class, GetGameInfoRes.class, 21000));
        r0.put(net.ihago.money.api.anchortask.GetEntranceInfoReq.class, new a("net.ihago.money.api.anchortask", "Anchortask", "GetEntranceInfo", net.ihago.money.api.anchortask.GetEntranceInfoReq.class, net.ihago.money.api.anchortask.GetEntranceInfoRes.class, 21000));
    }

    private static void v1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetUserActivityInfoReq.class, new a("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetUserActivityInfo", GetUserActivityInfoReq.class, GetUserActivityInfoRes.class, 21000));
        r0.put(UpdateGameInfoReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "UpdateGameInfo", UpdateGameInfoReq.class, UpdateGameInfoRes.class, 21000));
        r0.put(PullPostingToolMusicTypeReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "PullPostingToolMusicType", PullPostingToolMusicTypeReq.class, PullPostingToolMusicTypeRes.class, 21000));
        r0.put(SetChannelPostDigestReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SetChannelPostDigest", SetChannelPostDigestReq.class, SetChannelPostDigestRes.class, 21000));
        r0.put(GetNearbyTabReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetNearbyTab", GetNearbyTabReq.class, GetNearbyTabRes.class, 21000));
        r0.put(ReceiveLottoAwardReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "ReceiveLottoAward", ReceiveLottoAwardReq.class, ReceiveLottoAwardRsp.class, 20000));
        r0.put(GetBarrageConfReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetBarrageConf", GetBarrageConfReq.class, GetBarrageConfRes.class, 21000));
        r0.put(RecGroup4GamePageReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "RecGroup4GamePage", RecGroup4GamePageReq.class, RecGroup4GamePageRes.class, 21000));
        r0.put(GetUserBeansInfoReq.class, new a("net.ihago.money.api.anchorlevel", "RoomData", "GetUserBeansInfo", GetUserBeansInfoReq.class, GetUserBeansInfoRes.class, 21000));
        r0.put(NotifyKTVSongChangeReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "NotifyKTVSongChange", NotifyKTVSongChangeReq.class, NotifyKTVSongChangeResp.class, 21000));
        r0.put(RemovePostTagReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "RemovePostTag", RemovePostTagReq.class, RemovePostTagRes.class, 21000));
        r0.put(GetKTVRoomBySongReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetKTVRoomBySong", GetKTVRoomBySongReq.class, GetKTVRoomBySongRes.class, 21000));
    }

    private static void w() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(TakeOffCurShowReq.class, new a("net.ihago.money.api.inshow", "Inshow", "TakeOffCurShow", TakeOffCurShowReq.class, TakeOffCurShowRes.class, 21000));
        r0.put(GetUserRoomRoleReq.class, new a("net.ihago.money.api.mgrstat", "Mgrstat", "GetUserRoomRole", GetUserRoomRoleReq.class, GetUserRoomRoleRes.class, 21000));
        r0.put(SetChannelPostTopReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SetChannelPostTop", SetChannelPostTopReq.class, SetChannelPostTopRes.class, 21000));
        r0.put(AdPlayReportReq.class, new a("net.ihago.money.api.adsleaderboard", "Adsleaderboard", "AdPlayReport", AdPlayReportReq.class, AdPlayReportRes.class, 21000));
        r0.put(ChooseSongLibReq.class, new a("net.ihago.room.srv.micup", "MicUP", "ChooseSongLib", ChooseSongLibReq.class, ChooseSongLibRes.class, 21000));
        r0.put(GetRoomCalculatorTypeReq.class, new a("net.ihago.room.api.calculator", "Calculator", "GetRoomCalculatorType", GetRoomCalculatorTypeReq.class, GetRoomCalculatorTypeRes.class, 21000));
        r0.put(StartReq.class, new a("net.ihago.channel.srv.share", "Share", "Start", StartReq.class, StartRes.class, 21000));
        r0.put(net.ihago.money.api.spinach.StartReq.class, new a("net.ihago.money.api.spinach", "Spinach", "Start", net.ihago.money.api.spinach.StartReq.class, net.ihago.money.api.spinach.StartRes.class, 21000));
        r0.put(DeliverChannelsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "DeliverChannels", DeliverChannelsReq.class, DeliverChannelsRes.class, 21000));
        r0.put(SetSeatCountReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetSeatCount", SetSeatCountReq.class, SetSeatCountRes.class, 21000));
        r0.put(GetInfoReq.class, new a("net.ihago.money.api.spinach", "Spinach", "GetInfo", GetInfoReq.class, GetInfoRes.class, 21000));
        r0.put(GetVoiceChatInviteMsgReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetVoiceChatInviteMsg", GetVoiceChatInviteMsgReq.class, GetVoiceChatInviteMsgResp.class, 21000));
        r0.put(IsGenerateDressReq.class, new a("net.ihago.money.api.dressup", "Dressup", "IsGenerateDress", IsGenerateDressReq.class, IsGenerateDressRes.class, 21000));
    }

    private static void w0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(SortAnchorQueueReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "SortAnchorQueue", SortAnchorQueueReq.class, SortAnchorQueueRes.class, 21000));
        r0.put(SetUserSwitchReq.class, new a("net.ihago.base.srv.switchs", "SwitchService", "SetUserSwitch", SetUserSwitchReq.class, SetUserSwitchRsp.class, 21000));
        r0.put(TestDelDailyCoinsReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TestDelDailyCoins", TestDelDailyCoinsReq.class, TestDelDailyCoinsRsp.class, 20000));
        r0.put(MgrAddGiftCardReq.class, new a("net.ihago.money.api.giftwall", "Giftwall", "MgrAddGiftCard", MgrAddGiftCardReq.class, MgrAddGiftCardRes.class, 21000));
        r0.put(SearchWordReq.class, new a("net.ihago.channel.srv.csearch", "Csearch", "SearchWord", SearchWordReq.class, SearchWordRes.class, 21000));
        r0.put(RandomWordReq.class, new a("net.ihago.money.api.hitbymouth", "Hitbymouth", "RandomWord", RandomWordReq.class, RandomWordRes.class, 21000));
        r0.put(GetLottoNumbersReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetLottoNumbers", GetLottoNumbersReq.class, GetLottoNumbersRsp.class, 20000));
        r0.put(GetChannelsByCategoryReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetChannelsByCategory", GetChannelsByCategoryReq.class, GetChannelsByCategoryRes.class, 21000));
        r0.put(ServerGetGangupGamesReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerGetGangupGames", ServerGetGangupGamesReq.class, ServerGetGangupGamesRes.class, 21000));
        r0.put(SubmitVoiceFilesReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "SubmitVoiceFiles", SubmitVoiceFilesReq.class, SubmitVoiceFilesRes.class, 21000));
        r0.put(IsActUidFromClientReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "IsActUidFromClient", IsActUidFromClientReq.class, IsActUidFromClientRsp.class, 20000));
        r0.put(GetOperatorReq.class, new a("net.ihago.channel.srv.edge", "Edge", "GetOperator", GetOperatorReq.class, GetOperatorRes.class, 21000));
        r0.put(GetUserLangReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetUserLang", GetUserLangReq.class, GetUserLangRes.class, 21000));
    }

    private static void w1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ExitPkReq.class, new a("net.ihago.channel.srv.innerpk", "Innerpk", "ExitPk", ExitPkReq.class, ExitPkRes.class, 21000));
        r0.put(net.ihago.show.api.pk.ExitPkReq.class, new a("net.ihago.show.api.pk", "Pk", "ExitPk", net.ihago.show.api.pk.ExitPkReq.class, net.ihago.show.api.pk.ExitPkRes.class, 21000));
        r0.put(BatchGetBookUsersReq.class, new a("net.ihago.channel.srv.callact", "Callact", "BatchGetBookUsers", BatchGetBookUsersReq.class, BatchGetBookUsersRes.class, 21000));
        r0.put(GetPkConfigReq.class, new a("net.ihago.show.api.pk", "Pk", "GetPkConfig", GetPkConfigReq.class, GetPkConfigRes.class, 21000));
        r0.put(GetWeekTopFamiliesReq.class, new a("net.ihago.money.api.family", "Family", "GetWeekTopFamilies", GetWeekTopFamiliesReq.class, GetWeekTopFamiliesRes.class, 21000));
        r0.put(FixZombieReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "FixZombie", FixZombieReq.class, FixZombieRes.class, 21000));
        r0.put(SearchTagReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "SearchTag", SearchTagReq.class, SearchTagRes.class, 21000));
        r0.put(KaraokeStartSingReq.class, new a("net.ihago.ktv.api.biz", "Biz", "KaraokeStartSing", KaraokeStartSingReq.class, KaraokeStartSingRsp.class, 20000));
        r0.put(GetAwardReq.class, new a("net.ihago.act.api.returnusers", "ReturnUsersServices", "GetAward", GetAwardReq.class, GetAwardRsp.class, 21000));
        r0.put(GetVipSeatGiftDataReq.class, new a("net.ihago.room.srv.makefriend", "Friend", "GetVipSeatGiftData", GetVipSeatGiftDataReq.class, GetVipSeatGiftDataRes.class, 21000));
        r0.put(ServerGetChannelTagIconReq.class, new a("net.ihago.rec.srv.home", "Home", "ServerGetChannelTagIcon", ServerGetChannelTagIconReq.class, ServerGetChannelTagIconRes.class, 21000));
        r0.put(SetFakeOnlineNumReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetFakeOnlineNum", SetFakeOnlineNumReq.class, SetFakeOnlineNumRes.class, 21000));
        r0.put(InvokeAiMsgReq.class, new a("net.ihago.social.api.aiencourage", "AiEncourageService", "InvokeAiMsg", InvokeAiMsgReq.class, InvokeAiMsgRsp.class, 20000));
        r0.put(GetPermissionStatusReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetPermissionStatus", GetPermissionStatusReq.class, GetPermissionStatusRes.class, 21000));
    }

    private static void x() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(CheckFakeStrategyReq.class, new a("net.ihago.ymicro.srv.gamemall", "GameMallConf", "CheckFakeStrategy", CheckFakeStrategyReq.class, CheckFakeStrategyRes.class, 21000));
        r0.put(GetHomeGameResultConfigReq.class, new a("net.ihago.chatroom.srv.gameplugin", "GameResult", "GetHomeGameResultConfig", GetHomeGameResultConfigReq.class, GetHomeGameResultConfigRes.class, 21000));
        r0.put(GetCpListReq.class, new a("net.ihago.money.api.couples", "Couples", "GetCpList", GetCpListReq.class, GetCpListRes.class, 21000));
        r0.put(GetCinfoByVCIDReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetCinfoByVCID", GetCinfoByVCIDReq.class, GetCinfoByVCIDRes.class, 21000));
        r0.put(StartDoubleProcessReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "StartDoubleProcess", StartDoubleProcessReq.class, StartDoubleProcessRsp.class, 20000));
        r0.put(GetGlobalExchangeLogsReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetGlobalExchangeLogs", GetGlobalExchangeLogsReq.class, GetGlobalExchangeLogsRsp.class, 20000));
        r0.put(GetNoticeUserInfoReq.class, new a("net.ihago.room.srv.follow", "Follow", "GetNoticeUserInfo", GetNoticeUserInfoReq.class, GetNoticeUserInfoRes.class, 20000));
        r0.put(IssueGoldCoinReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "IssueGoldCoin", IssueGoldCoinReq.class, IssueGoldCoinRsp.class, 20000));
        r0.put(GetRoomPopRankSimpleInfoReq.class, new a("net.ihago.space.ktv.popularity", "Popularity", "GetRoomPopRankSimpleInfo", GetRoomPopRankSimpleInfoReq.class, GetRoomPopRankSimpleInfoRes.class, 21000));
        r0.put(BadgeAttachReq.class, new a("net.ihago.money.api.fans_club", "FansClub", "BadgeAttach", BadgeAttachReq.class, BadgeAttachRsp.class, 21000));
        r0.put(SetPartyBackgroundReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SetPartyBackground", SetPartyBackgroundReq.class, SetPartyBackgroundRes.class, 21000));
        r0.put(GetUserWheatReq.class, new a("net.ihago.money.api.privilege", "Wheat", "GetUserWheat", GetUserWheatReq.class, GetUserWheatRes.class, 21000));
        r0.put(GetMyRoomStateReq.class, new a("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetMyRoomState", GetMyRoomStateReq.class, GetMyRoomStateRes.class, 21000));
        r0.put(AcceptFamilyCreateTogetherInviteReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "AcceptFamilyCreateTogetherInvite", AcceptFamilyCreateTogetherInviteReq.class, AcceptFamilyCreateTogetherInviteRes.class, 21000));
        r0.put(ExitGameResultPageReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "ExitGameResultPage", ExitGameResultPageReq.class, ExitGameResultPageRes.class, 21000));
    }

    private static void x0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetOfficialAccountReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetOfficialAccount", GetOfficialAccountReq.class, GetOfficialAccountRes.class, 21000));
        r0.put(ReplyMessageReq.class, new a("net.ihago.act.api.lowactive", "NewUserPath", "ReplyMessage", ReplyMessageReq.class, BlankRsp.class, 21000));
        r0.put(GetAllGroupTabsReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetAllGroupTabs", GetAllGroupTabsReq.class, GetAllGroupTabsRes.class, 21000));
        r0.put(net.ihago.room.api.rrec.GetAllGroupTabsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetAllGroupTabs", net.ihago.room.api.rrec.GetAllGroupTabsReq.class, net.ihago.room.api.rrec.GetAllGroupTabsRes.class, 21000));
        r0.put(GetCInfoDynamicReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetCInfoDynamic", GetCInfoDynamicReq.class, GetCInfoDynamicRes.class, 21000));
        r0.put(GetInshowsReq.class, new a("net.ihago.money.api.inshow", "Inshow", "GetInshows", GetInshowsReq.class, GetInshowsRes.class, 21000));
        r0.put(MultiVideoMatchReq.class, new a("net.ihago.room.api.rrec", "Match", "MultiVideoMatch", MultiVideoMatchReq.class, MultiVideoMatchRes.class, 21000));
        r0.put(DelActivityConfigReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "DelActivityConfig", DelActivityConfigReq.class, DelActivityConfigRsp.class, 20000));
        r0.put(GetChannelPostsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetChannelPosts", GetChannelPostsReq.class, GetChannelPostsRes.class, 21000));
        r0.put(GetUserTwoWayMatchHistoryReq.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetUserTwoWayMatchHistory", GetUserTwoWayMatchHistoryReq.class, GetUserTwoWayMatchHistoryRes.class, 21000));
        r0.put(UnsetDigestPostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "UnsetDigestPost", UnsetDigestPostReq.class, UnsetDigestPostRes.class, 21000));
        r0.put(GetFamilyRoomListReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetFamilyRoomList", GetFamilyRoomListReq.class, GetFamilyRoomListRes.class, 21000));
        r0.put(GetRankReq.class, new a("net.ihago.money.api.family", "Family", "GetRank", GetRankReq.class, GetRankRes.class, 21000));
        r0.put(net.ihago.money.api.hitbymouth.GetRankReq.class, new a("net.ihago.money.api.hitbymouth", "Hitbymouth", "GetRank", net.ihago.money.api.hitbymouth.GetRankReq.class, net.ihago.money.api.hitbymouth.GetRankRes.class, 21000));
    }

    private static void x1() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetBulletinPushInfoReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "GetBulletinPushInfo", GetBulletinPushInfoReq.class, GetBulletinPushInfoRes.class, 21000));
        r0.put(GetFrontPageMoreReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetFrontpageMore", GetFrontPageMoreReq.class, GetFrontPageMoreResp.class, 21000));
        r0.put(IsUpgradeReq.class, new a("net.ihago.room.srv.follow", "Follow", "IsUpgrade", IsUpgradeReq.class, IsUpgradeRes.class, 21000));
        r0.put(ListRechargeTabInfoReq.class, new a("net.ihago.money.api.paylevel", "Paylevel", "ListRechargeTabInfo", ListRechargeTabInfoReq.class, ListRechargeTabInfoRes.class, 21000));
        r0.put(PullBifollowListReq.class, new a("net.ihago.room.srv.follow", "Follow", "PullBifollowList", PullBifollowListReq.class, PullBifollowListRes.class, 20000));
        r0.put(GetRechargePhoneRecordReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetRechargePhoneRecord", GetRechargePhoneRecordReq.class, GetRechargePhoneRecordRsp.class, 20000));
        r0.put(ChangeToShowAnimationStageReq.class, new a("net.ihago.room.srv.makefriend", "Friend", "ChangeToShowAnimationStage", ChangeToShowAnimationStageReq.class, ChangeToShowAnimationStageRes.class, 21000));
        r0.put(GetTeamsReq.class, new a("net.ihago.room.srv.teamupmatch", "Teamupmatch", "GetTeams", GetTeamsReq.class, GetTeamsRes.class, 21000));
        r0.put(InviteFansReq.class, new a("net.ihago.room.srv.follow", "Follow", "InviteFans", InviteFansReq.class, InviteFansRes.class, 21000));
        r0.put(GetBgmInfringedPostInfoReq.class, new a("net.ihago.inform.srv.mgr", "InformAgainst", "GetBgmInfringedPostInfo", GetBgmInfringedPostInfoReq.class, GetBgmInfringedPostInfoRes.class, 21000));
        r0.put(GetEmojiTaskStatusReq.class, new a("net.ihago.channel.srv.themeroom", "Themeroom", "GetEmojiTaskStatus", GetEmojiTaskStatusReq.class, GetEmojiTaskStatusRes.class, 21000));
        r0.put(ChangeJoinMicTypeReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "ChangeJoinMicType", ChangeJoinMicTypeReq.class, ChangeJoinMicTypeRes.class, 21000));
        r0.put(TeamUpMicQueueJoinReq.class, new a("net.ihago.channel.srv.edge", "Edge", "TeamUpMicQueueJoin", TeamUpMicQueueJoinReq.class, TeamUpMicQueueJoinRes.class, 21000));
        r0.put(GetConcatRedPointReq.class, new a("net.ihago.base.srv.addrlist", "Addrlist", "GetConcatRedPoint", GetConcatRedPointReq.class, GetConcatRedPointRsp.class, 21000));
    }

    private static void y() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetOpRoomPanelReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetOpRoomPanel", GetOpRoomPanelReq.class, GetOpRoomPanelResp.class, 21000));
        r0.put(GetGameBriefInfoReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameBriefInfo", GetGameBriefInfoReq.class, GetGameBriefInfoRes.class, 21000));
        r0.put(ReadChannelPostsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "ReadChannelPosts", ReadChannelPostsReq.class, ReadChannelPostsRes.class, 21000));
        r0.put(GetGuideInfoReq.class, new a("net.ihago.money.api.noblerebate", "Noblerebateguide", "GetGuideInfo", GetGuideInfoReq.class, GetGuideInfoRsp.class, 21000));
        r0.put(net.ihago.money.api.rechargepoint.GetGuideInfoReq.class, new a("net.ihago.money.api.rechargepoint", "Rechargepoint", "GetGuideInfo", net.ihago.money.api.rechargepoint.GetGuideInfoReq.class, net.ihago.money.api.rechargepoint.GetGuideInfoRsp.class, 21000));
        r0.put(SetDisturbSwitchReq.class, new a("net.ihago.msg.api.msg", "Msg", "SetDisturbSwitch", SetDisturbSwitchReq.class, SetDisturbSwitchRes.class, 21000));
        r0.put(CreateTeamReq.class, new a("net.ihago.channel.srv.teamBattle", "Team", "CreateTeam", CreateTeamReq.class, CreateTeamRes.class, 21000));
        r0.put(net.ihago.money.api.fleettask.CreateTeamReq.class, new a("net.ihago.money.api.fleettask", "Fleettask", "CreateTeam", net.ihago.money.api.fleettask.CreateTeamReq.class, net.ihago.money.api.fleettask.CreateTeamRes.class, 21000));
        r0.put(net.ihago.interact.api.room.GetGameInfoReq.class, new a("net.ihago.interact.api.room", "GameFootballApi", "GetGameInfo", net.ihago.interact.api.room.GetGameInfoReq.class, net.ihago.interact.api.room.GetGameInfoRes.class, 21000));
        r0.put(net.ihago.money.api.hitbymouth.GetGameInfoReq.class, new a("net.ihago.money.api.hitbymouth", "Hitbymouth", "GetGameInfo", net.ihago.money.api.hitbymouth.GetGameInfoReq.class, net.ihago.money.api.hitbymouth.GetGameInfoRes.class, 21000));
    }

    private static void y0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(ListSubGroupsReq.class, new a("net.ihago.base.srv.pubsubgroup", "Pubsubgroup", "ListSubGroups", ListSubGroupsReq.class, ListSubGroupsRes.class, 21000));
        r0.put(TreasureWinnerReq.class, new a("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "TreasureWinner", TreasureWinnerReq.class, TreasureWinnerRsp.class, 20000));
        r0.put(GetMarqueeReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetMarquee", GetMarqueeReq.class, GetMarqueeRes.class, 21000));
        r0.put(GetRoomLevelReq.class, new a("net.ihago.money.api.theme3d", "Theme3D", "GetRoomLevel", GetRoomLevelReq.class, GetRoomLevelRes.class, 21000));
        r0.put(SendPacketReq.class, new a("net.ihago.money.api.redpacket", "Redpacket", "SendPacket", SendPacketReq.class, SendPacketRes.class, 21000));
        r0.put(GetSharedUsersReq.class, new a("net.ihago.base.srv.strategy", "Strategy", "GetSharedUsers", GetSharedUsersReq.class, GetSharedUsersRes.class, 21000));
        r0.put(BatchGetActInfoReq.class, new a("net.ihago.channel.srv.callact", "Callact", "BatchGetActInfo", BatchGetActInfoReq.class, BatchGetActInfoRes.class, 21000));
        r0.put(GetFullRelationsReq.class, new a("net.ihago.room.srv.follow", "Follow", "GetFullRelations", GetFullRelationsReq.class, GetFullRelationsRes.class, 21000));
        r0.put(QueueResortReq.class, new a("net.ihago.room.srv.micqueue", "Micqueue", "QueueResort", QueueResortReq.class, QueueResortRes.class, 21000));
        r0.put(JoinAnchorQueueReq.class, new a("net.ihago.channel.srv.carousel", "Carousel", "JoinAnchorQueue", JoinAnchorQueueReq.class, JoinAnchorQueueRes.class, 21000));
        r0.put(GetLabelMetasReq.class, new a("net.ihago.room.api.relationchainrrec", "Relationchainrrec", "GetLabelMetas", GetLabelMetasReq.class, GetLabelMetasRes.class, 21000));
        r0.put(GetWalletBannerInfoReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetWalletBannerInfo", GetWalletBannerInfoReq.class, GetWalletBannerInfoRsp.class, 20000));
    }

    private static void z() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(net.ihago.money.api.truthordare.GetGameInfoReq.class, new a("net.ihago.money.api.truthordare", "Truthordare", "GetGameInfo", net.ihago.money.api.truthordare.GetGameInfoReq.class, GetGameInfoRsp.class, 21000));
        r0.put(net.ihago.rec.srv.home.GetGameInfoReq.class, new a("net.ihago.rec.srv.home", "Home", "GetGameInfo", net.ihago.rec.srv.home.GetGameInfoReq.class, net.ihago.rec.srv.home.GetGameInfoRes.class, 21000));
        r0.put(IsActUidFromServerReq.class, new a("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "IsActUidFromServer", IsActUidFromServerReq.class, IsActUidFromServerRsp.class, 20000));
        r0.put(GetValidActivityReq.class, new a("net.ihago.room.srv.navigationbar", "Navigationbar", "GetValidActivity", GetValidActivityReq.class, GetValidActivityRes.class, 21000));
        r0.put(SendShoutReq.class, new a("net.ihago.money.api.nobleprize", "NoblePrize", "SendShout", SendShoutReq.class, SendShoutRes.class, 21000));
        r0.put(GetStartUpNoticeReq.class, new a("net.ihago.channel.srv.edge", "Edge", "GetStartUpNotice", GetStartUpNoticeReq.class, GetStartUpNoticeRes.class, 21000));
        r0.put(KickOffReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "KickOff", KickOffReq.class, KickOffRes.class, 21000));
        r0.put(BatchGetUserDressingReq.class, new a("net.ihago.money.api.dressup", "Dressup", "BatchGetDressing", BatchGetUserDressingReq.class, BatchGetUserDressingRes.class, 21000));
        r0.put(AddCpMicwaveReq.class, new a("net.ihago.money.api.micwave", "Micwave", "AddCpMicwave", AddCpMicwaveReq.class, AddCpMicwaveRsp.class, 21000));
        r0.put(PostReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "Post", PostReq.class, PostRes.class, 21000));
        r0.put(GetPlayTogetherUsersReq.class, new a("net.ihago.game.srv.gameinfo", "GameInfo", "GetPlayTogetherUsers", GetPlayTogetherUsersReq.class, GetPlayTogetherUsersRes.class, 21000));
        r0.put(RemoveBlackReq.class, new a("net.ihago.room.srv.follow", "FRelation", "RemoveBlack", RemoveBlackReq.class, RemoveBlackRes.class, 21000));
        r0.put(GetContributionMonthStarReq.class, new a("net.ihago.money.api.charm", "Charm", "GetContributionMonthStar", GetContributionMonthStarReq.class, GetContributionMonthStarRes.class, 21000));
        r0.put(Get3DSongListReq.class, new a("net.ihago.ktv.api.search", "Search", "Get3DSongList", Get3DSongListReq.class, Get3DSongListRes.class, 21000));
    }

    private static void z0() {
        Map<Class<? extends AndroidMessage>, a<? extends AndroidMessage, ? extends AndroidMessage>> r0 = a;
        r0.put(GetNoticeUserChannelInfoReq.class, new a("net.ihago.room.srv.follow", "Follow", "GetNoticeUserChannelInfo", GetNoticeUserChannelInfoReq.class, GetNoticeUserChannelInfoRes.class, 21000));
        r0.put(SitdownApplyReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SitdownApply", SitdownApplyReq.class, SitdownApplyRes.class, 21000));
        r0.put(GetSingerReq.class, new a("net.ihago.ktv.api.search", "Search", "GetSinger", GetSingerReq.class, GetSingerRsp.class, 20000));
        r0.put(SendMsgReq.class, new a("net.ihago.channel.srv.mgr", "Channel", "SendMsg", SendMsgReq.class, SendMsgRes.class, 21000));
        r0.put(net.ihago.im.srv.limited.SendMsgReq.class, new a("net.ihago.im.srv.limited", "LimitedIM", "SendMsg", net.ihago.im.srv.limited.SendMsgReq.class, net.ihago.im.srv.limited.SendMsgRes.class, 21000));
        r0.put(UpdateUserGenderReq.class, new a("net.ihago.money.api.dressup", "Dressup", "UpdateUserGender", UpdateUserGenderReq.class, UpdateUserGenderRes.class, 21000));
        r0.put(CheckUsersMatchHistoryReq.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "CheckUsersMatchHistory", CheckUsersMatchHistoryReq.class, CheckUsersMatchHistoryRes.class, 21000));
        r0.put(GetNpsReq.class, new a("net.ihago.base.srv.questionnaire", "Question", "GetNps", GetNpsReq.class, GetNpsRes.class, 21000));
        r0.put(GetMatchPriceReq.class, new a("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetMatchPrice", GetMatchPriceReq.class, GetMatchPriceRes.class, 21000));
        r0.put(GetHotTagsReq.class, new a("net.ihago.bbs.srv.mgr", "Bbs", "GetHotTags", GetHotTagsReq.class, GetHotTagsRes.class, 21000));
        r0.put(GetCharmValueRequest.class, new a("net.ihago.money.api.pay", "Pay", "GetCharmValue", GetCharmValueRequest.class, GetCharmValueResponse.class, 20000));
        r0.put(GetChannels4GameHomePageReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetChannels4GameHomePage", GetChannels4GameHomePageReq.class, GetChannels4GameHomePageRes.class, 21000));
        r0.put(GetAllRoomsReq.class, new a("net.ihago.room.api.rrec", "RoomRec", "GetAllRooms", GetAllRoomsReq.class, GetAllRoomsRes.class, 20000));
    }
}
