package com.yy.appbase.data;

import com.yy.appbase.group.GroupDefine;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class MsgSectionBean {
    transient BoxStore __boxStore;
    public String color;
    public String content;
    public String ext;
    public String extTwo;
    public String extention;
    public ToOne<BaseImMsgBean> groupMsgBean;

    @Id
    public long id;
    public String jump;
    public int type;

    public MsgSectionBean() {
        this.groupMsgBean = new ToOne(this, MsgSectionBean_.groupMsgBean);
    }

    public String toString() {
        if (GroupDefine.a == false) goto L7;
        return "";
    L7:
        return "MsgSectionBean{type='" + this.type + "'color='" + this.color + "'content='" + this.content + "'extention='" + this.extention + "'jump='" + this.jump + "'}";
    }
}
