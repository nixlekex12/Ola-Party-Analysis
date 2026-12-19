package com.yy.appbase.data;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.oas.OfficialAccountsDb_;
import com.yy.appbase.data.oas.OfficialAccountsMsgDb_;
import com.yy.appbase.data.relation.BlacklistInfo_;
import com.yy.appbase.data.relation.RelationInfo_;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvo.UserInfoKS_;

/* JADX INFO: loaded from: classes5.dex */
public class l {
    private static void A(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("GroupMsgsBean");
        r9.e(26, 775154339683700592L).f(6, 7212733947838490539L);
        r9.d(1);
        r9.g("id", 6).d(1, 8420135006213640774L).c(1);
        r9.g("groupId", 9).d(2, 3978321663171680230L).c(2048).e(29, 5993609532862691517L);
        r9.g("lastReadMsgId", 9).d(3, 8483558536649161365L);
        r9.g("unreadNum", 6).d(4, 2733874799140040145L);
        r9.g("lastMsgId", 9).d(5, 6765817403696192450L);
        r9.g("lastNotHiidenMsgId", 9).d(6, 7212733947838490539L);
        r9.c();
    }

    private static void B(io.objectbox.f r15) {
        io.objectbox.f.a r16 = r15.c("ImMessageDBBean");
        r16.e(6, 7600995244903446917L).f(96, 2278574909636601902L);
        r16.d(1);
        r16.g("id", 6).d(1, 4755845567683223045L).c(1);
        r16.g("uid", 6).d(2, 7012831354939096037L);
        r16.g(RemoteMessageConst.Notification.CONTENT, 9).d(3, 5643799903438950116L);
        r16.g(RemoteMessageConst.MSGID, 6).d(4, 1283148034056442947L);
        r16.g("isSendByMe", 1).d(5, 2332990477411737466L);
        r16.g(RemoteMessageConst.SEND_TIME, 6).d(6, 4055690215770722506L);
        r16.g("clientSendTime", 6).d(7, 757455619666875430L).c(8).e(6, 1962819918249694624L);
        r16.g("isRead", 1).d(8, 4087030604516263821L);
        r16.g("status", 5).d(9, 2329751912438104927L);
        r16.g("fakeType", 5).d(10, 343858607227226384L);
        r16.g("msgType", 5).d(11, 7294051300104348869L);
        r16.g("msgInnertype", 6).d(84, 5777378576513573812L);
        r16.g("pushid", 6).d(85, 6585792782095655186L);
        r16.g("contentType", 5).d(12, 8127985491943691537L);
        r16.g("violatingMsg", 9).d(58, 8770895832191447667L);
        r16.g("extra", 9).d(13, 1380190496808695257L);
        r16.g(RemoteMessageConst.Notification.TAG, 9).d(14, 8200895245272595093L);
        r16.g("reserve1", 9).d(15, 1088361112722611828L);
        r16.g("reserve2", 9).d(16, 6241407006866981075L);
        r16.g("reserve3", 9).d(17, 897784250373794318L);
        r16.g("reserve4", 9).d(18, 4692739558674216689L);
        r16.g("reserve5", 9).d(47, 2011626070153825040L);
        r16.g("reserveInt1", 5).d(48, 8026174406999999303L);
        r16.g("reserveInt2", 5).d(92, 2243653264662893213L);
        r16.g("reserveInt3", 5).d(93, 1845646714076873873L);
        r16.g("reserveInt4", 5).d(94, 537539703873447743L);
        r16.g("reserveInt5", 5).d(95, 6366239609571841615L);
        r16.g("fromType", 5).d(19, 8301142340305134188L);
        r16.g("chatType", 5).d(20, 8479487732733434370L);
        r16.g("sessionId", 9).d(21, 2305683887447447433L);
        r16.g("fromDiscoveryPage", 1).d(80, 786403475908954918L);
        r16.g("toUserId", 6).d(22, 7466468902502539760L);
        r16.g("toUserName", 9).d(23, 854641392372567505L);
        r16.g("toUserHeader", 9).d(24, 8599290453141611221L);
        r16.g("imageUrl", 9).d(25, 2290313070302384411L);
        r16.g("jumpUrl", 9).d(26, 2908512876310248462L);
        r16.g("reportTitle", 9).d(28, 3627518926975347685L);
        r16.g("reportContent", 9).d(29, 3417798029383947409L);
        r16.g("reportNick", 9).d(30, 7901957489476103740L);
        r16.g("reportReason", 9).d(31, 2756031246753118495L);
        r16.g("reportTime", 6).d(32, 7207024475709314728L);
        r16.g("reportPunishment", 9).d(33, 7743714950043188398L);
        r16.g("reportNote", 9).d(34, 8149725797146426201L);
        r16.g("againstSource", 9).d(69, 8627328438302369821L);
        r16.g("againstDesc", 9).d(70, 5772574981002307143L);
        r16.g("roomeId", 9).d(35, 3640871582040961566L);
        r16.g("roomName", 9).d(36, 8708110686404114264L);
        r16.g("roomHostAvagtar", 9).d(37, 6020210512982162384L);
        r16.g("roomPwdToken", 9).d(38, 330027331984394297L);
        r16.g("invitationCode", 9).d(86, 2122301351442401222L);
        r16.g("roomSource", 9).d(79, 3019530345974727594L);
        r16.g("isSameCity", 1).d(50, 2796811916839312943L);
        r16.g("sameCityLatLng", 9).d(51, 3215201725779049651L);
        r16.g("strategyType", 5).d(59, 566875041573695605L);
        r16.g("newGuideStrategyType", 5).d(60, 5801724004638381415L);
        r16.g("postId", 9).d(61, 3081236771066673988L);
        r16.g("postType", 5).d(62, 5417973080961303374L);
        r16.g("postTime", 6).d(63, 8109901138565246460L);
        r16.g("postImage", 9).d(64, 5018687145607833201L);
        r16.g("postContent", 9).d(65, 6839258496812247285L);
        r16.g("postCreatorAvatar", 9).d(66, 5668597867016945479L);
        r16.g("postImgCount", 5).d(77, 3238744716345896242L);
        r16.g("postLiked", 1).d(78, 3468004304502122072L);
        r16.g("setId", 9).d(68, 5228455994793314627L);
        r16.g("bindType", 5).d(49, 3065512274821422308L);
        r16.g("emojiType", 5).d(52, 8702152558925123140L);
        r16.g("source", 5).d(56, 2602238891454655136L);
        r16.g(RemoteMessageConst.TTL, 5).d(76, 2031271663712185802L);
        r16.g("gpOrderId", 9).d(39, 504103870166490214L);
        r16.g("orderId", 9).d(40, 5954000691039133177L);
        r16.g(RemoteMessageConst.Notification.CHANNEL_ID, 9).d(54, 5509968062967373184L);
        r16.g("gameId", 9).d(55, 133461750252088745L);
        r16.g("fromGameWinCount", 5).d(87, 2764353159818759563L);
        r16.g("targetGameWinCount", 5).d(88, 2810414915583054065L);
        r16.g("gameState", 5).d(89, 5618012950282583274L);
        r16.g("jumpType", 5).d(53, 1813729618241835876L);
        r16.g("serial", 9).d(57, 2197529079817489583L);
        r16.g("uuid", 9).d(67, 3057340464522495106L);
        r16.g("memberCount", 6).d(71, 6338171787687014166L);
        r16.g("memberLimit", 6).d(72, 88950654846949756L);
        r16.g("familyName", 9).d(73, 7564570882456245172L);
        r16.g("familyLevel", 5).d(75, 4916390441151091716L);
        r16.g("invitedId", 9).d(81, 367090939111892676L);
        r16.g("linkMap", 9).d(82, 4007466386706139102L).c(2);
        r16.g("tags", 9).d(96, 2278574909636601902L).c(2);
        r16.g("revokeType", 5).d(83, 1533235197391183414L);
        r16.g("srcCurrencySymbol", 9).d(45, 4331359602723069249L);
        r16.g("orderTime", 6).d(41, 3316159258948698091L);
        r16.g("diamondNum", 6).d(42, 5052797659898536374L);
        r16.g("orderState", 5).d(43, 5389453498569412L);
        r16.g("price", 8).d(44, 6634102253736588751L);
        r16.g("officeTxtTitle", 9).d(90, 4909912567264401751L);
        r16.g("officeTxtButton", 9).d(91, 2082660283686105722L);
        r16.i("imSessionId", "ImSessionDBBean", "imSession", 11).d(27, 6111464928437701358L).c(1544).e(10, 1981069756723858093L);
        r16.c();
    }

