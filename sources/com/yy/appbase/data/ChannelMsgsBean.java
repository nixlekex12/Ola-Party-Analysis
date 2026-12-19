package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Backlink;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.relation.ToMany;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class ChannelMsgsBean {
    transient BoxStore __boxStore;

    @Index
    public String groupId;

    @Id
    public long id;
    public String lastMsgId;
    public String lastNotHiidenMsgId;
    public String lastReadMsgId;

    @Backlink
    public ToMany<BaseCImMsgBean> msgs;
    public long unreadNum;

    public ChannelMsgsBean() {
        this.msgs = new ToMany(this, ChannelMsgsBean_.msgs);
    }
}
