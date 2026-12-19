package ikxd.pkgame;

import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class IKXDPkGameProto extends AndroidMessage<IKXDPkGameProto, Builder> {
    public static final ProtoAdapter<IKXDPkGameProto> ADAPTER = null;
    public static final Parcelable.Creator<IKXDPkGameProto> CREATOR = null;
    public static final IKXDPKGameUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "ikxd.pkgame.AcceptMatchInviteNotify#ADAPTER", tag = 86)
    public final AcceptMatchInviteNotify accept_match_invite_notify;

    @WireField(adapter = "ikxd.pkgame.AcceptMatchInviteReq#ADAPTER", tag = 88)
    public final AcceptMatchInviteReq accept_match_invite_req;

    @WireField(adapter = "ikxd.pkgame.AcceptMatchInviteRes#ADAPTER", tag = 89)
    public final AcceptMatchInviteRes accept_match_invite_res;

    @WireField(adapter = "ikxd.pkgame.CancelMatchInviteNotify#ADAPTER", tag = 87)
    public final CancelMatchInviteNotify cancel_match_invite_notify;

    @WireField(adapter = "ikxd.pkgame.CreateTeamReq#ADAPTER", tag = 100)
    public final CreateTeamReq create_team_req;

    @WireField(adapter = "ikxd.pkgame.CreateTeamRes#ADAPTER", tag = 101)
    public final CreateTeamRes create_team_res;

    @WireField(adapter = "ikxd.pkgame.GameDownloadFinishReq#ADAPTER", tag = 92)
    public final GameDownloadFinishReq game_download_finish_req;

    @WireField(adapter = "ikxd.pkgame.GameDownloadFinishRes#ADAPTER", tag = 93)
    public final GameDownloadFinishRes game_download_finish_res;

    @WireField(adapter = "ikxd.pkgame.GameVersionLimitReq#ADAPTER", tag = CrashConfig.DEFAULT_MAX_NO_OF_LINES)
    public final GameVersionLimitReq game_version_limit_req;

    @WireField(adapter = "ikxd.pkgame.GameVersionLimitRes#ADAPTER", tag = 201)
    public final GameVersionLimitRes game_version_limit_res;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.pkgame.ImCancelCreateTeamReq#ADAPTER", tag = LocationRequest.PRIORITY_LOW_POWER)
    public final ImCancelCreateTeamReq im_cancel_create_team_req;

    @WireField(adapter = "ikxd.pkgame.ImCancelCreateTeamRes#ADAPTER", tag = LocationRequest.PRIORITY_NO_POWER)
    public final ImCancelCreateTeamRes im_cancel_create_team_res;

    @WireField(adapter = "ikxd.pkgame.ImInviteCreateTeamReq#ADAPTER", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final ImInviteCreateTeamReq im_invite_create_team_req;

    @WireField(adapter = "ikxd.pkgame.ImInviteCreateTeamRes#ADAPTER", tag = 103)
    public final ImInviteCreateTeamRes im_invite_create_team_res;

    @WireField(adapter = "ikxd.pkgame.PPkGameImPkAcceptNotify#ADAPTER", tag = 61)
    public final PPkGameImPkAcceptNotify im_pk_accept_notify;

    @WireField(adapter = "ikxd.pkgame.PPkGameImPkAcceptReq#ADAPTER", tag = 59)
    public final PPkGameImPkAcceptReq im_pk_accept_req;

    @WireField(adapter = "ikxd.pkgame.PPkGameImPkAcceptRes#ADAPTER", tag = 60)
    public final PPkGameImPkAcceptRes im_pk_accept_res;

    @WireField(adapter = "ikxd.pkgame.PPkGameImPkCancelNotify#ADAPTER", tag = 65)
    public final PPkGameImPkCancelNotify im_pk_cancel_notify;

    @WireField(adapter = "ikxd.pkgame.PPkGameImPkCancelReq#ADAPTER", tag = 63)
    public final PPkGameImPkCancelReq im_pk_cancel_req;

    @WireField(adapter = "ikxd.pkgame.PPkGameImPkCancelRes#ADAPTER", tag = 64)
    public final PPkGameImPkCancelRes im_pk_cancel_res;

    @WireField(adapter = "ikxd.pkgame.PPKGameImPkCheckReq#ADAPTER", tag = 68)
    public final PPKGameImPkCheckReq im_pk_check_req;

    @WireField(adapter = "ikxd.pkgame.PPKGameImPkCheckRes#ADAPTER", tag = 69)
    public final PPKGameImPkCheckRes im_pk_check_res;

    @WireField(adapter = "ikxd.pkgame.PPkGameImPkNotify#ADAPTER", tag = 62)
    public final PPkGameImPkNotify im_pk_notify;

    @WireField(adapter = "ikxd.pkgame.PPkGameImPkReq#ADAPTER", tag = 57)
    public final PPkGameImPkReq im_pk_req;

    @WireField(adapter = "ikxd.pkgame.PPkGameImPkRes#ADAPTER", tag = 58)
    public final PPkGameImPkRes im_pk_res;

    @WireField(adapter = "ikxd.pkgame.IndepGameAcceptReq#ADAPTER", tag = 79)
    public final IndepGameAcceptReq indep_game_accept_req;

    @WireField(adapter = "ikxd.pkgame.IndepGameAcceptRes#ADAPTER", tag = 80)
    public final IndepGameAcceptRes indep_game_accept_res;

    @WireField(adapter = "ikxd.pkgame.JoinTeamReq#ADAPTER", tag = 106)
    public final JoinTeamReq join_team_req;

    @WireField(adapter = "ikxd.pkgame.JoinTeamRes#ADAPTER", tag = 107)
    public final JoinTeamRes join_team_res;

    @WireField(adapter = "ikxd.pkgame.LeaveTeamReq#ADAPTER", tag = 108)
    public final LeaveTeamReq leave_team_req;

    @WireField(adapter = "ikxd.pkgame.LeaveTeamRes#ADAPTER", tag = 109)
    public final LeaveTeamRes leave_team_res;

    @WireField(adapter = "ikxd.pkgame.MatchInviteNotify#ADAPTER", tag = 85)
    public final MatchInviteNotify match_invite_notify;

    @WireField(adapter = "ikxd.pkgame.RejectMatchInviteReq#ADAPTER", tag = 90)
    public final RejectMatchInviteReq reject_match_invite_req;

    @WireField(adapter = "ikxd.pkgame.RejectMatchInviteRes#ADAPTER", tag = 91)
    public final RejectMatchInviteRes reject_match_invite_res;

    @WireField(adapter = "ikxd.pkgame.SendAiImReq#ADAPTER", tag = 81)
    public final SendAiImReq send_ai_im_req;

    @WireField(adapter = "ikxd.pkgame.SendAiImRes#ADAPTER", tag = 82)
    public final SendAiImRes send_ai_im_res;

    @WireField(adapter = "ikxd.pkgame.PPkGameSinglePlayerGameReq#ADAPTER", tag = 66)
    public final PPkGameSinglePlayerGameReq single_player_game_req;

    @WireField(adapter = "ikxd.pkgame.PPkGameSinglePlayerGameRes#ADAPTER", tag = 67)
    public final PPkGameSinglePlayerGameRes single_player_game_res;

    @WireField(adapter = "ikxd.pkgame.TeamChangeNotify#ADAPTER", tag = 110)
    public final TeamChangeNotify team_change_notify;

    @WireField(adapter = "ikxd.pkgame.TeamChangeTemplateReq#ADAPTER", tag = 129)
    public final TeamChangeTemplateReq team_change_template_req;

    @WireField(adapter = "ikxd.pkgame.TeamChangeTemplateRes#ADAPTER", tag = 130)
    public final TeamChangeTemplateRes team_change_template_res;

    @WireField(adapter = "ikxd.pkgame.TeamGetGameInfoReq#ADAPTER", tag = 124)
    public final TeamGetGameInfoReq team_get_game_info_req;

    @WireField(adapter = "ikxd.pkgame.TeamGetGameInfoRes#ADAPTER", tag = 125)
    public final TeamGetGameInfoRes team_get_game_info_res;

    @WireField(adapter = "ikxd.pkgame.TeamGetTeamInfoReq#ADAPTER", tag = 122)
    public final TeamGetTeamInfoReq team_get_team_info_req;

    @WireField(adapter = "ikxd.pkgame.TeamGetTeamInfoRes#ADAPTER", tag = 123)
    public final TeamGetTeamInfoRes team_get_team_info_res;

    @WireField(adapter = "ikxd.pkgame.TeamHeartbeatReq#ADAPTER", tag = 111)
    public final TeamHeartbeatReq team_heartbeat_req;

    @WireField(adapter = "ikxd.pkgame.TeamHeartbeatRes#ADAPTER", tag = 112)
    public final TeamHeartbeatRes team_heartbeat_res;

    @WireField(adapter = "ikxd.pkgame.TeamImInviteAcceptNotify#ADAPTER", tag = TJ.FLAG_FORCESSE3)
    public final TeamImInviteAcceptNotify team_im_invite_accept_notify;

    @WireField(adapter = "ikxd.pkgame.TeamImInviteAcceptReq#ADAPTER", tag = 126)
    public final TeamImInviteAcceptReq team_im_invite_accept_req;

    @WireField(adapter = "ikxd.pkgame.TeamImInviteAcceptRes#ADAPTER", tag = 127)
    public final TeamImInviteAcceptRes team_im_invite_accept_res;

    @WireField(adapter = "ikxd.pkgame.TeamMatchCancelNotify#ADAPTER", tag = 119)
    public final TeamMatchCancelNotify team_match_cancel_notify;

    @WireField(adapter = "ikxd.pkgame.TeamMatchCancelReq#ADAPTER", tag = 117)
    public final TeamMatchCancelReq team_match_cancel_req;

    @WireField(adapter = "ikxd.pkgame.TeamMatchCancelRes#ADAPTER", tag = 118)
    public final TeamMatchCancelRes team_match_cancel_res;

    @WireField(adapter = "ikxd.pkgame.TeamMatchNotify#ADAPTER", tag = 116)
    public final TeamMatchNotify team_match_notify;

    @WireField(adapter = "ikxd.pkgame.TeamMatchReq#ADAPTER", tag = 113)
    public final TeamMatchReq team_match_req;

    @WireField(adapter = "ikxd.pkgame.TeamMatchRes#ADAPTER", tag = 114)
    public final TeamMatchRes team_match_res;

    @WireField(adapter = "ikxd.pkgame.TeamMatchStartNotify#ADAPTER", tag = 115)
    public final TeamMatchStartNotify team_match_start_notify;

    @WireField(adapter = "ikxd.pkgame.TeamPlayAgainReq#ADAPTER", tag = 120)
    public final TeamPlayAgainReq team_play_again_req;

    @WireField(adapter = "ikxd.pkgame.TeamPlayAgainRes#ADAPTER", tag = 121)
    public final TeamPlayAgainRes team_play_again_res;

    @WireField(adapter = "ikxd.pkgame.IKXDPKGameUri#ADAPTER", tag = 2)
    public final IKXDPKGameUri uri;

    @WireField(adapter = "ikxd.pkgame.User2V2MatchNotify#ADAPTER", tag = 83)
    public final User2V2MatchNotify user_2V2_match_notify;

    @WireField(adapter = "ikxd.pkgame.User2V2TeammateLeaveNotify#ADAPTER", tag = 84)
    public final User2V2TeammateLeaveNotify user_2V2_teammate_leave_notify;

    @WireField(adapter = "ikxd.pkgame.PPkGameUserMatchCancelReq#ADAPTER", tag = 53)
    public final PPkGameUserMatchCancelReq user_match_cancel_req;

    @WireField(adapter = "ikxd.pkgame.PPkGameUserMatchCancelRes#ADAPTER", tag = 54)
    public final PPkGameUserMatchCancelRes user_match_cancel_res;

    @WireField(adapter = "ikxd.pkgame.PPkGameUserMatchHeartbeatReq#ADAPTER", tag = 55)
    public final PPkGameUserMatchHeartbeatReq user_match_heartbeat_req;

    @WireField(adapter = "ikxd.pkgame.PPkGameUserMatchHeartbeatRes#ADAPTER", tag = 56)
    public final PPkGameUserMatchHeartbeatRes user_match_heartbeat_res;

    @WireField(adapter = "ikxd.pkgame.PPkGameUserMatchNotify#ADAPTER", tag = 52)
    public final PPkGameUserMatchNotify user_match_notify;

    @WireField(adapter = "ikxd.pkgame.PPkGameUserMatchReq#ADAPTER", tag = 50)
    public final PPkGameUserMatchReq user_match_req;

    @WireField(adapter = "ikxd.pkgame.PPkGameUserMatchRes#ADAPTER", tag = 51)
    public final PPkGameUserMatchRes user_match_res;

    @WireField(adapter = "ikxd.pkgame.UserMatchToIMCancelReq#ADAPTER", tag = 73)
    public final UserMatchToIMCancelReq user_match_to_im_cancel_req;

    @WireField(adapter = "ikxd.pkgame.UserMatchToIMCancelRes#ADAPTER", tag = 74)
    public final UserMatchToIMCancelRes user_match_to_im_cancel_res;

    @WireField(adapter = "ikxd.pkgame.UserMatchToIMHeartbeatReq#ADAPTER", tag = 75)
    public final UserMatchToIMHeartbeatReq user_match_to_im_heart_req;

    @WireField(adapter = "ikxd.pkgame.UserMatchToIMHeartbeatRes#ADAPTER", tag = 76)
    public final UserMatchToIMHeartbeatRes user_match_to_im_heart_res;

    @WireField(adapter = "ikxd.pkgame.UserMatchToIMNotify#ADAPTER", tag = 72)
    public final UserMatchToIMNotify user_match_to_im_notify;

    @WireField(adapter = "ikxd.pkgame.UserMatchToIMRecentRecordReq#ADAPTER", tag = 77)
    public final UserMatchToIMRecentRecordReq user_match_to_im_recent_record_req;

    @WireField(adapter = "ikxd.pkgame.UserMatchToIMRecentRecordRes#ADAPTER", tag = 78)
    public final UserMatchToIMRecentRecordRes user_match_to_im_recent_record_res;

    @WireField(adapter = "ikxd.pkgame.UserMatchToIMReq#ADAPTER", tag = ModuleDescriptor.MODULE_VERSION)
    public final UserMatchToIMReq user_match_to_im_req;

    @WireField(adapter = "ikxd.pkgame.UserMatchToIMRes#ADAPTER", tag = 71)
    public final UserMatchToIMRes user_match_to_im_res;

    public static final class Builder extends Message.Builder<IKXDPkGameProto, Builder> {
        private int _uri_value;
        public AcceptMatchInviteNotify accept_match_invite_notify;
        public AcceptMatchInviteReq accept_match_invite_req;
        public AcceptMatchInviteRes accept_match_invite_res;
        public CancelMatchInviteNotify cancel_match_invite_notify;
        public CreateTeamReq create_team_req;
        public CreateTeamRes create_team_res;
        public GameDownloadFinishReq game_download_finish_req;
        public GameDownloadFinishRes game_download_finish_res;
        public GameVersionLimitReq game_version_limit_req;
        public GameVersionLimitRes game_version_limit_res;
        public Header header;
        public ImCancelCreateTeamReq im_cancel_create_team_req;
        public ImCancelCreateTeamRes im_cancel_create_team_res;
        public ImInviteCreateTeamReq im_invite_create_team_req;
        public ImInviteCreateTeamRes im_invite_create_team_res;
        public PPkGameImPkAcceptNotify im_pk_accept_notify;
        public PPkGameImPkAcceptReq im_pk_accept_req;
        public PPkGameImPkAcceptRes im_pk_accept_res;
        public PPkGameImPkCancelNotify im_pk_cancel_notify;
        public PPkGameImPkCancelReq im_pk_cancel_req;
        public PPkGameImPkCancelRes im_pk_cancel_res;
        public PPKGameImPkCheckReq im_pk_check_req;
        public PPKGameImPkCheckRes im_pk_check_res;
        public PPkGameImPkNotify im_pk_notify;
        public PPkGameImPkReq im_pk_req;
        public PPkGameImPkRes im_pk_res;
        public IndepGameAcceptReq indep_game_accept_req;
        public IndepGameAcceptRes indep_game_accept_res;
        public JoinTeamReq join_team_req;
        public JoinTeamRes join_team_res;
        public LeaveTeamReq leave_team_req;
        public LeaveTeamRes leave_team_res;
        public MatchInviteNotify match_invite_notify;
        public RejectMatchInviteReq reject_match_invite_req;
        public RejectMatchInviteRes reject_match_invite_res;
        public SendAiImReq send_ai_im_req;
        public SendAiImRes send_ai_im_res;
        public PPkGameSinglePlayerGameReq single_player_game_req;
        public PPkGameSinglePlayerGameRes single_player_game_res;
        public TeamChangeNotify team_change_notify;
        public TeamChangeTemplateReq team_change_template_req;
        public TeamChangeTemplateRes team_change_template_res;
        public TeamGetGameInfoReq team_get_game_info_req;
        public TeamGetGameInfoRes team_get_game_info_res;
        public TeamGetTeamInfoReq team_get_team_info_req;
        public TeamGetTeamInfoRes team_get_team_info_res;
        public TeamHeartbeatReq team_heartbeat_req;
        public TeamHeartbeatRes team_heartbeat_res;
        public TeamImInviteAcceptNotify team_im_invite_accept_notify;
        public TeamImInviteAcceptReq team_im_invite_accept_req;
        public TeamImInviteAcceptRes team_im_invite_accept_res;
        public TeamMatchCancelNotify team_match_cancel_notify;
        public TeamMatchCancelReq team_match_cancel_req;
        public TeamMatchCancelRes team_match_cancel_res;
        public TeamMatchNotify team_match_notify;
        public TeamMatchReq team_match_req;
        public TeamMatchRes team_match_res;
        public TeamMatchStartNotify team_match_start_notify;
        public TeamPlayAgainReq team_play_again_req;
        public TeamPlayAgainRes team_play_again_res;
        public IKXDPKGameUri uri;
        public User2V2MatchNotify user_2V2_match_notify;
        public User2V2TeammateLeaveNotify user_2V2_teammate_leave_notify;
        public PPkGameUserMatchCancelReq user_match_cancel_req;
        public PPkGameUserMatchCancelRes user_match_cancel_res;
        public PPkGameUserMatchHeartbeatReq user_match_heartbeat_req;
        public PPkGameUserMatchHeartbeatRes user_match_heartbeat_res;
        public PPkGameUserMatchNotify user_match_notify;
        public PPkGameUserMatchReq user_match_req;
        public PPkGameUserMatchRes user_match_res;
        public UserMatchToIMCancelReq user_match_to_im_cancel_req;
        public UserMatchToIMCancelRes user_match_to_im_cancel_res;
        public UserMatchToIMHeartbeatReq user_match_to_im_heart_req;
        public UserMatchToIMHeartbeatRes user_match_to_im_heart_res;
        public UserMatchToIMNotify user_match_to_im_notify;
        public UserMatchToIMRecentRecordReq user_match_to_im_recent_record_req;
        public UserMatchToIMRecentRecordRes user_match_to_im_recent_record_res;
        public UserMatchToIMReq user_match_to_im_req;
        public UserMatchToIMRes user_match_to_im_res;

        public Builder() {
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._uri_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder accept_match_invite_notify(AcceptMatchInviteNotify r1) {
            this.accept_match_invite_notify = r1;
            return this;
        }

        public Builder accept_match_invite_req(AcceptMatchInviteReq r1) {
            this.accept_match_invite_req = r1;
            return this;
        }

        public Builder accept_match_invite_res(AcceptMatchInviteRes r1) {
            this.accept_match_invite_res = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IKXDPkGameProto build() {
            return new IKXDPkGameProto(this, super.buildUnknownFields());
        }

        public Builder cancel_match_invite_notify(CancelMatchInviteNotify r1) {
            this.cancel_match_invite_notify = r1;
            return this;
        }

        public Builder create_team_req(CreateTeamReq r1) {
            this.create_team_req = r1;
            return this;
        }

        public Builder create_team_res(CreateTeamRes r1) {
            this.create_team_res = r1;
            return this;
        }

        public Builder game_download_finish_req(GameDownloadFinishReq r1) {
            this.game_download_finish_req = r1;
            return this;
        }

        public Builder game_download_finish_res(GameDownloadFinishRes r1) {
            this.game_download_finish_res = r1;
            return this;
        }

        public Builder game_version_limit_req(GameVersionLimitReq r1) {
            this.game_version_limit_req = r1;
            return this;
        }

        public Builder game_version_limit_res(GameVersionLimitRes r1) {
            this.game_version_limit_res = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder im_cancel_create_team_req(ImCancelCreateTeamReq r1) {
            this.im_cancel_create_team_req = r1;
            return this;
        }

        public Builder im_cancel_create_team_res(ImCancelCreateTeamRes r1) {
            this.im_cancel_create_team_res = r1;
            return this;
        }

        public Builder im_invite_create_team_req(ImInviteCreateTeamReq r1) {
            this.im_invite_create_team_req = r1;
            return this;
        }

        public Builder im_invite_create_team_res(ImInviteCreateTeamRes r1) {
            this.im_invite_create_team_res = r1;
            return this;
        }

        public Builder im_pk_accept_notify(PPkGameImPkAcceptNotify r1) {
            this.im_pk_accept_notify = r1;
            return this;
        }

        public Builder im_pk_accept_req(PPkGameImPkAcceptReq r1) {
            this.im_pk_accept_req = r1;
            return this;
        }

        public Builder im_pk_accept_res(PPkGameImPkAcceptRes r1) {
            this.im_pk_accept_res = r1;
            return this;
        }

        public Builder im_pk_cancel_notify(PPkGameImPkCancelNotify r1) {
            this.im_pk_cancel_notify = r1;
            return this;
        }

        public Builder im_pk_cancel_req(PPkGameImPkCancelReq r1) {
            this.im_pk_cancel_req = r1;
            return this;
        }

        public Builder im_pk_cancel_res(PPkGameImPkCancelRes r1) {
            this.im_pk_cancel_res = r1;
            return this;
        }

        public Builder im_pk_check_req(PPKGameImPkCheckReq r1) {
            this.im_pk_check_req = r1;
            return this;
        }

        public Builder im_pk_check_res(PPKGameImPkCheckRes r1) {
            this.im_pk_check_res = r1;
            return this;
        }

        public Builder im_pk_notify(PPkGameImPkNotify r1) {
            this.im_pk_notify = r1;
            return this;
        }

        public Builder im_pk_req(PPkGameImPkReq r1) {
            this.im_pk_req = r1;
            return this;
        }

        public Builder im_pk_res(PPkGameImPkRes r1) {
            this.im_pk_res = r1;
            return this;
        }

        public Builder indep_game_accept_req(IndepGameAcceptReq r1) {
            this.indep_game_accept_req = r1;
            return this;
        }

        public Builder indep_game_accept_res(IndepGameAcceptRes r1) {
            this.indep_game_accept_res = r1;
            return this;
        }

        public Builder join_team_req(JoinTeamReq r1) {
            this.join_team_req = r1;
            return this;
        }

        public Builder join_team_res(JoinTeamRes r1) {
            this.join_team_res = r1;
            return this;
        }

        public Builder leave_team_req(LeaveTeamReq r1) {
            this.leave_team_req = r1;
            return this;
        }

        public Builder leave_team_res(LeaveTeamRes r1) {
            this.leave_team_res = r1;
            return this;
        }

        public Builder match_invite_notify(MatchInviteNotify r1) {
            this.match_invite_notify = r1;
            return this;
        }

        public Builder reject_match_invite_req(RejectMatchInviteReq r1) {
            this.reject_match_invite_req = r1;
            return this;
        }

        public Builder reject_match_invite_res(RejectMatchInviteRes r1) {
            this.reject_match_invite_res = r1;
            return this;
        }

        public Builder send_ai_im_req(SendAiImReq r1) {
            this.send_ai_im_req = r1;
            return this;
        }

        public Builder send_ai_im_res(SendAiImRes r1) {
            this.send_ai_im_res = r1;
            return this;
        }

        public Builder single_player_game_req(PPkGameSinglePlayerGameReq r1) {
            this.single_player_game_req = r1;
            return this;
        }

        public Builder single_player_game_res(PPkGameSinglePlayerGameRes r1) {
            this.single_player_game_res = r1;
            return this;
        }

        public Builder team_change_notify(TeamChangeNotify r1) {
            this.team_change_notify = r1;
            return this;
        }

        public Builder team_change_template_req(TeamChangeTemplateReq r1) {
            this.team_change_template_req = r1;
            return this;
        }

        public Builder team_change_template_res(TeamChangeTemplateRes r1) {
            this.team_change_template_res = r1;
            return this;
        }

        public Builder team_get_game_info_req(TeamGetGameInfoReq r1) {
            this.team_get_game_info_req = r1;
            return this;
        }

        public Builder team_get_game_info_res(TeamGetGameInfoRes r1) {
            this.team_get_game_info_res = r1;
            return this;
        }

        public Builder team_get_team_info_req(TeamGetTeamInfoReq r1) {
            this.team_get_team_info_req = r1;
            return this;
        }

        public Builder team_get_team_info_res(TeamGetTeamInfoRes r1) {
            this.team_get_team_info_res = r1;
            return this;
        }

        public Builder team_heartbeat_req(TeamHeartbeatReq r1) {
            this.team_heartbeat_req = r1;
            return this;
        }

        public Builder team_heartbeat_res(TeamHeartbeatRes r1) {
            this.team_heartbeat_res = r1;
            return this;
        }

        public Builder team_im_invite_accept_notify(TeamImInviteAcceptNotify r1) {
            this.team_im_invite_accept_notify = r1;
            return this;
        }

        public Builder team_im_invite_accept_req(TeamImInviteAcceptReq r1) {
            this.team_im_invite_accept_req = r1;
            return this;
        }

        public Builder team_im_invite_accept_res(TeamImInviteAcceptRes r1) {
            this.team_im_invite_accept_res = r1;
            return this;
        }

        public Builder team_match_cancel_notify(TeamMatchCancelNotify r1) {
            this.team_match_cancel_notify = r1;
            return this;
        }

        public Builder team_match_cancel_req(TeamMatchCancelReq r1) {
            this.team_match_cancel_req = r1;
            return this;
        }

        public Builder team_match_cancel_res(TeamMatchCancelRes r1) {
            this.team_match_cancel_res = r1;
            return this;
        }

        public Builder team_match_notify(TeamMatchNotify r1) {
            this.team_match_notify = r1;
            return this;
        }

        public Builder team_match_req(TeamMatchReq r1) {
            this.team_match_req = r1;
            return this;
        }

        public Builder team_match_res(TeamMatchRes r1) {
            this.team_match_res = r1;
            return this;
        }

        public Builder team_match_start_notify(TeamMatchStartNotify r1) {
            this.team_match_start_notify = r1;
            return this;
        }

        public Builder team_play_again_req(TeamPlayAgainReq r1) {
            this.team_play_again_req = r1;
            return this;
        }

        public Builder team_play_again_res(TeamPlayAgainRes r1) {
            this.team_play_again_res = r1;
            return this;
        }

        public Builder uri(IKXDPKGameUri r2) {
            this.uri = r2;
            if (r2 == IKXDPKGameUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder user_2V2_match_notify(User2V2MatchNotify r1) {
            this.user_2V2_match_notify = r1;
            return this;
        }

        public Builder user_2V2_teammate_leave_notify(User2V2TeammateLeaveNotify r1) {
            this.user_2V2_teammate_leave_notify = r1;
            return this;
        }

        public Builder user_match_cancel_req(PPkGameUserMatchCancelReq r1) {
            this.user_match_cancel_req = r1;
            return this;
        }

        public Builder user_match_cancel_res(PPkGameUserMatchCancelRes r1) {
            this.user_match_cancel_res = r1;
            return this;
        }

        public Builder user_match_heartbeat_req(PPkGameUserMatchHeartbeatReq r1) {
            this.user_match_heartbeat_req = r1;
            return this;
        }

        public Builder user_match_heartbeat_res(PPkGameUserMatchHeartbeatRes r1) {
            this.user_match_heartbeat_res = r1;
            return this;
        }

        public Builder user_match_notify(PPkGameUserMatchNotify r1) {
            this.user_match_notify = r1;
            return this;
        }

        public Builder user_match_req(PPkGameUserMatchReq r1) {
            this.user_match_req = r1;
            return this;
        }

        public Builder user_match_res(PPkGameUserMatchRes r1) {
            this.user_match_res = r1;
            return this;
        }

        public Builder user_match_to_im_cancel_req(UserMatchToIMCancelReq r1) {
            this.user_match_to_im_cancel_req = r1;
            return this;
        }

        public Builder user_match_to_im_cancel_res(UserMatchToIMCancelRes r1) {
            this.user_match_to_im_cancel_res = r1;
            return this;
        }

        public Builder user_match_to_im_heart_req(UserMatchToIMHeartbeatReq r1) {
            this.user_match_to_im_heart_req = r1;
            return this;
        }

        public Builder user_match_to_im_heart_res(UserMatchToIMHeartbeatRes r1) {
            this.user_match_to_im_heart_res = r1;
            return this;
        }

        public Builder user_match_to_im_notify(UserMatchToIMNotify r1) {
            this.user_match_to_im_notify = r1;
            return this;
        }

        public Builder user_match_to_im_recent_record_req(UserMatchToIMRecentRecordReq r1) {
            this.user_match_to_im_recent_record_req = r1;
            return this;
        }

        public Builder user_match_to_im_recent_record_res(UserMatchToIMRecentRecordRes r1) {
            this.user_match_to_im_recent_record_res = r1;
            return this;
        }

        public Builder user_match_to_im_req(UserMatchToIMReq r1) {
            this.user_match_to_im_req = r1;
            return this;
        }

        public Builder user_match_to_im_res(UserMatchToIMRes r1) {
            this.user_match_to_im_res = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<IKXDPkGameProto> r0 = ProtoAdapter.newMessageAdapter(IKXDPkGameProto.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = IKXDPKGameUri.kUriIKXDPkGameNone;
    }

    public IKXDPkGameProto(Builder r2, ByteString r3) {
        super(ADAPTER, r3);
        this._uri_value = DEFAULT_URI.getValue();
        this.header = r2.header;
        this.uri = r2.uri;
        this._uri_value = Builder.access$000(r2);
        this.user_match_req = r2.user_match_req;
        this.user_match_res = r2.user_match_res;
        this.user_match_notify = r2.user_match_notify;
        this.user_match_cancel_req = r2.user_match_cancel_req;
        this.user_match_cancel_res = r2.user_match_cancel_res;
        this.user_match_heartbeat_req = r2.user_match_heartbeat_req;
        this.user_match_heartbeat_res = r2.user_match_heartbeat_res;
        this.im_pk_req = r2.im_pk_req;
        this.im_pk_res = r2.im_pk_res;
        this.im_pk_accept_req = r2.im_pk_accept_req;
        this.im_pk_accept_res = r2.im_pk_accept_res;
        this.im_pk_accept_notify = r2.im_pk_accept_notify;
        this.im_pk_notify = r2.im_pk_notify;
        this.im_pk_cancel_req = r2.im_pk_cancel_req;
        this.im_pk_cancel_res = r2.im_pk_cancel_res;
        this.im_pk_cancel_notify = r2.im_pk_cancel_notify;
        this.single_player_game_req = r2.single_player_game_req;
        this.single_player_game_res = r2.single_player_game_res;
        this.im_pk_check_req = r2.im_pk_check_req;
        this.im_pk_check_res = r2.im_pk_check_res;
        this.user_match_to_im_req = r2.user_match_to_im_req;
        this.user_match_to_im_res = r2.user_match_to_im_res;
        this.user_match_to_im_notify = r2.user_match_to_im_notify;
        this.user_match_to_im_cancel_req = r2.user_match_to_im_cancel_req;
        this.user_match_to_im_cancel_res = r2.user_match_to_im_cancel_res;
        this.user_match_to_im_heart_req = r2.user_match_to_im_heart_req;
        this.user_match_to_im_heart_res = r2.user_match_to_im_heart_res;
        this.user_match_to_im_recent_record_req = r2.user_match_to_im_recent_record_req;
        this.user_match_to_im_recent_record_res = r2.user_match_to_im_recent_record_res;
        this.indep_game_accept_req = r2.indep_game_accept_req;
        this.indep_game_accept_res = r2.indep_game_accept_res;
        this.send_ai_im_req = r2.send_ai_im_req;
        this.send_ai_im_res = r2.send_ai_im_res;
        this.user_2V2_match_notify = r2.user_2V2_match_notify;
        this.user_2V2_teammate_leave_notify = r2.user_2V2_teammate_leave_notify;
        this.match_invite_notify = r2.match_invite_notify;
        this.accept_match_invite_notify = r2.accept_match_invite_notify;
        this.cancel_match_invite_notify = r2.cancel_match_invite_notify;
        this.accept_match_invite_req = r2.accept_match_invite_req;
        this.accept_match_invite_res = r2.accept_match_invite_res;
        this.reject_match_invite_req = r2.reject_match_invite_req;
        this.reject_match_invite_res = r2.reject_match_invite_res;
        this.game_download_finish_req = r2.game_download_finish_req;
        this.game_download_finish_res = r2.game_download_finish_res;
        this.create_team_req = r2.create_team_req;
        this.create_team_res = r2.create_team_res;
        this.im_invite_create_team_req = r2.im_invite_create_team_req;
        this.im_invite_create_team_res = r2.im_invite_create_team_res;
        this.im_cancel_create_team_req = r2.im_cancel_create_team_req;
        this.im_cancel_create_team_res = r2.im_cancel_create_team_res;
        this.join_team_req = r2.join_team_req;
        this.join_team_res = r2.join_team_res;
        this.leave_team_req = r2.leave_team_req;
        this.leave_team_res = r2.leave_team_res;
        this.team_change_notify = r2.team_change_notify;
        this.team_heartbeat_req = r2.team_heartbeat_req;
        this.team_heartbeat_res = r2.team_heartbeat_res;
        this.team_match_req = r2.team_match_req;
        this.team_match_res = r2.team_match_res;
        this.team_match_start_notify = r2.team_match_start_notify;
        this.team_match_notify = r2.team_match_notify;
        this.team_match_cancel_req = r2.team_match_cancel_req;
        this.team_match_cancel_res = r2.team_match_cancel_res;
        this.team_match_cancel_notify = r2.team_match_cancel_notify;
        this.team_play_again_req = r2.team_play_again_req;
        this.team_play_again_res = r2.team_play_again_res;
        this.team_get_team_info_req = r2.team_get_team_info_req;
        this.team_get_team_info_res = r2.team_get_team_info_res;
        this.team_get_game_info_req = r2.team_get_game_info_req;
        this.team_get_game_info_res = r2.team_get_game_info_res;
        this.team_im_invite_accept_req = r2.team_im_invite_accept_req;
        this.team_im_invite_accept_res = r2.team_im_invite_accept_res;
        this.team_im_invite_accept_notify = r2.team_im_invite_accept_notify;
        this.team_change_template_req = r2.team_change_template_req;
        this.team_change_template_res = r2.team_change_template_res;
        this.game_version_limit_req = r2.game_version_limit_req;
        this.game_version_limit_res = r2.game_version_limit_res;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IKXDPkGameProto) == true) goto L8;
        return false;
    L8:
        IKXDPkGameProto r6 = (IKXDPkGameProto) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L171:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L171;
        if (Internal.equals(this.uri, r6.uri) == false) goto L171;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L171;
        if (Internal.equals(this.user_match_req, r6.user_match_req) == false) goto L171;
        if (Internal.equals(this.user_match_res, r6.user_match_res) == false) goto L171;
        if (Internal.equals(this.user_match_notify, r6.user_match_notify) == false) goto L171;
        if (Internal.equals(this.user_match_cancel_req, r6.user_match_cancel_req) == false) goto L171;
        if (Internal.equals(this.user_match_cancel_res, r6.user_match_cancel_res) == false) goto L171;
        if (Internal.equals(this.user_match_heartbeat_req, r6.user_match_heartbeat_req) == false) goto L171;
        if (Internal.equals(this.user_match_heartbeat_res, r6.user_match_heartbeat_res) == false) goto L171;
        if (Internal.equals(this.im_pk_req, r6.im_pk_req) == false) goto L171;
        if (Internal.equals(this.im_pk_res, r6.im_pk_res) == false) goto L171;
        if (Internal.equals(this.im_pk_accept_req, r6.im_pk_accept_req) == false) goto L171;
        if (Internal.equals(this.im_pk_accept_res, r6.im_pk_accept_res) == false) goto L171;
        if (Internal.equals(this.im_pk_accept_notify, r6.im_pk_accept_notify) == false) goto L171;
        if (Internal.equals(this.im_pk_notify, r6.im_pk_notify) == false) goto L171;
        if (Internal.equals(this.im_pk_cancel_req, r6.im_pk_cancel_req) == false) goto L171;
        if (Internal.equals(this.im_pk_cancel_res, r6.im_pk_cancel_res) == false) goto L171;
        if (Internal.equals(this.im_pk_cancel_notify, r6.im_pk_cancel_notify) == false) goto L171;
        if (Internal.equals(this.single_player_game_req, r6.single_player_game_req) == false) goto L171;
        if (Internal.equals(this.single_player_game_res, r6.single_player_game_res) == false) goto L171;
        if (Internal.equals(this.im_pk_check_req, r6.im_pk_check_req) == false) goto L171;
        if (Internal.equals(this.im_pk_check_res, r6.im_pk_check_res) == false) goto L171;
        if (Internal.equals(this.user_match_to_im_req, r6.user_match_to_im_req) == false) goto L171;
        if (Internal.equals(this.user_match_to_im_res, r6.user_match_to_im_res) == false) goto L171;
        if (Internal.equals(this.user_match_to_im_notify, r6.user_match_to_im_notify) == false) goto L171;
        if (Internal.equals(this.user_match_to_im_cancel_req, r6.user_match_to_im_cancel_req) == false) goto L171;
        if (Internal.equals(this.user_match_to_im_cancel_res, r6.user_match_to_im_cancel_res) == false) goto L171;
        if (Internal.equals(this.user_match_to_im_heart_req, r6.user_match_to_im_heart_req) == false) goto L171;
        if (Internal.equals(this.user_match_to_im_heart_res, r6.user_match_to_im_heart_res) == false) goto L171;
        if (Internal.equals(this.user_match_to_im_recent_record_req, r6.user_match_to_im_recent_record_req) == false) goto L171;
        if (Internal.equals(this.user_match_to_im_recent_record_res, r6.user_match_to_im_recent_record_res) == false) goto L171;
        if (Internal.equals(this.indep_game_accept_req, r6.indep_game_accept_req) == false) goto L171;
        if (Internal.equals(this.indep_game_accept_res, r6.indep_game_accept_res) == false) goto L171;
        if (Internal.equals(this.send_ai_im_req, r6.send_ai_im_req) == false) goto L171;
        if (Internal.equals(this.send_ai_im_res, r6.send_ai_im_res) == false) goto L171;
        if (Internal.equals(this.user_2V2_match_notify, r6.user_2V2_match_notify) == false) goto L171;
        if (Internal.equals(this.user_2V2_teammate_leave_notify, r6.user_2V2_teammate_leave_notify) == false) goto L171;
        if (Internal.equals(this.match_invite_notify, r6.match_invite_notify) == false) goto L171;
        if (Internal.equals(this.accept_match_invite_notify, r6.accept_match_invite_notify) == false) goto L171;
        if (Internal.equals(this.cancel_match_invite_notify, r6.cancel_match_invite_notify) == false) goto L171;
        if (Internal.equals(this.accept_match_invite_req, r6.accept_match_invite_req) == false) goto L171;
        if (Internal.equals(this.accept_match_invite_res, r6.accept_match_invite_res) == false) goto L171;
        if (Internal.equals(this.reject_match_invite_req, r6.reject_match_invite_req) == false) goto L171;
        if (Internal.equals(this.reject_match_invite_res, r6.reject_match_invite_res) == false) goto L171;
        if (Internal.equals(this.game_download_finish_req, r6.game_download_finish_req) == false) goto L171;
        if (Internal.equals(this.game_download_finish_res, r6.game_download_finish_res) == false) goto L171;
        if (Internal.equals(this.create_team_req, r6.create_team_req) == false) goto L171;
        if (Internal.equals(this.create_team_res, r6.create_team_res) == false) goto L171;
        if (Internal.equals(this.im_invite_create_team_req, r6.im_invite_create_team_req) == false) goto L171;
        if (Internal.equals(this.im_invite_create_team_res, r6.im_invite_create_team_res) == false) goto L171;
        if (Internal.equals(this.im_cancel_create_team_req, r6.im_cancel_create_team_req) == false) goto L171;
        if (Internal.equals(this.im_cancel_create_team_res, r6.im_cancel_create_team_res) == false) goto L171;
        if (Internal.equals(this.join_team_req, r6.join_team_req) == false) goto L171;
        if (Internal.equals(this.join_team_res, r6.join_team_res) == false) goto L171;
        if (Internal.equals(this.leave_team_req, r6.leave_team_req) == false) goto L171;
        if (Internal.equals(this.leave_team_res, r6.leave_team_res) == false) goto L171;
        if (Internal.equals(this.team_change_notify, r6.team_change_notify) == false) goto L171;
        if (Internal.equals(this.team_heartbeat_req, r6.team_heartbeat_req) == false) goto L171;
        if (Internal.equals(this.team_heartbeat_res, r6.team_heartbeat_res) == false) goto L171;
        if (Internal.equals(this.team_match_req, r6.team_match_req) == false) goto L171;
        if (Internal.equals(this.team_match_res, r6.team_match_res) == false) goto L171;
        if (Internal.equals(this.team_match_start_notify, r6.team_match_start_notify) == false) goto L171;
        if (Internal.equals(this.team_match_notify, r6.team_match_notify) == false) goto L171;
        if (Internal.equals(this.team_match_cancel_req, r6.team_match_cancel_req) == false) goto L171;
        if (Internal.equals(this.team_match_cancel_res, r6.team_match_cancel_res) == false) goto L171;
        if (Internal.equals(this.team_match_cancel_notify, r6.team_match_cancel_notify) == false) goto L171;
        if (Internal.equals(this.team_play_again_req, r6.team_play_again_req) == false) goto L171;
        if (Internal.equals(this.team_play_again_res, r6.team_play_again_res) == false) goto L171;
        if (Internal.equals(this.team_get_team_info_req, r6.team_get_team_info_req) == false) goto L171;
        if (Internal.equals(this.team_get_team_info_res, r6.team_get_team_info_res) == false) goto L171;
        if (Internal.equals(this.team_get_game_info_req, r6.team_get_game_info_req) == false) goto L171;
        if (Internal.equals(this.team_get_game_info_res, r6.team_get_game_info_res) == false) goto L171;
        if (Internal.equals(this.team_im_invite_accept_req, r6.team_im_invite_accept_req) == false) goto L171;
        if (Internal.equals(this.team_im_invite_accept_res, r6.team_im_invite_accept_res) == false) goto L171;
        if (Internal.equals(this.team_im_invite_accept_notify, r6.team_im_invite_accept_notify) == false) goto L171;
        if (Internal.equals(this.team_change_template_req, r6.team_change_template_req) == false) goto L171;
        if (Internal.equals(this.team_change_template_res, r6.team_change_template_res) == false) goto L171;
        if (Internal.equals(this.game_version_limit_req, r6.game_version_limit_req) == false) goto L171;
        if (Internal.equals(this.game_version_limit_res, r6.game_version_limit_res) == false) goto L171;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L321;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        IKXDPKGameUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        PPkGameUserMatchReq r9 = this.user_match_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PPkGameUserMatchRes r12 = this.user_match_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PPkGameUserMatchNotify r15 = this.user_match_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        PPkGameUserMatchCancelReq r18 = this.user_match_cancel_req;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PPkGameUserMatchCancelRes r21 = this.user_match_cancel_res;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        PPkGameUserMatchHeartbeatReq r24 = this.user_match_heartbeat_req;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        PPkGameUserMatchHeartbeatRes r27 = this.user_match_heartbeat_res;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        PPkGameImPkReq r30 = this.im_pk_req;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        PPkGameImPkRes r33 = this.im_pk_res;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        PPkGameImPkAcceptReq r36 = this.im_pk_accept_req;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        PPkGameImPkAcceptRes r39 = this.im_pk_accept_res;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        PPkGameImPkAcceptNotify r42 = this.im_pk_accept_notify;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        PPkGameImPkNotify r45 = this.im_pk_notify;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        PPkGameImPkCancelReq r48 = this.im_pk_cancel_req;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        PPkGameImPkCancelRes r51 = this.im_pk_cancel_res;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        PPkGameImPkCancelNotify r54 = this.im_pk_cancel_notify;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        PPkGameSinglePlayerGameReq r57 = this.single_player_game_req;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        PPkGameSinglePlayerGameRes r60 = this.single_player_game_res;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        PPKGameImPkCheckReq r63 = this.im_pk_check_req;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        PPKGameImPkCheckRes r66 = this.im_pk_check_res;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        UserMatchToIMReq r69 = this.user_match_to_im_req;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        UserMatchToIMRes r72 = this.user_match_to_im_res;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        UserMatchToIMNotify r75 = this.user_match_to_im_notify;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        UserMatchToIMCancelReq r78 = this.user_match_to_im_cancel_req;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        UserMatchToIMCancelRes r81 = this.user_match_to_im_cancel_res;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        UserMatchToIMHeartbeatReq r84 = this.user_match_to_im_heart_req;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        UserMatchToIMHeartbeatRes r87 = this.user_match_to_im_heart_res;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        UserMatchToIMRecentRecordReq r90 = this.user_match_to_im_recent_record_req;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        UserMatchToIMRecentRecordRes r93 = this.user_match_to_im_recent_record_res;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (r92 + r94) * 37;
        IndepGameAcceptReq r96 = this.indep_game_accept_req;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        IndepGameAcceptRes r99 = this.indep_game_accept_res;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (r98 + r100) * 37;
        SendAiImReq r102 = this.send_ai_im_req;
        if (r102 == null) goto L139;
        int r103 = r102.hashCode();
    L140:
        int r104 = (r101 + r103) * 37;
        SendAiImRes r105 = this.send_ai_im_res;
        if (r105 == null) goto L143;
        int r106 = r105.hashCode();
    L144:
        int r107 = (r104 + r106) * 37;
        User2V2MatchNotify r108 = this.user_2V2_match_notify;
        if (r108 == null) goto L147;
        int r109 = r108.hashCode();
    L148:
        int r110 = (r107 + r109) * 37;
        User2V2TeammateLeaveNotify r111 = this.user_2V2_teammate_leave_notify;
        if (r111 == null) goto L151;
        int r112 = r111.hashCode();
    L152:
        int r113 = (r110 + r112) * 37;
        MatchInviteNotify r114 = this.match_invite_notify;
        if (r114 == null) goto L155;
        int r115 = r114.hashCode();
    L156:
        int r116 = (r113 + r115) * 37;
        AcceptMatchInviteNotify r117 = this.accept_match_invite_notify;
        if (r117 == null) goto L159;
        int r118 = r117.hashCode();
    L160:
        int r119 = (r116 + r118) * 37;
        CancelMatchInviteNotify r120 = this.cancel_match_invite_notify;
        if (r120 == null) goto L163;
        int r121 = r120.hashCode();
    L164:
        int r122 = (r119 + r121) * 37;
        AcceptMatchInviteReq r123 = this.accept_match_invite_req;
        if (r123 == null) goto L167;
        int r124 = r123.hashCode();
    L168:
        int r125 = (r122 + r124) * 37;
        AcceptMatchInviteRes r126 = this.accept_match_invite_res;
        if (r126 == null) goto L171;
        int r127 = r126.hashCode();
    L172:
        int r128 = (r125 + r127) * 37;
        RejectMatchInviteReq r129 = this.reject_match_invite_req;
        if (r129 == null) goto L175;
        int r130 = r129.hashCode();
    L176:
        int r131 = (r128 + r130) * 37;
        RejectMatchInviteRes r132 = this.reject_match_invite_res;
        if (r132 == null) goto L179;
        int r133 = r132.hashCode();
    L180:
        int r134 = (r131 + r133) * 37;
        GameDownloadFinishReq r135 = this.game_download_finish_req;
        if (r135 == null) goto L183;
        int r136 = r135.hashCode();
    L184:
        int r137 = (r134 + r136) * 37;
        GameDownloadFinishRes r138 = this.game_download_finish_res;
        if (r138 == null) goto L187;
        int r139 = r138.hashCode();
    L188:
        int r140 = (r137 + r139) * 37;
        CreateTeamReq r141 = this.create_team_req;
        if (r141 == null) goto L191;
        int r142 = r141.hashCode();
    L192:
        int r143 = (r140 + r142) * 37;
        CreateTeamRes r144 = this.create_team_res;
        if (r144 == null) goto L195;
        int r145 = r144.hashCode();
    L196:
        int r146 = (r143 + r145) * 37;
        ImInviteCreateTeamReq r147 = this.im_invite_create_team_req;
        if (r147 == null) goto L199;
        int r148 = r147.hashCode();
    L200:
        int r149 = (r146 + r148) * 37;
        ImInviteCreateTeamRes r150 = this.im_invite_create_team_res;
        if (r150 == null) goto L203;
        int r151 = r150.hashCode();
    L204:
        int r152 = (r149 + r151) * 37;
        ImCancelCreateTeamReq r153 = this.im_cancel_create_team_req;
        if (r153 == null) goto L207;
        int r154 = r153.hashCode();
    L208:
        int r155 = (r152 + r154) * 37;
        ImCancelCreateTeamRes r156 = this.im_cancel_create_team_res;
        if (r156 == null) goto L211;
        int r157 = r156.hashCode();
    L212:
        int r158 = (r155 + r157) * 37;
        JoinTeamReq r159 = this.join_team_req;
        if (r159 == null) goto L215;
        int r160 = r159.hashCode();
    L216:
        int r161 = (r158 + r160) * 37;
        JoinTeamRes r162 = this.join_team_res;
        if (r162 == null) goto L219;
        int r163 = r162.hashCode();
    L220:
        int r164 = (r161 + r163) * 37;
        LeaveTeamReq r165 = this.leave_team_req;
        if (r165 == null) goto L223;
        int r166 = r165.hashCode();
    L224:
        int r167 = (r164 + r166) * 37;
        LeaveTeamRes r168 = this.leave_team_res;
        if (r168 == null) goto L227;
        int r169 = r168.hashCode();
    L228:
        int r170 = (r167 + r169) * 37;
        TeamChangeNotify r171 = this.team_change_notify;
        if (r171 == null) goto L231;
        int r172 = r171.hashCode();
    L232:
        int r173 = (r170 + r172) * 37;
        TeamHeartbeatReq r174 = this.team_heartbeat_req;
        if (r174 == null) goto L235;
        int r175 = r174.hashCode();
    L236:
        int r176 = (r173 + r175) * 37;
        TeamHeartbeatRes r177 = this.team_heartbeat_res;
        if (r177 == null) goto L239;
        int r178 = r177.hashCode();
    L240:
        int r179 = (r176 + r178) * 37;
        TeamMatchReq r180 = this.team_match_req;
        if (r180 == null) goto L243;
        int r181 = r180.hashCode();
    L244:
        int r182 = (r179 + r181) * 37;
        TeamMatchRes r183 = this.team_match_res;
        if (r183 == null) goto L247;
        int r184 = r183.hashCode();
    L248:
        int r185 = (r182 + r184) * 37;
        TeamMatchStartNotify r186 = this.team_match_start_notify;
        if (r186 == null) goto L251;
        int r187 = r186.hashCode();
    L252:
        int r188 = (r185 + r187) * 37;
        TeamMatchNotify r189 = this.team_match_notify;
        if (r189 == null) goto L255;
        int r190 = r189.hashCode();
    L256:
        int r191 = (r188 + r190) * 37;
        TeamMatchCancelReq r192 = this.team_match_cancel_req;
        if (r192 == null) goto L259;
        int r193 = r192.hashCode();
    L260:
        int r194 = (r191 + r193) * 37;
        TeamMatchCancelRes r195 = this.team_match_cancel_res;
        if (r195 == null) goto L263;
        int r196 = r195.hashCode();
    L264:
        int r197 = (r194 + r196) * 37;
        TeamMatchCancelNotify r198 = this.team_match_cancel_notify;
        if (r198 == null) goto L267;
        int r199 = r198.hashCode();
    L268:
        int r200 = (r197 + r199) * 37;
        TeamPlayAgainReq r201 = this.team_play_again_req;
        if (r201 == null) goto L271;
        int r202 = r201.hashCode();
    L272:
        int r203 = (r200 + r202) * 37;
        TeamPlayAgainRes r204 = this.team_play_again_res;
        if (r204 == null) goto L275;
        int r205 = r204.hashCode();
    L276:
        int r206 = (r203 + r205) * 37;
        TeamGetTeamInfoReq r207 = this.team_get_team_info_req;
        if (r207 == null) goto L279;
        int r208 = r207.hashCode();
    L280:
        int r209 = (r206 + r208) * 37;
        TeamGetTeamInfoRes r210 = this.team_get_team_info_res;
        if (r210 == null) goto L283;
        int r211 = r210.hashCode();
    L284:
        int r212 = (r209 + r211) * 37;
        TeamGetGameInfoReq r213 = this.team_get_game_info_req;
        if (r213 == null) goto L287;
        int r214 = r213.hashCode();
    L288:
        int r215 = (r212 + r214) * 37;
        TeamGetGameInfoRes r216 = this.team_get_game_info_res;
        if (r216 == null) goto L291;
        int r217 = r216.hashCode();
    L292:
        int r218 = (r215 + r217) * 37;
        TeamImInviteAcceptReq r219 = this.team_im_invite_accept_req;
        if (r219 == null) goto L295;
        int r220 = r219.hashCode();
    L296:
        int r221 = (r218 + r220) * 37;
        TeamImInviteAcceptRes r222 = this.team_im_invite_accept_res;
        if (r222 == null) goto L299;
        int r223 = r222.hashCode();
    L300:
        int r224 = (r221 + r223) * 37;
        TeamImInviteAcceptNotify r225 = this.team_im_invite_accept_notify;
        if (r225 == null) goto L303;
        int r226 = r225.hashCode();
    L304:
        int r227 = (r224 + r226) * 37;
        TeamChangeTemplateReq r228 = this.team_change_template_req;
        if (r228 == null) goto L307;
        int r229 = r228.hashCode();
    L308:
        int r230 = (r227 + r229) * 37;
        TeamChangeTemplateRes r231 = this.team_change_template_res;
        if (r231 == null) goto L311;
        int r232 = r231.hashCode();
    L312:
        int r233 = (r230 + r232) * 37;
        GameVersionLimitReq r234 = this.game_version_limit_req;
        if (r234 == null) goto L315;
        int r235 = r234.hashCode();
    L316:
        int r236 = (r233 + r235) * 37;
        GameVersionLimitRes r237 = this.game_version_limit_res;
        if (r237 == null) goto L319;
        r3 = r237.hashCode();
    L319:
        int r238 = r236 + r3;
        this.hashCode = r238;
        return r238;
    L315:
        r235 = 0;
        goto L316
    L311:
        r232 = 0;
        goto L312
    L307:
        r229 = 0;
        goto L308
    L303:
        r226 = 0;
        goto L304
    L299:
        r223 = 0;
        goto L300
    L295:
        r220 = 0;
        goto L296
    L291:
        r217 = 0;
        goto L292
    L287:
        r214 = 0;
        goto L288
    L283:
        r211 = 0;
        goto L284
    L279:
        r208 = 0;
        goto L280
    L275:
        r205 = 0;
        goto L276
    L271:
        r202 = 0;
        goto L272
    L267:
        r199 = 0;
        goto L268
    L263:
        r196 = 0;
        goto L264
    L259:
        r193 = 0;
        goto L260
    L255:
        r190 = 0;
        goto L256
    L251:
        r187 = 0;
        goto L252
    L247:
        r184 = 0;
        goto L248
    L243:
        r181 = 0;
        goto L244
    L239:
        r178 = 0;
        goto L240
    L235:
        r175 = 0;
        goto L236
    L231:
        r172 = 0;
        goto L232
    L227:
        r169 = 0;
        goto L228
    L223:
        r166 = 0;
        goto L224
    L219:
        r163 = 0;
        goto L220
    L215:
        r160 = 0;
        goto L216
    L211:
        r157 = 0;
        goto L212
    L207:
        r154 = 0;
        goto L208
    L203:
        r151 = 0;
        goto L204
    L199:
        r148 = 0;
        goto L200
    L195:
        r145 = 0;
        goto L196
    L191:
        r142 = 0;
        goto L192
    L187:
        r139 = 0;
        goto L188
    L183:
        r136 = 0;
        goto L184
    L179:
        r133 = 0;
        goto L180
    L175:
        r130 = 0;
        goto L176
    L171:
        r127 = 0;
        goto L172
    L167:
        r124 = 0;
        goto L168
    L163:
        r121 = 0;
        goto L164
    L159:
        r118 = 0;
        goto L160
    L155:
        r115 = 0;
        goto L156
    L151:
        r112 = 0;
        goto L152
    L147:
        r109 = 0;
        goto L148
    L143:
        r106 = 0;
        goto L144
    L139:
        r103 = 0;
        goto L140
    L135:
        r100 = 0;
        goto L136
    L131:
        r97 = 0;
        goto L132
    L127:
        r94 = 0;
        goto L128
    L123:
        r91 = 0;
        goto L124
    L119:
        r88 = 0;
        goto L120
    L115:
        r85 = 0;
        goto L116
    L111:
        r82 = 0;
        goto L112
    L107:
        r79 = 0;
        goto L108
    L103:
        r76 = 0;
        goto L104
    L99:
        r73 = 0;
        goto L100
    L95:
        r70 = 0;
        goto L96
    L91:
        r67 = 0;
        goto L92
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L321:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.user_match_req = this.user_match_req;
        r0.user_match_res = this.user_match_res;
        r0.user_match_notify = this.user_match_notify;
        r0.user_match_cancel_req = this.user_match_cancel_req;
        r0.user_match_cancel_res = this.user_match_cancel_res;
        r0.user_match_heartbeat_req = this.user_match_heartbeat_req;
        r0.user_match_heartbeat_res = this.user_match_heartbeat_res;
        r0.im_pk_req = this.im_pk_req;
        r0.im_pk_res = this.im_pk_res;
        r0.im_pk_accept_req = this.im_pk_accept_req;
        r0.im_pk_accept_res = this.im_pk_accept_res;
        r0.im_pk_accept_notify = this.im_pk_accept_notify;
        r0.im_pk_notify = this.im_pk_notify;
        r0.im_pk_cancel_req = this.im_pk_cancel_req;
        r0.im_pk_cancel_res = this.im_pk_cancel_res;
        r0.im_pk_cancel_notify = this.im_pk_cancel_notify;
        r0.single_player_game_req = this.single_player_game_req;
        r0.single_player_game_res = this.single_player_game_res;
        r0.im_pk_check_req = this.im_pk_check_req;
        r0.im_pk_check_res = this.im_pk_check_res;
        r0.user_match_to_im_req = this.user_match_to_im_req;
        r0.user_match_to_im_res = this.user_match_to_im_res;
        r0.user_match_to_im_notify = this.user_match_to_im_notify;
        r0.user_match_to_im_cancel_req = this.user_match_to_im_cancel_req;
        r0.user_match_to_im_cancel_res = this.user_match_to_im_cancel_res;
        r0.user_match_to_im_heart_req = this.user_match_to_im_heart_req;
        r0.user_match_to_im_heart_res = this.user_match_to_im_heart_res;
        r0.user_match_to_im_recent_record_req = this.user_match_to_im_recent_record_req;
        r0.user_match_to_im_recent_record_res = this.user_match_to_im_recent_record_res;
        r0.indep_game_accept_req = this.indep_game_accept_req;
        r0.indep_game_accept_res = this.indep_game_accept_res;
        r0.send_ai_im_req = this.send_ai_im_req;
        r0.send_ai_im_res = this.send_ai_im_res;
        r0.user_2V2_match_notify = this.user_2V2_match_notify;
        r0.user_2V2_teammate_leave_notify = this.user_2V2_teammate_leave_notify;
        r0.match_invite_notify = this.match_invite_notify;
        r0.accept_match_invite_notify = this.accept_match_invite_notify;
        r0.cancel_match_invite_notify = this.cancel_match_invite_notify;
        r0.accept_match_invite_req = this.accept_match_invite_req;
        r0.accept_match_invite_res = this.accept_match_invite_res;
        r0.reject_match_invite_req = this.reject_match_invite_req;
        r0.reject_match_invite_res = this.reject_match_invite_res;
        r0.game_download_finish_req = this.game_download_finish_req;
        r0.game_download_finish_res = this.game_download_finish_res;
        r0.create_team_req = this.create_team_req;
        r0.create_team_res = this.create_team_res;
        r0.im_invite_create_team_req = this.im_invite_create_team_req;
        r0.im_invite_create_team_res = this.im_invite_create_team_res;
        r0.im_cancel_create_team_req = this.im_cancel_create_team_req;
        r0.im_cancel_create_team_res = this.im_cancel_create_team_res;
        r0.join_team_req = this.join_team_req;
        r0.join_team_res = this.join_team_res;
        r0.leave_team_req = this.leave_team_req;
        r0.leave_team_res = this.leave_team_res;
        r0.team_change_notify = this.team_change_notify;
        r0.team_heartbeat_req = this.team_heartbeat_req;
        r0.team_heartbeat_res = this.team_heartbeat_res;
        r0.team_match_req = this.team_match_req;
        r0.team_match_res = this.team_match_res;
        r0.team_match_start_notify = this.team_match_start_notify;
        r0.team_match_notify = this.team_match_notify;
        r0.team_match_cancel_req = this.team_match_cancel_req;
        r0.team_match_cancel_res = this.team_match_cancel_res;
        r0.team_match_cancel_notify = this.team_match_cancel_notify;
        r0.team_play_again_req = this.team_play_again_req;
        r0.team_play_again_res = this.team_play_again_res;
        r0.team_get_team_info_req = this.team_get_team_info_req;
        r0.team_get_team_info_res = this.team_get_team_info_res;
        r0.team_get_game_info_req = this.team_get_game_info_req;
        r0.team_get_game_info_res = this.team_get_game_info_res;
        r0.team_im_invite_accept_req = this.team_im_invite_accept_req;
        r0.team_im_invite_accept_res = this.team_im_invite_accept_res;
        r0.team_im_invite_accept_notify = this.team_im_invite_accept_notify;
        r0.team_change_template_req = this.team_change_template_req;
        r0.team_change_template_res = this.team_change_template_res;
        r0.game_version_limit_req = this.game_version_limit_req;
        r0.game_version_limit_res = this.game_version_limit_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