    private static void C(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("ImSessionDBBean");
        r9.e(10, 1417397169236341072L).f(4, 4244191177798223122L);
        r9.d(1);
        r9.g("id", 6).d(1, 5545776603182623800L).c(1);
        r9.g("sessionId", 9).d(2, 1734103932182950399L).c(2048).e(11, 5102473369766019377L);
        r9.g("uid", 6).d(3, 4813475150585240068L);
        r9.g("toUserId", 6).d(4, 4244191177798223122L);
        r9.c();
    }

    private static void D(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("LikeDb");
        r10.e(7, 9123048079594319733L).f(2, 1011059257227503682L);
        r10.d(1);
        r10.g("id", 6).d(1, 2978545179310507838L).c(1);
        r10.g("uid", 6).d(2, 1011059257227503682L).c(8).e(7, 9167770301707446705L);
        r10.c();
    }

    private static void E(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("LocalEffectItemBDBean");
        r10.e(36, 297358365520373862L).f(7, 8740043531110022404L);
        r10.d(1);
        r10.g("zipPath", 9).d(1, 5271361225523221464L);
        r10.g("unzipPath", 9).d(2, 7164330855626793600L);
        r10.g("effectPath", 9).d(3, 5345798933402578754L);
        r10.g("entityId", 6).d(4, 3221629103077665012L).c(1);
        r10.g("id", 5).d(5, 4065868573592571900L);
        r10.g("index", 6).d(6, 3759621320956305693L).c(8).e(42, 1599829301228912350L);
        r10.i("mEffectItemId", "EffectItemDBBean", "mEffectItem", 11).d(7, 8740043531110022404L).c(1544).e(43, 7686466636817073195L);
        r10.c();
    }

    private static void F(io.objectbox.f r11) {
        io.objectbox.f.a r12 = r11.c("LocalEffectMaskBDBean");
        r12.e(37, 3823561901088877950L).f(10, 3383195541607246101L);
        r12.d(1);
        r12.g("zipPath", 9).d(1, 4207966774799649756L);
        r12.g("unzipPath", 9).d(2, 7806140340373021801L);
        r12.g("effectPath", 9).d(3, 8291270301492760176L);
        r12.g("entityId", 6).d(4, 1828214500267930489L).c(1);
        r12.g("id", 5).d(5, 6323763431247188092L).c(8).e(54, 8839422697777508667L);
        r12.g("index", 6).d(6, 7486470821935018343L);
        r12.g("isNew", 1).d(8, 365722679311843936L);
        r12.g("classify", 5).d(10, 3383195541607246101L);
        r12.i("mEffectItemId", "EffectMaskDBBean", "mEffectItem", 11).d(7, 7162940648815706598L).c(1544).e(45, 8525826316971984697L);
        r12.c();
    }

    private static void G(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("MatchRecord");
        r10.e(65, 2687262620794016163L).f(6, 2195972459744666169L);
        r10.d(1);
        r10.g("id", 6).d(1, 4456237790356309882L).c(1);
        r10.g("targetUid", 6).d(2, 2493166477078372748L).c(8).e(77, 8111220886291220826L);
        r10.g("matchType", 5).d(3, 293848979762400423L);
        r10.g("isSponsorByMe", 1).d(4, 610657582274836271L);
        r10.g("isFree", 1).d(5, 7246859677651712024L);
        r10.g("createAt", 6).d(6, 2195972459744666169L);
        r10.c();
    }

    private static void H(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("MsgSectionBean");
        r10.e(27, 5588925654461674106L).f(9, 2655608974946460675L);
        r10.d(1);
        r10.g("id", 6).d(1, 3310374685499476372L).c(1);
        r10.g("type", 5).d(2, 2928878846488225025L);
        r10.g(RemoteMessageConst.Notification.COLOR, 9).d(3, 6863675531920859312L);
        r10.g(RemoteMessageConst.Notification.CONTENT, 9).d(4, 2546528615689517360L);
        r10.g("extention", 9).d(5, 5813417048768470799L);
        r10.g("jump", 9).d(6, 6915778660618623802L);
        r10.g("ext", 9).d(7, 5941248214786279895L);
        r10.g("extTwo", 9).d(8, 8027752644172703352L);
        r10.i("groupMsgBeanId", "BaseImMsgBean", "groupMsgBean", 11).d(9, 2655608974946460675L).c(1544).e(30, 3880422008937795824L);
        r10.c();
    }

    private static void I(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("MusicPlaylistDBBean");
        r10.e(22, 6519474826180709299L).f(9, 6495904777835656881L);
        r10.d(1);
        r10.g("id", 6).d(1, 8675879184667475495L).c(1);
        r10.g("musicPath", 9).d(2, 9136065744369726850L).c(2048).e(24, 5634907067407745483L);
        r10.g("musicName", 9).d(3, 5551044216344460769L);
        r10.g("musicSize", 9).d(4, 6795873043941044241L);
        r10.g("singer", 9).d(5, 2073007418550176752L);
        r10.g("contentUri", 9).d(9, 6495904777835656881L);
        r10.g("isFileExist", 1).d(6, 7513946934835309872L);
        r10.g("addTimestamp", 6).d(7, 9090682214755710974L);
        r10.g("duration", 6).d(8, 5129251100109725498L);
        r10.c();
    }

    private static void J(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("NoticeStartShowDBBean");
        r10.e(51, 8384973907062744283L).f(8, 693829067977126192L);
        r10.d(1);
        r10.g("id", 6).d(1, 4894831388668437656L).c(1);
        r10.g("mIndex", 6).d(2, 3735862376419776399L).c(8).e(63, 5404741118230456141L);
        r10.g("nick", 9).d(3, 5751590634981807169L);
        r10.g("avatar", 9).d(4, 2863374872847418547L);
        r10.g("ts", 6).d(5, 8322066169724967684L);
        r10.g("birthday", 9).d(6, 5406677236011650759L);
        r10.g("uid", 6).d(7, 1093212141331623785L);
        r10.g("sex", 5).d(8, 693829067977126192L);
        r10.c();
    }

    private static void K(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("OfficialAccountAuthDBBean");
        r9.e(55, 3118891715584201484L).f(3, 9205377399244579858L);
        r9.g("id", 6).d(1, 2545675654488626301L).c(1);
        r9.g("uid", 6).d(2, 9154304511191139888L).c(8).e(67, 6856217973709483953L);
        r9.g("updateTimeMills", 6).d(3, 9205377399244579858L);
        r9.c();
    }

    private static void L(io.objectbox.f r10) {
        io.objectbox.f.a r11 = r10.c("OfficialAccountsDb");
        r11.e(40, 1189995618510856548L).f(7, 8408501313034826968L);
        r11.d(1);
        r11.g("id", 6).d(1, 791537918409917321L).c(1);
        r11.g("said", 9).d(2, 8443745321878220767L).c(2048).e(48, 1382714028470460702L);
        r11.g("saType", 5).d(3, 2336622726803805037L);
        r11.g("ownerId", 9).d(4, 8812931385602026771L);
        r11.g("jumpType", 5).d(5, 64926251373555848L);
        r11.g("ts", 6).d(6, 3296469200069404984L);
        r11.g("avatar", 9).d(7, 8408501313034826968L);
        r11.c();
    }

    private static void M(io.objectbox.f r10) {
        io.objectbox.f.a r11 = r10.c("OfficialAccountsMsgDb");
        r11.e(41, 7151808358063695888L).f(12, 7285906547692975593L);
        r11.d(1);
        r11.g("id", 6).d(1, 1065779364862837895L).c(1);
        r11.g(RemoteMessageConst.MSGID, 9).d(2, 7343225774831804158L).c(2048).e(49, 2915442690367272527L);
        r11.g("imgUrl", 9).d(3, 3189492331070902648L);
        r11.g("text", 9).d(4, 7146440943574166663L);
        r11.g("jumpUrl", 9).d(5, 1676472995570857176L);
        r11.g("ownerId", 9).d(10, 2454955230337553978L);
        r11.g("saType", 5).d(11, 1804764612608608428L);
        r11.g("msgStyle", 5).d(6, 8626316660355137119L);
        r11.g("payload", 9).d(7, 6367447508840667678L);
        r11.g("ts", 6).d(12, 7285906547692975593L);
        r11.g(RemoteMessageConst.MessageBody.PARAM, 9).d(8, 2678963270495979541L);
        r11.i("oaDbId", "OfficialAccountsDb", "oaDb", 11).d(9, 3980035124251611414L).c(1544).e(50, 7830036965363772874L);
        r11.c();
    }

