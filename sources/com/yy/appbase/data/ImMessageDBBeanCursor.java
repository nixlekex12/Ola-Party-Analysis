package com.yy.appbase.data;

import com.yy.appbase.db.ListIntegerConverter;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.ToOne;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class ImMessageDBBeanCursor extends Cursor<ImMessageDBBean> {
    private static final int A = 0;
    private static final int A0 = 0;
    private static final int B = 0;
    private static final int B0 = 0;
    private static final int C = 0;
    private static final int C0 = 0;
    private static final int D = 0;
    private static final int D0 = 0;
    private static final int E = 0;
    private static final int E0 = 0;
    private static final int F = 0;
    private static final int F0 = 0;
    private static final int G = 0;
    private static final int G0 = 0;
    private static final int H = 0;
    private static final int H0 = 0;
    private static final int I = 0;
    private static final int I0 = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final int f874J = 0;
    private static final int J0 = 0;
    private static final int K = 0;
    private static final int K0 = 0;
    private static final int L = 0;
    private static final int L0 = 0;
    private static final int M = 0;
    private static final int M0 = 0;
    private static final int N = 0;
    private static final int N0 = 0;
    private static final int O = 0;
    private static final int O0 = 0;
    private static final int P = 0;
    private static final int P0 = 0;
    private static final int Q = 0;
    private static final int Q0 = 0;
    private static final int R = 0;
    private static final int R0 = 0;
    private static final int S = 0;
    private static final int S0 = 0;
    private static final int T = 0;
    private static final int T0 = 0;
    private static final int U = 0;
    private static final int U0 = 0;
    private static final int V = 0;
    private static final int V0 = 0;
    private static final int W = 0;
    private static final int W0 = 0;
    private static final int X = 0;
    private static final int X0 = 0;
    private static final int Y = 0;
    private static final int Y0 = 0;
    private static final int Z = 0;
    private static final int Z0 = 0;
    private static final int a0 = 0;
    private static final int a1 = 0;
    private static final int b0 = 0;
    private static final int b1 = 0;
    private static final int c0 = 0;
    private static final int d0 = 0;
    private static final int e0 = 0;
    private static final int f0 = 0;
    private static final int g0 = 0;
    private static final int h0 = 0;
    private static final int i0 = 0;
    private static final int j0 = 0;
    private static final int k0 = 0;
    private static final int l0 = 0;
    private static final ImMessageDBBean_.a m = null;
    private static final int m0 = 0;
    private static final int n = 0;
    private static final int n0 = 0;
    private static final int o = 0;
    private static final int o0 = 0;
    private static final int p = 0;
    private static final int p0 = 0;
    private static final int q = 0;
    private static final int q0 = 0;
    private static final int r = 0;
    private static final int r0 = 0;
    private static final int s = 0;
    private static final int s0 = 0;
    private static final int t = 0;
    private static final int t0 = 0;
    private static final int u = 0;
    private static final int u0 = 0;
    private static final int v = 0;
    private static final int v0 = 0;
    private static final int w = 0;
    private static final int w0 = 0;
    private static final int x = 0;
    private static final int x0 = 0;
    private static final int y = 0;
    private static final int y0 = 0;
    private static final int z = 0;
    private static final int z0 = 0;
    private final MapIntegerConverter k;
    private final ListIntegerConverter l;

    @Internal
    static final class a implements io.objectbox.internal.b<ImMessageDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<ImMessageDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new ImMessageDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        m = ImMessageDBBean_.__ID_GETTER;
        n = ImMessageDBBean_.uid.id;
        o = ImMessageDBBean_.content.id;
        p = ImMessageDBBean_.msgId.id;
        q = ImMessageDBBean_.isSendByMe.id;
        r = ImMessageDBBean_.sendTime.id;
        s = ImMessageDBBean_.clientSendTime.id;
        t = ImMessageDBBean_.isRead.id;
        u = ImMessageDBBean_.status.id;
        v = ImMessageDBBean_.fakeType.id;
        w = ImMessageDBBean_.msgType.id;
        x = ImMessageDBBean_.msgInnertype.id;
        y = ImMessageDBBean_.pushid.id;
        z = ImMessageDBBean_.contentType.id;
        A = ImMessageDBBean_.violatingMsg.id;
        B = ImMessageDBBean_.extra.id;
        C = ImMessageDBBean_.tag.id;
        D = ImMessageDBBean_.reserve1.id;
        E = ImMessageDBBean_.reserve2.id;
        F = ImMessageDBBean_.reserve3.id;
        G = ImMessageDBBean_.reserve4.id;
        H = ImMessageDBBean_.reserve5.id;
        I = ImMessageDBBean_.reserveInt1.id;
        f874J = ImMessageDBBean_.reserveInt2.id;
        K = ImMessageDBBean_.reserveInt3.id;
        L = ImMessageDBBean_.reserveInt4.id;
        M = ImMessageDBBean_.reserveInt5.id;
        N = ImMessageDBBean_.fromType.id;
        O = ImMessageDBBean_.chatType.id;
        P = ImMessageDBBean_.sessionId.id;
        Q = ImMessageDBBean_.fromDiscoveryPage.id;
        R = ImMessageDBBean_.toUserId.id;
        S = ImMessageDBBean_.toUserName.id;
        T = ImMessageDBBean_.toUserHeader.id;
        U = ImMessageDBBean_.imageUrl.id;
        V = ImMessageDBBean_.jumpUrl.id;
        W = ImMessageDBBean_.reportTitle.id;
        X = ImMessageDBBean_.reportContent.id;
        Y = ImMessageDBBean_.reportNick.id;
        Z = ImMessageDBBean_.reportReason.id;
        a0 = ImMessageDBBean_.reportTime.id;
        b0 = ImMessageDBBean_.reportPunishment.id;
        c0 = ImMessageDBBean_.reportNote.id;
        d0 = ImMessageDBBean_.againstSource.id;
        e0 = ImMessageDBBean_.againstDesc.id;
        f0 = ImMessageDBBean_.roomeId.id;
        g0 = ImMessageDBBean_.roomName.id;
        h0 = ImMessageDBBean_.roomHostAvagtar.id;
        i0 = ImMessageDBBean_.roomPwdToken.id;
        j0 = ImMessageDBBean_.invitationCode.id;
        k0 = ImMessageDBBean_.roomSource.id;
        l0 = ImMessageDBBean_.isSameCity.id;
        m0 = ImMessageDBBean_.sameCityLatLng.id;
        n0 = ImMessageDBBean_.strategyType.id;
        o0 = ImMessageDBBean_.newGuideStrategyType.id;
        p0 = ImMessageDBBean_.postId.id;
        q0 = ImMessageDBBean_.postType.id;
        r0 = ImMessageDBBean_.postTime.id;
        s0 = ImMessageDBBean_.postImage.id;
        t0 = ImMessageDBBean_.postContent.id;
        u0 = ImMessageDBBean_.postCreatorAvatar.id;
        v0 = ImMessageDBBean_.postImgCount.id;
        w0 = ImMessageDBBean_.postLiked.id;
        x0 = ImMessageDBBean_.setId.id;
        y0 = ImMessageDBBean_.bindType.id;
        z0 = ImMessageDBBean_.emojiType.id;
        A0 = ImMessageDBBean_.source.id;
        B0 = ImMessageDBBean_.ttl.id;
        C0 = ImMessageDBBean_.gpOrderId.id;
        D0 = ImMessageDBBean_.orderId.id;
        E0 = ImMessageDBBean_.channelId.id;
        F0 = ImMessageDBBean_.gameId.id;
        G0 = ImMessageDBBean_.fromGameWinCount.id;
        H0 = ImMessageDBBean_.targetGameWinCount.id;
        I0 = ImMessageDBBean_.gameState.id;
        J0 = ImMessageDBBean_.jumpType.id;
        K0 = ImMessageDBBean_.serial.id;
        L0 = ImMessageDBBean_.uuid.id;
        M0 = ImMessageDBBean_.memberCount.id;
        N0 = ImMessageDBBean_.memberLimit.id;
        O0 = ImMessageDBBean_.familyName.id;
        P0 = ImMessageDBBean_.familyLevel.id;
        Q0 = ImMessageDBBean_.invitedId.id;
        R0 = ImMessageDBBean_.linkMap.id;
        S0 = ImMessageDBBean_.tags.id;
        T0 = ImMessageDBBean_.revokeType.id;
        U0 = ImMessageDBBean_.srcCurrencySymbol.id;
        V0 = ImMessageDBBean_.orderTime.id;
        W0 = ImMessageDBBean_.diamondNum.id;
        X0 = ImMessageDBBean_.orderState.id;
        Y0 = ImMessageDBBean_.price.id;
        Z0 = ImMessageDBBean_.officeTxtTitle.id;
        a1 = ImMessageDBBean_.officeTxtButton.id;
        b1 = ImMessageDBBean_.imSessionId.id;
    }

    public ImMessageDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, ImMessageDBBean_.__INSTANCE, r10);
        this.k = new MapIntegerConverter();
        this.l = new ListIntegerConverter();
    }

    private void w(ImMessageDBBean r2) {
        r2.__boxStore = this.d;
    }

    public long B(ImMessageDBBean r3) {
        return m.b(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public long C(ImMessageDBBean r100) {
        ToOne<ImSessionDBBean> r2 = r100.imSession;
        if (r2 != null) goto L5;
    L12:
        String r10 = r100.content;
        if (r10 == null) goto L15;
        int r9 = o;
    L16:
        String r12 = r100.violatingMsg;
        if (r12 == null) goto L19;
        int r11 = A;
    L20:
        String r14 = r100.extra;
        if (r14 == null) goto L23;
        int r13 = B;
    L24:
        String r3 = r100.tag;
        if (r3 == null) goto L27;
        int r15 = C;
    L28:
        Cursor.collect400000(this.b, 0, 1, r9, r10, r11, r12, r13, r14, r15, r3);
        String r4 = r100.reserve1;
        if (r4 == null) goto L31;
        int r21 = D;
    L32:
        String r5 = r100.reserve2;
        if (r5 == null) goto L35;
        int r23 = E;
    L36:
        String r6 = r100.reserve3;
        if (r6 == null) goto L39;
        int r25 = F;
    L40:
        String r7 = r100.reserve4;
        if (r7 == null) goto L43;
        int r27 = G;
    L44:
        Cursor.collect400000(this.b, 0, 0, r21, r4, r23, r5, r25, r6, r27, r7);
        String r8 = r100.reserve5;
        if (r8 == null) goto L47;
        int r33 = H;
    L48:
        String r16 = r100.sessionId;
        if (r16 == null) goto L51;
        int r35 = P;
    L52:
        String r17 = r100.toUserName;
        if (r17 == null) goto L55;
        int r37 = S;
    L56:
        String r18 = r100.toUserHeader;
        if (r18 == null) goto L59;
        int r39 = T;
    L60:
        Cursor.collect400000(this.b, 0, 0, r33, r8, r35, r16, r37, r17, r39, r18);
        String r19 = r100.imageUrl;
        if (r19 == null) goto L63;
        int r110 = U;
    L64:
        String r20 = r100.jumpUrl;
        if (r20 == null) goto L67;
        int r111 = V;
    L68:
        String r22 = r100.reportTitle;
        if (r22 == null) goto L71;
        int r112 = W;
    L72:
        String r24 = r100.reportContent;
        if (r24 == null) goto L75;
        int r26 = X;
    L76:
        Cursor.collect400000(this.b, 0, 0, r110, r19, r111, r20, r112, r22, r26, r24);
        String r28 = r100.reportNick;
        if (r28 == null) goto L79;
        int r29 = Y;
    L80:
        String r30 = r100.reportReason;
        if (r30 == null) goto L83;
        int r210 = Z;
    L84:
        String r31 = r100.reportPunishment;
        if (r31 == null) goto L87;
        int r32 = b0;
    L88:
        String r34 = r100.reportNote;
        if (r34 == null) goto L91;
        int r36 = c0;
    L92:
        Cursor.collect400000(this.b, 0, 0, r29, r28, r210, r30, r32, r31, r36, r34);
        String r113 = r100.againstSource;
        if (r113 == null) goto L95;
        int r114 = d0;
    L96:
        String r38 = r100.againstDesc;
        if (r38 == null) goto L99;
        int r115 = e0;
    L100:
        String r40 = r100.roomeId;
        if (r40 == null) goto L103;
        int r116 = f0;
    L104:
        String r41 = r100.roomName;
        if (r41 == null) goto L107;
        int r211 = g0;
    L108:
        Cursor.collect400000(this.b, 0, 0, r114, r113, r115, r38, r116, r40, r211, r41);
        String r42 = r100.roomHostAvagtar;
        if (r42 == null) goto L111;
        int r212 = h0;
    L112:
        String r43 = r100.roomPwdToken;
        if (r43 == null) goto L115;
        int r213 = i0;
    L116:
        String r44 = r100.invitationCode;
        if (r44 == null) goto L119;
        int r310 = j0;
    L120:
        String r311 = r100.getRoomSource();
        if (r311 == null) goto L123;
        int r312 = k0;
    L124:
        Cursor.collect400000(this.b, 0, 0, r212, r42, r213, r43, r310, r44, r312, r311);
        String r117 = r100.sameCityLatLng;
        if (r117 == null) goto L127;
        int r118 = m0;
    L128:
        String r45 = r100.postId;
        if (r45 == null) goto L131;
        int r119 = p0;
    L132:
        String r46 = r100.postImage;
        if (r46 == null) goto L135;
        int r120 = s0;
    L136:
        String r47 = r100.postContent;
        if (r47 == null) goto L139;
        int r121 = t0;
    L140:
        Cursor.collect400000(this.b, 0, 0, r118, r117, r119, r45, r120, r46, r121, r47);
        String r48 = r100.postCreatorAvatar;
        if (r48 == null) goto L143;
        int r214 = u0;
    L144:
        String r49 = r100.setId;
        if (r49 == null) goto L147;
        int r215 = x0;
    L148:
        String r313 = r100.getGpOrderId();
        if (r313 == null) goto L151;
        int r216 = C0;
    L152:
        String r314 = r100.getOrderId();
        if (r314 == null) goto L155;
        int r315 = D0;
    L156:
        Cursor.collect400000(this.b, 0, 0, r214, r48, r215, r49, r216, r313, r315, r314);
        String r122 = r100.getChannelId();
        if (r122 == null) goto L159;
        int r123 = E0;
    L160:
        String r124 = r100.getGameId();
        if (r124 == null) goto L163;
        int r125 = F0;
    L164:
        String r126 = r100.getSerial();
        if (r126 == null) goto L167;
        int r127 = K0;
    L168:
        String r128 = r100.getUuid();
        if (r128 == null) goto L171;
        int r129 = L0;
    L172:
        Cursor.collect400000(this.b, 0, 0, r123, r122, r125, r124, r127, r126, r129, r128);
        String r217 = r100.getFamilyName();
        if (r217 == null) goto L175;
        int r218 = O0;
    L176:
        String r219 = r100.getInvitedId();
        if (r219 == null) goto L179;
        int r220 = Q0;
    L180:
        Map<String, Integer> r50 = r100.getLinkMap();
        if (r50 == null) goto L183;
        int r221 = R0;
    L184:
        List<Integer> r51 = r100.getTags();
        if (r51 == null) goto L187;
        int r316 = S0;
    L188:
        long r52 = this.b;
        if (r221 == 0) goto L191;
        String r317 = this.k.convertToDatabaseValue2(r50);
    L192:
        if (r316 == 0) goto L194;
        String r318 = this.l.convertToDatabaseValue2(r51);
    L195:
        Cursor.collect400000(r52, 0, 0, r218, r217, r220, r219, r221, r317, r316, r318);
        String r319 = r100.getSrcCurrencySymbol();
        if (r319 == null) goto L198;
        int r320 = U0;
    L199:
        String r410 = r100.getOfficeTxtTitle();
        if (r410 == null) goto L202;
        int r411 = Z0;
    L203:
        String r412 = r100.getOfficeTxtButton();
        if (r412 == null) goto L206;
        int r413 = a1;
    L207:
        Cursor.collect313311(this.b, 0, 0, r320, r319, r411, r410, r413, r412, 0, null, n, r100.uid, p, r100.msgId, r, r100.sendTime, u, r100.status, v, r100.fakeType, w, r100.msgType, 0, 0.0f, Y0, r100.getPrice());
        Cursor.collect313311(this.b, 0, 0, 0, null, 0, null, 0, null, 0, null, s, r100.clientSendTime, x, r100.msgInnertype, y, r100.pushid, z, r100.contentType, I, r100.reserveInt1, f874J, r100.reserveInt2, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.b, 0, 0, 0, null, 0, null, 0, null, 0, null, R, r100.toUserId, a0, r100.reportTime, r0, r100.postTime, K, r100.reserveInt3, L, r100.reserveInt4, M, r100.reserveInt5, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.b, 0, 0, 0, null, 0, null, 0, null, 0, null, M0, r100.getMemberCount(), N0, r100.getMemberLimit(), V0, r100.getOrderTime(), N, r100.fromType, O, r100.chatType, n0, r100.strategyType, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.b, 0, 0, 0, null, 0, null, 0, null, 0, null, W0, r100.getDiamondNum(), b1, r100.imSession.getTargetId(), o0, r100.newGuideStrategyType, q0, r100.postType, v0, r100.postImgCount, y0, r100.bindType, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.b, 0, 0, 0, null, 0, null, 0, null, 0, null, z0, r100.emojiType, A0, r100.source, B0, r100.getTtl(), G0, r100.getFromGameWinCount(), H0, r100.getTargetGameWinCount(), I0, r100.getGameState(), 0, 0.0f, 0, 0.0d);
        long r53 = this.b;
        int r130 = J0;
        long r131 = r100.getJumpType();
        int r132 = P0;
        long r133 = r100.getFamilyLevel();
        int r222 = T0;
        long r134 = r100.getRevokeType();
        int r223 = X0;
        int r224 = r100.getOrderState();
        int r225 = q;
        boolean r135 = r100.isSendByMe;
        Cursor.collect313311(r53, 0, 0, 0, null, 0, null, 0, null, 0, null, r130, r131, r132, r133, r222, r134, r223, r224, r225, r135 ? 1 : 0, t, r100.isRead ? 1 : 0, 0, 0.0f, 0, 0.0d);
        long r54 = this.b;
        long r55 = r100.id;
        int r414 = Q;
        if (r100.fromDiscoveryPage == false) goto L210;
        long r415 = 1;
    L211:
        int r416 = l0;
        if (r100.isSameCity == false) goto L214;
        long r417 = 1;
    L215:
        int r418 = w0;
        if (r100.postLiked == false) goto L218;
        long r56 = 1;
    L219:
        long r57 = Cursor.collect004000(r54, r55, 2, r414, r415, r416, r417, r418, r56, 0, 0);
        r100.id = r57;
        w(r100);
        return r57;
    L218:
        r56 = 0;
        goto L219
    L214:
        r417 = 0;
        goto L215
    L210:
        r415 = 0;
        goto L211
    L206:
        r413 = 0;
        goto L207
    L202:
        r411 = 0;
        goto L203
    L198:
        r320 = 0;
        goto L199
    L194:
        r318 = null;
        goto L195
    L191:
        r317 = null;
        goto L192
    L187:
        r316 = 0;
        goto L188
    L183:
        r221 = 0;
        goto L184
    L179:
        r220 = 0;
        goto L180
    L175:
        r218 = 0;
        goto L176
    L171:
        r129 = 0;
        goto L172
    L167:
        r127 = 0;
        goto L168
    L163:
        r125 = 0;
        goto L164
    L159:
        r123 = 0;
        goto L160
    L155:
        r315 = 0;
        goto L156
    L151:
        r216 = 0;
        goto L152
    L147:
        r215 = 0;
        goto L148
    L143:
        r214 = 0;
        goto L144
    L139:
        r121 = 0;
        goto L140
    L135:
        r120 = 0;
        goto L136
    L131:
        r119 = 0;
        goto L132
    L127:
        r118 = 0;
        goto L128
    L123:
        r312 = 0;
        goto L124
    L119:
        r310 = 0;
        goto L120
    L115:
        r213 = 0;
        goto L116
    L111:
        r212 = 0;
        goto L112
    L107:
        r211 = 0;
        goto L108
    L103:
        r116 = 0;
        goto L104
    L99:
        r115 = 0;
        goto L100
    L95:
        r114 = 0;
        goto L96
    L91:
        r36 = 0;
        goto L92
    L87:
        r32 = 0;
        goto L88
    L83:
        r210 = 0;
        goto L84
    L79:
        r29 = 0;
        goto L80
    L75:
        r26 = 0;
        goto L76
    L71:
        r112 = 0;
        goto L72
    L67:
        r111 = 0;
        goto L68
    L63:
        r110 = 0;
        goto L64
    L59:
        r39 = 0;
        goto L60
    L55:
        r37 = 0;
        goto L56
    L51:
        r35 = 0;
        goto L52
    L47:
        r33 = 0;
        goto L48
    L43:
        r27 = 0;
        goto L44
    L39:
        r25 = 0;
        goto L40
    L35:
        r23 = 0;
        goto L36
    L31:
        r21 = 0;
        goto L32
    L27:
        r15 = 0;
        goto L28
    L23:
        r13 = 0;
        goto L24
    L19:
        r11 = 0;
        goto L20
    L15:
        r9 = 0;
        goto L16
    L5:
        if (r2.internalRequiresPutTarget() == false) goto L12;
        Cursor<TARGET> r58 = k(ImSessionDBBean.class);
        r2.internalPutTarget(r58);     // Catch: Throwable -> L9
        r58.close();
    L9:
        th = move-exception;
        r58.close();
        throw th;
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(ImMessageDBBean r3) {
        return B(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(ImMessageDBBean r3) {
        return C(r3);
    }
}
