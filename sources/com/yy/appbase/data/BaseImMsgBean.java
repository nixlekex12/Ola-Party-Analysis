package com.yy.appbase.data;

import com.yy.appbase.group.GroupDefine;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Backlink;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class BaseImMsgBean {
    transient BoxStore __boxStore;
    public String cseq;
    public String ext;
    public String extTwo;
    public long flags;
    public long from;
    public String gid;
    public ToOne<GroupMsgsBean> groupMsgsBean;

    @Id
    public long id;

    @Index
    public String msgId;
    public int msgState;
    public int role;

    @Backlink
    public ToMany<MsgSectionBean> sections;
    public long sendTs;
    public long ts;

    public BaseImMsgBean() {
        this.groupMsgsBean = new ToOne(this, BaseImMsgBean_.groupMsgsBean);
        this.sections = new ToMany(this, BaseImMsgBean_.sections);
        this.role = 0;
        this.flags = 0;
        this.msgState = 1;
    }

    public String toString() {
        String r1 = "";
        if (GroupDefine.a == false) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("BaseImMsgBean{from='");
        r0.append(this.from);
        r0.append('\'');
        r0.append("role='");
        r0.append(this.role);
        r0.append('\'');
        r0.append("ts='");
        r0.append(this.ts);
        r0.append('\'');
        r0.append("msgId='");
        r0.append(this.msgId);
        r0.append('\'');
        r0.append("flags='");
        r0.append(this.flags);
        r0.append('\'');
        r0.append("gid='");
        r0.append(this.gid);
        r0.append('\'');
        r0.append("cseq='");
        r0.append(this.cseq);
        r0.append('\'');
        r0.append("sections='");
        ToMany<MsgSectionBean> r3 = this.sections;
        if (r3 == null) goto L8;
        r1 = r3.toString();
    L8:
        r0.append(r1);
        r0.append('\'');
        r0.append('}');
        return r0.toString();
    }
}