    private static void N(io.objectbox.f r11) {
        io.objectbox.f.a r12 = r11.c("OutOfLineBean");
        r12.e(16, 9007366457636784424L).f(8, 5435687154504131661L);
        r12.d(1);
        r12.g("id", 6).d(1, 4196414894715909392L).c(1);
        r12.g("seq", 9).d(2, 904851658618891144L).c(2048).e(18, 1362237034926065285L);
        r12.g("sessionId", 9).d(3, 1241045767990319240L);
        r12.g("invalidType", 5).d(4, 1035671941357815032L);
        r12.g("uid", 6).d(5, 4338728739315470262L);
        r12.g("outOfLineSeq", 9).d(6, 140081208279110618L);
        r12.g("isShowInUi", 1).d(7, 9014973914222892448L);
        r12.g("isNeverShow", 1).d(8, 5435687154504131661L);
        r12.c();
    }

    private static void O(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("PushDBBean");
        r9.e(46, 5244311523865990083L).f(7, 1618755850593356833L);
        r9.d(1);
        r9.g("id", 6).d(1, 2900876773020719499L).c(1);
        r9.g("pushId", 6).d(2, 629962397721725216L).c(8).e(58, 2849491665355689860L);
        r9.g("pushTitle", 9).d(6, 4780541476573860978L);
        r9.g("pushContent", 9).d(7, 1618755850593356833L);
        r9.g("channelType", 9).d(3, 7163377791920229502L);
        r9.g("payload", 9).d(4, 2969932231307161409L);
        r9.g("receivedTime", 6).d(5, 5349012024608201852L);
        r9.c();
    }

    private static void P(io.objectbox.f r11) {
        io.objectbox.f.a r12 = r11.c("RecentMatchPeopleDBBean");
        r12.e(8, 3110384188292371117L).f(12, 8381601963496055096L);
        r12.d(1);
        r12.g("id", 6).d(1, 422536082256446839L).c(1);
        r12.g("uid", 6).d(2, 3366655494516118219L).c(8).e(8, 3751306301269084188L);
        r12.g("avatar", 9).d(3, 8640518144781625370L);
        r12.g("name", 9).d(4, 3568544693446335007L);
        r12.g("timestamp", 6).d(5, 1785312070360649567L);
        r12.g("gameId", 9).d(6, 4917630444680495368L);
        r12.g("gameIcon", 9).d(7, 1804770267601014567L);
        r12.g("online", 1).d(8, 2400452523216467688L);
        r12.g("sex", 5).d(9, 9088419419522629734L);
        r12.g("extend", 9).d(10, 1333679965270818654L);
        r12.g("extendTwo", 9).d(11, 6225741516490783386L);
        r12.g("extendMap", 9).d(12, 8381601963496055096L);
        r12.c();
    }

    private static void Q(io.objectbox.f r12) {
        io.objectbox.f.a r13 = r12.c("RechargeDbBean");
        r13.e(23, 2180635814208086303L).f(23, 4705135668195302599L);
        r13.d(1);
        r13.g("id", 6).d(1, 619966150412376546L).c(1);
        r13.g("orderId", 9).d(2, 6551701553094215617L).c(2048).e(25, 4220007334386945292L);
        r13.g("productId", 9).d(3, 3119998866683413459L);
        r13.g("price", 8).d(4, 3615897962885134818L);
        r13.g("diamond", 6).d(5, 2272056031021943739L);
        r13.g("srcCurrencySymbol", 9).d(13, 1305225823864687931L);
        r13.g("chargeConfigId", 5).d(14, 7851975776551146608L);
        r13.g("useChannel", 5).d(15, 1648201357956707218L);
        r13.g("gpOrderId", 9).d(6, 2745863484732833857L);
        r13.g("purchaseToken", 9).d(7, 7375034258706881322L);
        r13.g("purchaseData", 9).d(8, 1516653068088579199L);
        r13.g("purchaseSign", 9).d(9, 6943364879323955682L);
        r13.g("gameId", 9).d(16, 1892295930604839530L);
        r13.g("state", 5).d(10, 3211120641562008445L);
        r13.g("startTime", 6).d(11, 8866774321177764572L);
        r13.g("retryCount", 5).d(12, 8059599967735971940L);
        r13.g("productType", 5).d(17, 7677998375040343874L);
        r13.g("payload", 9).d(18, 6645677442743788645L);
        r13.g("isCurrencyCodeEnable", 1).d(19, 2935236058336253240L);
        r13.g("revenueOrderId", 6).d(20, 9158769584408253923L);
        r13.g("msgIntercept", 1).d(21, 8263317316052029203L);
        r13.g("currencyType", 5).d(22, 1628897927276039554L);
        r13.g("platformPayType", 9).d(23, 4705135668195302599L);
        r13.c();
    }

    private static void R(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("RecommendGameBannerDb");
        r9.e(18, 3089952003478430239L).f(6, 506628951704469480L);
        r9.d(1);
        r9.g("id", 6).d(1, 7128244233229962743L).c(1);
        r9.g("gameId", 9).d(2, 1959843265124671092L).c(2048).e(20, 5467156204669505726L);
        r9.g("imgUrl", 9).d(3, 5942875744359564100L);
        r9.g("jumpUri", 9).d(4, 6999143661718074768L);
        r9.g("recommendTimes", 5).d(5, 8138023945331148183L);
        r9.g("pushTimes", 5).d(6, 506628951704469480L);
        r9.c();
    }

    private static void S(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("RecommendGameCoverDb");
        r9.e(19, 3229028621364868860L).f(5, 996353353757821036L);
        r9.d(1);
        r9.g("id", 6).d(1, 8895298208361971452L).c(1);
        r9.g("gameId", 9).d(2, 8596615350383098305L).c(2048).e(21, 9156417504837205632L);
        r9.g("videoUrl", 9).d(3, 8498779832158179856L);
        r9.g("displayTimes", 5).d(5, 996353353757821036L);
        r9.c();
    }

    private static void T(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("RecommendGameRecordDbBean");
        r9.e(42, 4626958175506304107L).f(4, 5287478468234004282L);
        r9.d(1);
        r9.g("id", 6).d(1, 1819005080303867362L).c(1);
        r9.g("gid", 9).d(2, 1340728773759053883L).c(2048).e(51, 5456713663654452218L);
        r9.g("showTimes", 5).d(3, 9123646903436024772L);
        r9.g("clicked", 1).d(4, 5287478468234004282L);
        r9.c();
    }

    private static void U(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("RelationInfo");
        r10.e(61, 5341207081194347369L).f(4, 1882561336542904455L);
        r10.d(1);
        r10.g("id", 6).d(1, 5807058689308289591L).c(1);
        r10.g("uid", 6).d(2, 1653500677300851124L).c(8).e(73, 3122478389933591531L);
        r10.g("relation", 5).d(3, 3911696434778649656L).c(2);
        r10.g("path", 5).d(4, 1882561336542904455L);
        r10.c();
    }

    private static void V(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("ResourcePreLoadDBBean");
        r9.e(56, 7265968239254931770L).f(3, 2547906665003095496L);
        r9.d(1);
        r9.g("id", 6).d(1, 3730108897910738192L).c(1);
        r9.g(RemoteMessageConst.Notification.URL, 9).d(2, 4633984175004939888L).c(2048).e(68, 6989316123000433593L);
        r9.g("lastUpdatedTime", 6).d(3, 2547906665003095496L);
        r9.c();
    }

    private static void W(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("StreamerReminderRecordDBBean");
        r10.e(52, 3328937752251441328L).f(4, 8296917495078951267L);
        r10.d(1);
        r10.g("id", 6).d(1, 3980705918329597278L).c(1);
        r10.g("recordCode", 9).d(2, 6931047770106670925L).c(2048).e(64, 427871001637225627L);
        r10.g("uid", 6).d(3, 8997777516932735971L);
        r10.g("recordDate", 9).d(4, 8296917495078951267L);
        r10.c();
    }

    private static void X(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("SubAccountDBBean");
        r10.e(33, 6948523994064122226L).f(9, 3505320739527564530L);
        r10.d(1);
        r10.g("id", 6).d(1, 6979349686011662095L).c(1);
        r10.g("subAccountId", 9).d(2, 8449599018393749906L).c(2048).e(39, 1658812790921015147L);
        r10.g("subAccountType", 5).d(3, 7996202879150409506L);
        r10.g("ownerId", 9).d(4, 2296220713496171605L);
        r10.g("name", 9).d(5, 956875555877546890L);
        r10.g("bulletin", 9).d(6, 7492246343322086551L);
        r10.g("iconUrl", 9).d(7, 4260619598142013547L);
        r10.g("createdTime", 6).d(8, 8144575866355039241L);
        r10.g("status", 5).d(9, 3505320739527564530L);
        r10.c();
    }

