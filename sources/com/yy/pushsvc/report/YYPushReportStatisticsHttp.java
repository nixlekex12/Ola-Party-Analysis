package com.yy.pushsvc.report;

import android.content.Context;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.PushHttpUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.YYPushConsts;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YYPushReportStatisticsHttp {
    private static YYPushReportStatisticsHttp instance;
    private static volatile ReportState m_reportState;
    private static JSONObject m_responseContent;
    private static String m_url;
    private boolean enableReport;
    private Context mContext;
    private volatile JSONObject mJsonData;
    private volatile String responseContent;

    private static final enum ReportState extends Enum<ReportState> {
        private static final /* synthetic */ ReportState[] $VALUES = null;
        public static final ReportState REPORT_FAILED = null;
        public static final ReportState REPORT_INITIATE = null;
        public static final ReportState REPORT_PROCESSING = null;
        public static final ReportState REPORT_SUCCESS = null;
        public static final ReportState REPORT_TIMEOUT = null;

        static {
            ReportState r0 = new ReportState("REPORT_INITIATE", 0);
            REPORT_INITIATE = r0;
            ReportState r1 = new ReportState("REPORT_PROCESSING", 1);
            REPORT_PROCESSING = r1;
            ReportState r3 = new ReportState("REPORT_SUCCESS", 2);
            REPORT_SUCCESS = r3;
            ReportState r5 = new ReportState("REPORT_FAILED", 3);
            REPORT_FAILED = r5;
            ReportState r7 = new ReportState("REPORT_TIMEOUT", 4);
            REPORT_TIMEOUT = r7;
            $VALUES = new ReportState[]{r0, r1, r3, r5, r7};
        }

        private ReportState(String r1, int r2) {
            super(r1, r2);
        }

        public static ReportState valueOf(String r1) {
            return (ReportState) Enum.valueOf(ReportState.class, r1);
        }

        public static ReportState[] values() {
            return (ReportState[]) $VALUES.clone();
        }
    }

    class ReportTask extends TimerTask {
        final /* synthetic */ YYPushReportStatisticsHttp this$0;
        private int tryCount;

        ReportTask(YYPushReportStatisticsHttp r1) {
            this.this$0 = r1;
            this.tryCount = 5;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            YYPushReportStatisticsHttp.access$002(ReportState.REPORT_PROCESSING);
        L3:
            int r0 = this.tryCount - 1;
            this.tryCount = r0;
            if (r0 <= 0) goto L13;
            if (YYPushReportStatisticsHttp.access$100(this.this$0) == true) goto L7;
            YYPushReportStatisticsHttp.access$002(ReportState.REPORT_FAILED);
            Thread.sleep(3000);     // Catch: InterruptedException -> L11
        L11:
            e = move-exception;
            PushLog.inst().log("YYPushReportStatisticsHttp.ReportTask run exception:" + e);
            goto L3
        L7:
            YYPushReportStatisticsHttp.access$002(ReportState.REPORT_SUCCESS);
        L13:
            this.tryCount = 3;
            if (YYPushReportStatisticsHttp.access$000() != ReportState.REPORT_SUCCESS) goto L19;
            YYPushReportStatisticsHttp.access$002(ReportState.REPORT_INITIATE);
            PushLog.inst().log("YYPushReportStatisticsHttp.ReportTask run report success");
            JSONArray r1 = TokenStore.getInstance().getUnReportedStasticsFromDb(YYPushReportStatisticsHttp.access$200(this.this$0));
            if (r1 == null) goto L31;
            YYPushReportStatisticsHttp.getInstance().doReportStatisticsByHttp(YYPushReportStatisticsHttp.access$200(this.this$0), r1);
            return;
        L31:
            return;
        L19:
            if (YYPushReportStatisticsHttp.access$000() != ReportState.REPORT_FAILED) goto L21;
            YYPushReportStatisticsHttp.access$002(ReportState.REPORT_INITIATE);
            PushLog r2 = PushLog.inst();
            String r3 = "YYPushReportStatisticsHttp.ReportTask run report failed";
        L22:
            r2.log(r3);
            return;
        L21:
            YYPushReportStatisticsHttp.access$002(ReportState.REPORT_INITIATE);
            r2 = PushLog.inst();
            r3 = "YYPushReportStatisticsHttp.ReportTask run report timeout";
            goto L22
        }
    }

    static {
        m_reportState = ReportState.REPORT_INITIATE;
        m_url = "";
        instance = new YYPushReportStatisticsHttp();
    }

    private YYPushReportStatisticsHttp() {
        this.mJsonData = new JSONObject();
    }

    static /* synthetic */ ReportState access$000() {
        return m_reportState;
    }

    static /* synthetic */ ReportState access$002(ReportState r0) {
        m_reportState = r0;
        return r0;
    }

    static /* synthetic */ boolean access$100(YYPushReportStatisticsHttp r0) {
        return r0.doSubmit();
    }

    static /* synthetic */ Context access$200(YYPushReportStatisticsHttp r0) {
        return r0.mContext;
    }

    private boolean doSubmit() {
    L44:
        e = move-exception;
        PushLog.inst().log("YYPushReportStatisticsHttp.doSubmit exception:" + e);
        return false;
    L4:
        if (TokenStore.getInstance().getTokenID() != null) goto L6;
    L42:
        PushLog.inst().log("YYPushReportStatisticsHttp.doSubmit yytoken is null");     // Catch: Exception -> L44
        return false;
    L6:
        if (TokenStore.getInstance().getTokenID().equals("") == true) goto L42;
        if (this.mJsonData.get("tokenID") != null) goto L10;
    L11:
        this.mJsonData.put("tokenID", TokenStore.getInstance().getTokenID());     // Catch: Exception -> L44
    L12:
        PushLog.inst().log("YYPushReportStatisticsHttp.doSubmit yytoken is not null");     // Catch: Exception -> L44
        PushLog.inst().log("YYPushReportStatisticsHttp.doSubmit start to upload");     // Catch: Exception -> L44
        PushHttpUtil.PushHttpResp r4 = PushHttpUtil.post(m_url, this.mJsonData.toString(), AppPushInfo.isTestEnv());     // Catch: Exception -> L44
        int r5 = r4.statusCode;     // Catch: Exception -> L44
        if (r5 < 400) goto L16;
        PushLog.inst().log("YYPushReportStatisticsHttp.soSubmit statusCode :" + r5);     // Catch: Exception -> L44
        return false;
    L16:
        this.responseContent = r4.result;     // Catch: Exception -> L44
        PushLog.inst().log("YYPushReportStatisticsHttp.doSubmit responContent:" + this.responseContent);     // Catch: Exception -> L44
        if (this.responseContent != null) goto L19;
    L41:
        return false;
    L19:
        if (this.responseContent.isEmpty() == true) goto L41;
        JSONObject r6 = new JSONObject(this.responseContent);     // Catch: Exception -> L44
        m_responseContent = r6;     // Catch: Exception -> L44
        if (r6.has("pushMsgStat") == false) goto L33;
        JSONArray r2 = new JSONArray(m_responseContent.getString("pushMsgStat"));     // Catch: Exception -> L44
        int r3 = 0;
    L25:
        if (r3 >= r2.length()) goto L52;
        JSONObject r7 = (JSONObject) r2.get(r3);     // Catch: Exception -> L44
        if (r7.has("msgID") == false) goto L31;
        if (r7.has("stat") == false) goto L31;
        TokenStore.getInstance().removeReportedStatistics(this.mContext, r7.getLong("msgID"), r7.getInt("stat"));     // Catch: Exception -> L44
    L31:
        r3 = r3 + 1;     // Catch: Exception -> L44
        goto L25
    L52:
        return true;
    L33:
        if (m_responseContent.has("resCode") == false) goto L41;
        int r0 = m_responseContent.getInt("resCode");     // Catch: Exception -> L44
        if (r0 == 200) goto L38;
        PushLog.inst().log("YYPushReportStatisticsHttp.doSubmit upload fail resCode:" + r0);     // Catch: Exception -> L44
        return false;
    L38:
        PushLog.inst().log("YYPushReportStatisticsHttp.doSubmit upload succeed");     // Catch: Exception -> L44
        return true;
    L10:
        if (this.mJsonData.get("tokenID").equals("") == false) goto L12;
        goto L11
    }

    public static YYPushReportStatisticsHttp getInstance() {
        return instance;
    }

    private void setReportValue(Context r4, JSONArray r5) {
        PushLog.inst().log("YYPushReportStatisticsHttp.setReportValue");     // Catch: JSONException -> L4
        this.mJsonData.put("appID", AppPushInfo.getYYKey(r4));     // Catch: JSONException -> L4
        this.mJsonData.put("tokenID", TokenStore.getInstance().getTokenID());     // Catch: JSONException -> L4
        this.mJsonData.put("ticket", AppPushInfo.getYYAuthTicket(r4));     // Catch: JSONException -> L4
        this.mJsonData.put("term", 1);     // Catch: JSONException -> L4
        this.mJsonData.put("pushMsgStat", r5);     // Catch: JSONException -> L4
        PushThreadPool.getPool().execute(new ReportTask(this));     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        PushLog.inst().log("YYPushReportStatisticsHttp.setReportValue exception:" + e.getMessage());
    }

    private void setRequestUrl() {
        m_url = YYPushConsts.getStatisticUrl();
    }

    public synchronized void doReportStatisticsByHttp(Context r4, JSONArray r5) {
        monitor-enter(this);
        PushLog.inst().log("YYPushReportStatisticsHttp.doReportStatisticsByHttp jsonarray:" + r5);     // Catch: Throwable -> L16
        if (m_reportState == ReportState.REPORT_INITIATE) goto L9;
        PushLog.inst().log("YYPushReportStatisticsHttp.doReportStatisticsByHttp has not finish upload, reportstate:" + m_reportState);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L9:
        if (this.enableReport == true) goto L13;
        PushLog.inst().log("YYPushReportStatisticsHttp.doReportStatisticsByHttp enableReport:" + this.enableReport);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L13:
        setRequestUrl();     // Catch: Throwable -> L16
        this.mContext = r4;     // Catch: Throwable -> L16
        setReportValue(r4, r5);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public boolean isEnableReport() {
        return this.enableReport;
    }

    public void setEnableReport(boolean r1) {
        this.enableReport = r1;
    }
}
