package com.yy.appbase.data.oas;

import com.yy.appbase.data.a;
import com.yy.appbase.data.b;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Backlink;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.relation.ToMany;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class OfficialAccountsDb implements b {
    transient BoxStore __boxStore;
    String avatar;

    @Id
    long id;
    int jumpType;

    @Backlink
    ToMany<OfficialAccountsMsgDb> msgs;
    String ownerId;
    int saType;

    @Index
    String said;
    long ts;

    public OfficialAccountsDb() {
        this.msgs = new ToMany(this, OfficialAccountsDb_.msgs);
    }

    public static OfficialAccountsDb a(JSONObject r5) {
        OfficialAccountsDb r0 = new OfficialAccountsDb();
        r0.said = r5.optString("said");
        r0.saType = r5.optInt("satype");
        r0.ownerId = r5.optString("ownerid");
        r0.jumpType = r5.optInt("jump_type");
        r0.ts = r5.optLong("ts");
        r0.avatar = r5.optString("avatar");
        JSONArray r6 = r5.optJSONArray("msgs");
        if (r6 == null) goto L10;
        int r1 = r6.length();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L10;
        JSONObject r3 = r6.optJSONObject(r2);
        if (r3 == null) goto L9;
        OfficialAccountsMsgDb r4 = OfficialAccountsMsgDb.a(r3, r0);
        r0.msgs.add(r4);
    L9:
        r2 = r2 + 1;
    L10:
        return r0;
    }

    public String b() {
        return this.avatar;
    }

    public int c() {
        return this.jumpType;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public ToMany<OfficialAccountsMsgDb> d() {
        return this.msgs;
    }

    public String e() {
        return this.ownerId;
    }

    public int f() {
        return this.saType;
    }

    public String g() {
        return this.said;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return this.said;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public List<OfficialAccountsMsgDb> h() {
        return this.msgs;
    }

    public void i(OfficialAccountsDb r9) {
        int r0 = r9.saType;
        int r1 = this.saType;
        if (r0 == r1) goto L6;
        m.d("OfficialAccountsDb", "同一个 said: %s, saType 可以不一样？ old saType: %d, db.saType: %d", new Object[]{this.said, Integer.valueOf(r1), Integer.valueOf(r9.saType)});
        this.saType = r9.saType;
    L6:
        if (p1.k(r9.ownerId, this.ownerId) == true) goto L8;
        m.d("OfficialAccountsDb", "同一个 said: %s, ownerId 可以不一样？ old ownerId: %s, db.ownerId: %s", new Object[]{this.said, this.ownerId, r9.ownerId});
        this.ownerId = r9.ownerId;
    L8:
        int r2 = r9.jumpType;
        int r3 = this.jumpType;
        if (r2 == r3) goto L11;
        m.d("OfficialAccountsDb", "同一个 said: %s, jumpType 可以不一样？ old jumpType: %d, db.jumpType: %d", new Object[]{this.said, Integer.valueOf(r3), Integer.valueOf(r9.jumpType)});
        this.jumpType = r9.jumpType;
    L11:
        ToMany<OfficialAccountsMsgDb> r10 = r9.msgs;
        if (r10 == null) goto L15;
        this.msgs.addAll(r10);
        return;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }
}
