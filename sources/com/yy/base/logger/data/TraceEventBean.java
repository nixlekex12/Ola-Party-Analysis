package com.yy.base.logger.data;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class TraceEventBean extends TraceBaseBean {
    public String event;
    public EventInfo eventInfo;

    @DontProguardClass
    public class EventInfo {
        public String network;
        final /* synthetic */ TraceEventBean this$0;

        public EventInfo(TraceEventBean r1) {
            this.this$0 = r1;
        }
    }

    public TraceEventBean() {
        this.eventInfo = new EventInfo(this);
    }
}
