package com.yy.hiyo.im.base.data;

import com.yy.appbase.data.ImMessageDBBean;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class f extends g<a, b> {
    ImMessageDBBean e;

    public f() {
    }

    public static f F() {
        return new f();
    }

    public f A(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setMemberCount(r2);
        return this;
    }

    public f A0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setSerial(r2);
        return this;
    }

    public f B(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setMemberLimit(r2);
        return this;
    }

    public f B0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setSessionId(r2);
        return this;
    }

    public f C(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setEmojiType(r2);
        return this;
    }

    public f C0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setSetId(r2);
        return this;
    }

    public f D(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setMsgId(r2);
        return this;
    }

    public f D0(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setSource(r2);
        return this;
    }

    public f E(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setMsgType(r2);
        return this;
    }

    public f E0(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setStatus(r2);
        return this;
    }

    public f F0(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setStrategyType(r2);
        return this;
    }

    public f G(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setNewGuideStrategyType(r2);
        return this;
    }

    public f G0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setTag(r2);
        return this;
    }

    public f H(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setOfficeTxtButton(r2);
        return this;
    }

    public f H0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setToUserHeader(r2);
        return this;
    }

    public f I(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setOfficeTxtTitle(r2);
        return this;
    }

    public f I0(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setToUserId(r2);
        return this;
    }

    public f J(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setOrderCurrencySymbol(r2);
        return this;
    }

    public f J0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setToUserName(r2);
        return this;
    }

    public f K(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setDiamondNum(r2);
        return this;
    }

    public f K0(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setUid(r2);
        return this;
    }

    public f L(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setOrderState(r2);
        return this;
    }

    public f M(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setOrderTime(r2);
        return this;
    }

    public f N(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setPostContent(r2);
        return this;
    }

    public f O(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setPostId(r2);
        return this;
    }

    public f P(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setPostImage(r2);
        return this;
    }

    public f Q(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setPostTime(r2);
        return this;
    }

    public f R(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setPostType(r2);
        return this;
    }

    public f S(boolean r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setRead(r2);
        return this;
    }

    public f T(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setRechargeGpOrderId(r2);
        return this;
    }

    public f U(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setRechargeOrderId(r2);
        return this;
    }

    public f V(double r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setRechargePrice(r2);
        return this;
    }

    public f W(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setAgainstDesc(r2);
        return this;
    }

    public f X(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setAgainstSource(r2);
        return this;
    }

    public f Y(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReportContent(r2);
        return this;
    }

    public f Z(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReportNick(r2);
        return this;
    }

    @Override // com.yy.hiyo.im.base.data.c
    @Nullable
    public ImMessageDBBean a() {
        return this.e;
    }

    public f a0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReportNote(r2);
        return this;
    }

    public f b0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReportPunishment(r2);
        return this;
    }

    public f c0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReportReason(r2);
        return this;
    }

    public f d0(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReportTime(r2);
        return this;
    }

    public f e0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReportTitle(r2);
        return this;
    }

    public f f(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setBindType(r2);
        return this;
    }

    public f f0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserve1(r2);
        return this;
    }

    public ImMessageDBBean g() {
        if (this.e != null) goto L6;
        this.e = new ImMessageDBBean();
    L6:
        return this.e;
    }

    public f g0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserve2(r2);
        return this;
    }

    public f h(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setChannelId(r2);
        return this;
    }

    public f h0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserve3(r2);
        return this;
    }

    public f i(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setChatType(r2);
        return this;
    }

    public f i0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserve4(r2);
        return this;
    }

    public f j(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setClientSendTime(r2);
        return this;
    }

    public f j0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserve5(r2);
        return this;
    }

    public f k(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setContent(r2);
        return this;
    }

    public f k0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserve1(r2);
        return this;
    }

    public f l(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setContentType(r2);
        return this;
    }

    public f l0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserve2(r2);
        return this;
    }

    public f m(Object r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setExtObj(r2);
        return this;
    }

    public f m0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserve3(r2);
        return this;
    }

    public f n(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setExtra(r2);
        return this;
    }

    public f n0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserve5(r2);
        return this;
    }

    public f o(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setFamilyLevel(r2);
        return this;
    }

    public f o0(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserveInt1(r2);
        return this;
    }

    public f p(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setFamilyName(r2);
        return this;
    }

    public f p0(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserveInt2(r2);
        return this;
    }

    public f q(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setFromType(r2);
        return this;
    }

    public f q0(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserveInt3(r2);
        return this;
    }

    public f r(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setGameId(r2);
        return this;
    }

    public f r0(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setReserveInt4(r2);
        return this;
    }

    public f s(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setImageUrl(r2);
        return this;
    }

    public f s0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setRoomHostAvagtar(r2);
        return this;
    }

    public f t(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setInvitationCode(r2);
        return this;
    }

    public f t0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setRoomeId(r2);
        return this;
    }

    public f u(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setInvitedId(r2);
        return this;
    }

    public f u0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setRoomName(r2);
        return this;
    }

    public f v(boolean r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setPostLiked(r2);
        return this;
    }

    public f v0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setRoomPwdToken(r2);
        return this;
    }

    public f w(boolean r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setSameCity(r2);
        return this;
    }

    public f w0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setRoomSource(r2);
        return this;
    }

    public f x(int r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setJumpType(r2);
        return this;
    }

    public f x0(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setSameCityLatLng(r2);
        return this;
    }

    public f y(String r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setJumpUrl(r2);
        return this;
    }

    public f y0(boolean r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setSendByMe(r2);
        return this;
    }

    public f z(Map<String, Integer> r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setLinkMap(r2);
        return this;
    }

    public f z0(long r2) {
        if (this.e != null) goto L5;
        this.e = new ImMessageDBBean();
    L5:
        this.e.setSendTime(r2);
        return this;
    }
}