    private static void Y(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("ThemeHistoryDbBean");
        r9.e(59, 6187153570670461513L).f(3, 1822855904677302908L);
        r9.g("id", 6).d(1, 3951616410882899753L).c(1);
        r9.g("theme_id", 9).f("themeId").d(2, 6555090011455981664L).c(2048).e(71, 6998332428644561072L);
        r9.g("timestamp", 6).d(3, 1822855904677302908L);
        r9.c();
    }

    private static void Z(io.objectbox.f r12) {
        io.objectbox.f.a r13 = r12.c("UserInfoBean");
        r13.e(9, 334648016698864996L).f(39, 8489742181910945049L);
        r13.d(1);
        r13.g("id", 6).d(1, 2173059337117973548L).c(1);
        r13.g("uid", 6).d(2, 449594409006371998L).c(8).e(9, 7854217601788170317L);
        r13.g("vid", 6).d(21, 8639541306364080543L);
        r13.g("avatar", 9).d(3, 7298477847148081662L);
        r13.g("weight", 5).d(4, 3799998952798844424L);
        r13.g("height", 5).d(5, 6805246134246711032L);
        r13.g("country", 9).d(6, 2237514910604524382L);
        r13.g("province", 9).d(7, 3172548514378104270L);
        r13.g("city", 9).d(8, 1927164772393781500L);
        r13.g("zodiac", 6).d(9, 3571107432325023399L);
        r13.g("birthday", 9).d(10, 6429756317949686480L);
        r13.g("nick", 9).d(11, 1950175108967324899L);
        r13.g("sex", 5).d(12, 5206684784530368355L);
        r13.g("sign", 9).d(13, 7791856989723216060L);
        r13.g("mSexMutable", 5).d(14, 6804841847905180923L);
        r13.g("mBindAccount", 9).d(15, 9201544132250538523L);
        r13.g("mAccountType", 9).d(16, 4410057940391255212L);
        r13.g("relationship", 5).d(17, 3387219353400291641L);
        r13.g("mLastLoginLocation", 9).d(18, 2049688738833970185L);
        r13.g("mHideLocation", 6).d(22, 4274043665413723650L);
        r13.g("mHideRecomm", 6).d(23, 2589793796866282502L);
        r13.g("hn", 6).d(26, 2755174002256618614L);
        r13.g("firstLoginTime", 6).d(30, 1627443776397535217L);
        r13.g("lastLastLoginTime", 6).d(31, 4992344624913426817L);
        r13.g("vlv", 6).d(32, 631641688167229217L);
        r13.g("ovid", 6).d(33, 5623022099788744663L);
        r13.g("album", 9).d(39, 8489742181910945049L).c(2);
        r13.g("extend", 9).d(19, 4854941327877961826L);
        r13.g("extendMap", 9).d(20, 1731787732364405004L);
        r13.g("hometown", 9).d(24, 4351199059151190195L);
        r13.g("job", 9).d(25, 271793550626900386L);
        r13.g("ver", 6).d(27, 4422498741183281715L);
        r13.g("atype", 6).d(28, 7913217676996694643L);
        r13.g("om", 6).d(29, 725207678802174282L);
        r13.g("mUpdateType", 5).d(38, 6248016814787026067L);
        r13.g("region", 9).d(34, 2333043535217787319L);
        r13.g("label", 9).d(35, 8649537763901808496L);
        r13.g("certification", 9).d(37, 4559579557606365550L);
        r13.c();
    }

    private static void a(io.objectbox.f r11) {
        io.objectbox.f.a r12 = r11.c("AccessRecordDbBean");
        r12.e(45, 388144455492810090L).f(10, 8184007677418416969L);
        r12.d(1);
        r12.g("id", 6).d(9, 4766925237427368806L).c(1);
        r12.g("uid", 6).d(2, 6167397906460147471L).c(8).e(57, 2794067755321639733L);
        r12.g("accessFrom", 5).d(3, 545681909187102250L);
        r12.g("accessTime", 6).d(4, 2824190662283202674L);
        r12.g("nick", 9).d(5, 1970172510864811731L);
        r12.g("avatar", 9).d(6, 5037978005095585293L);
        r12.g("birthday", 9).d(7, 7004070119050894137L);
        r12.g("hometown", 9).d(10, 8184007677418416969L);
        r12.g("sex", 6).d(8, 5105824630547983016L);
        r12.c();
    }

    private static void a0(io.objectbox.f r12) {
        io.objectbox.f.a r13 = r12.c("UserInfoKS");
        r13.e(50, 2073352046525411949L).f(39, 366963680064643995L);
        r13.d(1);
        r13.g("id", 6).d(1, 4715031953079208221L).c(1);
        r13.g("uid", 6).d(2, 3101308456457745892L).c(8).e(62, 2766938373503808729L);
        r13.g("vid", 6).d(3, 1075023671316555451L);
        r13.g("avatar", 9).d(4, 929485368031297284L);
        r13.g("country", 9).d(5, 1292001395185497997L);
        r13.g("birthday", 9).d(6, 3509714172932462035L);
        r13.g("nick", 9).d(7, 6528754207820598812L);
        r13.g("sex", 5).d(8, 1507504519250498093L);
        r13.g("sign", 9).d(9, 5494066546311955502L);
        r13.g("vlv", 6).d(10, 1021707126548943315L);
        r13.g("ovid", 6).d(11, 5686329385705364122L);
        r13.g("hometown", 9).d(12, 434078819536350313L);
        r13.g("om", 6).d(13, 2957291445434478553L);
        r13.g("firstLoginTime", 6).d(14, 5510381786004047169L);
        r13.g("lastLastLoginTime", 6).d(15, 7320834149217128510L);
        r13.g("region", 9).d(16, 3587865136526882254L);
        r13.g("lastLoginLocation", 9).d(17, 6158378910286279756L);
        r13.g("job", 9).d(18, 3912413024931690708L);
        r13.g("hn", 6).d(19, 8129146272237622020L);
        r13.g("hideLocation", 6).d(20, 1834167203317397715L);
        r13.g("hideRecomm", 6).d(21, 528641515572674666L);
        r13.g("atype", 6).d(22, 1575243253665515533L);
        r13.g(UserInfoKS.Kvo_locationTude, 9).d(23, 3012365002517110168L);
        r13.g("certification", 9).d(24, 8219901446978704148L);
        r13.g("shadowUid", 6).d(25, 3469915631283204952L);
        r13.g("label", 9).d(26, 7266076943922991961L);
        r13.g("finishAll", 9).d(27, 964118266136808133L);
        r13.g("city", 9).d(28, 461565565515264423L);
        r13.g("userType", 5).d(39, 366963680064643995L);
        r13.g("ver", 6).d(29, 1463152957617427261L);
        r13.g("album", 9).d(31, 5070862902339056976L).c(2);
        r13.g("updateType", 6).d(32, 1430170103932096600L);
        r13.g("flatBit", 6).d(33, 279119674148442086L);
        r13.g("avatar3d", 9).d(34, 9004269529741842404L);
        r13.g(UserInfoKS.kvo_scene, 9).d(35, 2384454899461736765L);
        r13.g("shot3d", 9).d(36, 8847813723122767911L);
        r13.g("regSource", 5).d(37, 1536015659733082547L).c(2);
        r13.g("lastModifyGenderTime", 6).d(38, 3735147931385369662L);
        r13.c();
    }

    private static void b(io.objectbox.f r7) {
        io.objectbox.f.a r8 = r7.c("BBSBlockBean");
        r8.e(58, 3176250598861812244L).f(2, 9170319994301875713L);
        r8.d(1);
        r8.g("id", 6).d(1, 2050011667333895050L).c(1);
        r8.g("postId", 9).d(2, 9170319994301875713L).c(2048).e(70, 852391192497950380L);
        r8.c();
    }

    private static void b0(io.objectbox.f r10) {
        io.objectbox.f.a r11 = r10.c("UserOnlineDBBean");
        r11.e(49, 3623726380294698643L).f(10, 8707672272448820470L);
        r11.g("id", 6).d(1, 5160364358262057744L).c(1);
        r11.g("uid", 6).d(2, 7151261844438858820L).c(8).e(61, 8637542941938565403L);
        r11.g("online", 1).f("isOnline").d(3, 8229289291893305647L);
        r11.g("background", 1).f("isBackground").d(4, 6860199370832957086L);
        r11.g("in_game", 1).f("isInGame").d(5, 3788095095158285236L);
        r11.g("game_id", 9).f("gameId").d(6, 5112613116467074220L);
        r11.g("in_room", 1).f("isInRoom").d(7, 3116888857434293640L);
        r11.g("channel_id", 9).f(RemoteMessageConst.Notification.CHANNEL_ID).d(8, 1672184571494541655L);
        r11.g("channel_plugin", 9).f("channelPlugin").d(9, 4678131925033690837L);
        r11.g("update_timestamp", 6).f("updateTimestamp").d(10, 8707672272448820470L);
        r11.c();
    }

