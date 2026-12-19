package com.yy.appbase.data;

import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GameMasterBean {
    public List<OtherGameMasterBean> fMasterGameArr;
    public boolean isAllSame;
    public List<MyGameMasterBean> masterGameArr;

    @DontProguardClass
    public class MyGameMasterBean {
        public int count;
        public String gameId;
        public boolean isNew;
        final /* synthetic */ GameMasterBean this$0;

        public MyGameMasterBean(GameMasterBean r1) {
            this.this$0 = r1;
        }
    }

    @DontProguardClass
    public class OtherGameMasterBean {
        public int count;
        public String gameId;
        final /* synthetic */ GameMasterBean this$0;

        public OtherGameMasterBean(GameMasterBean r1) {
            this.this$0 = r1;
        }
    }

    public GameMasterBean() {
    }
}
