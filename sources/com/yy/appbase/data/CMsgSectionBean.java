package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class CMsgSectionBean {
    transient BoxStore __boxStore;
    public String color;
    public String content;
    public String ext;
    public String extTwo;
    public String extention;
    public ToOne<BaseCImMsgBean> groupMsgBean;

    @Id
    public long id;
    public String jump;
    public int type;

    public CMsgSectionBean() {
        this.groupMsgBean = new ToOne(this, CMsgSectionBean_.groupMsgBean);
    }

    public String toString() {
        if (com.yy.base.env.l.E() == true) goto L7;
        return "";
    L7:
        return "CMsgSectionBean{type='" + this.type + "'color='" + this.color + "'content='" + this.content + "'extention='" + this.extention + "'jump='" + this.jump + "'}";
    }
}
