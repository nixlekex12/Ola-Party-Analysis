package com.yy.appbase.data.oas;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.relation.ToOne;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class OfficialAccountsMsgDb {
    transient BoxStore __boxStore;

    @Id
    public long id;
    String imgUrl;
    String jumpUrl;

    @Index
    String msgId;
    int msgStyle;
    ToOne<OfficialAccountsDb> oaDb;
    String ownerId;
    String param;
    String payload;
    int saType;
    String text;
    long ts;

    public OfficialAccountsMsgDb() {
        this.oaDb = new ToOne(this, OfficialAccountsMsgDb_.oaDb);
    }

    public static OfficialAccountsMsgDb a(JSONObject r2, OfficialAccountsDb r3) {
        OfficialAccountsMsgDb r0 = new OfficialAccountsMsgDb();
        r0.msgId = r2.optString("msgid");
        r0.text = r2.optString("text");
        r0.imgUrl = r2.optString("img_url");
        r0.jumpUrl = r2.optString("jump_url");
        r0.msgStyle = r2.optInt("msg_style");
        r0.payload = r2.optString("payload");
        r0.param = r2.optString(RemoteMessageConst.MessageBody.PARAM);
        r0.ownerId = r3.ownerId;
        r0.saType = r3.saType;
        r0.ts = r3.ts;
        return r0;
    }

    public String b() {
        return this.jumpUrl;
    }

    public String c() {
        return this.msgId;
    }

    public int d() {
        return this.msgStyle;
    }

    public String e() {
        return this.ownerId;
    }

    public String f() {
        return this.param;
    }

    public String g() {
        return this.payload;
    }

    public int h() {
        return this.saType;
    }

    public String i() {
        return this.text;
    }

    public long j() {
        return this.ts;
    }
}