    private static void c(io.objectbox.f r11) {
        io.objectbox.f.a r12 = r11.c("BBSDraftDBBean");
        r12.e(31, 3994826642302748283L).f(19, 5926271707876461273L);
        r12.d(1);
        r12.g("id", 6).d(1, 1491123742004929576L).c(1);
        r12.g("type", 5).d(2, 1961679882179067200L);
        r12.g("photoPathList", 9).d(3, 6963518749454448823L);
        r12.g("audioPath", 9).d(4, 3991635935203862517L);
        r12.g("videoPath", 9).d(5, 2889286599828273839L);
        r12.g("title", 9).d(6, 1296844142009463328L);
        r12.g(RemoteMessageConst.Notification.CONTENT, 9).d(7, 4930948986179315853L);
        r12.g("tagID", 9).d(8, 2072622904484519417L);
        r12.g("tagContent", 9).d(9, 9160125182091743504L);
        r12.g("coverUrl", 9).d(10, 1277146590197487692L);
        r12.g("videoDuration", 5).d(11, 1315397041968641980L);
        r12.g("atNickList", 9).d(13, 7370842917483823241L);
        r12.g("atIndexList", 9).d(14, 6644493081562040000L);
        r12.g("atUidList", 9).d(15, 5394921924703208009L);
        r12.g("atType", 5).d(16, 6951623062560214459L);
        r12.g("mtvSongId", 9).d(17, 787926670189572755L);
        r12.g("songName", 9).d(18, 6288861298870434699L);
        r12.g("videoFrom", 6).d(19, 5926271707876461273L);
        r12.g("index", 6).d(12, 7795575139224805085L).c(8).e(37, 8626480347418634035L);
        r12.c();
    }

    private static void c0(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("VoiceRoomHistoryDbBean");
        r9.e(20, 5258113540299379362L).f(3, 2176758717759435926L);
        r9.d(1);
        r9.g("id", 6).d(1, 9111885776609897845L).c(1);
        r9.g("roomId", 9).d(2, 4813733982527007516L).c(2048).e(22, 5107473543024038094L);
        r9.g("timestamp", 6).d(3, 2176758717759435926L);
        r9.c();
    }

    private static void d(io.objectbox.f r10) {
        io.objectbox.f.a r11 = r10.c("BaseCImMsgBean");
        r11.e(28, 6135249088198830727L).f(18, 3364969680257269927L);
        r11.d(1);
        r11.g("id", 6).d(1, 4170446480076675547L).c(1);
        r11.g(RemoteMessageConst.FROM, 6).d(2, 4922393916810307131L);
        r11.g("role", 5).d(3, 2430196737740324834L);
        r11.g("ts", 6).d(4, 3769872780422505831L);
        r11.g(RemoteMessageConst.MSGID, 9).d(5, 1190931798235148393L).c(2048).e(31, 6188684492733919940L);
        r11.g("flags", 6).d(6, 7799656386097134803L);
        r11.g("cid", 9).d(7, 3153090308086777131L);
        r11.g("cseq", 9).d(8, 5071310187165407821L);
        r11.g("msgState", 5).d(9, 8763100427181903664L);
        r11.g("sendTs", 6).d(10, 2686212835697139978L);
        r11.g("ext", 9).d(11, 3968658994039085799L);
        r11.g("extTwo", 9).d(12, 1607794240052894895L);
        r11.g("pid", 9).d(14, 5471237174717041850L);
        r11.g("cname", 9).d(15, 9201080108759541789L);
        r11.g("nick", 9).d(16, 3405166087393303560L);
        r11.g("avatar", 9).d(17, 729003262035885022L);
        r11.g("sex", 5).d(18, 3364969680257269927L);
        r11.i("groupMsgsBeanId", "ChannelMsgsBean", "groupMsgsBean", 11).d(13, 6005896692777440471L).c(1544).e(32, 1248833321236437275L);
        r11.c();
    }

    private static void d0(io.objectbox.f r10) {
        io.objectbox.f.a r11 = r10.c("WeMeetMatchesDBBean");
        r11.e(15, 4501589847142815576L).f(9, 1126740237682127081L);
        r11.d(1);
        r11.g("id", 6).d(1, 518613613443559527L).c(1);
        r11.g("uid", 6).d(2, 6323015047866100695L).c(8).e(17, 7364350086235130482L);
        r11.g(CrashHianalyticsData.TIME, 6).d(3, 3863488145548913013L);
        r11.g("avatar", 9).d(4, 194828051570408475L);
        r11.g("nick", 9).d(5, 6717025576337772625L);
        r11.g("sex", 5).d(6, 2823757027024922260L);
        r11.g("isOnline", 1).d(7, 955404115131393259L);
        r11.g("isRead", 1).d(8, 205798747096695316L);
        r11.g("isSendToMsg", 1).d(9, 1126740237682127081L);
        r11.c();
    }

    private static void e(io.objectbox.f r10) {
        io.objectbox.f.a r11 = r10.c("BaseImMsgBean");
        r11.e(25, 2446922700195772837L).f(13, 8244319393100093751L);
        r11.d(1);
        r11.g("id", 6).d(1, 7286545903917165127L).c(1);
        r11.g(RemoteMessageConst.FROM, 6).d(2, 1817662800782396038L);
        r11.g("role", 5).d(3, 5928720029412516437L);
        r11.g("ts", 6).d(4, 1503666111187385721L);
        r11.g(RemoteMessageConst.MSGID, 9).d(5, 2340212210331048512L).c(2048).e(27, 927666027640253609L);
        r11.g("flags", 6).d(6, 2368574263440577312L);
        r11.g("gid", 9).d(7, 4279231424438774606L);
        r11.g("cseq", 9).d(8, 3568368215967202066L);
        r11.g("msgState", 5).d(9, 920309044376932387L);
        r11.g("sendTs", 6).d(10, 4413612560665083407L);
        r11.g("ext", 9).d(11, 6252197391371207122L);
        r11.g("extTwo", 9).d(12, 4766510705983889349L);
        r11.i("groupMsgsBeanId", "GroupMsgsBean", "groupMsgsBean", 11).d(13, 8244319393100093751L).c(1544).e(28, 7308364223512559547L);
        r11.c();
    }

    public static io.objectbox.c e0() {
        io.objectbox.c r0 = new io.objectbox.c(f0());
        r0.f(AccessRecordDbBean_.__INSTANCE);
        r0.f(BBSBlockBean_.__INSTANCE);
        r0.f(BBSDraftDBBean_.__INSTANCE);
        r0.f(BaseCImMsgBean_.__INSTANCE);
        r0.f(BaseImMsgBean_.__INSTANCE);
        r0.f(BbsNoticeDBBean_.__INSTANCE);
        r0.f(BbsTagEditCacheDBBean_.__INSTANCE);
        r0.f(BlacklistInfo_.__INSTANCE);
        r0.f(BoxTestInfoDBBean_.__INSTANCE);
        r0.f(CMsgSectionBean_.__INSTANCE);
        r0.f(ChannelMsgsBean_.__INSTANCE);
        r0.f(ChannelPlayInfoBean_.__INSTANCE);
        r0.f(ChannelPushFlagDBBean_.__INSTANCE);
        r0.f(ChannelPushStatDBBean_.__INSTANCE);
        r0.f(ChatSessionDBBean_.__INSTANCE);
        r0.f(EffectItemDBBean_.__INSTANCE);
        r0.f(EffectMaskDBBean_.__INSTANCE);
        r0.f(FaceDbBean_.__INSTANCE);
        r0.f(FollowedTagDBBean_.__INSTANCE);
        r0.f(FriendSymbolInfo_.__INSTANCE);
        r0.f(GameIConNotifyDBBean_.__INSTANCE);
        r0.f(GamePlayInfoDBBean_.__INSTANCE);
        r0.f(GamePlayRecordBean_.__INSTANCE);
        r0.f(GameResultDBBean_.__INSTANCE);
        r0.f(GameSaveDataDBBean_.__INSTANCE);
        r0.f(GlobalPerItemBean_.__INSTANCE);
        r0.f(GroupMsgsBean_.__INSTANCE);
        r0.f(ImMessageDBBean_.__INSTANCE);
        r0.f(ImSessionDBBean_.__INSTANCE);
        r0.f(LikeDb_.__INSTANCE);
        r0.f(LocalEffectItemBDBean_.__INSTANCE);
        r0.f(LocalEffectMaskBDBean_.__INSTANCE);
        r0.f(MatchRecord_.__INSTANCE);
        r0.f(MsgSectionBean_.__INSTANCE);
        r0.f(MusicPlaylistDBBean_.__INSTANCE);
        r0.f(NoticeStartShowDBBean_.__INSTANCE);
        r0.f(OfficialAccountAuthDBBean_.__INSTANCE);
        r0.f(OfficialAccountsDb_.__INSTANCE);
        r0.f(OfficialAccountsMsgDb_.__INSTANCE);
        r0.f(OutOfLineBean_.__INSTANCE);
        r0.f(PushDBBean_.__INSTANCE);
        r0.f(RecentMatchPeopleDBBean_.__INSTANCE);
        r0.f(RechargeDbBean_.__INSTANCE);
        r0.f(RecommendGameBannerDb_.__INSTANCE);
        r0.f(RecommendGameCoverDb_.__INSTANCE);
        r0.f(RecommendGameRecordDbBean_.__INSTANCE);
        r0.f(RelationInfo_.__INSTANCE);
        r0.f(ResourcePreLoadDBBean_.__INSTANCE);
        r0.f(StreamerReminderRecordDBBean_.__INSTANCE);
        r0.f(SubAccountDBBean_.__INSTANCE);
        r0.f(ThemeHistoryDbBean_.__INSTANCE);
        r0.f(UserInfoBean_.__INSTANCE);
        r0.f(UserInfoKS_.__INSTANCE);
        r0.f(UserOnlineDBBean_.__INSTANCE);
        r0.f(VoiceRoomHistoryDbBean_.__INSTANCE);
        r0.f(WeMeetMatchesDBBean_.__INSTANCE);
        return r0;
    }

