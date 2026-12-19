package com.yy.hiyo.bbs.base;

import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import java.util.ArrayList;
import java.util.List;
import net.ihago.bbs.srv.entity.PostSecType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static BbsNoticeDBBean a(ImMessageDBBean r9) {
        List r0 = null;
        if (r9 != null) goto L5;
        return null;
    L5:
        int r5 = 0;
        if (r9.getContentType() != 16) goto L23;
        List<com.yy.hiyo.bbs.base.bean.t> r1 = c(r9);
        if (r.f(r1) == true) goto L23;
        com.yy.hiyo.bbs.base.bean.t r2 = r1.remove(0);
        if (r2 != null) goto L12;
        return null;
    L12:
        BbsNoticeDBBean r3 = new BbsNoticeDBBean();
        r3.x0(r9.getSource());
        r3.G0(1000);
        r3.Y(r2.b());
        r3.H0(r2.h());
        r3.o0(r2.e());
        r3.d0(x0.k(R.string.title_short_follow_session));
        r3.C0(r2.f());
        r3.W(r2.a());
        r3.c0(r2.d());
        r3.F0(r2.g());
        r3.r0(r9.getMsgId() + "");
        if (r.f(r1) == true) goto L21;
        r3.B0(com.yy.base.utils.json.a.o(r1));
        int r10 = r1.size();
        r3.d0(x0.l(R.string.title_short_follow_more_session, new Object[]{Integer.valueOf(r10 + 1)}));
        if (r10 <= 5) goto L17;
        r10 = 5;
    L17:
        ArrayList<Long> r4 = new ArrayList(r10);
        StringBuilder r6 = new StringBuilder();
    L18:
        if (r5 >= r10) goto L20;
        long r7 = r1.get(r5).h();
        r4.add(Long.valueOf(r7));
        r6.append(r7);
        r6.append(",");
        r5 = r5 + 1;
        goto L18
    L20:
        r3.j0(r4);
        r3.k0(r6.toString());
    L21:
        return r3;
    L23:
        if (r9.getContentType() == 17) goto L25;
        BbsNoticeDBBean r8 = BbsNoticeDBBean.b(r9.getContent());
        r8.x0(r9.getSource());
        if (r8.B() != PostSecType.POST_SEC_TYPE_TEXT.getValue()) goto L37;
        TextSectionInfo r11 = (TextSectionInfo) ((com.yy.hiyo.bbs.base.bean.sectioninfo.b) com.yy.base.utils.json.a.l(r8.v(), TextSectionInfo.class));
        r8.e0(r11.getMTxt());
        r8.l0(r11.getMMentionedIndexList());
        r8.m0(r11.getMMentionedList());
        r8.n0(r11.getMMentionedUidList());
    L53:
        if (r8.d() == 1) goto L55;
    L63:
        return r8;
    L55:
        if (r8.I() == 2) goto L59;
        if (r8.I() != 1) goto L63;
    L59:
        if (r8.t() != null) goto L61;
    L62:
        r8.X(0);
        goto L63
    L61:
        if (r8.t().isEmpty() == false) goto L63;
    L37:
        if (r8.B() != PostSecType.POST_SEC_TYPE_IMAGES.getValue()) goto L46;
        r0 = com.yy.base.utils.json.a.i(r8.v(), PostImage.class);     // Catch: Exception -> L40
    L43:
        if (r.f(r0) == true) goto L53;
        String r12 = ((PostImage) r0.get(0)).getMUrl();
    L48:
        r8.e0(r12);
    L40:
        e = move-exception;
        com.yy.base.logger.m.l("BbsNoticeDBBean", "from %s", new Object[]{e});
        goto L43
    L46:
        if (r8.B() != PostSecType.POST_SEC_TYPE_VEDIO.getValue()) goto L50;
        r12 = ((VideoSectionInfo) ((com.yy.hiyo.bbs.base.bean.sectioninfo.b) com.yy.base.utils.json.a.l(r8.v(), VideoSectionInfo.class))).getMSnap();
        goto L48
    L50:
        if (r8.B() != PostSecType.POST_SEC_TYPE_SHARE.getValue()) goto L53;
        r12 = ((KtvSectionInfo) ((com.yy.hiyo.bbs.base.bean.sectioninfo.b) com.yy.base.utils.json.a.l(r8.v(), KtvSectionInfo.class))).getMCoverUrl();
        goto L48
    L25:
        if (p1.E(r9.getContent()) == false) goto L27;
        return null;
    L27:
        BbsNoticeDBBean r13 = new BbsNoticeDBBean();
        JSONObject r14 = com.yy.base.utils.json.a.f(r9.getContent());     // Catch: JSONException -> L30
        r13.d0(r14.optString(RemoteMessageConst.Notification.CONTENT, ""));     // Catch: JSONException -> L30
        r13.o0(r14.optString("nick", ""));     // Catch: JSONException -> L30
        r13.Y(r14.optString("avatar", ""));     // Catch: JSONException -> L30
        r13.F0(System.currentTimeMillis());     // Catch: JSONException -> L30
        r13.y0(false);     // Catch: JSONException -> L30
        r13.h0(2);     // Catch: JSONException -> L30
        r13.i0(r14.optString("jump_url"));     // Catch: JSONException -> L30
        r13.E0(r14.optString("title", ""));     // Catch: JSONException -> L30
        r13.I0(r14.optString(RemoteMessageConst.Notification.URL, ""));     // Catch: JSONException -> L30
        r13.G0(r14.optInt("type", -1));     // Catch: JSONException -> L30
        r13.f0(r14.optString("inviteAvatar"));     // Catch: JSONException -> L30
        r13.g0(r14.optString("inviteFriendData"));     // Catch: JSONException -> L30
    L32:
        return r13;
    L30:
        e = move-exception;
        com.yy.base.logger.m.l("BbsNoticeDBBean", "from %s", new Object[]{e.toString()});
        goto L32
    }

    public static com.yy.hiyo.videorecord.base.a b(VideoSectionInfo r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        com.yy.hiyo.videorecord.base.a r0 = new com.yy.hiyo.videorecord.base.a();
        if (r2.getMHeight() == null) goto L9;
        r0.c = r2.getMHeight().intValue();
    L9:
        if (r2.getMWidth() == null) goto L12;
        r0.b = r2.getMWidth().intValue();
    L12:
        if (r2.getMLength() == null) goto L14;
        r0.d = r2.getMLength().intValue();
    L14:
        r0.a = r2.getMSnap();
        r0.i = r2.getMSnapThumbnail();
        r0.e = r2.getMUrl();
        r0.f = r2.getMMpdUrl();
        r0.d(r2.getMBlurSnap());
        r0.e(r2.getMBlurSnapUrl());
        return r0;
    }

    @Nullable
    private static List<com.yy.hiyo.bbs.base.bean.t> c(ImMessageDBBean r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.getContentType() != 16) goto L22;
        String r4 = r3.getContent();
        if (p1.E(r4) == false) goto L17;
        return null;
    L17:
        com.yy.hiyo.bbs.base.bean.u r5 = (com.yy.hiyo.bbs.base.bean.u) com.yy.base.utils.json.a.j(r4, com.yy.hiyo.bbs.base.bean.u.class);     // Catch: Exception -> L14
        if (r5 == null) goto L20;
        return r5.a();
    L20:
        return null;
    L14:
        e = move-exception;
        com.yy.base.logger.m.e("BBSBaseUtils", e);
        return null;
    L22:
        return null;
    }
}
