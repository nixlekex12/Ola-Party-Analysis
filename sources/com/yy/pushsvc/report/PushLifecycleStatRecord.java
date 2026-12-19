package com.yy.pushsvc.report;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.StringUtil;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class PushLifecycleStatRecord {
    private static final int mSample = 0;
    private final long mBegin;
    private final String mChannel;
    private String mEvent;
    private boolean mFinish;
    private final PushLifecycleStatListener mListener;
    private final long mMsgId;
    private final boolean mPassthrough;
    private final Runnable mTimeoutTask;

    public interface PushLifecycleStatListener {
        void report(PushLifecycleStatRecord r1);
    }

    static {
        mSample = new Random().nextInt(100);
    }

    public PushLifecycleStatRecord(long r1, String r3, boolean r4, String r5, PushLifecycleStatListener r6) {
        this.mListener = r6;
        this.mMsgId = r1;
        this.mChannel = r3;
        this.mPassthrough = r4;
        this.mBegin = System.currentTimeMillis();
        update(r5);
        Runnable r2 = new AnonymousClass1(this);
        this.mTimeoutTask = r2;
        PushThreadPool.statExecutor().execute(r2, 900000);
    }

    static /* synthetic */ void access$000(PushLifecycleStatRecord r0) {
        r0.timeout();
    }

    private static boolean isFinish(String r4) {
        if (StringUtil.isNullOrEmpty(r4) == false) goto L5;
        return true;
    L5:
        r4.hashCode();
        byte r0 = -1;
        switch(r4.hashCode()) {
            case 913871451: goto L25;
            case 945355645: goto L21;
            case 1020752803: goto L17;
            case 1565628869: goto L13;
            case 1580326164: goto L9;
            default: goto L28;
        };
    L28:
        switch(r0) {
            case 0: goto L30;
            case 1: goto L30;
            case 2: goto L30;
            case 3: goto L30;
            case 4: goto L30;
            default: goto L29;
        };
    L29:
        return false;
    L30:
        return true;
    L9:
        if (r4.equals("push_stat_message_callback_probe") == false) goto L28;
        r0 = 4;
        goto L28
    L13:
        if (r4.equals("push_stat_message_callback_timeout") == false) goto L28;
        r0 = 3;
        goto L28
    L17:
        if (r4.equals("push_stat_message_callback_null") == false) goto L28;
        r0 = 2;
        goto L28
    L21:
        if (r4.equals("push_stat_message_show_timeout") == false) goto L28;
        r0 = 1;
        goto L28
    L25:
        if (r4.equals("push_stat_message_show") == false) goto L28;
        r0 = 0;
        goto L28
    }

    public static boolean matchStat(Context r1) {
        int r2 = AppPushInfo.getPushLifecycleStatSample();
        if (mSample >= r2) goto L5;
        return true;
    L5:
        return false;
    }

    private void timeout() {
        if (this.mFinish == false) goto L5;
        return;
    L5:
        if (TextUtils.equals(this.mEvent, "push_stat_message_callback") == false) goto L7;
        String r0 = "push_stat_message_show_timeout";
    L8:
        update(r0);
        return;
    L7:
        r0 = "push_stat_message_callback_timeout";
        goto L8
    }

    public long getBegin() {
        return this.mBegin;
    }

    public String getChannel() {
        return this.mChannel;
    }

    public String getEvent() {
        return this.mEvent;
    }

    public String getEventDetail() {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L4
        r0.put(RemoteMessageConst.MSGID, this.mMsgId);     // Catch: Exception -> L4
        r0.put("channel", this.mChannel);     // Catch: Exception -> L4
        r0.put("passthrough", this.mPassthrough);     // Catch: Exception -> L4
        r0.put("duration", System.currentTimeMillis() - this.mBegin);     // Catch: Exception -> L4
        r0.put("finish", this.mFinish);     // Catch: Exception -> L4
        return r0.toString();
    L4:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public long getMsgId() {
        return this.mMsgId;
    }

    public boolean isFinish() {
        return this.mFinish;
    }

    public boolean isPassthrough() {
        return this.mPassthrough;
    }

    public String toString() {
        return "PushLifecycleStatRecord{mMsgId=" + this.mMsgId + ", mEvent='" + this.mEvent + "', mChannel='" + this.mChannel + "', mPassthrough=" + this.mPassthrough + ", mBegin=" + this.mBegin + ", mFinish=" + this.mFinish + '}';
    }

    public void update(String r2) {
        if (StringUtil.isNullOrEmpty(r2) == false) goto L6;
        return;
    L6:
        if (TextUtils.equals(this.mEvent, r2) == true) goto L12;
        this.mEvent = r2;
        boolean r3 = isFinish(r2);
        this.mFinish = r3;
        if (r3 == false) goto L10;
        PushThreadPool.statExecutor().cancel(this.mTimeoutTask);
    L10:
        this.mListener.report(this);
        return;
    }
}