    private static void f(io.objectbox.f r12) {
        io.objectbox.f.a r13 = r12.c("BbsNoticeDBBean");
        r13.e(32, 2495583644327960881L).f(38, 3142577741288277194L);
        r13.d(1);
        r13.g("id", 6).d(1, 8065210644262818304L).c(1);
        r13.g("ppostId", 9).d(2, 7681255255960303374L);
        r13.g("postId", 9).d(3, 6510239923750042630L).c(2048).e(38, 1601386255765593211L);
        r13.g("postType", 5).d(19, 200506037020285759L);
        r13.g("pposttype", 5).d(21, 850842035460052742L);
        r13.g("type", 5).d(4, 1552868428883939940L);
        r13.g("uid", 6).d(5, 1143783440789830683L);
        r13.g("sex", 5).d(6, 5660376301972317448L);
        r13.g("nick", 9).d(7, 911308767724421207L);
        r13.g("avatar", 9).d(8, 2499594990938313514L);
        r13.g("age", 5).d(23, 8503605827391072199L);
        r13.g("city", 9).d(24, 1994887169260191530L);
        r13.g(RemoteMessageConst.Notification.CONTENT, 9).d(16, 1346627096713173550L);
        r13.g("atType", 5).d(37, 3592377825916382946L);
        r13.g("ts", 6).d(9, 1732862050488318660L);
        r13.g("ptype", 5).d(10, 8341524724578636952L);
        r13.g("pcontent", 9).d(11, 5413411788877078104L);
        r13.g("pextend", 9).d(12, 812749691854329505L);
        r13.g("isReaded", 1).d(17, 8660021386553591490L);
        r13.g("info", 9).d(18, 1450803784228812275L);
        r13.g("jumpType", 5).d(20, 6833132658394148422L);
        r13.g("ppostsource", 5).d(26, 8639541140495181427L);
        r13.g("channelid", 9).d(27, 7853375943863232276L);
        r13.g("channelname", 9).d(28, 3648776718956394269L);
        r13.g("channelop", 5).d(29, 4752379089790866460L);
        r13.g("pushSource", 5).d(38, 3142577741288277194L);
        r13.g("reserveStr", 9).d(13, 2457943301706076416L);
        r13.g("reserveInt", 5).d(14, 4096844555686825381L);
        r13.g("reserveLong", 6).d(15, 4569212158452576240L);
        r13.g("likeUserUidStr", 9).d(22, 1118954594883736496L);
        r13.g("typeId", 5).d(25, 4038161192202172177L);
        r13.g("jumpUrl", 9).d(30, 239900883445751938L);
        r13.g("title", 9).d(31, 2247644020692633554L);
        r13.g(RemoteMessageConst.Notification.URL, 9).d(32, 4559299893114728376L);
        r13.g("inviteAvatar", 9).d(34, 7433513275011867189L);
        r13.g("inviteFriendData", 9).d(35, 3155847879122995256L);
        r13.g("showLines", 5).d(36, 7229503881857529034L);
        r13.g("currentMills", 6).d(33, 3675627549401764130L);
        r13.c();
    }

    private static byte[] f0() {
        io.objectbox.f r0 = new io.objectbox.f();
        r0.d(66, 840961189137844651L);
        r0.e(78, 8448073943666483921L);
        r0.f(0, 0);
        a(r0);
        b(r0);
        c(r0);
        d(r0);
        e(r0);
        f(r0);
        g(r0);
        h(r0);
        i(r0);
        j(r0);
        k(r0);
        l(r0);
        m(r0);
        n(r0);
        o(r0);
        p(r0);
        q(r0);
        r(r0);
        s(r0);
        t(r0);
        u(r0);
        v(r0);
        w(r0);
        x(r0);
        y(r0);
        z(r0);
        A(r0);
        B(r0);
        C(r0);
        D(r0);
        E(r0);
        F(r0);
        G(r0);
        H(r0);
        I(r0);
        J(r0);
        K(r0);
        L(r0);
        M(r0);
        N(r0);
        O(r0);
        P(r0);
        Q(r0);
        R(r0);
        S(r0);
        T(r0);
        U(r0);
        V(r0);
        W(r0);
        X(r0);
        Y(r0);
        Z(r0);
        a0(r0);
        b0(r0);
        c0(r0);
        d0(r0);
        return r0.a();
    }

    private static void g(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("BbsTagEditCacheDBBean");
        r9.e(43, 3214010630513364589L).f(5, 8235808154675181441L);
        r9.d(1);
        r9.g("id", 6).d(1, 5765413836860392876L).c(1);
        r9.g("tid", 9).d(2, 2075611825551696808L).c(2048).e(52, 2550640885661513764L);
        r9.g("tagName", 9).d(3, 8743289231305638836L);
        r9.g("tagCover", 9).d(4, 6442780648290116088L);
        r9.g("tagDesc", 9).d(5, 8235808154675181441L);
        r9.c();
    }

    private static void h(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("BlacklistInfo");
        r10.e(60, 5365938081950534153L).f(4, 2223005859249882785L);
        r10.d(1);
        r10.g("id", 6).d(1, 6669609485626870405L).c(1);
        r10.g("uid", 6).d(2, 3824420730622013025L).c(8).e(72, 5555941521263321594L);
        r10.g("timestamp", 6).d(3, 3126485950379208535L);
        r10.g("blacked", 1).d(4, 2223005859249882785L);
        r10.c();
    }

    private static void i(io.objectbox.f r11) {
        io.objectbox.f.a r12 = r11.c("BoxTestInfoDBBean");
        r12.e(1, 2341334530534575928L).f(20, 1467608197170010878L);
        r12.d(1);
        r12.g("id", 6).d(1, 7872024484744518441L).c(1);
        r12.g("uid", 6).d(2, 6121448761009657041L).c(8).e(1, 4586807875969716468L);
        r12.g("avatar", 9).d(3, 8747735703137392871L);
        r12.g("weight", 5).d(4, 8247070102387067806L);
        r12.g("height", 5).d(5, 1914299553328133354L);
        r12.g("country", 9).d(6, 4291218414537212752L);
        r12.g("province", 9).d(7, 720063404940609211L);
        r12.g("city", 9).d(8, 4418053813764996336L);
        r12.g("zodiac", 6).d(9, 4630422408082948837L);
        r12.g("birthday", 9).d(10, 2395455344670166443L);
        r12.g("nick", 9).d(11, 1033735037841545265L);
        r12.g("sex", 5).d(12, 4035623164998837250L);
        r12.g("sign", 9).d(13, 3413070942396484689L);
        r12.g("mSexMutable", 5).d(14, 1055061944359876352L);
        r12.g("mBindAccount", 9).d(15, 6546878609135959252L);
        r12.g("mAccountType", 9).d(16, 7177358331184452586L);
        r12.g("relationship", 5).d(17, 7181982745802144387L);
        r12.g("mLastLoginLocation", 9).d(18, 818541303586345242L);
        r12.g("extend", 9).d(19, 9130261139204804804L);
        r12.g("extendMap", 9).d(20, 1467608197170010878L);
        r12.c();
    }

