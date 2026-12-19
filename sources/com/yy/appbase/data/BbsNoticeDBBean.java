package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.p1;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import net.ihago.bbs.srv.entity.PostSecType;
import net.ihago.bbs.srv.entity.SourceType;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class BbsNoticeDBBean implements b, d {
    int age;
    int atType;
    String avatar;
    String channelid;
    String channelname;
    int channelop;
    String city;
    String content;
    long currentMills;

    @Id
    public long id;
    String info;
    String inviteAvatar;
    String inviteFriendData;
    boolean isReaded;
    int jumpType;
    String jumpUrl;

    @Transient
    ArrayList<Long> likeUserUidList;
    String likeUserUidStr;

    @Transient
    ArrayList<Integer> mentionedIndexList;

    @Transient
    ArrayList<String> mentionedNickList;

    @Transient
    ArrayList<Long> mentionedUidList;
    String nick;
    String pcontent;
    String pextend;

    @Index
    String postId;
    int postType;
    String ppostId;
    int ppostsource;
    int pposttype;
    int ptype;
    int pushSource;
    int reserveInt;
    long reserveLong;
    String reserveStr;
    int sex;
    int showLines;
    String title;
    long ts;
    int type;
    int typeId;
    long uid;
    String url;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BbsNoticeType {
    }

    public BbsNoticeDBBean() {
        this.showLines = 3;
        this.currentMills = System.currentTimeMillis();
    }

    public static BbsNoticeDBBean a(BbsNoticeDBBean r3) {
        BbsNoticeDBBean r0 = new BbsNoticeDBBean();
        r0.t0(r3.ppostId);
        r0.r0(r3.postId);
        r0.s0(r3.postType);
        r0.v0(r3.pposttype);
        r0.G0(r3.type);
        r0.H0(r3.uid);
        r0.C0(r3.sex);
        r0.o0(r3.nick);
        r0.Y(r3.avatar);
        r0.d0(r3.content);
        r0.F0(r3.ts);
        r0.w0(r3.ptype);
        r0.p0(r3.pcontent);
        r0.q0(r3.pextend);
        r0.y0(r3.isReaded);
        r0.e0(r3.info);
        r0.h0(r3.jumpType);
        r0.B0(r3.reserveStr);
        r0.z0(r3.reserveInt);
        r0.A0(r3.reserveLong);
        r0.u0(r3.ppostsource);
        r0.Z(r3.channelid);
        r0.a0(r3.channelname);
        r0.b0(r3.channelop);
        r0.i0(r3.jumpUrl);
        r0.D0(r3.showLines);
        return r0;
    }

    public static BbsNoticeDBBean b(String r11) {
        if (p1.E(r11) == false) goto L6;
        return null;
    L6:
        BbsNoticeDBBean r2 = new BbsNoticeDBBean();
        JSONObject r12 = com.yy.base.utils.json.a.f(r11);     // Catch: JSONException -> L20
        r2.ppostId = r12.optString("ppostid", "");     // Catch: JSONException -> L20
        r2.postId = r12.optString("postid", "");     // Catch: JSONException -> L20
        r2.postType = r12.optInt("posttype");     // Catch: JSONException -> L20
        r2.pposttype = r12.optInt("pposttype");     // Catch: JSONException -> L20
        r2.type = r12.optInt("type");     // Catch: JSONException -> L20
        r2.uid = r12.optLong("uid");     // Catch: JSONException -> L20
        r2.sex = r12.optInt("sex");     // Catch: JSONException -> L20
        r2.content = r12.optString(RemoteMessageConst.Notification.CONTENT, "");     // Catch: JSONException -> L20
        r2.atType = r12.optInt("at_type", 0);     // Catch: JSONException -> L20
        r2.nick = r12.optString("nick", "");     // Catch: JSONException -> L20
        r2.avatar = r12.optString("avatar", "");     // Catch: JSONException -> L20
        r2.ts = r12.optLong("ts");     // Catch: JSONException -> L20
        r2.ptype = r12.optInt("ptype");     // Catch: JSONException -> L20
        r2.pcontent = r12.optString("pcontent", "");     // Catch: JSONException -> L20
        r2.pextend = r12.optString("pextend", "");     // Catch: JSONException -> L20
        r2.isReaded = false;     // Catch: JSONException -> L20
        r2.jumpType = 0;     // Catch: JSONException -> L20
        r2.info = r12.optString("info", "");     // Catch: JSONException -> L20
        r2.uid = r12.optLong("uid");     // Catch: JSONException -> L20
        r2.ppostsource = r12.optInt("ppostsource");     // Catch: JSONException -> L20
        r2.channelid = r12.optString("channelid");     // Catch: JSONException -> L20
        r2.channelname = r12.optString("channelname");     // Catch: JSONException -> L20
        r2.channelop = r12.optInt("channelop");     // Catch: JSONException -> L20
        r2.jumpUrl = r12.optString("jump_url");     // Catch: JSONException -> L20
        JSONArray r1 = r12.optJSONArray("users");     // Catch: JSONException -> L20
        r2.age = com.yy.base.utils.m.e(r12.optString("birthday"));     // Catch: JSONException -> L20
        if (r1 == null) goto L18;
        StringBuilder r4 = new StringBuilder();     // Catch: JSONException -> L20
        ArrayList<Long> r5 = new ArrayList();     // Catch: JSONException -> L20
        int r6 = r1.length();     // Catch: JSONException -> L20
        int r7 = 0;
    L10:
        if (r7 >= r6) goto L17;
        JSONObject r8 = r1.optJSONObject(r7);     // Catch: JSONException -> L20
        if (r8 == null) goto L16;
        if (r8.has("uid") == false) goto L16;
        r5.add(Long.valueOf(r8.optLong("uid")));     // Catch: JSONException -> L20
        r4.append(r8.optLong("uid"));     // Catch: JSONException -> L20
        r4.append(",");     // Catch: JSONException -> L20
    L16:
        r7 = r7 + 1;     // Catch: JSONException -> L20
        goto L10
    L17:
        r2.k0(r4.toString());     // Catch: JSONException -> L20
        r2.j0(r5);     // Catch: JSONException -> L20
    L18:
        r2.typeId = r12.optInt("id", 0);     // Catch: JSONException -> L20
        r2.showLines = r12.optInt("show_lines", 3);     // Catch: JSONException -> L20
    L22:
        return r2;
    L20:
        e = move-exception;
        com.yy.base.logger.m.l("BbsNoticeDBBean", "from %s", new Object[]{e.toString()});
        goto L22
    }

    public int A() {
        return this.pposttype;
    }

    public void A0(long r1) {
        this.reserveLong = r1;
    }

    public int B() {
        return this.ptype;
    }

    public void B0(String r1) {
        this.reserveStr = r1;
    }

    public int C() {
        return this.pushSource;
    }

    public void C0(int r1) {
        this.sex = r1;
    }

    public String D() {
        return this.reserveStr;
    }

    public void D0(int r1) {
        this.showLines = r1;
    }

    public int E() {
        return this.sex;
    }

    public void E0(String r1) {
        this.title = r1;
    }

    public int F() {
        return this.showLines;
    }

    public void F0(long r1) {
        this.ts = r1;
    }

    public String G() {
        return this.title;
    }

    public void G0(int r1) {
        this.type = r1;
    }

    public long H() {
        return this.ts;
    }

    public void H0(long r1) {
        this.uid = r1;
    }

    public int I() {
        return this.type;
    }

    public void I0(String r1) {
        this.url = r1;
    }

    public int J() {
        return this.typeId;
    }

    public long K() {
        return this.uid;
    }

    public boolean L() {
        if (this.ptype != PostSecType.POST_SEC_TYPE_IMAGES.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean M() {
        if (this.type != 10) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean N() {
        if (this.type == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean O() {
        if (this.type != 1000) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean P() {
        if (this.type != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean Q() {
        if (this.type != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean R() {
        return this.isReaded;
    }

    public boolean S() {
        int r0 = this.type;
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    public boolean T() {
        if (this.ptype != PostSecType.POST_SEC_TYPE_TEXT.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean U() {
        if (this.ptype != PostSecType.POST_SEC_TYPE_VEDIO.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean V() {
        if (this.ptype != PostSecType.POST_SEC_TYPE_VOICE.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public void W(int r1) {
        this.age = r1;
    }

    public void X(int r1) {
        this.atType = r1;
    }

    public void Y(String r1) {
        this.avatar = r1;
    }

    public void Z(String r1) {
        this.channelid = r1;
    }

    public void a0(String r1) {
        this.channelname = r1;
    }

    public void b0(int r1) {
        this.channelop = r1;
    }

    public int c() {
        return this.age;
    }

    public void c0(String r1) {
        this.city = r1;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public int d() {
        return this.atType;
    }

    public void d0(String r1) {
        this.content = r1;
    }

    public String e() {
        return this.avatar;
    }

    public void e0(String r1) {
        this.info = r1;
    }

    public String f() {
        return this.channelid;
    }

    public void f0(String r1) {
        this.inviteAvatar = r1;
    }

    public String g() {
        return this.channelname;
    }

    public void g0(String r1) {
        this.inviteFriendData = r1;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        if (P() == true) goto L14;
        if (this.ppostsource == SourceType.GroupSpace.getValue()) goto L14;
        if (p1.G(this.postId) == false) goto L12;
        return this.postId;
    L12:
        return Long.valueOf(this.ts);
    L14:
        return this.postId + this.ts;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    @Override // com.yy.appbase.data.d
    public long getTime() {
        return this.ts;
    }

    public int h() {
        return this.channelop;
    }

    public void h0(int r1) {
        this.jumpType = r1;
    }

    public String i() {
        return this.city;
    }

    public void i0(String r1) {
        this.jumpUrl = r1;
    }

    public String j() {
        return this.content;
    }

    public void j0(ArrayList<Long> r1) {
        this.likeUserUidList = r1;
    }

    public String k() {
        return this.info;
    }

    public void k0(String r1) {
        this.likeUserUidStr = r1;
    }

    public String l() {
        return this.inviteAvatar;
    }

    public void l0(ArrayList<Integer> r1) {
        this.mentionedIndexList = r1;
    }

    public String m() {
        return this.inviteFriendData;
    }

    public void m0(ArrayList<String> r1) {
        this.mentionedNickList = r1;
    }

    public int n() {
        return this.jumpType;
    }

    public void n0(ArrayList<Long> r1) {
        this.mentionedUidList = r1;
    }

    public String o() {
        return this.jumpUrl;
    }

    public void o0(String r1) {
        this.nick = r1;
    }

    public ArrayList<Long> p() {
        return this.likeUserUidList;
    }

    public void p0(String r1) {
        this.pcontent = r1;
    }

    public String q() {
        return this.likeUserUidStr;
    }

    public void q0(String r1) {
        this.pextend = r1;
    }

    public ArrayList<Integer> r() {
        return this.mentionedIndexList;
    }

    public void r0(String r1) {
        this.postId = r1;
    }

    public ArrayList<String> s() {
        return this.mentionedNickList;
    }

    public void s0(int r1) {
        this.postType = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public ArrayList<Long> t() {
        return this.mentionedUidList;
    }

    public void t0(String r1) {
        this.ppostId = r1;
    }

    public String u() {
        return this.nick;
    }

    public void u0(int r1) {
        this.ppostsource = r1;
    }

    public String v() {
        return this.pcontent;
    }

    public void v0(int r1) {
        this.pposttype = r1;
    }

    public String w() {
        return this.postId;
    }

    public void w0(int r1) {
        this.ptype = r1;
    }

    public int x() {
        return this.postType;
    }

    public void x0(int r1) {
        this.pushSource = r1;
    }

    public String y() {
        return this.ppostId;
    }

    public void y0(boolean r1) {
        this.isReaded = r1;
    }

    public int z() {
        return this.ppostsource;
    }

    public void z0(int r1) {
        this.reserveInt = r1;
    }
}
