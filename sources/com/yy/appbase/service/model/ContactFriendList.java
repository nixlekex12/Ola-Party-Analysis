package com.yy.appbase.service.model;

import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class ContactFriendList {
    public List<Uid> uids;

    @DontProguardClass
    public static class Uid {
        public String nick;
        public long uid;

        public Uid() {
        }
    }

    public ContactFriendList() {
        this.uids = new ArrayList();
    }
}