    private static void j(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("CMsgSectionBean");
        r10.e(30, 5940639048290851480L).f(9, 6091948364036274833L);
        r10.d(1);
        r10.g("id", 6).d(1, 5605224337833206848L).c(1);
        r10.g("type", 5).d(2, 4072088907679005238L);
        r10.g(RemoteMessageConst.Notification.COLOR, 9).d(3, 6556872035245532261L);
        r10.g(RemoteMessageConst.Notification.CONTENT, 9).d(4, 4089254334853873588L);
        r10.g("extention", 9).d(5, 6370938323623228072L);
        r10.g("jump", 9).d(6, 6029350364300135939L);
        r10.g("ext", 9).d(7, 8345915022266980876L);
        r10.g("extTwo", 9).d(8, 6941265458867837446L);
        r10.i("groupMsgBeanId", "BaseCImMsgBean", "groupMsgBean", 11).d(9, 6091948364036274833L).c(1544).e(34, 1946943942591744366L);
        r10.c();
    }

    private static void k(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("ChannelMsgsBean");
        r9.e(29, 345272312360977144L).f(6, 6119236441644146677L);
        r9.d(1);
        r9.g("id", 6).d(1, 3945836900619986809L).c(1);
        r9.g("groupId", 9).d(2, 4200028167791787739L).c(2048).e(33, 7879893452697378947L);
        r9.g("lastReadMsgId", 9).d(3, 5117992997936788381L);
        r9.g("unreadNum", 6).d(4, 8956170854062473287L);
        r9.g("lastMsgId", 9).d(5, 2638771178683678268L);
        r9.g("lastNotHiidenMsgId", 9).d(6, 6119236441644146677L);
        r9.c();
    }

    private static void l(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("ChannelPlayInfoBean");
        r10.e(39, 4245997211133531696L).f(8, 5461964205493154487L);
        r10.d(1);
        r10.g("id", 6).d(1, 8642377762203034632L).c(1);
        r10.g("startTs", 6).d(2, 5013353959729490228L).c(8).e(47, 2114798340270557985L);
        r10.g("startOfDay", 6).d(3, 1349841453222635921L);
        r10.g("endTs", 6).d(4, 4874288710536047492L);
        r10.g("cid", 9).d(5, 5040222443653795080L);
        r10.g("mode", 5).d(6, 6517797779930752702L);
        r10.g("extJson", 9).d(7, 8596375013580158808L);
        r10.g("enterCode", 5).d(8, 5461964205493154487L);
        r10.c();
    }

    private static void m(io.objectbox.f r7) {
        io.objectbox.f.a r8 = r7.c("ChannelPushFlagDBBean");
        r8.e(54, 6840494266007457038L).f(3, 4041729551864411129L);
        r8.d(1);
        r8.g("id", 6).d(1, 1683231958131220352L).c(1);
        r8.g("cid", 9).d(2, 6807987789998114687L).c(2048).e(66, 8632264333187577330L);
        r8.g("flag", 5).d(3, 4041729551864411129L);
        r8.c();
    }

    private static void n(io.objectbox.f r8) {
        io.objectbox.f.a r9 = r8.c("ChannelPushStatDBBean");
        r9.e(53, 5337196011262873485L).f(6, 1785669040291365302L);
        r9.d(1);
        r9.g("id", 6).d(1, 4734278950139324703L).c(1);
        r9.g("item_id", 9).f("itemId").d(2, 2423287756056454322L).c(2048).e(65, 2653599547151945748L);
        r9.g("cid", 9).d(3, 4838544498365612066L);
        r9.g("date", 5).d(4, 8330987104852806624L);
        r9.g("recCount", 5).d(5, 5529527835886382470L);
        r9.g("clickCount", 5).d(6, 1785669040291365302L);
        r9.c();
    }

    private static void o(io.objectbox.f r12) {
        io.objectbox.f.a r13 = r12.c("ChatSessionDBBean");
        r13.e(4, 3446645234252016703L).f(21, 8615280853443873077L);
        r13.d(1);
        r13.g("id", 6).d(1, 4708864282469920132L).c(1);
        r13.g("sessionId", 9).d(2, 1433259986078858863L).c(2048).e(4, 6783995412940414699L);
        r13.g("unReadCount", 5).d(3, 8159864816289431723L);
        r13.g("timestamp", 6).d(4, 1920394571511617223L);
        r13.g("canShowDuring", 6).d(13, 3129205101656789947L);
        r13.g("expiredTime", 6).d(14, 8581234406026828024L);
        r13.g("sessionType", 5).d(5, 4764611623603415891L);
        r13.g("uid", 6).d(6, 4679745257826064159L);
        r13.g("lastMsg", 9).d(7, 1536890122125938791L);
        r13.g("extend", 9).d(8, 4737432166118314651L);
        r13.g("extendTwo", 9).d(9, 4150176947291029911L);
        r13.g("extendMap", 9).d(10, 8538200509526123094L);
        r13.g("draft", 9).d(11, 1490571249031963388L);
        r13.g("unReadType", 5).d(12, 3013817246902188342L);
        r13.g("lastReqPostTime", 6).d(15, 2213007409573037138L);
        r13.g("isFirstShow", 1).d(16, 1033347804732354147L);
        r13.g("isStickTop", 1).d(17, 2204418599464366608L);
        r13.g("presentWeight", 5).d(18, 960944350486875684L);
        r13.g("presentationTime", 6).d(19, 4140233593654738835L);
        r13.g("msgNotExposed", 1).d(20, 2223543849640474492L);
        r13.g("notArchiveInStrangerSessionContainer", 1).d(21, 8615280853443873077L);
        r13.c();
    }

    private static void p(io.objectbox.f r12) {
        io.objectbox.f.a r13 = r12.c("EffectItemDBBean");
        r13.e(34, 7727726489180216772L).f(13, 7215162766503540050L);
        r13.d(1);
        r13.g("entityId", 6).d(1, 1179547755090174535L).c(1);
        r13.g("index", 6).d(2, 925466661327949435L).c(8).e(40, 5922884047427165410L);
        r13.g("id", 5).d(3, 383063835896385515L);
        r13.g("operationType", 9).d(4, 5443804695080859451L);
        r13.g("extend", 9).d(5, 2170819570923916026L);
        r13.g("name", 9).d(6, 4460033851829195207L);
        r13.g("md5", 9).d(7, 6645222647057140441L);
        r13.g("thumb", 9).d(8, 5461087696326749934L);
        r13.g("tip", 9).d(9, 6623662422658965839L);
        r13.g(RemoteMessageConst.Notification.URL, 9).d(10, 8005133169535669355L);
        r13.g("dynamicThumb", 9).d(11, 2278749132785226676L);
        r13.g("expandJson", 9).d(12, 8020204824166868406L);
        r13.g("isDefault", 1).d(13, 7215162766503540050L);
        r13.c();
    }

    private static void q(io.objectbox.f r11) {
        io.objectbox.f.a r12 = r11.c("EffectMaskDBBean");
        r12.e(35, 551528746936567999L).f(15, 6170132829453461029L);
        r12.d(1);
        r12.g("entityId", 6).d(1, 6875325186341429943L).c(1);
        r12.g("index", 6).d(2, 7134421273633869702L).c(8).e(41, 7918977461085210344L);
        r12.g("id", 5).d(3, 247563323018621870L);
        r12.g("operationType", 9).d(4, 3210859661900647958L);
        r12.g("name", 9).d(5, 140915132305817732L);
        r12.g("md5", 9).d(6, 5834662555074325711L);
        r12.g("thumb", 9).d(7, 8907472778788782352L);
        r12.g("tip", 9).d(8, 5626301389985730554L);
        r12.g(RemoteMessageConst.Notification.URL, 9).d(9, 1141551865113991835L);
        r12.g("resourceType", 9).d(10, 1630862788165946472L);
        r12.g("recommendPic", 9).d(11, 2096803270537840568L);
        r12.g("expandJson", 9).d(12, 1577381441283160652L);
        r12.g("expireTime", 6).d(15, 6170132829453461029L);
        r12.g("privilege", 5).d(14, 7773070957104863048L);
        r12.c();
    }

    private static void r(io.objectbox.f r11) {
        io.objectbox.f.a r12 = r11.c("FaceDbBean");
        r12.e(21, 5868263950054733734L).f(17, 4879087887726154269L);
        r12.d(1);
        r12.g("faceId", 9).d(1, 2896123497046141341L).c(2048).e(23, 7476894700563161824L);
        r12.g("name", 9).d(2, 5524032420212084216L);
        r12.g("thumbnail", 9).d(3, 939913717334650282L);
        r12.g("mSvgaurl", 9).d(4, 2921274969185130245L);
        r12.g("md5", 9).d(5, 4257670909895330971L);
        r12.g("available", 1).d(6, 7821752941531420234L);
        r12.g("type", 5).d(11, 6887911614263037170L);
        r12.g("cases", 5).d(12, 5813794773149383033L);
        r12.g("tabType", 5).d(13, 6133699152174293926L);
        r12.g("tabId", 6).d(14, 3199959752776524855L);
        r12.g("endTime", 6).d(15, 2028266034196378734L);
        r12.g("isOffline", 1).d(16, 5991125282551889498L);
        r12.g("banned", 6).d(17, 4879087887726154269L);
        r12.g("randomResult", 9).d(10, 5902027316401705717L);
        r12.g("cold", 1).d(9, 1049706483765603100L);
        r12.g("settle", 1).d(8, 8750716369316226915L);
        r12.g("id", 6).d(7, 7173136076252763691L).c(1);
        r12.c();
    }

    private static void s(io.objectbox.f r7) {
        io.objectbox.f.a r8 = r7.c("FollowedTagDBBean");
        r8.e(44, 1555854404913087669L).f(2, 91215906065692073L);
        r8.d(1);
        r8.g("id", 6).d(1, 2167381056387618717L).c(1);
        r8.g("tid", 9).d(2, 91215906065692073L).c(2048).e(53, 8967037986967058895L);
        r8.c();
    }

    private static void t(io.objectbox.f r10) {
        io.objectbox.f.a r11 = r10.c("FriendSymbolInfo");
        r11.e(66, 840961189137844651L).f(7, 4417234751176189608L);
        r11.d(1);
        r11.g("id", 6).d(1, 7989203262199479281L).c(1);
        r11.g("uid", 6).d(2, 658423110957762542L).c(8).e(78, 8448073943666483921L);
        r11.g("type", 5).d(3, 6745297879384141520L);
        r11.g("level", 5).d(4, 8318175728439645633L);
        r11.g("symbolIcon", 9).d(5, 7109781473676509916L);
        r11.g("isWearing", 1).d(6, 2448557033334297451L);
        r11.g("hasShowPermit", 1).d(7, 4417234751176189608L);
        r11.c();
    }

    private static void u(io.objectbox.f r11) {
        io.objectbox.f.a r12 = r11.c("GameIConNotifyDBBean");
        r12.e(24, 594952584051639785L).f(13, 8789021715634137054L);
        r12.d(1);
        r12.g("id", 6).d(1, 1223115164904927900L).c(1);
        r12.g("seq", 9).d(2, 4901777550430333345L).c(2048).e(26, 3698655822617225096L);
        r12.g("gameId", 9).d(3, 4454722013283073005L);
        r12.g("iconUrl", 9).d(4, 1196425879307121001L);
        r12.g(RemoteMessageConst.Notification.CONTENT, 9).d(5, 3914218245193401189L);
        r12.g(RemoteMessageConst.Notification.PRIORITY, 5).d(6, 6269061631520025890L);
        r12.g("startTs", 6).d(7, 2350714489278934675L);
        r12.g("endTs", 6).d(8, 987822531189841481L);
        r12.g("hasRead", 1).d(9, 288563696663390933L);
        r12.g("notifySendTime", 6).d(10, 4153635481518915279L);
        r12.g("limit", 5).d(11, 4459097906784729382L);
        r12.g("key", 9).d(12, 6121844249339191822L);
        r12.g("intervalLimit", 5).d(13, 8789021715634137054L);
        r12.c();
    }

    private static void v(io.objectbox.f r10) {
        io.objectbox.f.a r11 = r10.c("GamePlayInfoDBBean");
        r11.e(12, 7382596688898828796L).f(10, 1214212193157676988L);
        r11.d(1);
        r11.g("id", 6).d(1, 8215648291468614359L).c(1);
        r11.g("gameId", 9).d(2, 2126310826149456373L);
        r11.g("startTs", 6).d(3, 3515867904095805453L).c(8).e(14, 679691979047532011L);
        r11.g("endTs", 6).d(4, 2745918970860369941L);
        r11.g("gamingTs", 6).d(5, 1691430228236307524L);
        r11.g("gameMode", 5).d(6, 6151598300766032153L);
        r11.g(RemoteMessageConst.FROM, 5).d(10, 1214212193157676988L);
        r11.g("uid", 6).d(7, 5759638041144009122L);
        r11.g("ext", 9).d(8, 2479277393616947012L);
        r11.g("lastVersion", 9).d(9, 1567660230762447275L);
        r11.c();
    }

    private static void w(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("GamePlayRecordBean");
        r10.e(13, 156765349898991476L).f(5, 6967079670802627465L);
        r10.d(1);
        r10.g("id", 6).d(1, 6343858119138422479L).c(1);
        r10.g("gameId", 9).d(2, 3409874097214220632L).c(2048).e(15, 4460055730133168631L);
        r10.g("playtimes", 5).d(3, 3246659784834402954L);
        r10.g("fromPlayTimes", 9).d(5, 6967079670802627465L).c(2);
        r10.g("goldPlaytimes", 5).d(4, 3898811617613648254L);
        r10.c();
    }

    private static void x(io.objectbox.f r11) {
        io.objectbox.f.a r12 = r11.c("GameResultDBBean");
        r12.e(2, 3194812513339546571L).f(10, 1377719055172536197L);
        r12.d(1);
        r12.g("id", 6).d(1, 5193047038608737403L).c(1);
        r12.g("gameid", 9).d(2, 5191837610810124049L);
        r12.g("users", 9).d(3, 445967986323736858L);
        r12.g("winners", 9).d(4, 9024313021046335088L);
        r12.g("loses", 9).d(5, 4990139831278413182L);
        r12.g("playTime", 6).d(6, 1148385641250232685L).c(8).e(2, 7919994350407625178L);
        r12.g("extend", 9).d(7, 8310374690795436378L);
        r12.g("extendTwo", 9).d(8, 3189488832931637449L);
        r12.g("extendMap", 9).d(9, 680504645213877573L);
        r12.g("isExitFromGame", 1).d(10, 1377719055172536197L);
        r12.c();
    }

    private static void y(io.objectbox.f r9) {
        io.objectbox.f.a r10 = r9.c("GameSaveDataDBBean");
        r10.e(14, 1879801367738650672L).f(5, 8608298462056841978L);
        r10.d(1);
        r10.g("id", 6).d(1, 5657561793732369437L).c(1);
        r10.g("key", 9).d(2, 366353149473410324L).c(2048).e(16, 6618725860891254722L);
        r10.g("value", 9).d(3, 1150922601850411701L);
        r10.g("context", 9).d(4, 8492973015513262780L);
        r10.g("ts", 6).d(5, 8608298462056841978L);
        r10.c();
    }

    private static void z(io.objectbox.f r13) {
        io.objectbox.f.a r14 = r13.c("GlobalPerItemBean");
        r14.e(11, 226403543150635592L).f(23, 1904722323618264371L);
        r14.d(1);
        r14.g("id", 6).d(1, 6511525723461641811L).c(1);
        r14.g("index", 6).d(2, 2621242026369787045L).c(8).e(12, 1857109656455355435L);
        r14.g(CrashHianalyticsData.TIME, 9).d(3, 4207803197743068588L);
        r14.g("perfType", 5).d(4, 1602263040095904438L);
        r14.g("subPT", 5).d(5, 1623332496017210418L);
        r14.g("actT", 5).d(6, 264299886890430113L);
        r14.g("actI", 9).d(7, 3128742612476721639L);
        r14.g("cTime", 5).d(8, 3878848951948717211L);
        r14.g("result", 5).d(9, 361519903318106684L);
        r14.g("size", 5).d(10, 4436396252584764476L);
        r14.g("startW", 9).d(11, 1524760734615817851L);
        r14.g("endW", 9).d(12, 6576312874637696232L);
        r14.g("isMT", 5).d(13, 620273685430456914L);
        r14.g("appRT", 5).d(14, 5894049711317235038L);
        r14.g("foreT", 5).d(15, 1621332217057279992L);
        r14.g("curWST", 5).d(16, 5374646777134527894L);
        r14.g("foreG", 5).d(17, 3093783709205558027L);
        r14.g("firstO", 5).d(18, 820465374585450000L);
        r14.g("netType", 5).d(19, 5175869900399150065L);
        r14.g("isSUF", 5).d(20, 6468441418957948300L);
        r14.g("eCode", 9).d(21, 3791579207396552720L);
        r14.g("uid", 6).d(22, 7616844528254965694L);
        r14.g("queueSize", 6).d(23, 1904722323618264371L);
        r14.c();
    }
}
